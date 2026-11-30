// default package

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class tra extends Thread {
    public final nca a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final ed e;
    public final ed f;

    /* JADX WARN: Multi-variable type inference failed */
    public tra(nca ncaVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, ed edVar, ed edVar2) {
        this.a = ncaVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = edVar;
        this.f = edVar2;
    }

    public final void a(Exception exc) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.H(exc);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    public final void b(Socket socket) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.J(this, socket);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        Socket socket = null;
        try {
            ed edVar = this.e;
            if (edVar != null) {
                ((CountDownLatch) edVar.c).await(edVar.b, TimeUnit.MILLISECONDS);
            }
            nca ncaVar = this.a;
            synchronized (ncaVar) {
                z = ((Socket) ncaVar.c) != null;
            }
            if (z) {
                return;
            }
            Socket createSocket = this.b.createSocket();
            int i = rv9.a;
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
