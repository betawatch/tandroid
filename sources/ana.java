// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ana extends zja {
    public final /* synthetic */ e Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ana(Context context, String str, String str2, stb stbVar, e eVar) {
        super(context, null, str, false, str2, false, stbVar);
        this.Q2 = eVar;
    }

    @Override // zja
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        pl.f3(new q49(this.Q2, bm6Var, i, (byte) 9), 100L);
    }
}
