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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class py3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ py3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 8;
        byte b3 = 2;
        byte b4 = 1;
        byte b5 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ol.d3(new dx2((qy3) obj2, (String) obj, tLObject, (byte) 19));
                break;
            case 1:
                ol.d3(new c24((ah4) obj2, (pd) obj, (byte) 24));
                break;
            case 2:
                ol.d3(new c24((gi4) obj2, (pd) obj, (byte) 28));
                break;
            case 3:
                ol.d3(new oh4((ai4) obj2, tL_error, (yh4) obj, b4));
                break;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                ol.d3(new ii4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) obj, b3));
                break;
            case 5:
                ol.d3(new cp1((hq4) obj2, tL_error, tLObject, (pic) obj, false, (byte) 20));
                break;
            case 6:
                ol.d3(new ii4((hq4) obj2, (Pair) obj, b2));
                break;
            case 7:
                ol.d3(new oh4(b2, (qw4) obj2, (yg7) obj, tLObject));
                break;
            case 8:
                ol.d3(new oh4(obj2, obj, (Object) tLObject, (byte) 9));
                break;
            case 9:
                ol.d3(new y95((nc5) obj2, tL_error, tLObject, (String) obj, (byte) 3));
                break;
            case 10:
                ch5 ch5Var = (ch5) obj2;
                if (Objects.equals(ch5Var.a.e, (String) obj)) {
                    ol.d3(new ii4(ch5Var, tLObject, (byte) 26));
                    break;
                }
                break;
            case 11:
                ol.d3(new y95((lh5) obj2, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) obj, (byte) 6));
                break;
            case 12:
                sv5 sv5Var = (sv5) obj2;
                String str = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            ol.d3(new oh4((Object) sv5Var, langPackString, (Object) str, (byte) 27));
                            break;
                        }
                    }
                }
                break;
            case 13:
                String str2 = LaunchActivity.C1;
                ol.d3(new y95((pd) obj2, tLObject, (u8) obj, tL_error, (byte) 10));
                break;
            case 14:
                String str3 = LaunchActivity.C1;
                ol.d3(new ow5((LaunchActivity) obj2, tLObject, (vtb) obj, false, (byte) 5));
                break;
            case 15:
                ol.d3(new y95((f96) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 11));
                break;
            case 16:
                ol.d3(new ow5((ba6) obj2, tLObject, (String) obj, false, (byte) 11));
                break;
            case 17:
                ol.d3(new ow5((y96) obj2, tLObject, (TLRPC.User) obj, false, (byte) 12));
                break;
            case 18:
                ol.d3(new y95((y96) obj2, tLObject, (HashSet) obj, tL_error, (byte) 13));
                break;
            case 19:
                rl6 rl6Var = (rl6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    ol.d3(new ow5(rl6Var, bundle, tLObject, (byte) 21));
                    break;
                } else {
                    ol.d3(new ji6(rl6Var, b3));
                    break;
                }
            case 20:
                ol.d3(new y95((wj6) obj2, tLObject, (String) obj, tL_error, (byte) 17));
                break;
            case 21:
                ol.d3(new ow5((uk6) obj2, tL_error, (TL_account.confirmPhone) obj, (byte) 25));
                break;
            case 22:
                ol.d3(new il6((ql6) obj2, tLObject, (HashMap) obj, b5));
                break;
            case 23:
                ol.d3(new y95((ql6) obj2, tL_error, tLObject, (String) obj, (byte) 21));
                break;
            case 24:
                gw6 gw6Var = (gw6) obj2;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && pf4.r(tL_error.text)) {
                    gw6Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    break;
                }
                break;
            case 25:
                ol.d3(new il6(obj2, (Object) tLObject, obj, (byte) 6));
                break;
            case 26:
                gw6 gw6Var2 = (gw6) obj2;
                b05 b05Var = (b05) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    gw6Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    gw6Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (b05Var != null) {
                    ol.d3(b05Var);
                    break;
                }
                break;
            case 27:
                ol.d3(new il6((byte) 14, obj2, obj, tLObject));
                break;
            case 28:
                ol.d3(new il6(obj2, (Object) tLObject, obj, (byte) 18));
                break;
            default:
                yg7 yg7Var = (yg7) obj2;
                ip2 ip2Var = (ip2) obj;
                if (tL_error == null) {
                    yg7Var.X3((TLRPC.Updates) tLObject, false);
                    if (ip2Var != null) {
                        ol.d3(ip2Var);
                        break;
                    }
                }
                break;
        }
    }
}
