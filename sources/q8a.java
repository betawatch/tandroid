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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class q8a extends FrameLayout {
    public final TextView a;
    public final la9 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ m9a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8a(m9a m9aVar, Context context, boolean z) {
        super(context);
        this.f = m9aVar;
        LinearLayout j = op9.j(context, 0);
        addView(j, k1f.e(-2, -2, z ? 3 : 17));
        la9 la9Var = new la9(context);
        this.b = la9Var;
        la9Var.f(R.raw.unlock_icon, 20, 20, null);
        int i = nwb.Lf;
        iwb iwbVar = m9aVar.a1;
        lxb.s(la9Var, i, iwbVar, PorterDuff.Mode.SRC_ATOP);
        j.addView(la9Var, k1f.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        lxb.X(textView, i, iwbVar);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        j.addView(textView, k1f.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        lxb.s(imageView, nwb.Nf, iwbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, k1f.e(24, 24, 21));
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
        la9 la9Var = this.b;
        la9Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * bm.M(-8.0f));
        la9Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), TLObject.FLAG_30));
    }
}
