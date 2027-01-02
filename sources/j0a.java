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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j0a extends FrameLayout {
    public final TextView a;
    public final p39 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ d1a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0a(d1a d1aVar, Context context, boolean z) {
        super(context);
        this.f = d1aVar;
        LinearLayout j = s98.j(context, 0);
        addView(j, f2i.e(-2, -2, z ? 3 : 17));
        p39 p39Var = new p39(context);
        this.b = p39Var;
        p39Var.f(R.raw.unlock_icon, 20, 20, null);
        int i = eve.Ff;
        ave aveVar = d1aVar.d1;
        fwe.s(p39Var, i, aveVar, PorterDuff.Mode.SRC_ATOP);
        j.addView(p39Var, f2i.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        fwe.X(textView, i, aveVar);
        textView.setTypeface(pm.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        j.addView(textView, f2i.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        fwe.s(imageView, eve.Hf, aveVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, f2i.e(24, 24, 21));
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
        float M = (1.0f - this.d) * pm.M(-8.0f);
        p39 p39Var = this.b;
        p39Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * pm.M(-8.0f));
        p39Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(30.0f), TLObject.FLAG_30));
    }
}
