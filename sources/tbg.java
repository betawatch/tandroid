// default package

import android.graphics.RectF;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tbg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vbg b;

    public /* synthetic */ tbg(vbg vbgVar, byte b) {
        this.a = b;
        this.b = vbgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mbg a;
        byte b = this.a;
        vbg vbgVar = this.b;
        switch (b) {
            case 0:
                if (vbgVar.w != 0) {
                    vbgVar.i(false);
                    break;
                }
                break;
            default:
                int i = vbgVar.K;
                if (i != 0) {
                    int i2 = i - 1;
                    vbgVar.K = i2;
                    if (i2 == 0) {
                        if (vbgVar.L) {
                            a = vbgVar.r;
                        } else {
                            View view = vbgVar.I;
                            RectF rectF = jag.e;
                            WeakHashMap weakHashMap = eqf.a;
                            a = jag.a(xpf.a(view), view, view.getRootView());
                        }
                        vbgVar.k(a, false);
                        break;
                    }
                }
                break;
        }
    }
}
