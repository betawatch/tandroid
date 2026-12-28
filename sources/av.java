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
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class av implements RequestDelegate {
    public final /* synthetic */ byte a = 6;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ av(int i, boolean[] zArr, File file, v8e v8eVar, ArrayList arrayList, Activity activity) {
        this.b = i;
        this.c = zArr;
        this.d = file;
        this.e = v8eVar;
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
                nm.h3(new bv(obj5, this.b, obj4, (Object) tLObject, obj3, obj2, obj, (byte) 0));
                break;
            case 1:
                nm.h3(new bv(tLObject, (ze) obj5, (Context) obj4, this.b, (x7e) obj3, (wie) obj2, (zi5) obj));
                break;
            case 2:
                String str = LaunchActivity.I1;
                nm.h3(new bv((LaunchActivity) obj5, tLObject, this.b, (zm3) obj4, (e) obj2, (qzc) obj, (String) obj3));
                break;
            case 3:
                nm.h3(new am0((Object) tLObject, obj5, obj4, obj3, obj2, this.b, (Object) tL_error, obj, (byte) 5));
                break;
            case 4:
                Context context = (Context) obj5;
                wie wieVar = (wie) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                or9 or9Var = (or9) obj;
                if (tLObject == null) {
                    if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        nm.i3(new nj9(eVar, context, wieVar, or9Var, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof r6d)) {
                    if (!(tLObject instanceof s6d)) {
                        if (tLObject instanceof q6d) {
                            nm.i3(new wz8(eVar, i, or9Var, (byte) 4), 200L);
                            break;
                        }
                    } else {
                        nm.i3(new nj9(eVar, context, wieVar, or9Var, (byte) 0), 200L);
                        break;
                    }
                } else {
                    nm.h3(new jf7(tLObject, (Object) context, (Object) wieVar, (Object) bArr, (Object) eVar, (Object) or9Var, (byte) 29));
                    break;
                }
                break;
            case 5:
                nm.h3(new bv((uv7) obj5, tLObject, obj4, (TLObject) obj2, obj, this.b, (String) obj3, (byte) 17));
                break;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                v8e v8eVar = (v8e) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof jzc) {
                    gj7.w1(i).f4((jzc) tLObject, false);
                }
                if (zArr[0] && file.exists() && v8eVar.rating < 4) {
                    vfa.S(j5.a(b6f.w0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, ki6.M0(2131752545, null), 1).show();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ av(ze zeVar, Context context, int i, x7e x7eVar, wie wieVar, zi5 zi5Var) {
        this.c = zeVar;
        this.d = context;
        this.b = i;
        this.e = x7eVar;
        this.f = wieVar;
        this.g = zi5Var;
    }

    public /* synthetic */ av(vfa vfaVar, p3c p3cVar, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, hfa hfaVar, int i, String str) {
        this.c = vfaVar;
        this.d = p3cVar;
        this.f = tL_inputMediaUploadedDocument;
        this.g = hfaVar;
        this.b = i;
        this.e = str;
    }

    public /* synthetic */ av(Context context, wie wieVar, byte[] bArr, e eVar, or9 or9Var, int i) {
        this.c = context;
        this.d = wieVar;
        this.e = bArr;
        this.f = eVar;
        this.g = or9Var;
        this.b = i;
    }

    public /* synthetic */ av(e eVar, r8c r8cVar, hu8 hu8Var, thg thgVar, int i, r4e r4eVar) {
        this.c = eVar;
        this.d = r8cVar;
        this.e = hu8Var;
        this.f = thgVar;
        this.b = i;
        this.g = r4eVar;
    }

    public /* synthetic */ av(l lVar, int i, ev evVar, String str, zu zuVar, q0e q0eVar) {
        this.c = lVar;
        this.b = i;
        this.d = evVar;
        this.e = str;
        this.f = zuVar;
        this.g = q0eVar;
    }

    public /* synthetic */ av(LaunchActivity launchActivity, int i, zm3 zm3Var, e eVar, qzc qzcVar, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = zm3Var;
        this.f = eVar;
        this.g = qzcVar;
        this.e = str;
    }
}
