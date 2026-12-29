// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class e91 extends zm8 {
    public ch9 a;
    public final /* synthetic */ q91 b;

    public e91(q91 q91Var) {
        this.b = q91Var;
    }

    @Override // zm8, fn8
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        qsa qsaVar;
        ch9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 >= listView.getChildCount()) {
                qsaVar = null;
                break;
            }
            View childAt = listView.getChildAt(i2);
            if (RecyclerView.U(childAt) == i && (childAt instanceof qsa)) {
                qsaVar = (qsa) childAt;
                break;
            }
            i2++;
        }
        if (qsaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        qsaVar.getLocationInWindow(iArr);
        gn8 gn8Var = new gn8();
        gn8Var.b = iArr[0];
        gn8Var.c = iArr[1];
        gn8Var.d = this.a;
        ImageReceiver imageReceiver = qsaVar.c;
        gn8Var.a = imageReceiver;
        gn8Var.e = imageReceiver.o();
        gn8Var.k = qsaVar.getScaleX();
        return gn8Var;
    }
}
