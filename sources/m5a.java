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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class m5a extends FrameLayout {
    public final TextView a;
    public final u69 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ h6a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5a(h6a h6aVar, Context context, boolean z) {
        super(context);
        this.f = h6aVar;
        LinearLayout i = mm9.i(context, 0);
        addView(i, uxe.e(-2, -2, z ? 3 : 17));
        u69 u69Var = new u69(context);
        this.b = u69Var;
        u69Var.f(R.raw.unlock_icon, 20, 20, null);
        int i2 = ctb.Lf;
        ysb ysbVar = h6aVar.a1;
        aub.s(u69Var, i2, ysbVar, PorterDuff.Mode.SRC_ATOP);
        i.addView(u69Var, uxe.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        aub.X(textView, i2, ysbVar);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        i.addView(textView, uxe.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        aub.s(imageView, ctb.Nf, ysbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, uxe.e(24, 24, 21));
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
        u69 u69Var = this.b;
        u69Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * gl.M(-8.0f));
        u69Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), TLObject.FLAG_30));
    }
}
