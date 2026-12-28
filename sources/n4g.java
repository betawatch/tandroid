// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class n4g {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ts2 b;

    public n4g(ts2 ts2Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(ts2Var);
                this.b = ts2Var;
                break;
            default:
                Objects.requireNonNull(ts2Var);
                this.b = ts2Var;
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
        ts2 ts2Var = this.b;
        switch (b) {
            case 0:
                y7g y7gVar = (y7g) ts2Var.a;
                u6a u6aVar = (u6a) y7gVar.b;
                lyh lyhVar = (lyh) y7gVar.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = lyhVar.R();
                    yig.b(R, bundle);
                    lyhVar.V(R, 2);
                    ujg.b(bundle, null);
                    Parcel Q = lyhVar.Q(lyhVar.R(), 8);
                    nr5 T = oz7.T(Q.readStrongBinder());
                    Q.recycle();
                    y7gVar.d = (View) oz7.U(T);
                    u6aVar.removeAllViews();
                    u6aVar.addView((View) y7gVar.d);
                    break;
                } catch (RemoteException e) {
                    i1g.i(e);
                    return;
                }
            default:
                y7g y7gVar2 = (y7g) ts2Var.a;
                y7gVar2.getClass();
                try {
                    lyh lyhVar2 = (lyh) y7gVar2.c;
                    lyhVar2.V(lyhVar2.R(), 3);
                    break;
                } catch (RemoteException e2) {
                    i1g.i(e2);
                }
        }
    }
}
