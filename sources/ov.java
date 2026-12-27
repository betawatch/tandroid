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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ov implements RequestDelegate {
    public final /* synthetic */ byte a = 6;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ov(int i, boolean[] zArr, File file, nfd nfdVar, ArrayList arrayList, Activity activity) {
        this.b = i;
        this.c = zArr;
        this.d = file;
        this.e = nfdVar;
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
                an.h3(new pv(tLObject, (df) obj5, (Context) obj4, this.b, (ped) obj3, (bqd) obj2, (io5) obj));
                break;
            case 2:
                String str = LaunchActivity.I1;
                an.h3(new pv((LaunchActivity) obj5, tLObject, this.b, (yp3) obj4, (e) obj2, (TLRPC.User) obj, (String) obj3));
                break;
            case 3:
                an.h3(new wm0((Object) tLObject, obj5, obj4, obj3, obj2, this.b, (Object) tL_error, obj, (byte) 5));
                break;
            case 4:
                Context context = (Context) obj5;
                bqd bqdVar = (bqd) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                wz9 wz9Var = (wz9) obj;
                if (tLObject == null) {
                    if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        an.i3(new sr9(eVar, context, bqdVar, wz9Var, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof lhc)) {
                    if (!(tLObject instanceof mhc)) {
                        if (tLObject instanceof khc) {
                            an.i3(new q79(eVar, i, wz9Var, (byte) 4), 200L);
                            break;
                        }
                    } else {
                        an.i3(new sr9(eVar, context, bqdVar, wz9Var, (byte) 0), 200L);
                        break;
                    }
                } else {
                    an.h3(new fl7(tLObject, (Object) context, (Object) bqdVar, (Object) bArr, (Object) eVar, (Object) wz9Var, (byte) 29));
                    break;
                }
                break;
            case 5:
                an.h3(new pv((m28) obj5, tLObject, obj4, (TLObject) obj2, obj, this.b, (String) obj3, (byte) 17));
                break;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                nfd nfdVar = (nfd) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof TLRPC.TL_updates) {
                    wp7.w1(i).f4((TLRPC.TL_updates) tLObject, false);
                }
                if (zArr[0] && file.exists() && nfdVar.rating < 4) {
                    xoa.S(k5.a(aee.w0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, oo6.M0(2131752545, null), 1).show();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ov(df dfVar, Context context, int i, ped pedVar, bqd bqdVar, io5 io5Var) {
        this.c = dfVar;
        this.d = context;
        this.b = i;
        this.e = pedVar;
        this.f = bqdVar;
        this.g = io5Var;
    }

    public /* synthetic */ ov(xoa xoaVar, TLRPC.InputFile inputFile, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, joa joaVar, int i, String str) {
        this.c = xoaVar;
        this.d = inputFile;
        this.f = tL_inputMediaUploadedDocument;
        this.g = joaVar;
        this.b = i;
        this.e = str;
    }

    public /* synthetic */ ov(Context context, bqd bqdVar, byte[] bArr, e eVar, wz9 wz9Var, int i) {
        this.c = context;
        this.d = bqdVar;
        this.e = bArr;
        this.f = eVar;
        this.g = wz9Var;
        this.b = i;
    }

    public /* synthetic */ ov(e eVar, TLRPC.TL_inputStorePaymentPremiumSubscription tL_inputStorePaymentPremiumSubscription, t19 t19Var, wpf wpfVar, int i, jbd jbdVar) {
        this.c = eVar;
        this.d = tL_inputStorePaymentPremiumSubscription;
        this.e = t19Var;
        this.f = wpfVar;
        this.b = i;
        this.g = jbdVar;
    }

    public /* synthetic */ ov(o oVar, int i, sv svVar, String str, nv nvVar, i7d i7dVar) {
        this.c = oVar;
        this.b = i;
        this.d = svVar;
        this.e = str;
        this.f = nvVar;
        this.g = i7dVar;
    }

    public /* synthetic */ ov(LaunchActivity launchActivity, int i, yp3 yp3Var, e eVar, TLRPC.User user, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = yp3Var;
        this.f = eVar;
        this.g = user;
        this.e = str;
    }
}
