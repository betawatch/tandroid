// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d61 extends FrameLayout {
    public final bwa a;
    public final qza b;
    public final bwa c;
    public final ule d;
    public boolean e;
    public eub f;

    public d61(Context context, ule uleVar) {
        super(context);
        this.d = uleVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setPadding(nm.M(9.0f), nm.M(9.0f), nm.M(9.0f), nm.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = nm.M(36.0f);
        int i = yle.xi;
        ShapeDrawable I = yle.I(M, yle.v0(null, i, false));
        wme M2 = ane.M(i);
        imageView.setBackground(I);
        ane.j(imageView, I, M2, null, null);
        imageView.setOnClickListener(new j1(this, (byte) 28));
        addView(imageView, euh.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        bwa bwaVar = new bwa(context);
        this.a = bwaVar;
        bwaVar.setTextSize(15);
        ane.W(bwaVar, yle.A6, null);
        bwaVar.setGravity(fj6.a0 ? 5 : 3);
        addView(bwaVar, euh.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        bwa bwaVar2 = new bwa(context);
        this.c = bwaVar2;
        bwaVar2.setTextSize(14);
        int i2 = yle.t6;
        ane.W(bwaVar2, i2, null);
        bwaVar2.setGravity(fj6.a0 ? 3 : 5);
        addView(bwaVar2, euh.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        qza qzaVar = new qza(context);
        this.b = qzaVar;
        qzaVar.setTextSize(1, 13.0f);
        qzaVar.setMaxLines(1);
        qzaVar.setEllipsize(TextUtils.TruncateAt.END);
        ane.X(qzaVar, i2, uleVar);
        qzaVar.setGravity(fj6.a0 ? 5 : 3);
        qzaVar.r = false;
        qzaVar.setUseAlphaForEmoji(false);
        ex7.i(qzaVar);
        addView(qzaVar, euh.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = yle.V0(this.d);
            if (V0 == null) {
                V0 = yle.h0;
            }
            canvas.drawRect(nm.M(fj6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - nm.M(fj6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = fj6.a0;
        bwa bwaVar = this.c;
        bwa bwaVar2 = this.a;
        if (z2) {
            bwaVar2.setPadding(bwaVar.getTextWidth(), 0, 0, 0);
        } else {
            bwaVar2.setPadding(0, 0, bwaVar.getTextWidth(), 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(56.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }
}
