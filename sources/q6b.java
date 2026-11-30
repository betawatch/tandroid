// default package

import android.view.View;
import java.io.Serializable;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q6b implements efc, ffc {
    public final /* synthetic */ StickersActivity a;

    @Override // ffc
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (tacVar.H instanceof TLRPC.TL_messages_stickerSet)) {
            stickersActivity.p0((f6b) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // efc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((tac) obj, (View) obj2);
    }
}
