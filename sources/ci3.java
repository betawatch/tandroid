// default package

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class ci3 extends os4 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler l0;
    public boolean u0;
    public Dialog w0;
    public boolean x0;
    public boolean y0;
    public boolean z0;
    public final p1 m0 = new p1(this, 22);
    public final zh3 n0 = new zh3(this);
    public final ai3 o0 = new ai3(this, 0);
    public int p0 = 0;
    public int q0 = 0;
    public boolean r0 = true;
    public boolean s0 = true;
    public int t0 = -1;
    public final dd3 v0 = new dd3((Object) this, (byte) 1);
    public boolean A0 = false;

    @Override // os4
    public final void B() {
        this.V = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            this.x0 = true;
            dialog.setOnDismissListener(null);
            this.w0.dismiss();
            if (!this.y0) {
                onDismiss(this.w0);
            }
            this.w0 = null;
            this.A0 = false;
        }
    }

    @Override // os4
    public final void C() {
        this.V = true;
        if (!this.z0 && !this.y0) {
            this.y0 = true;
        }
        this.f0.h(this.v0);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0042 A[Catch: all -> 0x0067, TryCatch #0 {all -> 0x0067, blocks: (B:10:0x0017, B:12:0x0023, B:17:0x002c, B:19:0x0032, B:20:0x003a, B:22:0x0042, B:23:0x0049, B:25:0x0037, B:26:0x0061), top: B:9:0x0017 }] */
    @Override // os4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LayoutInflater D(Bundle bundle) {
        Context n;
        LayoutInflater D = super.D(bundle);
        boolean z = this.s0;
        if (z && !this.u0) {
            if (z && !this.A0) {
                try {
                    this.u0 = true;
                    Dialog P = P();
                    this.w0 = P;
                    if (this.s0) {
                        int i = this.p0;
                        if (i != 1 && i != 2) {
                            if (i == 3) {
                                Window window = P.getWindow();
                                if (window != null) {
                                    window.addFlags(24);
                                }
                            }
                            n = n();
                            if (n instanceof Activity) {
                                this.w0.setOwnerActivity((Activity) n);
                            }
                            this.w0.setCancelable(this.r0);
                            this.w0.setOnCancelListener(this.n0);
                            this.w0.setOnDismissListener(this.o0);
                            this.A0 = true;
                        }
                        P.requestWindowFeature(1);
                        n = n();
                        if (n instanceof Activity) {
                        }
                        this.w0.setCancelable(this.r0);
                        this.w0.setOnCancelListener(this.n0);
                        this.w0.setOnDismissListener(this.o0);
                        this.A0 = true;
                    } else {
                        this.w0 = null;
                    }
                } finally {
                    this.u0 = false;
                }
            }
            if (st4.K(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.w0;
            if (dialog != null) {
                return D.cloneInContext(dialog.getContext());
            }
        } else if (st4.K(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.s0) {
                Log.d("FragmentManager", "mShowsDialog = false: ".concat(str));
                return D;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: ".concat(str));
        }
        return D;
    }

    @Override // os4
    public final void G(Bundle bundle) {
        Dialog dialog = this.w0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i = this.p0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.q0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.r0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.s0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.t0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // os4
    public final void H() {
        this.V = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            this.x0 = false;
            dialog.show();
            View decorView = this.w0.getWindow().getDecorView();
            decorView.getClass();
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // os4
    public void I() {
        this.V = true;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // os4
    public final void J(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.J(layoutInflater, viewGroup, bundle);
        if (this.w0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.w0.onRestoreInstanceState(bundle2);
    }

    public final void O(boolean z) {
        if (this.y0) {
            return;
        }
        this.y0 = true;
        this.z0 = false;
        Dialog dialog = this.w0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.w0.dismiss();
            if (!z) {
                if (Looper.myLooper() == this.l0.getLooper()) {
                    onDismiss(this.w0);
                } else {
                    this.l0.post(this.m0);
                }
            }
        }
        this.x0 = true;
        if (this.t0 < 0) {
            se0 se0Var = new se0(p());
            se0Var.o = true;
            se0Var.h(this);
            se0Var.e(true, true);
            return;
        }
        st4 p = p();
        int i = this.t0;
        if (i < 0) {
            ih6.i(gp9.k(i, "Bad id: "));
        } else {
            p.y(new qt4(p, i), true);
            this.t0 = -1;
        }
    }

    public Dialog P() {
        if (st4.K(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new qs2(K(), this.q0);
    }

    @Override // os4
    public final gwe h() {
        return new bi3(this, new bi3(this));
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.x0) {
            return;
        }
        if (st4.K(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        O(true);
    }

    @Override // os4
    public final void w() {
        this.V = true;
    }

    @Override // os4
    public final void y(Context context) {
        Object obj;
        super.y(context);
        dp7 dp7Var = this.f0;
        dp7Var.getClass();
        dp7.a("observeForever");
        dd3 dd3Var = this.v0;
        kf6 kf6Var = new kf6(dp7Var, dd3Var);
        c0a c0aVar = dp7Var.b;
        zz9 h = c0aVar.h(dd3Var);
        if (h != null) {
            obj = h.b;
        } else {
            zz9 zz9Var = new zz9(dd3Var, kf6Var);
            c0aVar.d++;
            zz9 zz9Var2 = c0aVar.b;
            if (zz9Var2 == null) {
                c0aVar.a = zz9Var;
                c0aVar.b = zz9Var;
            } else {
                zz9Var2.c = zz9Var;
                zz9Var.d = zz9Var2;
                c0aVar.b = zz9Var;
            }
            obj = null;
        }
        mf6 mf6Var = (mf6) obj;
        if (mf6Var instanceof lf6) {
            ih6.i("Cannot add the same observer with different lifecycles");
            return;
        }
        if (mf6Var == null) {
            kf6Var.a(true);
        }
        if (this.z0) {
            return;
        }
        this.y0 = false;
    }

    @Override // os4
    public void z(Bundle bundle) {
        super.z(bundle);
        this.l0 = new Handler();
        this.s0 = this.P == 0;
        if (bundle != null) {
            this.p0 = bundle.getInt("android:style", 0);
            this.q0 = bundle.getInt("android:theme", 0);
            this.r0 = bundle.getBoolean("android:cancelable", true);
            this.s0 = bundle.getBoolean("android:showsDialog", this.s0);
            this.t0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }
}
