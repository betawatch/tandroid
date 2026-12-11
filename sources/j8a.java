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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class j8a extends FrameLayout {
    public final TextView a;
    public final ca9 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ e9a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8a(e9a e9aVar, Context context, boolean z) {
        super(context);
        this.f = e9aVar;
        LinearLayout j = gp9.j(context, 0);
        addView(j, b1f.e(-2, -2, z ? 3 : 17));
        ca9 ca9Var = new ca9(context);
        this.b = ca9Var;
        ca9Var.f(R.raw.unlock_icon, 20, 20, null);
        int i = jwb.Lf;
        ewb ewbVar = e9aVar.a1;
        hxb.s(ca9Var, i, ewbVar, PorterDuff.Mode.SRC_ATOP);
        j.addView(ca9Var, b1f.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        hxb.X(textView, i, ewbVar);
        textView.setTypeface(am.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        j.addView(textView, b1f.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hxb.s(imageView, jwb.Nf, ewbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, b1f.e(24, 24, 21));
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
        float M = (1.0f - this.d) * am.M(-8.0f);
        ca9 ca9Var = this.b;
        ca9Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * am.M(-8.0f));
        ca9Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(30.0f), TLObject.FLAG_30));
    }
}
