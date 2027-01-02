// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.WindowManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f31 extends o59 {
    public final /* synthetic */ byte q1 = 1;
    public final /* synthetic */ Object r1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f31(aw2 aw2Var, Context context, int i, ave aveVar) {
        super(4, i, aveVar, context, null);
        this.r1 = aw2Var;
    }

    @Override // o59, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        w31 w31Var;
        switch (this.q1) {
            case 0:
                h31 h31Var = (h31) this.r1;
                if (motionEvent.getAction() == 0) {
                    w31 w31Var2 = h31Var.n;
                    if (w31Var2 != null) {
                        w31Var2.i(false);
                    }
                } else if (motionEvent.getAction() == 1 && (w31Var = h31Var.n) != null) {
                    w31Var.i(true);
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // o59
    public final void g() {
        switch (this.q1) {
            case 1:
                super.g();
                aw2 aw2Var = (aw2) this.r1;
                boolean z = getReactionsWindow() != null;
                WindowManager.LayoutParams layoutParams = aw2Var.x;
                if (z) {
                    layoutParams.flags &= -131073;
                    layoutParams.softInputMode = 16;
                } else {
                    layoutParams.flags |= 131072;
                }
                try {
                    ((WindowManager) aw2Var.w.getSystemService("window")).updateViewLayout(aw2Var.y, aw2Var.x);
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            default:
                super.g();
                break;
        }
    }

    @Override // o59
    public final void j() {
        switch (this.q1) {
            case 0:
                w31 w31Var = w31.x;
                if (w31Var != null) {
                    w31Var.i(false);
                }
                ((h31) this.r1).d.getReactionsWindow().c.setOnClickListener(new j1(this, (byte) 25));
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f31(h31 h31Var, e eVar, Context context, int i, ave aveVar) {
        super(3, i, aveVar, context, eVar);
        this.r1 = h31Var;
    }
}
