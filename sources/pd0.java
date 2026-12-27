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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.Switch;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pd0 extends FrameLayout {
    public final j4b a;
    public final vg0 b;
    public final Switch c;
    public final vk2 d;
    public final View e;
    public TLRPC.TL_availableReaction f;
    public final boolean h;
    public boolean n;

    public pd0(Context context, boolean z, boolean z2) {
        super(context);
        this.h = z2;
        j4b j4bVar = new j4b(context);
        this.a = j4bVar;
        q28.i(j4bVar);
        hrd.W(j4bVar, fqd.A6, null);
        j4bVar.setTextSize(16);
        j4bVar.setTypeface(an.o());
        j4bVar.setMaxLines(1);
        j4bVar.setMaxLines(1);
        j4bVar.setGravity(hyg.y() | 16);
        addView(j4bVar, hyg.i(-2.0f, -2.0f, 8388627, 81.0f, 0.0f, 61.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        this.b = vg0Var;
        vg0Var.setAspectFit(true);
        vg0Var.setLayerNum(1);
        addView(vg0Var, hyg.i(32.0f, 32.0f, 8388627, 23.0f, 0.0f, 0.0f, 0.0f));
        if (z) {
            vk2 vk2Var = new vk2(26, null, context);
            this.d = vk2Var;
            vk2Var.setDrawUnchecked(false);
            vk2Var.b(-1, -1, fqd.b7);
            vk2Var.setDrawBackgroundAsArc(-1);
            addView(vk2Var, hyg.i(26.0f, 26.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        } else {
            Switch r14 = new Switch(context, null);
            this.c = r14;
            r14.d(fqd.G6, fqd.H6, fqd.K6, fqd.L6);
            addView(r14, hyg.i(37.0f, 20.0f, 8388629, 0.0f, 0.0f, 22.0f, 0.0f));
        }
        View view = new View(context);
        this.e = view;
        view.setBackground(fqd.L0(false));
        addView(view, hyg.c(-1.0f, -1));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_availableReaction tL_availableReaction, boolean z, int i) {
        TLRPC.TL_availableReaction tL_availableReaction2 = this.f;
        boolean z2 = tL_availableReaction2 != null && tL_availableReaction.reaction.equals(tL_availableReaction2.reaction);
        this.f = tL_availableReaction;
        String str = tL_availableReaction.title;
        j4b j4bVar = this.a;
        j4bVar.l(w50.f(j4bVar, str, false, null, 0), false);
        this.b.o(mz5.b(tL_availableReaction.activate_animation), "30_30_pcache", "tgs", aw3.f(tL_availableReaction.static_icon, fqd.U6, 1.0f, null), tL_availableReaction);
        boolean z3 = this.h && tL_availableReaction.premium && !aee.h(i).p();
        this.n = z3;
        if (z3) {
            Drawable drawable = getContext().getDrawable(R.drawable.other_lockedfolders2);
            hrd.x(this, drawable, fqd.Di, null, PorterDuff.Mode.MULTIPLY);
            j4bVar.i(drawable);
        } else {
            j4bVar.i(null);
        }
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, z2);
        }
        vk2 vk2Var = this.d;
        if (vk2Var != null) {
            vk2Var.a(z, z2);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float strokeWidth = fqd.h0.getStrokeWidth();
        int M = an.M(81.0f);
        int i = 0;
        if (oo6.a0) {
            i = M;
            M = 0;
        }
        canvas.drawLine(getPaddingLeft() + M, getHeight() - strokeWidth, (getWidth() - getPaddingRight()) - i, getHeight() - strokeWidth, fqd.h0);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(true);
        boolean z = false;
        vk2 vk2Var = this.d;
        Switch r3 = this.c;
        if (r3 != null) {
            accessibilityNodeInfo.setCheckable(true);
            if (r3 != null) {
                z = r3.h;
            } else if (vk2Var != null) {
                z = vk2Var.a.q;
            }
            accessibilityNodeInfo.setChecked(z);
            accessibilityNodeInfo.setClassName("android.widget.Switch");
        } else {
            if (r3 != null) {
                z = r3.h;
            } else if (vk2Var != null) {
                z = vk2Var.a.q;
            }
            if (z) {
                accessibilityNodeInfo.setSelected(true);
            }
        }
        accessibilityNodeInfo.setContentDescription(this.a.getText());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) (fqd.h0.getStrokeWidth() + an.M(58.0f)), TLObject.FLAG_30));
    }

    public void setChecked(boolean z) {
        Switch r1 = this.c;
        if (r1 != null) {
            r1.c(z, false);
        }
        vk2 vk2Var = this.d;
        if (vk2Var != null) {
            vk2Var.a(z, false);
        }
    }
}
