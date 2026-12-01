// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ueb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ v7a c;

    public /* synthetic */ ueb(v7a v7aVar, ArrayList arrayList, byte b) {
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
                veb vebVar = (veb) v7aVar.n;
                v7aVar.h.clear();
                v7aVar.b = null;
                v7aVar.c = false;
                vebVar.b.setAllowDrawCursor(true);
                jeb jebVar = vebVar.h;
                if (jebVar != null) {
                    jebVar.run();
                }
                if (vebVar.M) {
                    vebVar.fullScroll(nr7.N1);
                    vebVar.M = false;
                    break;
                }
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    v7aVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = v7aVar.h;
                veb vebVar2 = (veb) v7aVar.n;
                arrayList2.clear();
                v7aVar.b = null;
                v7aVar.c = false;
                vebVar2.b.setAllowDrawCursor(true);
                jeb jebVar2 = vebVar2.h;
                if (jebVar2 != null) {
                    jebVar2.run();
                }
                if (vebVar2.M) {
                    vebVar2.fullScroll(nr7.N1);
                    vebVar2.M = false;
                    break;
                }
                break;
        }
    }
}
