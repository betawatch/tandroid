// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rx5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ xx5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx5(xx5 xx5Var, Context context) {
        super(context);
        this.b = xx5Var;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        xx5 xx5Var = this.b;
        ArrayList arrayList = xx5Var.s1;
        if (xx5Var.v1 == 0) {
            int size = View.MeasureSpec.getSize(i);
            int L = hm.L(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) xx5Var.p1.getLayoutParams();
            if (L > size) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = xx5Var.w1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, xx5Var.w1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (xx5Var.w1 != null) {
                        int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                        arrayList.remove(xx5Var.w1);
                        arrayList.add(max, xx5Var.w1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
