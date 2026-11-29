// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class l3a extends FrameLayout {
    public final TextView a;
    public final t49 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ g4a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3a(g4a g4aVar, Context context, boolean z) {
        super(context);
        this.f = g4aVar;
        LinearLayout j = mk9.j(context, 0);
        addView(j, dve.e(-2, -2, z ? 3 : 17));
        t49 t49Var = new t49(context);
        this.b = t49Var;
        t49Var.f(R.raw.unlock_icon, 20, 20, null);
        int i = brb.Lf;
        wqb wqbVar = g4aVar.a1;
        asb.s(t49Var, i, wqbVar, PorterDuff.Mode.SRC_ATOP);
        j.addView(t49Var, dve.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        asb.X(textView, i, wqbVar);
        textView.setTypeface(hm.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        j.addView(textView, dve.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        asb.s(imageView, brb.Nf, wqbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, dve.e(24, 24, 21));
    }

    public final void a(String str, boolean z) {
        this.a.setText(str);
        b(z);
    }

    public final void b(boolean z) {
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e = null;
        }
        this.d = z ? 1.0f : 0.0f;
        float L = (1.0f - this.d) * hm.L(-8.0f);
        t49 t49Var = this.b;
        t49Var.setTranslationX(L);
        this.a.setTranslationX((1.0f - this.d) * hm.L(-8.0f));
        t49Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(30.0f), TLObject.FLAG_30));
    }
}
