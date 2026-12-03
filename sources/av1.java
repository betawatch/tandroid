// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class av1 implements nic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ ky0 d;

    public /* synthetic */ av1(ky0 ky0Var, ohb ohbVar, View view, byte b) {
        this.a = b;
        this.d = ky0Var;
        this.b = ohbVar;
        this.c = view;
    }

    @Override // nic
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        hhb hhbVar = null;
        View view = this.c;
        ohb ohbVar = this.b;
        ky0 ky0Var = this.d;
        switch (b) {
            case 0:
                fv1 fv1Var = (fv1) ky0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    ol.d3(new kk1(fv1Var, l, (byte) 23));
                    fv1Var.dismiss();
                    ohbVar.Y(null);
                } else {
                    if ((view instanceof cka) && view.isAttachedToWindow()) {
                        hhbVar = jhb.b((cka) view);
                    }
                    ohbVar.Y(hhbVar);
                }
                ol.d3(runnable);
                break;
            default:
                q0b q0bVar = (q0b) ky0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    ol.d3(new kca(q0bVar, l2, (byte) 18));
                    ohbVar.Y(null);
                    tya tyaVar = q0bVar.Q2;
                    if (tyaVar != null) {
                        tyaVar.dismiss();
                        q0bVar.Q2 = null;
                    }
                } else {
                    if ((view instanceof cka) && view.isAttachedToWindow()) {
                        hhbVar = jhb.b((cka) view);
                    }
                    ohbVar.Y(hhbVar);
                }
                ol.d3(runnable2);
                break;
        }
    }
}
