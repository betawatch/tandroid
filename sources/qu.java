// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qu implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ qu(ee eeVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, f6c f6cVar, mn5 mn5Var) {
        this.a = (byte) 1;
        this.c = eeVar;
        this.d = context;
        this.b = i;
        this.e = exportgroupcallinvite;
        this.f = f6cVar;
        this.g = mn5Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                cm.f3(new ru(obj5, this.b, obj4, (Object) tLObject, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                cm.f3(new ru(tLObject, (ee) obj5, (Context) obj4, this.b, (TL_phone.exportGroupCallInvite) obj3, (f6c) obj2, (mn5) obj));
                break;
            case 2:
                String str = LaunchActivity.G1;
                cm.f3(new ru((LaunchActivity) obj5, tLObject, this.b, (bp3) obj4, (e) obj2, (TLRPC.User) obj, (String) obj3));
                break;
            case 3:
                cm.f3(new zl0(tLObject, (e) obj5, (TLRPC.TL_inputStorePaymentPremiumSubscription) obj4, (k19) obj3, (p5e) obj2, this.b, tL_error, (TLRPC.TL_payments_canPurchaseStore) obj, (byte) 4));
                break;
            case 4:
                Context context = (Context) obj5;
                f6c f6cVar = (f6c) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                ay9 ay9Var = (ay9) obj;
                if (tLObject == null) {
                    if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        cm.g3(new fr9(eVar, context, f6cVar, ay9Var, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption)) {
                    if (!(tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported)) {
                        if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                            cm.g3(new e59(eVar, i, ay9Var, (byte) 5), 200L);
                            break;
                        }
                    } else {
                        cm.g3(new fr9(eVar, context, f6cVar, ay9Var, (byte) 0), 200L);
                        break;
                    }
                } else {
                    cm.f3(new rl7(tLObject, (Object) context, (Object) f6cVar, (Object) bArr, (Object) eVar, (Object) ay9Var, (byte) 28));
                    break;
                }
                break;
            case 5:
                cm.f3(new ru((r18) obj5, tLObject, obj4, (TLObject) obj2, obj, this.b, (String) obj3, (byte) 17));
                break;
            case 6:
                cm.f3(new ru(tLObject, this.b, (Context) obj5, (jz0) obj4, (String) obj3, (TL_fragment.TL_collectibleInfo) obj2, (f6c) obj));
                break;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                TL_phone.setCallRating setcallrating = (TL_phone.setCallRating) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    ep7.s1(i).Z3((TLRPC.TL_updates) tLObject, false);
                }
                if (zArr[0] && file.exists() && setcallrating.rating < 4) {
                    noa.S(k5.a(ztc.w0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, on6.M0(2131752577, null), 1).show();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qu(noa noaVar, TLRPC.InputFile inputFile, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, zna znaVar, int i, String str) {
        this.a = (byte) 5;
        this.c = noaVar;
        this.d = inputFile;
        this.f = tL_inputMediaUploadedDocument;
        this.g = znaVar;
        this.b = i;
        this.e = str;
    }

    public /* synthetic */ qu(Context context, f6c f6cVar, byte[] bArr, e eVar, ay9 ay9Var, int i) {
        this.a = (byte) 4;
        this.c = context;
        this.d = f6cVar;
        this.e = bArr;
        this.f = eVar;
        this.g = ay9Var;
        this.b = i;
    }

    public /* synthetic */ qu(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
    }

    public /* synthetic */ qu(e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, k19 k19Var, p5e p5eVar, int i, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.a = (byte) 3;
        this.c = eVar;
        this.d = tL_inputStorePaymentPremiumSubscription;
        this.e = k19Var;
        this.f = p5eVar;
        this.b = i;
        this.g = tL_payments_canPurchaseStore;
    }

    public /* synthetic */ qu(o oVar, int i, uu uuVar, String str, pu puVar, TLRPC.TL_messages_getWebPage tL_messages_getWebPage) {
        this.a = (byte) 0;
        this.c = oVar;
        this.b = i;
        this.d = uuVar;
        this.e = str;
        this.f = puVar;
        this.g = tL_messages_getWebPage;
    }

    public /* synthetic */ qu(LaunchActivity launchActivity, int i, bp3 bp3Var, e eVar, TLRPC.User user, String str) {
        this.a = (byte) 2;
        this.c = launchActivity;
        this.b = i;
        this.d = bp3Var;
        this.f = eVar;
        this.g = user;
        this.e = str;
    }
}
