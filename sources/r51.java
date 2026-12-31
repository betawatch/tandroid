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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class r51 extends FrameLayout {
    public final kpa a;
    public final ysa b;
    public final kpa c;
    public final wue d;
    public boolean e;
    public lnb f;

    public r51(Context context, wue wueVar) {
        super(context);
        this.d = wueVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.msg_limit_links);
        imageView.setPadding(pm.M(9.0f), pm.M(9.0f), pm.M(9.0f), pm.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pm.M(36.0f);
        int i = ave.xi;
        ShapeDrawable I = ave.I(M, ave.v0(null, i, false));
        xve M2 = bwe.M(i);
        imageView.setBackground(I);
        bwe.j(imageView, I, M2, null, null);
        imageView.setOnClickListener(new j1(this, (byte) 28));
        addView(imageView, g2i.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        kpa kpaVar = new kpa(context);
        this.a = kpaVar;
        kpaVar.setTextSize(15);
        bwe.W(kpaVar, ave.A6, null);
        kpaVar.setGravity(rf6.a0 ? 5 : 3);
        addView(kpaVar, g2i.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        kpa kpaVar2 = new kpa(context);
        this.c = kpaVar2;
        kpaVar2.setTextSize(14);
        int i2 = ave.t6;
        bwe.W(kpaVar2, i2, null);
        kpaVar2.setGravity(rf6.a0 ? 3 : 5);
        addView(kpaVar2, g2i.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        ysa ysaVar = new ysa(context);
        this.b = ysaVar;
        ysaVar.setTextSize(1, 13.0f);
        ysaVar.setMaxLines(1);
        ysaVar.setEllipsize(TextUtils.TruncateAt.END);
        bwe.X(ysaVar, i2, wueVar);
        ysaVar.setGravity(rf6.a0 ? 5 : 3);
        ysaVar.r = false;
        ysaVar.setUseAlphaForEmoji(false);
        ws7.i(ysaVar);
        addView(ysaVar, g2i.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = ave.V0(this.d);
            if (V0 == null) {
                V0 = ave.h0;
            }
            canvas.drawRect(pm.M(rf6.a0 ? 0.0f : 64.0f), getMeasuredHeight() - 1, getWidth() - pm.M(rf6.a0 ? 64.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = rf6.a0;
        kpa kpaVar = this.c;
        kpa kpaVar2 = this.a;
        if (z2) {
            kpaVar2.setPadding(kpaVar.getTextWidth(), 0, 0, 0);
        } else {
            kpaVar2.setPadding(0, 0, kpaVar.getTextWidth(), 0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f) + (this.e ? 1 : 0), TLObject.FLAG_30));
    }
}
