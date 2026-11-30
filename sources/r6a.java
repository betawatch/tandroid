// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r6a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ s6a c;

    public /* synthetic */ r6a(s6a s6aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = s6aVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s6a s6aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    s6aVar.removeView((View) arrayList.get(i));
                }
                s6aVar.getClass();
                s6aVar.h.clear();
                s6aVar.b = null;
                s6aVar.c = false;
                ((t6a) s6aVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    s6aVar.removeView((View) arrayList.get(i2));
                }
                s6aVar.h.clear();
                s6aVar.b = null;
                s6aVar.c = false;
                ((t6a) s6aVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
