// default package

import android.os.Bundle;
import android.util.Pair;
import j$.util.Objects;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nz3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nz3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 29;
        byte b3 = 25;
        byte b4 = 8;
        byte b5 = 2;
        byte b6 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                bm.f3(new g33((oz3) obj2, (String) obj, tLObject, (byte) 17));
                break;
            case 1:
                bm.f3(new z24((hi4) obj2, (de) obj, b3));
                break;
            case 2:
                bm.f3(new z24((mj4) obj2, (de) obj, b2));
                break;
            case 3:
                bm.f3(new g33((gj4) obj2, tL_error, (ej4) obj, b2));
                break;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                bm.f3(new ri4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) obj, (byte) 3));
                break;
            case 5:
                bm.f3(new kp1((mr4) obj2, tL_error, tLObject, (xmc) obj, false, (byte) 20));
                break;
            case 6:
                bm.f3(new ri4((mr4) obj2, (Pair) obj, (byte) 9));
                break;
            case 7:
                bm.f3(new oj4(obj2, (Object) tLObject, obj, (byte) 6));
                break;
            case 8:
                bm.f3(new oj4((t25) obj2, (String) obj, tLObject, b4));
                break;
            case 9:
                bm.f3(new gb5((ff5) obj2, tL_error, tLObject, (String) obj, (byte) 4));
                break;
            case 10:
                sj5 sj5Var = (sj5) obj2;
                if (Objects.equals(sj5Var.a.e, (String) obj)) {
                    bm.f3(new rj5(sj5Var, tLObject, b6));
                    break;
                }
                break;
            case 11:
                bm.f3(new gb5((bk5) obj2, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) obj, (byte) 7));
                break;
            case 12:
                iy5 iy5Var = (iy5) obj2;
                String str = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            bm.f3(new oj4(iy5Var, (TLRPC.TL_langPackString) langPackString, str, b3));
                            break;
                        }
                    }
                }
                break;
            case 13:
                String str2 = LaunchActivity.D1;
                bm.f3(new gb5((de) obj2, tLObject, (x8) obj, tL_error, (byte) 10));
                break;
            case 14:
                String str3 = LaunchActivity.D1;
                bm.f3(new rz5((LaunchActivity) obj2, tLObject, (byb) obj, b5));
                break;
            case 15:
                bm.f3(new gb5((zb6) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 12));
                break;
            case 16:
                bm.f3(new rz5((uc6) obj2, tLObject, (String) obj, (byte) 11));
                break;
            case 17:
                bm.f3(new rz5((rc6) obj2, tLObject, (TLRPC.User) obj, (byte) 14));
                break;
            case 18:
                bm.f3(new gb5((rc6) obj2, tLObject, (HashSet) obj, tL_error, (byte) 14));
                break;
            case 19:
                ko6 ko6Var = (ko6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    bm.f3(new rz5(ko6Var, bundle, tLObject, (byte) 23));
                    break;
                } else {
                    bm.f3(new cl6(ko6Var, b5));
                    break;
                }
            case 20:
                bm.f3(new gb5((qm6) obj2, tLObject, (String) obj, tL_error, (byte) 18));
                break;
            case 21:
                bm.f3(new rz5((on6) obj2, tL_error, (TL_account.confirmPhone) obj, (byte) 27));
                break;
            case 22:
                bm.f3(new tn6((jo6) obj2, tLObject, (HashMap) obj, b5));
                break;
            case 23:
                bm.f3(new gb5((jo6) obj2, tL_error, tLObject, (String) obj, (byte) 22));
                break;
            case 24:
                py6 py6Var = (py6) obj2;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && xg4.r(tL_error.text)) {
                    py6Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    break;
                }
                break;
            case 25:
                bm.f3(new tn6((py6) obj2, tLObject, (TLRPC.Document) obj, b4));
                break;
            case 26:
                py6 py6Var2 = (py6) obj2;
                l25 l25Var = (l25) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    py6Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    py6Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (l25Var != null) {
                    bm.f3(l25Var);
                    break;
                }
                break;
            case 27:
                bm.f3(new tn6((byte) 16, obj2, obj, tLObject));
                break;
            case 28:
                bm.f3(new tn6(obj2, (Object) tLObject, obj, (byte) 19));
                break;
            default:
                lj7 lj7Var = (lj7) obj2;
                dq2 dq2Var = (dq2) obj;
                if (tL_error == null) {
                    lj7Var.Z3((TLRPC.Updates) tLObject, false);
                    if (dq2Var != null) {
                        bm.f3(dq2Var);
                        break;
                    }
                }
                break;
        }
    }
}
