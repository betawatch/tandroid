// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ocf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hv2 b;

    public ocf(hv2 hv2Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(hv2Var);
                this.b = hv2Var;
                break;
            default:
                Objects.requireNonNull(hv2Var);
                this.b = hv2Var;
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
        hv2 hv2Var = this.b;
        switch (b) {
            case 0:
                sg8 sg8Var = (sg8) hv2Var.a;
                qfa qfaVar = (qfa) sg8Var.b;
                p6h p6hVar = (p6h) sg8Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = p6hVar.R();
                    brf.b(R, bundle);
                    p6hVar.V(R, 2);
                    xrf.b(bundle, null);
                    Parcel Q = p6hVar.Q(p6hVar.R(), 8);
                    ax5 T = h68.T(Q.readStrongBinder());
                    Q.recycle();
                    sg8Var.d = (View) h68.U(T);
                    qfaVar.removeAllViews();
                    qfaVar.addView((View) sg8Var.d);
                    break;
                } catch (RemoteException e) {
                    j9f.j(e);
                    return;
                }
            default:
                sg8 sg8Var2 = (sg8) hv2Var.a;
                sg8Var2.getClass();
                try {
                    p6h p6hVar2 = (p6h) sg8Var2.c;
                    p6hVar2.V(p6hVar2.R(), 3);
                    break;
                } catch (RemoteException e2) {
                    j9f.j(e2);
                }
        }
    }
}
