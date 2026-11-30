// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class h66 extends xga {
    public final /* synthetic */ l66 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h66(l66 l66Var, Context context, String str, String str2, kqb kqbVar) {
        super(context, null, str, false, str2, false, kqbVar);
        this.U2 = l66Var;
    }

    @Override // xga
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (ej6Var == null || ej6Var.m() != 1) {
                a0 = sc6.a0(null, null, 2131748933, sc6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) ej6Var.n(0)).id;
                a0 = (j == 0 || j == pdc.h(this.a).e()) ? sc6.M0(2131748931, null) : sc6.a0(null, null, 2131748930, ce7.s1(this.a).A1(j, true));
            }
            this.U2.e(gl.T2(a0));
        }
    }
}
