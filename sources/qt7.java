// default package

import android.text.TextUtils;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qt7 implements Runnable {
    public final /* synthetic */ ave H;
    public final /* synthetic */ boolean I;
    public final /* synthetic */ String J;
    public final /* synthetic */ sw0 K;
    public final /* synthetic */ e61 a;
    public final /* synthetic */ e61 b;
    public final /* synthetic */ v8d c;
    public final /* synthetic */ f6c[] d;
    public final /* synthetic */ lee e;
    public final /* synthetic */ String[] f;
    public final /* synthetic */ ase h;
    public final /* synthetic */ boolean[] n;
    public final /* synthetic */ boolean[] r;
    public final /* synthetic */ int[] s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ ny0 x;
    public final /* synthetic */ String y;

    public /* synthetic */ qt7(e61 e61Var, e61 e61Var2, v8d v8dVar, f6c[] f6cVarArr, lee leeVar, String[] strArr, ase aseVar, boolean[] zArr, boolean[] zArr2, int[] iArr, boolean[] zArr3, ny0 ny0Var, String str, ave aveVar, boolean z, String str2, sw0 sw0Var) {
        this.a = e61Var;
        this.b = e61Var2;
        this.c = v8dVar;
        this.d = f6cVarArr;
        this.e = leeVar;
        this.f = strArr;
        this.h = aseVar;
        this.n = zArr;
        this.r = zArr2;
        this.s = iArr;
        this.w = zArr3;
        this.x = ny0Var;
        this.y = str;
        this.H = aveVar;
        this.I = z;
        this.J = str2;
        this.K = sw0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final e61 e61Var = this.a;
        if (e61Var.U || this.b.U) {
            return;
        }
        final v8d v8dVar = this.c;
        boolean z = v8dVar.request_wallet;
        f6c[] f6cVarArr = this.d;
        byte b = 0;
        if (z && f6cVarArr[0] == null) {
            return;
        }
        e61Var.setLoading(true);
        final n7e n7eVar = new n7e();
        final lee leeVar = this.e;
        if (TLObject.hasFlag(leeVar.flags, 2)) {
            n7eVar.flags |= 2;
            n7eVar.peer = leeVar.peer;
            n7eVar.msg_id = leeVar.msg_id;
            n7eVar.button_id = leeVar.button_id;
        }
        if (TLObject.hasFlag(leeVar.flags, 4)) {
            n7eVar.url = leeVar.url;
        }
        String str = this.f[0];
        if (str != null) {
            n7eVar.match_code = str;
        }
        ase aseVar = this.h;
        n7eVar.write_allowed = aseVar != null && aseVar.e.h;
        n7eVar.share_phone_number = this.n[0];
        f6c f6cVar = f6cVarArr[0];
        n7eVar.tonconnect_session = f6cVar;
        f6cVarArr[0] = null;
        if (this.r[0]) {
            if (f6cVar != null) {
                Arrays.fill(f6cVar.challenge_answer, (byte) 0);
                return;
            }
            return;
        }
        final int[] iArr = this.s;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(iArr[0]);
        mc mcVar = new mc(b);
        final boolean[] zArr = this.w;
        final ny0 ny0Var = this.x;
        final String str2 = this.y;
        final ave aveVar = this.H;
        final boolean z2 = this.I;
        final String str3 = this.J;
        final sw0 sw0Var = this.K;
        connectionsManager.sendRequestTyped(n7eVar, mcVar, new qjf() { // from class: nt7
            @Override // qjf
            public final void a(Object obj, Object obj2) {
                s8d s8dVar = (s8d) obj;
                bvb bvbVar = (bvb) obj2;
                e61.this.setLoading(false);
                n7e n7eVar2 = n7eVar;
                f6c f6cVar2 = n7eVar2.tonconnect_session;
                if (f6cVar2 != null) {
                    Arrays.fill(f6cVar2.challenge_answer, (byte) 0);
                }
                zArr[0] = true;
                ny0Var.dismiss();
                if (bvbVar == null) {
                    q5i.b(z2, iArr[0], leeVar, s8dVar, str3, v8dVar, null, n7eVar2.share_phone_number, sw0Var);
                    return;
                }
                if (!"URL_EXPIRED".equalsIgnoreCase(bvbVar.text)) {
                    q5i.a().f0(bvbVar, false);
                    return;
                }
                d41 a = q5i.a();
                String M0 = md6.M0(2131753083, null);
                String str4 = str2;
                a.I(R.raw.error, M0, TextUtils.isEmpty(str4) ? md6.M0(2131753084, null) : pm.Q2(eve.u0(eve.pj, aveVar), md6.a0(null, null, 2131753085, str4))).j();
            }
        });
    }
}
