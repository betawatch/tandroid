// default package

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class b31 extends p21 {
    public final x89 a;
    public TextView b;
    public int c;

    public b31(Context context, hvb hvbVar) {
        super(context, hvbVar);
        x89 x89Var = new x89(context);
        this.a = x89Var;
        x89Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(x89Var, j0f.h(56.0f, 48.0f, 8388627));
        a31 a31Var = new a31(context, null, (byte) 0);
        a31Var.setDisablePaddingsOffset(true);
        this.b = a31Var;
        rt7.i(a31Var);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        addView(this.b, j0f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        jwb.G(this.b, lvb.xj, hvbVar);
        setTextColor(getThemedColor(lvb.yj));
        setBackground(getThemedColor(lvb.wj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        x89 x89Var = this.a;
        x89Var.f(i, i2, i3, null);
        for (String str : strArr) {
            x89Var.h(this.c, str);
        }
    }

    @Override // y21
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public final void h(int i, String... strArr) {
        g(i, 32, 32, strArr);
    }

    public final void i(TLRPC.Document document, String... strArr) {
        x89 x89Var = this.a;
        x89Var.setAutoRepeat(true);
        x89Var.g(36, 36, document);
        for (String str : strArr) {
            x89Var.h(this.c, str);
        }
    }

    @Override // y21
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(j0f.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public b31(int i, int i2, hvb hvbVar, Context context) {
        this(context, hvbVar);
        setBackground(i);
        setTextColor(i2);
    }
}
