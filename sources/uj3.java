// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uj3 extends ChatActivityEnterView {
    public final /* synthetic */ jl3 A9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj3(jl3 jl3Var, Activity activity, cl3 cl3Var) {
        super(activity, cl3Var, null, false, null);
        this.A9 = jl3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            jl3 jl3Var = this.A9;
            Activity parentActivity = jl3Var.getParentActivity();
            i = ((e) jl3Var).classGuid;
            pm.a3(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        jl3 jl3Var = this.A9;
        int i = jl3Var.X0;
        uj3 uj3Var = jl3Var.G1;
        return Math.max(1, i + (!TextUtils.isEmpty(uj3Var == null ? "" : uj3Var.getFieldText()) ? 1 : 0));
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        jl3 jl3Var = this.A9;
        ArrayList arrayList = jl3Var.N2;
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
            long Q1 = jl3Var.getMessagesController().Q1(longValue);
            if (Q1 <= 0 && longValue > 0) {
                Q1 = nth.j(jl3Var.getMessagesController().R2(longValue));
            }
            j += Q1;
        }
        return j;
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void m1(float f) {
        jl3 jl3Var = this.A9;
        jl3Var.D1.setInputBubbleHeight(f);
        jl3Var.V2();
        jl3Var.W2();
    }
}
