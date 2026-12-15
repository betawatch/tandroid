// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class k26 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ q26 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k26(q26 q26Var, Context context) {
        super(context);
        this.b = q26Var;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        q26 q26Var = this.b;
        ArrayList arrayList = q26Var.o1;
        if (q26Var.r1 == 0) {
            int size = View.MeasureSpec.getSize(i);
            int M = bm.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) q26Var.l1.getLayoutParams();
            if (M > size) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = q26Var.s1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, q26Var.s1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (q26Var.s1 != null) {
                        int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                        arrayList.remove(q26Var.s1);
                        arrayList.add(max, q26Var.s1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
