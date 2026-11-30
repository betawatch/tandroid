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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class k4a extends FrameLayout {
    public final TextView a;
    public final s59 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ f5a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4a(f5a f5aVar, Context context, boolean z) {
        super(context);
        this.f = f5aVar;
        LinearLayout i = jl9.i(context, 0);
        addView(i, rwe.e(-2, -2, z ? 3 : 17));
        s59 s59Var = new s59(context);
        this.b = s59Var;
        s59Var.f(R.raw.unlock_icon, 20, 20, null);
        int i2 = xrb.Lf;
        trb trbVar = f5aVar.a1;
        vsb.s(s59Var, i2, trbVar, PorterDuff.Mode.SRC_ATOP);
        i.addView(s59Var, rwe.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        vsb.X(textView, i2, trbVar);
        textView.setTypeface(hl.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        i.addView(textView, rwe.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        vsb.s(imageView, xrb.Nf, trbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, rwe.e(24, 24, 21));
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
        float M = (1.0f - this.d) * hl.M(-8.0f);
        s59 s59Var = this.b;
        s59Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * hl.M(-8.0f));
        s59Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(30.0f), TLObject.FLAG_30));
    }
}
