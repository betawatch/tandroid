// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v1b implements vhc {
    public final /* synthetic */ j2b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ ohc e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ atb g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ v1b(j2b j2bVar, long j, int i, boolean[] zArr, ohc ohcVar, Context context, atb atbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = j2bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = ohcVar;
        this.f = context;
        this.g = atbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // vhc
    public final void a(Object obj) {
        vhc vhcVar = (vhc) obj;
        j2b j2bVar = this.a;
        long j = j2bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        ohc ohcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            j2bVar.Z(str, chatInvite, new n0b(vhcVar, zArr, ohcVar));
            return;
        }
        boolean i5 = fg7.s1(this.c).i5();
        Context context = this.f;
        atb atbVar = this.g;
        if (i5) {
            boolean[] zArr2 = {false};
            c4b c4bVar = new c4b(context, atbVar, j2, 1, chatInvite.title, new ce7((Object) j2bVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) ohcVar, (Object) vhcVar, (byte) 18), 0L);
            c4bVar.setOnDismissListener(new yu0(j2bVar, vhcVar, zArr2, zArr, ohcVar, (byte) 2));
            c4bVar.show();
            return;
        }
        if (vhcVar != null) {
            vhcVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            ohcVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        j2b.d0(context, atbVar);
    }
}
