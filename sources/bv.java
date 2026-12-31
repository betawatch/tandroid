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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bv implements RequestDelegate {
    public final /* synthetic */ byte a = 6;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ bv(int i, boolean[] zArr, File file, tke tkeVar, ArrayList arrayList, Activity activity) {
        this.b = i;
        this.c = zArr;
        this.d = file;
        this.e = tkeVar;
        this.f = arrayList;
        this.g = activity;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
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
                pm.h3(new cv(tLObject, (bf) obj5, (Context) obj4, this.b, (vje) obj3, (wue) obj2, (cg5) obj));
                break;
            case 2:
                String str = LaunchActivity.I1;
                pm.h3(new cv((LaunchActivity) obj5, tLObject, this.b, (jl3) obj4, (e) obj2, (s8d) obj, (String) obj3));
                break;
            case 3:
                pm.h3(new ul0(tLObject, (e) obj5, (m7c) obj4, (br8) obj3, (ctg) obj2, this.b, jxbVar, (pge) obj, (byte) 5));
                break;
            case 4:
                Context context = (Context) obj5;
                wue wueVar = (wue) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                cj9 cj9Var = (cj9) obj;
                if (tLObject == null) {
                    if (jxbVar != null && "AD_EXPIRED".equalsIgnoreCase(jxbVar.text)) {
                        pm.i3(new uf9(eVar, context, wueVar, cj9Var, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof nhd)) {
                    if (!(tLObject instanceof ohd)) {
                        if (tLObject instanceof mhd) {
                            pm.i3(new lw8(eVar, i, cj9Var, (byte) 4), 200L);
                            break;
                        }
                    } else {
                        pm.i3(new uf9(eVar, context, wueVar, cj9Var, (byte) 0), 200L);
                        break;
                    }
                } else {
                    pm.h3(new vb7(tLObject, (Object) context, (Object) wueVar, (Object) bArr, (Object) eVar, (Object) cj9Var, (byte) 29));
                    break;
                }
                break;
            case 5:
                pm.h3(new cv((ss7) obj5, tLObject, obj4, (TLObject) obj2, obj, this.b, (String) obj3, (byte) 17));
                break;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                tke tkeVar = (tke) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof l8d) {
                    gg7.w1(i).d4((l8d) tLObject, false);
                }
                if (zArr[0] && file.exists() && tkeVar.rating < 4) {
                    hba.S(l5.a(zhf.w0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, rf6.M0(2131752545, null), 1).show();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ bv(bf bfVar, Context context, int i, vje vjeVar, wue wueVar, cg5 cg5Var) {
        this.c = bfVar;
        this.d = context;
        this.b = i;
        this.e = vjeVar;
        this.f = wueVar;
        this.g = cg5Var;
    }

    public /* synthetic */ bv(hba hbaVar, k1c k1cVar, n3c n3cVar, waa waaVar, int i, String str) {
        this.c = hbaVar;
        this.d = k1cVar;
        this.f = n3cVar;
        this.g = waaVar;
        this.b = i;
        this.e = str;
    }

    public /* synthetic */ bv(Context context, wue wueVar, byte[] bArr, e eVar, cj9 cj9Var, int i) {
        this.c = context;
        this.d = wueVar;
        this.e = bArr;
        this.f = eVar;
        this.g = cj9Var;
        this.b = i;
    }

    public /* synthetic */ bv(e eVar, m7c m7cVar, br8 br8Var, ctg ctgVar, int i, pge pgeVar) {
        this.c = eVar;
        this.d = m7cVar;
        this.e = br8Var;
        this.f = ctgVar;
        this.b = i;
        this.g = pgeVar;
    }

    public /* synthetic */ bv(l lVar, int i, fv fvVar, String str, av avVar, oce oceVar) {
        this.c = lVar;
        this.b = i;
        this.d = fvVar;
        this.e = str;
        this.f = avVar;
        this.g = oceVar;
    }

    public /* synthetic */ bv(LaunchActivity launchActivity, int i, jl3 jl3Var, e eVar, s8d s8dVar, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = jl3Var;
        this.f = eVar;
        this.g = s8dVar;
        this.e = str;
    }
}
