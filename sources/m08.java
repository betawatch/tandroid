// default package

import android.text.TextUtils;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class m08 implements Runnable {
    public final /* synthetic */ ule H;
    public final /* synthetic */ boolean I;
    public final /* synthetic */ String J;
    public final /* synthetic */ hx0 K;
    public final /* synthetic */ w61 a;
    public final /* synthetic */ w61 b;
    public final /* synthetic */ j2d c;
    public final /* synthetic */ rbc[] d;
    public final /* synthetic */ e5e e;
    public final /* synthetic */ String[] f;
    public final /* synthetic */ tie h;
    public final /* synthetic */ boolean[] n;
    public final /* synthetic */ boolean[] r;
    public final /* synthetic */ int[] s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ dz0 x;
    public final /* synthetic */ String y;

    public /* synthetic */ m08(w61 w61Var, w61 w61Var2, j2d j2dVar, rbc[] rbcVarArr, e5e e5eVar, String[] strArr, tie tieVar, boolean[] zArr, boolean[] zArr2, int[] iArr, boolean[] zArr3, dz0 dz0Var, String str, ule uleVar, boolean z, String str2, hx0 hx0Var) {
        this.a = w61Var;
        this.b = w61Var2;
        this.c = j2dVar;
        this.d = rbcVarArr;
        this.e = e5eVar;
        this.f = strArr;
        this.h = tieVar;
        this.n = zArr;
        this.r = zArr2;
        this.s = iArr;
        this.w = zArr3;
        this.x = dz0Var;
        this.y = str;
        this.H = uleVar;
        this.I = z;
        this.J = str2;
        this.K = hx0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final w61 w61Var = this.a;
        if (w61Var.U || this.b.U) {
            return;
        }
        final j2d j2dVar = this.c;
        boolean z = j2dVar.request_wallet;
        rbc[] rbcVarArr = this.d;
        byte b = 0;
        if (z && rbcVarArr[0] == null) {
            return;
        }
        w61Var.setLoading(true);
        final hyd hydVar = new hyd();
        final e5e e5eVar = this.e;
        if (TLObject.hasFlag(e5eVar.flags, 2)) {
            hydVar.flags |= 2;
            hydVar.peer = e5eVar.peer;
            hydVar.msg_id = e5eVar.msg_id;
            hydVar.button_id = e5eVar.button_id;
        }
        if (TLObject.hasFlag(e5eVar.flags, 4)) {
            hydVar.flags |= 4;
            hydVar.url = e5eVar.url;
        }
        String str = this.f[0];
        if (str != null) {
            hydVar.match_code = str;
        }
        tie tieVar = this.h;
        hydVar.write_allowed = tieVar != null && tieVar.e.h;
        hydVar.share_phone_number = this.n[0];
        rbc rbcVar = rbcVarArr[0];
        hydVar.tonconnect_session = rbcVar;
        rbcVarArr[0] = null;
        if (this.r[0]) {
            if (rbcVar != null) {
                Arrays.fill(rbcVar.challenge_answer, (byte) 0);
                return;
            }
            return;
        }
        final int[] iArr = this.s;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(iArr[0]);
        lc lcVar = new lc(b);
        final boolean[] zArr = this.w;
        final dz0 dz0Var = this.x;
        final String str2 = this.y;
        final ule uleVar = this.H;
        final boolean z2 = this.I;
        final String str3 = this.J;
        final hx0 hx0Var = this.K;
        connectionsManager.sendRequestTyped(hydVar, lcVar, new nbf() { // from class: j08
            @Override // nbf
            public final void a(Object obj, Object obj2) {
                g2d g2dVar = (g2d) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                w61.this.setLoading(false);
                hyd hydVar2 = hydVar;
                rbc rbcVar2 = hydVar2.tonconnect_session;
                if (rbcVar2 != null) {
                    Arrays.fill(rbcVar2.challenge_answer, (byte) 0);
                }
                zArr[0] = true;
                dz0Var.dismiss();
                if (tL_error == null) {
                    n08.b(z2, iArr[0], e5eVar, g2dVar, str3, j2dVar, null, hydVar2.share_phone_number, hx0Var);
                    return;
                }
                if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    n08.a().g0(tL_error, false);
                    return;
                }
                v41 a = n08.a();
                String M0 = fj6.M0(2131753083, null);
                String str4 = str2;
                a.I(R.raw.error, M0, TextUtils.isEmpty(str4) ? fj6.M0(2131753084, null) : nm.Q2(yle.u0(yle.pj, uleVar), fj6.a0(null, null, 2131753085, str4))).j();
            }
        });
    }
}
