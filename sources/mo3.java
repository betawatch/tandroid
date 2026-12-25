// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mo3 extends ChatActivityEnterView {
    public final /* synthetic */ eq3 A9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo3(eq3 eq3Var, Activity activity, xp3 xp3Var) {
        super(activity, xp3Var, null, false, null);
        this.A9 = eq3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            eq3 eq3Var = this.A9;
            Activity parentActivity = eq3Var.getParentActivity();
            i = ((e) eq3Var).classGuid;
            cn.Z2(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        eq3 eq3Var = this.A9;
        int i = eq3Var.X0;
        mo3 mo3Var = eq3Var.G1;
        return Math.max(1, i + (!TextUtils.isEmpty(mo3Var == null ? "" : mo3Var.getFieldText()) ? 1 : 0));
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        eq3 eq3Var = this.A9;
        ArrayList arrayList = eq3Var.N2;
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
            long Q1 = eq3Var.getMessagesController().Q1(longValue);
            if (Q1 <= 0 && longValue > 0) {
                Q1 = im3.j(eq3Var.getMessagesController().T2(longValue));
            }
            j += Q1;
        }
        return j;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void l1(float f) {
        eq3 eq3Var = this.A9;
        eq3Var.D1.setInputBubbleHeight(f);
        eq3Var.V2();
        eq3Var.W2();
    }
}
