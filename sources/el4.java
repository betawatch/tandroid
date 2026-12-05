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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class el4 extends rh3 {
    public final Handler B0 = new Handler(Looper.getMainLooper());
    public final hw3 C0 = new hw3(this, 6);
    public lk0 D0;
    public int E0;
    public int F0;
    public ImageView G0;
    public TextView H0;

    @Override // is4
    public final void E() {
        this.V = true;
        this.B0.removeCallbacksAndMessages(null);
    }

    @Override // is4
    public final void F() {
        this.V = true;
        lk0 lk0Var = this.D0;
        lk0Var.w = 0;
        lk0Var.d(1);
        lk0 lk0Var2 = this.D0;
        String q = q(R.string.fingerprint_dialog_touch_sensor);
        do7 do7Var = lk0Var2.y;
        if (do7Var == null) {
            do7Var = new do7();
            lk0Var2.y = do7Var;
        }
        lk0.f(do7Var, q);
    }

    @Override // rh3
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
        if (t0e.b(this.D0.c())) {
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
        ls4 k = k();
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

    @Override // rh3, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        lk0 lk0Var = this.D0;
        do7 do7Var = lk0Var.v;
        if (do7Var == null) {
            do7Var = new do7();
            lk0Var.v = do7Var;
        }
        lk0.f(do7Var, Boolean.TRUE);
    }

    @Override // rh3, is4
    public final void z(Bundle bundle) {
        super.z(bundle);
        ls4 k = k();
        if (k != null) {
            lk0 lk0Var = (lk0) new mc9(k).j(lk0.class);
            this.D0 = lk0Var;
            do7 do7Var = lk0Var.x;
            if (do7Var == null) {
                do7Var = new do7();
                lk0Var.x = do7Var;
            }
            do7Var.d(this, new or3(this));
            lk0 lk0Var2 = this.D0;
            do7 do7Var2 = lk0Var2.y;
            if (do7Var2 == null) {
                do7Var2 = new do7();
                lk0Var2.y = do7Var2;
            }
            do7Var2.d(this, new yi4((Object) this, (byte) 1));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.E0 = Q(dl4.a());
        } else {
            Context n = n();
            this.E0 = n != null ? n.getColor(R.color.biometric_error_color) : 0;
        }
        this.F0 = Q(android.R.attr.textColorSecondary);
    }
}
