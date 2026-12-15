// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class bq6 extends FrameLayout {
    public final vva a;
    public final vva b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final yxb h;

    public bq6(Context context, yxb yxbVar) {
        super(context);
        this.e = 0;
        this.f = 71;
        this.h = yxbVar;
        vva vvaVar = new vva(context);
        this.a = vvaVar;
        ezb.W(vvaVar, cyb.A6, yxbVar);
        vvaVar.setTextSize(16);
        vvaVar.setGravity(hi6.a0 ? 5 : 3);
        addView(vvaVar);
        vva vvaVar2 = new vva(context);
        this.b = vvaVar2;
        ezb.W(vvaVar2, cyb.C6, yxbVar);
        vvaVar2.setTextSize(16);
        vvaVar2.setGravity(hi6.a0 ? 3 : 5);
        addView(vvaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ezb.s(imageView, cyb.g6, yxbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        vva vvaVar = this.a;
        yxb yxbVar = this.h;
        ezb.W(vvaVar, i2, yxbVar);
        vvaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        ezb.s(imageView, i, yxbVar, mode);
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

    public vva getTextView() {
        return this.a;
    }

    public vva getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            yxb yxbVar = this.h;
            if (i != 0) {
                cyb.i0.setColor(cyb.u0(i, yxbVar));
            }
            canvas.drawLine(bm.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? cyb.i0 : cyb.T0(yxbVar));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        vva vvaVar = this.b;
        int textHeight = (i5 - vvaVar.getTextHeight()) / 2;
        int M = hi6.a0 ? bm.M(24.0f) : 0;
        vvaVar.layout(M, textHeight, vvaVar.getMeasuredWidth() + M, vvaVar.getMeasuredHeight() + textHeight);
        vva vvaVar2 = this.a;
        int textHeight2 = (i5 - vvaVar2.getTextHeight()) / 2;
        int M2 = !hi6.a0 ? bm.M(this.f) : bm.M(24.0f);
        vvaVar2.layout(M2, textHeight2, vvaVar2.getMeasuredWidth() + M2, vvaVar2.getMeasuredHeight() + textHeight2);
        int M3 = bm.M(9.0f);
        boolean z2 = hi6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? bm.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - bm.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(48.0f);
        this.b.measure(ct8.f(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.a.measure(ct8.f(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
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
