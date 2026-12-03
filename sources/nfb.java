// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class nfb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k8a c;

    public /* synthetic */ nfb(k8a k8aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = k8aVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k8a k8aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    k8aVar.removeView((View) arrayList.get(i));
                }
                k8aVar.getClass();
                ofb ofbVar = (ofb) k8aVar.n;
                k8aVar.h.clear();
                k8aVar.b = null;
                k8aVar.c = false;
                ofbVar.b.setAllowDrawCursor(true);
                cfb cfbVar = ofbVar.h;
                if (cfbVar != null) {
                    cfbVar.run();
                }
                if (ofbVar.M) {
                    ofbVar.fullScroll(ds7.N1);
                    ofbVar.M = false;
                    break;
                }
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    k8aVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = k8aVar.h;
                ofb ofbVar2 = (ofb) k8aVar.n;
                arrayList2.clear();
                k8aVar.b = null;
                k8aVar.c = false;
                ofbVar2.b.setAllowDrawCursor(true);
                cfb cfbVar2 = ofbVar2.h;
                if (cfbVar2 != null) {
                    cfbVar2.run();
                }
                if (ofbVar2.M) {
                    ofbVar2.fullScroll(ds7.N1);
                    ofbVar2.M = false;
                    break;
                }
                break;
        }
    }
}
