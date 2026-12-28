// default package

import android.text.TextUtils;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz7 implements Runnable {
    public final /* synthetic */ wie H;
    public final /* synthetic */ boolean I;
    public final /* synthetic */ String J;
    public final /* synthetic */ hx0 K;
    public final /* synthetic */ v61 a;
    public final /* synthetic */ v61 b;
    public final /* synthetic */ pzc c;
    public final /* synthetic */ a9c[] d;
    public final /* synthetic */ h2e e;
    public final /* synthetic */ String[] f;
    public final /* synthetic */ xfe h;
    public final /* synthetic */ boolean[] n;
    public final /* synthetic */ boolean[] r;
    public final /* synthetic */ int[] s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ dz0 x;
    public final /* synthetic */ String y;

    public /* synthetic */ gz7(v61 v61Var, v61 v61Var2, pzc pzcVar, a9c[] a9cVarArr, h2e h2eVar, String[] strArr, xfe xfeVar, boolean[] zArr, boolean[] zArr2, int[] iArr, boolean[] zArr3, dz0 dz0Var, String str, wie wieVar, boolean z, String str2, hx0 hx0Var) {
        this.a = v61Var;
        this.b = v61Var2;
        this.c = pzcVar;
        this.d = a9cVarArr;
        this.e = h2eVar;
        this.f = strArr;
        this.h = xfeVar;
        this.n = zArr;
        this.r = zArr2;
        this.s = iArr;
        this.w = zArr3;
        this.x = dz0Var;
        this.y = str;
        this.H = wieVar;
        this.I = z;
        this.J = str2;
        this.K = hx0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final v61 v61Var = this.a;
        if (v61Var.U || this.b.U) {
            return;
        }
        final pzc pzcVar = this.c;
        boolean z = pzcVar.request_wallet;
        a9c[] a9cVarArr = this.d;
        byte b = 0;
        if (z && a9cVarArr[0] == null) {
            return;
        }
        v61Var.setLoading(true);
        final mvd mvdVar = new mvd();
        final h2e h2eVar = this.e;
        if (TLObject.hasFlag(h2eVar.flags, 2)) {
            mvdVar.flags |= 2;
            mvdVar.peer = h2eVar.peer;
            mvdVar.msg_id = h2eVar.msg_id;
            mvdVar.button_id = h2eVar.button_id;
        }
        if (TLObject.hasFlag(h2eVar.flags, 4)) {
            mvdVar.flags |= 4;
            mvdVar.url = h2eVar.url;
        }
        String str = this.f[0];
        if (str != null) {
            mvdVar.match_code = str;
        }
        xfe xfeVar = this.h;
        mvdVar.write_allowed = xfeVar != null && xfeVar.e.h;
        mvdVar.share_phone_number = this.n[0];
        a9c a9cVar = a9cVarArr[0];
        mvdVar.tonconnect_session = a9cVar;
        a9cVarArr[0] = null;
        if (this.r[0]) {
            if (a9cVar != null) {
                Arrays.fill(a9cVar.challenge_answer, (byte) 0);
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
        final wie wieVar = this.H;
        final boolean z2 = this.I;
        final String str3 = this.J;
        final hx0 hx0Var = this.K;
        connectionsManager.sendRequestTyped(mvdVar, lcVar, new w7f() { // from class: dz7
            @Override // w7f
            public final void a(Object obj, Object obj2) {
                mzc mzcVar = (mzc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                v61.this.setLoading(false);
                mvd mvdVar2 = mvdVar;
                a9c a9cVar2 = mvdVar2.tonconnect_session;
                if (a9cVar2 != null) {
                    Arrays.fill(a9cVar2.challenge_answer, (byte) 0);
                }
                zArr[0] = true;
                dz0Var.dismiss();
                if (tL_error == null) {
                    hz7.b(z2, iArr[0], h2eVar, mzcVar, str3, pzcVar, null, mvdVar2.share_phone_number, hx0Var);
                    return;
                }
                if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    hz7.a().g0(tL_error, false);
                    return;
                }
                u41 a = hz7.a();
                String M0 = ki6.M0(2131753083, null);
                String str4 = str2;
                a.I(R.raw.error, M0, TextUtils.isEmpty(str4) ? ki6.M0(2131753084, null) : nm.Q2(aje.u0(aje.pj, wieVar), ki6.a0(null, null, 2131753085, str4))).j();
            }
        });
    }
}
