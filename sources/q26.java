// default package

import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class q26 implements xu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ q26(FrameLayout frameLayout, boolean z, byte b) {
        this.a = b;
        this.b = frameLayout;
        this.c = z;
    }

    @Override // xu3
    public final void a(jxa jxaVar, boolean z, float f, float f2) {
        byte b = this.a;
        boolean z2 = this.c;
        FrameLayout frameLayout = this.b;
        switch (b) {
            case 0:
                i36 i36Var = (i36) frameLayout;
                k28 k28Var = i36Var.V0;
                if (jxaVar == i36Var.f1) {
                    i36Var.f1 = null;
                    if (!z2) {
                        k28Var.setVisibility(8);
                    }
                    k28Var.setMaskProvider(null);
                    break;
                }
                break;
            case 1:
                i36 i36Var2 = (i36) frameLayout;
                d36 d36Var = i36Var2.g1;
                if (jxaVar == i36Var2.m1) {
                    i36Var2.m1 = null;
                    if (!z2) {
                        d36Var.setVisibility(8);
                        pd8.e(i36Var2.p1).g();
                        d36Var.getAdapter().f();
                        break;
                    }
                }
                break;
            default:
                q67 q67Var = (q67) frameLayout;
                if (!z) {
                    q67Var.M = null;
                    q67Var.setVisibility(z2 ? 8 : 0);
                    if (q67Var.P && z2) {
                        q67Var.P = false;
                        q67Var.b.setLayoutManager(q67Var.getNeededLayoutManager());
                        q67Var.K = true;
                        q67Var.o(true);
                        break;
                    }
                }
                break;
        }
    }
}
