// default package

import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class csd implements lsd, ruf, si9 {
    public static final jne a(Object obj, Object obj2) {
        jne jneVar = (jne) obj;
        jne jneVar2 = (jne) obj2;
        if (!jneVar2.isEmpty()) {
            if (!jneVar.a) {
                if (jneVar.isEmpty()) {
                    jneVar = new jne();
                } else {
                    jne jneVar3 = new jne(jneVar);
                    jneVar3.a = true;
                    jneVar = jneVar3;
                }
            }
            jneVar.c();
            if (!jneVar2.isEmpty()) {
                jneVar.putAll(jneVar2);
            }
        }
        return jneVar;
    }

    @Override // si9
    public final void accept(Object obj, Object obj2) {
        ese eseVar = (ese) ((swf) obj).k();
        oee oeeVar = new oee((TaskCompletionSource) obj2, (byte) 2);
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        int i = cxd.a;
        obtain.writeStrongBinder(oeeVar);
        Parcel obtain2 = Parcel.obtain();
        try {
            eseVar.a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain.recycle();
            obtain2.recycle();
        }
    }

    @Override // lsd
    public final byte[] c(int i, int i2, byte[] bArr) {
        return Arrays.copyOfRange(bArr, i, i2 + i);
    }
}
