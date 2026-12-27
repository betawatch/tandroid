// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p86 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ v86 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p86(v86 v86Var, Context context) {
        super(context);
        this.b = v86Var;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        v86 v86Var = this.b;
        ArrayList arrayList = v86Var.r1;
        if (v86Var.u1 == 0) {
            int size = View.MeasureSpec.getSize(i);
            int M = an.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) v86Var.o1.getLayoutParams();
            if (M > size) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = v86Var.v1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, v86Var.v1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (v86Var.v1 != null) {
                        int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                        arrayList.remove(v86Var.v1);
                        arrayList.add(max, v86Var.v1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
