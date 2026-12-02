// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class gj3 extends ChatActivityEnterView {
    public final /* synthetic */ yk3 Y7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gj3(yk3 yk3Var, Activity activity, rk3 rk3Var) {
        super(activity, rk3Var, null, false, null);
        this.Y7 = yk3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            yk3 yk3Var = this.Y7;
            Activity parentActivity = yk3Var.getParentActivity();
            i = ((e) yk3Var).classGuid;
            gl.W2(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void f1(float f) {
        yk3 yk3Var = this.Y7;
        yk3Var.A1.setInputBubbleHeight(f);
        yk3Var.O2();
        yk3Var.P2();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        yk3 yk3Var = this.Y7;
        int i = yk3Var.U0;
        gj3 gj3Var = yk3Var.D1;
        return Math.max(1, i + (!TextUtils.isEmpty(gj3Var == null ? "" : gj3Var.getFieldText()) ? 1 : 0));
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        yk3 yk3Var = this.Y7;
        ArrayList arrayList = yk3Var.K2;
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
            long M1 = yk3Var.getMessagesController().M1(longValue);
            if (M1 <= 0 && longValue > 0) {
                M1 = bh3.j(yk3Var.getMessagesController().P2(longValue));
            }
            j += M1;
        }
        return j;
    }
}
