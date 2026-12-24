// default package

import android.view.KeyEvent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getAuthorizationForm;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fa1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ fa1(int i, TLRPC.InputGroupCall inputGroupCall, String[] strArr, FrameLayout frameLayout, ud6 ud6Var, ry0 ry0Var, k0c k0cVar) {
        this.a = (byte) 0;
        this.b = i;
        this.c = inputGroupCall;
        this.d = strArr;
        this.e = frameLayout;
        this.f = ud6Var;
        this.g = ry0Var;
        this.h = k0cVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) obj6;
                String[] strArr = (String[]) obj5;
                FrameLayout frameLayout = (FrameLayout) obj4;
                ud6 ud6Var = (ud6) obj3;
                ry0 ry0Var = (ry0) obj2;
                k0c k0cVar = (k0c) obj;
                boolean z = tLObject instanceof TLRPC.Updates;
                int i = this.b;
                if (z) {
                    pk7.u1(i).b4((TLRPC.Updates) tLObject, false);
                }
                TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = new TLMethod_phone_exportGroupCallInvite();
                tLMethod_phone_exportGroupCallInvite.call = inputGroupCall;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_phone_exportGroupCallInvite, new po0((Object) strArr, (Object) frameLayout, (Object) ud6Var, (Object) ry0Var, (Object) k0cVar, (byte) 2));
                break;
            case 1:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj6;
                int[] iArr = (int[]) obj5;
                de deVar = (de) obj4;
                TLMethod_account_getAuthorizationForm tLMethod_account_getAuthorizationForm = (TLMethod_account_getAuthorizationForm) obj3;
                String str = (String) obj2;
                String str2 = (String) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) tLObject;
                if (authorizationform == null) {
                    bm.g3(new n13(externalActionActivity, deVar, tL_error, (byte) 21));
                    break;
                } else {
                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                    int i2 = this.b;
                    iArr[0] = ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_getPassword, new fa1(externalActionActivity, deVar, i2, authorizationform, tLMethod_account_getAuthorizationForm, str, str2, (byte) 2));
                    break;
                }
            case 2:
                String str3 = (String) obj2;
                String str4 = (String) obj;
                ArrayList arrayList2 = ExternalActionActivity.y;
                bm.g3(new jl0((ExternalActionActivity) obj6, (de) obj5, tLObject, this.b, (TL_account.authorizationForm) obj4, (TLMethod_account_getAuthorizationForm) obj3, str3, str4));
                break;
            default:
                bm.g3(new zy1((ko6) obj6, tLObject, tL_error, (gz8) obj5, this.b, (jz8) obj4, (TLRPC.TL_inputStorePaymentAuthCode) obj3, (String) obj2, (TLMethod_payments_canPurchaseStore) obj));
                break;
        }
    }

    public /* synthetic */ fa1(KeyEvent.Callback callback, Object obj, int i, Object obj2, TLObject tLObject, String str, Object obj3, byte b) {
        this.a = b;
        this.c = callback;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.f = tLObject;
        this.g = str;
        this.h = obj3;
    }
}
