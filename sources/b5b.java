// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class b5b implements xkc {
    public final /* synthetic */ o5b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ qkc e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ ewb g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ b5b(o5b o5bVar, long j, int i, boolean[] zArr, qkc qkcVar, Context context, ewb ewbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = o5bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = qkcVar;
        this.f = context;
        this.g = ewbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // xkc
    public final void a(Object obj) {
        xkc xkcVar = (xkc) obj;
        o5b o5bVar = this.a;
        long j = o5bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        qkc qkcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            o5bVar.Z(str, chatInvite, new t3b(xkcVar, zArr, qkcVar));
            return;
        }
        boolean j5 = li7.s1(this.c).j5();
        Context context = this.f;
        ewb ewbVar = this.g;
        if (j5) {
            boolean[] zArr2 = {false};
            i7b i7bVar = new i7b(context, ewbVar, j2, 1, chatInvite.title, new eg7((Object) o5bVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) qkcVar, (Object) xkcVar, (byte) 18), 0L);
            i7bVar.setOnDismissListener(new vv0(o5bVar, xkcVar, zArr2, zArr, qkcVar, (byte) 2));
            i7bVar.show();
            return;
        }
        if (xkcVar != null) {
            xkcVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            qkcVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        o5b.d0(context, ewbVar);
    }
}
