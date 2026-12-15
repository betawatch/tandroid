// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class nk8 extends wna {
    public final /* synthetic */ FrameLayout Q2;
    public final /* synthetic */ boolean R2;
    public final /* synthetic */ PhotoViewer S2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nk8(PhotoViewer photoViewer, Context context, gw1 gw1Var, ArrayList arrayList, String str, Integer num, FrameLayout frameLayout, boolean z) {
        super(context, gw1Var, arrayList, null, null, false, str, null, false, true, false, num, null);
        this.S2 = photoViewer;
        this.Q2 = frameLayout;
        this.R2 = z;
    }

    @Override // wna, vy0
    public final void F() {
        super.F();
        if (this.R2) {
            bm.g3(new j28(this, (byte) 27), 50L);
        }
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.S2;
        photoViewer.e0.softInputMode = uv7.u4;
        try {
            ((WindowManager) photoViewer.E.getSystemService("window")).updateViewLayout(photoViewer.h0, photoViewer.e0);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // wna
    public final void G0(wo6 wo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            bm.g3(new qa6(this, this.Q2, wo6Var, i, (byte) 22), 250L);
        }
    }
}
