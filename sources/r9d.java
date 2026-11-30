// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class r9d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gr2 b;

    public r9d(gr2 gr2Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(gr2Var);
                this.b = gr2Var;
                break;
            default:
                Objects.requireNonNull(gr2Var);
                this.b = gr2Var;
                break;
        }
    }

    public final int a() {
        switch (this.a) {
            case 0:
                return 1;
            default:
                return 5;
        }
    }

    public final void b() {
        byte b = this.a;
        gr2 gr2Var = this.b;
        switch (b) {
            case 0:
                uq9 uq9Var = (uq9) gr2Var.a;
                st stVar = (st) uq9Var.b;
                y3f y3fVar = (y3f) uq9Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = y3fVar.R();
                    god.b(R, bundle);
                    y3fVar.V(R, 2);
                    cpd.b(bundle, null);
                    Parcel Q = y3fVar.Q(y3fVar.R(), 8);
                    zl5 T = ws7.T(Q.readStrongBinder());
                    Q.recycle();
                    uq9Var.d = (View) ws7.U(T);
                    stVar.removeAllViews();
                    stVar.addView((View) uq9Var.d);
                    break;
                } catch (RemoteException e) {
                    m6d.i(e);
                    return;
                }
            default:
                uq9 uq9Var2 = (uq9) gr2Var.a;
                uq9Var2.getClass();
                try {
                    y3f y3fVar2 = (y3f) uq9Var2.c;
                    y3fVar2.V(y3fVar2.R(), 3);
                    break;
                } catch (RemoteException e2) {
                    m6d.i(e2);
                }
        }
    }
}
