// default package

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class fv4 implements hv4 {
    public final /* synthetic */ WeakReference a;
    public final /* synthetic */ gv4 b;

    public fv4(WeakReference weakReference, gv4 gv4Var) {
        this.a = weakReference;
        this.b = gv4Var;
    }

    @Override // hv4
    public final void a(ev4 ev4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            iv4.a().c(this);
        } else {
            this.b.c(obj, ev4Var, iArr);
        }
    }
}
