// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class rbb implements kkc, lkc {
    public final /* synthetic */ StickersActivity a;

    @Override // lkc
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (yfcVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.r0((gbb) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // kkc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.l0((yfc) obj, (View) obj2);
    }
}
