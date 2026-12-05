// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b4b implements fkc {
    public final /* synthetic */ o4b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ yjc e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ hvb g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ b4b(o4b o4bVar, long j, int i, boolean[] zArr, yjc yjcVar, Context context, hvb hvbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = o4bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = yjcVar;
        this.f = context;
        this.g = hvbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // fkc
    public final void a(Object obj) {
        fkc fkcVar = (fkc) obj;
        o4b o4bVar = this.a;
        long j = o4bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        yjc yjcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            o4bVar.Z(str, chatInvite, new t2b(fkcVar, zArr, yjcVar));
            return;
        }
        boolean j5 = kh7.s1(this.c).j5();
        Context context = this.f;
        hvb hvbVar = this.g;
        if (j5) {
            boolean[] zArr2 = {false};
            h6b h6bVar = new h6b(context, hvbVar, j2, 1, chatInvite.title, new gf7((Object) o4bVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) yjcVar, (Object) fkcVar, (byte) 18), 0L);
            h6bVar.setOnDismissListener(new lv0(o4bVar, fkcVar, zArr2, zArr, yjcVar, (byte) 2));
            h6bVar.show();
            return;
        }
        if (fkcVar != null) {
            fkcVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            yjcVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        o4b.d0(context, hvbVar);
    }
}
