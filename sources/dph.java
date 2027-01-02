// default package

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public final class dph extends ci0 {
    public final r6h q;

    public dph(r6h r6hVar, nfg nfgVar) {
        super(mi2.j, nfgVar);
        this.q = r6hVar;
    }

    @Override // ci0
    public final void n(a35 a35Var) {
        r6h r6hVar = this.q;
        b0i b0iVar = (b0i) a35Var;
        wuh wuhVar = new wuh(this);
        try {
            vph vphVar = r6hVar.r;
            int c = vphVar.c();
            byte[] bArr = new byte[c];
            qhh.b(vphVar, bArr, c);
            r6hVar.b = bArr;
            lii liiVar = (lii) b0iVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = stg.a;
            obtain.writeStrongBinder(wuhVar);
            obtain.writeInt(1);
            r6hVar.writeToParcel(obtain, 0);
            try {
                liiVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
