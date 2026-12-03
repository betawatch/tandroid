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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class qu extends View implements yrb, qw {
    public final tm5 a;
    public final qx b;
    public ow c;
    public ow d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockBlockquote n;

    public qu(Activity activity, tm5 tm5Var, qx qxVar) {
        super(activity);
        this.a = tm5Var;
        this.b = qxVar;
    }

    @Override // qw
    public int getBoundLeft() {
        int i;
        tm5 tm5Var = this.a;
        tm5Var.getClass();
        int M = pl.M(18.0f);
        ow owVar = this.c;
        if (owVar != null) {
            i = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, (owVar.m() + owVar.s) - M);
        } else {
            i = Integer.MAX_VALUE;
        }
        ow owVar2 = this.d;
        if (owVar2 != null) {
            i = Math.min(i, (owVar2.m() + owVar2.s) - M);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return op8.h(tm5Var, 18.0f, i);
    }

    @Override // qw
    public int getBoundRight() {
        int i;
        tm5 tm5Var = this.a;
        tm5Var.getClass();
        int M = pl.M(18.0f);
        ow owVar = this.c;
        if (owVar != null) {
            i = Math.max(TLObject.FLAG_31, owVar.n() + owVar.s + M);
        } else {
            i = Integer.MIN_VALUE;
        }
        ow owVar2 = this.d;
        if (owVar2 != null) {
            i = Math.max(i, owVar2.n() + owVar2.s + M);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return op8.C(tm5Var, 18.0f, i);
    }

    @Override // qw
    public int getLastLineBoundRight() {
        ow owVar = this.d;
        tm5 tm5Var = this.a;
        if (owVar != null) {
            int o = owVar.o() + owVar.s;
            tm5Var.getClass();
            return pl.M(18.0f) + o;
        }
        ow owVar2 = this.c;
        if (owVar2 == null) {
            return -1;
        }
        int o2 = owVar2.o() + owVar2.s;
        tm5Var.getClass();
        return pl.M(18.0f) + o2;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return op8.a(this);
    }

    @Override // yrb
    public final void k(ArrayList arrayList) {
        ow owVar = this.c;
        if (owVar != null) {
            arrayList.add(owVar);
        }
        ow owVar2 = this.d;
        if (owVar2 != null) {
            arrayList.add(owVar2);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.k(this);
        }
        ow owVar2 = this.d;
        if (owVar2 != null) {
            owVar2.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.h(this);
        }
        ow owVar2 = this.d;
        if (owVar2 != null) {
            owVar2.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.n == null) {
            return;
        }
        ow owVar = this.c;
        tm5 tm5Var = this.a;
        int i = 0;
        if (owVar != null) {
            canvas.save();
            canvas.translate(this.f, this.h);
            o.s(tm5Var, canvas, this, 0);
            this.c.d(canvas, this);
            canvas.restore();
            i = 1;
        }
        if (this.d != null) {
            canvas.save();
            canvas.translate(this.f, this.e);
            o.s(tm5Var, canvas, this, i);
            this.d.d(canvas, this);
            canvas.restore();
        }
        qx qxVar = this.b;
        if (qxVar == null || !qxVar.H) {
            tm5Var.getClass();
            float M = pl.M((this.n.level * 14) + 18);
            float M2 = pl.M(6.0f);
            tm5Var.getClass();
            canvas.drawRect(M, M2, pl.M((this.n.level * 14) + 20), getMeasuredHeight() - pl.M(6.0f), o.s1);
        } else {
            canvas.drawRect(getMeasuredWidth() - pl.M(20.0f), pl.M(6.0f), pl.M(2.0f) + r3, getMeasuredHeight() - pl.M(6.0f), o.s1);
        }
        o.r(canvas, tm5Var, this.n, getMeasuredHeight());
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
        ow owVar = this.c;
        qx qxVar = this.b;
        tm5 tm5Var = this.a;
        if (owVar != null && (g2 = o.g(tm5Var, qxVar, owVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        ow owVar2 = this.d;
        if (owVar2 != null && (g = o.g(tm5Var, qxVar, owVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) qf6.M0(2131754868, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        qu quVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        tm5 tm5Var = this.a;
        tm5Var.getClass();
        this.h = pl.M(8.0f);
        if (this.n != null) {
            int h = op8.h(tm5Var, 50.0f, size);
            if (this.n.level > 0) {
                h -= pl.M(r2 * 14);
            }
            int i4 = h;
            TL_iv.pageBlockBlockquote pageblockblockquote = this.n;
            quVar = this;
            ow m = o.m(this.a, quVar, null, pageblockblockquote.text, i4, this.h, pageblockblockquote, this.b);
            quVar.c = m;
            if (m != null) {
                tm5Var.getClass();
                i3 = quVar.c.d.getHeight() + pl.M(8.0f);
            } else {
                i3 = 0;
            }
            int i5 = quVar.n.level;
            qx qxVar = quVar.b;
            if (i5 > 0) {
                if (qxVar == null || !qxVar.H) {
                    quVar.f = op8.C(tm5Var, 32.0f, pl.M(i5 * 14));
                } else {
                    quVar.f = pl.M((i5 * 14) + 14);
                }
            } else if (qxVar == null || !qxVar.H) {
                tm5Var.getClass();
                quVar.f = pl.M(32.0f);
            } else {
                quVar.f = pl.M(14.0f);
            }
            int C = op8.C(tm5Var, 8.0f, i3);
            quVar.e = C;
            TL_iv.pageBlockBlockquote pageblockblockquote2 = quVar.n;
            ow m2 = o.m(quVar.a, quVar, null, pageblockblockquote2.caption, i4, C, pageblockblockquote2, quVar.b);
            quVar.d = m2;
            if (m2 != null) {
                tm5Var.getClass();
                i3 += quVar.d.d.getHeight() + pl.M(8.0f);
            }
            if (i3 != 0) {
                i3 = op8.C(tm5Var, 8.0f, i3);
            }
            ow owVar = quVar.c;
            if (owVar != null) {
                owVar.s = quVar.f;
                owVar.w = quVar.h;
            }
            ow owVar2 = quVar.d;
            if (owVar2 != null) {
                owVar2.s = quVar.f;
                owVar2.w = quVar.e;
            }
        } else {
            quVar = this;
            i3 = 1;
        }
        quVar.setMeasuredDimension(size, i3);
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
