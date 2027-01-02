// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m81 extends kf8 {
    public a89 a;
    public final /* synthetic */ y81 b;

    public m81(y81 y81Var) {
        this.b = y81Var;
    }

    @Override // kf8, qf8
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        bha bhaVar;
        a89 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 >= listView.getChildCount()) {
                bhaVar = null;
                break;
            }
            View childAt = listView.getChildAt(i2);
            if (RecyclerView.U(childAt) == i && (childAt instanceof bha)) {
                bhaVar = (bha) childAt;
                break;
            }
            i2++;
        }
        if (bhaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        bhaVar.getLocationInWindow(iArr);
        rf8 rf8Var = new rf8();
        rf8Var.b = iArr[0];
        rf8Var.c = iArr[1];
        rf8Var.d = this.a;
        ImageReceiver imageReceiver = bhaVar.c;
        rf8Var.a = imageReceiver;
        rf8Var.e = imageReceiver.o();
        rf8Var.k = bhaVar.getScaleX();
        return rf8Var;
    }
}
