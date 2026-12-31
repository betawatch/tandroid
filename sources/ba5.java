// default package

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ba5 implements rjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ba5(int i, c cVar, no7 no7Var, na5 na5Var, String str, byte[] bArr, byte[] bArr2, wue wueVar) {
        this.c = i;
        this.d = cVar;
        this.e = na5Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                na5 na5Var = (na5) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                coe coeVar = (coe) obj;
                String str = (String) obj2;
                if (!na5Var.e || na5Var.d) {
                    if (coeVar != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(coeVar, new mc((byte) 0), new jl4(i, cVar, this.b, bArr, bArr2, coeVar, na5Var));
                        break;
                    } else {
                        if (str == null) {
                            str = rf6.M0(2131742309, null);
                        }
                        j41.d0(str);
                        na5Var.d = false;
                        if (!na5Var.f) {
                            na5Var.f = true;
                            na5Var.b.a();
                        }
                        if (!na5Var.e) {
                            na5Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                hy7 hy7Var = (hy7) obj6;
                Context context = (Context) obj5;
                wue wueVar = (wue) obj4;
                j41 j41Var = (j41) obj3;
                g8d g8dVar = (g8d) obj;
                jxb jxbVar = (jxb) obj2;
                HashMap hashMap = uy7.c;
                String str2 = this.b;
                int i2 = this.c;
                if (g8dVar == null) {
                    hashMap.remove(str2);
                    uy7.c();
                    mz7.v(context, i2, wueVar, j41Var, jxbVar, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    uy7.c();
                    gg7.w1(i2).d4(g8dVar, false);
                    if (hy7Var != null) {
                        hy7Var.run();
                    }
                    c41 Q = uy7.h().Q(R.raw.contact_check, 36, rf6.M0(2131749463, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                nxc nxcVar = (nxc) obj6;
                Context context2 = (Context) obj5;
                wue wueVar2 = (wue) obj4;
                rua ruaVar = (rua) obj3;
                t75 t75Var = (t75) obj;
                Boolean bool = (Boolean) obj2;
                t75Var.h = new sbd();
                t75Var.i = nxcVar;
                int i3 = this.c;
                ly7 ly7Var = new ly7(context2, i3, nxcVar, wueVar2);
                String str3 = this.b;
                ly7Var.c1(rf6.M0(bool.booleanValue() ? 2131749374 : 2131749375, null), rf6.a0(null, null, 2131749752, str3));
                ly7Var.X1.g(rf6.M0(2131749401, null), mz7.l(t75Var.b), null, null);
                ly7Var.Z0(rf6.M0(2131750312, null));
                ly7Var.o2 = 2131749476;
                ly7Var.a1(t75Var);
                ly7Var.Y0(new l76(ruaVar, nxcVar, str3, i3, (byte) 16), new i75(nxcVar, str3, (byte) 17), new zy7(context2, i3, wueVar2, ly7Var, bool, (byte) 1));
                ly7Var.show();
                break;
        }
    }

    public /* synthetic */ ba5(nxc nxcVar, Context context, int i, wue wueVar, String str, rua ruaVar) {
        this.d = nxcVar;
        this.e = context;
        this.c = i;
        this.f = wueVar;
        this.b = str;
        this.g = ruaVar;
    }

    public /* synthetic */ ba5(String str, int i, hy7 hy7Var, Context context, wue wueVar, j41 j41Var) {
        this.b = str;
        this.c = i;
        this.d = hy7Var;
        this.e = context;
        this.f = wueVar;
        this.g = j41Var;
    }
}
