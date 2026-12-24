// default package

import android.text.TextUtils;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_messages_acceptUrlAuth;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r68 implements Runnable {
    public final /* synthetic */ h8c H;
    public final /* synthetic */ boolean I;
    public final /* synthetic */ String J;
    public final /* synthetic */ my0 K;
    public final /* synthetic */ f81 a;
    public final /* synthetic */ f81 b;
    public final /* synthetic */ TLRPC.TL_urlAuthResultRequest c;
    public final /* synthetic */ TL_wallet.inputTonConnectOauthSession[] d;
    public final /* synthetic */ TLMethod_messages_requestUrlAuth e;
    public final /* synthetic */ String[] f;
    public final /* synthetic */ g5c h;
    public final /* synthetic */ boolean[] n;
    public final /* synthetic */ boolean[] r;
    public final /* synthetic */ int[] s;
    public final /* synthetic */ boolean[] w;
    public final /* synthetic */ i01 x;
    public final /* synthetic */ String y;

    public /* synthetic */ r68(f81 f81Var, f81 f81Var2, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest, TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, String[] strArr, g5c g5cVar, boolean[] zArr, boolean[] zArr2, int[] iArr, boolean[] zArr3, i01 i01Var, String str, h8c h8cVar, boolean z, String str2, my0 my0Var) {
        this.a = f81Var;
        this.b = f81Var2;
        this.c = tL_urlAuthResultRequest;
        this.d = inputtonconnectoauthsessionArr;
        this.e = tLMethod_messages_requestUrlAuth;
        this.f = strArr;
        this.h = g5cVar;
        this.n = zArr;
        this.r = zArr2;
        this.s = iArr;
        this.w = zArr3;
        this.x = i01Var;
        this.y = str;
        this.H = h8cVar;
        this.I = z;
        this.J = str2;
        this.K = my0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final f81 f81Var = this.a;
        if (f81Var.U || this.b.U) {
            return;
        }
        final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = this.c;
        boolean z = tL_urlAuthResultRequest.request_wallet;
        TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = this.d;
        if (z && inputtonconnectoauthsessionArr[0] == null) {
            return;
        }
        f81Var.setLoading(true);
        final TLMethod_messages_acceptUrlAuth tLMethod_messages_acceptUrlAuth = new TLMethod_messages_acceptUrlAuth();
        final TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = this.e;
        if (TLObject.hasFlag(tLMethod_messages_requestUrlAuth.flags, 2)) {
            tLMethod_messages_acceptUrlAuth.flags |= 2;
            tLMethod_messages_acceptUrlAuth.peer = tLMethod_messages_requestUrlAuth.peer;
            tLMethod_messages_acceptUrlAuth.msg_id = tLMethod_messages_requestUrlAuth.msg_id;
            tLMethod_messages_acceptUrlAuth.button_id = tLMethod_messages_requestUrlAuth.button_id;
        }
        if (TLObject.hasFlag(tLMethod_messages_requestUrlAuth.flags, 4)) {
            tLMethod_messages_acceptUrlAuth.flags |= 4;
            tLMethod_messages_acceptUrlAuth.url = tLMethod_messages_requestUrlAuth.url;
        }
        String str = this.f[0];
        if (str != null) {
            tLMethod_messages_acceptUrlAuth.match_code = str;
        }
        g5c g5cVar = this.h;
        tLMethod_messages_acceptUrlAuth.write_allowed = g5cVar != null && g5cVar.e.h;
        tLMethod_messages_acceptUrlAuth.share_phone_number = this.n[0];
        TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = inputtonconnectoauthsessionArr[0];
        tLMethod_messages_acceptUrlAuth.tonconnect_session = inputtonconnectoauthsession;
        inputtonconnectoauthsessionArr[0] = null;
        if (this.r[0]) {
            if (inputtonconnectoauthsession != null) {
                Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                return;
            }
            return;
        }
        final int[] iArr = this.s;
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(iArr[0]);
        oc ocVar = new oc((byte) 0);
        final boolean[] zArr = this.w;
        final i01 i01Var = this.x;
        final String str2 = this.y;
        final h8c h8cVar = this.H;
        final boolean z2 = this.I;
        final String str3 = this.J;
        final my0 my0Var = this.K;
        connectionsManager.sendRequestTyped(tLMethod_messages_acceptUrlAuth, ocVar, new dyc() { // from class: o68
            @Override // dyc
            public final void a(Object obj, Object obj2) {
                TLRPC.UrlAuthResult urlAuthResult = (TLRPC.UrlAuthResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                f81.this.setLoading(false);
                TLMethod_messages_acceptUrlAuth tLMethod_messages_acceptUrlAuth2 = tLMethod_messages_acceptUrlAuth;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession2 = tLMethod_messages_acceptUrlAuth2.tonconnect_session;
                if (inputtonconnectoauthsession2 != null) {
                    Arrays.fill(inputtonconnectoauthsession2.challenge_answer, (byte) 0);
                }
                zArr[0] = true;
                i01Var.dismiss();
                if (tL_error == null) {
                    t68.b(z2, iArr[0], tLMethod_messages_requestUrlAuth, urlAuthResult, str3, tL_urlAuthResultRequest, null, tLMethod_messages_acceptUrlAuth2.share_phone_number, my0Var);
                    return;
                }
                if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                    t68.a().g0(tL_error, false);
                    return;
                }
                d61 a = t68.a();
                String M0 = xo6.M0(2131753083, null);
                String str4 = str2;
                a.I(R.raw.error, M0, TextUtils.isEmpty(str4) ? xo6.M0(2131753084, null) : cn.P2(l8c.u0(l8c.pj, h8cVar), xo6.a0(null, null, 2131753085, str4))).j();
            }
        });
    }
}
