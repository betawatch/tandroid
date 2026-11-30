// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lq3 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq3 b;

    public /* synthetic */ lq3(pq3 pq3Var, byte b) {
        this.a = b;
        this.b = pq3Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        pq3 pq3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                oq3 oq3Var = pq3Var.n;
                if (oq3Var != null) {
                    oq3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (pq3Var.c && pq3Var.r != null) {
                    pq3Var.n.b(R.raw.ic_save_to_gallery, 3500, sc6.N0("VideoSavedHint"));
                    pq3Var.c = false;
                    pq3Var.d();
                    pq3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                pq3Var.c = false;
                pq3Var.d();
                oq3 oq3Var2 = pq3Var.n;
                if (oq3Var2 != null) {
                    oq3Var2.a();
                    pq3Var.n = null;
                }
                oq3 oq3Var3 = new oq3(pq3Var.getContext());
                pq3Var.n = oq3Var3;
                oq3Var3.b(R.raw.ic_save_to_gallery, 2500, sc6.N0("PhotoSavedHint"));
                pq3Var.b.addView(pq3Var.n);
                pq3Var.w = uri2;
                break;
        }
    }
}
