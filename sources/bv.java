// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bv implements RequestDelegate {
    public final /* synthetic */ byte a = 6;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ bv(int i, boolean[] zArr, File file, ble bleVar, ArrayList arrayList, Activity activity) {
        this.b = i;
        this.c = zArr;
        this.d = file;
        this.e = bleVar;
        this.f = arrayList;
        this.g = activity;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                pm.h3(new cv(obj5, this.b, obj4, (Object) tLObject, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                pm.h3(new cv(tLObject, (bf) obj5, (Context) obj4, this.b, (dke) obj3, (ave) obj2, (ge5) obj));
                break;
            case 2:
                String str = LaunchActivity.I1;
                pm.h3(new cv((LaunchActivity) obj5, tLObject, this.b, (dk3) obj4, (e) obj2, (w8d) obj, (String) obj3));
                break;
            case 3:
                pm.h3(new rl0(tLObject, (e) obj5, (w5c) obj4, (ao8) obj3, (vsg) obj2, this.b, bvbVar, (xge) obj, (byte) 5));
                break;
            case 4:
                Context context = (Context) obj5;
                ave aveVar = (ave) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                hf9 hf9Var = (hf9) obj;
                if (tLObject == null) {
                    if (bvbVar != null && "AD_EXPIRED".equalsIgnoreCase(bvbVar.text)) {
                        pm.i3(new bc9(eVar, context, aveVar, hf9Var, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof rhd)) {
                    if (!(tLObject instanceof shd)) {
                        if (tLObject instanceof qhd) {
                            pm.i3(new ft8(eVar, i, hf9Var, (byte) 4), 200L);
                            break;
                        }
                    } else {
                        pm.i3(new bc9(eVar, context, aveVar, hf9Var, (byte) 0), 200L);
                        break;
                    }
                } else {
                    pm.h3(new h97(tLObject, (Object) context, (Object) aveVar, (Object) bArr, (Object) eVar, (Object) hf9Var, (byte) 29));
                    break;
                }
                break;
            case 5:
                pm.h3(new cv((fq7) obj5, tLObject, obj4, (TLObject) obj2, obj, this.b, (String) obj3, (byte) 17));
                break;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                ble bleVar = (ble) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof p8d) {
                    rd7.w1(i).d4((p8d) tLObject, false);
                }
                if (zArr[0] && file.exists() && bleVar.rating < 4) {
                    u6a.S(l5.a(yhf.w0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, md6.M0(2131752545, null), 1).show();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ bv(bf bfVar, Context context, int i, dke dkeVar, ave aveVar, ge5 ge5Var) {
        this.c = bfVar;
        this.d = context;
        this.b = i;
        this.e = dkeVar;
        this.f = aveVar;
        this.g = ge5Var;
    }

    public /* synthetic */ bv(u6a u6aVar, qzb qzbVar, w1c w1cVar, k6a k6aVar, int i, String str) {
        this.c = u6aVar;
        this.d = qzbVar;
        this.f = w1cVar;
        this.g = k6aVar;
        this.b = i;
        this.e = str;
    }

    public /* synthetic */ bv(Context context, ave aveVar, byte[] bArr, e eVar, hf9 hf9Var, int i) {
        this.c = context;
        this.d = aveVar;
        this.e = bArr;
        this.f = eVar;
        this.g = hf9Var;
        this.b = i;
    }

    public /* synthetic */ bv(e eVar, w5c w5cVar, ao8 ao8Var, vsg vsgVar, int i, xge xgeVar) {
        this.c = eVar;
        this.d = w5cVar;
        this.e = ao8Var;
        this.f = vsgVar;
        this.b = i;
        this.g = xgeVar;
    }

    public /* synthetic */ bv(l lVar, int i, fv fvVar, String str, av avVar, uce uceVar) {
        this.c = lVar;
        this.b = i;
        this.d = fvVar;
        this.e = str;
        this.f = avVar;
        this.g = uceVar;
    }

    public /* synthetic */ bv(LaunchActivity launchActivity, int i, dk3 dk3Var, e eVar, w8d w8dVar, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = dk3Var;
        this.f = eVar;
        this.g = w8dVar;
        this.e = str;
    }
}
