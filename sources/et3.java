// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class et3 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ it3 b;

    public /* synthetic */ et3(it3 it3Var, byte b) {
        this.a = b;
        this.b = it3Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        it3 it3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                ht3 ht3Var = it3Var.n;
                if (ht3Var != null) {
                    ht3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (it3Var.c && it3Var.r != null) {
                    it3Var.n.b(R.raw.ic_save_to_gallery, 3500, wi6.N0("VideoSavedHint"));
                    it3Var.c = false;
                    it3Var.d();
                    it3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                it3Var.c = false;
                it3Var.d();
                ht3 ht3Var2 = it3Var.n;
                if (ht3Var2 != null) {
                    ht3Var2.a();
                    it3Var.n = null;
                }
                ht3 ht3Var3 = new ht3(it3Var.getContext());
                it3Var.n = ht3Var3;
                ht3Var3.b(R.raw.ic_save_to_gallery, 2500, wi6.N0("PhotoSavedHint"));
                it3Var.b.addView(it3Var.n);
                it3Var.w = uri2;
                break;
        }
    }
}
