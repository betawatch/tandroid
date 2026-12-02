// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class k8a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ l8a c;

    public /* synthetic */ k8a(l8a l8aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = l8aVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l8a l8aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    l8aVar.removeView((View) arrayList.get(i));
                }
                l8aVar.getClass();
                l8aVar.h.clear();
                l8aVar.b = null;
                l8aVar.c = false;
                ((m8a) l8aVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    l8aVar.removeView((View) arrayList.get(i2));
                }
                l8aVar.h.clear();
                l8aVar.b = null;
                l8aVar.c = false;
                ((m8a) l8aVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
