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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lz3(Object obj, Object obj2, byte b) {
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
                bm.f3(new g33((mz3) obj2, (String) obj, tLObject, (byte) 17));
                break;
            case 1:
                bm.f3(new x24((fi4) obj2, (de) obj, b3));
                break;
            case 2:
                bm.f3(new x24((kj4) obj2, (de) obj, b2));
                break;
            case 3:
                bm.f3(new g33((ej4) obj2, tL_error, (cj4) obj, b2));
                break;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                bm.f3(new pi4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) obj, (byte) 3));
                break;
            case 5:
                bm.f3(new kp1((kr4) obj2, tL_error, tLObject, (qmc) obj, false, (byte) 20));
                break;
            case 6:
                bm.f3(new pi4((kr4) obj2, (Pair) obj, (byte) 9));
                break;
            case 7:
                bm.f3(new mj4(obj2, (Object) tLObject, obj, (byte) 6));
                break;
            case 8:
                bm.f3(new mj4((r25) obj2, (String) obj, tLObject, b4));
                break;
            case 9:
                bm.f3(new eb5((df5) obj2, tL_error, tLObject, (String) obj, (byte) 4));
                break;
            case 10:
                qj5 qj5Var = (qj5) obj2;
                if (Objects.equals(qj5Var.a.e, (String) obj)) {
                    bm.f3(new pj5(qj5Var, tLObject, b6));
                    break;
                }
                break;
            case 11:
                bm.f3(new eb5((zj5) obj2, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) obj, (byte) 7));
                break;
            case 12:
                gy5 gy5Var = (gy5) obj2;
                String str = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            bm.f3(new mj4(gy5Var, (TLRPC.TL_langPackString) langPackString, str, b3));
                            break;
                        }
                    }
                }
                break;
            case 13:
                String str2 = LaunchActivity.D1;
                bm.f3(new eb5((de) obj2, tLObject, (x8) obj, tL_error, (byte) 10));
                break;
            case 14:
                String str3 = LaunchActivity.D1;
                bm.f3(new pz5((LaunchActivity) obj2, tLObject, (uxb) obj, b5));
                break;
            case 15:
                bm.f3(new eb5((xb6) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 12));
                break;
            case 16:
                bm.f3(new pz5((sc6) obj2, tLObject, (String) obj, (byte) 11));
                break;
            case 17:
                bm.f3(new pz5((pc6) obj2, tLObject, (TLRPC.User) obj, (byte) 14));
                break;
            case 18:
                bm.f3(new eb5((pc6) obj2, tLObject, (HashSet) obj, tL_error, (byte) 14));
                break;
            case 19:
                io6 io6Var = (io6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    bm.f3(new pz5(io6Var, bundle, tLObject, (byte) 23));
                    break;
                } else {
                    bm.f3(new al6(io6Var, b5));
                    break;
                }
            case 20:
                bm.f3(new eb5((om6) obj2, tLObject, (String) obj, tL_error, (byte) 18));
                break;
            case 21:
                bm.f3(new pz5((mn6) obj2, tL_error, (TL_account.confirmPhone) obj, (byte) 27));
                break;
            case 22:
                bm.f3(new rn6((ho6) obj2, tLObject, (HashMap) obj, b5));
                break;
            case 23:
                bm.f3(new eb5((ho6) obj2, tL_error, tLObject, (String) obj, (byte) 22));
                break;
            case 24:
                my6 my6Var = (my6) obj2;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && vg4.r(tL_error.text)) {
                    my6Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    break;
                }
                break;
            case 25:
                bm.f3(new rn6((my6) obj2, tLObject, (TLRPC.Document) obj, b4));
                break;
            case 26:
                my6 my6Var2 = (my6) obj2;
                j25 j25Var = (j25) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    my6Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    my6Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (j25Var != null) {
                    bm.f3(j25Var);
                    break;
                }
                break;
            case 27:
                bm.f3(new rn6((byte) 16, obj2, obj, tLObject));
                break;
            case 28:
                bm.f3(new rn6(obj2, (Object) tLObject, obj, (byte) 19));
                break;
            default:
                ij7 ij7Var = (ij7) obj2;
                dq2 dq2Var = (dq2) obj;
                if (tL_error == null) {
                    ij7Var.Z3((TLRPC.Updates) tLObject, false);
                    if (dq2Var != null) {
                        bm.f3(dq2Var);
                        break;
                    }
                }
                break;
        }
    }
}
