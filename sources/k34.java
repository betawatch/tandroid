// default package

import android.os.Bundle;
import android.util.Pair;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k34 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k34(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        int i;
        byte b = this.a;
        byte b2 = 17;
        byte b3 = 25;
        byte b4 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                an.h3(new o33((l34) obj2, (String) obj, tLObject, (byte) 18));
                break;
            case 1:
                wg wgVar = (wg) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (tL_error != null) {
                    str = tL_error.text;
                    i = tL_error.code;
                } else {
                    str = null;
                    i = 0;
                }
                boolean z = tLObject instanceof TLRPC.TL_boolTrue;
                int i2 = -3;
                if (str == null) {
                    if (z) {
                        i2 = -1;
                    }
                } else if (str.equals("ACCESS_DENIED")) {
                    i2 = -2;
                } else {
                    if (i == 420) {
                        try {
                            i2 = Math.max(0, Integer.parseInt(str.substring(str.lastIndexOf(95) + 1)));
                        } catch (NumberFormatException unused) {
                        }
                    }
                    if (i < 0 || i >= 500 || str.contains("TIMEOUT") || str.equals("ENGINE_SWITCHED") || str.equals("TL_VERIFICATION_ERROR")) {
                        i2 = -4;
                    }
                }
                mi4.e.postRunnable(new bs7(wgVar, i2, arrayList, b3), 0L);
                break;
            case 2:
                an.h3(new d34((tm4) obj2, (df) obj, (byte) 29));
                break;
            case 3:
                an.h3(new dn4((yn4) obj2, (df) obj, (byte) 3));
                break;
            case 4:
                an.h3(new in4((sn4) obj2, tL_error, (rn4) obj, b4));
                break;
            case 5:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                an.h3(new dn4(filtersSetupActivity, (kad) obj, (byte) 7));
                break;
            case 6:
                an.h3(new wq1((gw4) obj2, tL_error, tLObject, (ege) obj, (byte) 18));
                break;
            case 7:
                an.h3(new dn4((gw4) obj2, (Pair) obj, b2));
                break;
            case 8:
                an.h3(new in4((a35) obj2, tLObject, (wp7) obj));
                break;
            case 9:
                an.h3(new in4(obj2, obj, (Object) tLObject, (byte) 10));
                break;
            case 10:
                an.h3(new mi5(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 2));
                break;
            case 11:
                jp5 jp5Var = (jp5) obj2;
                if (Objects.equals(jp5Var.a.e, (String) obj)) {
                    an.h3(new xe5(jp5Var, tLObject, (byte) 9));
                    break;
                }
                break;
            case 12:
                an.h3(new mi5(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 5));
                break;
            case 13:
                m46 m46Var = (m46) obj2;
                String str2 = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            an.h3(new in4((Object) m46Var, langPackString, (Object) str2, (byte) 28));
                            break;
                        }
                    }
                }
                break;
            case 14:
                String str3 = LaunchActivity.I1;
                an.h3(new mi5(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 8));
                break;
            case 15:
                String str4 = LaunchActivity.I1;
                an.h3(new a56(obj2, (Object) tLObject, obj, (byte) 5));
                break;
            case 16:
                an.h3(new mi5(obj2, obj, (Object) tL_error, (Object) tLObject, (byte) 10));
                break;
            case 17:
                an.h3(new a56(obj2, (Object) tLObject, obj, (byte) 14));
                break;
            case 18:
                an.h3(new a56(obj2, (Object) tLObject, (TLRPC.User) obj, b2));
                break;
            case 19:
                an.h3(new mi5((zi6) obj2, tLObject, (HashSet) obj, tL_error));
                break;
            case 20:
                vu6 vu6Var = (vu6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    an.h3(new a56((Object) vu6Var, (Object) bundle, (Object) tLObject, (byte) 26));
                    break;
                } else {
                    an.h3(new kr6(vu6Var, (byte) 2));
                    break;
                }
                break;
            case 21:
                an.h3(new mi5((zs6) obj2, tLObject, (String) obj, tL_error));
                break;
            case 22:
                an.h3(new pt6(obj2, (Object) tL_error, obj, b4));
                break;
            case 23:
                an.h3(new pt6(obj2, tLObject, obj, (byte) 6));
                break;
            case 24:
                an.h3(new mi5(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 20));
                break;
            case 25:
                c57 c57Var = (c57) obj2;
                d9d d9dVar = (d9d) obj;
                if (tL_error != null && il4.r(tL_error.text)) {
                    c57Var.getFileRefController().u(new Object[]{d9dVar}, "gif");
                    break;
                }
                break;
            case 26:
                an.h3(new pt6(obj2, tLObject, obj, (byte) 12));
                break;
            case 27:
                c57 c57Var2 = (c57) obj2;
                i75 i75Var = (i75) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    c57Var2.y1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    c57Var2.y1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (i75Var != null) {
                    an.h3(i75Var);
                    break;
                }
                break;
            case 28:
                an.h3(new pt6(obj2, obj, (Object) tLObject, (byte) 20));
                break;
            default:
                an.h3(new pt6(obj2, tLObject, obj, b3));
                break;
        }
    }
}
