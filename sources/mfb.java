// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class mfb implements cxc {
    public final /* synthetic */ zfb a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ vwc e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ z6c g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ mfb(zfb zfbVar, long j, int i, boolean[] zArr, vwc vwcVar, Context context, z6c z6cVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = zfbVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = vwcVar;
        this.f = context;
        this.g = z6cVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // cxc
    public final void a(Object obj) {
        cxc cxcVar = (cxc) obj;
        zfb zfbVar = this.a;
        long j = zfbVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        vwc vwcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            zfbVar.Z(str, chatInvite, new deb(cxcVar, zArr, vwcVar));
            return;
        }
        boolean o5 = cq7.w1(this.c).o5();
        Context context = this.f;
        z6c z6cVar = this.g;
        if (o5) {
            boolean[] zArr2 = {false};
            thb thbVar = new thb(context, z6cVar, j2, 1, chatInvite.title, new xn7((Object) zfbVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) vwcVar, (Object) cxcVar, (byte) 17), 0L);
            thbVar.setOnDismissListener(new hx0(zfbVar, cxcVar, zArr2, zArr, vwcVar, (byte) 2));
            thbVar.show();
            return;
        }
        if (cxcVar != null) {
            cxcVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            vwcVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        zfb.d0(context, z6cVar);
    }
}
