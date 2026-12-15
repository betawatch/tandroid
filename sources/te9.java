// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class te9 extends FrameLayout {
    public final ud0 a;
    public final TextView b;
    public oe9 c;

    public te9(int i, ayb aybVar, Context context) {
        super(context);
        this.a = new ud0(i, this, bm.M(24.0f), bm.M(10.0f), bm.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        gzb.X(textView, eyb.y8, aybVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(bm.M(16.0f), 0, bm.M(68.0f), 0);
        addView(textView, j3f.g());
    }

    public final yjc a(e eVar, long j, int i, byte[] bArr, int i2, zmc zmcVar) {
        oe9 oe9Var = this.c;
        if (oe9Var != null) {
            return oe9Var;
        }
        se9 se9Var = new se9(eVar.getCurrentAccount(), eVar.getMessagesController().j1(j), i, bArr, new j49(this, (byte) 10), zmcVar);
        bm.g3(new j49(se9Var, (byte) 11), 1000L);
        oe9 oe9Var2 = new oe9(eVar, new ne9(se9Var, (byte) 0), i2);
        this.c = oe9Var2;
        oe9Var2.h3.r = false;
        oe9Var2.k(new ok1(this, se9Var, (byte) 10));
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int width = getWidth() - bm.M(11.0f);
        ud0 ud0Var = this.a;
        ud0Var.setBounds(width - ((int) ud0Var.c.d.f.a), bm.M(12.0f), getWidth() - bm.M(11.0f), bm.M(24.0f) + bm.M(12.0f));
        ud0Var.c(canvas);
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
