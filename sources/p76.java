// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class p76 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ v76 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p76(v76 v76Var, Context context) {
        super(context);
        this.b = v76Var;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        v76 v76Var = this.b;
        ArrayList arrayList = v76Var.r1;
        if (v76Var.u1 == 0) {
            int size = View.MeasureSpec.getSize(i);
            int M = cm.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) v76Var.o1.getLayoutParams();
            if (M > size) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = v76Var.v1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, v76Var.v1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (v76Var.v1 != null) {
                        int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                        arrayList.remove(v76Var.v1);
                        arrayList.add(max, v76Var.v1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
