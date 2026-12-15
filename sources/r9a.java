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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class r9a extends FrameLayout {
    public final TextView a;
    public final hb9 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ naa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9a(naa naaVar, Context context, boolean z) {
        super(context);
        this.f = naaVar;
        LinearLayout i = qs9.i(context, 0);
        addView(i, j3f.e(-2, -2, z ? 3 : 17));
        hb9 hb9Var = new hb9(context);
        this.b = hb9Var;
        hb9Var.f(R.raw.unlock_icon, 20, 20, null);
        int i2 = eyb.Ff;
        ayb aybVar = naaVar.a1;
        gzb.s(hb9Var, i2, aybVar, PorterDuff.Mode.SRC_ATOP);
        i.addView(hb9Var, j3f.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        gzb.X(textView, i2, aybVar);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        i.addView(textView, j3f.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        gzb.s(imageView, eyb.Hf, aybVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, j3f.e(24, 24, 21));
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
        hb9 hb9Var = this.b;
        hb9Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * bm.M(-8.0f));
        hb9Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), TLObject.FLAG_30));
    }
}
