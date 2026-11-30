// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class uv extends FrameLayout implements vmb, xpb {
    public final al5 a;
    public final dx b;
    public final tv c;
    public bw d;
    public final wmb e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockTable s;
    public final sv w;

    public uv(Activity activity, al5 al5Var, dx dxVar) {
        super(activity);
        this.w = new sv(this, (byte) 0);
        this.a = al5Var;
        this.b = dxVar;
        tv tvVar = new tv(this, activity, al5Var);
        this.c = tvVar;
        tvVar.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
        tvVar.setClipToPadding(false);
        addView(tvVar, rwe.c(-2.0f, -1));
        wmb wmbVar = new wmb(activity, this, ((o) al5Var).Q0);
        this.e = wmbVar;
        wmbVar.setOrientation(0);
        wmbVar.setRowOrderPreserved(true);
        tvVar.addView(wmbVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void a() {
        int i = this.d == null ? 0 : 1;
        wmb wmbVar = this.e;
        int childCount = wmbVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            pmb e = wmbVar.e(i2);
            omb ombVar = e.b;
            if (ombVar != null) {
                ombVar.l((hl.M(18.0f) + (e.b() + this.f)) - this.c.getScrollX());
                e.b.j(e.c() + this.h);
                e.b.i(e.j + 10);
                e.r = i;
                i++;
            }
        }
    }

    @Override // vmb
    public final omb c(TL_iv.pageTableCell pagetablecell, int i) {
        if (pagetablecell == null) {
            return null;
        }
        return o.n(this.a, this, null, pagetablecell.text, i, -1, this.s, pagetablecell.align_right ? Layout.Alignment.ALIGN_OPPOSITE : pagetablecell.align_center ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL, 0, this.b);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.a.getClass();
        } else if (actionMasked != 2 && (actionMasked == 1 || actionMasked == 3)) {
            removeCallbacks(this.w);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public Paint getHalfLinePaint() {
        return o.v1;
    }

    @Override // vmb
    public Paint getHeaderPaint() {
        return o.w1;
    }

    @Override // vmb
    public Paint getLinePaint() {
        return o.u1;
    }

    @Override // vmb
    public Paint getStripPaint() {
        return o.x1;
    }

    @Override // android.view.View, fqb
    public final void invalidate() {
        super.invalidate();
        this.e.invalidate();
    }

    @Override // vmb
    public final void j(omb ombVar, int i) {
        if (!(ombVar instanceof bw)) {
            return;
        }
        al5 al5Var = this.a;
        if (al5Var.F.isEmpty() || al5Var.G == null) {
            return;
        }
        bw bwVar = (bw) ombVar;
        String lowerCase = bwVar.d.getText().toString().toLowerCase();
        int i2 = 0;
        while (true) {
            int indexOf = lowerCase.indexOf(al5Var.G, i2);
            if (indexOf < 0) {
                return;
            }
            int length = al5Var.G.length() + indexOf;
            if (indexOf == 0 || hl.J1(lowerCase.charAt(indexOf - 1))) {
                HashMap hashMap = this.b.E;
                String str = al5Var.G + this.s + bwVar.r + indexOf;
                StaticLayout staticLayout = bwVar.d;
                hashMap.put(str, Integer.valueOf(staticLayout.getLineTop(staticLayout.getLineForOffset(indexOf)) + i));
            }
            i2 = length;
        }
    }

    @Override // xpb
    public final void k(ArrayList arrayList) {
        bw bwVar = this.d;
        if (bwVar != null) {
            arrayList.add(bwVar);
        }
        wmb wmbVar = this.e;
        int childCount = wmbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            omb ombVar = wmbVar.e(i).b;
            if (ombVar != null) {
                arrayList.add(ombVar);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        bw bwVar = this.d;
        if (bwVar != null) {
            bwVar.k(this);
        }
        wmb wmbVar = this.e;
        int childCount = wmbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            omb ombVar = wmbVar.e(i).b;
            if (ombVar != null) {
                ombVar.k(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        bw bwVar = this.d;
        if (bwVar != null) {
            bwVar.h(this);
        }
        wmb wmbVar = this.e;
        int childCount = wmbVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            omb ombVar = wmbVar.e(i).b;
            if (ombVar != null) {
                ombVar.h(this);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.s == null) {
            return;
        }
        bw bwVar = this.d;
        al5 al5Var = this.a;
        if (bwVar != null) {
            canvas.save();
            canvas.translate(this.n, 0.0f);
            o.s(al5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, al5Var, this.s, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(xd6.M0(2131754850, null));
        if (this.d != null) {
            sb.append(", ");
            sb.append(this.d.d.getText());
        }
        accessibilityNodeInfo.setText(sb);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.f;
        int i6 = this.h;
        tv tvVar = this.c;
        tvVar.layout(i5, i6, tvVar.getMeasuredWidth() + i5, tvVar.getMeasuredHeight() + this.h);
        if (this.r) {
            dx dxVar = this.b;
            if (dxVar == null || !dxVar.H) {
                tvVar.setScrollX(0);
            } else {
                tvVar.setScrollX(hl.M(36.0f) + (this.e.getMeasuredWidth() - tvVar.getMeasuredWidth()));
            }
            this.r = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        uv uvVar;
        int i3;
        int M;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockTable pageblocktable = this.s;
        if (pageblocktable != null) {
            int i5 = pageblocktable.level;
            al5 al5Var = this.a;
            if (i5 > 0) {
                int M2 = hl.M(i5 * 14);
                this.f = M2;
                M = tn8.C(al5Var, 18.0f, M2);
                this.n = M;
            } else {
                this.f = 0;
                al5Var.getClass();
                this.n = hl.M(18.0f);
                M = hl.M(36.0f);
            }
            int i6 = size - M;
            TL_iv.pageBlockTable pageblocktable2 = this.s;
            uvVar = this;
            bw n = o.n(this.a, uvVar, null, pageblocktable2.title, i6, 0, pageblocktable2, Layout.Alignment.ALIGN_CENTER, 0, this.b);
            uvVar.d = n;
            if (n != null) {
                i4 = hl.M(8.0f) + n.d.getHeight();
                uvVar.h = i4;
                bw bwVar = uvVar.d;
                bwVar.s = uvVar.n;
                bwVar.w = 0;
            } else {
                uvVar.h = hl.M(8.0f);
                i4 = 0;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - uvVar.f, TLObject.FLAG_30);
            tv tvVar = uvVar.c;
            tvVar.measure(makeMeasureSpec, 0);
            i3 = jl9.v(8.0f, tvVar.getMeasuredHeight(), i4);
            TL_iv.pageBlockTable pageblocktable3 = uvVar.s;
            if (pageblocktable3.level > 0 && !pageblocktable3.bottom) {
                i3 += hl.M(8.0f);
            }
        } else {
            uvVar = this;
            i3 = 1;
        }
        uvVar.setMeasuredDimension(size, i3);
        uvVar.a();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        uv uvVar;
        MotionEvent motionEvent2;
        wmb wmbVar = this.e;
        int childCount = wmbVar.getChildCount();
        int i = 0;
        while (i < childCount) {
            pmb e = wmbVar.e(i);
            omb ombVar = e.b;
            if (ombVar instanceof bw) {
                bw bwVar = (bw) ombVar;
                tv tvVar = this.c;
                uv uvVar2 = this;
                MotionEvent motionEvent3 = motionEvent;
                motionEvent2 = motionEvent3;
                uvVar = uvVar2;
                if (o.i(this.a, this.b, motionEvent3, uvVar2, bwVar, e.b() + (tvVar.getPaddingLeft() - tvVar.getScrollX()) + this.f, e.c() + this.h)) {
                    return true;
                }
            } else {
                uvVar = this;
                motionEvent2 = motionEvent;
            }
            i++;
            motionEvent = motionEvent2;
            this = uvVar;
        }
        uv uvVar3 = this;
        MotionEvent motionEvent4 = motionEvent;
        return o.i(uvVar3.a, uvVar3.b, motionEvent4, uvVar3, uvVar3.d, uvVar3.n, 0) || super.onTouchEvent(motionEvent4);
    }

    public void setBlock(TL_iv.pageBlockTable pageblocktable) {
        int i;
        this.s = pageblocktable;
        int i2 = xrb.d6;
        ((o) this.a).getClass();
        hl.u3(this.c, xrb.w0(null, i2, false));
        wmb wmbVar = this.e;
        wmbVar.R.clear();
        wmbVar.L.clear();
        wmbVar.i();
        wmbVar.setDrawLines(this.s.bordered);
        wmbVar.setStriped(this.s.striped);
        dx dxVar = this.b;
        wmbVar.setRtl(dxVar != null && dxVar.H);
        if (this.s.rows.isEmpty()) {
            i = 0;
        } else {
            TL_iv.pageTableRow pagetablerow = this.s.rows.get(0);
            int size = pagetablerow.cells.size();
            i = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int i4 = pagetablerow.cells.get(i3).colspan;
                if (i4 == 0) {
                    i4 = 1;
                }
                i += i4;
            }
        }
        int size2 = this.s.rows.size();
        for (int i5 = 0; i5 < size2; i5++) {
            TL_iv.pageTableRow pagetablerow2 = this.s.rows.get(i5);
            int size3 = pagetablerow2.cells.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size3; i7++) {
                TL_iv.pageTableCell pagetablecell = pagetablerow2.cells.get(i7);
                int i8 = pagetablecell.colspan;
                if (i8 == 0) {
                    i8 = 1;
                }
                int i9 = pagetablecell.rowspan;
                if (i9 == 0) {
                    i9 = 1;
                }
                if (pagetablecell.text != null) {
                    wmbVar.c(pagetablecell, i6, i5, i8);
                } else {
                    wmbVar.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        wmbVar.setColumnCount(i);
        this.r = true;
        requestLayout();
    }
}
