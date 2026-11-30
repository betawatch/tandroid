// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ni3 extends ChatActivityEnterView {
    public final /* synthetic */ gk3 Y7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni3(gk3 gk3Var, Activity activity, zj3 zj3Var) {
        super(activity, zj3Var, null, false, null);
        this.Y7 = gk3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            gk3 gk3Var = this.Y7;
            Activity parentActivity = gk3Var.getParentActivity();
            i = ((e) gk3Var).classGuid;
            hl.W2(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void f1(float f) {
        gk3 gk3Var = this.Y7;
        gk3Var.A1.setInputBubbleHeight(f);
        gk3Var.N2();
        gk3Var.O2();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        gk3 gk3Var = this.Y7;
        int i = gk3Var.U0;
        ni3 ni3Var = gk3Var.D1;
        return Math.max(1, i + (!TextUtils.isEmpty(ni3Var == null ? "" : ni3Var.getFieldText()) ? 1 : 0));
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        gk3 gk3Var = this.Y7;
        ArrayList arrayList = gk3Var.K2;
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
            long M1 = gk3Var.getMessagesController().M1(longValue);
            if (M1 <= 0 && longValue > 0) {
                M1 = ig3.j(gk3Var.getMessagesController().P2(longValue));
            }
            j += M1;
        }
        return j;
    }
}
