// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class mw6 extends FrameLayout {
    public final j4b a;
    public final j4b b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final bqd h;

    public mw6(Context context, bqd bqdVar) {
        super(context);
        this.e = 0;
        this.f = 71;
        this.h = bqdVar;
        j4b j4bVar = new j4b(context);
        this.a = j4bVar;
        hrd.W(j4bVar, fqd.A6, bqdVar);
        j4bVar.setTextSize(16);
        j4bVar.setGravity(oo6.a0 ? 5 : 3);
        addView(j4bVar);
        j4b j4bVar2 = new j4b(context);
        this.b = j4bVar2;
        hrd.W(j4bVar2, fqd.C6, bqdVar);
        j4bVar2.setTextSize(16);
        j4bVar2.setGravity(oo6.a0 ? 3 : 5);
        addView(j4bVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hrd.s(imageView, fqd.g6, bqdVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        j4b j4bVar = this.a;
        bqd bqdVar = this.h;
        hrd.W(j4bVar, i2, bqdVar);
        j4bVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        hrd.s(imageView, i, bqdVar, mode);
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

    public j4b getTextView() {
        return this.a;
    }

    public j4b getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            bqd bqdVar = this.h;
            if (i != 0) {
                fqd.i0.setColor(fqd.u0(i, bqdVar));
            }
            canvas.drawLine(an.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? fqd.i0 : fqd.V0(bqdVar));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        j4b j4bVar = this.b;
        int textHeight = (i5 - j4bVar.getTextHeight()) / 2;
        int M = oo6.a0 ? an.M(24.0f) : 0;
        j4bVar.layout(M, textHeight, j4bVar.getMeasuredWidth() + M, j4bVar.getMeasuredHeight() + textHeight);
        j4b j4bVar2 = this.a;
        int textHeight2 = (i5 - j4bVar2.getTextHeight()) / 2;
        int M2 = !oo6.a0 ? an.M(this.f) : an.M(24.0f);
        j4bVar2.layout(M2, textHeight2, j4bVar2.getMeasuredWidth() + M2, j4bVar2.getMeasuredHeight() + textHeight2);
        int M3 = an.M(9.0f);
        boolean z2 = oo6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? an.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - an.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = an.M(48.0f);
        this.b.measure(g09.g(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
        this.a.measure(g09.g(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), TLObject.FLAG_30));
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
