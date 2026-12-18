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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class sp4 extends dl3 {
    public final Handler E0 = new Handler(Looper.getMainLooper());
    public final rz3 F0 = new rz3(this, 6);
    public hl0 G0;
    public int H0;
    public int I0;
    public ImageView J0;
    public TextView K0;

    @Override // ax4
    public final void E() {
        this.Y = true;
        this.E0.removeCallbacksAndMessages(null);
    }

    @Override // ax4
    public final void F() {
        this.Y = true;
        hl0 hl0Var = this.G0;
        hl0Var.w = 0;
        hl0Var.d(1);
        hl0 hl0Var2 = this.G0;
        String q = q(R.string.fingerprint_dialog_touch_sensor);
        ew7 ew7Var = hl0Var2.y;
        if (ew7Var == null) {
            ew7Var = new ew7();
            hl0Var2.y = ew7Var;
        }
        hl0.f(ew7Var, q);
    }

    @Override // dl3
    public final Dialog P() {
        rd rdVar = new rd(K());
        dl0 dl0Var = this.G0.d;
        String str = null;
        String str2 = dl0Var != null ? dl0Var.a : null;
        bd bdVar = (bd) rdVar.c;
        bdVar.d = str2;
        View inflate = LayoutInflater.from(bdVar.a).inflate(R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.fingerprint_subtitle);
        if (textView != null) {
            this.G0.getClass();
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.fingerprint_description);
        if (textView2 != null) {
            dl0 dl0Var2 = this.G0.d;
            String str3 = dl0Var2 != null ? dl0Var2.b : null;
            if (TextUtils.isEmpty(str3)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText(str3);
            }
        }
        this.J0 = (ImageView) inflate.findViewById(R.id.fingerprint_icon);
        this.K0 = (TextView) inflate.findViewById(R.id.fingerprint_error);
        if (bee.b(this.G0.c())) {
            str = q(R.string.confirm_device_credential_password);
        } else {
            hl0 hl0Var = this.G0;
            String str4 = hl0Var.i;
            if (str4 != null) {
                str = str4;
            } else {
                dl0 dl0Var3 = hl0Var.d;
                if (dl0Var3 != null && (str = dl0Var3.c) == null) {
                    str = "";
                }
            }
        }
        gl0 gl0Var = new gl0(this);
        bdVar.f = str;
        bdVar.g = gl0Var;
        bdVar.k = inflate;
        fe f0 = rdVar.f0();
        f0.setCanceledOnTouchOutside(false);
        return f0;
    }

    public final int Q(int i) {
        Context n = n();
        dx4 k = k();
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

    @Override // dl3, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        hl0 hl0Var = this.G0;
        ew7 ew7Var = hl0Var.v;
        if (ew7Var == null) {
            ew7Var = new ew7();
            hl0Var.v = ew7Var;
        }
        hl0.f(ew7Var, Boolean.TRUE);
    }

    @Override // dl3, ax4
    public final void z(Bundle bundle) {
        super.z(bundle);
        dx4 k = k();
        if (k != null) {
            hl0 hl0Var = (hl0) new d99(k).t(hl0.class);
            this.G0 = hl0Var;
            ew7 ew7Var = hl0Var.x;
            if (ew7Var == null) {
                ew7Var = new ew7();
                hl0Var.x = ew7Var;
            }
            ew7Var.d(this, new hn4((Object) this, (byte) 1));
            hl0 hl0Var2 = this.G0;
            ew7 ew7Var2 = hl0Var2.y;
            if (ew7Var2 == null) {
                ew7Var2 = new ew7();
                hl0Var2.y = ew7Var2;
            }
            ew7Var2.d(this, new kn4(this));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.H0 = Q(rp4.a());
        } else {
            Context n = n();
            this.H0 = n != null ? n.getColor(R.color.biometric_error_color) : 0;
        }
        this.I0 = Q(android.R.attr.textColorSecondary);
    }
}
