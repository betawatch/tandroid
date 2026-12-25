// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class uud implements nm8, z3e, c6g, iq9 {
    public static final wye a(Object obj, Object obj2) {
        wye wyeVar = (wye) obj;
        wye wyeVar2 = (wye) obj2;
        if (!wyeVar2.isEmpty()) {
            if (!wyeVar.a) {
                if (wyeVar.isEmpty()) {
                    wyeVar = new wye();
                } else {
                    wye wyeVar3 = new wye(wyeVar);
                    wyeVar3.a = true;
                    wyeVar = wyeVar3;
                }
            }
            wyeVar.c();
            if (!wyeVar2.isEmpty()) {
                wyeVar.putAll(wyeVar2);
            }
        }
        return wyeVar;
    }

    @Override // iq9
    public final void accept(Object obj, Object obj2) {
        r3f r3fVar = (r3f) ((d8g) obj).k();
        cqe cqeVar = new cqe((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = r8e.a;
        obtain.writeStrongBinder(cqeVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            r3fVar.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // z3e
    public final byte[] c(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // nm8
    public final /* bridge */ /* synthetic */ Object d(vu9 vu9Var) {
        return null;
    }
}
