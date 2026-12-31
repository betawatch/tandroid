// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uv extends FrameLayout implements zse {
    public final pv a;
    public final xs b;
    public gx c;
    public gx d;
    public int e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public jkc s;
    public final tv w;
    public final iy x;
    public final /* synthetic */ l y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uv(l lVar, Activity activity, iy iyVar) {
        super(activity);
        this.y = lVar;
        this.w = new tv(this);
        this.x = iyVar;
        byte b = 0;
        pv pvVar = new pv(b, activity, this);
        this.a = pvVar;
        byte b2 = 1;
        pvVar.i(new ys(this, b2));
        qv qvVar = new qv(this, b);
        qvVar.O = new rv(this, b);
        pvVar.setLayoutManager(qvVar);
        xs xsVar = new xs(this, b2);
        this.b = xsVar;
        pvVar.setAdapter(xsVar);
        addView(pvVar, g2i.c(-2.0f, -1));
        setWillNotDraw(false);
    }

    @Override // zse
    public final void f(ArrayList arrayList) {
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            arrayList.add(gxVar2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.k(this);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            gxVar2.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.h(this);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            gxVar2.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.s != null) {
            gx gxVar = this.c;
            l lVar = this.y;
            int i = 0;
            if (gxVar != null) {
                canvas.save();
                canvas.translate(this.f, this.h);
                l.s(lVar, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.f, this.h + this.n);
                l.s(lVar, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(rf6.M0(2131754891, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        if (this.d != null) {
            sb.append(", ");
            sb.append(this.d.d.getText());
        }
        accessibilityNodeInfo.setText(sb);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.e;
        int M = pm.M(8.0f);
        int i6 = this.e;
        pv pvVar = this.a;
        pvVar.layout(i5, M, pvVar.getMeasuredWidth() + i6, pm.M(8.0f) + pvVar.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        uv uvVar;
        int M;
        int i3;
        int i4 = 1;
        this.r = true;
        int size = View.MeasureSpec.getSize(i);
        jkc jkcVar = this.s;
        if (jkcVar != null) {
            if (jkcVar.level > 0) {
                int M2 = pm.M(18.0f) + pm.M(r15 * 14);
                this.e = M2;
                this.f = M2;
                i3 = qp8.C(18.0f, M2, size);
                M = i3;
            } else {
                this.e = 0;
                this.f = pm.M(18.0f);
                M = size - pm.M(36.0f);
                i3 = size;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30);
            pv pvVar = this.a;
            pvVar.measure(makeMeasureSpec, 0);
            int measuredHeight = pvVar.getMeasuredHeight();
            int M3 = pm.M(8.0f) + measuredHeight;
            this.h = M3;
            jkc jkcVar2 = this.s;
            urc urcVar = jkcVar2.caption.text;
            HashSet hashSet = l.g1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            l lVar = this.y;
            uvVar = this;
            gx n = l.n(lVar, uvVar, null, urcVar, M, M3, jkcVar2, alignment, 0, this.x);
            uvVar.c = n;
            if (n != null) {
                int height = uvVar.c.d.getHeight() + pm.M(4.0f);
                uvVar.n = height;
                measuredHeight = dd8.v(4.0f, height, measuredHeight);
                gx gxVar = uvVar.c;
                gxVar.s = uvVar.f;
                gxVar.w = uvVar.h;
            } else {
                uvVar.n = 0;
            }
            jkc jkcVar3 = uvVar.s;
            urc urcVar2 = jkcVar3.caption.credit;
            if (uvVar.x.K) {
                alignment = o3b.a();
            }
            gx n2 = l.n(lVar, uvVar, null, urcVar2, M, 0, jkcVar3, alignment, 0, uvVar.x);
            uvVar.d = n2;
            if (n2 != null) {
                measuredHeight += uvVar.d.d.getHeight() + pm.M(4.0f);
                gx gxVar2 = uvVar.d;
                gxVar2.s = uvVar.f;
                gxVar2.w = uvVar.h + uvVar.n;
            }
            int M4 = pm.M(16.0f) + measuredHeight;
            jkc jkcVar4 = uvVar.s;
            i4 = (jkcVar4.level <= 0 || jkcVar4.bottom) ? M4 : pm.M(8.0f) + M4;
        } else {
            uvVar = this;
        }
        uvVar.setMeasuredDimension(size, i4);
        uvVar.r = false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        gx gxVar = this.c;
        int i = this.f;
        int i2 = this.h;
        l lVar = this.y;
        if (l.i(lVar, this.x, motionEvent, this, gxVar, i, i2)) {
            return true;
        }
        return l.i(lVar, this.x, motionEvent, this, this.d, this.f, this.h + this.n) || super.onTouchEvent(motionEvent);
    }
}
