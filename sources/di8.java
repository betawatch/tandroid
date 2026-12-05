// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class di8 extends fla {
    public final /* synthetic */ FrameLayout Q2;
    public final /* synthetic */ boolean R2;
    public final /* synthetic */ PhotoViewer S2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di8(PhotoViewer photoViewer, Context context, bw1 bw1Var, ArrayList arrayList, String str, Integer num, FrameLayout frameLayout, boolean z) {
        super(context, bw1Var, arrayList, null, null, false, str, null, false, true, false, num, null);
        this.S2 = photoViewer;
        this.Q2 = frameLayout;
        this.R2 = z;
    }

    @Override // fla, ly0
    public final void E() {
        super.E();
        if (this.R2) {
            pl.f3(new s58(this, (byte) 21), 50L);
        }
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.S2;
        photoViewer.e0.softInputMode = rt7.u4;
        try {
            ((WindowManager) photoViewer.E.getSystemService("window")).updateViewLayout(photoViewer.h0, photoViewer.e0);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // fla
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            pl.f3(new g86(this, this.Q2, lm6Var, i, (byte) 20), 250L);
        }
    }
}
