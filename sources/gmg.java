// default package

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public final class gmg extends cj0 {
    public final u3g q;

    public gmg(u3g u3gVar, icf icfVar) {
        super(in2.j, icfVar);
        this.q = u3gVar;
    }

    @Override // cj0
    public final void n(rb5 rb5Var) {
        u3g u3gVar = this.q;
        exg exgVar = (exg) rb5Var;
        zrg zrgVar = new zrg(this);
        try {
            ymg ymgVar = u3gVar.r;
            int c = ymgVar.c();
            byte[] bArr = new byte[c];
            seg.b(ymgVar, bArr, c);
            u3gVar.b = bArr;
            ofh ofhVar = (ofh) exgVar.k();
            Parcel obtain = Parcel.obtain();
            obtain.writeInterfaceToken("com.google.android.gms.clearcut.internal.IClearcutLoggerService");
            int i = tqf.a;
            obtain.writeStrongBinder(zrgVar);
            obtain.writeInt(1);
            u3gVar.writeToParcel(obtain, 0);
            try {
                ofhVar.a.transact(1, obtain, null, 1);
            } finally {
                obtain.recycle();
            }
        } catch (RuntimeException e) {
            Log.e("ClearcutLoggerApiImpl", "derived ClearcutLogger.MessageProducer ", e);
            o(new Status(10, "MessageProducer", null, null));
        }
    }
}
