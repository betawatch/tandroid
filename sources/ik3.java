// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ik3 extends ChatActivityEnterView {
    public final /* synthetic */ am3 X7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ik3(am3 am3Var, Activity activity, tl3 tl3Var) {
        super(activity, tl3Var, null, false, null);
        this.X7 = am3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            am3 am3Var = this.X7;
            Activity parentActivity = am3Var.getParentActivity();
            i = ((e) am3Var).classGuid;
            am.Y2(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void e1(float f) {
        am3 am3Var = this.X7;
        am3Var.A1.setInputBubbleHeight(f);
        am3Var.O2();
        am3Var.P2();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        am3 am3Var = this.X7;
        int i = am3Var.U0;
        ik3 ik3Var = am3Var.D1;
        return Math.max(1, i + (!TextUtils.isEmpty(ik3Var == null ? "" : ik3Var.getFieldText()) ? 1 : 0));
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        am3 am3Var = this.X7;
        ArrayList arrayList = am3Var.K2;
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
            long M1 = am3Var.getMessagesController().M1(longValue);
            if (M1 <= 0 && longValue > 0) {
                M1 = fi3.j(am3Var.getMessagesController().P2(longValue));
            }
            j += M1;
        }
        return j;
    }
}
