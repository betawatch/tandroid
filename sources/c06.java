// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class c06 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ i06 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c06(i06 i06Var, Context context) {
        super(context);
        this.b = i06Var;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        i06 i06Var = this.b;
        ArrayList arrayList = i06Var.o1;
        if (i06Var.r1 == 0) {
            int size = View.MeasureSpec.getSize(i);
            int M = pl.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) i06Var.l1.getLayoutParams();
            if (M > size) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = i06Var.s1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, i06Var.s1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (i06Var.s1 != null) {
                        int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                        arrayList.remove(i06Var.s1);
                        arrayList.add(max, i06Var.s1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
