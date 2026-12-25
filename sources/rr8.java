// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rr8 extends jwa {
    public final /* synthetic */ FrameLayout T2;
    public final /* synthetic */ boolean U2;
    public final /* synthetic */ PhotoViewer V2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr8(PhotoViewer photoViewer, Context context, wx1 wx1Var, ArrayList arrayList, String str, Integer num, FrameLayout frameLayout, boolean z) {
        super(context, wx1Var, arrayList, null, null, false, str, null, false, true, false, num, null);
        this.V2 = photoViewer;
        this.T2 = frameLayout;
        this.U2 = z;
    }

    @Override // jwa, h01
    public final void D() {
        super.D();
        if (this.U2) {
            cn.h3(new uo8(this, (byte) 6), 50L);
        }
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.V2;
        photoViewer.h0.softInputMode = v28.u4;
        try {
            ((WindowManager) photoViewer.H.getSystemService("window")).updateViewLayout(photoViewer.k0, photoViewer.h0);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // jwa
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            cn.h3(new bh6((Object) this, (Object) this.T2, (Object) jv6Var, i, (byte) 20), 250L);
        }
    }
}
