// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getAuthorizationForm;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ int c;
    public final /* synthetic */ mc6 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ cd6(LaunchActivity launchActivity, mc6 mc6Var, int i, TL_account.authorizationForm authorizationform, TLMethod_account_getAuthorizationForm tLMethod_account_getAuthorizationForm, String str, String str2, String str3) {
        this.a = (byte) 0;
        this.b = launchActivity;
        this.d = mc6Var;
        this.c = i;
        this.i = authorizationform;
        this.e = tLMethod_account_getAuthorizationForm;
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
                cn.g3(new e12(this.b, this.d, tLObject, this.c, (TL_account.authorizationForm) obj5, (TLMethod_account_getAuthorizationForm) obj4, (String) obj3, (String) obj2, (String) obj, (byte) 2));
                break;
            case 1:
                int[] iArr = (int[]) obj5;
                TLMethod_account_getAuthorizationForm tLMethod_account_getAuthorizationForm = (TLMethod_account_getAuthorizationForm) obj4;
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                String str5 = LaunchActivity.I1;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) tLObject;
                LaunchActivity launchActivity = this.b;
                mc6 mc6Var = this.d;
                if (authorizationform == null) {
                    cn.g3(new h56((Object) launchActivity, (Object) mc6Var, (Object) tL_error, (byte) 9));
                    break;
                } else {
                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                    int i = this.c;
                    iArr[0] = ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new cd6(launchActivity, mc6Var, i, authorizationform, tLMethod_account_getAuthorizationForm, str2, str3, str4));
                    break;
                }
            default:
                String str6 = LaunchActivity.I1;
                cn.g3(new e12(this.b, tLObject, (int[]) obj5, this.c, this.d, (Integer) obj4, (Integer) obj3, (Long) obj2, (Integer) obj, (byte) 3));
                break;
        }
    }

    public /* synthetic */ cd6(LaunchActivity launchActivity, int[] iArr, int i, mc6 mc6Var, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.i = iArr;
        this.c = i;
        this.d = mc6Var;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.h = obj4;
    }
}
