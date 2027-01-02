// default package

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class hma extends Thread {
    public final m7g a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final pe e;
    public final pe f;

    /* JADX WARN: Multi-variable type inference failed */
    public hma(m7g m7gVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, pe peVar, pe peVar2) {
        this.a = m7gVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = peVar;
        this.f = peVar2;
    }

    public final void a(Exception exc) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.h0(exc);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    public final void b(Socket socket) {
        synchronized (this.a) {
            if (((CountDownLatch) this.f.c).getCount() == 0) {
                return;
            }
            this.a.i0(this, socket);
            ((CountDownLatch) this.f.c).countDown();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        Socket socket = null;
        try {
            pe peVar = this.e;
            if (peVar != null) {
                ((CountDownLatch) peVar.c).await(peVar.b, TimeUnit.MILLISECONDS);
            }
            m7g m7gVar = this.a;
            synchronized (m7gVar) {
                z = ((Socket) m7gVar.d) != null;
            }
            if (z) {
                return;
            }
            Socket createSocket = this.b.createSocket();
            int i = rr9.a;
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
