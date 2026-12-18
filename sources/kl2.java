// default package

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kl2 {
    public final imf a;

    public kl2(imf imfVar) {
        mif.h(imfVar);
        this.a = imfVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kl2)) {
            return false;
        }
        try {
            imf imfVar = this.a;
            imf imfVar2 = ((kl2) obj).a;
            pcf pcfVar = (pcf) imfVar;
            Parcel R = pcfVar.R();
            u6e.c(R, imfVar2);
            Parcel Q = pcfVar.Q(R, 17);
            boolean z = Q.readInt() != 0;
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            hpd.i(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            pcf pcfVar = (pcf) this.a;
            Parcel Q = pcfVar.Q(pcfVar.R(), 18);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            hpd.i(e);
            return 0;
        }
    }
}
