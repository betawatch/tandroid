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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ex extends View implements god, ay {
    public final xu5 a;
    public final bz b;
    public yx c;
    public yx d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockPullquote n;

    public ex(Activity activity, xu5 xu5Var, bz bzVar) {
        super(activity);
        this.a = xu5Var;
        this.b = bzVar;
    }

    @Override // god
    public final void g(ArrayList arrayList) {
        yx yxVar = this.c;
        if (yxVar != null) {
            arrayList.add(yxVar);
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null) {
            arrayList.add(yxVar2);
        }
    }

    @Override // ay
    public int getBoundLeft() {
        int i;
        yx yxVar = this.c;
        if (yxVar != null) {
            i = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, yxVar.m() + yxVar.s);
        } else {
            i = Integer.MAX_VALUE;
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null) {
            i = Math.min(i, yxVar2.m() + yxVar2.s);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return g09.i(this.a, 18.0f, i);
    }

    @Override // ay
    public int getBoundRight() {
        int i;
        yx yxVar = this.c;
        if (yxVar != null) {
            i = Math.max(TLObject.FLAG_31, yxVar.n() + yxVar.s);
        } else {
            i = Integer.MIN_VALUE;
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null) {
            i = Math.max(i, yxVar2.n() + yxVar2.s);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return g09.D(this.a, 18.0f, i);
    }

    @Override // ay
    public int getLastLineBoundRight() {
        yx yxVar = this.d;
        xu5 xu5Var = this.a;
        if (yxVar != null) {
            int o = yxVar.o() + yxVar.s;
            xu5Var.getClass();
            return an.M(18.0f) + o;
        }
        yx yxVar2 = this.c;
        if (yxVar2 == null) {
            return -1;
        }
        int o2 = yxVar2.o() + yxVar2.s;
        xu5Var.getClass();
        return an.M(18.0f) + o2;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return g09.a(this);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.k(this);
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null) {
            yxVar2.k(this);
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yx yxVar = this.c;
        if (yxVar != null) {
            yxVar.h(this);
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null) {
            yxVar2.h(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.n != null) {
            yx yxVar = this.c;
            xu5 xu5Var = this.a;
            int i = 0;
            if (yxVar != null) {
                canvas.save();
                canvas.translate(this.f, this.h);
                o.s(xu5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.f, this.e);
                o.s(xu5Var, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
        }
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
        yx yxVar = this.c;
        bz bzVar = this.b;
        xu5 xu5Var = this.a;
        if (yxVar != null && (g2 = o.g(xu5Var, bzVar, yxVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        yx yxVar2 = this.d;
        if (yxVar2 != null && (g = o.g(xu5Var, bzVar, yxVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) oo6.M0(2131754854, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ex exVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        xu5 xu5Var = this.a;
        xu5Var.getClass();
        this.f = an.M(18.0f);
        xu5Var.getClass();
        this.h = an.M(8.0f);
        TL_iv.pageBlockPullquote pageblockpullquote = this.n;
        if (pageblockpullquote != null) {
            TL_iv.RichText richText = pageblockpullquote.text;
            xu5 xu5Var2 = this.a;
            exVar = this;
            yx m = o.m(xu5Var2, exVar, null, richText, g09.i(xu5Var2, 36.0f, size), this.h, this.n, this.b);
            exVar.c = m;
            if (m != null) {
                xu5Var.getClass();
                i4 = exVar.c.d.getHeight() + an.M(8.0f);
                yx yxVar = exVar.c;
                yxVar.s = exVar.f;
                yxVar.w = exVar.h;
            } else {
                i4 = 0;
            }
            i3 = i4;
            exVar.e = an.M(2.0f) + i3;
            TL_iv.RichText richText2 = exVar.n.caption;
            xu5 xu5Var3 = exVar.a;
            yx m2 = o.m(xu5Var3, exVar, null, richText2, g09.i(xu5Var3, 36.0f, size), exVar.e, exVar.n, exVar.b);
            exVar.d = m2;
            if (m2 != null) {
                xu5Var.getClass();
                i3 += exVar.d.d.getHeight() + an.M(8.0f);
                yx yxVar2 = exVar.d;
                yxVar2.s = exVar.f;
                yxVar2.w = exVar.e;
            }
            if (i3 != 0) {
                i3 = g09.D(xu5Var, 8.0f, i3);
            }
        } else {
            exVar = this;
            i3 = 1;
        }
        exVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (o.i(this.a, this.b, motionEvent, this, this.c, this.f, this.h)) {
            return true;
        }
        return o.i(this.a, this.b, motionEvent, this, this.d, this.f, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(TL_iv.pageBlockPullquote pageblockpullquote) {
        this.n = pageblockpullquote;
        requestLayout();
    }
}
