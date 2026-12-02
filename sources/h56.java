// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h56 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ h56(Object obj, Object obj2, Object obj3, int i, String str, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                zg7 zg7Var = (zg7) obj3;
                j11 j11Var = (j11) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.C1;
                TLRPC.User X1 = (l == null || l.longValue() <= 0 || l.longValue() == Long.MAX_VALUE) ? null : zg7Var.X1(l);
                int i = this.b;
                if (X1 != null && !mhc.D(X1)) {
                    launchActivity.X(i, X1, this.c, j11Var);
                    break;
                } else {
                    if (j11Var != null) {
                        j11Var.b();
                    }
                    if (X1 == null) {
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            utb.x(null, 2131747852, b41.b0(Q), null);
                            break;
                        }
                    } else {
                        launchActivity.m0(i, X1.id, null);
                        break;
                    }
                }
                break;
            default:
                Context context = (Context) obj3;
                stb stbVar = (stb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new ywa(context, stbVar, this.b, this.c, arrayList, false).show();
                    break;
                }
                break;
        }
    }
}
