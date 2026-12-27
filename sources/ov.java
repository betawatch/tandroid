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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ov implements RequestDelegate {
    public final /* synthetic */ byte a = 6;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ov(int i, boolean[] zArr, File file, xgd xgdVar, ArrayList arrayList, Activity activity) {
        this.b = i;
        this.c = zArr;
        this.d = file;
        this.e = xgdVar;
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
                an.h3(new pv(obj5, this.b, obj4, (Object) tLObject, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                an.h3(new pv(tLObject, (df) obj5, (Context) obj4, this.b, (zfd) obj3, (krd) obj2, (ko5) obj));
                break;
            case 2:
                String str = LaunchActivity.I1;
                an.h3(new pv((LaunchActivity) obj5, tLObject, this.b, (zp3) obj4, (e) obj2, (TLRPC.User) obj, (String) obj3));
                break;
            case 3:
                an.h3(new wm0((Object) tLObject, obj5, obj4, obj3, obj2, this.b, (Object) tL_error, obj, (byte) 5));
                break;
            case 4:
                Context context = (Context) obj5;
                krd krdVar = (krd) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                wy9 wy9Var = (wy9) obj;
                if (tLObject == null) {
                    if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        an.i3(new rs9(eVar, context, krdVar, wy9Var, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof tic)) {
                    if (!(tLObject instanceof uic)) {
                        if (tLObject instanceof sic) {
                            an.i3(new p89(eVar, i, wy9Var, (byte) 4), 200L);
                            break;
                        }
                    } else {
                        an.i3(new rs9(eVar, context, krdVar, wy9Var, (byte) 0), 200L);
                        break;
                    }
                } else {
                    an.h3(new ul7(tLObject, (Object) context, (Object) krdVar, (Object) bArr, (Object) eVar, (Object) wy9Var, (byte) 29));
                    break;
                }
                break;
            case 5:
                an.h3(new pv((a38) obj5, tLObject, obj4, (TLObject) obj2, obj, this.b, (String) obj3, (byte) 17));
                break;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                xgd xgdVar = (xgd) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    kq7.w1(i).f4((TLRPC.TL_updates) tLObject, false);
                }
                if (zArr[0] && file.exists() && xgdVar.rating < 4) {
                    wpa.S(k5.a(mfe.w0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, qo6.M0(2131752545, null), 1).show();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ov(df dfVar, Context context, int i, zfd zfdVar, krd krdVar, ko5 ko5Var) {
        this.c = dfVar;
        this.d = context;
        this.b = i;
        this.e = zfdVar;
        this.f = krdVar;
        this.g = ko5Var;
    }

    public /* synthetic */ ov(wpa wpaVar, TLRPC.InputFile inputFile, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, ipa ipaVar, int i, String str) {
        this.c = wpaVar;
        this.d = inputFile;
        this.f = tL_inputMediaUploadedDocument;
        this.g = ipaVar;
        this.b = i;
        this.e = str;
    }

    public /* synthetic */ ov(Context context, krd krdVar, byte[] bArr, e eVar, wy9 wy9Var, int i) {
        this.c = context;
        this.d = krdVar;
        this.e = bArr;
        this.f = eVar;
        this.g = wy9Var;
        this.b = i;
    }

    public /* synthetic */ ov(e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, t29 t29Var, lrf lrfVar, int i, tcd tcdVar) {
        this.c = eVar;
        this.d = tL_inputStorePaymentPremiumSubscription;
        this.e = t29Var;
        this.f = lrfVar;
        this.b = i;
        this.g = tcdVar;
    }

    public /* synthetic */ ov(o oVar, int i, sv svVar, String str, nv nvVar, s8d s8dVar) {
        this.c = oVar;
        this.b = i;
        this.d = svVar;
        this.e = str;
        this.f = nvVar;
        this.g = s8dVar;
    }

    public /* synthetic */ ov(LaunchActivity launchActivity, int i, zp3 zp3Var, e eVar, TLRPC.User user, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = zp3Var;
        this.f = eVar;
        this.g = user;
        this.e = str;
    }
}
