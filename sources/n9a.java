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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class n9a extends FrameLayout {
    public final TextView a;
    public final db9 b;
    public final ImageView c;
    public float d;
    public ValueAnimator e;
    public final /* synthetic */ jaa f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9a(jaa jaaVar, Context context, boolean z) {
        super(context);
        this.f = jaaVar;
        LinearLayout i = ms9.i(context, 0);
        addView(i, x2f.e(-2, -2, z ? 3 : 17));
        db9 db9Var = new db9(context);
        this.b = db9Var;
        db9Var.f(R.raw.unlock_icon, 20, 20, null);
        int i2 = vxb.Ff;
        rxb rxbVar = jaaVar.a1;
        xyb.s(db9Var, i2, rxbVar, PorterDuff.Mode.SRC_ATOP);
        i.addView(db9Var, x2f.o(20, 20));
        TextView textView = new TextView(context);
        this.a = textView;
        xyb.X(textView, i2, rxbVar);
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 14.0f);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        i.addView(textView, x2f.r(-2, -2, 17));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(R.drawable.msg_close);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        xyb.s(imageView, vxb.Hf, rxbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView, x2f.e(24, 24, 21));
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
        db9 db9Var = this.b;
        db9Var.setTranslationX(M);
        this.a.setTranslationX((1.0f - this.d) * bm.M(-8.0f));
        db9Var.setAlpha(this.d);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), TLObject.FLAG_30));
    }
}
