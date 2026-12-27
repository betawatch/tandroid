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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class pq4 extends am3 {
    public final Handler E0 = new Handler(Looper.getMainLooper());
    public final u04 F0 = new u04(this, 6);
    public em0 G0;
    public int H0;
    public int I0;
    public ImageView J0;
    public TextView K0;

    @Override // yx4
    public final void E() {
        this.Y = true;
        this.E0.removeCallbacksAndMessages(null);
    }

    @Override // yx4
    public final void F() {
        this.Y = true;
        em0 em0Var = this.G0;
        em0Var.w = 0;
        em0Var.d(1);
        em0 em0Var2 = this.G0;
        String q = q(R.string.fingerprint_dialog_touch_sensor);
        lx7 lx7Var = em0Var2.y;
        if (lx7Var == null) {
            lx7Var = new lx7();
            em0Var2.y = lx7Var;
        }
        em0.f(lx7Var, q);
    }

    @Override // am3
    public final Dialog P() {
        re reVar = new re(K());
        am0 am0Var = this.G0.d;
        String str = null;
        String str2 = am0Var != null ? am0Var.a : null;
        ce ceVar = (ce) reVar.c;
        ceVar.d = str2;
        View inflate = LayoutInflater.from(ceVar.a).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            this.G0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            am0 am0Var2 = this.G0.d;
            String str3 = am0Var2 != null ? am0Var2.b : null;
            if (TextUtils.isEmpty(str3)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(str3);
            }
        }
        this.J0 = (ImageView) inflate.findViewById(R.id.fingerprint_icon);
        this.K0 = (TextView) inflate.findViewById(R.id.fingerprint_error);
        if (b0g.b(this.G0.c())) {
            str = q(R.string.confirm_device_credential_password);
        } else {
            em0 em0Var = this.G0;
            String str4 = em0Var.i;
            if (str4 != null) {
                str = str4;
            } else {
                am0 am0Var3 = em0Var.d;
                if (am0Var3 != null && (str = am0Var3.c) == null) {
                    str = "";
                }
            }
        }
        dm0 dm0Var = new dm0(this);
        ceVar.f = str;
        ceVar.g = dm0Var;
        ceVar.k = inflate;
        ef f0 = reVar.f0();
        f0.setCanceledOnTouchOutside(false);
        return f0;
    }

    public final int Q(int i) {
        Context n = n();
        by4 k = k();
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

    @Override // am3, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        em0 em0Var = this.G0;
        lx7 lx7Var = em0Var.v;
        if (lx7Var == null) {
            lx7Var = new lx7();
            em0Var.v = lx7Var;
        }
        em0.f(lx7Var, Boolean.TRUE);
    }

    @Override // am3, yx4
    public final void z(Bundle bundle) {
        super.z(bundle);
        by4 k = k();
        if (k != null) {
            em0 em0Var = (em0) new qs8(k).V0(em0.class);
            this.G0 = em0Var;
            lx7 lx7Var = em0Var.x;
            if (lx7Var == null) {
                lx7Var = new lx7();
                em0Var.x = lx7Var;
            }
            lx7Var.d(this, new hk3((Object) this, (byte) 7));
            em0 em0Var2 = this.G0;
            lx7 lx7Var2 = em0Var2.y;
            if (lx7Var2 == null) {
                lx7Var2 = new lx7();
                em0Var2.y = lx7Var2;
            }
            lx7Var2.d(this, new bl3((Object) this, (byte) 3));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.H0 = Q(oq4.a());
        } else {
            Context n = n();
            this.H0 = n != null ? n.getColor(R.color.biometric_error_color) : 0;
        }
        this.I0 = Q(android.R.attr.textColorSecondary);
    }
}
