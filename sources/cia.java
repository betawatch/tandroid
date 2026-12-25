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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class cia extends FrameLayout {
    public final TextView a;
    public final yi9 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ xia f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cia(xia xiaVar, Context context, boolean z) {
        super(context);
        this.f = xiaVar;
        LinearLayout j = hd9.j(context, 0);
        addView(j, eff.e(-2, -2, z ? 3 : 17));
        yi9 yi9Var = new yi9(context);
        this.b = yi9Var;
        yi9Var.f(R.raw.unlock_icon, 20, 20, null);
        int i = d7c.Ff;
        z6c z6cVar = xiaVar.d1;
        f8c.s(yi9Var, i, z6cVar, PorterDuff.Mode.SRC_ATOP);
        j.addView(yi9Var, eff.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        f8c.X(textView, i, z6cVar);
        textView.setTypeface(cn.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        j.addView(textView, eff.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        f8c.s(imageView, d7c.Hf, z6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, eff.e(24, 24, 21));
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
        float M = (1.0f - this.d) * cn.M(-8.0f);
        yi9 yi9Var = this.b;
        yi9Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * cn.M(-8.0f));
        yi9Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(30.0f), TLObject.FLAG_30));
    }
}
