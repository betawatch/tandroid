// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ez7 implements rjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ nxc c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ wue f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Runnable h;

    public /* synthetic */ ez7(long j, nxc nxcVar, Context context, int i, wue wueVar, String str, rua ruaVar) {
        this.b = j;
        this.c = nxcVar;
        this.d = context;
        this.e = i;
        this.f = wueVar;
        this.g = str;
        this.h = ruaVar;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Runnable runnable = this.h;
        switch (b) {
            case 0:
                rua ruaVar = (rua) runnable;
                t75 t75Var = (t75) obj;
                Boolean bool = (Boolean) obj2;
                rbd rbdVar = new rbd();
                xk xkVar = xk.b;
                nxc nxcVar = this.c;
                long j = roe.c(nxcVar, xkVar).b;
                if (j > 0) {
                    rbdVar.flags |= 1;
                    rbdVar.old_price = j;
                }
                long j2 = this.b;
                rbdVar.new_price = j2;
                t75Var.h = rbdVar;
                t75Var.i = nxcVar;
                Context context = this.d;
                int i = this.e;
                wue wueVar = this.f;
                ly7 ly7Var = new ly7(context, i, nxcVar, wueVar);
                String M0 = rf6.M0(2131750142, null);
                String n = mz7.n(j2);
                String str = this.g;
                ly7Var.c1(pm.X2(rf6.a0(null, null, 2131749517, str, n)), M0);
                String M02 = rf6.M0(2131749396, null);
                SpannableStringBuilder o = mz7.o(j2);
                mqe mqeVar = ly7Var.X1;
                mqeVar.g(M02, o, null, null);
                mz7.c(ly7Var, j2, mz7.h(nxcVar), wueVar);
                mqeVar.g(rf6.M0(2131749401, null), mz7.l(t75Var.b), null, null);
                ly7Var.Z0(rf6.M0(2131750142, null));
                ly7Var.o2 = 2131749476;
                ly7Var.a1(t75Var);
                ly7Var.Y0(new t00((Object) ruaVar, (Object) nxcVar, (Serializable) str, i, j2, (byte) 9), new qbf((Object) nxcVar, (Object) str, j2, (byte) 6), new zy7(context, i, wueVar, ly7Var, bool, (byte) 2));
                ly7Var.show();
                break;
            default:
                rua ruaVar2 = (rua) runnable;
                t75 t75Var2 = (t75) obj;
                Boolean bool2 = (Boolean) obj2;
                rbd rbdVar2 = new rbd();
                long j3 = this.b;
                rbdVar2.new_price = j3;
                t75Var2.h = rbdVar2;
                nxc nxcVar2 = this.c;
                t75Var2.i = nxcVar2;
                Context context2 = this.d;
                int i2 = this.e;
                wue wueVar2 = this.f;
                ly7 ly7Var2 = new ly7(context2, i2, nxcVar2, wueVar2);
                String M03 = rf6.M0(bool2.booleanValue() ? 2131749390 : 2131749377, null);
                int i3 = bool2.booleanValue() ? 2131749389 : 2131749391;
                String n2 = mz7.n(j3);
                String str2 = this.g;
                ly7Var2.c1(pm.X2(rf6.a0(null, null, i3, str2, n2)), M03);
                String M04 = rf6.M0(2131749396, null);
                SpannableStringBuilder o2 = mz7.o(j3);
                mqe mqeVar2 = ly7Var2.X1;
                mqeVar2.g(M04, o2, null, null);
                mz7.c(ly7Var2, j3, mz7.h(nxcVar2), wueVar2);
                mqeVar2.g(rf6.M0(2131749401, null), mz7.l(t75Var2.b), null, null);
                mz7.b(ly7Var2, nxcVar2);
                ly7Var2.b1(rf6.M0(bool2.booleanValue() ? 2131749385 : 2131749388, null));
                ly7Var2.Z0(rf6.M0(2131749392, null));
                ly7Var2.o2 = 2131749476;
                ly7Var2.a1(t75Var2);
                ly7Var2.Y0(new yi(ruaVar2, nxcVar2, bool2, str2, i2, j3, (byte) 4), new av6(nxcVar2, bool2, str2, (byte) 4), new zy7(context2, i2, wueVar2, ly7Var2, bool2, (byte) 3));
                ly7Var2.show();
                break;
        }
    }

    public /* synthetic */ ez7(nxc nxcVar, long j, Context context, int i, wue wueVar, String str, rua ruaVar) {
        this.c = nxcVar;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = wueVar;
        this.g = str;
        this.h = ruaVar;
    }
}
