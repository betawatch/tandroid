// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class me6 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ me6(int i, String str, TLRPC.User user, hxc hxcVar, x88 x88Var) {
        this.a = (byte) 2;
        this.b = i;
        this.c = str;
        this.d = user;
        this.e = hxcVar;
        this.f = x88Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        String str = this.c;
        int i = this.b;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                pq7 pq7Var = (pq7) obj3;
                l31 l31Var = (l31) obj2;
                Long l = (Long) obj;
                String str2 = LaunchActivity.J1;
                TLRPC.User a2 = (l == null || l.longValue() <= 0 || l.longValue() == Long.MAX_VALUE) ? null : pq7Var.a2(l);
                if (a2 != null && !uwc.D(a2)) {
                    launchActivity.Y(i, a2, str, l31Var);
                    break;
                } else {
                    if (l31Var != null) {
                        l31Var.b();
                    }
                    if (a2 == null) {
                        e R = LaunchActivity.R();
                        if (R != null) {
                            xyb.v(null, 2131747700, d61.b0(R), null);
                            break;
                        }
                    } else {
                        launchActivity.n0(i, a2.id, null);
                        break;
                    }
                }
                break;
            case 1:
                Context context = (Context) obj3;
                h8c h8cVar = (h8c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new pab(context, h8cVar, this.b, this.c, arrayList, false).show();
                    break;
                }
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj4;
                hxc hxcVar = (hxc) obj3;
                x88 x88Var = (x88) obj2;
                String str3 = (String) obj;
                if (!"WALLET_SEND_UNCERTAIN".equals(str3)) {
                    oxc.a(i, str);
                    nxc.j(x88Var.j(), str3);
                    break;
                } else {
                    oxc.h(i, str, user.id);
                    if (hxcVar != null) {
                        hxcVar.run();
                    }
                    nxc.j(nxc.k(), str3);
                    break;
                }
        }
    }

    public /* synthetic */ me6(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }
}
