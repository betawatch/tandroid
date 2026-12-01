// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class sja extends FrameLayout {
    public final ne0 a;
    public final kja b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final atb h;

    public sja(Context context, atb atbVar) {
        super(context);
        this.f = dgc.t0;
        this.h = atbVar;
        setWillNotDraw(false);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(28.0f));
        addView(ne0Var, vxe.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        cub.X(textView, etb.j5, atbVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, vxe.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new kja(this, atbVar, (byte) 1);
        int i = etb.i6;
        Drawable Y = etb.Y(etb.w0(null, i, false), gl.M(2.0f), gl.M(2.0f));
        ytb M = cub.M(i);
        setBackground(Y);
        cub.j(this, Y, null, M, null);
    }

    public long getCurrentDialog() {
        return this.d;
    }

    public long getCurrentTopic() {
        return this.e;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(103.0f), TLObject.FLAG_30));
    }

    public void setAsNewBotForumTopic(boolean z) {
        this.c.setText(ue6.M0(z ? 2131745153 : 2131745152, null));
        ne0 ne0Var = this.a;
        ne0Var.setAnimatedEmojiDrawable(null);
        nq4 nq4Var = new nq4(nq4.k[0]);
        u56 u56Var = new u56(1, null);
        u56Var.a("");
        u56Var.i = 1.8f;
        co2 co2Var = new co2(nq4Var, u56Var, 0, 0);
        co2Var.x = true;
        ne0Var.setImageDrawable(co2Var);
    }
}
