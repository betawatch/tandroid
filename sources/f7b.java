// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f7b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ l2a c;

    public /* synthetic */ f7b(l2a l2aVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = l2aVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l2a l2aVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    l2aVar.removeView((View) arrayList.get(i));
                }
                l2aVar.getClass();
                g7b g7bVar = (g7b) l2aVar.n;
                l2aVar.h.clear();
                l2aVar.b = null;
                l2aVar.c = false;
                g7bVar.b.setAllowDrawCursor(true);
                v6b v6bVar = g7bVar.h;
                if (v6bVar != null) {
                    v6bVar.run();
                }
                if (g7bVar.P) {
                    g7bVar.fullScroll(jq7.N1);
                    g7bVar.P = false;
                    break;
                }
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    l2aVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = l2aVar.h;
                g7b g7bVar2 = (g7b) l2aVar.n;
                arrayList2.clear();
                l2aVar.b = null;
                l2aVar.c = false;
                g7bVar2.b.setAllowDrawCursor(true);
                v6b v6bVar2 = g7bVar2.h;
                if (v6bVar2 != null) {
                    v6bVar2.run();
                }
                if (g7bVar2.P) {
                    g7bVar2.fullScroll(jq7.N1);
                    g7bVar2.P = false;
                    break;
                }
                break;
        }
    }
}
