// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class mla extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ nla c;

    public /* synthetic */ mla(nla nlaVar, ArrayList arrayList, byte b) {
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
                nlaVar.h.clear();
                nlaVar.b = null;
                nlaVar.c = false;
                ((ola) nlaVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    nlaVar.removeView((View) arrayList.get(i2));
                }
                nlaVar.h.clear();
                nlaVar.b = null;
                nlaVar.c = false;
                ((ola) nlaVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
