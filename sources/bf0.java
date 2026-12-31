// default package

import android.app.Activity;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bf0 extends ImageView {
    public long a;
    public final /* synthetic */ cf0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf0(cf0 cf0Var, Activity activity) {
        super(activity);
        this.b = cf0Var;
        this.a = 0L;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yjf yjfVar;
        int action = motionEvent.getAction();
        cf0 cf0Var = this.b;
        if (action == 0) {
            if (System.currentTimeMillis() < this.a + 350) {
                return false;
            }
            this.a = System.currentTimeMillis();
            cf0Var.b = true;
            cf0Var.c = false;
            pm.i3(new ze(cf0Var, ws7.U5, (byte) 9), 350L);
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            cf0Var.b = false;
            if (!cf0Var.c && (yjfVar = cf0Var.d) != null) {
                yjfVar.a(Boolean.FALSE);
                try {
                    cf0Var.a.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
