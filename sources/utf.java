// default package

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class utf extends ox5 {
    public final /* synthetic */ w8d l1;
    public final /* synthetic */ jlb m1;
    public final /* synthetic */ String n1;
    public final /* synthetic */ r2c o1;
    public final /* synthetic */ boolean p1;
    public final /* synthetic */ boolean q1;
    public final /* synthetic */ Activity r1;
    public final /* synthetic */ e s1;
    public final /* synthetic */ l5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public utf(Context context, jlb jlbVar, w8d w8dVar, jlb jlbVar2, String str, r2c r2cVar, boolean z, boolean z2, Activity activity, e eVar, l5 l5Var) {
        super(context, jlbVar);
        this.l1 = w8dVar;
        this.m1 = jlbVar2;
        this.n1 = str;
        this.o1 = r2cVar;
        this.p1 = z;
        this.q1 = z2;
        this.r1 = activity;
        this.s1 = eVar;
        this.t1 = l5Var;
    }

    @Override // ox5
    public final void z0() {
        efi.b(this.l1, this.m1, this.n1, this.o1, true, this.p1, this.q1, false, this.r1, this.s1, this.t1, false, false, false);
    }
}
