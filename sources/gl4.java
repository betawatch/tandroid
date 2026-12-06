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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class gl4 extends xh3 {
    public final Handler B0 = new Handler(Looper.getMainLooper());
    public final lw3 C0 = new lw3(this, 6);
    public qk0 D0;
    public int E0;
    public int F0;
    public ImageView G0;
    public TextView H0;

    @Override // ks4
    public final void E() {
        this.V = true;
        this.B0.removeCallbacksAndMessages(null);
    }

    @Override // ks4
    public final void F() {
        this.V = true;
        qk0 qk0Var = this.D0;
        qk0Var.w = 0;
        qk0Var.d(1);
        qk0 qk0Var2 = this.D0;
        String q = q(R.string.fingerprint_dialog_touch_sensor);
        jo7 jo7Var = qk0Var2.y;
        if (jo7Var == null) {
            jo7Var = new jo7();
            qk0Var2.y = jo7Var;
        }
        qk0.f(jo7Var, q);
    }

    @Override // xh3
    public final Dialog P() {
        rd rdVar = new rd(K(), (byte) 0);
        mk0 mk0Var = this.D0.d;
        String str = null;
        String str2 = mk0Var != null ? mk0Var.a : null;
        ad adVar = (ad) rdVar.c;
        adVar.d = str2;
        View inflate = LayoutInflater.from(adVar.a).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            this.D0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            mk0 mk0Var2 = this.D0.d;
            String str3 = mk0Var2 != null ? mk0Var2.b : null;
            if (TextUtils.isEmpty(str3)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(str3);
            }
        }
        this.G0 = (ImageView) inflate.findViewById(R.id.fingerprint_icon);
        this.H0 = (TextView) inflate.findViewById(R.id.fingerprint_error);
        if (x0e.b(this.D0.c())) {
            str = q(R.string.confirm_device_credential_password);
        } else {
            qk0 qk0Var = this.D0;
            String str4 = qk0Var.i;
            if (str4 != null) {
                str = str4;
            } else {
                mk0 mk0Var3 = qk0Var.d;
                if (mk0Var3 != null && (str = mk0Var3.c) == null) {
                    str = "";
                }
            }
        }
        pk0 pk0Var = new pk0(this);
        adVar.f = str;
        adVar.g = pk0Var;
        adVar.k = inflate;
        xd a0 = rdVar.a0();
        a0.setCanceledOnTouchOutside(false);
        return a0;
    }

    public final int Q(int i) {
        Context n = n();
        ns4 k = k();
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

    @Override // xh3, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        qk0 qk0Var = this.D0;
        jo7 jo7Var = qk0Var.v;
        if (jo7Var == null) {
            jo7Var = new jo7();
            qk0Var.v = jo7Var;
        }
        qk0.f(jo7Var, Boolean.TRUE);
    }

    @Override // xh3, ks4
    public final void z(Bundle bundle) {
        super.z(bundle);
        ns4 k = k();
        if (k != null) {
            qk0 qk0Var = (qk0) new sg9(k).i(qk0.class);
            this.D0 = qk0Var;
            jo7 jo7Var = qk0Var.x;
            if (jo7Var == null) {
                jo7Var = new jo7();
                qk0Var.x = jo7Var;
            }
            jo7Var.d(this, new ad3((Object) this, (byte) 6));
            qk0 qk0Var2 = this.D0;
            jo7 jo7Var2 = qk0Var2.y;
            if (jo7Var2 == null) {
                jo7Var2 = new jo7();
                qk0Var2.y = jo7Var2;
            }
            jo7Var2.d(this, new bu9((Object) this, (byte) 27));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.E0 = Q(fl4.a());
        } else {
            Context n = n();
            this.E0 = n != null ? n.getColor(R.color.biometric_error_color) : 0;
        }
        this.F0 = Q(android.R.attr.textColorSecondary);
    }
}
