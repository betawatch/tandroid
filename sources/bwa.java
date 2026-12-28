// default package

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bwa {
    public final SocketFactory a;
    public final sa b;
    public final short c;
    public final int d;
    public final short e;

    /* JADX WARN: Multi-variable type inference failed */
    public bwa(SocketFactory socketFactory, sa saVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = saVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Socket a(InetAddress[] inetAddressArr) {
        int i = 0;
        ewf ewfVar = new ewf((byte) 17, (boolean) (0 == true ? 1 : 0));
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        ne neVar = null;
        int i2 = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i3 = this.d;
            if ((i3 != 2 || (inetAddress instanceof Inet4Address)) && (i3 != 3 || (inetAddress instanceof Inet6Address))) {
                int i4 = i2 + this.e;
                ne neVar2 = new ne(i4, (byte) 16);
                arrayList.add(new awa(ewfVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, neVar, neVar2));
                neVar = neVar2;
                i2 = i4;
            }
        }
        ewfVar.c = arrayList;
        ewfVar.b = new CountDownLatch(((ArrayList) ewfVar.c).size());
        ArrayList arrayList2 = (ArrayList) ewfVar.c;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((awa) obj).start();
        }
        ((CountDownLatch) ewfVar.b).await();
        Socket socket = (Socket) ewfVar.d;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) ewfVar.e;
        if (exc != null) {
            throw exc;
        }
        throw new kwf(44, "No viable interface to connect");
    }
}
