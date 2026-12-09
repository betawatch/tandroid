// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f5b implements glc {
    public final /* synthetic */ s5b a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ zkc e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ iwb g;
    public final /* synthetic */ TLRPC.ChatInvite h;
    public final /* synthetic */ String i;

    public /* synthetic */ f5b(s5b s5bVar, long j, int i, boolean[] zArr, zkc zkcVar, Context context, iwb iwbVar, TLRPC.ChatInvite chatInvite, String str) {
        this.a = s5bVar;
        this.b = j;
        this.c = i;
        this.d = zArr;
        this.e = zkcVar;
        this.f = context;
        this.g = iwbVar;
        this.h = chatInvite;
        this.i = str;
    }

    @Override // glc
    public final void a(Object obj) {
        glc glcVar = (glc) obj;
        s5b s5bVar = this.a;
        long j = s5bVar.f.amount;
        long j2 = this.b;
        boolean[] zArr = this.d;
        zkc zkcVar = this.e;
        TLRPC.ChatInvite chatInvite = this.h;
        String str = this.i;
        if (j >= j2) {
            s5bVar.Z(str, chatInvite, new x3b(glcVar, zArr, zkcVar));
            return;
        }
        boolean j5 = xi7.s1(this.c).j5();
        Context context = this.f;
        iwb iwbVar = this.g;
        if (j5) {
            boolean[] zArr2 = {false};
            m7b m7bVar = new m7b(context, iwbVar, j2, 1, chatInvite.title, new rg7((Object) s5bVar, (Object) zArr2, (Object) str, (Object) chatInvite, (Object) zArr, (Object) zkcVar, (Object) glcVar, (byte) 18), 0L);
            m7bVar.setOnDismissListener(new vv0(s5bVar, glcVar, zArr2, zArr, zkcVar, (byte) 2));
            m7bVar.show();
            return;
        }
        if (glcVar != null) {
            glcVar.a(Boolean.FALSE);
        }
        if (!zArr[0]) {
            zkcVar.a("cancelled", 0L);
            zArr[0] = true;
        }
        s5b.d0(context, iwbVar);
    }
}
