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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class am3 extends yx4 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public boolean A0;
    public boolean B0;
    public boolean C0;
    public Handler o0;
    public boolean x0;
    public Dialog z0;
    public final o1 p0 = new o1(this, 22);
    public final xl3 q0 = new xl3(this);
    public final yl3 r0 = new yl3(this, 0);
    public int s0 = 0;
    public int t0 = 0;
    public boolean u0 = true;
    public boolean v0 = true;
    public int w0 = -1;
    public final xv6 y0 = new xv6(this);
    public boolean D0 = false;

    @Override // yx4
    public final void B() {
        this.Y = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            this.A0 = true;
            dialog.setOnDismissListener(null);
            this.z0.dismiss();
            if (!this.B0) {
                onDismiss(this.z0);
            }
            this.z0 = null;
            this.D0 = false;
        }
    }

    @Override // yx4
    public final void C() {
        this.Y = true;
        if (!this.C0 && !this.B0) {
            this.B0 = true;
        }
        this.i0.h(this.y0);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0042 A[Catch: all -> 0x0067, TryCatch #0 {all -> 0x0067, blocks: (B:10:0x0017, B:12:0x0023, B:17:0x002c, B:19:0x0032, B:20:0x003a, B:22:0x0042, B:23:0x0049, B:25:0x0037, B:26:0x0061), top: B:9:0x0017 }] */
    @Override // yx4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LayoutInflater D(Bundle bundle) {
        Context n;
        LayoutInflater D = super.D(bundle);
        boolean z = this.v0;
        if (z && !this.x0) {
            if (z && !this.D0) {
                try {
                    this.x0 = true;
                    Dialog P = P();
                    this.z0 = P;
                    if (this.v0) {
                        int i = this.s0;
                        if (i != 1 && i != 2) {
                            if (i == 3) {
                                Window window = P.getWindow();
                                if (window != null) {
                                    window.addFlags(24);
                                }
                            }
                            n = n();
                            if (n instanceof Activity) {
                                this.z0.setOwnerActivity((Activity) n);
                            }
                            this.z0.setCancelable(this.u0);
                            this.z0.setOnCancelListener(this.q0);
                            this.z0.setOnDismissListener(this.r0);
                            this.D0 = true;
                        }
                        P.requestWindowFeature(1);
                        n = n();
                        if (n instanceof Activity) {
                        }
                        this.z0.setCancelable(this.u0);
                        this.z0.setOnCancelListener(this.q0);
                        this.z0.setOnDismissListener(this.r0);
                        this.D0 = true;
                    } else {
                        this.z0 = null;
                    }
                } finally {
                    this.x0 = false;
                }
            }
            if (bz4.K(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.z0;
            if (dialog != null) {
                return D.cloneInContext(dialog.getContext());
            }
        } else if (bz4.K(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.v0) {
                Log.d("FragmentManager", "mShowsDialog = false: ".concat(str));
                return D;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: ".concat(str));
        }
        return D;
    }

    @Override // yx4
    public final void G(Bundle bundle) {
        Dialog dialog = this.z0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i = this.s0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.t0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.u0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.v0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.w0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // yx4
    public final void H() {
        this.Y = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            this.A0 = false;
            dialog.show();
            View decorView = this.z0.getWindow().getDecorView();
            decorView.getClass();
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // yx4
    public void I() {
        this.Y = true;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // yx4
    public final void J(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.J(layoutInflater, viewGroup, bundle);
        if (this.z0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.z0.onRestoreInstanceState(bundle2);
    }

    public final void O(boolean z) {
        if (this.B0) {
            return;
        }
        this.B0 = true;
        this.C0 = false;
        Dialog dialog = this.z0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.z0.dismiss();
            if (!z) {
                if (Looper.myLooper() == this.o0.getLooper()) {
                    onDismiss(this.z0);
                } else {
                    this.o0.post(this.p0);
                }
            }
        }
        this.A0 = true;
        if (this.w0 < 0) {
            cg0 cg0Var = new cg0(p());
            cg0Var.o = true;
            cg0Var.h(this);
            cg0Var.e(true, true);
            return;
        }
        bz4 p = p();
        int i = this.w0;
        if (i < 0) {
            po6.j(ayb.i(i, "Bad id: "));
        } else {
            p.y(new zy4(p, i), true);
            this.w0 = -1;
        }
    }

    public Dialog P() {
        if (bz4.K(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new cv2(K(), this.t0);
    }

    @Override // yx4
    public final evg h() {
        return new zl3(this, new zl3(this));
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.A0) {
            return;
        }
        if (bz4.K(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        O(true);
    }

    @Override // yx4
    public final void w() {
        this.Y = true;
    }

    @Override // yx4
    public final void y(Context context) {
        Object obj;
        super.y(context);
        lx7 lx7Var = this.i0;
        lx7Var.getClass();
        lx7.a("observeForever");
        xv6 xv6Var = this.y0;
        rm6 rm6Var = new rm6(lx7Var, xv6Var);
        gaa gaaVar = lx7Var.b;
        daa c = gaaVar.c(xv6Var);
        if (c != null) {
            obj = c.b;
        } else {
            daa daaVar = new daa(xv6Var, rm6Var);
            gaaVar.d++;
            daa daaVar2 = gaaVar.b;
            if (daaVar2 == null) {
                gaaVar.a = daaVar;
                gaaVar.b = daaVar;
            } else {
                daaVar2.c = daaVar;
                daaVar.d = daaVar2;
                gaaVar.b = daaVar;
            }
            obj = null;
        }
        tm6 tm6Var = (tm6) obj;
        if (tm6Var instanceof sm6) {
            po6.j("Cannot add the same observer with different lifecycles");
            return;
        }
        if (tm6Var == null) {
            rm6Var.a(true);
        }
        if (this.C0) {
            return;
        }
        this.B0 = false;
    }

    @Override // yx4
    public void z(Bundle bundle) {
        super.z(bundle);
        this.o0 = new Handler();
        this.v0 = this.S == 0;
        if (bundle != null) {
            this.s0 = bundle.getInt("android:style", 0);
            this.t0 = bundle.getInt("android:theme", 0);
            this.u0 = bundle.getBoolean("android:cancelable", true);
            this.v0 = bundle.getBoolean("android:showsDialog", this.v0);
            this.w0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }
}
