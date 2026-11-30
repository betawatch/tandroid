// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public class nk6 extends FrameLayout {
    public final qoa a;
    public final qoa b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;

    public nk6(Context context) {
        super(context);
        this.e = 0;
        this.f = 71;
        qoa qoaVar = new qoa(context);
        this.a = qoaVar;
        nrb.W(qoaVar, pqb.G6, null);
        qoaVar.setTextSize(16);
        qoaVar.setGravity(sc6.a0 ? 5 : 3);
        addView(qoaVar);
        qoa qoaVar2 = new qoa(context);
        this.b = qoaVar2;
        nrb.W(qoaVar2, pqb.I6, null);
        qoaVar2.setTextSize(16);
        qoaVar2.setGravity(sc6.a0 ? 3 : 5);
        addView(qoaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        nrb.s(imageView, pqb.m6, null, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        qoa qoaVar = this.a;
        nrb.W(qoaVar, i2, null);
        qoaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        nrb.s(imageView, i, null, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = gl.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return gl.M(56.0f);
    }

    public qoa getTextView() {
        return this.a;
    }

    public qoa getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            if (i != 0) {
                pqb.k0.setColor(pqb.w0(null, i, false));
            }
            canvas.drawLine(gl.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? pqb.k0 : pqb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        qoa qoaVar = this.b;
        int textHeight = (i5 - qoaVar.getTextHeight()) / 2;
        int M = sc6.a0 ? gl.M(24.0f) : 0;
        qoaVar.layout(M, textHeight, qoaVar.getMeasuredWidth() + M, qoaVar.getMeasuredHeight() + textHeight);
        qoa qoaVar2 = this.a;
        int textHeight2 = (i5 - qoaVar2.getTextHeight()) / 2;
        int M2 = !sc6.a0 ? gl.M(this.f) : gl.M(24.0f);
        qoaVar2.layout(M2, textHeight2, qoaVar2.getMeasuredWidth() + M2, qoaVar2.getMeasuredHeight() + textHeight2);
        int M3 = gl.M(9.0f);
        boolean z2 = sc6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? gl.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - gl.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = gl.M(48.0f);
        this.b.measure(km8.f(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
        this.a.measure(km8.f(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), TLObject.FLAG_30));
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
