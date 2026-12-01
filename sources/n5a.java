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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class n5a extends FrameLayout {
    public final TextView a;
    public final w69 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ i6a f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5a(i6a i6aVar, Context context, boolean z) {
        super(context);
        this.f = i6aVar;
        LinearLayout i = nm9.i(context, 0);
        addView(i, vxe.e(-2, -2, z ? 3 : 17));
        w69 w69Var = new w69(context);
        this.b = w69Var;
        w69Var.f(R.raw.unlock_icon, 20, 20, null);
        int i2 = etb.Lf;
        atb atbVar = i6aVar.a1;
        cub.s(w69Var, i2, atbVar, PorterDuff.Mode.SRC_ATOP);
        i.addView(w69Var, vxe.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        cub.X(textView, i2, atbVar);
        textView.setTypeface(gl.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        i.addView(textView, vxe.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cub.s(imageView, etb.Nf, atbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, vxe.e(24, 24, 21));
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
        w69 w69Var = this.b;
        w69Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * gl.M(-8.0f));
        w69Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(30.0f), TLObject.FLAG_30));
    }
}
