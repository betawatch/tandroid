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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class oq4 extends zl3 {
    public final Handler E0 = new Handler(Looper.getMainLooper());
    public final t04 F0 = new t04(this, 6);
    public em0 G0;
    public int H0;
    public int I0;
    public ImageView J0;
    public TextView K0;

    @Override // xx4
    public final void E() {
        this.Y = true;
        this.E0.removeCallbacksAndMessages(null);
    }

    @Override // xx4
    public final void F() {
        this.Y = true;
        em0 em0Var = this.G0;
        em0Var.w = 0;
        em0Var.d(1);
        em0 em0Var2 = this.G0;
        String q = q(R.string.fingerprint_dialog_touch_sensor);
        xw7 xw7Var = em0Var2.y;
        if (xw7Var == null) {
            xw7Var = new xw7();
            em0Var2.y = xw7Var;
        }
        em0.f(xw7Var, q);
    }

    @Override // zl3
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
        if (nyf.b(this.G0.c())) {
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
        ay4 k = k();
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

    @Override // zl3, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        em0 em0Var = this.G0;
        xw7 xw7Var = em0Var.v;
        if (xw7Var == null) {
            xw7Var = new xw7();
            em0Var.v = xw7Var;
        }
        em0.f(xw7Var, Boolean.TRUE);
    }

    @Override // zl3, xx4
    public final void z(Bundle bundle) {
        super.z(bundle);
        ay4 k = k();
        if (k != null) {
            em0 em0Var = (em0) new qr8(k).U0(em0.class);
            this.G0 = em0Var;
            xw7 xw7Var = em0Var.x;
            if (xw7Var == null) {
                xw7Var = new xw7();
                em0Var.x = xw7Var;
            }
            xw7Var.d(this, new gk3((Object) this, (byte) 7));
            em0 em0Var2 = this.G0;
            xw7 xw7Var2 = em0Var2.y;
            if (xw7Var2 == null) {
                xw7Var2 = new xw7();
                em0Var2.y = xw7Var2;
            }
            xw7Var2.d(this, new al3((Object) this, (byte) 3));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.H0 = Q(nq4.a());
        } else {
            Context n = n();
            this.H0 = n != null ? n.getColor(R.color.biometric_error_color) : 0;
        }
        this.I0 = Q(android.R.attr.textColorSecondary);
    }
}
