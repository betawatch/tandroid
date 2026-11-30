// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class qdb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ s6a c;

    public /* synthetic */ qdb(s6a s6aVar, ArrayList arrayList, byte b) {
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
                rdb rdbVar = (rdb) s6aVar.n;
                s6aVar.h.clear();
                s6aVar.b = null;
                s6aVar.c = false;
                rdbVar.b.setAllowDrawCursor(true);
                gdb gdbVar = rdbVar.h;
                if (gdbVar != null) {
                    gdbVar.run();
                }
                if (rdbVar.M) {
                    rdbVar.fullScroll(lq7.N1);
                    rdbVar.M = false;
                    break;
                }
                break;
            default:
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    s6aVar.removeView((View) arrayList.get(i2));
                }
                ArrayList arrayList2 = s6aVar.h;
                rdb rdbVar2 = (rdb) s6aVar.n;
                arrayList2.clear();
                s6aVar.b = null;
                s6aVar.c = false;
                rdbVar2.b.setAllowDrawCursor(true);
                gdb gdbVar2 = rdbVar2.h;
                if (gdbVar2 != null) {
                    gdbVar2.run();
                }
                if (rdbVar2.M) {
                    rdbVar2.fullScroll(lq7.N1);
                    rdbVar2.M = false;
                    break;
                }
                break;
        }
    }
}
