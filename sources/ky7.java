// default package

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ky7 implements glc {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ l61 b;
    public final /* synthetic */ l61 c;
    public final /* synthetic */ TLRPC.TL_messages_requestUrlAuth d;
    public final /* synthetic */ vy0 e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ String g;
    public final /* synthetic */ TLRPC.UrlAuthResult h;
    public final /* synthetic */ String[] i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ zw0 k;
    public final /* synthetic */ String l;
    public final /* synthetic */ iwb m;

    public /* synthetic */ ky7(int[] iArr, l61 l61Var, l61 l61Var2, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, vy0 vy0Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, zw0 zw0Var, String str2, iwb iwbVar) {
        this.a = iArr;
        this.b = l61Var;
        this.c = l61Var2;
        this.d = tL_messages_requestUrlAuth;
        this.e = vy0Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = zw0Var;
        this.l = str2;
        this.m = iwbVar;
    }

    @Override // glc
    public final void a(Object obj) {
        int[] iArr = this.a;
        l61 l61Var = this.b;
        l61 l61Var2 = this.c;
        final TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = this.d;
        final vy0 vy0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final zw0 zw0Var = this.k;
        final String str2 = this.l;
        final iwb iwbVar = this.m;
        final Integer num = (Integer) obj;
        byte b = 0;
        if (iArr[0] == num.intValue() || l61Var.R || l61Var2.R) {
            return;
        }
        final de deVar = new de(3, null, a.b);
        deVar.r(200L);
        ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tL_messages_requestUrlAuth, new tc(b), new zkc() { // from class: hy7
            @Override // zkc
            public final void a(Object obj2, Object obj3) {
                TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                de.this.dismiss();
                vy0 vy0Var2 = vy0Var;
                if (urlAuthResult2 != null) {
                    vy0Var2.dismiss();
                    ny7.b(z, num.intValue(), tL_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, zw0Var);
                } else if (tL_error != null) {
                    if (!"URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        js8.u(vy0Var2.E, vy0Var2.H0, tL_error, false);
                        return;
                    }
                    vy0Var2.dismiss();
                    m41 a = ny7.a();
                    String M0 = kh6.M0(2131753114, null);
                    String str3 = str2;
                    a.I(R.raw.error, M0, TextUtils.isEmpty(str3) ? kh6.M0(2131753115, null) : bm.O2(nwb.w0(nwb.vj, iwbVar), kh6.a0(null, null, 2131753116, str3))).j();
                }
            }
        });
    }
}
