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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class ej4 extends fg3 {
    public final Handler B0 = new Handler(Looper.getMainLooper());
    public final l04 C0 = new l04(this, 4);
    public mj0 D0;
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
        mj0 mj0Var = this.D0;
        mj0Var.w = 0;
        mj0Var.d(1);
        mj0 mj0Var2 = this.D0;
        String q = q(R.string.fingerprint_dialog_touch_sensor);
        cm7 cm7Var = mj0Var2.y;
        if (cm7Var == null) {
            cm7Var = new cm7();
            mj0Var2.y = cm7Var;
        }
        mj0.f(cm7Var, q);
    }

    @Override // fg3
    public final Dialog P() {
        ed edVar = new ed(K(), (byte) 0);
        ij0 ij0Var = this.D0.d;
        String str = null;
        String str2 = ij0Var != null ? ij0Var.a : null;
        qc qcVar = (qc) edVar.c;
        qcVar.d = str2;
        View inflate = LayoutInflater.from(qcVar.a).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            this.D0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            ij0 ij0Var2 = this.D0.d;
            String str3 = ij0Var2 != null ? ij0Var2.b : null;
            if (TextUtils.isEmpty(str3)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(str3);
            }
        }
        this.G0 = (ImageView) inflate.findViewById(R.id.fingerprint_icon);
        this.H0 = (TextView) inflate.findViewById(R.id.fingerprint_error);
        if (axd.b(this.D0.c())) {
            str = q(R.string.confirm_device_credential_password);
        } else {
            mj0 mj0Var = this.D0;
            String str4 = mj0Var.i;
            if (str4 != null) {
                str = str4;
            } else {
                ij0 ij0Var3 = mj0Var.d;
                if (ij0Var3 != null && (str = ij0Var3.c) == null) {
                    str = "";
                }
            }
        }
        lj0 lj0Var = new lj0(this);
        qcVar.f = str;
        qcVar.g = lj0Var;
        qcVar.k = inflate;
        jd a0 = edVar.a0();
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

    @Override // fg3, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        mj0 mj0Var = this.D0;
        cm7 cm7Var = mj0Var.v;
        if (cm7Var == null) {
            cm7Var = new cm7();
            mj0Var.v = cm7Var;
        }
        mj0.f(cm7Var, Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fg3, jq4
    public final void z(Bundle bundle) {
        super.z(bundle);
        mq4 k = k();
        Object[] objArr = 0;
        if (k != null) {
            mj0 mj0Var = (mj0) new du8(k).j(mj0.class);
            this.D0 = mj0Var;
            cm7 cm7Var = mj0Var.x;
            if (cm7Var == null) {
                cm7Var = new cm7();
                mj0Var.x = cm7Var;
            }
            cm7Var.d(this, new bj4((Object) this, (byte) (objArr == true ? 1 : 0)));
            mj0 mj0Var2 = this.D0;
            cm7 cm7Var2 = mj0Var2.y;
            if (cm7Var2 == null) {
                cm7Var2 = new cm7();
                mj0Var2.y = cm7Var2;
            }
            cm7Var2.d(this, new yj3((Object) this, (byte) 3));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.E0 = Q(dj4.a());
        } else {
            Context n = n();
            this.E0 = n != null ? n.getColor(R.color.biometric_error_color) : 0;
        }
        this.F0 = Q(android.R.attr.textColorSecondary);
    }
}
