// default package

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class d6b extends Thread {
    public final e4f a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final re e;
    public final re f;

    /* JADX WARN: Multi-variable type inference failed */
    public d6b(e4f e4fVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, re reVar, re reVar2) {
        this.a = e4fVar;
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
            e4f e4fVar = this.a;
            synchronized (e4fVar) {
                z = ((Socket) e4fVar.d) != null;
            }
            if (z) {
                return;
            }
            Socket createSocket = this.b.createSocket();
            int i = u8a.a;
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
