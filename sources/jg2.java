// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kg2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ jg2(kg2 kg2Var, String str, byte b) {
        this.a = b;
        this.b = kg2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        co1 co1Var;
        byte b = 1;
        switch (this.a) {
            case 0:
                kg2 kg2Var = this.b;
                kg2Var.getClass();
                hl.d3(new jg2(kg2Var, this.c, b));
                break;
            default:
                kg2 kg2Var2 = this.b;
                kg2Var2.n = null;
                lg2 lg2Var = kg2Var2.E;
                TLRPC.Chat chat = lg2Var.n;
                int i = lg2Var.e1;
                ArrayList arrayList = (gd2.T(chat) || lg2Var.r == null) ? null : new ArrayList(lg2Var.r.participants.participants);
                ArrayList arrayList2 = i == 1 ? new ArrayList(lg2Var.getContactsController().f0) : null;
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    kg2Var2.s = false;
                    co1Var = null;
                } else {
                    co1Var = new co1(kg2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                kg2Var2.h.h(str, i != 0, false, true, false, false, gd2.T(lg2Var.n) ? lg2Var.N : 0L, false, lg2Var.O, 1, 0L, co1Var);
                break;
        }
    }
}
