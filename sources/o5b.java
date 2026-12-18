// default package

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class o5b {
    public final SocketFactory a;
    public final ua b;
    public final short c;
    public final int d;
    public final short e;

    /* JADX WARN: Multi-variable type inference failed */
    public o5b(SocketFactory socketFactory, ua uaVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = uaVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Socket a(InetAddress[] inetAddressArr) {
        int i = 0;
        zpa zpaVar = new zpa((byte) 16, (boolean) (0 == true ? 1 : 0));
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        rd rdVar = null;
        int i2 = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i3 = this.d;
            if ((i3 != 2 || (inetAddress instanceof Inet4Address)) && (i3 != 3 || (inetAddress instanceof Inet6Address))) {
                int i4 = i2 + this.e;
                rd rdVar2 = new rd(i4, (byte) 15);
                arrayList.add(new n5b(zpaVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, rdVar, rdVar2));
                rdVar = rdVar2;
                i2 = i4;
            }
        }
        zpaVar.c = arrayList;
        zpaVar.b = new CountDownLatch(((ArrayList) zpaVar.c).size());
        ArrayList arrayList2 = (ArrayList) zpaVar.c;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((n5b) obj).start();
        }
        ((CountDownLatch) zpaVar.b).await();
        Socket socket = (Socket) zpaVar.d;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) zpaVar.e;
        if (exc != null) {
            throw exc;
        }
        throw new fkd(44, "No viable interface to connect");
    }
}
