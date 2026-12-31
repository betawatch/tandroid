// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ah8 extends bia {
    public final /* synthetic */ FrameLayout T2;
    public final /* synthetic */ boolean U2;
    public final /* synthetic */ PhotoViewer V2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah8(PhotoViewer photoViewer, Context context, wu1 wu1Var, ArrayList arrayList, String str, Integer num, FrameLayout frameLayout, boolean z) {
        super(context, wu1Var, arrayList, null, null, false, str, null, false, true, false, num, null);
        this.V2 = photoViewer;
        this.T2 = frameLayout;
        this.U2 = z;
    }

    @Override // bia, sy0
    public final void C() {
        super.C();
        if (this.U2) {
            pm.i3(new ke8(this, (byte) 5), 50L);
        }
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.V2;
        photoViewer.h0.softInputMode = ws7.u4;
        try {
            ((WindowManager) photoViewer.H.getSystemService("window")).updateViewLayout(photoViewer.k0, photoViewer.h0);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // bia
    public final void H0(bm6 bm6Var, int i, fyb fybVar, boolean z) {
        if (z) {
            pm.i3(new l76((Object) this, (Object) this.T2, (Object) bm6Var, i, (byte) 20), 250L);
        }
    }
}
