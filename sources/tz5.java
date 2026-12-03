// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class tz5 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ zz5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz5(zz5 zz5Var, Context context) {
        super(context);
        this.b = zz5Var;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        zz5 zz5Var = this.b;
        ArrayList arrayList = zz5Var.o1;
        if (zz5Var.r1 == 0) {
            int size = View.MeasureSpec.getSize(i);
            int M = pl.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) zz5Var.l1.getLayoutParams();
            if (M > size) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = zz5Var.s1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, zz5Var.s1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (zz5Var.s1 != null) {
                        int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                        arrayList.remove(zz5Var.s1);
                        arrayList.add(max, zz5Var.s1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
