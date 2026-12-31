// default package

import android.net.Uri;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class bs3 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs3 b;

    public /* synthetic */ bs3(fs3 fs3Var, byte b) {
        this.a = b;
        this.b = fs3Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        fs3 fs3Var = this.b;
        switch (b) {
            case 0:
                Float f = (Float) obj;
                es3 es3Var = fs3Var.n;
                if (es3Var != null) {
                    es3Var.setProgress(f.floatValue());
                    break;
                }
                break;
            case 1:
                Uri uri = (Uri) obj;
                if (fs3Var.c && fs3Var.r != null) {
                    fs3Var.n.b(R.raw.ic_save_to_gallery, 3500, rf6.N0("VideoSavedHint"));
                    fs3Var.c = false;
                    fs3Var.d();
                    fs3Var.w = uri;
                    break;
                }
                break;
            default:
                Uri uri2 = (Uri) obj;
                fs3Var.c = false;
                fs3Var.d();
                es3 es3Var2 = fs3Var.n;
                if (es3Var2 != null) {
                    es3Var2.a();
                    fs3Var.n = null;
                }
                es3 es3Var3 = new es3(fs3Var.getContext());
                fs3Var.n = es3Var3;
                es3Var3.b(R.raw.ic_save_to_gallery, 2500, rf6.N0("PhotoSavedHint"));
                fs3Var.b.addView(fs3Var.n);
                fs3Var.w = uri2;
                break;
        }
    }
}
