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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nha extends FrameLayout {
    public final TextView a;
    public final ei9 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ iia f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nha(iia iiaVar, Context context, boolean z) {
        super(context);
        this.f = iiaVar;
        LinearLayout k = le9.k(context, 0);
        addView(k, zdf.e(-2, -2, z ? 3 : 17));
        ei9 ei9Var = new ei9(context);
        this.b = ei9Var;
        ei9Var.f(R.raw.unlock_icon, 20, 20, null);
        int i = j6c.Ff;
        f6c f6cVar = iiaVar.d1;
        m7c.s(ei9Var, i, f6cVar, PorterDuff.Mode.SRC_ATOP);
        k.addView(ei9Var, zdf.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        m7c.X(textView, i, f6cVar);
        textView.setTypeface(cm.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        k.addView(textView, zdf.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        m7c.s(imageView, j6c.Hf, f6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, zdf.e(24, 24, 21));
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
        float M = (1.0f - this.d) * cm.M(-8.0f);
        ei9 ei9Var = this.b;
        ei9Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * cm.M(-8.0f));
        ei9Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(30.0f), TLObject.FLAG_30));
    }
}
