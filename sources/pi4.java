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
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class pi4 extends kg3 {
    public final Handler E0 = new Handler(Looper.getMainLooper());
    public final zq3 F0 = new zq3(this, 10);
    public cl0 G0;
    public int H0;
    public int I0;
    public ImageView J0;
    public TextView K0;

    @Override // sp4
    public final void E() {
        this.Y = true;
        this.E0.removeCallbacksAndMessages(null);
    }

    @Override // sp4
    public final void F() {
        this.Y = true;
        cl0 cl0Var = this.G0;
        cl0Var.w = 0;
        cl0Var.d(1);
        cl0 cl0Var2 = this.G0;
        String q = q(R.string.fingerprint_dialog_touch_sensor);
        sk7 sk7Var = cl0Var2.y;
        if (sk7Var == null) {
            sk7Var = new sk7();
            cl0Var2.y = sk7Var;
        }
        cl0.f(sk7Var, q);
    }

    @Override // kg3
    public final Dialog P() {
        pe peVar = new pe(K());
        yk0 yk0Var = this.G0.d;
        String str = null;
        String str2 = yk0Var != null ? yk0Var.a : null;
        ae aeVar = (ae) peVar.c;
        aeVar.f = str2;
        View inflate = LayoutInflater.from((ContextThemeWrapper) aeVar.c).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            this.G0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            yk0 yk0Var2 = this.G0.d;
            String str3 = yk0Var2 != null ? yk0Var2.b : null;
            if (TextUtils.isEmpty(str3)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(str3);
            }
        }
        this.J0 = (ImageView) inflate.findViewById(R.id.fingerprint_icon);
        this.K0 = (TextView) inflate.findViewById(R.id.fingerprint_error);
        if (t1h.b(this.G0.c())) {
            str = q(R.string.confirm_device_credential_password);
        } else {
            cl0 cl0Var = this.G0;
            String str4 = cl0Var.i;
            if (str4 != null) {
                str = str4;
            } else {
                yk0 yk0Var3 = cl0Var.d;
                if (yk0Var3 != null && (str = yk0Var3.c) == null) {
                    str = "";
                }
            }
        }
        bl0 bl0Var = new bl0(this, (byte) 1);
        aeVar.g = str;
        aeVar.j = bl0Var;
        aeVar.i = inflate;
        cf E = peVar.E();
        E.setCanceledOnTouchOutside(false);
        return E;
    }

    public final int Q(int i) {
        Context n = n();
        vp4 k = k();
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

    @Override // kg3, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        cl0 cl0Var = this.G0;
        sk7 sk7Var = cl0Var.v;
        if (sk7Var == null) {
            sk7Var = new sk7();
            cl0Var.v = sk7Var;
        }
        cl0.f(sk7Var, Boolean.TRUE);
    }

    @Override // kg3, sp4
    public final void z(Bundle bundle) {
        super.z(bundle);
        vp4 k = k();
        if (k != null) {
            cl0 cl0Var = (cl0) new pqf(k).a(cl0.class);
            this.G0 = cl0Var;
            sk7 sk7Var = cl0Var.x;
            if (sk7Var == null) {
                sk7Var = new sk7();
                cl0Var.x = sk7Var;
            }
            sk7Var.d(this, new ya3((Object) this, (byte) 7));
            cl0 cl0Var2 = this.G0;
            sk7 sk7Var2 = cl0Var2.y;
            if (sk7Var2 == null) {
                sk7Var2 = new sk7();
                cl0Var2.y = sk7Var2;
            }
            sk7Var2.d(this, new o53((Object) this, (byte) 9));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.H0 = Q(oi4.a());
        } else {
            Context n = n();
            this.H0 = n != null ? n.getColor(R.color.biometric_error_color) : 0;
        }
        this.I0 = Q(android.R.attr.textColorSecondary);
    }
}
