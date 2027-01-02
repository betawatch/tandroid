// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class fl6 extends FrameLayout {
    public final nka a;
    public final nka b;
    public final ImageView c;
    public boolean d;
    public int e;
    public int f;
    public final ave h;

    public fl6(Context context, ave aveVar) {
        super(context);
        this.e = 0;
        this.f = 71;
        this.h = aveVar;
        nka nkaVar = new nka(context);
        this.a = nkaVar;
        fwe.W(nkaVar, eve.A6, aveVar);
        nkaVar.setTextSize(16);
        nkaVar.setGravity(md6.a0 ? 5 : 3);
        addView(nkaVar);
        nka nkaVar2 = new nka(context);
        this.b = nkaVar2;
        fwe.W(nkaVar2, eve.C6, aveVar);
        nkaVar2.setTextSize(16);
        nkaVar2.setGravity(md6.a0 ? 3 : 5);
        addView(nkaVar2);
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        fwe.s(imageView, eve.g6, aveVar, PorterDuff.Mode.MULTIPLY);
        addView(imageView);
    }

    public final void a(int i, int i2) {
        nka nkaVar = this.a;
        ave aveVar = this.h;
        fwe.W(nkaVar, i2, aveVar);
        nkaVar.setTag(Integer.valueOf(i2));
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ImageView imageView = this.c;
        fwe.s(imageView, i, aveVar, mode);
        imageView.setTag(Integer.valueOf(i));
    }

    public final void b(int i, int i2, String str, boolean z) {
        this.a.l(str, false);
        this.b.setVisibility(4);
        int M = pm.M(i2);
        ImageView imageView = this.c;
        imageView.setPadding(0, M, 0, 0);
        imageView.setImageResource(i);
        this.d = z;
        setWillNotDraw(!z);
    }

    public int getFullHeight() {
        return pm.M(56.0f);
    }

    public nka getTextView() {
        return this.a;
    }

    public nka getValueTextView() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.d) {
            int i = this.e;
            ave aveVar = this.h;
            if (i != 0) {
                eve.i0.setColor(eve.u0(i, aveVar));
            }
            canvas.drawLine(pm.M(this.f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, this.e != 0 ? eve.i0 : eve.V0(aveVar));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = i3 - i;
        nka nkaVar = this.b;
        int textHeight = (i5 - nkaVar.getTextHeight()) / 2;
        int M = md6.a0 ? pm.M(24.0f) : 0;
        nkaVar.layout(M, textHeight, nkaVar.getMeasuredWidth() + M, nkaVar.getMeasuredHeight() + textHeight);
        nka nkaVar2 = this.a;
        int textHeight2 = (i5 - nkaVar2.getTextHeight()) / 2;
        int M2 = !md6.a0 ? pm.M(this.f) : pm.M(24.0f);
        nkaVar2.layout(M2, textHeight2, nkaVar2.getMeasuredWidth() + M2, nkaVar2.getMeasuredHeight() + textHeight2);
        int M3 = pm.M(9.0f);
        boolean z2 = md6.a0;
        ImageView imageView = this.c;
        int M4 = !z2 ? pm.M(21.0f) : (i6 - imageView.getMeasuredWidth()) - pm.M(21.0f);
        imageView.layout(M4, M3, imageView.getMeasuredWidth() + M4, imageView.getMeasuredHeight() + M3);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = pm.M(48.0f);
        this.b.measure(qm8.g(24.0f, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
        this.a.measure(qm8.g(this.f + 24, size, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_30));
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
