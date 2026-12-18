// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jn3 extends ChatActivityEnterView {
    public final /* synthetic */ bp3 r9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jn3(bp3 bp3Var, Activity activity, uo3 uo3Var) {
        super(activity, uo3Var, null, false, null);
        this.r9 = bp3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            bp3 bp3Var = this.r9;
            Activity parentActivity = bp3Var.getParentActivity();
            i = ((e) bp3Var).classGuid;
            cm.Y2(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        bp3 bp3Var = this.r9;
        int i = bp3Var.X0;
        jn3 jn3Var = bp3Var.G1;
        return Math.max(1, i + (!TextUtils.isEmpty(jn3Var == null ? "" : jn3Var.getFieldText()) ? 1 : 0));
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        bp3 bp3Var = this.r9;
        ArrayList arrayList = bp3Var.N2;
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
            long M1 = bp3Var.getMessagesController().M1(longValue);
            if (M1 <= 0 && longValue > 0) {
                M1 = gl3.j(bp3Var.getMessagesController().P2(longValue));
            }
            j += M1;
        }
        return j;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void h1(float f) {
        bp3 bp3Var = this.r9;
        bp3Var.D1.setInputBubbleHeight(f);
        bp3Var.V2();
        bp3Var.W2();
    }
}
