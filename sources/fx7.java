// default package

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fx7 implements mkc {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ g61 b;
    public final /* synthetic */ g61 c;
    public final /* synthetic */ TLRPC.TL_messages_requestUrlAuth d;
    public final /* synthetic */ qy0 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ TLRPC.UrlAuthResult h;
    public final /* synthetic */ String[] i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ uw0 k;
    public final /* synthetic */ String l;
    public final /* synthetic */ nvb m;

    public /* synthetic */ fx7(int[] iArr, g61 g61Var, g61 g61Var2, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, qy0 qy0Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, uw0 uw0Var, String str2, nvb nvbVar) {
        this.a = iArr;
        this.b = g61Var;
        this.c = g61Var2;
        this.d = tL_messages_requestUrlAuth;
        this.e = qy0Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = uw0Var;
        this.l = str2;
        this.m = nvbVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        int[] iArr = this.a;
        g61 g61Var = this.b;
        g61 g61Var2 = this.c;
        final TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = this.d;
        final qy0 qy0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final uw0 uw0Var = this.k;
        final String str2 = this.l;
        final nvb nvbVar = this.m;
        final Integer num = (Integer) obj;
        byte b = 0;
        if (iArr[0] == num.intValue() || g61Var.R || g61Var2.R) {
            return;
        }
        final wd wdVar = new wd(3, null, a.b);
        wdVar.t(200L);
        ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tL_messages_requestUrlAuth, new sc(b), new fkc() { // from class: cx7
            @Override // fkc
            public final void a(Object obj2, Object obj3) {
                TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                wd.this.dismiss();
                qy0 qy0Var2 = qy0Var;
                if (urlAuthResult2 != null) {
                    qy0Var2.dismiss();
                    ix7.b(z, num.intValue(), tL_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, uw0Var);
                } else if (tL_error != null) {
                    if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        er8.u(qy0Var2.E, qy0Var2.H0, tL_error, false);
                        return;
                    }
                    qy0Var2.dismiss();
                    h41 a = ix7.a();
                    String M0 = fg6.M0(2131753114, null);
                    String str3 = str2;
                    a.I(R.raw.error, M0, TextUtils.isEmpty(str3) ? fg6.M0(2131753115, null) : ul.N2(svb.w0(svb.vj, nvbVar), fg6.a0(null, null, 2131753116, str3))).j();
                }
            }
        });
    }
}
