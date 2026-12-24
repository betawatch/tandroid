// default package

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q68 implements kyc {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ f81 b;
    public final /* synthetic */ f81 c;
    public final /* synthetic */ TLMethod_messages_requestUrlAuth d;
    public final /* synthetic */ i01 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ TLRPC.UrlAuthResult h;
    public final /* synthetic */ String[] i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ my0 k;
    public final /* synthetic */ String l;
    public final /* synthetic */ h8c m;

    public /* synthetic */ q68(int[] iArr, f81 f81Var, f81 f81Var2, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, i01 i01Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, my0 my0Var, String str2, h8c h8cVar) {
        this.a = iArr;
        this.b = f81Var;
        this.c = f81Var2;
        this.d = tLMethod_messages_requestUrlAuth;
        this.e = i01Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = my0Var;
        this.l = str2;
        this.m = h8cVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        int[] iArr = this.a;
        f81 f81Var = this.b;
        f81 f81Var2 = this.c;
        final TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = this.d;
        final i01 i01Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final my0 my0Var = this.k;
        final String str2 = this.l;
        final h8c h8cVar = this.m;
        final Integer num = (Integer) obj;
        byte b = 0;
        if (iArr[0] == num.intValue() || f81Var.U || f81Var2.U) {
            return;
        }
        final ef efVar = new ef(3, null, a.b);
        efVar.r(200L);
        ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tLMethod_messages_requestUrlAuth, new oc(b), new dyc() { // from class: m68
            @Override // dyc
            public final void a(Object obj2, Object obj3) {
                TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                ef.this.dismiss();
                i01 i01Var2 = i01Var;
                if (urlAuthResult2 != null) {
                    i01Var2.dismiss();
                    t68.b(z, num.intValue(), tLMethod_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, my0Var);
                } else if (tL_error != null) {
                    if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        j19.v(i01Var2.H, i01Var2.K0, tL_error, false);
                        return;
                    }
                    i01Var2.dismiss();
                    d61 a = t68.a();
                    String M0 = xo6.M0(2131753083, null);
                    String str3 = str2;
                    a.I(R.raw.error, M0, TextUtils.isEmpty(str3) ? xo6.M0(2131753084, null) : cn.P2(l8c.u0(l8c.pj, h8cVar), xo6.a0(null, null, 2131753085, str3))).j();
                }
            }
        });
    }
}
