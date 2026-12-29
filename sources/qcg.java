// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class qcg extends q75 {
    public final Context F;

    public qcg(bi4 bi4Var, x75 x75Var, y75 y75Var, Context context, Looper looper) {
        super(45, bi4Var, x75Var, y75Var, context, looper);
        this.F = context;
    }

    @Override // hi0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof cih ? (cih) queryLocalInterface : new cih(iBinder);
    }

    @Override // hi0
    public final int i() {
        return 12200000;
    }

    @Override // hi0
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // hi0
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // hi0
    public final boolean x() {
        return true;
    }
}
