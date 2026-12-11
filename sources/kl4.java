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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class kl4 extends ci3 {
    public final Handler B0 = new Handler(Looper.getMainLooper());
    public final ow3 C0 = new ow3(this, 6);
    public wk0 D0;
    public int E0;
    public int F0;
    public ImageView G0;
    public TextView H0;

    @Override // os4
    public final void E() {
        this.V = true;
        this.B0.removeCallbacksAndMessages(null);
    }

    @Override // os4
    public final void F() {
        this.V = true;
        wk0 wk0Var = this.D0;
        wk0Var.w = 0;
        wk0Var.d(1);
        wk0 wk0Var2 = this.D0;
        String q = q(R.string.fingerprint_dialog_touch_sensor);
        dp7 dp7Var = wk0Var2.y;
        if (dp7Var == null) {
            dp7Var = new dp7();
            wk0Var2.y = dp7Var;
        }
        wk0.f(dp7Var, q);
    }

    @Override // ci3
    public final Dialog P() {
        pd pdVar = new pd(K(), (byte) 0);
        sk0 sk0Var = this.D0.d;
        String str = null;
        String str2 = sk0Var != null ? sk0Var.a : null;
        ad adVar = (ad) pdVar.c;
        adVar.d = str2;
        View inflate = LayoutInflater.from(adVar.a).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            this.D0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            sk0 sk0Var2 = this.D0.d;
            String str3 = sk0Var2 != null ? sk0Var2.b : null;
            if (TextUtils.isEmpty(str3)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(str3);
            }
        }
        this.G0 = (ImageView) inflate.findViewById(R.id.fingerprint_icon);
        this.H0 = (TextView) inflate.findViewById(R.id.fingerprint_error);
        if (j1e.b(this.D0.c())) {
            str = q(R.string.confirm_device_credential_password);
        } else {
            wk0 wk0Var = this.D0;
            String str4 = wk0Var.i;
            if (str4 != null) {
                str = str4;
            } else {
                sk0 sk0Var3 = wk0Var.d;
                if (sk0Var3 != null && (str = sk0Var3.c) == null) {
                    str = "";
                }
            }
        }
        vk0 vk0Var = new vk0(this);
        adVar.f = str;
        adVar.g = vk0Var;
        adVar.k = inflate;
        de a0 = pdVar.a0();
        a0.setCanceledOnTouchOutside(false);
        return a0;
    }

    public final int Q(int i) {
        Context n = n();
        rs4 k = k();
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

    @Override // ci3, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        wk0 wk0Var = this.D0;
        dp7 dp7Var = wk0Var.v;
        if (dp7Var == null) {
            dp7Var = new dp7();
            wk0Var.v = dp7Var;
        }
        wk0.f(dp7Var, Boolean.TRUE);
    }

    @Override // ci3, os4
    public final void z(Bundle bundle) {
        super.z(bundle);
        rs4 k = k();
        if (k != null) {
            wk0 wk0Var = (wk0) new uj9(k).k(wk0.class);
            this.D0 = wk0Var;
            dp7 dp7Var = wk0Var.x;
            if (dp7Var == null) {
                dp7Var = new dp7();
                wk0Var.x = dp7Var;
            }
            dp7Var.d(this, new dd3((Object) this, (byte) 6));
            wk0 wk0Var2 = this.D0;
            dp7 dp7Var2 = wk0Var2.y;
            if (dp7Var2 == null) {
                dp7Var2 = new dp7();
                wk0Var2.y = dp7Var2;
            }
            dp7Var2.d(this, new fj4((Object) this, (byte) 1));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.E0 = Q(jl4.a());
        } else {
            Context n = n();
            this.E0 = n != null ? n.getColor(R.color.biometric_error_color) : 0;
        }
        this.F0 = Q(android.R.attr.textColorSecondary);
    }
}
