// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tfg {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iq2 b;

    public tfg(iq2 iq2Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(iq2Var);
                this.b = iq2Var;
                break;
            default:
                Objects.requireNonNull(iq2Var);
                this.b = iq2Var;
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
        iq2 iq2Var = this.b;
        switch (b) {
            case 0:
                mlf mlfVar = (mlf) iq2Var.a;
                ey9 ey9Var = (ey9) mlfVar.b;
                n9i n9iVar = (n9i) mlfVar.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = n9iVar.R();
                    aug.b(R, bundle);
                    n9iVar.V(R, 2);
                    wug.b(bundle, null);
                    Parcel Q = n9iVar.Q(n9iVar.R(), 8);
                    lm5 T = xt7.T(Q.readStrongBinder());
                    Q.recycle();
                    mlfVar.d = (View) xt7.U(T);
                    ey9Var.removeAllViews();
                    ey9Var.addView((View) mlfVar.d);
                    break;
                } catch (RemoteException e) {
                    tag.k(e);
                    return;
                }
            default:
                mlf mlfVar2 = (mlf) iq2Var.a;
                mlfVar2.getClass();
                try {
                    n9i n9iVar2 = (n9i) mlfVar2.c;
                    n9iVar2.V(n9iVar2.R(), 3);
                    break;
                } catch (RemoteException e2) {
                    tag.k(e2);
                }
        }
    }
}
