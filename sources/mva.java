// default package

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mva extends Thread {
    public final zfa a;
    public final SocketFactory b;
    public final InetSocketAddress c;
    public final short d;
    public final rd e;
    public final rd f;

    /* JADX WARN: Multi-variable type inference failed */
    public mva(zfa zfaVar, SocketFactory socketFactory, InetSocketAddress inetSocketAddress, int i, rd rdVar, rd rdVar2) {
        this.a = zfaVar;
        this.b = socketFactory;
        this.c = inetSocketAddress;
        this.d = i;
        this.e = rdVar;
        this.f = rdVar2;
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
            rd rdVar = this.e;
            if (rdVar != null) {
                ((CountDownLatch) rdVar.c).await(rdVar.b, TimeUnit.MILLISECONDS);
            }
            zfa zfaVar = this.a;
            synchronized (zfaVar) {
                z = ((Socket) zfaVar.c) != null;
            }
            if (z) {
                return;
            }
            Socket createSocket = this.b.createSocket();
            int i = cz9.a;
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
