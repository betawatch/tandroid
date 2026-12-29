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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class av implements RequestDelegate {
    public final /* synthetic */ byte a = 6;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ av(int i, boolean[] zArr, File file, sbe sbeVar, ArrayList arrayList, Activity activity) {
        this.b = i;
        this.c = zArr;
        this.d = file;
        this.e = sbeVar;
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
                nm.h3(new bv(tLObject, (ze) obj5, (Context) obj4, this.b, (uae) obj3, (ule) obj2, (bj5) obj));
                break;
            case 2:
                String str = LaunchActivity.I1;
                nm.h3(new bv((LaunchActivity) obj5, tLObject, this.b, (an3) obj4, (e) obj2, (k2d) obj, (String) obj3));
                break;
            case 3:
                nm.h3(new am0((Object) tLObject, obj5, obj4, obj3, obj2, this.b, (Object) tL_error, obj, (byte) 5));
                break;
            case 4:
                Context context = (Context) obj5;
                ule uleVar = (ule) obj4;
                byte[] bArr = (byte[]) obj3;
                e eVar = (e) obj2;
                po9 po9Var = (po9) obj;
                if (tLObject == null) {
                    if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        nm.i3(new fl9(eVar, context, uleVar, po9Var, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof l9d)) {
                    if (!(tLObject instanceof m9d)) {
                        if (tLObject instanceof k9d) {
                            nm.i3(new n19(eVar, i, po9Var, (byte) 4), 200L);
                            break;
                        }
                    } else {
                        nm.i3(new fl9(eVar, context, uleVar, po9Var, (byte) 0), 200L);
                        break;
                    }
                } else {
                    nm.h3(new qg7(tLObject, (Object) context, (Object) uleVar, (Object) bArr, (Object) eVar, (Object) po9Var, (byte) 29));
                    break;
                }
                break;
            case 5:
                nm.h3(new bv((ax7) obj5, tLObject, obj4, (TLObject) obj2, obj, this.b, (String) obj3, (byte) 17));
                break;
            default:
                boolean[] zArr = (boolean[]) obj5;
                File file = (File) obj4;
                sbe sbeVar = (sbe) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                Activity activity = (Activity) obj;
                if (tLObject instanceof d2d) {
                    mk7.w1(i).d4((d2d) tLObject, false);
                }
                if (zArr[0] && file.exists() && sbeVar.rating < 4) {
                    oha.S(j5.a(t9f.w0), file.getAbsolutePath(), file.getAbsolutePath(), null, TextUtils.join(" ", arrayList), "text/plain", 4244000L, null, null, null, null, true, null, null);
                    Toast.makeText(activity, fj6.M0(2131752545, null), 1).show();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ av(ze zeVar, Context context, int i, uae uaeVar, ule uleVar, bj5 bj5Var) {
        this.c = zeVar;
        this.d = context;
        this.b = i;
        this.e = uaeVar;
        this.f = uleVar;
        this.g = bj5Var;
    }

    public /* synthetic */ av(oha ohaVar, g6c g6cVar, TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument, aha ahaVar, int i, String str) {
        this.c = ohaVar;
        this.d = g6cVar;
        this.f = tL_inputMediaUploadedDocument;
        this.g = ahaVar;
        this.b = i;
        this.e = str;
    }

    public /* synthetic */ av(Context context, ule uleVar, byte[] bArr, e eVar, po9 po9Var, int i) {
        this.c = context;
        this.d = uleVar;
        this.e = bArr;
        this.f = eVar;
        this.g = po9Var;
        this.b = i;
    }

    public /* synthetic */ av(e eVar, ibc ibcVar, aw8 aw8Var, nlg nlgVar, int i, o7e o7eVar) {
        this.c = eVar;
        this.d = ibcVar;
        this.e = aw8Var;
        this.f = nlgVar;
        this.b = i;
        this.g = o7eVar;
    }

    public /* synthetic */ av(l lVar, int i, ev evVar, String str, zu zuVar, n3e n3eVar) {
        this.c = lVar;
        this.b = i;
        this.d = evVar;
        this.e = str;
        this.f = zuVar;
        this.g = n3eVar;
    }

    public /* synthetic */ av(LaunchActivity launchActivity, int i, an3 an3Var, e eVar, k2d k2dVar, String str) {
        this.c = launchActivity;
        this.b = i;
        this.d = an3Var;
        this.f = eVar;
        this.g = k2dVar;
        this.e = str;
    }
}
