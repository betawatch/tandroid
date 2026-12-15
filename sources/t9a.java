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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class t9a extends FrameLayout {
    public final TextView a;
    public final jb9 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ paa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9a(paa paaVar, Context context, boolean z) {
        super(context);
        this.f = paaVar;
        LinearLayout i = ss9.i(context, 0);
        addView(i, l3f.e(-2, -2, z ? 3 : 17));
        jb9 jb9Var = new jb9(context);
        this.b = jb9Var;
        jb9Var.f(R.raw.unlock_icon, 20, 20, null);
        int i2 = gyb.Ff;
        cyb cybVar = paaVar.a1;
        izb.s(jb9Var, i2, cybVar, PorterDuff.Mode.SRC_ATOP);
        i.addView(jb9Var, l3f.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        izb.X(textView, i2, cybVar);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        i.addView(textView, l3f.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        izb.s(imageView, gyb.Hf, cybVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, l3f.e(24, 24, 21));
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
        jb9 jb9Var = this.b;
        jb9Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * bm.M(-8.0f));
        jb9Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), TLObject.FLAG_30));
    }
}
