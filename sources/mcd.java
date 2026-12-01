// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class mcd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t2c b;

    public mcd(t2c t2cVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(t2cVar);
                this.b = t2cVar;
                break;
            default:
                Objects.requireNonNull(t2cVar);
                this.b = t2cVar;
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
        t2c t2cVar = this.b;
        switch (b) {
            case 0:
                gs9 gs9Var = (gs9) t2cVar.b;
                rt rtVar = (rt) gs9Var.b;
                s6f s6fVar = (s6f) gs9Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = s6fVar.R();
                    brd.b(R, bundle);
                    s6fVar.V(R, 2);
                    xrd.b(bundle, null);
                    Parcel Q = s6fVar.Q(s6fVar.R(), 8);
                    bo5 T = iv7.T(Q.readStrongBinder());
                    Q.recycle();
                    gs9Var.d = (View) iv7.U(T);
                    rtVar.removeAllViews();
                    rtVar.addView((View) gs9Var.d);
                    break;
                } catch (RemoteException e) {
                    s5d.k(e);
                    return;
                }
            default:
                gs9 gs9Var2 = (gs9) t2cVar.b;
                gs9Var2.getClass();
                try {
                    s6f s6fVar2 = (s6f) gs9Var2.c;
                    s6fVar2.V(s6fVar2.R(), 3);
                    break;
                } catch (RemoteException e2) {
                    s5d.k(e2);
                }
        }
    }
}
