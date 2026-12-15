// default package

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class pxa extends Thread {
    public final q9d a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final qd e;
    public final qd f;

    /* JADX WARN: Multi-variable type inference failed */
    public pxa(q9d q9dVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, qd qdVar, qd qdVar2) {
        this.a = q9dVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = qdVar;
        this.f = qdVar2;
    }

    public final void a(Exception exc) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.s(exc);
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
            qd qdVar = this.e;
            if (qdVar != null) {
                ((CountDownLatch) qdVar.c).await(qdVar.b, TimeUnit.MILLISECONDS);
            }
            q9d q9dVar = this.a;
            synchronized (q9dVar) {
                z = ((Socket) q9dVar.c) != null;
            }
            if (z) {
                return;
            }
            Socket createSocket = this.b.createSocket();
            int i = x0a.a;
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
