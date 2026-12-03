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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cu implements RequestDelegate {
    public final /* synthetic */ byte a = 6;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ cu(int i, boolean[] zArr, File file, TL_phone.setCallRating setcallrating, ArrayList arrayList, Activity activity) {
        this.b = i;
        this.c = zArr;
        this.d = file;
        this.e = setcallrating;
        this.f = arrayList;
        this.g = activity;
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
                ol.d3(new du(obj5, this.b, obj4, (Object) tLObject, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                ol.d3(new du(tLObject, (pd) obj5, (Context) obj4, this.b, (TL_phone.exportGroupCallInvite) obj3, (rtb) obj2, (ag5) obj));
                break;
            case 2:
                String str = LaunchActivity.C1;
                ol.d3(new du((LaunchActivity) obj5, tLObject, this.b, (rl3) obj4, (e) obj2, (TLRPC.User) obj, (String) obj3));
                break;
            case 3:
                ol.d3(new xk0(tLObject, (e) obj5, (TLRPC.TL_inputStorePaymentPremiumSubscription) obj4, (zq8) obj3, (cj0) obj2, this.b, tL_error, (TLRPC.TL_payments_canPurchaseStore) obj, (byte) 4));
                break;
            case 4:
                Context context = (Context) obj5;
                rtb rtbVar = (rtb) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                zo9 zo9Var = (zo9) obj;
                if (tLObject == null) {
                    if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        ol.e3(new og9(eVar, context, rtbVar, zo9Var, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption)) {
                    if (!(tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported)) {
                        if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                            ol.e3(new p49(eVar, i, zo9Var, (byte) 2), 200L);
                            break;
                        }
                    } else {
                        ol.e3(new og9(eVar, context, rtbVar, zo9Var, (byte) 0), 200L);
                        break;
                    }
                } else {
                    ol.d3(new bd7(tLObject, (Object) context, (Object) rtbVar, (Object) bArr, (Object) eVar, (Object) zo9Var, (byte) 26));
                    break;
                }
                break;
            case 5:
                ol.d3(new du((zr7) obj5, tLObject, obj4, (TLObject) obj2, obj, this.b, (String) obj3, (byte) 17));
                break;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                TL_phone.setCallRating setcallrating = (TL_phone.setCallRating) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    yg7.s1(i).X3((TLRPC.TL_updates) tLObject, false);
                }
                if (zArr[0] && file.exists() && setcallrating.rating < 4) {
                    cda.S(k5.a(xgc.t0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, of6.M0(2131752575, null), 1).show();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ cu(pd pdVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, rtb rtbVar, ag5 ag5Var) {
        this.c = pdVar;
        this.d = context;
        this.b = i;
        this.e = exportgroupcallinvite;
        this.f = rtbVar;
        this.g = ag5Var;
    }

    public /* synthetic */ cu(cda cdaVar, TLRPC.InputFile inputFile, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, oca ocaVar, int i, String str) {
        this.c = cdaVar;
        this.d = inputFile;
        this.f = tL_inputMediaUploadedDocument;
        this.g = ocaVar;
        this.b = i;
        this.e = str;
    }

    public /* synthetic */ cu(Context context, rtb rtbVar, byte[] bArr, e eVar, zo9 zo9Var, int i) {
        this.c = context;
        this.d = rtbVar;
        this.e = bArr;
        this.f = eVar;
        this.g = zo9Var;
        this.b = i;
    }

    public /* synthetic */ cu(e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, zq8 zq8Var, cj0 cj0Var, int i, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.c = eVar;
        this.d = tL_inputStorePaymentPremiumSubscription;
        this.e = zq8Var;
        this.f = cj0Var;
        this.b = i;
        this.g = tL_payments_canPurchaseStore;
    }

    public /* synthetic */ cu(o oVar, int i, hu huVar, String str, bu buVar, TLRPC.TL_messages_getWebPage tL_messages_getWebPage) {
        this.c = oVar;
        this.b = i;
        this.d = huVar;
        this.e = str;
        this.f = buVar;
        this.g = tL_messages_getWebPage;
    }

    public /* synthetic */ cu(LaunchActivity launchActivity, int i, rl3 rl3Var, e eVar, TLRPC.User user, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = rl3Var;
        this.f = eVar;
        this.g = user;
        this.e = str;
    }
}
