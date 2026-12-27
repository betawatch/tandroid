// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ho3 extends ChatActivityEnterView {
    public final /* synthetic */ zp3 A9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho3(zp3 zp3Var, Activity activity, sp3 sp3Var) {
        super(activity, sp3Var, null, false, null);
        this.A9 = zp3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            zp3 zp3Var = this.A9;
            Activity parentActivity = zp3Var.getParentActivity();
            i = ((e) zp3Var).classGuid;
            an.a3(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        zp3 zp3Var = this.A9;
        int i = zp3Var.X0;
        ho3 ho3Var = zp3Var.G1;
        return Math.max(1, i + (!TextUtils.isEmpty(ho3Var == null ? "" : ho3Var.getFieldText()) ? 1 : 0));
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        zp3 zp3Var = this.A9;
        ArrayList arrayList = zp3Var.N2;
        if (arrayList == null) {
            return 0L;
        }
        int size = arrayList.size();
        int i = 0;
        long j = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long longValue = ((Long) obj).longValue();
            long Q1 = zp3Var.getMessagesController().Q1(longValue);
            if (Q1 <= 0 && longValue > 0) {
                Q1 = dm3.j(zp3Var.getMessagesController().T2(longValue));
            }
            j += Q1;
        }
        return j;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void l1(float f) {
        zp3 zp3Var = this.A9;
        zp3Var.D1.setInputBubbleHeight(f);
        zp3Var.V2();
        zp3Var.W2();
    }
}
