// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ldd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n3c b;

    public ldd(n3c n3cVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(n3cVar);
                this.b = n3cVar;
                break;
            default:
                Objects.requireNonNull(n3cVar);
                this.b = n3cVar;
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
        n3c n3cVar = this.b;
        switch (b) {
            case 0:
                xs9 xs9Var = (xs9) n3cVar.b;
                eu euVar = (eu) xs9Var.b;
                r7f r7fVar = (r7f) xs9Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = r7fVar.R();
                    bsd.b(R, bundle);
                    r7fVar.V(R, 2);
                    xsd.b(bundle, null);
                    Parcel Q = r7fVar.Q(r7fVar.R(), 8);
                    uo5 T = yv7.T(Q.readStrongBinder());
                    Q.recycle();
                    xs9Var.d = (View) yv7.U(T);
                    euVar.removeAllViews();
                    euVar.addView((View) xs9Var.d);
                    break;
                } catch (RemoteException e) {
                    g7d.k(e);
                    return;
                }
            default:
                xs9 xs9Var2 = (xs9) n3cVar.b;
                xs9Var2.getClass();
                try {
                    r7f r7fVar2 = (r7f) xs9Var2.c;
                    r7fVar2.V(r7fVar2.R(), 3);
                    break;
                } catch (RemoteException e2) {
                    g7d.k(e2);
                }
        }
    }
}
