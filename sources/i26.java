// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class i26 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ o26 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i26(o26 o26Var, Context context) {
        super(context);
        this.b = o26Var;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        o26 o26Var = this.b;
        ArrayList arrayList = o26Var.o1;
        if (o26Var.r1 == 0) {
            int size = View.MeasureSpec.getSize(i);
            int M = bm.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) o26Var.l1.getLayoutParams();
            if (M > size) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = o26Var.s1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, o26Var.s1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (o26Var.s1 != null) {
                        int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                        arrayList.remove(o26Var.s1);
                        arrayList.add(max, o26Var.s1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
