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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class uk4 extends sh3 {
    public final Handler B0 = new Handler(Looper.getMainLooper());
    public final gw3 C0 = new gw3(this, 6);
    public lk0 D0;
    public int E0;
    public int F0;
    public ImageView G0;
    public TextView H0;

    @Override // as4
    public final void E() {
        this.V = true;
        this.B0.removeCallbacksAndMessages(null);
    }

    @Override // as4
    public final void F() {
        this.V = true;
        lk0 lk0Var = this.D0;
        lk0Var.w = 0;
        lk0Var.d(1);
        lk0 lk0Var2 = this.D0;
        String q = q(R.string.fingerprint_dialog_touch_sensor);
        sn7 sn7Var = lk0Var2.y;
        if (sn7Var == null) {
            sn7Var = new sn7();
            lk0Var2.y = sn7Var;
        }
        lk0.f(sn7Var, q);
    }

    @Override // sh3
    public final Dialog P() {
        md mdVar = new md(K(), (byte) 0);
        hk0 hk0Var = this.D0.d;
        String str = null;
        String str2 = hk0Var != null ? hk0Var.a : null;
        yc ycVar = (yc) mdVar.c;
        ycVar.d = str2;
        View inflate = LayoutInflater.from(ycVar.a).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            this.D0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            hk0 hk0Var2 = this.D0.d;
            String str3 = hk0Var2 != null ? hk0Var2.b : null;
            if (TextUtils.isEmpty(str3)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(str3);
            }
        }
        this.G0 = (ImageView) inflate.findViewById(R.id.fingerprint_icon);
        this.H0 = (TextView) inflate.findViewById(R.id.fingerprint_error);
        if (dzd.b(this.D0.c())) {
            str = q(R.string.confirm_device_credential_password);
        } else {
            lk0 lk0Var = this.D0;
            String str4 = lk0Var.i;
            if (str4 != null) {
                str = str4;
            } else {
                hk0 hk0Var3 = lk0Var.d;
                if (hk0Var3 != null && (str = hk0Var3.c) == null) {
                    str = "";
                }
            }
        }
        kk0 kk0Var = new kk0(this);
        ycVar.f = str;
        ycVar.g = kk0Var;
        ycVar.k = inflate;
        rd b0 = mdVar.b0();
        b0.setCanceledOnTouchOutside(false);
        return b0;
    }

    public final int Q(int i) {
        Context n = n();
        ds4 k = k();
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

    @Override // sh3, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        lk0 lk0Var = this.D0;
        sn7 sn7Var = lk0Var.v;
        if (sn7Var == null) {
            sn7Var = new sn7();
            lk0Var.v = sn7Var;
        }
        lk0.f(sn7Var, Boolean.TRUE);
    }

    @Override // sh3, as4
    public final void z(Bundle bundle) {
        super.z(bundle);
        ds4 k = k();
        if (k != null) {
            lk0 lk0Var = (lk0) new yc9(k).m(lk0.class);
            this.D0 = lk0Var;
            sn7 sn7Var = lk0Var.x;
            if (sn7Var == null) {
                sn7Var = new sn7();
                lk0Var.x = sn7Var;
            }
            sn7Var.d(this, new oz3((Object) this, (byte) 3));
            lk0 lk0Var2 = this.D0;
            sn7 sn7Var2 = lk0Var2.y;
            if (sn7Var2 == null) {
                sn7Var2 = new sn7();
                lk0Var2.y = sn7Var2;
            }
            sn7Var2.d(this, new vu2(this));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.E0 = Q(tk4.a());
        } else {
            Context n = n();
            this.E0 = n != null ? n.getColor(R.color.biometric_error_color) : 0;
        }
        this.F0 = Q(android.R.attr.textColorSecondary);
    }
}
