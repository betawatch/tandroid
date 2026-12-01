// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rja extends FrameLayout {
    public final ne0 a;
    public final jja b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final ysb h;

    public rja(Context context, ysb ysbVar) {
        super(context);
        this.f = bgc.t0;
        this.h = ysbVar;
        setWillNotDraw(false);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(28.0f));
        addView(ne0Var, uxe.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        aub.X(textView, ctb.j5, ysbVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, uxe.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new jja(this, ysbVar, (byte) 1);
        int i = ctb.i6;
        Drawable Y = ctb.Y(ctb.w0(null, i, false), gl.M(2.0f), gl.M(2.0f));
        wtb M = aub.M(i);
        setBackground(Y);
        aub.j(this, Y, null, M, null);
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
        this.c.setText(ve6.M0(z ? 2131745155 : 2131745154, null));
        ne0 ne0Var = this.a;
        ne0Var.setAnimatedEmojiDrawable(null);
        oq4 oq4Var = new oq4(oq4.k[0]);
        v56 v56Var = new v56(1, null);
        v56Var.a("");
        v56Var.i = 1.8f;
        co2 co2Var = new co2(oq4Var, v56Var, 0, 0);
        co2Var.x = true;
        ne0Var.setImageDrawable(co2Var);
    }
}
