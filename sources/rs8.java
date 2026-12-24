// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rs8 extends jxa {
    public final /* synthetic */ FrameLayout T2;
    public final /* synthetic */ boolean U2;
    public final /* synthetic */ PhotoViewer V2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rs8(PhotoViewer photoViewer, Context context, yx1 yx1Var, ArrayList arrayList, String str, Integer num, FrameLayout frameLayout, boolean z) {
        super(context, yx1Var, arrayList, null, null, false, str, null, false, true, false, num, null);
        this.V2 = photoViewer;
        this.T2 = frameLayout;
        this.U2 = z;
    }

    @Override // jxa, i01
    public final void D() {
        super.D();
        if (this.U2) {
            cn.h3(new aq8(this, (byte) 4), 50L);
        }
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.V2;
        photoViewer.h0.softInputMode = j38.u4;
        try {
            ((WindowManager) photoViewer.H.getSystemService("window")).updateViewLayout(photoViewer.k0, photoViewer.h0);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // jxa
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            cn.h3(new dh6((Object) this, (Object) this.T2, (Object) mv6Var, i, (byte) 20), 250L);
        }
    }
}
