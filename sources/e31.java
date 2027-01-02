// default package

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class e31 extends t21 {
    public final p39 a;
    public TextView b;
    public int c;

    public e31(Context context, ave aveVar) {
        super(context, aveVar);
        p39 p39Var = new p39(context);
        this.a = p39Var;
        p39Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(p39Var, f2i.h(56.0f, 48.0f, 8388627));
        kk kkVar = new kk(context, null, (byte) 2);
        kkVar.setDisablePaddingsOffset(true);
        this.b = kkVar;
        jq7.i(kkVar);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        addView(this.b, f2i.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        fwe.G(this.b, eve.pj, aveVar);
        setTextColor(getThemedColor(eve.qj));
        setBackground(getThemedColor(eve.oj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        p39 p39Var = this.a;
        p39Var.f(i, i2, i3, null);
        for (String str : strArr) {
            p39Var.h(this.c, str);
        }
    }

    @Override // c31
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public final void h(int i, String... strArr) {
        g(i, 32, 32, strArr);
    }

    public final void i(dsb dsbVar, String... strArr) {
        p39 p39Var = this.a;
        p39Var.setAutoRepeat(true);
        p39Var.g(36, 36, dsbVar);
        for (String str : strArr) {
            p39Var.h(this.c, str);
        }
    }

    @Override // c31
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(f2i.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public e31(int i, int i2, ave aveVar, Context context) {
        this(context, aveVar);
        setBackground(i);
        setTextColor(i2);
    }
}
