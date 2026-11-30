// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bu1 implements kgc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qfb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ nx0 d;

    public /* synthetic */ bu1(nx0 nx0Var, qfb qfbVar, View view, byte b) {
        this.a = b;
        this.d = nx0Var;
        this.b = qfbVar;
        this.c = view;
    }

    @Override // kgc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        jfb jfbVar = null;
        View view = this.c;
        qfb qfbVar = this.b;
        nx0 nx0Var = this.d;
        switch (b) {
            case 0:
                gu1 gu1Var = (gu1) nx0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    hl.d3(new lj1(gu1Var, l, (byte) 23));
                    gu1Var.dismiss();
                    qfbVar.Y(null);
                } else {
                    if ((view instanceof gia) && view.isAttachedToWindow()) {
                        jfbVar = lfb.b((gia) view);
                    }
                    qfbVar.Y(jfbVar);
                }
                hl.d3(runnable);
                break;
            default:
                sya syaVar = (sya) nx0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    hl.d3(new yaa(syaVar, l2, (byte) 17));
                    qfbVar.Y(null);
                    vwa vwaVar = syaVar.U2;
                    if (vwaVar != null) {
                        vwaVar.dismiss();
                        syaVar.U2 = null;
                    }
                } else {
                    if ((view instanceof gia) && view.isAttachedToWindow()) {
                        jfbVar = lfb.b((gia) view);
                    }
                    qfbVar.Y(jfbVar);
                }
                hl.d3(runnable2);
                break;
        }
    }
}
