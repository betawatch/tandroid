// default package

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv7 implements qic {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ a61 b;
    public final /* synthetic */ a61 c;
    public final /* synthetic */ TLRPC.TL_messages_requestUrlAuth d;
    public final /* synthetic */ ky0 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ TLRPC.UrlAuthResult h;
    public final /* synthetic */ String[] i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ ow0 k;
    public final /* synthetic */ String l;
    public final /* synthetic */ stb m;

    public /* synthetic */ pv7(int[] iArr, a61 a61Var, a61 a61Var2, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, ky0 ky0Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, ow0 ow0Var, String str2, stb stbVar) {
        this.a = iArr;
        this.b = a61Var;
        this.c = a61Var2;
        this.d = tL_messages_requestUrlAuth;
        this.e = ky0Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = ow0Var;
        this.l = str2;
        this.m = stbVar;
    }

    @Override // qic
    public final void a(Object obj) {
        int[] iArr = this.a;
        a61 a61Var = this.b;
        a61 a61Var2 = this.c;
        final TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = this.d;
        final ky0 ky0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final ow0 ow0Var = this.k;
        final String str2 = this.l;
        final stb stbVar = this.m;
        final Integer num = (Integer) obj;
        byte b = 0;
        if (iArr[0] == num.intValue() || a61Var.R || a61Var2.R) {
            return;
        }
        final pd pdVar = new pd(3, null, a.b);
        pdVar.q(200L);
        ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tL_messages_requestUrlAuth, new pc(b), new jic() { // from class: lv7
            @Override // jic
            public final void a(Object obj2, Object obj3) {
                TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                pd.this.dismiss();
                ky0 ky0Var2 = ky0Var;
                if (urlAuthResult2 != null) {
                    ky0Var2.dismiss();
                    sv7.b(z, num.intValue(), tL_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, ow0Var);
                } else if (tL_error != null) {
                    if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        op8.u(ky0Var2.E, ky0Var2.H0, tL_error, false);
                        return;
                    }
                    ky0Var2.dismiss();
                    b41 a = sv7.a();
                    String M0 = pf6.M0(2131753113, null);
                    String str3 = str2;
                    a.I(R.raw.error, M0, TextUtils.isEmpty(str3) ? pf6.M0(2131753114, null) : ol.M2(xtb.v0(xtb.xj, stbVar), pf6.a0(null, null, 2131753115, str3))).j();
                }
            }
        });
    }
}
