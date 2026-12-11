// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class fp6 extends FrameLayout {
    public final kua a;
    public final kua b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final ewb h;

    public fp6(Context context, ewb ewbVar) {
        super(context);
        this.e = 0;
        this.f = 71;
        this.h = ewbVar;
        kua kuaVar = new kua(context);
        this.a = kuaVar;
        hxb.W(kuaVar, jwb.G6, ewbVar);
        kuaVar.setTextSize(16);
        kuaVar.setGravity(jh6.a0 ? 5 : 3);
        addView(kuaVar);
        kua kuaVar2 = new kua(context);
        this.b = kuaVar2;
        hxb.W(kuaVar2, jwb.I6, ewbVar);
        kuaVar2.setTextSize(16);
        kuaVar2.setGravity(jh6.a0 ? 3 : 5);
        addView(kuaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hxb.s(imageView, jwb.m6, ewbVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        kua kuaVar = this.a;
        ewb ewbVar = this.h;
        hxb.W(kuaVar, i2, ewbVar);
        kuaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        hxb.s(imageView, i, ewbVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = am.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return am.M(56.0f);
    }

    public kua getTextView() {
        return this.a;
    }

    public kua getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            ewb ewbVar = this.h;
            if (i != 0) {
                jwb.k0.setColor(jwb.w0(i, ewbVar));
            }
            canvas.drawLine(am.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? jwb.k0 : jwb.V0("paintDivider", ewbVar));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        kua kuaVar = this.b;
        int textHeight = (i5 - kuaVar.getTextHeight()) / 2;
        int M = jh6.a0 ? am.M(24.0f) : 0;
        kuaVar.layout(M, textHeight, kuaVar.getMeasuredWidth() + M, kuaVar.getMeasuredHeight() + textHeight);
        kua kuaVar2 = this.a;
        int textHeight2 = (i5 - kuaVar2.getTextHeight()) / 2;
        int M2 = !jh6.a0 ? am.M(this.f) : am.M(24.0f);
        kuaVar2.layout(M2, textHeight2, kuaVar2.getMeasuredWidth() + M2, kuaVar2.getMeasuredHeight() + textHeight2);
        int M3 = am.M(9.0f);
        boolean z2 = jh6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? am.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - am.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = am.M(48.0f);
        this.b.measure(zr8.f(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30));
        this.a.measure(zr8.f(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(20.0f), TLObject.FLAG_30));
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
