// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lk8 extends una {
    public final /* synthetic */ FrameLayout Q2;
    public final /* synthetic */ boolean R2;
    public final /* synthetic */ PhotoViewer S2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk8(PhotoViewer photoViewer, Context context, gw1 gw1Var, ArrayList arrayList, String str, Integer num, FrameLayout frameLayout, boolean z) {
        super(context, gw1Var, arrayList, null, null, false, str, null, false, true, false, num, null);
        this.S2 = photoViewer;
        this.Q2 = frameLayout;
        this.R2 = z;
    }

    @Override // una, vy0
    public final void F() {
        super.F();
        if (this.R2) {
            bm.g3(new j38(this, (byte) 26), 50L);
        }
        Drawable[] drawableArr = PhotoViewer.f9;
        PhotoViewer photoViewer = this.S2;
        photoViewer.e0.softInputMode = sv7.u4;
        try {
            ((WindowManager) photoViewer.E.getSystemService("window")).updateViewLayout(photoViewer.h0, photoViewer.e0);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // una
    public final void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            bm.g3(new oa6(this, this.Q2, uo6Var, i, (byte) 22), 250L);
        }
    }
}
