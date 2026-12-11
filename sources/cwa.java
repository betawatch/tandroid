// default package

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class cwa extends Thread {
    public final k7d a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final pd e;
    public final pd f;

    /* JADX WARN: Multi-variable type inference failed */
    public cwa(k7d k7dVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, pd pdVar, pd pdVar2) {
        this.a = k7dVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = pdVar;
        this.f = pdVar2;
    }

    public final void a(Exception exc) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.q(exc);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    public final void b(Socket socket) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.t(this, socket);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        Socket socket = null;
        try {
            pd pdVar = this.e;
            if (pdVar != null) {
                ((CountDownLatch) pdVar.c).await(pdVar.b, TimeUnit.MILLISECONDS);
            }
            k7d k7dVar = this.a;
            synchronized (k7dVar) {
                z = ((Socket) k7dVar.c) != null;
            }
            if (z) {
                return;
            }
            Socket createSocket = this.b.createSocket();
            int i = oz9.a;
            createSocket.connect(this.c, this.d);
            b(createSocket);
        } catch (Exception e) {
            a(e);
            if (0 != 0) {
                try {
                    socket.close();
                } catch (IOException unused) {
                }
            }
        }
    }
}
