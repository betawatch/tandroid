// default package

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class f85 implements qjf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ f85(int i, c cVar, zl7 zl7Var, r85 r85Var, String str, byte[] bArr, byte[] bArr2, ave aveVar) {
        this.c = i;
        this.d = cVar;
        this.e = r85Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                r85 r85Var = (r85) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                joe joeVar = (joe) obj;
                String str = (String) obj2;
                if (!r85Var.e || r85Var.d) {
                    if (joeVar != null) {
                        int i = this.c;
                        ConnectionsManager.getInstance(i).sendRequestTyped(joeVar, new mc((byte) 0), new pj4(i, cVar, this.b, bArr, bArr2, joeVar, r85Var));
                        break;
                    } else {
                        if (str == null) {
                            str = md6.M0(2131742247, null);
                        }
                        d41.d0(str);
                        r85Var.d = false;
                        if (!r85Var.f) {
                            r85Var.f = true;
                            r85Var.b.a();
                        }
                        if (!r85Var.e) {
                            r85Var.a.dismiss();
                            break;
                        }
                    }
                }
                break;
            case 1:
                rv7 rv7Var = (rv7) obj6;
                Context context = (Context) obj5;
                ave aveVar = (ave) obj4;
                d41 d41Var = (d41) obj3;
                k8d k8dVar = (k8d) obj;
                bvb bvbVar = (bvb) obj2;
                HashMap hashMap = ew7.c;
                String str2 = this.b;
                int i2 = this.c;
                if (k8dVar == null) {
                    hashMap.remove(str2);
                    ew7.c();
                    ww7.v(context, i2, aveVar, d41Var, bvbVar, null);
                    break;
                } else {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    ew7.c();
                    rd7.w1(i2).d4(k8dVar, false);
                    if (rv7Var != null) {
                        rv7Var.run();
                    }
                    w31 Q = ew7.h().Q(R.raw.contact_check, 36, md6.M0(2131749463, null));
                    Q.u = true;
                    Q.j();
                    break;
                }
            default:
                kxc kxcVar = (kxc) obj6;
                Context context2 = (Context) obj5;
                ave aveVar2 = (ave) obj4;
                opa opaVar = (opa) obj3;
                x55 x55Var = (x55) obj;
                Boolean bool = (Boolean) obj2;
                x55Var.h = new wbd();
                x55Var.i = kxcVar;
                int i3 = this.c;
                vv7 vv7Var = new vv7(context2, i3, kxcVar, aveVar2);
                String str3 = this.b;
                vv7Var.c1(md6.M0(bool.booleanValue() ? 2131749374 : 2131749375, null), md6.a0(null, null, 2131749752, str3));
                vv7Var.X1.g(md6.M0(2131749401, null), ww7.l(x55Var.b), null, null);
                vv7Var.Z0(md6.M0(2131750312, null));
                vv7Var.o2 = 2131749476;
                vv7Var.a1(x55Var);
                vv7Var.Y0(new g56(opaVar, kxcVar, str3, i3, (byte) 16), new m55(kxcVar, str3, (byte) 17), new ow7(context2, i3, aveVar2, vv7Var, bool, (byte) 1));
                vv7Var.show();
                break;
        }
    }

    public /* synthetic */ f85(kxc kxcVar, Context context, int i, ave aveVar, String str, opa opaVar) {
        this.d = kxcVar;
        this.e = context;
        this.c = i;
        this.f = aveVar;
        this.b = str;
        this.g = opaVar;
    }

    public /* synthetic */ f85(String str, int i, rv7 rv7Var, Context context, ave aveVar, d41 d41Var) {
        this.b = str;
        this.c = i;
        this.d = rv7Var;
        this.e = context;
        this.f = aveVar;
        this.g = d41Var;
    }
}
