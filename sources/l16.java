// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l16 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ r16 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l16(r16 r16Var, Context context) {
        super(context);
        this.b = r16Var;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        r16 r16Var = this.b;
        ArrayList arrayList = r16Var.o1;
        if (r16Var.r1 == 0) {
            int size = View.MeasureSpec.getSize(i);
            int M = bm.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) r16Var.l1.getLayoutParams();
            if (M > size) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = r16Var.s1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, r16Var.s1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (r16Var.s1 != null) {
                        int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                        arrayList.remove(r16Var.s1);
                        arrayList.add(max, r16Var.s1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
