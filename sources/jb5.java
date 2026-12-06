// default package

import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jb5 extends UndoView {
    public final /* synthetic */ td5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb5(td5 td5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = td5Var;
    }

    @Override // org.telegram.ui.Components.UndoView
    public final void k(long j, int i, Object obj, Object obj2, Runnable runnable, Runnable runnable2) {
        if (this.k0.p2 != null) {
            return;
        }
        super.k(j, i, obj, obj2, runnable, runnable2);
    }
}
