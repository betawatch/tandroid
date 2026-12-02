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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class d6a extends FrameLayout {
    public final TextView a;
    public final o79 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ y6a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6a(y6a y6aVar, Context context, boolean z) {
        super(context);
        this.f = y6aVar;
        LinearLayout j = dn9.j(context, 0);
        addView(j, tye.e(-2, -2, z ? 3 : 17));
        o79 o79Var = new o79(context);
        this.b = o79Var;
        o79Var.f(R.raw.unlock_icon, 20, 20, null);
        int i = xtb.Lf;
        stb stbVar = y6aVar.a1;
        vub.s(o79Var, i, stbVar, PorterDuff.Mode.SRC_ATOP);
        j.addView(o79Var, tye.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        vub.X(textView, i, stbVar);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        j.addView(textView, tye.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        vub.s(imageView, xtb.Nf, stbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, tye.e(24, 24, 21));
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
        float M = (1.0f - this.d) * ol.M(-8.0f);
        o79 o79Var = this.b;
        o79Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * ol.M(-8.0f));
        o79Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(30.0f), TLObject.FLAG_30));
    }
}
