// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class af0 extends ImageView {
    public long a;
    public final /* synthetic */ bf0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af0(bf0 bf0Var, Activity activity) {
        super(activity);
        this.b = bf0Var;
        this.a = 0L;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xjf xjfVar;
        int action = motionEvent.getAction();
        bf0 bf0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            bf0Var.b = true;
            bf0Var.c = false;
            pm.i3(new ze(bf0Var, jq7.U5, (byte) 9), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            bf0Var.b = false;
            if (!bf0Var.c && (xjfVar = bf0Var.d) != null) {
                xjfVar.a(Boolean.FALSE);
                try {
                    bf0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
