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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ou implements RequestDelegate {
    public final /* synthetic */ byte a = 6;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ou(int i, boolean[] zArr, File file, TL_phone.setCallRating setcallrating, ArrayList arrayList, Activity activity) {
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
                bm.f3(new pu(obj5, this.b, obj4, (Object) tLObject, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                bm.f3(new pu(tLObject, (de) obj5, (Context) obj4, this.b, (TL_phone.exportGroupCallInvite) obj3, (rxb) obj2, (oi5) obj));
                break;
            case 2:
                String str = LaunchActivity.D1;
                bm.f3(new pu((LaunchActivity) obj5, tLObject, this.b, (nm3) obj4, (e) obj2, (TLRPC.User) obj, (String) obj3));
                break;
            case 3:
                bm.f3(new kl0(tLObject, (e) obj5, (TLRPC.TL_inputStorePaymentPremiumSubscription) obj4, (lu8) obj3, (oj0) obj2, this.b, tL_error, (TLRPC.TL_payments_canPurchaseStore) obj, (byte) 4));
                break;
            case 4:
                Context context = (Context) obj5;
                rxb rxbVar = (rxb) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                ty9 ty9Var = (ty9) obj;
                if (tLObject == null) {
                    if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        bm.g3(new ck9(eVar, context, rxbVar, ty9Var, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption)) {
                    if (!(tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported)) {
                        if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                            bm.g3(new i09(eVar, i, ty9Var, (byte) 4), 200L);
                            break;
                        }
                    } else {
                        bm.g3(new ck9(eVar, context, rxbVar, ty9Var, (byte) 0), 200L);
                        break;
                    }
                } else {
                    bm.f3(new wf7(tLObject, (Object) context, (Object) rxbVar, (Object) bArr, (Object) eVar, (Object) ty9Var, (byte) 27));
                    break;
                }
                break;
            case 5:
                bm.f3(new pu((kv7) obj5, tLObject, obj4, (TLObject) obj2, obj, this.b, (String) obj3, (byte) 17));
                break;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                TL_phone.setCallRating setcallrating = (TL_phone.setCallRating) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    ij7.s1(i).Z3((TLRPC.TL_updates) tLObject, false);
                }
                if (zArr[0] && file.exists() && setcallrating.rating < 4) {
                    nga.S(k5.a(wkc.t0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, fi6.M0(2131752577, null), 1).show();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ou(de deVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, rxb rxbVar, oi5 oi5Var) {
        this.c = deVar;
        this.d = context;
        this.b = i;
        this.e = exportgroupcallinvite;
        this.f = rxbVar;
        this.g = oi5Var;
    }

    public /* synthetic */ ou(nga ngaVar, TLRPC.InputFile inputFile, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, zfa zfaVar, int i, String str) {
        this.c = ngaVar;
        this.d = inputFile;
        this.f = tL_inputMediaUploadedDocument;
        this.g = zfaVar;
        this.b = i;
        this.e = str;
    }

    public /* synthetic */ ou(Context context, rxb rxbVar, byte[] bArr, e eVar, ty9 ty9Var, int i) {
        this.c = context;
        this.d = rxbVar;
        this.e = bArr;
        this.f = eVar;
        this.g = ty9Var;
        this.b = i;
    }

    public /* synthetic */ ou(e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, lu8 lu8Var, oj0 oj0Var, int i, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.c = eVar;
        this.d = tL_inputStorePaymentPremiumSubscription;
        this.e = lu8Var;
        this.f = oj0Var;
        this.b = i;
        this.g = tL_payments_canPurchaseStore;
    }

    public /* synthetic */ ou(o oVar, int i, su suVar, String str, nu nuVar, TLRPC.TL_messages_getWebPage tL_messages_getWebPage) {
        this.c = oVar;
        this.b = i;
        this.d = suVar;
        this.e = str;
        this.f = nuVar;
        this.g = tL_messages_getWebPage;
    }

    public /* synthetic */ ou(LaunchActivity launchActivity, int i, nm3 nm3Var, e eVar, TLRPC.User user, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = nm3Var;
        this.f = eVar;
        this.g = user;
        this.e = str;
    }
}
