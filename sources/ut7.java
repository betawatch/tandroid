// default package

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ut7 implements ngc {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ d51 b;
    public final /* synthetic */ d51 c;
    public final /* synthetic */ TLRPC.TL_messages_requestUrlAuth d;
    public final /* synthetic */ nx0 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ TLRPC.UrlAuthResult h;
    public final /* synthetic */ String[] i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ rv0 k;
    public final /* synthetic */ String l;
    public final /* synthetic */ trb m;

    public /* synthetic */ ut7(int[] iArr, d51 d51Var, d51 d51Var2, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, nx0 nx0Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, rv0 rv0Var, String str2, trb trbVar) {
        this.a = iArr;
        this.b = d51Var;
        this.c = d51Var2;
        this.d = tL_messages_requestUrlAuth;
        this.e = nx0Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = rv0Var;
        this.l = str2;
        this.m = trbVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        int[] iArr = this.a;
        d51 d51Var = this.b;
        d51 d51Var2 = this.c;
        final TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = this.d;
        final nx0 nx0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final rv0 rv0Var = this.k;
        final String str2 = this.l;
        final trb trbVar = this.m;
        final Integer num = (Integer) obj;
        byte b = 0;
        if (iArr[0] == num.intValue() || d51Var.R || d51Var2.R) {
            return;
        }
        final id idVar = new id(3, null, a.b);
        idVar.q(200L);
        ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tL_messages_requestUrlAuth, new ic(b), new ggc() { // from class: qt7
            @Override // ggc
            public final void a(Object obj2, Object obj3) {
                TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                id.this.dismiss();
                nx0 nx0Var2 = nx0Var;
                if (urlAuthResult2 != null) {
                    nx0Var2.dismiss();
                    xt7.b(z, num.intValue(), tL_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, rv0Var);
                } else if (tL_error != null) {
                    if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        tn8.u(nx0Var2.F, nx0Var2.J0, tL_error, false);
                        return;
                    }
                    nx0Var2.dismiss();
                    e31 a = xt7.a();
                    String M0 = xd6.M0(2131753113, null);
                    String str3 = str2;
                    a.I(R.raw.error, M0, TextUtils.isEmpty(str3) ? xd6.M0(2131753114, null) : hl.M2(xrb.v0(xrb.xj, trbVar), xd6.a0(null, null, 2131753115, str3))).j();
                }
            }
        });
    }
}
