// default package

import android.view.KeyEvent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ExternalActionActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rb1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ rb1(int i, TLRPC.InputGroupCall inputGroupCall, String[] strArr, FrameLayout frameLayout, nj6 nj6Var, d01 d01Var, bqd bqdVar) {
        this.a = (byte) 0;
        this.b = i;
        this.c = inputGroupCall;
        this.d = strArr;
        this.e = frameLayout;
        this.f = nj6Var;
        this.g = d01Var;
        this.h = bqdVar;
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
                nj6 nj6Var = (nj6) obj3;
                d01 d01Var = (d01) obj2;
                bqd bqdVar = (bqd) obj;
                boolean z = tLObject instanceof TLRPC.Updates;
                int i = this.b;
                if (z) {
                    wp7.w1(i).f4((TLRPC.Updates) tLObject, false);
                }
                ped pedVar = new ped();
                pedVar.call = inputGroupCall;
                ConnectionsManager.getInstance(i).sendRequest(pedVar, new dq0((Object) strArr, (Object) frameLayout, (Object) nj6Var, (Object) d01Var, (Object) bqdVar, (byte) 2));
                break;
            case 1:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) obj6;
                int[] iArr = (int[]) obj5;
                df dfVar = (df) obj4;
                uqc uqcVar = (uqc) obj3;
                String str = (String) obj2;
                String str2 = (String) obj;
                ArrayList arrayList = ExternalActionActivity.y;
                TL_account.authorizationForm authorizationform = (TL_account.authorizationForm) tLObject;
                if (authorizationform == null) {
                    an.h3(new o33(externalActionActivity, dfVar, tL_error, (byte) 21));
                    break;
                } else {
                    hrc hrcVar = new hrc();
                    int i2 = this.b;
                    iArr[0] = ConnectionsManager.getInstance(i2).sendRequest(hrcVar, new rb1(externalActionActivity, dfVar, i2, authorizationform, uqcVar, str, str2, (byte) 2));
                    break;
                }
            case 2:
                String str3 = (String) obj2;
                String str4 = (String) obj;
                ArrayList arrayList2 = ExternalActionActivity.y;
                an.h3(new wm0((ExternalActionActivity) obj6, (df) obj5, tLObject, this.b, (TL_account.authorizationForm) obj4, (uqc) obj3, str3, str4));
                break;
            default:
                an.h3(new y02((fu6) obj6, tLObject, tL_error, (u49) obj5, this.b, (x49) obj4, (TLRPC.TL_inputStorePaymentAuthCode) obj3, (String) obj2, (jbd) obj));
                break;
        }
    }

    public /* synthetic */ rb1(KeyEvent.Callback callback, Object obj, int i, Object obj2, TLObject tLObject, String str, Object obj3, byte b) {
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
