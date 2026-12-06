// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class k4b implements mkc {
    public final /* synthetic */ x4b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ fkc e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ nvb g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ k4b(x4b x4bVar, long j, int i, boolean[] zArr, fkc fkcVar, Context context, nvb nvbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = x4bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = fkcVar;
        this.f = context;
        this.g = nvbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // mkc
    public final void a(Object obj) {
        mkc mkcVar = (mkc) obj;
        x4b x4bVar = this.a;
        long j = x4bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        fkc fkcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            x4bVar.Z(str, chatInvite, new c3b(mkcVar, zArr, fkcVar));
            return;
        }
        boolean j5 = qh7.s1(this.c).j5();
        Context context = this.f;
        nvb nvbVar = this.g;
        if (j5) {
            boolean[] zArr2 = {false};
            q6b q6bVar = new q6b(context, nvbVar, j2, 1, chatInvite.title, new lf7((Object) x4bVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) fkcVar, (Object) mkcVar, (byte) 18), 0L);
            q6bVar.setOnDismissListener(new qv0(x4bVar, mkcVar, zArr2, zArr, fkcVar, (byte) 2));
            q6bVar.show();
            return;
        }
        if (mkcVar != null) {
            mkcVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            fkcVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        x4b.d0(context, nvbVar);
    }
}
