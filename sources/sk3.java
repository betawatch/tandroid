// default package

import java.util.Collections;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class sk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an3 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ sk3(an3 an3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = an3Var;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        bxb bxbVar;
        byte b = this.a;
        boolean z = this.d;
        long j = this.c;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                an3 an3Var2 = this.b;
                xfb S1 = an3Var2.getMessagesController().S1();
                long j2 = this.c;
                boolean z2 = this.d;
                S1.l0(j2, z2, false);
                c57 c57Var = new c57((byte) 10, false);
                c57Var.b = new sk3(an3Var2, j2, z2, (byte) 1);
                c57Var.c = new sk3(an3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    k2d b2 = an3Var2.getMessagesController().b2(Long.valueOf(j2));
                    str = jx2.m(15, b2.first_name, null);
                    bxbVar = b2;
                } else {
                    bxb O0 = an3Var2.getMessagesController().O0(Long.valueOf(-j2));
                    str = O0.title;
                    bxbVar = O0;
                }
                an3Var2.W = v41.Y().V(Collections.singletonList(bxbVar), an3Var2.N3() ? nm.X2(fj6.a0("StoriesMovedToDialogs", null, 2131744178, str)) : nm.X2(fj6.a0("StoriesMovedToContacts", null, 2131744179, jx2.m(15, str, null))), null, c57Var).j();
                break;
            case 1:
                an3Var.getMessagesController().S1().l0(j, !z, false);
                break;
            default:
                an3Var.getMessagesController().S1().l0(j, z, true);
                break;
        }
    }
}
