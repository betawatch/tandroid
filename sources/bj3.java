// default package

import java.util.Collections;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl3 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ bj3(jl3 jl3Var, long j, boolean z, byte b) {
        this.a = b;
        this.b = jl3Var;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        iqb iqbVar;
        byte b = this.a;
        boolean z = this.d;
        long j = this.c;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                jl3 jl3Var2 = this.b;
                t8b S1 = jl3Var2.getMessagesController().S1();
                long j2 = this.c;
                boolean z2 = this.d;
                S1.l0(j2, z2, false);
                e17 e17Var = new e17((byte) 10);
                e17Var.b = new bj3(jl3Var2, j2, z2, (byte) 1);
                e17Var.c = new bj3(jl3Var2, j2, z2, (byte) 2);
                if (j2 >= 0) {
                    s8d b2 = jl3Var2.getMessagesController().b2(Long.valueOf(j2));
                    str = uv2.m(15, b2.first_name, null);
                    iqbVar = b2;
                } else {
                    iqb O0 = jl3Var2.getMessagesController().O0(Long.valueOf(-j2));
                    str = O0.title;
                    iqbVar = O0;
                }
                jl3Var2.W = j41.Y().V(Collections.singletonList(iqbVar), jl3Var2.N3() ? pm.X2(rf6.a0("StoriesMovedToDialogs", null, 2131744176, str)) : pm.X2(rf6.a0("StoriesMovedToContacts", null, 2131744177, uv2.m(15, str, null))), null, e17Var).j();
                break;
            case 1:
                jl3Var.getMessagesController().S1().l0(j, !z, false);
                break;
            default:
                jl3Var.getMessagesController().S1().l0(j, z, true);
                break;
        }
    }
}
