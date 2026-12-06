// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class is3 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms3 b;

    public /* synthetic */ is3(ms3 ms3Var, byte b) {
        this.a = b;
        this.b = ms3Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        ms3 ms3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                ls3 ls3Var = ms3Var.n;
                if (ls3Var != null) {
                    ls3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (ms3Var.c && ms3Var.r != null) {
                    ms3Var.n.b(R.raw.ic_save_to_gallery, 3500, fg6.N0("VideoSavedHint"));
                    ms3Var.c = false;
                    ms3Var.d();
                    ms3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                ms3Var.c = false;
                ms3Var.d();
                ls3 ls3Var2 = ms3Var.n;
                if (ls3Var2 != null) {
                    ls3Var2.a();
                    ms3Var.n = null;
                }
                ls3 ls3Var3 = new ls3(ms3Var.getContext());
                ms3Var.n = ls3Var3;
                ls3Var3.b(R.raw.ic_save_to_gallery, 2500, fg6.N0("PhotoSavedHint"));
                ms3Var.b.addView(ms3Var.n);
                ms3Var.w = uri2;
                break;
        }
    }
}
