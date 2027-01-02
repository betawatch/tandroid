// default package

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt7 implements xjf {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ e61 b;
    public final /* synthetic */ e61 c;
    public final /* synthetic */ lee d;
    public final /* synthetic */ ny0 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ s8d h;
    public final /* synthetic */ String[] i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ sw0 k;
    public final /* synthetic */ String l;
    public final /* synthetic */ ave m;

    public /* synthetic */ pt7(int[] iArr, e61 e61Var, e61 e61Var2, lee leeVar, ny0 ny0Var, boolean z, String str, s8d s8dVar, String[] strArr, boolean z2, sw0 sw0Var, String str2, ave aveVar) {
        this.a = iArr;
        this.b = e61Var;
        this.c = e61Var2;
        this.d = leeVar;
        this.e = ny0Var;
        this.f = z;
        this.g = str;
        this.h = s8dVar;
        this.i = strArr;
        this.j = z2;
        this.k = sw0Var;
        this.l = str2;
        this.m = aveVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        int[] iArr = this.a;
        e61 e61Var = this.b;
        e61 e61Var2 = this.c;
        final lee leeVar = this.d;
        final ny0 ny0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final s8d s8dVar = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final sw0 sw0Var = this.k;
        final String str2 = this.l;
        final ave aveVar = this.m;
        final Integer num = (Integer) obj;
        byte b = 0;
        if (iArr[0] == num.intValue() || e61Var.U || e61Var2.U) {
            return;
        }
        final bf bfVar = new bf(3, null, a.b);
        bfVar.r(200L);
        ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(leeVar, new mc(b), new qjf() { // from class: lt7
            @Override // qjf
            public final void a(Object obj2, Object obj3) {
                s8d s8dVar2 = (s8d) obj2;
                bvb bvbVar = (bvb) obj3;
                bf.this.dismiss();
                ny0 ny0Var2 = ny0Var;
                if (s8dVar2 != null) {
                    ny0Var2.dismiss();
                    q5i.b(z, num.intValue(), leeVar, s8dVar2, str, s8dVar, strArr[0], z2, sw0Var);
                } else if (bvbVar != null) {
                    if (!"URL_EXPIRED".equalsIgnoreCase(bvbVar.text)) {
                        qm8.v(ny0Var2.H, ny0Var2.K0, bvbVar, false);
                        return;
                    }
                    ny0Var2.dismiss();
                    d41 a = q5i.a();
                    String M0 = md6.M0(2131753083, null);
                    String str3 = str2;
                    a.I(R.raw.error, M0, TextUtils.isEmpty(str3) ? md6.M0(2131753084, null) : pm.Q2(eve.u0(eve.pj, aveVar), md6.a0(null, null, 2131753085, str3))).j();
                }
            }
        });
    }
}
