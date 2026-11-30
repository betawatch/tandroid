// default package

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ms7 implements gfc {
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
    public final /* synthetic */ kqb m;

    public /* synthetic */ ms7(int[] iArr, d51 d51Var, d51 d51Var2, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, nx0 nx0Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, rv0 rv0Var, String str2, kqb kqbVar) {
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
        this.m = kqbVar;
    }

    @Override // gfc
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
        final kqb kqbVar = this.m;
        final Integer num = (Integer) obj;
        if (iArr[0] == num.intValue() || d51Var.R || d51Var2.R) {
            return;
        }
        final hd hdVar = new hd(3, null, a.b);
        hdVar.q(200L);
        ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tL_messages_requestUrlAuth, new hc((byte) 0), new zec() { // from class: is7
            @Override // zec
            public final void a(Object obj2, Object obj3) {
                TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                hd.this.dismiss();
                nx0 nx0Var2 = nx0Var;
                if (urlAuthResult2 != null) {
                    nx0Var2.dismiss();
                    ps7.b(z, num.intValue(), tL_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, rv0Var);
                } else if (tL_error != null) {
                    if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        km8.u(nx0Var2.F, nx0Var2.J0, tL_error, false);
                        return;
                    }
                    nx0Var2.dismiss();
                    e31 a = ps7.a();
                    String M0 = sc6.M0(2131753113, null);
                    String str3 = str2;
                    a.I(R.raw.error, M0, TextUtils.isEmpty(str3) ? sc6.M0(2131753114, null) : gl.M2(pqb.v0(pqb.xj, kqbVar), sc6.a0(null, null, 2131753115, str3))).j();
                }
            }
        });
    }
}
