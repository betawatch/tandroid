// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class snd implements cod, hqf, cf9 {
    public static final zie a(Object obj, Object obj2) {
        zie zieVar = (zie) obj;
        zie zieVar2 = (zie) obj2;
        if (!zieVar2.isEmpty()) {
            if (!zieVar.a) {
                if (zieVar.isEmpty()) {
                    zieVar = new zie();
                } else {
                    zie zieVar3 = new zie(zieVar);
                    zieVar3.a = true;
                    zieVar = zieVar3;
                }
            }
            zieVar.c();
            if (!zieVar2.isEmpty()) {
                zieVar.putAll(zieVar2);
            }
        }
        return zieVar;
    }

    @Override // cf9
    public final void accept(Object obj, Object obj2) {
        une uneVar = (une) ((isf) obj).k();
        eae eaeVar = new eae((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = tsd.a;
        obtain.writeStrongBinder(eaeVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            uneVar.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // cod
    public final byte[] c(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }
}
