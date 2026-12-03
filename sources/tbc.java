// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class tbc extends kp {
    public final /* synthetic */ bcc c;

    public tbc(bcc bccVar) {
        this.c = bccVar;
    }

    @Override // kp
    public final int i(int i) {
        bcc bccVar = this.c;
        sc9 adapter = bccVar.n.getAdapter();
        acc accVar = bccVar.s;
        if (adapter == accVar) {
            if ((accVar.d.get(i) instanceof Integer) || i >= accVar.x) {
                return accVar.w;
            }
            return 1;
        }
        uab uabVar = bccVar.w;
        SparseArray sparseArray = uabVar.s;
        if (i == uabVar.E || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return uabVar.e.a();
        }
        return 1;
    }
}
