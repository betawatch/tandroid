// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class i81 extends bi8 {
    public mc9 a;
    public final /* synthetic */ u81 b;

    public i81(u81 u81Var) {
        this.b = u81Var;
    }

    @Override // bi8, hi8
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        yoa yoaVar;
        mc9 listView = this.b.getListView();
        int i2 = 0;
        while (true) {
            if (i2 >= listView.getChildCount()) {
                yoaVar = null;
                break;
            }
            View childAt = listView.getChildAt(i2);
            if (RecyclerView.S(childAt) == i && (childAt instanceof yoa)) {
                yoaVar = (yoa) childAt;
                break;
            }
            i2++;
        }
        if (yoaVar == null) {
            return null;
        }
        int[] iArr = new int[2];
        yoaVar.getLocationInWindow(iArr);
        ii8 ii8Var = new ii8();
        ii8Var.b = iArr[0];
        ii8Var.c = iArr[1];
        ii8Var.d = this.a;
        ImageReceiver imageReceiver = yoaVar.c;
        ii8Var.a = imageReceiver;
        ii8Var.e = imageReceiver.p();
        ii8Var.k = yoaVar.getScaleX();
        return ii8Var;
    }
}
