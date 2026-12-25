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
import org.telegram.tlgen.TLMethod_messages_getWebPage;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.tlgen.TLMethod_phone_setCallRating;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv implements RequestDelegate {
    public final /* synthetic */ byte a = 6;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ qv(int i, boolean[] zArr, File file, TLMethod_phone_setCallRating tLMethod_phone_setCallRating, ArrayList arrayList, Activity activity) {
        this.b = i;
        this.c = zArr;
        this.d = file;
        this.e = tLMethod_phone_setCallRating;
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
                cn.g3(new rv(obj5, this.b, obj4, (Object) tLObject, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                cn.g3(new rv(tLObject, (ef) obj5, (Context) obj4, this.b, (TLMethod_phone_exportGroupCallInvite) obj3, (z6c) obj2, (po5) obj));
                break;
            case 2:
                String str = LaunchActivity.I1;
                cn.g3(new rv((LaunchActivity) obj5, tLObject, this.b, (eq3) obj4, (e) obj2, (TLRPC.User) obj, (String) obj3));
                break;
            case 3:
                cn.g3(new zm0((Object) tLObject, obj5, obj4, obj3, obj2, this.b, (Object) tL_error, obj, (byte) 5));
                break;
            case 4:
                Context context = (Context) obj5;
                z6c z6cVar = (z6c) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                qy9 qy9Var = (qy9) obj;
                if (tLObject == null) {
                    if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        cn.h3(new xr9(eVar, context, z6cVar, qy9Var, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption)) {
                    if (!(tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported)) {
                        if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                            cn.h3(new v79(eVar, i, qy9Var, (byte) 4), 200L);
                            break;
                        }
                    } else {
                        cn.h3(new xr9(eVar, context, z6cVar, qy9Var, (byte) 0), 200L);
                        break;
                    }
                } else {
                    cn.g3(new ol7(tLObject, (Object) context, (Object) z6cVar, (Object) bArr, (Object) eVar, (Object) qy9Var, (byte) 29));
                    break;
                }
                break;
            case 5:
                cn.g3(new rv((r28) obj5, tLObject, obj4, (TLObject) obj2, obj, this.b, (String) obj3, (byte) 17));
                break;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                TLMethod_phone_setCallRating tLMethod_phone_setCallRating = (TLMethod_phone_setCallRating) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    cq7.w1(i).e4((TLRPC.TL_updates) tLObject, false);
                }
                if (zArr[0] && file.exists() && tLMethod_phone_setCallRating.rating < 4) {
                    epa.S(k5.a(yuc.w0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, uo6.M0(2131752545, null), 1).show();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qv(ef efVar, Context context, int i, TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite, z6c z6cVar, po5 po5Var) {
        this.c = efVar;
        this.d = context;
        this.b = i;
        this.e = tLMethod_phone_exportGroupCallInvite;
        this.f = z6cVar;
        this.g = po5Var;
    }

    public /* synthetic */ qv(epa epaVar, TLRPC.InputFile inputFile, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, qoa qoaVar, int i, String str) {
        this.c = epaVar;
        this.d = inputFile;
        this.f = tL_inputMediaUploadedDocument;
        this.g = qoaVar;
        this.b = i;
        this.e = str;
    }

    public /* synthetic */ qv(Context context, z6c z6cVar, byte[] bArr, e eVar, qy9 qy9Var, int i) {
        this.c = context;
        this.d = z6cVar;
        this.e = bArr;
        this.f = eVar;
        this.g = qy9Var;
        this.b = i;
    }

    public /* synthetic */ qv(e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, x19 x19Var, v6e v6eVar, int i, TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore) {
        this.c = eVar;
        this.d = tL_inputStorePaymentPremiumSubscription;
        this.e = x19Var;
        this.f = v6eVar;
        this.b = i;
        this.g = tLMethod_payments_canPurchaseStore;
    }

    public /* synthetic */ qv(o oVar, int i, uv uvVar, String str, pv pvVar, TLMethod_messages_getWebPage tLMethod_messages_getWebPage) {
        this.c = oVar;
        this.b = i;
        this.d = uvVar;
        this.e = str;
        this.f = pvVar;
        this.g = tLMethod_messages_getWebPage;
    }

    public /* synthetic */ qv(LaunchActivity launchActivity, int i, eq3 eq3Var, e eVar, TLRPC.User user, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = eq3Var;
        this.f = eVar;
        this.g = user;
        this.e = str;
    }
}
