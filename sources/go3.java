// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class go3 extends ChatActivityEnterView {
    public final /* synthetic */ yp3 A9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go3(yp3 yp3Var, Activity activity, rp3 rp3Var) {
        super(activity, rp3Var, null, false, null);
        this.A9 = yp3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            yp3 yp3Var = this.A9;
            Activity parentActivity = yp3Var.getParentActivity();
            i = ((e) yp3Var).classGuid;
            an.a3(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        yp3 yp3Var = this.A9;
        int i = yp3Var.X0;
        go3 go3Var = yp3Var.G1;
        return Math.max(1, i + (!TextUtils.isEmpty(go3Var == null ? "" : go3Var.getFieldText()) ? 1 : 0));
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        yp3 yp3Var = this.A9;
        ArrayList arrayList = yp3Var.N2;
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
            long Q1 = yp3Var.getMessagesController().Q1(longValue);
            if (Q1 <= 0 && longValue > 0) {
                Q1 = cm3.j(yp3Var.getMessagesController().T2(longValue));
            }
            j += Q1;
        }
        return j;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void l1(float f) {
        yp3 yp3Var = this.A9;
        yp3Var.D1.setInputBubbleHeight(f);
        yp3Var.V2();
        yp3Var.W2();
    }
}
