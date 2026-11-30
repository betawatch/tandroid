// default package

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class mqa {
    public final SocketFactory a;
    public final qa b;
    public final short c;
    public final int d;
    public final short e;

    /* JADX WARN: Multi-variable type inference failed */
    public mqa(SocketFactory socketFactory, qa qaVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = qaVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public final Socket a(InetAddress[] inetAddressArr) {
        hba hbaVar = new hba();
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        int i = 0;
        dd ddVar = null;
        int i2 = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i3 = this.d;
            if ((i3 != 2 || (inetAddress instanceof Inet4Address)) && (i3 != 3 || (inetAddress instanceof Inet6Address))) {
                int i4 = i2 + this.e;
                dd ddVar2 = new dd(i4, (byte) 17);
                arrayList.add(new lqa(hbaVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, ddVar, ddVar2));
                ddVar = ddVar2;
                i2 = i4;
            }
        }
        hbaVar.b = arrayList;
        hbaVar.a = new CountDownLatch(((ArrayList) hbaVar.b).size());
        ArrayList arrayList2 = (ArrayList) hbaVar.b;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((lqa) obj).start();
        }
        ((CountDownLatch) hbaVar.a).await();
        Socket socket = (Socket) hbaVar.c;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) hbaVar.d;
        if (exc != null) {
            throw exc;
        }
        throw new p1d(44, "No viable interface to connect");
    }
}
