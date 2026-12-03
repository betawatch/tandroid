// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ak3 extends ChatActivityEnterView {
    public final /* synthetic */ sl3 Z7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak3(sl3 sl3Var, Activity activity, ll3 ll3Var) {
        super(activity, ll3Var, null, false, null);
        this.Z7 = sl3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            sl3 sl3Var = this.Z7;
            Activity parentActivity = sl3Var.getParentActivity();
            i = ((e) sl3Var).classGuid;
            pl.X2(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void e1(float f) {
        sl3 sl3Var = this.Z7;
        sl3Var.A1.setInputBubbleHeight(f);
        sl3Var.O2();
        sl3Var.P2();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        sl3 sl3Var = this.Z7;
        int i = sl3Var.U0;
        ak3 ak3Var = sl3Var.D1;
        return Math.max(1, i + (!TextUtils.isEmpty(ak3Var == null ? "" : ak3Var.getFieldText()) ? 1 : 0));
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        sl3 sl3Var = this.Z7;
        ArrayList arrayList = sl3Var.K2;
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
            long M1 = sl3Var.getMessagesController().M1(longValue);
            if (M1 <= 0 && longValue > 0) {
                M1 = vh3.j(sl3Var.getMessagesController().P2(longValue));
            }
            j += M1;
        }
        return j;
    }
}
