// default package

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import javax.net.SocketFactory;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ima {
    public final SocketFactory a;
    public final ua b;
    public final short c;
    public final int d;
    public final short e;

    /* JADX WARN: Multi-variable type inference failed */
    public ima(SocketFactory socketFactory, ua uaVar, int i, int i2, int i3) {
        this.a = socketFactory;
        this.b = uaVar;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Socket a(InetAddress[] inetAddressArr) {
        int i = 0;
        m7g m7gVar = new m7g((byte) 19, (boolean) (0 == true ? 1 : 0));
        ArrayList arrayList = new ArrayList(inetAddressArr.length);
        pe peVar = null;
        int i2 = 0;
        for (InetAddress inetAddress : inetAddressArr) {
            int i3 = this.d;
            if ((i3 != 2 || (inetAddress instanceof Inet4Address)) && (i3 != 3 || (inetAddress instanceof Inet6Address))) {
                int i4 = i2 + this.e;
                pe peVar2 = new pe(i4, (byte) 19);
                arrayList.add(new hma(m7gVar, this.a, new InetSocketAddress(inetAddress, this.b.b), this.c, peVar, peVar2));
                peVar = peVar2;
                i2 = i4;
            }
        }
        m7gVar.c = arrayList;
        m7gVar.b = new CountDownLatch(((ArrayList) m7gVar.c).size());
        ArrayList arrayList2 = (ArrayList) m7gVar.c;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((hma) obj).start();
        }
        ((CountDownLatch) m7gVar.b).await();
        Socket socket = (Socket) m7gVar.d;
        if (socket != null) {
            return socket;
        }
        Exception exc = (Exception) m7gVar.e;
        if (exc != null) {
            throw exc;
        }
        throw new s7g(44, "No viable interface to connect");
    }
}
