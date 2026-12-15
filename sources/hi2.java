// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ hi2(ii2 ii2Var, String str, byte b) {
        this.a = b;
        this.b = ii2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kp1 kp1Var;
        byte b = 1;
        switch (this.a) {
            case 0:
                ii2 ii2Var = this.b;
                ii2Var.getClass();
                bm.f3(new hi2(ii2Var, this.c, b));
                break;
            default:
                ii2 ii2Var2 = this.b;
                ii2Var2.n = null;
                ji2 ji2Var = ii2Var2.E;
                TLRPC.Chat chat = ji2Var.n;
                int i = ji2Var.e1;
                ArrayList arrayList = (bf2.T(chat) || ji2Var.r == null) ? null : new ArrayList(ji2Var.r.participants.participants);
                ArrayList arrayList2 = i == 1 ? new ArrayList(ji2Var.getContactsController().f0) : null;
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    ii2Var2.s = false;
                    kp1Var = null;
                } else {
                    kp1Var = new kp1(ii2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                ii2Var2.h.h(str, i != 0, false, true, false, false, bf2.T(ji2Var.n) ? ji2Var.N : 0L, false, ji2Var.O, 1, 0L, kp1Var);
                break;
        }
    }
}
