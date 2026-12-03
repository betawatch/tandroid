// default package

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv7 implements qic {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ b61 b;
    public final /* synthetic */ b61 c;
    public final /* synthetic */ TLRPC.TL_messages_requestUrlAuth d;
    public final /* synthetic */ ly0 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ TLRPC.UrlAuthResult h;
    public final /* synthetic */ String[] i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ pw0 k;
    public final /* synthetic */ String l;
    public final /* synthetic */ stb m;

    public /* synthetic */ pv7(int[] iArr, b61 b61Var, b61 b61Var2, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, ly0 ly0Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, pw0 pw0Var, String str2, stb stbVar) {
        this.a = iArr;
        this.b = b61Var;
        this.c = b61Var2;
        this.d = tL_messages_requestUrlAuth;
        this.e = ly0Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = pw0Var;
        this.l = str2;
        this.m = stbVar;
    }

    @Override // qic
    public final void a(Object obj) {
        int[] iArr = this.a;
        b61 b61Var = this.b;
        b61 b61Var2 = this.c;
        final TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = this.d;
        final ly0 ly0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final pw0 pw0Var = this.k;
        final String str2 = this.l;
        final stb stbVar = this.m;
        final Integer num = (Integer) obj;
        byte b = 0;
        if (iArr[0] == num.intValue() || b61Var.R || b61Var2.R) {
            return;
        }
        final qd qdVar = new qd(3, null, a.b);
        qdVar.q(200L);
        ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tL_messages_requestUrlAuth, new qc(b), new jic() { // from class: lv7
            @Override // jic
            public final void a(Object obj2, Object obj3) {
                TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                qd.this.dismiss();
                ly0 ly0Var2 = ly0Var;
                if (urlAuthResult2 != null) {
                    ly0Var2.dismiss();
                    sv7.b(z, num.intValue(), tL_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, pw0Var);
                } else if (tL_error != null) {
                    if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        op8.u(ly0Var2.E, ly0Var2.H0, tL_error, false);
                        return;
                    }
                    ly0Var2.dismiss();
                    c41 a = sv7.a();
                    String M0 = qf6.M0(2131753113, null);
                    String str3 = str2;
                    a.I(R.raw.error, M0, TextUtils.isEmpty(str3) ? qf6.M0(2131753114, null) : pl.N2(wtb.v0(wtb.xj, stbVar), qf6.a0(null, null, 2131753115, str3))).j();
                }
            }
        });
    }
}
