// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class k5a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ l5a c;

    public /* synthetic */ k5a(l5a l5aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = l5aVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l5a l5aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    l5aVar.removeView((View) arrayList.get(i));
                }
                l5aVar.getClass();
                l5aVar.h.clear();
                l5aVar.b = null;
                l5aVar.c = false;
                ((m5a) l5aVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    l5aVar.removeView((View) arrayList.get(i2));
                }
                l5aVar.h.clear();
                l5aVar.b = null;
                l5aVar.c = false;
                ((m5a) l5aVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
