// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class eq6 extends FrameLayout {
    public final yva a;
    public final yva b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final cyb h;

    public eq6(Context context, cyb cybVar) {
        super(context);
        this.e = 0;
        this.f = 71;
        this.h = cybVar;
        yva yvaVar = new yva(context);
        this.a = yvaVar;
        izb.W(yvaVar, gyb.A6, cybVar);
        yvaVar.setTextSize(16);
        yvaVar.setGravity(ki6.a0 ? 5 : 3);
        addView(yvaVar);
        yva yvaVar2 = new yva(context);
        this.b = yvaVar2;
        izb.W(yvaVar2, gyb.C6, cybVar);
        yvaVar2.setTextSize(16);
        yvaVar2.setGravity(ki6.a0 ? 3 : 5);
        addView(yvaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        izb.s(imageView, gyb.g6, cybVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        yva yvaVar = this.a;
        cyb cybVar = this.h;
        izb.W(yvaVar, i2, cybVar);
        yvaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        izb.s(imageView, i, cybVar, mode);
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

    public yva getTextView() {
        return this.a;
    }

    public yva getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            cyb cybVar = this.h;
            if (i != 0) {
                gyb.i0.setColor(gyb.u0(i, cybVar));
            }
            canvas.drawLine(bm.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? gyb.i0 : gyb.T0(cybVar));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        yva yvaVar = this.b;
        int textHeight = (i5 - yvaVar.getTextHeight()) / 2;
        int M = ki6.a0 ? bm.M(24.0f) : 0;
        yvaVar.layout(M, textHeight, yvaVar.getMeasuredWidth() + M, yvaVar.getMeasuredHeight() + textHeight);
        yva yvaVar2 = this.a;
        int textHeight2 = (i5 - yvaVar2.getTextHeight()) / 2;
        int M2 = !ki6.a0 ? bm.M(this.f) : bm.M(24.0f);
        yvaVar2.layout(M2, textHeight2, yvaVar2.getMeasuredWidth() + M2, yvaVar2.getMeasuredHeight() + textHeight2);
        int M3 = bm.M(9.0f);
        boolean z2 = ki6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? bm.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - bm.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = bm.M(48.0f);
        this.b.measure(ft8.f(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        this.a.measure(ft8.f(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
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
