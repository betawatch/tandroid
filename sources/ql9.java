// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ql9 extends FrameLayout {
    public final kg9 a;
    public dlc b;

    public ql9(Context context, ave aveVar) {
        super(context);
        kg9 kg9Var = new kg9(context, aveVar);
        this.a = kg9Var;
        kg9Var.setTextSize(1, Math.max(8, yda.S0 - 2));
        kg9Var.setAllowNewlines(true);
        setCompact(false);
        addView(kg9Var, f2i.e(-1, -2, 51));
    }

    public final void a() {
        kg9 kg9Var = this.a;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) kg9Var.getLayoutParams();
        dlc dlcVar = this.b;
        int i = dlcVar.align_right ? 5 : dlcVar.align_center ? 1 : 3;
        layoutParams.gravity = dlcVar.valign_middle ? i | 16 : dlcVar.valign_bottom ? i | 80 : i | 48;
        kg9Var.setLayoutParams(layoutParams);
        dlc dlcVar2 = this.b;
        kg9Var.setGravity(dlcVar2.align_right ? 53 : dlcVar2.align_center ? 49 : 51);
        kg9Var.setTypeface(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if ((gqg.q(0, r0.length(), r0) & 1) == 0) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(dlc dlcVar) {
        boolean z;
        this.b = dlcVar;
        a();
        CharSequence h = lqe.h(dlcVar);
        if (dlcVar.header) {
            z = true;
            if (h.length() != 0) {
            }
            kg9 kg9Var = this.a;
            kg9Var.setAutoBold(z);
            kg9Var.setTextSilently(lw3.m(h, kg9Var.getPaint().getFontMetricsInt(), false, null, 0));
            kg9Var.f();
        }
        z = false;
        kg9 kg9Var2 = this.a;
        kg9Var2.setAutoBold(z);
        kg9Var2.setTextSilently(lw3.m(h, kg9Var2.getPaint().getFontMetricsInt(), false, null, 0));
        kg9Var2.f();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        kg9 kg9Var = this.a;
        if (kg9Var.getVisibility() == 0 && motionEvent.getActionMasked() != 3) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            boolean z = x >= ((float) kg9Var.getLeft()) && x < ((float) kg9Var.getRight());
            boolean z2 = y < ((float) kg9Var.getTop()) || y >= ((float) kg9Var.getBottom());
            if (z && z2 && kg9Var.getHeight() > 0) {
                float max = Math.max(0.0f, Math.min(y - kg9Var.getTop(), kg9Var.getHeight() - 1));
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setLocation(x - kg9Var.getLeft(), max);
                boolean onTouchEvent = kg9Var.onTouchEvent(obtain);
                obtain.recycle();
                return onTouchEvent;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void setCompact(boolean z) {
        kg9 kg9Var = this.a;
        if (z) {
            kg9Var.setPadding(pm.M(5.0f), pm.M(5.0f), pm.M(5.0f), pm.M(5.0f));
            kg9Var.setMinHeight(pm.M(18.0f));
        } else {
            kg9Var.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(9.0f));
            kg9Var.setMinHeight(pm.M(36.0f));
        }
    }

    public void setLocked(boolean z) {
        this.a.setLocked(z);
    }
}
