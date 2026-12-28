// default package

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class awa extends Thread {
    public final ewf a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final ne e;
    public final ne f;

    /* JADX WARN: Multi-variable type inference failed */
    public awa(ewf ewfVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, ne neVar, ne neVar2) {
        this.a = ewfVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = neVar;
        this.f = neVar2;
    }

    public final void a(Exception exc) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.D(exc);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    public final void b(Socket socket) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.F(this, socket);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        Socket socket = null;
        try {
            ne neVar = this.e;
            if (neVar != null) {
                ((CountDownLatch) neVar.c).await(neVar.b, TimeUnit.MILLISECONDS);
            }
            ewf ewfVar = this.a;
            synchronized (ewfVar) {
                z = ((Socket) ewfVar.d) != null;
            }
            if (z) {
                return;
            }
            Socket createSocket = this.b.createSocket();
            int i = e0a.a;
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
