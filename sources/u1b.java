// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u1b implements shc {
    public final /* synthetic */ i2b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ lhc e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ ysb g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ u1b(i2b i2bVar, long j, int i, boolean[] zArr, lhc lhcVar, Context context, ysb ysbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = i2bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = lhcVar;
        this.f = context;
        this.g = ysbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // shc
    public final void a(Object obj) {
        shc shcVar = (shc) obj;
        i2b i2bVar = this.a;
        long j = i2bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        lhc lhcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            i2bVar.Z(str, chatInvite, new m0b(shcVar, zArr, lhcVar));
            return;
        }
        boolean i5 = fg7.s1(this.c).i5();
        Context context = this.f;
        ysb ysbVar = this.g;
        if (i5) {
            boolean[] zArr2 = {false};
            b4b b4bVar = new b4b(context, ysbVar, j2, 1, chatInvite.title, new ce7((Object) i2bVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) lhcVar, (Object) shcVar, (byte) 18), 0L);
            b4bVar.setOnDismissListener(new yu0(i2bVar, shcVar, zArr2, zArr, lhcVar, (byte) 2));
            b4bVar.show();
            return;
        }
        if (shcVar != null) {
            shcVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            lhcVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        i2b.d0(context, ysbVar);
    }
}
