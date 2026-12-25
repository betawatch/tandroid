// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class smb implements axc, bxc {
    public final /* synthetic */ StickersActivity a;

    @Override // bxc
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (yrcVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.z0((hmb) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.s0((yrc) obj, (View) obj2);
    }
}
