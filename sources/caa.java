// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class caa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ daa c;

    public /* synthetic */ caa(daa daaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = daaVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        daa daaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    daaVar.removeView((View) arrayList.get(i));
                }
                daaVar.getClass();
                daaVar.h.clear();
                daaVar.b = null;
                daaVar.c = false;
                ((eaa) daaVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    daaVar.removeView((View) arrayList.get(i2));
                }
                daaVar.h.clear();
                daaVar.b = null;
                daaVar.c = false;
                ((eaa) daaVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
