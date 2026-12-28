// default package

import java.util.Collections;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm3 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ rk3(zm3 zm3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = zm3Var;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        tub tubVar;
        byte b = this.a;
        boolean z = this.d;
        long j = this.c;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                zm3 zm3Var2 = this.b;
                deb S1 = zm3Var2.getMessagesController().S1();
                long j2 = this.c;
                boolean z2 = this.d;
                S1.l0(j2, z2, false);
                v37 v37Var = new v37((byte) 10, false);
                v37Var.b = new rk3(zm3Var2, j2, z2, (byte) 1);
                v37Var.c = new rk3(zm3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    qzc b2 = zm3Var2.getMessagesController().b2(Long.valueOf(j2));
                    str = hx2.m(15, b2.first_name, null);
                    tubVar = b2;
                } else {
                    tub O0 = zm3Var2.getMessagesController().O0(Long.valueOf(-j2));
                    str = O0.title;
                    tubVar = O0;
                }
                zm3Var2.W = u41.Y().V(Collections.singletonList(tubVar), zm3Var2.N3() ? nm.X2(ki6.a0("StoriesMovedToDialogs", null, 2131744211, str)) : nm.X2(ki6.a0("StoriesMovedToContacts", null, 2131744212, hx2.m(15, str, null))), null, v37Var).j();
                break;
            case 1:
                zm3Var.getMessagesController().S1().l0(j, !z, false);
                break;
            default:
                zm3Var.getMessagesController().S1().l0(j, z, true);
                break;
        }
    }
}
