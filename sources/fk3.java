// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class fk3 extends ChatActivityEnterView {
    public final /* synthetic */ xl3 X7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk3(xl3 xl3Var, Activity activity, ql3 ql3Var) {
        super(activity, ql3Var, null, false, null);
        this.X7 = xl3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            xl3 xl3Var = this.X7;
            Activity parentActivity = xl3Var.getParentActivity();
            i = ((e) xl3Var).classGuid;
            ul.X2(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void e1(float f) {
        xl3 xl3Var = this.X7;
        xl3Var.A1.setInputBubbleHeight(f);
        xl3Var.N2();
        xl3Var.O2();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        xl3 xl3Var = this.X7;
        int i = xl3Var.U0;
        fk3 fk3Var = xl3Var.D1;
        return Math.max(1, i + (!TextUtils.isEmpty(fk3Var == null ? "" : fk3Var.getFieldText()) ? 1 : 0));
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        xl3 xl3Var = this.X7;
        ArrayList arrayList = xl3Var.K2;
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
            long M1 = xl3Var.getMessagesController().M1(longValue);
            if (M1 <= 0 && longValue > 0) {
                M1 = ai3.j(xl3Var.getMessagesController().P2(longValue));
            }
            j += M1;
        }
        return j;
    }
}
