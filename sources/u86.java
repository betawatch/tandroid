// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class u86 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ a96 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u86(a96 a96Var, Context context) {
        super(context);
        this.b = a96Var;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        a96 a96Var = this.b;
        ArrayList arrayList = a96Var.r1;
        if (a96Var.u1 == 0) {
            int size = View.MeasureSpec.getSize(i);
            int M = cn.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a96Var.o1.getLayoutParams();
            if (M > size) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = a96Var.v1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, a96Var.v1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (a96Var.v1 != null) {
                        int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                        arrayList.remove(a96Var.v1);
                        arrayList.add(max, a96Var.v1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
