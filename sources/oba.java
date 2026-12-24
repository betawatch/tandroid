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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class oba extends FrameLayout {
    public final TextView a;
    public final fd9 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ jca f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oba(jca jcaVar, Context context, boolean z) {
        super(context);
        this.f = jcaVar;
        LinearLayout i = nu9.i(context, 0);
        addView(i, n6f.e(-2, -2, z ? 3 : 17));
        fd9 fd9Var = new fd9(context);
        this.b = fd9Var;
        fd9Var.f(R.raw.unlock_icon, 20, 20, null);
        int i2 = p0c.Ff;
        k0c k0cVar = jcaVar.a1;
        r1c.s(fd9Var, i2, k0cVar, PorterDuff.Mode.SRC_ATOP);
        i.addView(fd9Var, n6f.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        r1c.X(textView, i2, k0cVar);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        i.addView(textView, n6f.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        r1c.s(imageView, p0c.Hf, k0cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, n6f.e(24, 24, 21));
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
        float M = (1.0f - this.d) * bm.M(-8.0f);
        fd9 fd9Var = this.b;
        fd9Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * bm.M(-8.0f));
        fd9Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), TLObject.FLAG_30));
    }
}
