// default package

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class h06 extends LinearLayout {
    public boolean a;
    public final /* synthetic */ n06 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h06(n06 n06Var, Context context) {
        super(context);
        this.b = n06Var;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        n06 n06Var = this.b;
        ArrayList arrayList = n06Var.o1;
        if (n06Var.r1 == 0) {
            int size = View.MeasureSpec.getSize(i);
            int M = ul.M(95.0f) * arrayList.size();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) n06Var.l1.getLayoutParams();
            if (M > size) {
                layoutParams.width = -1;
                layoutParams.gravity = 51;
                if (!this.a) {
                    TLRPC.Peer peer = n06Var.s1;
                    if (peer != null) {
                        arrayList.remove(peer);
                        arrayList.add(0, n06Var.s1);
                    }
                    this.a = true;
                }
            } else {
                layoutParams.width = -2;
                layoutParams.gravity = 49;
                if (!this.a) {
                    if (n06Var.s1 != null) {
                        int max = arrayList.size() % 2 == 0 ? Math.max(0, (arrayList.size() / 2) - 1) : arrayList.size() / 2;
                        arrayList.remove(n06Var.s1);
                        arrayList.add(max, n06Var.s1);
                    }
                    this.a = true;
                }
            }
        }
        super.onMeasure(i, i2);
    }
}
