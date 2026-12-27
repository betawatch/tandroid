// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lwa extends FrameLayout {
    public final vg0 a;
    public final cwa b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final bqd h;

    public lwa(Context context, bqd bqdVar) {
        super(context);
        this.f = aee.w0;
        this.h = bqdVar;
        setWillNotDraw(false);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setRoundRadius(an.M(28.0f));
        addView(vg0Var, hyg.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        hrd.X(textView, fqd.d5, bqdVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, hyg.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new cwa(this, bqdVar, (byte) 1);
        int i = fqd.c6;
        Drawable W = fqd.W(fqd.v0(null, i, false), an.M(2.0f), an.M(2.0f));
        drd M = hrd.M(i);
        setBackground(W);
        hrd.j(this, W, null, M, null);
    }

    public long getCurrentDialog() {
        return this.d;
    }

    public long getCurrentTopic() {
        return this.e;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(103.0f), TLObject.FLAG_30));
    }

    public void setAsNewBotForumTopic(boolean z) {
        this.c.setText(oo6.M0(z ? 2131744991 : 2131744990, null));
        vg0 vg0Var = this.a;
        vg0Var.setAnimatedEmojiDrawable(null);
        fx4 fx4Var = new fx4(fx4.k[0]);
        nf6 nf6Var = new nf6(1, null);
        nf6Var.a("");
        nf6Var.i = 1.8f;
        jr2 jr2Var = new jr2(fx4Var, nf6Var, 0, 0);
        jr2Var.x = true;
        vg0Var.setImageDrawable(jr2Var);
    }
}
