// default package

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qta extends Thread {
    public final gea a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final ld e;
    public final ld f;

    /* JADX WARN: Multi-variable type inference failed */
    public qta(gea geaVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, ld ldVar, ld ldVar2) {
        this.a = geaVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = ldVar;
        this.f = ldVar2;
    }

    public final void a(Exception exc) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.G(exc);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    public final void b(Socket socket) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.I(this, socket);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        Socket socket = null;
        try {
            ld ldVar = this.e;
            if (ldVar != null) {
                ((CountDownLatch) ldVar.c).await(ldVar.b, TimeUnit.MILLISECONDS);
            }
            gea geaVar = this.a;
            synchronized (geaVar) {
                z = ((Socket) geaVar.c) != null;
            }
            if (z) {
                return;
            }
            Socket createSocket = this.b.createSocket();
            int i = jx9.a;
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
