// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class udf implements jm8, anf, dph, dq9 {
    public static final whg a(Object obj, Object obj2) {
        whg whgVar = (whg) obj;
        whg whgVar2 = (whg) obj2;
        if (!whgVar2.isEmpty()) {
            if (!whgVar.a) {
                if (whgVar.isEmpty()) {
                    whgVar = new whg();
                } else {
                    whg whgVar3 = new whg(whgVar);
                    whgVar3.a = true;
                    whgVar = whgVar3;
                }
            }
            whgVar.c();
            if (!whgVar2.isEmpty()) {
                whgVar.putAll(whgVar2);
            }
        }
        return whgVar;
    }

    @Override // dq9
    public final void accept(Object obj, Object obj2) {
        rmg rmgVar = (rmg) ((erh) obj).k();
        d9g d9gVar = new d9g((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = srf.a;
        obtain.writeStrongBinder(d9gVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            rmgVar.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // anf
    public final byte[] c(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // jm8
    public final /* bridge */ /* synthetic */ Object e(ru9 ru9Var) {
        return null;
    }
}
