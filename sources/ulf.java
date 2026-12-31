// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ulf implements p08, bc8, fqg, esi, fe9 {
    public static final blh a(Object obj, Object obj2) {
        blh blhVar = (blh) obj;
        blh blhVar2 = (blh) obj2;
        if (!blhVar2.isEmpty()) {
            if (!blhVar.a) {
                if (blhVar.isEmpty()) {
                    blhVar = new blh();
                } else {
                    blh blhVar3 = new blh(blhVar);
                    blhVar3.a = true;
                    blhVar = blhVar3;
                }
            }
            blhVar.c();
            if (!blhVar2.isEmpty()) {
                blhVar.putAll(blhVar2);
            }
        }
        return blhVar;
    }

    @Override // fe9
    public final void accept(Object obj, Object obj2) {
        vph vphVar = (vph) ((fui) obj).k();
        hch hchVar = new hch((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = yug.a;
        obtain.writeStrongBinder(hchVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            vphVar.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // fqg
    public final byte[] c(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // bc8
    public final /* bridge */ /* synthetic */ Object e(qi9 qi9Var) {
        return null;
    }
}
