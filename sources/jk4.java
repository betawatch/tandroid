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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class jk4 extends nh3 {
    public final Handler E0 = new Handler(Looper.getMainLooper());
    public final bt3 F0 = new bt3(this, 8);
    public el0 G0;
    public int H0;
    public int I0;
    public ImageView J0;
    public TextView K0;

    @Override // mr4
    public final void E() {
        this.Y = true;
        this.E0.removeCallbacksAndMessages(null);
    }

    @Override // mr4
    public final void F() {
        this.Y = true;
        el0 el0Var = this.G0;
        el0Var.w = 0;
        el0Var.d(1);
        el0 el0Var2 = this.G0;
        String q = q(R.string.fingerprint_dialog_touch_sensor);
        hn7 hn7Var = el0Var2.y;
        if (hn7Var == null) {
            hn7Var = new hn7();
            el0Var2.y = hn7Var;
        }
        el0.f(hn7Var, q);
    }

    @Override // nh3
    public final Dialog P() {
        pe peVar = new pe(K());
        al0 al0Var = this.G0.d;
        String str = null;
        String str2 = al0Var != null ? al0Var.a : null;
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
            al0 al0Var2 = this.G0.d;
            String str3 = al0Var2 != null ? al0Var2.b : null;
            if (TextUtils.isEmpty(str3)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(str3);
            }
        }
        this.J0 = (ImageView) inflate.findViewById(R.id.fingerprint_icon);
        this.K0 = (TextView) inflate.findViewById(R.id.fingerprint_error);
        if (a2h.b(this.G0.c())) {
            str = q(R.string.confirm_device_credential_password);
        } else {
            el0 el0Var = this.G0;
            String str4 = el0Var.i;
            if (str4 != null) {
                str = str4;
            } else {
                al0 al0Var3 = el0Var.d;
                if (al0Var3 != null && (str = al0Var3.c) == null) {
                    str = "";
                }
            }
        }
        dl0 dl0Var = new dl0(this, (byte) 1);
        aeVar.g = str;
        aeVar.j = dl0Var;
        aeVar.i = inflate;
        cf s = peVar.s();
        s.setCanceledOnTouchOutside(false);
        return s;
    }

    public final int Q(int i) {
        Context n = n();
        pr4 k = k();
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

    @Override // nh3, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        el0 el0Var = this.G0;
        hn7 hn7Var = el0Var.v;
        if (hn7Var == null) {
            hn7Var = new hn7();
            el0Var.v = hn7Var;
        }
        el0.f(hn7Var, Boolean.TRUE);
    }

    @Override // nh3, mr4
    public final void z(Bundle bundle) {
        super.z(bundle);
        pr4 k = k();
        if (k != null) {
            el0 el0Var = (el0) new w6b(k).b(el0.class);
            this.G0 = el0Var;
            hn7 hn7Var = el0Var.x;
            if (hn7Var == null) {
                hn7Var = new hn7();
                el0Var.x = hn7Var;
            }
            hn7Var.d(this, new lh3((Object) this, (byte) 4));
            el0 el0Var2 = this.G0;
            hn7 hn7Var2 = el0Var2.y;
            if (hn7Var2 == null) {
                hn7Var2 = new hn7();
                el0Var2.y = hn7Var2;
            }
            hn7Var2.d(this, new b93(this));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.H0 = Q(ik4.a());
        } else {
            Context n = n();
            this.H0 = n != null ? n.getColor(R.color.biometric_error_color) : 0;
        }
        this.I0 = Q(android.R.attr.textColorSecondary);
    }
}
