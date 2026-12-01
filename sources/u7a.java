// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class u7a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ v7a c;

    public /* synthetic */ u7a(v7a v7aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = v7aVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v7a v7aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    v7aVar.removeView((View) arrayList.get(i));
                }
                v7aVar.getClass();
                v7aVar.h.clear();
                v7aVar.b = null;
                v7aVar.c = false;
                ((w7a) v7aVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    v7aVar.removeView((View) arrayList.get(i2));
                }
                v7aVar.h.clear();
                v7aVar.b = null;
                v7aVar.c = false;
                ((w7a) v7aVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
