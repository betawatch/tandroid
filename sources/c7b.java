// default package

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class c7b extends Thread {
    public final t5f a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final re e;
    public final re f;

    /* JADX WARN: Multi-variable type inference failed */
    public c7b(t5f t5fVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, re reVar, re reVar2) {
        this.a = t5fVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = reVar;
        this.f = reVar2;
    }

    public final void a(Exception exc) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.N(exc);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    public final void b(Socket socket) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.O(this, socket);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        Socket socket = null;
        try {
            re reVar = this.e;
            if (reVar != null) {
                ((CountDownLatch) reVar.c).await(reVar.b, TimeUnit.MILLISECONDS);
            }
            t5f t5fVar = this.a;
            synchronized (t5fVar) {
                z = ((Socket) t5fVar.d) != null;
            }
            if (z) {
                return;
            }
            Socket createSocket = this.b.createSocket();
            int i = t9a.a;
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
