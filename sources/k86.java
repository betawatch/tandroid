// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k86 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ k86(int i, String str, TLRPC.User user, yoc yocVar, k28 k28Var) {
        this.a = (byte) 2;
        this.b = i;
        this.c = str;
        this.d = user;
        this.e = yocVar;
        this.f = k28Var;
    }

    @Override // cqc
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
                pk7 pk7Var = (pk7) obj3;
                r11 r11Var = (r11) obj2;
                Long l = (Long) obj;
                String str2 = LaunchActivity.G1;
                TLRPC.User Z1 = (l == null || l.longValue() <= 0 || l.longValue() == Long.MAX_VALUE) ? null : pk7Var.Z1(l);
                if (Z1 != null && !moc.D(Z1)) {
                    launchActivity.Y(i, Z1, str, r11Var);
                    break;
                } else {
                    if (r11Var != null) {
                        r11Var.b();
                    }
                    if (Z1 == null) {
                        e R = LaunchActivity.R();
                        if (R != null) {
                            m0c.x(null, 2131747731, j41.b0(R), null);
                            break;
                        }
                    } else {
                        launchActivity.n0(i, Z1.id, null);
                        break;
                    }
                }
                break;
            case 1:
                Context context = (Context) obj3;
                k0c k0cVar = (k0c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new u2b(context, k0cVar, this.b, this.c, arrayList, false).show();
                    break;
                }
                break;
            default:
                TLRPC.User user = (TLRPC.User) obj4;
                yoc yocVar = (yoc) obj3;
                k28 k28Var = (k28) obj2;
                String str3 = (String) obj;
                if (!"WALLET_SEND_UNCERTAIN".equals(str3)) {
                    fpc.a(i, str);
                    epc.j(k28Var.j(), str3);
                    break;
                } else {
                    fpc.h(i, str, user.id);
                    if (yocVar != null) {
                        yocVar.run();
                    }
                    epc.j(epc.k(), str3);
                    break;
                }
        }
    }

    public /* synthetic */ k86(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }
}
