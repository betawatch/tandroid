// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public class gq6 extends FrameLayout {
    public final hua a;
    public final hua b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final wie h;

    public gq6(Context context, wie wieVar) {
        super(context);
        this.e = 0;
        this.f = 71;
        this.h = wieVar;
        hua huaVar = new hua(context);
        this.a = huaVar;
        cke.W(huaVar, aje.A6, wieVar);
        huaVar.setTextSize(16);
        huaVar.setGravity(ki6.a0 ? 5 : 3);
        addView(huaVar);
        hua huaVar2 = new hua(context);
        this.b = huaVar2;
        cke.W(huaVar2, aje.C6, wieVar);
        huaVar2.setTextSize(16);
        huaVar2.setGravity(ki6.a0 ? 3 : 5);
        addView(huaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        cke.s(imageView, aje.g6, wieVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        hua huaVar = this.a;
        wie wieVar = this.h;
        cke.W(huaVar, i2, wieVar);
        huaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        cke.s(imageView, i, wieVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = nm.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return nm.M(56.0f);
    }

    public hua getTextView() {
        return this.a;
    }

    public hua getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            wie wieVar = this.h;
            if (i != 0) {
                aje.i0.setColor(aje.u0(i, wieVar));
            }
            canvas.drawLine(nm.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? aje.i0 : aje.V0(wieVar));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        hua huaVar = this.b;
        int textHeight = (i5 - huaVar.getTextHeight()) / 2;
        int M = ki6.a0 ? nm.M(24.0f) : 0;
        huaVar.layout(M, textHeight, huaVar.getMeasuredWidth() + M, huaVar.getMeasuredHeight() + textHeight);
        hua huaVar2 = this.a;
        int textHeight2 = (i5 - huaVar2.getTextHeight()) / 2;
        int M2 = !ki6.a0 ? nm.M(this.f) : nm.M(24.0f);
        huaVar2.layout(M2, textHeight2, huaVar2.getMeasuredWidth() + M2, huaVar2.getMeasuredHeight() + textHeight2);
        int M3 = nm.M(9.0f);
        boolean z2 = ki6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? nm.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - nm.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = nm.M(48.0f);
        this.b.measure(vs8.g(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
        this.a.measure(vs8.g(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), TLObject.FLAG_30));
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
