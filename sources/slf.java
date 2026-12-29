// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class slf extends b36 {
    public final /* synthetic */ k2d l1;
    public final /* synthetic */ bxb m1;
    public final /* synthetic */ String n1;
    public final /* synthetic */ g8c o1;
    public final /* synthetic */ boolean p1;
    public final /* synthetic */ boolean q1;
    public final /* synthetic */ Activity r1;
    public final /* synthetic */ e s1;
    public final /* synthetic */ j5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public slf(Context context, bxb bxbVar, k2d k2dVar, bxb bxbVar2, String str, g8c g8cVar, boolean z, boolean z2, Activity activity, e eVar, j5 j5Var) {
        super(context, bxbVar);
        this.l1 = k2dVar;
        this.m1 = bxbVar2;
        this.n1 = str;
        this.o1 = g8cVar;
        this.p1 = z;
        this.q1 = z2;
        this.r1 = activity;
        this.s1 = eVar;
        this.t1 = j5Var;
    }

    @Override // b36
    public final void z0() {
        ulf.b(this.l1, this.m1, this.n1, this.o1, true, this.p1, this.q1, false, this.r1, this.s1, this.t1, false, false, false);
    }
}
