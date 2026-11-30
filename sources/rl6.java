// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class rl6 extends FrameLayout {
    public final xpa a;
    public final xpa b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;

    public rl6(Context context) {
        super(context);
        this.e = 0;
        this.f = 71;
        xpa xpaVar = new xpa(context);
        this.a = xpaVar;
        vsb.W(xpaVar, xrb.G6, null);
        xpaVar.setTextSize(16);
        xpaVar.setGravity(xd6.a0 ? 5 : 3);
        addView(xpaVar);
        xpa xpaVar2 = new xpa(context);
        this.b = xpaVar2;
        vsb.W(xpaVar2, xrb.I6, null);
        xpaVar2.setTextSize(16);
        xpaVar2.setGravity(xd6.a0 ? 3 : 5);
        addView(xpaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        vsb.s(imageView, xrb.m6, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        xpa xpaVar = this.a;
        vsb.W(xpaVar, i2, null);
        xpaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        vsb.s(imageView, i, null, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = hl.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return hl.M(56.0f);
    }

    public xpa getTextView() {
        return this.a;
    }

    public xpa getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            if (i != 0) {
                xrb.k0.setColor(xrb.w0(null, i, false));
            }
            canvas.drawLine(hl.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? xrb.k0 : xrb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        xpa xpaVar = this.b;
        int textHeight = (i5 - xpaVar.getTextHeight()) / 2;
        int M = xd6.a0 ? hl.M(24.0f) : 0;
        xpaVar.layout(M, textHeight, xpaVar.getMeasuredWidth() + M, xpaVar.getMeasuredHeight() + textHeight);
        xpa xpaVar2 = this.a;
        int textHeight2 = (i5 - xpaVar2.getTextHeight()) / 2;
        int M2 = !xd6.a0 ? hl.M(this.f) : hl.M(24.0f);
        xpaVar2.layout(M2, textHeight2, xpaVar2.getMeasuredWidth() + M2, xpaVar2.getMeasuredHeight() + textHeight2);
        int M3 = hl.M(9.0f);
        boolean z2 = xd6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? hl.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - hl.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = hl.M(48.0f);
        this.b.measure(tn8.f(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
        this.a.measure(tn8.f(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), TLObject.FLAG_30));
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
