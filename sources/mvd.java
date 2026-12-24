// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class mvd implements wvd, byf, pk9 {
    public static final tqe a(Object obj, Object obj2) {
        tqe tqeVar = (tqe) obj;
        tqe tqeVar2 = (tqe) obj2;
        if (!tqeVar2.isEmpty()) {
            if (!tqeVar.a) {
                if (tqeVar.isEmpty()) {
                    tqeVar = new tqe();
                } else {
                    tqe tqeVar3 = new tqe(tqeVar);
                    tqeVar3.a = true;
                    tqeVar = tqeVar3;
                }
            }
            tqeVar.c();
            if (!tqeVar2.isEmpty()) {
                tqeVar.putAll(tqeVar2);
            }
        }
        return tqeVar;
    }

    @Override // pk9
    public final void accept(Object obj, Object obj2) {
        ove oveVar = (ove) ((c0g) obj).k();
        zhe zheVar = new zhe((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = p0e.a;
        obtain.writeStrongBinder(zheVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            oveVar.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // wvd
    public final byte[] c(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }
}
