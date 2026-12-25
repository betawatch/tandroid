// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lka extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ mka c;

    public /* synthetic */ lka(mka mkaVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = mkaVar;
        this.b = arrayList;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mka mkaVar = this.c;
        ArrayList arrayList = this.b;
        switch (b) {
            case 0:
                for (int i = 0; i < arrayList.size(); i++) {
                    mkaVar.removeView((View) arrayList.get(i));
                }
                mkaVar.getClass();
                mkaVar.h.clear();
                mkaVar.b = null;
                mkaVar.c = false;
                ((nka) mkaVar.n).b.setAllowDrawCursor(true);
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    mkaVar.removeView((View) arrayList.get(i2));
                }
                mkaVar.h.clear();
                mkaVar.b = null;
                mkaVar.c = false;
                ((nka) mkaVar.n).b.setAllowDrawCursor(true);
                break;
        }
    }
}
