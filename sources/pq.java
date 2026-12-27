// default package

import android.view.ViewGroup;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pq implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ar b;

    public /* synthetic */ pq(ar arVar, byte b) {
        this.a = b;
        this.b = arVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.a;
        ar arVar = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                if ((arVar.m0 & 1) != 0) {
                    arVar.j(0);
                }
                if ((arVar.m0 & TLObject.FLAG_12) != 0) {
                    arVar.j(e38.s1);
                }
                arVar.l0 = false;
                arVar.m0 = 0;
                break;
            default:
                arVar.I.showAtLocation(arVar.H, 55, 0, 0);
                jpe jpeVar = arVar.K;
                if (jpeVar != null) {
                    jpeVar.b();
                }
                if (arVar.M && (viewGroup = arVar.N) != null) {
                    WeakHashMap weakHashMap = sne.a;
                    if (viewGroup.isLaidOut()) {
                        arVar.H.setAlpha(0.0f);
                        jpe a = sne.a(arVar.H);
                        a.a(1.0f);
                        arVar.K = a;
                        a.d(new qq(this, b2));
                        break;
                    }
                }
                arVar.H.setAlpha(1.0f);
                arVar.H.setVisibility(0);
                break;
        }
    }
}
