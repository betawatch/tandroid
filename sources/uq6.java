// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public class uq6 extends FrameLayout {
    public final xxa a;
    public final xxa b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final k0c h;

    public uq6(Context context, k0c k0cVar) {
        super(context);
        this.e = 0;
        this.f = 71;
        this.h = k0cVar;
        xxa xxaVar = new xxa(context);
        this.a = xxaVar;
        r1c.W(xxaVar, p0c.A6, k0cVar);
        xxaVar.setTextSize(16);
        xxaVar.setGravity(wi6.a0 ? 5 : 3);
        addView(xxaVar);
        xxa xxaVar2 = new xxa(context);
        this.b = xxaVar2;
        r1c.W(xxaVar2, p0c.C6, k0cVar);
        xxaVar2.setTextSize(16);
        xxaVar2.setGravity(wi6.a0 ? 3 : 5);
        addView(xxaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        r1c.s(imageView, p0c.g6, k0cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        xxa xxaVar = this.a;
        k0c k0cVar = this.h;
        r1c.W(xxaVar, i2, k0cVar);
        xxaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        r1c.s(imageView, i, k0cVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = bm.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return bm.M(56.0f);
    }

    public xxa getTextView() {
        return this.a;
    }

    public xxa getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            k0c k0cVar = this.h;
            if (i != 0) {
                p0c.i0.setColor(p0c.u0(i, k0cVar));
            }
            canvas.drawLine(bm.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? p0c.i0 : p0c.U0(k0cVar));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        xxa xxaVar = this.b;
        int textHeight = (i5 - xxaVar.getTextHeight()) / 2;
        int M = wi6.a0 ? bm.M(24.0f) : 0;
        xxaVar.layout(M, textHeight, xxaVar.getMeasuredWidth() + M, xxaVar.getMeasuredHeight() + textHeight);
        xxa xxaVar2 = this.a;
        int textHeight2 = (i5 - xxaVar2.getTextHeight()) / 2;
        int M2 = !wi6.a0 ? bm.M(this.f) : bm.M(24.0f);
        xxaVar2.layout(M2, textHeight2, xxaVar2.getMeasuredWidth() + M2, xxaVar2.getMeasuredHeight() + textHeight2);
        int M3 = bm.M(9.0f);
        boolean z2 = wi6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? bm.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - bm.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(48.0f);
        this.b.measure(vu8.g(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.a.measure(vu8.g(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.c.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        setMeasuredDimension(size, getFullHeight() + (this.d ? 1 : 0));
    }

    public void setDividerColor(int i) {
        this.e = i;
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }

    public void setTextLeft(int i) {
        this.f = i;
        requestLayout();
    }
}
