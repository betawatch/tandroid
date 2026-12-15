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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class bm4 extends pi3 {
    public final Handler B0 = new Handler(Looper.getMainLooper());
    public final ex3 C0 = new ex3(this, 6);
    public wk0 D0;
    public int E0;
    public int F0;
    public ImageView G0;
    public TextView H0;

    @Override // et4
    public final void E() {
        this.V = true;
        this.B0.removeCallbacksAndMessages(null);
    }

    @Override // et4
    public final void F() {
        this.V = true;
        wk0 wk0Var = this.D0;
        wk0Var.w = 0;
        wk0Var.d(1);
        wk0 wk0Var2 = this.D0;
        String q = q(R.string.fingerprint_dialog_touch_sensor);
        fq7 fq7Var = wk0Var2.y;
        if (fq7Var == null) {
            fq7Var = new fq7();
            wk0Var2.y = fq7Var;
        }
        wk0.f(fq7Var, q);
    }

    @Override // pi3
    public final Dialog P() {
        qd qdVar = new qd(K(), (byte) 0);
        sk0 sk0Var = this.D0.d;
        String str = null;
        String str2 = sk0Var != null ? sk0Var.a : null;
        bd bdVar = (bd) qdVar.c;
        bdVar.d = str2;
        View inflate = LayoutInflater.from(bdVar.a).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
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
        if (p3e.b(this.D0.c())) {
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
        bdVar.f = str;
        bdVar.g = vk0Var;
        bdVar.k = inflate;
        ee Z = qdVar.Z();
        Z.setCanceledOnTouchOutside(false);
        return Z;
    }

    public final int Q(int i) {
        Context n = n();
        ht4 k = k();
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

    @Override // pi3, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        wk0 wk0Var = this.D0;
        fq7 fq7Var = wk0Var.v;
        if (fq7Var == null) {
            fq7Var = new fq7();
            wk0Var.v = fq7Var;
        }
        wk0.f(fq7Var, Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // pi3, et4
    public final void z(Bundle bundle) {
        super.z(bundle);
        ht4 k = k();
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (k != null) {
            wk0 wk0Var = (wk0) new nx8(k).g(wk0.class);
            this.D0 = wk0Var;
            fq7 fq7Var = wk0Var.x;
            if (fq7Var == null) {
                fq7Var = new fq7();
                wk0Var.x = fq7Var;
            }
            fq7Var.d(this, new xl4((Object) this, (byte) (objArr2 == true ? 1 : 0)));
            wk0 wk0Var2 = this.D0;
            fq7 fq7Var2 = wk0Var2.y;
            if (fq7Var2 == null) {
                fq7Var2 = new fq7();
                wk0Var2.y = fq7Var2;
            }
            fq7Var2.d(this, new yl4((Object) this, (byte) (objArr == true ? 1 : 0)));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.E0 = Q(am4.a());
        } else {
            Context n = n();
            this.E0 = n != null ? n.getColor(R.color.biometric_error_color) : 0;
        }
        this.F0 = Q(android.R.attr.textColorSecondary);
    }
}
