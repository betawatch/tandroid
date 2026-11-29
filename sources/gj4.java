// default package

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class gj4 extends ch3 {
    public final Handler B0 = new Handler(Looper.getMainLooper());
    public final e14 C0 = new e14(this, 4);
    public mk0 D0;
    public int E0;
    public int F0;
    public ImageView G0;
    public TextView H0;

    @Override // jq4
    public final void E() {
        this.V = true;
        this.B0.removeCallbacksAndMessages(null);
    }

    @Override // jq4
    public final void F() {
        this.V = true;
        mk0 mk0Var = this.D0;
        mk0Var.w = 0;
        mk0Var.d(1);
        mk0 mk0Var2 = this.D0;
        String q = q(R.string.fingerprint_dialog_touch_sensor);
        vl7 vl7Var = mk0Var2.y;
        if (vl7Var == null) {
            vl7Var = new vl7();
            mk0Var2.y = vl7Var;
        }
        mk0.f(vl7Var, q);
    }

    @Override // ch3
    public final Dialog P() {
        ee eeVar = new ee(K(), (byte) 0);
        ik0 ik0Var = this.D0.d;
        String str = null;
        String str2 = ik0Var != null ? ik0Var.a : null;
        qd qdVar = (qd) eeVar.c;
        qdVar.d = str2;
        View inflate = LayoutInflater.from(qdVar.a).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            this.D0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            ik0 ik0Var2 = this.D0.d;
            String str3 = ik0Var2 != null ? ik0Var2.b : null;
            if (TextUtils.isEmpty(str3)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(str3);
            }
        }
        this.G0 = (ImageView) inflate.findViewById(R.id.fingerprint_icon);
        this.H0 = (TextView) inflate.findViewById(R.id.fingerprint_error);
        if (xud.b(this.D0.c())) {
            str = q(R.string.confirm_device_credential_password);
        } else {
            mk0 mk0Var = this.D0;
            String str4 = mk0Var.i;
            if (str4 != null) {
                str = str4;
            } else {
                ik0 ik0Var3 = mk0Var.d;
                if (ik0Var3 != null && (str = ik0Var3.c) == null) {
                    str = "";
                }
            }
        }
        lk0 lk0Var = new lk0(this);
        qdVar.f = str;
        qdVar.g = lk0Var;
        qdVar.k = inflate;
        je a0 = eeVar.a0();
        a0.setCanceledOnTouchOutside(false);
        return a0;
    }

    public final int Q(int i) {
        Context n = n();
        mq4 k = k();
        if (n == null || k == null) {
            Log.w("FingerprintFragment", "Unable to get themed color. Context or activity is null.");
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        n.getTheme().resolveAttribute(i, typedValue, true);
        TypedArray obtainStyledAttributes = k.obtainStyledAttributes(typedValue.data, new int[]{i});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        return color;
    }

    @Override // ch3, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        mk0 mk0Var = this.D0;
        vl7 vl7Var = mk0Var.v;
        if (vl7Var == null) {
            vl7Var = new vl7();
            mk0Var.v = vl7Var;
        }
        mk0.f(vl7Var, Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ch3, jq4
    public final void z(Bundle bundle) {
        super.z(bundle);
        mq4 k = k();
        Object[] objArr = 0;
        if (k != null) {
            mk0 mk0Var = (mk0) new et8(k).j(mk0.class);
            this.D0 = mk0Var;
            vl7 vl7Var = mk0Var.x;
            if (vl7Var == null) {
                vl7Var = new vl7();
                mk0Var.x = vl7Var;
            }
            vl7Var.d(this, new dj4((Object) this, (byte) (objArr == true ? 1 : 0)));
            mk0 mk0Var2 = this.D0;
            vl7 vl7Var2 = mk0Var2.y;
            if (vl7Var2 == null) {
                vl7Var2 = new vl7();
                mk0Var2.y = vl7Var2;
            }
            vl7Var2.d(this, new tk3((Object) this, (byte) 3));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.E0 = Q(fj4.a());
        } else {
            Context n = n();
            this.E0 = n != null ? n.getColor(R.color.biometric_error_color) : 0;
        }
        this.F0 = Q(android.R.attr.textColorSecondary);
    }
}
