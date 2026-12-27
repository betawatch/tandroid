// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fm9 extends FrameLayout {
    public final df0 a;
    public final TextView b;
    public am9 c;

    public fm9(int i, bqd bqdVar, Context context) {
        super(context);
        this.a = new df0(i, this, an.M(24.0f), an.M(10.0f), an.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        hrd.X(textView, fqd.y8, bqdVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(an.M(16.0f), 0, an.M(68.0f), 0);
        addView(textView, hyg.g());
    }

    public final qce a(e eVar, long j, int i, byte[] bArr, int i2, ege egeVar) {
        am9 am9Var = this.c;
        if (am9Var != null) {
            return am9Var;
        }
        em9 em9Var = new em9(eVar.getCurrentAccount(), eVar.getMessagesController().n1(j), i, bArr, new e89(this, (byte) 16), egeVar);
        an.i3(new e89(em9Var, (byte) 17), 1000L);
        am9 am9Var2 = new am9(eVar, new zl9(em9Var, (byte) 0), i2);
        this.c = am9Var2;
        am9Var2.j3.r = false;
        am9Var2.l(new bm1(this, em9Var, (byte) 10));
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int width = getWidth() - an.M(11.0f);
        df0 df0Var = this.a;
        df0Var.setBounds(width - ((int) df0Var.c.d.f.a), an.M(12.0f), getWidth() - an.M(11.0f), an.M(24.0f) + an.M(12.0f));
        df0Var.c(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.b();
    }

    public void setText(String str) {
        this.b.setText(str);
    }
}
