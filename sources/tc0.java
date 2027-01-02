// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tc0 extends FrameLayout {
    public final nka a;
    public final vf0 b;
    public final Switch c;
    public final cg2 d;
    public final View e;
    public tfb f;
    public final boolean h;
    public boolean n;

    public tc0(Context context, boolean z, boolean z2) {
        super(context);
        this.h = z2;
        nka nkaVar = new nka(context);
        this.a = nkaVar;
        jq7.i(nkaVar);
        fwe.W(nkaVar, eve.A6, null);
        nkaVar.setTextSize(16);
        nkaVar.setTypeface(pm.o());
        nkaVar.setMaxLines(1);
        nkaVar.setMaxLines(1);
        nkaVar.setGravity(f2i.y() | 16);
        addView(nkaVar, f2i.i(-2.0f, -2.0f, 8388627, 81.0f, 0.0f, 61.0f, 0.0f));
        vf0 vf0Var = new vf0(context);
        this.b = vf0Var;
        vf0Var.setAspectFit(true);
        vf0Var.setLayerNum(1);
        addView(vf0Var, f2i.i(32.0f, 32.0f, 8388627, 23.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            cg2 cg2Var = new cg2(26, null, context);
            this.d = cg2Var;
            cg2Var.setDrawUnchecked(false);
            cg2Var.b(-1, -1, eve.b7);
            cg2Var.setDrawBackgroundAsArc(-1);
            addView(cg2Var, f2i.i(26.0f, 26.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        } else {
            Switch r14 = new Switch(context, null);
            this.c = r14;
            r14.d(eve.G6, eve.H6, eve.K6, eve.L6);
            addView(r14, f2i.i(37.0f, 20.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        }
        View view = new View(context);
        this.e = view;
        view.setBackground(eve.L0(false));
        addView(view, f2i.c(-1.0f, -1));
        setWillNotDraw(false);
    }

    public final void a(tfb tfbVar, boolean z, int i) {
        tfb tfbVar2 = this.f;
        boolean z2 = tfbVar2 != null && tfbVar.reaction.equals(tfbVar2.reaction);
        this.f = tfbVar;
        String str = tfbVar.title;
        nka nkaVar = this.a;
        nkaVar.l(b50.f(nkaVar, str, false, null, 0), false);
        this.b.n(vo5.b(tfbVar.activate_animation), "30_30_pcache", "tgs", iuh.e(tfbVar.static_icon, eve.U6, 1.0f, null), tfbVar);
        boolean z3 = this.h && tfbVar.premium && !yhf.h(i).p();
        this.n = z3;
        if (z3) {
            Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
            fwe.x(this, drawable, eve.Di, null, PorterDuff.Mode.MULTIPLY);
            nkaVar.i(drawable);
        } else {
            nkaVar.i(null);
        }
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, z2);
        }
        cg2 cg2Var = this.d;
        if (cg2Var != null) {
            cg2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float strokeWidth = eve.h0.getStrokeWidth();
        int M = pm.M(81.0f);
        int i = 0;
        if (md6.a0) {
            i = M;
            M = 0;
        }
        canvas.drawLine(getPaddingLeft() + M, getHeight() - strokeWidth, (getWidth() - getPaddingRight()) - i, getHeight() - strokeWidth, eve.h0);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(true);
        boolean z = false;
        cg2 cg2Var = this.d;
        Switch r3 = this.c;
        if (r3 != null) {
            accessibilityNodeInfo.setCheckable(true);
            if (r3 != null) {
                z = r3.h;
            } else if (cg2Var != null) {
                z = cg2Var.a.q;
            }
            accessibilityNodeInfo.setChecked(z);
            accessibilityNodeInfo.setClassName("android.widget.Switch");
        } else {
            if (r3 != null) {
                z = r3.h;
            } else if (cg2Var != null) {
                z = cg2Var.a.q;
            }
            if (z) {
                accessibilityNodeInfo.setSelected(true);
            }
        }
        accessibilityNodeInfo.setContentDescription(this.a.getText());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (eve.h0.getStrokeWidth() + pm.M(58.0f)), TLObject.FLAG_30));
    }

    public void setChecked(boolean z) {
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, false);
        }
        cg2 cg2Var = this.d;
        if (cg2Var != null) {
            cg2Var.a(z, false);
        }
    }
}
