// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k2a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ l2a c;

    public /* synthetic */ k2a(l2a l2aVar, ArrayList arrayList, byte b) {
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
                l2aVar.h.clear();
                l2aVar.b = null;
                l2aVar.c = false;
                ((m2a) l2aVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    l2aVar.removeView((View) arrayList.get(i2));
                }
                l2aVar.h.clear();
                l2aVar.b = null;
                l2aVar.c = false;
                ((m2a) l2aVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
