// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class oo3 extends ChatActivityEnterView {
    public final /* synthetic */ gq3 A9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo3(gq3 gq3Var, Activity activity, zp3 zp3Var) {
        super(activity, zp3Var, null, false, null);
        this.A9 = gq3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            gq3 gq3Var = this.A9;
            Activity parentActivity = gq3Var.getParentActivity();
            i = ((e) gq3Var).classGuid;
            cn.Z2(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        gq3 gq3Var = this.A9;
        int i = gq3Var.X0;
        oo3 oo3Var = gq3Var.G1;
        return Math.max(1, i + (!TextUtils.isEmpty(oo3Var == null ? "" : oo3Var.getFieldText()) ? 1 : 0));
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        gq3 gq3Var = this.A9;
        ArrayList arrayList = gq3Var.N2;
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
            long P1 = gq3Var.getMessagesController().P1(longValue);
            if (P1 <= 0 && longValue > 0) {
                P1 = km3.j(gq3Var.getMessagesController().S2(longValue));
            }
            j += P1;
        }
        return j;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void l1(float f) {
        gq3 gq3Var = this.A9;
        gq3Var.D1.setInputBubbleHeight(f);
        gq3Var.V2();
        gq3Var.W2();
    }
}
