// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class sz5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ yz5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz5(yz5 yz5Var, Context context) {
        super(context);
        this.b = yz5Var;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        yz5 yz5Var = this.b;
        ArrayList arrayList = yz5Var.o1;
        if (yz5Var.r1 == 0) {
            int size = View.MeasureSpec.getSize(i);
            int M = ol.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) yz5Var.l1.getLayoutParams();
            if (M > size) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = yz5Var.s1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, yz5Var.s1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (yz5Var.s1 != null) {
                        int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                        arrayList.remove(yz5Var.s1);
                        arrayList.add(max, yz5Var.s1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
