// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rnb implements iyc, jyc {
    public final /* synthetic */ StickersActivity a;

    @Override // jyc
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (htcVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.z0((gnb) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // iyc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.s0((htc) obj, (View) obj2);
    }
}
