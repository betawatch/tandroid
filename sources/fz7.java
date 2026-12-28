// default package

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fz7 implements d8f {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ v61 b;
    public final /* synthetic */ v61 c;
    public final /* synthetic */ h2e d;
    public final /* synthetic */ dz0 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ mzc h;
    public final /* synthetic */ String[] i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ hx0 k;
    public final /* synthetic */ String l;
    public final /* synthetic */ wie m;

    public /* synthetic */ fz7(int[] iArr, v61 v61Var, v61 v61Var2, h2e h2eVar, dz0 dz0Var, boolean z, String str, mzc mzcVar, String[] strArr, boolean z2, hx0 hx0Var, String str2, wie wieVar) {
        this.a = iArr;
        this.b = v61Var;
        this.c = v61Var2;
        this.d = h2eVar;
        this.e = dz0Var;
        this.f = z;
        this.g = str;
        this.h = mzcVar;
        this.i = strArr;
        this.j = z2;
        this.k = hx0Var;
        this.l = str2;
        this.m = wieVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        int[] iArr = this.a;
        v61 v61Var = this.b;
        v61 v61Var2 = this.c;
        final h2e h2eVar = this.d;
        final dz0 dz0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final mzc mzcVar = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final hx0 hx0Var = this.k;
        final String str2 = this.l;
        final wie wieVar = this.m;
        final Integer num = (Integer) obj;
        byte b = 0;
        if (iArr[0] == num.intValue() || v61Var.U || v61Var2.U) {
            return;
        }
        final ze zeVar = new ze(3, null, a.b);
        zeVar.r(200L);
        ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(h2eVar, new lc(b), new w7f() { // from class: bz7
            @Override // w7f
            public final void a(Object obj2, Object obj3) {
                mzc mzcVar2 = (mzc) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                ze.this.dismiss();
                dz0 dz0Var2 = dz0Var;
                if (mzcVar2 != null) {
                    dz0Var2.dismiss();
                    hz7.b(z, num.intValue(), h2eVar, mzcVar2, str, mzcVar, strArr[0], z2, hx0Var);
                } else if (tL_error != null) {
                    if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        vs8.v(dz0Var2.H, dz0Var2.K0, tL_error, false);
                        return;
                    }
                    dz0Var2.dismiss();
                    u41 a = hz7.a();
                    String M0 = ki6.M0(2131753083, null);
                    String str3 = str2;
                    a.I(R.raw.error, M0, TextUtils.isEmpty(str3) ? ki6.M0(2131753084, null) : nm.Q2(aje.u0(aje.pj, wieVar), ki6.a0(null, null, 2131753085, str3))).j();
                }
            }
        });
    }
}
