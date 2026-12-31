// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class uy1 extends ei8 {
    public boolean a;
    public final /* synthetic */ ds6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ ux1 d;

    public uy1(ux1 ux1Var, ds6 ds6Var, File file) {
        this.d = ux1Var;
        this.b = ds6Var;
        this.c = file;
    }

    @Override // ei8, ki8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // ei8, ki8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        z77 threadMessage;
        String str;
        wu1 wu1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.j2;
        nu1 nu1Var = chatActivityEnterView.N3;
        if (nu1Var != null && (wu1Var = chatActivityEnterView.H3) != null && nu1Var.f) {
            wu1Var.Lc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        gba gbaVar = new gba();
        ds6 ds6Var = this.b;
        if (ds6Var.b || (str = ds6Var.h) == null) {
            String str2 = ds6Var.I;
            if (str2 != null) {
                gbaVar.c = str2;
            }
        } else {
            gbaVar.c = str;
        }
        gbaVar.e = ds6Var.c;
        gbaVar.p = ds6Var.d();
        gbaVar.o = ds6Var.b;
        gbaVar.q = ds6Var.i();
        gbaVar.z = ds6Var.m;
        gbaVar.A = ds6Var.P;
        CharSequence charSequence = ds6Var.a;
        gbaVar.d = charSequence != null ? charSequence.toString() : null;
        gbaVar.i = ds6Var.n;
        gbaVar.j = ds6Var.r;
        gbaVar.h = ds6Var.x;
        gbaVar.k = bmfVar;
        gbaVar.r = true;
        arrayList.add(gbaVar);
        ds6Var.e();
        this.a = true;
        boolean h = hba.h(gbaVar.d);
        l5 l5Var = chatActivityEnterView.V;
        ha7 ha7Var = null;
        long j = chatActivityEnterView.I3;
        z77 z77Var = chatActivityEnterView.L3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        nu1 nu1Var2 = chatActivityEnterView.N3;
        z77 z77Var2 = chatActivityEnterView.R2;
        wu1 wu1Var2 = chatActivityEnterView.H3;
        v8a h7 = wu1Var2 != null ? wu1Var2.h7() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        wu1 wu1Var3 = chatActivityEnterView.H3;
        if (wu1Var3 != null) {
            ha7Var = wu1Var3.D5;
        }
        hba.W(l5Var, arrayList, j, z77Var, threadMessage, null, nu1Var2, false, false, z77Var2, null, z, i2, i3, h, null, h7, 0L, false, 0L, sendMonoForumPeerId, ha7Var, null, false);
        vy1 vy1Var = chatActivityEnterView.R3;
        if (vy1Var != null) {
            vy1Var.K(null, true, i2, i3, 0L);
        }
    }

    @Override // ei8, ki8
    public final boolean h() {
        return false;
    }
}
