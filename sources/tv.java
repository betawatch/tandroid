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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class tv extends FrameLayout implements cob, frb {
    public final xl5 a;
    public final cx b;
    public final sv c;
    public aw d;
    public final dob e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockTable s;
    public final rv w;

    public tv(Activity activity, xl5 xl5Var, cx cxVar) {
        super(activity);
        this.w = new rv(this, (byte) 0);
        this.a = xl5Var;
        this.b = cxVar;
        sv svVar = new sv(this, activity, xl5Var);
        this.c = svVar;
        svVar.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        svVar.setClipToPadding(false);
        addView(svVar, vxe.c(-2.0f, -1));
        dob dobVar = new dob(activity, this, ((o) xl5Var).Q0);
        this.e = dobVar;
        dobVar.setOrientation(0);
        dobVar.setRowOrderPreserved(true);
        svVar.addView(dobVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void a() {
        int i = this.d == null ? 0 : 1;
        dob dobVar = this.e;
        int childCount = dobVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            wnb e = dobVar.e(i2);
            vnb vnbVar = e.b;
            if (vnbVar != null) {
                vnbVar.l((gl.M(18.0f) + (e.b() + this.f)) - this.c.getScrollX());
                e.b.j(e.c() + this.h);
                e.b.i(e.j + 10);
                e.r = i;
                i++;
            }
        }
    }

    @Override // cob
    public final vnb c(TL_iv.pageTableCell pagetablecell, int i) {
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

    @Override // cob
    public Paint getHeaderPaint() {
        return o.w1;
    }

    @Override // cob
    public Paint getLinePaint() {
        return o.u1;
    }

    @Override // cob
    public Paint getStripPaint() {
        return o.x1;
    }

    @Override // android.view.View, nrb
    public final void invalidate() {
        super.invalidate();
        this.e.invalidate();
    }

    @Override // cob
    public final void j(vnb vnbVar, int i) {
        if (!(vnbVar instanceof aw)) {
            return;
        }
        xl5 xl5Var = this.a;
        if (xl5Var.F.isEmpty() || xl5Var.G == null) {
            return;
        }
        aw awVar = (aw) vnbVar;
        String lowerCase = awVar.d.getText().toString().toLowerCase();
        int i2 = 0;
        while (true) {
            int indexOf = lowerCase.indexOf(xl5Var.G, i2);
            if (indexOf < 0) {
                return;
            }
            int length = xl5Var.G.length() + indexOf;
            if (indexOf == 0 || gl.J1(lowerCase.charAt(indexOf - 1))) {
                HashMap hashMap = this.b.E;
                String str = xl5Var.G + this.s + awVar.r + indexOf;
                StaticLayout staticLayout = awVar.d;
                hashMap.put(str, Integer.valueOf(staticLayout.getLineTop(staticLayout.getLineForOffset(indexOf)) + i));
            }
            i2 = length;
        }
    }

    @Override // frb
    public final void k(ArrayList arrayList) {
        aw awVar = this.d;
        if (awVar != null) {
            arrayList.add(awVar);
        }
        dob dobVar = this.e;
        int childCount = dobVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            vnb vnbVar = dobVar.e(i).b;
            if (vnbVar != null) {
                arrayList.add(vnbVar);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.d;
        if (awVar != null) {
            awVar.k(this);
        }
        dob dobVar = this.e;
        int childCount = dobVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            vnb vnbVar = dobVar.e(i).b;
            if (vnbVar != null) {
                vnbVar.k(this);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        aw awVar = this.d;
        if (awVar != null) {
            awVar.h(this);
        }
        dob dobVar = this.e;
        int childCount = dobVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            vnb vnbVar = dobVar.e(i).b;
            if (vnbVar != null) {
                vnbVar.h(this);
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.s == null) {
            return;
        }
        aw awVar = this.d;
        xl5 xl5Var = this.a;
        if (awVar != null) {
            canvas.save();
            canvas.translate(this.n, 0.0f);
            o.s(xl5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
        }
        o.r(canvas, xl5Var, this.s, getMeasuredHeight());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(ue6.M0(2131754850, null));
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
        sv svVar = this.c;
        svVar.layout(i5, i6, svVar.getMeasuredWidth() + i5, svVar.getMeasuredHeight() + this.h);
        if (this.r) {
            cx cxVar = this.b;
            if (cxVar == null || !cxVar.H) {
                svVar.setScrollX(0);
            } else {
                svVar.setScrollX(gl.M(36.0f) + (this.e.getMeasuredWidth() - svVar.getMeasuredWidth()));
            }
            this.r = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        tv tvVar;
        int i3;
        int M;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockTable pageblocktable = this.s;
        if (pageblocktable != null) {
            int i5 = pageblocktable.level;
            xl5 xl5Var = this.a;
            if (i5 > 0) {
                int M2 = gl.M(i5 * 14);
                this.f = M2;
                M = zo8.C(xl5Var, 18.0f, M2);
                this.n = M;
            } else {
                this.f = 0;
                xl5Var.getClass();
                this.n = gl.M(18.0f);
                M = gl.M(36.0f);
            }
            int i6 = size - M;
            TL_iv.pageBlockTable pageblocktable2 = this.s;
            tvVar = this;
            aw n = o.n(this.a, tvVar, null, pageblocktable2.title, i6, 0, pageblocktable2, Layout.Alignment.ALIGN_CENTER, 0, this.b);
            tvVar.d = n;
            if (n != null) {
                i4 = gl.M(8.0f) + n.d.getHeight();
                tvVar.h = i4;
                aw awVar = tvVar.d;
                awVar.s = tvVar.n;
                awVar.w = 0;
            } else {
                tvVar.h = gl.M(8.0f);
                i4 = 0;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - tvVar.f, TLObject.FLAG_30);
            sv svVar = tvVar.c;
            svVar.measure(makeMeasureSpec, 0);
            i3 = nm9.v(8.0f, svVar.getMeasuredHeight(), i4);
            TL_iv.pageBlockTable pageblocktable3 = tvVar.s;
            if (pageblocktable3.level > 0 && !pageblocktable3.bottom) {
                i3 += gl.M(8.0f);
            }
        } else {
            tvVar = this;
            i3 = 1;
        }
        tvVar.setMeasuredDimension(size, i3);
        tvVar.a();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        tv tvVar;
        MotionEvent motionEvent2;
        dob dobVar = this.e;
        int childCount = dobVar.getChildCount();
        int i = 0;
        while (i < childCount) {
            wnb e = dobVar.e(i);
            vnb vnbVar = e.b;
            if (vnbVar instanceof aw) {
                aw awVar = (aw) vnbVar;
                sv svVar = this.c;
                tv tvVar2 = this;
                MotionEvent motionEvent3 = motionEvent;
                motionEvent2 = motionEvent3;
                tvVar = tvVar2;
                if (o.i(this.a, this.b, motionEvent3, tvVar2, awVar, e.b() + (svVar.getPaddingLeft() - svVar.getScrollX()) + this.f, e.c() + this.h)) {
                    return true;
                }
            } else {
                tvVar = this;
                motionEvent2 = motionEvent;
            }
            i++;
            motionEvent = motionEvent2;
            this = tvVar;
        }
        tv tvVar3 = this;
        MotionEvent motionEvent4 = motionEvent;
        return o.i(tvVar3.a, tvVar3.b, motionEvent4, tvVar3, tvVar3.d, tvVar3.n, 0) || super.onTouchEvent(motionEvent4);
    }

    public void setBlock(TL_iv.pageBlockTable pageblocktable) {
        int i;
        this.s = pageblocktable;
        int i2 = etb.d6;
        ((o) this.a).getClass();
        gl.u3(this.c, etb.w0(null, i2, false));
        dob dobVar = this.e;
        dobVar.R.clear();
        dobVar.L.clear();
        dobVar.i();
        dobVar.setDrawLines(this.s.bordered);
        dobVar.setStriped(this.s.striped);
        cx cxVar = this.b;
        dobVar.setRtl(cxVar != null && cxVar.H);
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
                    dobVar.c(pagetablecell, i6, i5, i8);
                } else {
                    dobVar.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        dobVar.setColumnCount(i);
        this.r = true;
        requestLayout();
    }
}
