// default package

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class j31 extends y21 {
    public final d79 a;
    public TextView b;
    public int c;

    public j31(Context context, wue wueVar) {
        super(context, wueVar);
        d79 d79Var = new d79(context);
        this.a = d79Var;
        d79Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(d79Var, g2i.h(56.0f, 48.0f, 8388627));
        kk kkVar = new kk(context, null, (byte) 2);
        kkVar.setDisablePaddingsOffset(true);
        this.b = kkVar;
        ws7.i(kkVar);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
        addView(this.b, g2i.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        bwe.G(this.b, ave.pj, wueVar);
        setTextColor(getThemedColor(ave.qj));
        setBackground(getThemedColor(ave.oj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        d79 d79Var = this.a;
        d79Var.f(i, i2, i3, null);
        for (String str : strArr) {
            d79Var.h(this.c, str);
        }
    }

    @Override // h31
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public final void h(int i, String... strArr) {
        g(i, 32, 32, strArr);
    }

    public final void i(TLRPC.Document document, String... strArr) {
        d79 d79Var = this.a;
        d79Var.setAutoRepeat(true);
        d79Var.g(36, 36, document);
        for (String str : strArr) {
            d79Var.h(this.c, str);
        }
    }

    @Override // h31
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(g2i.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public j31(int i, int i2, wue wueVar, Context context) {
        this(context, wueVar);
        setBackground(i);
        setTextColor(i2);
    }
}
