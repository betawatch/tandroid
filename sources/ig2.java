// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jg2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ig2(jg2 jg2Var, String str, byte b) {
        this.a = b;
        this.b = jg2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        co1 co1Var;
        byte b = 1;
        switch (this.a) {
            case 0:
                jg2 jg2Var = this.b;
                jg2Var.getClass();
                gl.d3(new ig2(jg2Var, this.c, b));
                break;
            default:
                jg2 jg2Var2 = this.b;
                jg2Var2.n = null;
                kg2 kg2Var = jg2Var2.E;
                TLRPC.Chat chat = kg2Var.n;
                int i = kg2Var.e1;
                ArrayList arrayList = (fd2.T(chat) || kg2Var.r == null) ? null : new ArrayList(kg2Var.r.participants.participants);
                ArrayList arrayList2 = i == 1 ? new ArrayList(kg2Var.getContactsController().f0) : null;
                String str = this.c;
                if (arrayList == null && arrayList2 == null) {
                    jg2Var2.s = false;
                    co1Var = null;
                } else {
                    co1Var = new co1(jg2Var2, str, arrayList, arrayList2, (byte) 11);
                }
                jg2Var2.h.h(str, i != 0, false, true, false, false, fd2.T(kg2Var.n) ? kg2Var.N : 0L, false, kg2Var.O, 1, 0L, co1Var);
                break;
        }
    }
}
