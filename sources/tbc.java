// default package

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
