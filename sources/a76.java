// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class a76 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ int c;
    public final /* synthetic */ m66 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ a76(LaunchActivity launchActivity, m66 m66Var, int i, r5d r5dVar, gnd gndVar, String str, String str2, String str3) {
        this.a = (byte) 0;
        this.b = launchActivity;
        this.d = m66Var;
        this.c = i;
        this.i = r5dVar;
        this.e = gndVar;
        this.f = str;
        this.g = str2;
        this.h = str3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.i;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                nm.h3(new fz1(this.b, this.d, tLObject, this.c, (r5d) obj5, (gnd) obj4, (String) obj3, (String) obj2, (String) obj, (byte) 2));
                break;
            case 1:
                int[] iArr = (int[]) obj5;
                gnd gndVar = (gnd) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                String str5 = LaunchActivity.I1;
                r5d r5dVar = (r5d) tLObject;
                LaunchActivity launchActivity = this.b;
                m66 m66Var = this.d;
                if (r5dVar == null) {
                    nm.h3(new hz5(launchActivity, m66Var, tL_error, (byte) 10));
                    break;
                } else {
                    rnd rndVar = new rnd();
                    int i = this.c;
                    iArr[0] = ConnectionsManager.getInstance(i).sendRequest(rndVar, new a76(launchActivity, m66Var, i, r5dVar, gndVar, str2, str3, str4));
                    break;
                }
            default:
                String str6 = LaunchActivity.I1;
                nm.h3(new fz1(this.b, tLObject, (int[]) obj5, this.c, this.d, (Integer) obj4, (Integer) obj3, (Long) obj2, (Integer) obj, (byte) 3));
                break;
        }
    }

    public /* synthetic */ a76(LaunchActivity launchActivity, int[] iArr, int i, m66 m66Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.i = iArr;
        this.c = i;
        this.d = m66Var;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.h = obj4;
    }
}
