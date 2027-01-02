// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ulf implements zx7, j98, zpg, xri, ma9 {
    public static final ukh a(Object obj, Object obj2) {
        ukh ukhVar = (ukh) obj;
        ukh ukhVar2 = (ukh) obj2;
        if (!ukhVar2.isEmpty()) {
            if (!ukhVar.a) {
                if (ukhVar.isEmpty()) {
                    ukhVar = new ukh();
                } else {
                    ukh ukhVar3 = new ukh(ukhVar);
                    ukhVar3.a = true;
                    ukhVar = ukhVar3;
                }
            }
            ukhVar.c();
            if (!ukhVar2.isEmpty()) {
                ukhVar.putAll(ukhVar2);
            }
        }
        return ukhVar;
    }

    @Override // ma9
    public final void accept(Object obj, Object obj2) {
        oph ophVar = (oph) ((yti) obj).k();
        ach achVar = new ach((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = rug.a;
        obtain.writeStrongBinder(achVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            ophVar.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // zpg
    public final byte[] c(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // j98
    public final /* bridge */ /* synthetic */ Object e(ve9 ve9Var) {
        return null;
    }
}
