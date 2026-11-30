// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q0b implements ngc {
    public final /* synthetic */ e1b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ ggc e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ trb g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ q0b(e1b e1bVar, long j, int i, boolean[] zArr, ggc ggcVar, Context context, trb trbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = e1bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = ggcVar;
        this.f = context;
        this.g = trbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // ngc
    public final void a(Object obj) {
        ngc ngcVar = (ngc) obj;
        e1b e1bVar = this.a;
        long j = e1bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        ggc ggcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            e1bVar.Z(str, chatInvite, new iza(ngcVar, zArr, ggcVar));
            return;
        }
        boolean i5 = ef7.s1(this.c).i5();
        Context context = this.f;
        trb trbVar = this.g;
        if (i5) {
            boolean[] zArr2 = {false};
            x2b x2bVar = new x2b(context, trbVar, j2, 1, chatInvite.title, new bd7((Object) e1bVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) ggcVar, (Object) ngcVar, (byte) 18), 0L);
            x2bVar.setOnDismissListener(new mu0(e1bVar, ngcVar, zArr2, zArr, ggcVar, (byte) 2));
            x2bVar.show();
            return;
        }
        if (ngcVar != null) {
            ngcVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            ggcVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        e1b.d0(context, trbVar);
    }
}
