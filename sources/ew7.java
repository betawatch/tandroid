// default package

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ew7 implements yjf {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ k61 b;
    public final /* synthetic */ k61 c;
    public final /* synthetic */ fee d;
    public final /* synthetic */ sy0 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ o8d h;
    public final /* synthetic */ String[] i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ ww0 k;
    public final /* synthetic */ String l;
    public final /* synthetic */ wue m;

    public /* synthetic */ ew7(int[] iArr, k61 k61Var, k61 k61Var2, fee feeVar, sy0 sy0Var, boolean z, String str, o8d o8dVar, String[] strArr, boolean z2, ww0 ww0Var, String str2, wue wueVar) {
        this.a = iArr;
        this.b = k61Var;
        this.c = k61Var2;
        this.d = feeVar;
        this.e = sy0Var;
        this.f = z;
        this.g = str;
        this.h = o8dVar;
        this.i = strArr;
        this.j = z2;
        this.k = ww0Var;
        this.l = str2;
        this.m = wueVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        int[] iArr = this.a;
        k61 k61Var = this.b;
        k61 k61Var2 = this.c;
        final fee feeVar = this.d;
        final sy0 sy0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final o8d o8dVar = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final ww0 ww0Var = this.k;
        final String str2 = this.l;
        final wue wueVar = this.m;
        final Integer num = (Integer) obj;
        byte b = 0;
        if (iArr[0] == num.intValue() || k61Var.U || k61Var2.U) {
            return;
        }
        final bf bfVar = new bf(3, null, a.b);
        bfVar.r(200L);
        ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(feeVar, new mc(b), new rjf() { // from class: aw7
            @Override // rjf
            public final void a(Object obj2, Object obj3) {
                o8d o8dVar2 = (o8d) obj2;
                jxb jxbVar = (jxb) obj3;
                bf.this.dismiss();
                sy0 sy0Var2 = sy0Var;
                if (o8dVar2 != null) {
                    sy0Var2.dismiss();
                    gw7.b(z, num.intValue(), feeVar, o8dVar2, str, o8dVar, strArr[0], z2, ww0Var);
                } else if (jxbVar != null) {
                    if (!"URL_EXPIRED".equalsIgnoreCase(jxbVar.text)) {
                        qp8.v(sy0Var2.H, sy0Var2.K0, jxbVar, false);
                        return;
                    }
                    sy0Var2.dismiss();
                    j41 a = gw7.a();
                    String M0 = rf6.M0(2131753083, null);
                    String str3 = str2;
                    a.I(R.raw.error, M0, TextUtils.isEmpty(str3) ? rf6.M0(2131753084, null) : pm.Q2(ave.u0(ave.pj, wueVar), rf6.a0(null, null, 2131753085, str3))).j();
                }
            }
        });
    }
}
