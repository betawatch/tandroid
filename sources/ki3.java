// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ki3 extends ChatActivityEnterView {
    public final /* synthetic */ dk3 Y7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki3(dk3 dk3Var, Activity activity, wj3 wj3Var) {
        super(activity, wj3Var, null, false, null);
        this.Y7 = dk3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            dk3 dk3Var = this.Y7;
            Activity parentActivity = dk3Var.getParentActivity();
            i = ((e) dk3Var).classGuid;
            gl.W2(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void f1(float f) {
        dk3 dk3Var = this.Y7;
        dk3Var.A1.setInputBubbleHeight(f);
        dk3Var.N2();
        dk3Var.O2();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        dk3 dk3Var = this.Y7;
        int i = dk3Var.U0;
        ki3 ki3Var = dk3Var.D1;
        return Math.max(1, i + (!TextUtils.isEmpty(ki3Var == null ? "" : ki3Var.getFieldText()) ? 1 : 0));
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        dk3 dk3Var = this.Y7;
        ArrayList arrayList = dk3Var.K2;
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
            long M1 = dk3Var.getMessagesController().M1(longValue);
            if (M1 <= 0 && longValue > 0) {
                M1 = fg3.j(dk3Var.getMessagesController().P2(longValue));
            }
            j += M1;
        }
        return j;
    }
}
