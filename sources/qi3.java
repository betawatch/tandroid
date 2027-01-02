// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qi3 extends ChatActivityEnterView {
    public final /* synthetic */ dk3 A9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi3(dk3 dk3Var, Activity activity, wj3 wj3Var) {
        super(activity, wj3Var, null, false, null);
        this.A9 = dk3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            dk3 dk3Var = this.A9;
            Activity parentActivity = dk3Var.getParentActivity();
            i = ((e) dk3Var).classGuid;
            pm.a3(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        dk3 dk3Var = this.A9;
        int i = dk3Var.X0;
        qi3 qi3Var = dk3Var.G1;
        return Math.max(1, i + (!TextUtils.isEmpty(qi3Var == null ? "" : qi3Var.getFieldText()) ? 1 : 0));
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        dk3 dk3Var = this.A9;
        ArrayList arrayList = dk3Var.N2;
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
            long Q1 = dk3Var.getMessagesController().Q1(longValue);
            if (Q1 <= 0 && longValue > 0) {
                Q1 = pth.j(dk3Var.getMessagesController().R2(longValue));
            }
            j += Q1;
        }
        return j;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void m1(float f) {
        dk3 dk3Var = this.A9;
        dk3Var.D1.setInputBubbleHeight(f);
        dk3Var.V2();
        dk3Var.W2();
    }
}
