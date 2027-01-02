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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ow extends View implements ete, ix {
    public final ik5 a;
    public final hy b;
    public gx c;
    public gx d;
    public int e;
    public int f;
    public int h;
    public ekc n;

    public ow(Activity activity, ik5 ik5Var, hy hyVar) {
        super(activity);
        this.a = ik5Var;
        this.b = hyVar;
    }

    @Override // ix
    public int getBoundLeft() {
        int i;
        gx gxVar = this.c;
        if (gxVar != null) {
            i = Math.min(ConnectionsManager.DEFAULT_DATACENTER_ID, gxVar.m() + gxVar.s);
        } else {
            i = Integer.MAX_VALUE;
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            i = Math.min(i, gxVar2.m() + gxVar2.s);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return qm8.i(this.a, 18.0f, i);
    }

    @Override // ix
    public int getBoundRight() {
        int i;
        gx gxVar = this.c;
        if (gxVar != null) {
            i = Math.max(TLObject.FLAG_31, gxVar.n() + gxVar.s);
        } else {
            i = Integer.MIN_VALUE;
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            i = Math.max(i, gxVar2.n() + gxVar2.s);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return qm8.D(this.a, 18.0f, i);
    }

    @Override // ix
    public int getLastLineBoundRight() {
        gx gxVar = this.d;
        ik5 ik5Var = this.a;
        if (gxVar != null) {
            int o = gxVar.o() + gxVar.s;
            ik5Var.getClass();
            return pm.M(18.0f) + o;
        }
        gx gxVar2 = this.c;
        if (gxVar2 == null) {
            return -1;
        }
        int o2 = gxVar2.o() + gxVar2.s;
        ik5Var.getClass();
        return pm.M(18.0f) + o2;
    }

    public /* bridge */ /* synthetic */ int getMinWidth() {
        return qm8.a(this);
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            arrayList.add(gxVar2);
        }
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
            gxVar.f(this);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            gxVar2.f(this);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.n != null) {
            gx gxVar = this.c;
            ik5 ik5Var = this.a;
            int i = 0;
            if (gxVar != null) {
                canvas.save();
                canvas.translate(this.f, this.h);
                l.s(ik5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.f, this.e);
                l.s(ik5Var, canvas, this, i);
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
        gx gxVar = this.c;
        hy hyVar = this.b;
        ik5 ik5Var = this.a;
        if (gxVar != null && (g2 = l.g(ik5Var, hyVar, gxVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null && (g = l.g(ik5Var, hyVar, gxVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) md6.M0(2131754854, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ow owVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        ik5 ik5Var = this.a;
        ik5Var.getClass();
        this.f = pm.M(18.0f);
        ik5Var.getClass();
        this.h = pm.M(8.0f);
        ekc ekcVar = this.n;
        if (ekcVar != null) {
            qrc qrcVar = ekcVar.text;
            ik5 ik5Var2 = this.a;
            owVar = this;
            gx m = l.m(ik5Var2, owVar, null, qrcVar, qm8.i(ik5Var2, 36.0f, size), this.h, this.n, this.b);
            owVar.c = m;
            if (m != null) {
                ik5Var.getClass();
                i4 = owVar.c.d.getHeight() + pm.M(8.0f);
                gx gxVar = owVar.c;
                gxVar.s = owVar.f;
                gxVar.w = owVar.h;
            } else {
                i4 = 0;
            }
            i3 = i4;
            owVar.e = pm.M(2.0f) + i3;
            qrc qrcVar2 = owVar.n.caption_text;
            ik5 ik5Var3 = owVar.a;
            gx m2 = l.m(ik5Var3, owVar, null, qrcVar2, qm8.i(ik5Var3, 36.0f, size), owVar.e, owVar.n, owVar.b);
            owVar.d = m2;
            if (m2 != null) {
                ik5Var.getClass();
                i3 += owVar.d.d.getHeight() + pm.M(8.0f);
                gx gxVar2 = owVar.d;
                gxVar2.s = owVar.f;
                gxVar2.w = owVar.e;
            }
            if (i3 != 0) {
                i3 = qm8.D(ik5Var, 8.0f, i3);
            }
        } else {
            owVar = this;
            i3 = 1;
        }
        owVar.setMeasuredDimension(size, i3);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (l.i(this.a, this.b, motionEvent, this, this.c, this.f, this.h)) {
            return true;
        }
        return l.i(this.a, this.b, motionEvent, this, this.d, this.f, this.e) || super.onTouchEvent(motionEvent);
    }

    public void setBlock(ekc ekcVar) {
        this.n = ekcVar;
        requestLayout();
    }
}
