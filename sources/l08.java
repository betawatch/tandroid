// default package

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class l08 implements ubf {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ w61 b;
    public final /* synthetic */ w61 c;
    public final /* synthetic */ e5e d;
    public final /* synthetic */ dz0 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ g2d h;
    public final /* synthetic */ String[] i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ hx0 k;
    public final /* synthetic */ String l;
    public final /* synthetic */ ule m;

    public /* synthetic */ l08(int[] iArr, w61 w61Var, w61 w61Var2, e5e e5eVar, dz0 dz0Var, boolean z, String str, g2d g2dVar, String[] strArr, boolean z2, hx0 hx0Var, String str2, ule uleVar) {
        this.a = iArr;
        this.b = w61Var;
        this.c = w61Var2;
        this.d = e5eVar;
        this.e = dz0Var;
        this.f = z;
        this.g = str;
        this.h = g2dVar;
        this.i = strArr;
        this.j = z2;
        this.k = hx0Var;
        this.l = str2;
        this.m = uleVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        int[] iArr = this.a;
        w61 w61Var = this.b;
        w61 w61Var2 = this.c;
        final e5e e5eVar = this.d;
        final dz0 dz0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final g2d g2dVar = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final hx0 hx0Var = this.k;
        final String str2 = this.l;
        final ule uleVar = this.m;
        final Integer num = (Integer) obj;
        byte b = 0;
        if (iArr[0] == num.intValue() || w61Var.U || w61Var2.U) {
            return;
        }
        final ze zeVar = new ze(3, null, a.b);
        zeVar.r(200L);
        ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(e5eVar, new lc(b), new nbf() { // from class: h08
            @Override // nbf
            public final void a(Object obj2, Object obj3) {
                g2d g2dVar2 = (g2d) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                ze.this.dismiss();
                dz0 dz0Var2 = dz0Var;
                if (g2dVar2 != null) {
                    dz0Var2.dismiss();
                    n08.b(z, num.intValue(), e5eVar, g2dVar2, str, g2dVar, strArr[0], z2, hx0Var);
                } else if (tL_error != null) {
                    if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        nu8.v(dz0Var2.H, dz0Var2.K0, tL_error, false);
                        return;
                    }
                    dz0Var2.dismiss();
                    v41 a = n08.a();
                    String M0 = fj6.M0(2131753083, null);
                    String str3 = str2;
                    a.I(R.raw.error, M0, TextUtils.isEmpty(str3) ? fj6.M0(2131753084, null) : nm.Q2(yle.u0(yle.pj, uleVar), fj6.a0(null, null, 2131753085, str3))).j();
                }
            }
        });
    }
}
