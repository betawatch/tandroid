// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class sjd extends c45 {
    public final Context F;

    public sjd(ng4 ng4Var, j45 j45Var, k45 k45Var, Context context, Looper looper) {
        super(45, ng4Var, j45Var, k45Var, context, looper);
        this.F = context;
    }

    @Override // kh0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof jpe ? (jpe) queryLocalInterface : new jpe(iBinder);
    }

    @Override // kh0
    public final int i() {
        return 12200000;
    }

    @Override // kh0
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // kh0
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // kh0
    public final boolean x() {
        return true;
    }
}
