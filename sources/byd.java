// default package

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class byd extends s25 {
    public final vqa F;
    public final vqa G;
    public final vqa H;

    public byd(df4 df4Var, z25 z25Var, a35 a35Var, Context context, Looper looper) {
        super(23, df4Var, z25Var, a35Var, context, looper);
        this.F = new vqa(0);
        this.G = new vqa(0);
        this.H = new vqa(0);
    }

    @Override // sg0
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof idf ? (idf) queryLocalInterface : new idf(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", (byte) 5);
    }

    @Override // sg0
    public final ga4[] f() {
        return fvd.a;
    }

    @Override // sg0
    public final int i() {
        return 11717000;
    }

    @Override // sg0
    public final String l() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // sg0
    public final String n() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // sg0
    public final void t(int i) {
        super.t(i);
        synchronized (this.F) {
            this.F.clear();
        }
        synchronized (this.G) {
            this.G.clear();
        }
        synchronized (this.H) {
            this.H.clear();
        }
    }

    @Override // sg0
    public final boolean x() {
        return true;
    }
}
