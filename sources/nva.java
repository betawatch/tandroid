// default package

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nva {
    public final SocketFactory a;
    public final ta b;
    public final short c;
    public final int d;
    public final short e;

    /* JADX WARN: Multi-variable type inference failed */
    public nva(SocketFactory socketFactory, ta taVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = taVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public final Socket a(InetAddress[] inetAddressArr) {
        zfa zfaVar = new zfa();
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        int i = 0;
        rd rdVar = null;
        int i2 = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i3 = this.d;
            if ((i3 != 2 || (inetAddress instanceof Inet4Address)) && (i3 != 3 || (inetAddress instanceof Inet6Address))) {
                int i4 = i2 + this.e;
                rd rdVar2 = new rd(i4, (byte) 16);
                arrayList.add(new mva(zfaVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, rdVar, rdVar2));
                rdVar = rdVar2;
                i2 = i4;
            }
        }
        zfaVar.b = arrayList;
        zfaVar.a = new CountDownLatch(((ArrayList) zfaVar.b).size());
        ArrayList arrayList2 = (ArrayList) zfaVar.b;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((mva) obj).start();
        }
        ((CountDownLatch) zfaVar.a).await();
        Socket socket = (Socket) zfaVar.c;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) zfaVar.d;
        if (exc != null) {
            throw exc;
        }
        throw new f7d(44, "No viable interface to connect");
    }
}
