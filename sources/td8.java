// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class td8 extends xga {
    public final /* synthetic */ FrameLayout U2;
    public final /* synthetic */ boolean V2;
    public final /* synthetic */ PhotoViewer W2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td8(PhotoViewer photoViewer, Context context, cv1 cv1Var, ArrayList arrayList, String str, Integer num, FrameLayout frameLayout, boolean z) {
        super(context, cv1Var, arrayList, null, null, false, str, null, false, true, false, num, null);
        this.W2 = photoViewer;
        this.U2 = frameLayout;
        this.V2 = z;
    }

    @Override // xga, nx0
    public final void H() {
        super.H();
        if (this.V2) {
            gl.e3(new h58(this, (byte) 13), 50L);
        }
        Drawable[] drawableArr = PhotoViewer.d9;
        PhotoViewer photoViewer = this.W2;
        photoViewer.e0.softInputMode = ep7.u4;
        try {
            ((WindowManager) photoViewer.E.getSystemService("window")).updateViewLayout(photoViewer.h0, photoViewer.e0);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // xga
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            gl.e3(new a56((Object) this, (Object) this.U2, (Object) ej6Var, i, (byte) 19), 250L);
        }
    }
}
