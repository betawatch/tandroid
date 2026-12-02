// default package

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class sta {
    public final SocketFactory a;
    public final ra b;
    public final short c;
    public final int d;
    public final short e;

    /* JADX WARN: Multi-variable type inference failed */
    public sta(SocketFactory socketFactory, ra raVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = raVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public final Socket a(InetAddress[] inetAddressArr) {
        hea heaVar = new hea();
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        int i = 0;
        ld ldVar = null;
        int i2 = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i3 = this.d;
            if ((i3 != 2 || (inetAddress instanceof Inet4Address)) && (i3 != 3 || (inetAddress instanceof Inet6Address))) {
                int i4 = i2 + this.e;
                ld ldVar2 = new ld(i4, (byte) 16);
                arrayList.add(new rta(heaVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, ldVar, ldVar2));
                ldVar = ldVar2;
                i2 = i4;
            }
        }
        heaVar.b = arrayList;
        heaVar.a = new CountDownLatch(((ArrayList) heaVar.b).size());
        ArrayList arrayList2 = (ArrayList) heaVar.b;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((rta) obj).start();
        }
        ((CountDownLatch) heaVar.a).await();
        Socket socket = (Socket) heaVar.c;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) heaVar.d;
        if (exc != null) {
            throw exc;
        }
        throw new j5d(44, "No viable interface to connect");
    }
}
