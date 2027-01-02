// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class mw7 implements qjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ kxc c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ave f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Runnable h;

    public /* synthetic */ mw7(long j, kxc kxcVar, Context context, int i, ave aveVar, String str, opa opaVar) {
        this.b = j;
        this.c = kxcVar;
        this.d = context;
        this.e = i;
        this.f = aveVar;
        this.g = str;
        this.h = opaVar;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Runnable runnable = this.h;
        switch (b) {
            case 0:
                opa opaVar = (opa) runnable;
                x55 x55Var = (x55) obj;
                Boolean bool = (Boolean) obj2;
                vbd vbdVar = new vbd();
                xk xkVar = xk.b;
                kxc kxcVar = this.c;
                long j = vci.c(kxcVar, xkVar).b;
                if (j > 0) {
                    vbdVar.flags |= 1;
                    vbdVar.old_price = j;
                }
                long j2 = this.b;
                vbdVar.new_price = j2;
                x55Var.h = vbdVar;
                x55Var.i = kxcVar;
                Context context = this.d;
                int i = this.e;
                ave aveVar = this.f;
                vv7 vv7Var = new vv7(context, i, kxcVar, aveVar);
                String M0 = md6.M0(2131750142, null);
                String n = ww7.n(j2);
                String str = this.g;
                vv7Var.c1(pm.X2(md6.a0(null, null, 2131749517, str, n)), M0);
                String M02 = md6.M0(2131749396, null);
                SpannableStringBuilder o = ww7.o(j2);
                rqe rqeVar = vv7Var.X1;
                rqeVar.g(M02, o, null, null);
                ww7.c(vv7Var, j2, ww7.h(kxcVar), aveVar);
                rqeVar.g(md6.M0(2131749401, null), ww7.l(x55Var.b), null, null);
                vv7Var.Z0(md6.M0(2131750142, null));
                vv7Var.o2 = 2131749476;
                vv7Var.a1(x55Var);
                vv7Var.Y0(new s00((Object) opaVar, (Object) kxcVar, (Serializable) str, i, j2, (byte) 9), new rbf((Object) kxcVar, (Object) str, j2, (byte) 6), new ow7(context, i, aveVar, vv7Var, bool, (byte) 2));
                vv7Var.show();
                break;
            default:
                opa opaVar2 = (opa) runnable;
                x55 x55Var2 = (x55) obj;
                Boolean bool2 = (Boolean) obj2;
                vbd vbdVar2 = new vbd();
                long j3 = this.b;
                vbdVar2.new_price = j3;
                x55Var2.h = vbdVar2;
                kxc kxcVar2 = this.c;
                x55Var2.i = kxcVar2;
                Context context2 = this.d;
                int i2 = this.e;
                ave aveVar2 = this.f;
                vv7 vv7Var2 = new vv7(context2, i2, kxcVar2, aveVar2);
                String M03 = md6.M0(bool2.booleanValue() ? 2131749390 : 2131749377, null);
                int i3 = bool2.booleanValue() ? 2131749389 : 2131749391;
                String n2 = ww7.n(j3);
                String str2 = this.g;
                vv7Var2.c1(pm.X2(md6.a0(null, null, i3, str2, n2)), M03);
                String M04 = md6.M0(2131749396, null);
                SpannableStringBuilder o2 = ww7.o(j3);
                rqe rqeVar2 = vv7Var2.X1;
                rqeVar2.g(M04, o2, null, null);
                ww7.c(vv7Var2, j3, ww7.h(kxcVar2), aveVar2);
                rqeVar2.g(md6.M0(2131749401, null), ww7.l(x55Var2.b), null, null);
                ww7.b(vv7Var2, kxcVar2);
                vv7Var2.b1(md6.M0(bool2.booleanValue() ? 2131749385 : 2131749388, null));
                vv7Var2.Z0(md6.M0(2131749392, null));
                vv7Var2.o2 = 2131749476;
                vv7Var2.a1(x55Var2);
                vv7Var2.Y0(new xi(opaVar2, kxcVar2, bool2, str2, i2, j3, (byte) 4), new rq6((byte) 4, kxcVar2, bool2, str2), new ow7(context2, i2, aveVar2, vv7Var2, bool2, (byte) 3));
                vv7Var2.show();
                break;
        }
    }

    public /* synthetic */ mw7(kxc kxcVar, long j, Context context, int i, ave aveVar, String str, opa opaVar) {
        this.c = kxcVar;
        this.b = j;
        this.d = context;
        this.e = i;
        this.f = aveVar;
        this.g = str;
        this.h = opaVar;
    }
}
