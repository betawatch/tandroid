// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uda extends FrameLayout {
    public final vf0 a;
    public final mda b;
    public final TextView c;
    public long d;
    public long e;
    public final int f;
    public final ave h;

    public uda(Context context, ave aveVar) {
        super(context);
        this.f = yhf.w0;
        this.h = aveVar;
        setWillNotDraw(false);
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        vf0Var.setRoundRadius(pm.M(28.0f));
        addView(vf0Var, f2i.d(56, 56.0f, 49, 0.0f, 7.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        fwe.X(textView, eve.d5, aveVar);
        textView.setTextSize(1, 12.0f);
        textView.setMaxLines(2);
        textView.setGravity(49);
        textView.setLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, f2i.d(-1, -2.0f, 51, 6.0f, 66.0f, 6.0f, 0.0f));
        this.b = new mda(this, aveVar, (byte) 1);
        int i = eve.c6;
        Drawable W = eve.W(eve.v0(null, i, false), pm.M(2.0f), pm.M(2.0f));
        bwe M = fwe.M(i);
        setBackground(W);
        fwe.j(this, W, null, M, null);
    }

    public long getCurrentDialog() {
        return this.d;
    }

    public long getCurrentTopic() {
        return this.e;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(103.0f), TLObject.FLAG_30));
    }

    public void setAsNewBotForumTopic(boolean z) {
        this.c.setText(md6.M0(z ? 2131744958 : 2131744957, null));
        vf0 vf0Var = this.a;
        vf0Var.setAnimatedEmojiDrawable(null);
        ap4 ap4Var = new ap4(ap4.k[0]);
        b46 b46Var = new b46(1, null);
        b46Var.a("");
        b46Var.i = 1.8f;
        mm2 mm2Var = new mm2(ap4Var, b46Var, 0, 0);
        mm2Var.x = true;
        vf0Var.setImageDrawable(mm2Var);
    }
}
