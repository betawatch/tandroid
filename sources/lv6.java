// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class lv6 extends FrameLayout {
    public final t3b a;
    public final t3b b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final f6c h;

    public lv6(Context context, f6c f6cVar) {
        super(context);
        this.e = 0;
        this.f = 71;
        this.h = f6cVar;
        t3b t3bVar = new t3b(context);
        this.a = t3bVar;
        m7c.W(t3bVar, j6c.A6, f6cVar);
        t3bVar.setTextSize(16);
        t3bVar.setGravity(on6.a0 ? 5 : 3);
        addView(t3bVar);
        t3b t3bVar2 = new t3b(context);
        this.b = t3bVar2;
        m7c.W(t3bVar2, j6c.C6, f6cVar);
        t3bVar2.setTextSize(16);
        t3bVar2.setGravity(on6.a0 ? 3 : 5);
        addView(t3bVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        m7c.s(imageView, j6c.g6, f6cVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        t3b t3bVar = this.a;
        f6c f6cVar = this.h;
        m7c.W(t3bVar, i2, f6cVar);
        t3bVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        m7c.s(imageView, i, f6cVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = cm.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return cm.M(56.0f);
    }

    public t3b getTextView() {
        return this.a;
    }

    public t3b getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            f6c f6cVar = this.h;
            if (i != 0) {
                j6c.i0.setColor(j6c.u0(i, f6cVar));
            }
            canvas.drawLine(cm.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? j6c.i0 : j6c.T0(f6cVar));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        t3b t3bVar = this.b;
        int textHeight = (i5 - t3bVar.getTextHeight()) / 2;
        int M = on6.a0 ? cm.M(24.0f) : 0;
        t3bVar.layout(M, textHeight, t3bVar.getMeasuredWidth() + M, t3bVar.getMeasuredHeight() + textHeight);
        t3b t3bVar2 = this.a;
        int textHeight2 = (i5 - t3bVar2.getTextHeight()) / 2;
        int M2 = !on6.a0 ? cm.M(this.f) : cm.M(24.0f);
        t3bVar2.layout(M2, textHeight2, t3bVar2.getMeasuredWidth() + M2, t3bVar2.getMeasuredHeight() + textHeight2);
        int M3 = cm.M(9.0f);
        boolean z2 = on6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? cm.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - cm.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = cm.M(48.0f);
        this.b.measure(wz8.f(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30));
        this.a.measure(wz8.f(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), TLObject.FLAG_30));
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
