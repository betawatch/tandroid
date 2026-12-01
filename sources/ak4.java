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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class ak4 extends yg3 {
    public final Handler B0 = new Handler(Looper.getMainLooper());
    public final lv3 C0 = new lv3(this, 6);
    public xj0 D0;
    public int E0;
    public int F0;
    public ImageView G0;
    public TextView H0;

    @Override // fr4
    public final void E() {
        this.V = true;
        this.B0.removeCallbacksAndMessages(null);
    }

    @Override // fr4
    public final void F() {
        this.V = true;
        xj0 xj0Var = this.D0;
        xj0Var.w = 0;
        xj0Var.d(1);
        xj0 xj0Var2 = this.D0;
        String q = q(R.string.fingerprint_dialog_touch_sensor);
        cn7 cn7Var = xj0Var2.y;
        if (cn7Var == null) {
            cn7Var = new cn7();
            xj0Var2.y = cn7Var;
        }
        xj0.f(cn7Var, q);
    }

    @Override // yg3
    public final Dialog P() {
        dd ddVar = new dd(K(), (byte) 0);
        tj0 tj0Var = this.D0.d;
        String str = null;
        String str2 = tj0Var != null ? tj0Var.a : null;
        pc pcVar = (pc) ddVar.c;
        pcVar.d = str2;
        View inflate = LayoutInflater.from(pcVar.a).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            this.D0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            tj0 tj0Var2 = this.D0.d;
            String str3 = tj0Var2 != null ? tj0Var2.b : null;
            if (TextUtils.isEmpty(str3)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(str3);
            }
        }
        this.G0 = (ImageView) inflate.findViewById(R.id.fingerprint_icon);
        this.H0 = (TextView) inflate.findViewById(R.id.fingerprint_error);
        if (eyd.b(this.D0.c())) {
            str = q(R.string.confirm_device_credential_password);
        } else {
            xj0 xj0Var = this.D0;
            String str4 = xj0Var.i;
            if (str4 != null) {
                str = str4;
            } else {
                tj0 tj0Var3 = xj0Var.d;
                if (tj0Var3 != null && (str = tj0Var3.c) == null) {
                    str = "";
                }
            }
        }
        wj0 wj0Var = new wj0(this);
        pcVar.f = str;
        pcVar.g = wj0Var;
        pcVar.k = inflate;
        id b0 = ddVar.b0();
        b0.setCanceledOnTouchOutside(false);
        return b0;
    }

    public final int Q(int i) {
        Context n = n();
        ir4 k = k();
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

    @Override // yg3, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        xj0 xj0Var = this.D0;
        cn7 cn7Var = xj0Var.v;
        if (cn7Var == null) {
            cn7Var = new cn7();
            xj0Var.v = cn7Var;
        }
        xj0.f(cn7Var, Boolean.TRUE);
    }

    @Override // yg3, fr4
    public final void z(Bundle bundle) {
        super.z(bundle);
        ir4 k = k();
        if (k != null) {
            xj0 xj0Var = (xj0) new xm8(k).r(xj0.class);
            this.D0 = xj0Var;
            cn7 cn7Var = xj0Var.x;
            if (cn7Var == null) {
                cn7Var = new cn7();
                xj0Var.x = cn7Var;
            }
            cn7Var.d(this, new sq3(this));
            xj0 xj0Var2 = this.D0;
            cn7 cn7Var2 = xj0Var2.y;
            if (cn7Var2 == null) {
                cn7Var2 = new cn7();
                xj0Var2.y = cn7Var2;
            }
            cn7Var2.d(this, new th4((Object) this, (byte) 1));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.E0 = Q(zj4.a());
        } else {
            Context n = n();
            this.E0 = n != null ? n.getColor(R.color.biometric_error_color) : 0;
        }
        this.F0 = Q(android.R.attr.textColorSecondary);
    }
}
