// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ded extends a15 {
    public final Context F;

    public ded(h15 h15Var, i15 i15Var, f0c f0cVar, Context context, Looper looper) {
        super(45, h15Var, i15Var, f0cVar, context, looper);
        this.F = context;
    }

    @Override // hg0
    public final /* bridge */ /* synthetic */ IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        return queryLocalInterface instanceof uje ? (uje) queryLocalInterface : new uje(iBinder);
    }

    @Override // hg0
    public final int i() {
        return 12200000;
    }

    @Override // hg0
    public final String l() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // hg0
    public final String n() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // hg0
    public final boolean x() {
        return true;
    }
}
