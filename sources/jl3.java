// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jl3 extends ChatActivityEnterView {
    public final /* synthetic */ zm3 A9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jl3(zm3 zm3Var, Activity activity, sm3 sm3Var) {
        super(activity, sm3Var, null, false, null);
        this.A9 = zm3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            zm3 zm3Var = this.A9;
            Activity parentActivity = zm3Var.getParentActivity();
            i = ((e) zm3Var).classGuid;
            nm.a3(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        zm3 zm3Var = this.A9;
        int i = zm3Var.X0;
        jl3 jl3Var = zm3Var.G1;
        return Math.max(1, i + (!TextUtils.isEmpty(jl3Var == null ? "" : jl3Var.getFieldText()) ? 1 : 0));
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        zm3 zm3Var = this.A9;
        ArrayList arrayList = zm3Var.N2;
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
            long Q1 = zm3Var.getMessagesController().Q1(longValue);
            if (Q1 <= 0 && longValue > 0) {
                Q1 = fj3.j(zm3Var.getMessagesController().T2(longValue));
            }
            j += Q1;
        }
        return j;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void l1(float f) {
        zm3 zm3Var = this.A9;
        zm3Var.D1.setInputBubbleHeight(f);
        zm3Var.V2();
        zm3Var.W2();
    }
}
