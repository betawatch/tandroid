// default package

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class e6b {
    public final SocketFactory a;
    public final ua b;
    public final short c;
    public final int d;
    public final short e;

    /* JADX WARN: Multi-variable type inference failed */
    public e6b(SocketFactory socketFactory, ua uaVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = uaVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Socket a(InetAddress[] inetAddressArr) {
        int i = 0;
        e4f e4fVar = new e4f((byte) 16, (boolean) (0 == true ? 1 : 0));
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        re reVar = null;
        int i2 = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i3 = this.d;
            if ((i3 != 2 || (inetAddress instanceof Inet4Address)) && (i3 != 3 || (inetAddress instanceof Inet6Address))) {
                int i4 = i2 + this.e;
                re reVar2 = new re(i4, (byte) 15);
                arrayList.add(new d6b(e4fVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, reVar, reVar2));
                reVar = reVar2;
                i2 = i4;
            }
        }
        e4fVar.c = arrayList;
        e4fVar.b = new CountDownLatch(((ArrayList) e4fVar.c).size());
        ArrayList arrayList2 = (ArrayList) e4fVar.c;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((d6b) obj).start();
        }
        ((CountDownLatch) e4fVar.b).await();
        Socket socket = (Socket) e4fVar.d;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) e4fVar.e;
        if (exc != null) {
            throw exc;
        }
        throw new l4f(44, "No viable interface to connect");
    }
}
