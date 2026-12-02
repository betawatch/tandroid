// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class mdd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o3c b;

    public mdd(o3c o3cVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(o3cVar);
                this.b = o3cVar;
                break;
            default:
                Objects.requireNonNull(o3cVar);
                this.b = o3cVar;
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
        o3c o3cVar = this.b;
        switch (b) {
            case 0:
                ys9 ys9Var = (ys9) o3cVar.b;
                eu euVar = (eu) ys9Var.b;
                s7f s7fVar = (s7f) ys9Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = s7fVar.R();
                    csd.b(R, bundle);
                    s7fVar.V(R, 2);
                    ysd.b(bundle, null);
                    Parcel Q = s7fVar.Q(s7fVar.R(), 8);
                    vo5 T = zv7.T(Q.readStrongBinder());
                    Q.recycle();
                    ys9Var.d = (View) zv7.U(T);
                    euVar.removeAllViews();
                    euVar.addView((View) ys9Var.d);
                    break;
                } catch (RemoteException e) {
                    h7d.k(e);
                    return;
                }
            default:
                ys9 ys9Var2 = (ys9) o3cVar.b;
                ys9Var2.getClass();
                try {
                    s7f s7fVar2 = (s7f) ys9Var2.c;
                    s7fVar2.V(s7fVar2.R(), 3);
                    break;
                } catch (RemoteException e2) {
                    h7d.k(e2);
                }
        }
    }
}
