// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rdf implements z48, xg8, pig, tki, pj9 {
    public static final ndh a(Object obj, Object obj2) {
        ndh ndhVar = (ndh) obj;
        ndh ndhVar2 = (ndh) obj2;
        if (!ndhVar2.isEmpty()) {
            if (!ndhVar.a) {
                if (ndhVar.isEmpty()) {
                    ndhVar = new ndh();
                } else {
                    ndh ndhVar3 = new ndh(ndhVar);
                    ndhVar3.a = true;
                    ndhVar = ndhVar3;
                }
            }
            ndhVar.c();
            if (!ndhVar2.isEmpty()) {
                ndhVar.putAll(ndhVar2);
            }
        }
        return ndhVar;
    }

    @Override // pj9
    public final void accept(Object obj, Object obj2) {
        hih hihVar = (hih) ((umi) obj).k();
        t4h t4hVar = new t4h((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = jng.a;
        obtain.writeStrongBinder(t4hVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            hihVar.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // pig
    public final byte[] c(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }

    @Override // xg8
    public final /* bridge */ /* synthetic */ Object f(do9 do9Var) {
        return null;
    }
}
