// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class hpd implements rpd, vrf, hg9 {
    public static final nke a(Object obj, Object obj2) {
        nke nkeVar = (nke) obj;
        nke nkeVar2 = (nke) obj2;
        if (!nkeVar2.isEmpty()) {
            if (!nkeVar.a) {
                if (nkeVar.isEmpty()) {
                    nkeVar = new nke();
                } else {
                    nke nkeVar3 = new nke(nkeVar);
                    nkeVar3.a = true;
                    nkeVar = nkeVar3;
                }
            }
            nkeVar.c();
            if (!nkeVar2.isEmpty()) {
                nkeVar.putAll(nkeVar2);
            }
        }
        return nkeVar;
    }

    @Override // hg9
    public final void accept(Object obj, Object obj2) {
        jpe jpeVar = (jpe) ((wtf) obj).k();
        tbe tbeVar = new tbe((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = iud.a;
        obtain.writeStrongBinder(tbeVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            jpeVar.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // rpd
    public final byte[] c(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }
}
