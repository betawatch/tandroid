// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class khb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ daa c;

    public /* synthetic */ khb(daa daaVar, ArrayList arrayList, byte b) {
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
                lhb lhbVar = (lhb) daaVar.n;
                daaVar.h.clear();
                daaVar.b = null;
                daaVar.c = false;
                lhbVar.b.setAllowDrawCursor(true);
                ahb ahbVar = lhbVar.h;
                if (ahbVar != null) {
                    ahbVar.run();
                }
                if (lhbVar.M) {
                    lhbVar.fullScroll(yt7.N1);
                    lhbVar.M = false;
                    break;
                }
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    daaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = daaVar.h;
                lhb lhbVar2 = (lhb) daaVar.n;
                arrayList2.clear();
                daaVar.b = null;
                daaVar.c = false;
                lhbVar2.b.setAllowDrawCursor(true);
                ahb ahbVar2 = lhbVar2.h;
                if (ahbVar2 != null) {
                    ahbVar2.run();
                }
                if (lhbVar2.M) {
                    lhbVar2.fullScroll(yt7.N1);
                    lhbVar2.M = false;
                    break;
                }
                break;
        }
    }
}
