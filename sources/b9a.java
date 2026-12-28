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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class b9a extends FrameLayout {
    public final TextView a;
    public final sa9 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ v9a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9a(v9a v9aVar, Context context, boolean z) {
        super(context);
        this.f = v9aVar;
        LinearLayout j = g59.j(context, 0);
        addView(j, nqh.e(-2, -2, z ? 3 : 17));
        sa9 sa9Var = new sa9(context);
        this.b = sa9Var;
        sa9Var.f(R.raw.unlock_icon, 20, 20, null);
        int i = aje.Ff;
        wie wieVar = v9aVar.d1;
        cke.s(sa9Var, i, wieVar, PorterDuff.Mode.SRC_ATOP);
        j.addView(sa9Var, nqh.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        cke.X(textView, i, wieVar);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        j.addView(textView, nqh.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cke.s(imageView, aje.Hf, wieVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, nqh.e(24, 24, 21));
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
        float M = (1.0f - this.d) * nm.M(-8.0f);
        sa9 sa9Var = this.b;
        sa9Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * nm.M(-8.0f));
        sa9Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(30.0f), TLObject.FLAG_30));
    }
}
