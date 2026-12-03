// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class j8a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ k8a c;

    public /* synthetic */ j8a(k8a k8aVar, ArrayList arrayList, byte b) {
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
                k8aVar.h.clear();
                k8aVar.b = null;
                k8aVar.c = false;
                ((l8a) k8aVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    k8aVar.removeView((View) arrayList.get(i2));
                }
                k8aVar.h.clear();
                k8aVar.b = null;
                k8aVar.c = false;
                ((l8a) k8aVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
