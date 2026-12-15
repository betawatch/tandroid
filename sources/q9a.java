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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class q9a extends FrameLayout {
    public final TextView a;
    public final gb9 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ maa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9a(maa maaVar, Context context, boolean z) {
        super(context);
        this.f = maaVar;
        LinearLayout i = ps9.i(context, 0);
        addView(i, h3f.e(-2, -2, z ? 3 : 17));
        gb9 gb9Var = new gb9(context);
        this.b = gb9Var;
        gb9Var.f(R.raw.unlock_icon, 20, 20, null);
        int i2 = cyb.Ff;
        yxb yxbVar = maaVar.a1;
        ezb.s(gb9Var, i2, yxbVar, PorterDuff.Mode.SRC_ATOP);
        i.addView(gb9Var, h3f.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        ezb.X(textView, i2, yxbVar);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        i.addView(textView, h3f.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ezb.s(imageView, cyb.Hf, yxbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, h3f.e(24, 24, 21));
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
        gb9 gb9Var = this.b;
        gb9Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * bm.M(-8.0f));
        gb9Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), TLObject.FLAG_30));
    }
}
