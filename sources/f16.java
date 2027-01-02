// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class f16 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ int c;
    public final /* synthetic */ y06 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ f16(LaunchActivity launchActivity, y06 y06Var, int i, wdd wddVar, nwd nwdVar, String str, String str2, String str3) {
        this.a = (byte) 0;
        this.b = launchActivity;
        this.d = y06Var;
        this.c = i;
        this.i = wddVar;
        this.e = nwdVar;
        this.f = str;
        this.g = str2;
        this.h = str3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.i;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                pm.h3(new rx1(this.b, this.d, tLObject, this.c, (wdd) obj5, (nwd) obj4, (String) obj3, (String) obj2, (String) obj, (byte) 3));
                break;
            case 1:
                int[] iArr = (int[]) obj5;
                nwd nwdVar = (nwd) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                String str5 = LaunchActivity.I1;
                wdd wddVar = (wdd) tLObject;
                LaunchActivity launchActivity = this.b;
                y06 y06Var = this.d;
                if (wddVar == null) {
                    pm.h3(new vt5(launchActivity, y06Var, bvbVar, (byte) 6));
                    break;
                } else {
                    ywd ywdVar = new ywd();
                    int i = this.c;
                    iArr[0] = ConnectionsManager.getInstance(i).sendRequest(ywdVar, new f16(launchActivity, y06Var, i, wddVar, nwdVar, str2, str3, str4));
                    break;
                }
            default:
                String str6 = LaunchActivity.I1;
                pm.h3(new rx1(this.b, tLObject, (int[]) obj5, this.c, this.d, (Integer) obj4, (Integer) obj3, (Long) obj2, (Integer) obj, (byte) 2));
                break;
        }
    }

    public /* synthetic */ f16(LaunchActivity launchActivity, int[] iArr, int i, y06 y06Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.i = iArr;
        this.c = i;
        this.d = y06Var;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.h = obj4;
    }
}
