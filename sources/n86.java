// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n86 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ t86 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n86(t86 t86Var, Context context) {
        super(context);
        this.b = t86Var;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        t86 t86Var = this.b;
        ArrayList arrayList = t86Var.r1;
        if (t86Var.u1 == 0) {
            int size = View.MeasureSpec.getSize(i);
            int M = an.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) t86Var.o1.getLayoutParams();
            if (M > size) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = t86Var.v1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, t86Var.v1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (t86Var.v1 != null) {
                        int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                        arrayList.remove(t86Var.v1);
                        arrayList.add(max, t86Var.v1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
