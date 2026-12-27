// default package

import android.text.TextUtils;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m68 implements Runnable {
    public final /* synthetic */ krd H;
    public final /* synthetic */ boolean I;
    public final /* synthetic */ String J;
    public final /* synthetic */ hy0 K;
    public final /* synthetic */ z71 a;
    public final /* synthetic */ z71 b;
    public final /* synthetic */ TLRPC.TL_urlAuthResultRequest c;
    public final /* synthetic */ k5c[] d;
    public final /* synthetic */ jad e;
    public final /* synthetic */ String[] f;
    public final /* synthetic */ lod h;
    public final /* synthetic */ boolean[] n;
    public final /* synthetic */ boolean[] r;
    public final /* synthetic */ int[] s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ d01 x;
    public final /* synthetic */ String y;

    public /* synthetic */ m68(z71 z71Var, z71 z71Var2, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, k5c[] k5cVarArr, jad jadVar, String[] strArr, lod lodVar, boolean[] zArr, boolean[] zArr2, int[] iArr, boolean[] zArr3, d01 d01Var, String str, krd krdVar, boolean z, String str2, hy0 hy0Var) {
        this.a = z71Var;
        this.b = z71Var2;
        this.c = tL_urlAuthResultRequest;
        this.d = k5cVarArr;
        this.e = jadVar;
        this.f = strArr;
        this.h = lodVar;
        this.n = zArr;
        this.r = zArr2;
        this.s = iArr;
        this.w = zArr3;
        this.x = d01Var;
        this.y = str;
        this.H = krdVar;
        this.I = z;
        this.J = str2;
        this.K = hy0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final z71 z71Var = this.a;
        if (z71Var.U || this.b.U) {
            return;
        }
        final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = this.c;
        boolean z = tL_urlAuthResultRequest.request_wallet;
        k5c[] k5cVarArr = this.d;
        byte b = 0;
        if (z && k5cVarArr[0] == null) {
            return;
        }
        z71Var.setLoading(true);
        final k3d k3dVar = new k3d();
        final jad jadVar = this.e;
        if (TLObject.hasFlag(jadVar.flags, 2)) {
            k3dVar.flags |= 2;
            k3dVar.peer = jadVar.peer;
            k3dVar.msg_id = jadVar.msg_id;
            k3dVar.button_id = jadVar.button_id;
        }
        if (TLObject.hasFlag(jadVar.flags, 4)) {
            k3dVar.flags |= 4;
            k3dVar.url = jadVar.url;
        }
        String str = this.f[0];
        if (str != null) {
            k3dVar.match_code = str;
        }
        lod lodVar = this.h;
        k3dVar.write_allowed = lodVar != null && lodVar.e.h;
        k3dVar.share_phone_number = this.n[0];
        k5c k5cVar = k5cVarArr[0];
        k3dVar.tonconnect_session = k5cVar;
        k5cVarArr[0] = null;
        if (this.r[0]) {
            if (k5cVar != null) {
                Arrays.fill(k5cVar.challenge_answer, (byte) 0);
                return;
            }
            return;
        }
        final int[] iArr = this.s;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(iArr[0]);
        oc ocVar = new oc(b);
        final boolean[] zArr = this.w;
        final d01 d01Var = this.x;
        final String str2 = this.y;
        final krd krdVar = this.H;
        final boolean z2 = this.I;
        final String str3 = this.J;
        final hy0 hy0Var = this.K;
        connectionsManager.sendRequestTyped(k3dVar, ocVar, new jhe() { // from class: j68
            @Override // jhe
            public final void a(Object obj, Object obj2) {
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                z71.this.setLoading(false);
                k3d k3dVar2 = k3dVar;
                k5c k5cVar2 = k3dVar2.tonconnect_session;
                if (k5cVar2 != null) {
                    Arrays.fill(k5cVar2.challenge_answer, (byte) 0);
                }
                zArr[0] = true;
                d01Var.dismiss();
                if (tL_error == null) {
                    o68.b(z2, iArr[0], jadVar, urlAuthResult, str3, tL_urlAuthResultRequest, null, k3dVar2.share_phone_number, hy0Var);
                    return;
                }
                if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    o68.a().g0(tL_error, false);
                    return;
                }
                x51 a = o68.a();
                String M0 = qo6.M0(2131753083, null);
                String str4 = str2;
                a.I(R.raw.error, M0, TextUtils.isEmpty(str4) ? qo6.M0(2131753084, null) : an.Q2(ord.u0(ord.pj, krdVar), qo6.a0(null, null, 2131753085, str4))).j();
            }
        });
    }
}
