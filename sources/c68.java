// default package

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class c68 implements cxc {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ d81 b;
    public final /* synthetic */ d81 c;
    public final /* synthetic */ TLMethod_messages_requestUrlAuth d;
    public final /* synthetic */ h01 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ TLRPC.UrlAuthResult h;
    public final /* synthetic */ String[] i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ ly0 k;
    public final /* synthetic */ String l;
    public final /* synthetic */ z6c m;

    public /* synthetic */ c68(int[] iArr, d81 d81Var, d81 d81Var2, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, h01 h01Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, ly0 ly0Var, String str2, z6c z6cVar) {
        this.a = iArr;
        this.b = d81Var;
        this.c = d81Var2;
        this.d = tLMethod_messages_requestUrlAuth;
        this.e = h01Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = ly0Var;
        this.l = str2;
        this.m = z6cVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        int[] iArr = this.a;
        d81 d81Var = this.b;
        d81 d81Var2 = this.c;
        final TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = this.d;
        final h01 h01Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final ly0 ly0Var = this.k;
        final String str2 = this.l;
        final z6c z6cVar = this.m;
        final Integer num = (Integer) obj;
        byte b = 0;
        if (iArr[0] == num.intValue() || d81Var.U || d81Var2.U) {
            return;
        }
        final ef efVar = new ef(3, null, a.b);
        efVar.r(200L);
        ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tLMethod_messages_requestUrlAuth, new oc(b), new vwc() { // from class: y58
            @Override // vwc
            public final void a(Object obj2, Object obj3) {
                TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                ef.this.dismiss();
                h01 h01Var2 = h01Var;
                if (urlAuthResult2 != null) {
                    h01Var2.dismiss();
                    f68.b(z, num.intValue(), tLMethod_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, ly0Var);
                } else if (tL_error != null) {
                    if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        k09.v(h01Var2.H, h01Var2.K0, tL_error, false);
                        return;
                    }
                    h01Var2.dismiss();
                    b61 a = f68.a();
                    String M0 = uo6.M0(2131753083, null);
                    String str3 = str2;
                    a.I(R.raw.error, M0, TextUtils.isEmpty(str3) ? uo6.M0(2131753084, null) : cn.P2(d7c.u0(d7c.pj, z6cVar), uo6.a0(null, null, 2131753085, str3))).j();
                }
            }
        });
    }
}
