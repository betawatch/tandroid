// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class pcb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ x6a c;

    public /* synthetic */ pcb(x6a x6aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = x6aVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x6a x6aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    x6aVar.removeView((View) arrayList.get(i));
                }
                x6aVar.getClass();
                qcb qcbVar = (qcb) x6aVar.n;
                x6aVar.h.clear();
                x6aVar.b = null;
                x6aVar.c = false;
                qcbVar.b.setAllowDrawCursor(true);
                ecb ecbVar = qcbVar.h;
                if (ecbVar != null) {
                    ecbVar.run();
                }
                if (qcbVar.P) {
                    qcbVar.fullScroll(ws7.N1);
                    qcbVar.P = false;
                    break;
                }
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    x6aVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = x6aVar.h;
                qcb qcbVar2 = (qcb) x6aVar.n;
                arrayList2.clear();
                x6aVar.b = null;
                x6aVar.c = false;
                qcbVar2.b.setAllowDrawCursor(true);
                ecb ecbVar2 = qcbVar2.h;
                if (ecbVar2 != null) {
                    ecbVar2.run();
                }
                if (qcbVar2.P) {
                    qcbVar2.fullScroll(ws7.N1);
                    qcbVar2.P = false;
                    break;
                }
                break;
        }
    }
}
