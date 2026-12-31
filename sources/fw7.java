// default package

import android.text.TextUtils;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class fw7 implements Runnable {
    public final /* synthetic */ wue H;
    public final /* synthetic */ boolean I;
    public final /* synthetic */ String J;
    public final /* synthetic */ ww0 K;
    public final /* synthetic */ k61 a;
    public final /* synthetic */ k61 b;
    public final /* synthetic */ r8d c;
    public final /* synthetic */ v7c[] d;
    public final /* synthetic */ fee e;
    public final /* synthetic */ String[] f;
    public final /* synthetic */ vre h;
    public final /* synthetic */ boolean[] n;
    public final /* synthetic */ boolean[] r;
    public final /* synthetic */ int[] s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ sy0 x;
    public final /* synthetic */ String y;

    public /* synthetic */ fw7(k61 k61Var, k61 k61Var2, r8d r8dVar, v7c[] v7cVarArr, fee feeVar, String[] strArr, vre vreVar, boolean[] zArr, boolean[] zArr2, int[] iArr, boolean[] zArr3, sy0 sy0Var, String str, wue wueVar, boolean z, String str2, ww0 ww0Var) {
        this.a = k61Var;
        this.b = k61Var2;
        this.c = r8dVar;
        this.d = v7cVarArr;
        this.e = feeVar;
        this.f = strArr;
        this.h = vreVar;
        this.n = zArr;
        this.r = zArr2;
        this.s = iArr;
        this.w = zArr3;
        this.x = sy0Var;
        this.y = str;
        this.H = wueVar;
        this.I = z;
        this.J = str2;
        this.K = ww0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final k61 k61Var = this.a;
        if (k61Var.U || this.b.U) {
            return;
        }
        final r8d r8dVar = this.c;
        boolean z = r8dVar.request_wallet;
        v7c[] v7cVarArr = this.d;
        byte b = 0;
        if (z && v7cVarArr[0] == null) {
            return;
        }
        k61Var.setLoading(true);
        final i7e i7eVar = new i7e();
        final fee feeVar = this.e;
        if (TLObject.hasFlag(feeVar.flags, 2)) {
            i7eVar.flags |= 2;
            i7eVar.peer = feeVar.peer;
            i7eVar.msg_id = feeVar.msg_id;
            i7eVar.button_id = feeVar.button_id;
        }
        if (TLObject.hasFlag(feeVar.flags, 4)) {
            i7eVar.flags |= 4;
            i7eVar.url = feeVar.url;
        }
        String str = this.f[0];
        if (str != null) {
            i7eVar.match_code = str;
        }
        vre vreVar = this.h;
        i7eVar.write_allowed = vreVar != null && vreVar.e.h;
        i7eVar.share_phone_number = this.n[0];
        v7c v7cVar = v7cVarArr[0];
        i7eVar.tonconnect_session = v7cVar;
        v7cVarArr[0] = null;
        if (this.r[0]) {
            if (v7cVar != null) {
                Arrays.fill(v7cVar.challenge_answer, (byte) 0);
                return;
            }
            return;
        }
        final int[] iArr = this.s;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(iArr[0]);
        mc mcVar = new mc(b);
        final boolean[] zArr = this.w;
        final sy0 sy0Var = this.x;
        final String str2 = this.y;
        final wue wueVar = this.H;
        final boolean z2 = this.I;
        final String str3 = this.J;
        final ww0 ww0Var = this.K;
        connectionsManager.sendRequestTyped(i7eVar, mcVar, new rjf() { // from class: cw7
            @Override // rjf
            public final void a(Object obj, Object obj2) {
                o8d o8dVar = (o8d) obj;
                jxb jxbVar = (jxb) obj2;
                k61.this.setLoading(false);
                i7e i7eVar2 = i7eVar;
                v7c v7cVar2 = i7eVar2.tonconnect_session;
                if (v7cVar2 != null) {
                    Arrays.fill(v7cVar2.challenge_answer, (byte) 0);
                }
                zArr[0] = true;
                sy0Var.dismiss();
                if (jxbVar == null) {
                    gw7.b(z2, iArr[0], feeVar, o8dVar, str3, r8dVar, null, i7eVar2.share_phone_number, ww0Var);
                    return;
                }
                if (!"URL_EXPIRED".equalsIgnoreCase(jxbVar.text)) {
                    gw7.a().f0(jxbVar, false);
                    return;
                }
                j41 a = gw7.a();
                String M0 = rf6.M0(2131753083, null);
                String str4 = str2;
                a.I(R.raw.error, M0, TextUtils.isEmpty(str4) ? rf6.M0(2131753084, null) : pm.Q2(ave.u0(ave.pj, wueVar), rf6.a0(null, null, 2131753085, str4))).j();
            }
        });
    }
}
