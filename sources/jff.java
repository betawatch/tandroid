// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class jff implements jn8, pof, sqh, cr9 {
    public static final ljg b(Object obj, Object obj2) {
        ljg ljgVar = (ljg) obj;
        ljg ljgVar2 = (ljg) obj2;
        if (!ljgVar2.isEmpty()) {
            if (!ljgVar.a) {
                if (ljgVar.isEmpty()) {
                    ljgVar = new ljg();
                } else {
                    ljg ljgVar3 = new ljg(ljgVar);
                    ljgVar3.a = true;
                    ljgVar = ljgVar3;
                }
            }
            ljgVar.c();
            if (!ljgVar2.isEmpty()) {
                ljgVar.putAll(ljgVar2);
            }
        }
        return ljgVar;
    }

    @Override // jn8
    public final /* bridge */ /* synthetic */ Object a(qv9 qv9Var) {
        return null;
    }

    @Override // cr9
    public final void accept(Object obj, Object obj2) {
        gog gogVar = (gog) ((tsh) obj).k();
        rag ragVar = new rag((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = htf.a;
        obtain.writeStrongBinder(ragVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            gogVar.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // pof
    public final byte[] c(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }
}
