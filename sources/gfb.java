// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gfb implements ege {
    public final /* synthetic */ tfb a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ xfe e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ bqd g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ gfb(tfb tfbVar, long j, int i, boolean[] zArr, xfe xfeVar, Context context, bqd bqdVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = tfbVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = xfeVar;
        this.f = context;
        this.g = bqdVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // ege
    public final void a(Object obj) {
        ege egeVar = (ege) obj;
        tfb tfbVar = this.a;
        long j = tfbVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        xfe xfeVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            tfbVar.Z(str, chatInvite, new xdb(egeVar, zArr, xfeVar));
            return;
        }
        boolean p5 = wp7.w1(this.c).p5();
        Context context = this.f;
        bqd bqdVar = this.g;
        if (p5) {
            boolean[] zArr2 = {false};
            mhb mhbVar = new mhb(context, bqdVar, j2, 1, chatInvite.title, new mn7((Object) tfbVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) xfeVar, (Object) egeVar, (byte) 17), 0L);
            mhbVar.setOnDismissListener(new dx0(tfbVar, egeVar, zArr2, zArr, xfeVar, (byte) 2));
            mhbVar.show();
            return;
        }
        if (egeVar != null) {
            egeVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            xfeVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        tfb.d0(context, bqdVar);
    }
}
