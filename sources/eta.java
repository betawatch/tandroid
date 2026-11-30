// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gta b;

    public /* synthetic */ eta(gta gtaVar, byte b) {
        this.a = b;
        this.b = gtaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gta gtaVar = this.b;
        switch (b) {
            case 0:
                if (gtaVar.j.isEmpty()) {
                    gtaVar.i = true;
                    gta.n = null;
                    fta ftaVar = gtaVar.f;
                    if (ftaVar != null) {
                        ftaVar.a = false;
                        gtaVar.f = null;
                    }
                    gtaVar.d.removeView(gtaVar.e);
                    if (gtaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) gtaVar.d.getParent()).removeView(gtaVar.d);
                        break;
                    }
                }
                break;
            default:
                ArrayList arrayList = gtaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                break;
        }
    }
}
