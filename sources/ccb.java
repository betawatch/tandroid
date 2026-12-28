// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ccb implements b8f, c8f {
    public final /* synthetic */ StickersActivity a;

    public /* synthetic */ ccb(StickersActivity stickersActivity) {
        this.a = stickersActivity;
    }

    @Override // c8f
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (d3fVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.z0((rbb) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.t0((d3f) obj, (View) obj2);
    }
}
