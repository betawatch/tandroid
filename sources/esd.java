// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class esd implements nsd, tuf, ui9 {
    public static final lne a(Object obj, Object obj2) {
        lne lneVar = (lne) obj;
        lne lneVar2 = (lne) obj2;
        if (!lneVar2.isEmpty()) {
            if (!lneVar.a) {
                if (lneVar.isEmpty()) {
                    lneVar = new lne();
                } else {
                    lne lneVar3 = new lne(lneVar);
                    lneVar3.a = true;
                    lneVar = lneVar3;
                }
            }
            lneVar.c();
            if (!lneVar2.isEmpty()) {
                lneVar.putAll(lneVar2);
            }
        }
        return lneVar;
    }

    @Override // ui9
    public final void accept(Object obj, Object obj2) {
        gse gseVar = (gse) ((uwf) obj).k();
        qee qeeVar = new qee((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = exd.a;
        obtain.writeStrongBinder(qeeVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            gseVar.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // nsd
    public final byte[] c(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }
}
