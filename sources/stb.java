// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class stb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ nla c;

    public /* synthetic */ stb(nla nlaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = nlaVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nla nlaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    nlaVar.removeView((View) arrayList.get(i));
                }
                nlaVar.getClass();
                ttb ttbVar = (ttb) nlaVar.n;
                nlaVar.h.clear();
                nlaVar.b = null;
                nlaVar.c = false;
                ttbVar.b.setAllowDrawCursor(true);
                itb itbVar = ttbVar.h;
                if (itbVar != null) {
                    itbVar.run();
                }
                if (ttbVar.P) {
                    ttbVar.fullScroll(j38.N1);
                    ttbVar.P = false;
                    break;
                }
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    nlaVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = nlaVar.h;
                ttb ttbVar2 = (ttb) nlaVar.n;
                arrayList2.clear();
                nlaVar.b = null;
                nlaVar.c = false;
                ttbVar2.b.setAllowDrawCursor(true);
                itb itbVar2 = ttbVar2.h;
                if (itbVar2 != null) {
                    itbVar2.run();
                }
                if (ttbVar2.P) {
                    ttbVar2.fullScroll(j38.N1);
                    ttbVar2.P = false;
                    break;
                }
                break;
        }
    }
}
