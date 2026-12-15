// default package

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class l31 extends z21 {
    public final gb9 a;
    public TextView b;
    public int c;

    public l31(Context context, yxb yxbVar) {
        super(context, yxbVar);
        gb9 gb9Var = new gb9(context);
        this.a = gb9Var;
        gb9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(gb9Var, h3f.h(56.0f, 48.0f, 8388627));
        k31 k31Var = new k31(context, null, (byte) 0);
        k31Var.setDisablePaddingsOffset(true);
        this.b = k31Var;
        rv7.i(k31Var);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        addView(this.b, h3f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        ezb.G(this.b, cyb.pj, yxbVar);
        setTextColor(getThemedColor(cyb.qj));
        setBackground(getThemedColor(cyb.oj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        gb9 gb9Var = this.a;
        gb9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            gb9Var.h(this.c, str);
        }
    }

    @Override // i31
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public final void h(int i, String... strArr) {
        g(i, 32, 32, strArr);
    }

    public final void i(TLRPC.Document document, String... strArr) {
        gb9 gb9Var = this.a;
        gb9Var.setAutoRepeat(true);
        gb9Var.g(36, 36, document);
        for (String str : strArr) {
            gb9Var.h(this.c, str);
        }
    }

    @Override // i31
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(h3f.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public l31(int i, int i2, yxb yxbVar, Context context) {
        this(context, yxbVar);
        setBackground(i);
        setTextColor(i2);
    }
}
