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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pt implements RequestDelegate {
    public final /* synthetic */ byte a = 6;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ pt(int i, boolean[] zArr, File file, TL_phone.setCallRating setcallrating, ArrayList arrayList, Activity activity) {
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
                gl.d3(new qt(obj5, this.b, obj4, (Object) tLObject, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                gl.d3(new qt(tLObject, (hd) obj5, (Context) obj4, this.b, (TL_phone.exportGroupCallInvite) obj3, (atb) obj2, (gf5) obj));
                break;
            case 2:
                String str = LaunchActivity.C1;
                gl.d3(new qt((LaunchActivity) obj5, tLObject, this.b, (yk3) obj4, (e) obj2, (TLRPC.User) obj, (String) obj3));
                break;
            case 3:
                gl.d3(new g94(tLObject, (e) obj5, (TLRPC.TL_inputStorePaymentPremiumSubscription) obj4, (lq8) obj3, (pi0) obj2, this.b, tL_error, (TLRPC.TL_payments_canPurchaseStore) obj));
                break;
            case 4:
                Context context = (Context) obj5;
                atb atbVar = (atb) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                ko9 ko9Var = (ko9) obj;
                if (tLObject == null) {
                    if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        gl.e3(new zf9(eVar, context, atbVar, ko9Var, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption)) {
                    if (!(tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported)) {
                        if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                            gl.e3(new z39(eVar, i, ko9Var, (byte) 2), 200L);
                            break;
                        }
                    } else {
                        gl.e3(new zf9(eVar, context, atbVar, ko9Var, (byte) 0), 200L);
                        break;
                    }
                } else {
                    gl.d3(new jc7(tLObject, (Object) context, (Object) atbVar, (Object) bArr, (Object) eVar, (Object) ko9Var, (byte) 26));
                    break;
                }
                break;
            case 5:
                gl.d3(new qt((kr7) obj5, tLObject, obj4, (TLObject) obj2, obj, this.b, (String) obj3, (byte) 17));
                break;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                TL_phone.setCallRating setcallrating = (TL_phone.setCallRating) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    fg7.s1(i).Y3((TLRPC.TL_updates) tLObject, false);
                }
                if (zArr[0] && file.exists() && setcallrating.rating < 4) {
                    oca.S(k5.a(dgc.t0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, ue6.M0(2131752575, null), 1).show();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ pt(hd hdVar, Context context, int i, TL_phone.exportGroupCallInvite exportgroupcallinvite, atb atbVar, gf5 gf5Var) {
        this.c = hdVar;
        this.d = context;
        this.b = i;
        this.e = exportgroupcallinvite;
        this.f = atbVar;
        this.g = gf5Var;
    }

    public /* synthetic */ pt(oca ocaVar, TLRPC.InputFile inputFile, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, aca acaVar, int i, String str) {
        this.c = ocaVar;
        this.d = inputFile;
        this.f = tL_inputMediaUploadedDocument;
        this.g = acaVar;
        this.b = i;
        this.e = str;
    }

    public /* synthetic */ pt(Context context, atb atbVar, byte[] bArr, e eVar, ko9 ko9Var, int i) {
        this.c = context;
        this.d = atbVar;
        this.e = bArr;
        this.f = eVar;
        this.g = ko9Var;
        this.b = i;
    }

    public /* synthetic */ pt(e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, lq8 lq8Var, pi0 pi0Var, int i, TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore) {
        this.c = eVar;
        this.d = tL_inputStorePaymentPremiumSubscription;
        this.e = lq8Var;
        this.f = pi0Var;
        this.b = i;
        this.g = tL_payments_canPurchaseStore;
    }

    public /* synthetic */ pt(o oVar, int i, ut utVar, String str, ot otVar, TLRPC.TL_messages_getWebPage tL_messages_getWebPage) {
        this.c = oVar;
        this.b = i;
        this.d = utVar;
        this.e = str;
        this.f = otVar;
        this.g = tL_messages_getWebPage;
    }

    public /* synthetic */ pt(LaunchActivity launchActivity, int i, yk3 yk3Var, e eVar, TLRPC.User user, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = yk3Var;
        this.f = eVar;
        this.g = user;
        this.e = str;
    }
}
