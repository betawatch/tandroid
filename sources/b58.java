// default package

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b58 implements yvc {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ f71 b;
    public final /* synthetic */ f71 c;
    public final /* synthetic */ TLRPC.TL_messages_requestUrlAuth d;
    public final /* synthetic */ jz0 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ TLRPC.UrlAuthResult h;
    public final /* synthetic */ String[] i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ nx0 k;
    public final /* synthetic */ String l;
    public final /* synthetic */ f6c m;

    public /* synthetic */ b58(int[] iArr, f71 f71Var, f71 f71Var2, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, jz0 jz0Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, nx0 nx0Var, String str2, f6c f6cVar) {
        this.a = iArr;
        this.b = f71Var;
        this.c = f71Var2;
        this.d = tL_messages_requestUrlAuth;
        this.e = jz0Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = nx0Var;
        this.l = str2;
        this.m = f6cVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        int[] iArr = this.a;
        f71 f71Var = this.b;
        f71 f71Var2 = this.c;
        final TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = this.d;
        final jz0 jz0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final nx0 nx0Var = this.k;
        final String str2 = this.l;
        final f6c f6cVar = this.m;
        final Integer num = (Integer) obj;
        byte b = 0;
        if (iArr[0] == num.intValue() || f71Var.U || f71Var2.U) {
            return;
        }
        final ee eeVar = new ee(3, null, a.b);
        eeVar.r(200L);
        ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tL_messages_requestUrlAuth, new tc(b), new rvc() { // from class: y48
            @Override // rvc
            public final void a(Object obj2, Object obj3) {
                TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                ee.this.dismiss();
                jz0 jz0Var2 = jz0Var;
                if (urlAuthResult2 != null) {
                    jz0Var2.dismiss();
                    e58.b(z, num.intValue(), tL_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, nx0Var);
                } else if (tL_error != null) {
                    if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        wz8.v(jz0Var2.H, jz0Var2.K0, tL_error, false);
                        return;
                    }
                    jz0Var2.dismiss();
                    d51 a = e58.a();
                    String M0 = on6.M0(2131753115, null);
                    String str3 = str2;
                    a.I(R.raw.error, M0, TextUtils.isEmpty(str3) ? on6.M0(2131753116, null) : cm.O2(j6c.u0(j6c.pj, f6cVar), on6.a0(null, null, 2131753117, str3))).j();
                }
            }
        });
    }
}
