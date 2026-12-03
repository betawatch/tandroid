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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class pu extends View implements yrb, pw {
    public final sm5 a;
    public final px b;
    public nw c;
    public nw d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockBlockquote n;

    public pu(Activity activity, sm5 sm5Var, px pxVar) {
        super(activity);
        this.a = sm5Var;
        this.b = pxVar;
    }

    @Override // pw
    public int getBoundLeft() {
        int i;
        sm5 sm5Var = this.a;
        sm5Var.getClass();
        int M = ol.M(18.0f);
        nw nwVar = this.c;
        if (nwVar != null) {
            i = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (nwVar.m() + nwVar.s) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            i = Math.min(i, (nwVar2.m() + nwVar2.s) - M);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return op8.h(sm5Var, 18.0f, i);
    }

    @Override // pw
    public int getBoundRight() {
        int i;
        sm5 sm5Var = this.a;
        sm5Var.getClass();
        int M = ol.M(18.0f);
        nw nwVar = this.c;
        if (nwVar != null) {
            i = Math.max(TLObject.FLAG_31, nwVar.n() + nwVar.s + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            i = Math.max(i, nwVar2.n() + nwVar2.s + M);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return op8.C(sm5Var, 18.0f, i);
    }

    @Override // pw
    public int getLastLineBoundRight() {
        nw nwVar = this.d;
        sm5 sm5Var = this.a;
        if (nwVar != null) {
            int o = nwVar.o() + nwVar.s;
            sm5Var.getClass();
            return ol.M(18.0f) + o;
        }
        nw nwVar2 = this.c;
        if (nwVar2 == null) {
            return -1;
        }
        int o2 = nwVar2.o() + nwVar2.s;
        sm5Var.getClass();
        return ol.M(18.0f) + o2;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return op8.a(this);
    }

    @Override // yrb
    public final void k(ArrayList arrayList) {
        nw nwVar = this.c;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            arrayList.add(nwVar2);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.k(this);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            nwVar2.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.h(this);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            nwVar2.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.n == null) {
            return;
        }
        nw nwVar = this.c;
        sm5 sm5Var = this.a;
        int i = 0;
        if (nwVar != null) {
            canvas.save();
            canvas.translate(this.f, this.h);
            o.s(sm5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.f, this.e);
            o.s(sm5Var, canvas, this, i);
            this.d.d(canvas, this);
            canvas.restore();
        }
        px pxVar = this.b;
        if (pxVar == null || !pxVar.H) {
            sm5Var.getClass();
            float M = ol.M((this.n.level * 14) + 18);
            float M2 = ol.M(6.0f);
            sm5Var.getClass();
            canvas.drawRect(M, M2, ol.M((this.n.level * 14) + 20), getMeasuredHeight() - ol.M(6.0f), o.s1);
        } else {
            canvas.drawRect(getMeasuredWidth() - ol.M(20.0f), ol.M(6.0f), ol.M(2.0f) + r3, getMeasuredHeight() - ol.M(6.0f), o.s1);
        }
        o.r(canvas, sm5Var, this.n, getMeasuredHeight());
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
        nw nwVar = this.c;
        px pxVar = this.b;
        sm5 sm5Var = this.a;
        if (nwVar != null && (g2 = o.g(sm5Var, pxVar, nwVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null && (g = o.g(sm5Var, pxVar, nwVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) pf6.M0(2131754868, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        pu puVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        sm5 sm5Var = this.a;
        sm5Var.getClass();
        this.h = ol.M(8.0f);
        if (this.n != null) {
            int h = op8.h(sm5Var, 50.0f, size);
            if (this.n.level > 0) {
                h -= ol.M(r2 * 14);
            }
            int i4 = h;
            TL_iv.pageBlockBlockquote pageblockblockquote = this.n;
            puVar = this;
            nw m = o.m(this.a, puVar, null, pageblockblockquote.text, i4, this.h, pageblockblockquote, this.b);
            puVar.c = m;
            if (m != null) {
                sm5Var.getClass();
                i3 = puVar.c.d.getHeight() + ol.M(8.0f);
            } else {
                i3 = 0;
            }
            int i5 = puVar.n.level;
            px pxVar = puVar.b;
            if (i5 > 0) {
                if (pxVar == null || !pxVar.H) {
                    puVar.f = op8.C(sm5Var, 32.0f, ol.M(i5 * 14));
                } else {
                    puVar.f = ol.M((i5 * 14) + 14);
                }
            } else if (pxVar == null || !pxVar.H) {
                sm5Var.getClass();
                puVar.f = ol.M(32.0f);
            } else {
                puVar.f = ol.M(14.0f);
            }
            int C = op8.C(sm5Var, 8.0f, i3);
            puVar.e = C;
            TL_iv.pageBlockBlockquote pageblockblockquote2 = puVar.n;
            nw m2 = o.m(puVar.a, puVar, null, pageblockblockquote2.caption, i4, C, pageblockblockquote2, puVar.b);
            puVar.d = m2;
            if (m2 != null) {
                sm5Var.getClass();
                i3 += puVar.d.d.getHeight() + ol.M(8.0f);
            }
            if (i3 != 0) {
                i3 = op8.C(sm5Var, 8.0f, i3);
            }
            nw nwVar = puVar.c;
            if (nwVar != null) {
                nwVar.s = puVar.f;
                nwVar.w = puVar.h;
            }
            nw nwVar2 = puVar.d;
            if (nwVar2 != null) {
                nwVar2.s = puVar.f;
                nwVar2.w = puVar.e;
            }
        } else {
            puVar = this;
            i3 = 1;
        }
        puVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.f, this.h)) {
            return true;
        }
        return o.i(this.a, this.b, motionEvent, this, this.d, this.f, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockBlockquote pageblockblockquote) {
        this.n = pageblockblockquote;
        requestLayout();
    }
}
