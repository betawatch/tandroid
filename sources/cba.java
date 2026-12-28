// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cba extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ dba c;

    public /* synthetic */ cba(dba dbaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = dbaVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dba dbaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    dbaVar.removeView((View) arrayList.get(i));
                }
                dbaVar.getClass();
                dbaVar.h.clear();
                dbaVar.b = null;
                dbaVar.c = false;
                ((eba) dbaVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    dbaVar.removeView((View) arrayList.get(i2));
                }
                dbaVar.h.clear();
                dbaVar.b = null;
                dbaVar.c = false;
                ((eba) dbaVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
