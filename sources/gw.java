// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gw extends FrameLayout implements ete {
    public final ik5 a;
    public final hy b;
    public Drawable c;
    public gx d;
    public gx e;
    public final ImageReceiver f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public wjc y;

    public gw(Activity activity, ik5 ik5Var, hy hyVar) {
        super(activity);
        this.a = ik5Var;
        this.b = hyVar;
        setWillNotDraw(false);
        this.f = new ImageReceiver(this);
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        gx gxVar = this.d;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
        gx gxVar2 = this.e;
        if (gxVar2 != null) {
            arrayList.add(gxVar2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.d;
        if (gxVar != null) {
            gxVar.k(this);
        }
        gx gxVar2 = this.e;
        if (gxVar2 != null) {
            gxVar2.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.d;
        if (gxVar != null) {
            gxVar.f(this);
        }
        gx gxVar2 = this.e;
        if (gxVar2 != null) {
            gxVar2.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.y == null) {
            return;
        }
        Paint paint = eve.Q1;
        int i = eve.af;
        ik5 ik5Var = this.a;
        ((l) ik5Var).getClass();
        paint.setColor(eve.t0(i));
        ImageReceiver imageReceiver = this.f;
        canvas.drawRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), imageReceiver.w(), eve.Q1);
        float q = imageReceiver.q();
        Drawable[] drawableArr = eve.M4;
        int i2 = 0;
        int intrinsicWidth = (int) (q - (drawableArr[0].getIntrinsicWidth() / 2));
        int r = (int) (imageReceiver.r() - (drawableArr[0].getIntrinsicHeight() / 2));
        Drawable drawable = drawableArr[0];
        drawable.setBounds(intrinsicWidth, r, drawable.getIntrinsicWidth() + intrinsicWidth, drawableArr[0].getIntrinsicHeight() + r);
        drawableArr[0].draw(canvas);
        imageReceiver.g(canvas);
        if (this.x == 2 && imageReceiver.D()) {
            Drawable drawable2 = this.c;
            if (drawable2 == null) {
                drawable2 = getContext().getDrawable(R.drawable.map_pin).mutate();
                this.c = drawable2;
            }
            int intrinsicWidth2 = (int) (drawable2.getIntrinsicWidth() * 0.8f);
            int intrinsicHeight = (int) (this.c.getIntrinsicHeight() * 0.8f);
            int x = (int) op1.x(imageReceiver.Q0, intrinsicWidth2, 2.0f, imageReceiver.O0);
            int i3 = (int) (((imageReceiver.R0 / 2.0f) - intrinsicHeight) + imageReceiver.P0);
            this.c.setAlpha((int) (imageReceiver.l1 * 255.0f));
            this.c.setBounds(x, i3, intrinsicWidth2 + x, intrinsicHeight + i3);
            this.c.draw(canvas);
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.n, this.r);
            l.s(ik5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
            i2 = 1;
        }
        if (this.e != null) {
            canvas.save();
            canvas.translate(this.n, this.r + this.s);
            l.s(ik5Var, canvas, this, i2);
            this.e.d(canvas, this);
            canvas.restore();
        }
        l.r(canvas, ik5Var, this.y, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(md6.M0(2131748296, null));
        if (this.d != null) {
            sb.append(", ");
            sb.append(this.d.d.getText());
        }
        accessibilityNodeInfo.setText(sb.toString());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int M;
        int i5;
        int i6;
        int size = View.MeasureSpec.getSize(i);
        wjc wjcVar = this.y;
        if (wjcVar != null) {
            if (wjcVar.level > 0) {
                i4 = pm.M(18.0f) + pm.M(r0 * 14);
                this.n = i4;
                i5 = qm8.C(18.0f, i4, size);
                M = i5;
            } else {
                this.n = pm.M(18.0f);
                i4 = 0;
                M = size - pm.M(36.0f);
                i5 = size;
            }
            wjc wjcVar2 = this.y;
            int i7 = (int) ((i5 / wjcVar2.w) * wjcVar2.h);
            Point point = pm.q;
            int max = (int) ((Math.max(point.x, point.y) - pm.M(56.0f)) * 0.9f);
            if (i7 > max) {
                wjc wjcVar3 = this.y;
                i5 = (int) ((max / wjcVar3.h) * wjcVar3.w);
                i4 += ((size - i4) - i5) / 2;
                i6 = max;
            } else {
                i6 = i7;
            }
            float f = i4;
            float M2 = (this.h || this.y.level > 0) ? 0.0f : pm.M(8.0f);
            float f2 = i5;
            float f3 = i6;
            ImageReceiver imageReceiver = this.f;
            imageReceiver.g0(f, M2, f2, f3);
            int i8 = ((l) this.a).b0;
            dwb dwbVar = this.y.geo;
            double d = dwbVar.lat;
            double d2 = dwbVar._long;
            float f4 = pm.p;
            String f0 = pm.f0(i8, d, d2, (int) (f2 / f4), (int) (f3 / f4), true, 15, -1);
            dwb dwbVar2 = this.y.geo;
            float f5 = pm.p;
            k6g b = k6g.b(dwbVar2, (int) (f2 / f5), (int) (f3 / f5), 15, Math.min(2, (int) Math.ceil(f5)));
            int i9 = rd7.w1(i8).k3;
            this.x = i9;
            hy hyVar = this.b;
            if (i9 == 2) {
                imageReceiver.b0(vo5.p(b), null, null, null, hyVar != null ? hyVar.I : null, 0);
            } else {
                imageReceiver.c0(f0, null, null, null, 0L);
            }
            int M3 = (int) (imageReceiver.P0 + imageReceiver.R0 + pm.M(8.0f));
            this.r = M3;
            wjc wjcVar4 = this.y;
            gx m = l.m(this.a, this, null, wjcVar4.caption.text, M, M3, wjcVar4, this.b);
            this.d = m;
            if (m != null) {
                int height = this.d.d.getHeight() + pm.M(4.0f);
                this.s = height;
                i6 = s98.u(4.0f, height, i6);
                gx gxVar = this.d;
                gxVar.s = this.n;
                gxVar.w = this.r;
            }
            int i10 = i6;
            wjc wjcVar5 = this.y;
            gx n = l.n(this.a, this, null, wjcVar5.caption.credit, M, 0, wjcVar5, (hyVar == null || !hyVar.K) ? Layout.Alignment.ALIGN_NORMAL : pya.a(), 0, this.b);
            this.e = n;
            if (n != null) {
                i10 += this.e.d.getHeight() + pm.M(4.0f);
                gx gxVar2 = this.e;
                gxVar2.s = this.n;
                gxVar2.w = this.r + this.s;
            }
            if (!this.h && this.y.level <= 0) {
                i10 += pm.M(8.0f);
            }
            i3 = pm.M(8.0f) + i10;
        } else {
            i3 = 1;
        }
        setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() == 0 && this.f.G(x, y)) {
            this.w = true;
        } else if (motionEvent.getAction() == 1 && this.w) {
            this.w = false;
            try {
                dwb dwbVar = this.y.geo;
                double d = dwbVar.lat;
                double d2 = dwbVar._long;
                getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:" + d + "," + d2 + "?q=" + d + "," + d2)));
            } catch (Exception e) {
                xc4.g(e, true);
            }
        } else if (motionEvent.getAction() == 3) {
            this.w = false;
        }
        if (!this.w) {
            if (!l.i(this.a, this.b, motionEvent, this, this.d, this.n, this.r)) {
                if (!l.i(this.a, this.b, motionEvent, this, this.e, this.n, this.r + this.s) && !super.onTouchEvent(motionEvent)) {
                    return false;
                }
            }
        }
        return true;
    }
}
