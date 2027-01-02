// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vna b;

    public /* synthetic */ tna(vna vnaVar, byte b) {
        this.a = b;
        this.b = vnaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vna vnaVar = this.b;
        switch (b) {
            case 0:
                if (vnaVar.j.isEmpty()) {
                    vnaVar.i = true;
                    vna.n = null;
                    una unaVar = vnaVar.f;
                    if (unaVar != null) {
                        unaVar.a = false;
                        vnaVar.f = null;
                    }
                    vnaVar.d.removeView(vnaVar.e);
                    if (vnaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) vnaVar.d.getParent()).removeView(vnaVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = vnaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
