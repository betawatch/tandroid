// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nv extends View implements zse, ix {
    public final gm5 a;
    public final iy b;
    public gx c;
    public gx d;
    public int e;
    public int f;
    public int h;
    public dkc n;

    public nv(Activity activity, gm5 gm5Var, iy iyVar) {
        super(activity);
        this.a = gm5Var;
        this.b = iyVar;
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

    @Override // ix
    public int getBoundLeft() {
        int i;
        gm5 gm5Var = this.a;
        gm5Var.getClass();
        int M = pm.M(18.0f);
        gx gxVar = this.c;
        if (gxVar != null) {
            i = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (gxVar.m() + gxVar.s) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            i = Math.min(i, (gxVar2.m() + gxVar2.s) - M);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return qp8.i(gm5Var, 18.0f, i);
    }

    @Override // ix
    public int getBoundRight() {
        int i;
        gm5 gm5Var = this.a;
        gm5Var.getClass();
        int M = pm.M(18.0f);
        gx gxVar = this.c;
        if (gxVar != null) {
            i = Math.max(TLObject.FLAG_31, gxVar.n() + gxVar.s + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            i = Math.max(i, gxVar2.n() + gxVar2.s + M);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return qp8.D(gm5Var, 18.0f, i);
    }

    @Override // ix
    public int getLastLineBoundRight() {
        gx gxVar = this.d;
        gm5 gm5Var = this.a;
        if (gxVar != null) {
            int o = gxVar.o() + gxVar.s;
            gm5Var.getClass();
            return pm.M(18.0f) + o;
        }
        gx gxVar2 = this.c;
        if (gxVar2 == null) {
            return -1;
        }
        int o2 = gxVar2.o() + gxVar2.s;
        gm5Var.getClass();
        return pm.M(18.0f) + o2;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return qp8.a(this);
    }

    @Override // android.view.View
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

    @Override // android.view.View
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
        if (this.n == null) {
            return;
        }
        gx gxVar = this.c;
        gm5 gm5Var = this.a;
        int i = 0;
        if (gxVar != null) {
            canvas.save();
            canvas.translate(this.f, this.h);
            l.s(gm5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.f, this.e);
            l.s(gm5Var, canvas, this, i);
            this.d.d(canvas, this);
            canvas.restore();
        }
        iy iyVar = this.b;
        if (iyVar == null || !iyVar.K) {
            gm5Var.getClass();
            float M = pm.M((this.n.level * 14) + 18);
            float M2 = pm.M(6.0f);
            gm5Var.getClass();
            canvas.drawRect(M, M2, pm.M((this.n.level * 14) + 20), getMeasuredHeight() - pm.M(6.0f), l.v1);
        } else {
            canvas.drawRect(getMeasuredWidth() - pm.M(20.0f), pm.M(6.0f), pm.M(2.0f) + r3, getMeasuredHeight() - pm.M(6.0f), l.v1);
        }
        l.r(canvas, gm5Var, this.n, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence g;
        CharSequence g2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        gx gxVar = this.c;
        iy iyVar = this.b;
        gm5 gm5Var = this.a;
        if (gxVar != null && (g2 = l.g(gm5Var, iyVar, gxVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null && (g = l.g(gm5Var, iyVar, gxVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) rf6.M0(2131754868, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        nv nvVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        gm5 gm5Var = this.a;
        gm5Var.getClass();
        this.h = pm.M(8.0f);
        if (this.n != null) {
            int i4 = qp8.i(gm5Var, 50.0f, size);
            if (this.n.level > 0) {
                i4 -= pm.M(r2 * 14);
            }
            int i5 = i4;
            dkc dkcVar = this.n;
            nvVar = this;
            gx m = l.m(this.a, nvVar, null, dkcVar.text, i5, this.h, dkcVar, this.b);
            nvVar.c = m;
            if (m != null) {
                gm5Var.getClass();
                i3 = nvVar.c.d.getHeight() + pm.M(8.0f);
            } else {
                i3 = 0;
            }
            int i6 = nvVar.n.level;
            iy iyVar = nvVar.b;
            if (i6 > 0) {
                if (iyVar == null || !iyVar.K) {
                    nvVar.f = qp8.D(gm5Var, 32.0f, pm.M(i6 * 14));
                } else {
                    nvVar.f = pm.M((i6 * 14) + 14);
                }
            } else if (iyVar == null || !iyVar.K) {
                gm5Var.getClass();
                nvVar.f = pm.M(32.0f);
            } else {
                nvVar.f = pm.M(14.0f);
            }
            int D = qp8.D(gm5Var, 8.0f, i3);
            nvVar.e = D;
            dkc dkcVar2 = nvVar.n;
            gx m2 = l.m(nvVar.a, nvVar, null, dkcVar2.caption_text, i5, D, dkcVar2, nvVar.b);
            nvVar.d = m2;
            if (m2 != null) {
                gm5Var.getClass();
                i3 += nvVar.d.d.getHeight() + pm.M(8.0f);
            }
            if (i3 != 0) {
                i3 = qp8.D(gm5Var, 8.0f, i3);
            }
            gx gxVar = nvVar.c;
            if (gxVar != null) {
                gxVar.s = nvVar.f;
                gxVar.w = nvVar.h;
            }
            gx gxVar2 = nvVar.d;
            if (gxVar2 != null) {
                gxVar2.s = nvVar.f;
                gxVar2.w = nvVar.e;
            }
        } else {
            nvVar = this;
            i3 = 1;
        }
        nvVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (l.i(this.a, this.b, motionEvent, this, this.c, this.f, this.h)) {
            return true;
        }
        return l.i(this.a, this.b, motionEvent, this, this.d, this.f, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(dkc dkcVar) {
        this.n = dkcVar;
        requestLayout();
    }
}
