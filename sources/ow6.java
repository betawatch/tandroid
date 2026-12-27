// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class ow6 extends FrameLayout {
    public final i5b a;
    public final i5b b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final krd h;

    public ow6(Context context, krd krdVar) {
        super(context);
        this.e = 0;
        this.f = 71;
        this.h = krdVar;
        i5b i5bVar = new i5b(context);
        this.a = i5bVar;
        qsd.W(i5bVar, ord.A6, krdVar);
        i5bVar.setTextSize(16);
        i5bVar.setGravity(qo6.a0 ? 5 : 3);
        addView(i5bVar);
        i5b i5bVar2 = new i5b(context);
        this.b = i5bVar2;
        qsd.W(i5bVar2, ord.C6, krdVar);
        i5bVar2.setTextSize(16);
        i5bVar2.setGravity(qo6.a0 ? 3 : 5);
        addView(i5bVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qsd.s(imageView, ord.g6, krdVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        i5b i5bVar = this.a;
        krd krdVar = this.h;
        qsd.W(i5bVar, i2, krdVar);
        i5bVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        qsd.s(imageView, i, krdVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = an.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return an.M(56.0f);
    }

    public i5b getTextView() {
        return this.a;
    }

    public i5b getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            krd krdVar = this.h;
            if (i != 0) {
                ord.i0.setColor(ord.u0(i, krdVar));
            }
            canvas.drawLine(an.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? ord.i0 : ord.V0(krdVar));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        i5b i5bVar = this.b;
        int textHeight = (i5 - i5bVar.getTextHeight()) / 2;
        int M = qo6.a0 ? an.M(24.0f) : 0;
        i5bVar.layout(M, textHeight, i5bVar.getMeasuredWidth() + M, i5bVar.getMeasuredHeight() + textHeight);
        i5b i5bVar2 = this.a;
        int textHeight2 = (i5 - i5bVar2.getTextHeight()) / 2;
        int M2 = !qo6.a0 ? an.M(this.f) : an.M(24.0f);
        i5bVar2.layout(M2, textHeight2, i5bVar2.getMeasuredWidth() + M2, i5bVar2.getMeasuredHeight() + textHeight2);
        int M3 = an.M(9.0f);
        boolean z2 = qo6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? an.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - an.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = an.M(48.0f);
        this.b.measure(g19.g(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
        this.a.measure(g19.g(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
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
