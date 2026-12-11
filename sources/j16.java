// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class j16 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ p16 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j16(p16 p16Var, Context context) {
        super(context);
        this.b = p16Var;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        p16 p16Var = this.b;
        ArrayList arrayList = p16Var.o1;
        if (p16Var.r1 == 0) {
            int size = View.MeasureSpec.getSize(i);
            int M = am.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) p16Var.l1.getLayoutParams();
            if (M > size) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = p16Var.s1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, p16Var.s1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (p16Var.s1 != null) {
                        int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                        arrayList.remove(p16Var.s1);
                        arrayList.add(max, p16Var.s1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
