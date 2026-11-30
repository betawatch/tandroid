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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d3a extends FrameLayout {
    public final TextView a;
    public final m49 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ y3a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3a(y3a y3aVar, Context context, boolean z) {
        super(context);
        this.f = y3aVar;
        LinearLayout j = ck9.j(context, 0);
        addView(j, que.e(-2, -2, z ? 3 : 17));
        m49 m49Var = new m49(context);
        this.b = m49Var;
        m49Var.f(R.raw.unlock_icon, 20, 20, null);
        int i = pqb.Lf;
        kqb kqbVar = y3aVar.a1;
        nrb.s(m49Var, i, kqbVar, PorterDuff.Mode.SRC_ATOP);
        j.addView(m49Var, que.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        nrb.X(textView, i, kqbVar);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        j.addView(textView, que.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        nrb.s(imageView, pqb.Nf, kqbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, que.e(24, 24, 21));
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
        float M = (1.0f - this.d) * gl.M(-8.0f);
        m49 m49Var = this.b;
        m49Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * gl.M(-8.0f));
        m49Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), TLObject.FLAG_30));
    }
}
