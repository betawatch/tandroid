// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ge8 extends lda {
    public final /* synthetic */ FrameLayout T2;
    public final /* synthetic */ boolean U2;
    public final /* synthetic */ PhotoViewer V2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ge8(PhotoViewer photoViewer, Context context, ku1 ku1Var, ArrayList arrayList, String str, Integer num, FrameLayout frameLayout, boolean z) {
        super(context, ku1Var, arrayList, null, null, false, str, null, false, true, false, num, null);
        this.V2 = photoViewer;
        this.T2 = frameLayout;
        this.U2 = z;
    }

    @Override // lda, ny0
    public final void C() {
        super.C();
        if (this.U2) {
            pm.i3(new rb8(this, (byte) 4), 50L);
        }
        Drawable[] drawableArr = PhotoViewer.m9;
        PhotoViewer photoViewer = this.V2;
        photoViewer.h0.softInputMode = jq7.u4;
        try {
            ((WindowManager) photoViewer.H.getSystemService("window")).updateViewLayout(photoViewer.k0, photoViewer.h0);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // lda
    public final void H0(xj6 xj6Var, int i, xvb xvbVar, boolean z) {
        if (z) {
            pm.i3(new g56((Object) this, (Object) this.T2, (Object) xj6Var, i, (byte) 20), 250L);
        }
    }
}
