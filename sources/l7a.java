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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class l7a extends FrameLayout {
    public final TextView a;
    public final x89 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ g8a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7a(g8a g8aVar, Context context, boolean z) {
        super(context);
        this.f = g8aVar;
        LinearLayout i = io9.i(context, 0);
        addView(i, j0f.e(-2, -2, z ? 3 : 17));
        x89 x89Var = new x89(context);
        this.b = x89Var;
        x89Var.f(R.raw.unlock_icon, 20, 20, null);
        int i2 = lvb.Lf;
        hvb hvbVar = g8aVar.a1;
        jwb.s(x89Var, i2, hvbVar, PorterDuff.Mode.SRC_ATOP);
        i.addView(x89Var, j0f.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        jwb.X(textView, i2, hvbVar);
        textView.setTypeface(pl.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        i.addView(textView, j0f.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        jwb.s(imageView, lvb.Nf, hvbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, j0f.e(24, 24, 21));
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
        float M = (1.0f - this.d) * pl.M(-8.0f);
        x89 x89Var = this.b;
        x89Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * pl.M(-8.0f));
        x89Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(30.0f), TLObject.FLAG_30));
    }
}
