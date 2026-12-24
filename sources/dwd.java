// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class dwd implements nn8, i5e, l7g, ir9 {
    public static final f0f b(Object obj, Object obj2) {
        f0f f0fVar = (f0f) obj;
        f0f f0fVar2 = (f0f) obj2;
        if (!f0fVar2.isEmpty()) {
            if (!f0fVar.a) {
                if (f0fVar.isEmpty()) {
                    f0fVar = new f0f();
                } else {
                    f0f f0fVar3 = new f0f(f0fVar);
                    f0fVar3.a = true;
                    f0fVar = f0fVar3;
                }
            }
            f0fVar.c();
            if (!f0fVar2.isEmpty()) {
                f0fVar.putAll(f0fVar2);
            }
        }
        return f0fVar;
    }

    @Override // nn8
    public final /* bridge */ /* synthetic */ Object a(vv9 vv9Var) {
        return null;
    }

    @Override // ir9
    public final void accept(Object obj, Object obj2) {
        a5f a5fVar = (a5f) ((m9g) obj).k();
        lre lreVar = new lre((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = aae.a;
        obtain.writeStrongBinder(lreVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            a5fVar.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // i5e
    public final byte[] c(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }
}
