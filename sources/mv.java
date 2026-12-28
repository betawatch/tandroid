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
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mv extends View implements bhe, mx {
    public final kp5 a;
    public final my b;
    public kx c;
    public kx d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockBlockquote n;

    public mv(Activity activity, kp5 kp5Var, my myVar) {
        super(activity);
        this.a = kp5Var;
        this.b = myVar;
    }

    @Override // mx
    public int getBoundLeft() {
        int i;
        kp5 kp5Var = this.a;
        kp5Var.getClass();
        int M = nm.M(18.0f);
        kx kxVar = this.c;
        if (kxVar != null) {
            i = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (kxVar.m() + kxVar.s) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            i = Math.min(i, (kxVar2.m() + kxVar2.s) - M);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return vs8.i(kp5Var, 18.0f, i);
    }

    @Override // mx
    public int getBoundRight() {
        int i;
        kp5 kp5Var = this.a;
        kp5Var.getClass();
        int M = nm.M(18.0f);
        kx kxVar = this.c;
        if (kxVar != null) {
            i = Math.max(TLObject.FLAG_31, kxVar.n() + kxVar.s + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            i = Math.max(i, kxVar2.n() + kxVar2.s + M);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return vs8.D(kp5Var, 18.0f, i);
    }

    @Override // mx
    public int getLastLineBoundRight() {
        kx kxVar = this.d;
        kp5 kp5Var = this.a;
        if (kxVar != null) {
            int o = kxVar.o() + kxVar.s;
            kp5Var.getClass();
            return nm.M(18.0f) + o;
        }
        kx kxVar2 = this.c;
        if (kxVar2 == null) {
            return -1;
        }
        int o2 = kxVar2.o() + kxVar2.s;
        kp5Var.getClass();
        return nm.M(18.0f) + o2;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return vs8.a(this);
    }

    @Override // bhe
    public final void h(ArrayList arrayList) {
        kx kxVar = this.c;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            arrayList.add(kxVar2);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.k(this);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            kxVar2.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.h(this);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            kxVar2.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.n == null) {
            return;
        }
        kx kxVar = this.c;
        kp5 kp5Var = this.a;
        int i = 0;
        if (kxVar != null) {
            canvas.save();
            canvas.translate(this.f, this.h);
            l.s(kp5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.f, this.e);
            l.s(kp5Var, canvas, this, i);
            this.d.d(canvas, this);
            canvas.restore();
        }
        my myVar = this.b;
        if (myVar == null || !myVar.K) {
            kp5Var.getClass();
            float M = nm.M((this.n.level * 14) + 18);
            float M2 = nm.M(6.0f);
            kp5Var.getClass();
            canvas.drawRect(M, M2, nm.M((this.n.level * 14) + 20), getMeasuredHeight() - nm.M(6.0f), l.v1);
        } else {
            canvas.drawRect(getMeasuredWidth() - nm.M(20.0f), nm.M(6.0f), nm.M(2.0f) + r3, getMeasuredHeight() - nm.M(6.0f), l.v1);
        }
        l.r(canvas, kp5Var, this.n, getMeasuredHeight());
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
        kx kxVar = this.c;
        my myVar = this.b;
        kp5 kp5Var = this.a;
        if (kxVar != null && (g2 = l.g(kp5Var, myVar, kxVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null && (g = l.g(kp5Var, myVar, kxVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) ki6.M0(2131754868, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        mv mvVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        kp5 kp5Var = this.a;
        kp5Var.getClass();
        this.h = nm.M(8.0f);
        if (this.n != null) {
            int i4 = vs8.i(kp5Var, 50.0f, size);
            if (this.n.level > 0) {
                i4 -= nm.M(r2 * 14);
            }
            int i5 = i4;
            TL_iv.pageBlockBlockquote pageblockblockquote = this.n;
            mvVar = this;
            kx m = l.m(this.a, mvVar, null, pageblockblockquote.text, i5, this.h, pageblockblockquote, this.b);
            mvVar.c = m;
            if (m != null) {
                kp5Var.getClass();
                i3 = mvVar.c.d.getHeight() + nm.M(8.0f);
            } else {
                i3 = 0;
            }
            int i6 = mvVar.n.level;
            my myVar = mvVar.b;
            if (i6 > 0) {
                if (myVar == null || !myVar.K) {
                    mvVar.f = vs8.D(kp5Var, 32.0f, nm.M(i6 * 14));
                } else {
                    mvVar.f = nm.M((i6 * 14) + 14);
                }
            } else if (myVar == null || !myVar.K) {
                kp5Var.getClass();
                mvVar.f = nm.M(32.0f);
            } else {
                mvVar.f = nm.M(14.0f);
            }
            int D = vs8.D(kp5Var, 8.0f, i3);
            mvVar.e = D;
            TL_iv.pageBlockBlockquote pageblockblockquote2 = mvVar.n;
            kx m2 = l.m(mvVar.a, mvVar, null, pageblockblockquote2.caption, i5, D, pageblockblockquote2, mvVar.b);
            mvVar.d = m2;
            if (m2 != null) {
                kp5Var.getClass();
                i3 += mvVar.d.d.getHeight() + nm.M(8.0f);
            }
            if (i3 != 0) {
                i3 = vs8.D(kp5Var, 8.0f, i3);
            }
            kx kxVar = mvVar.c;
            if (kxVar != null) {
                kxVar.s = mvVar.f;
                kxVar.w = mvVar.h;
            }
            kx kxVar2 = mvVar.d;
            if (kxVar2 != null) {
                kxVar2.s = mvVar.f;
                kxVar2.w = mvVar.e;
            }
        } else {
            mvVar = this;
            i3 = 1;
        }
        mvVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (l.i(this.a, this.b, motionEvent, this, this.c, this.f, this.h)) {
            return true;
        }
        return l.i(this.a, this.b, motionEvent, this, this.d, this.f, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockBlockquote pageblockblockquote) {
        this.n = pageblockblockquote;
        requestLayout();
    }
}
