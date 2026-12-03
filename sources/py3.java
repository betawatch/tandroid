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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                ol.d3(new c24((bh4) obj2, (pd) obj, (byte) 24));
                break;
            case 2:
                ol.d3(new c24((hi4) obj2, (pd) obj, (byte) 28));
                break;
            case 3:
                ol.d3(new ph4((bi4) obj2, tL_error, (zh4) obj, b4));
                break;
            case 4:
                FiltersSetupActivity filtersSetupActivity = (FiltersSetupActivity) obj2;
                filtersSetupActivity.getClass();
                ol.d3(new ji4(filtersSetupActivity, (TLRPC.TL_messages_toggleDialogFilterTags) obj, b3));
                break;
            case 5:
                ol.d3(new cp1((iq4) obj2, tL_error, tLObject, (qic) obj, false, (byte) 20));
                break;
            case 6:
                ol.d3(new ji4((iq4) obj2, (Pair) obj, b2));
                break;
            case 7:
                ol.d3(new ph4(b2, (rw4) obj2, (zg7) obj, tLObject));
                break;
            case 8:
                ol.d3(new ph4(obj2, obj, (Object) tLObject, (byte) 9));
                break;
            case 9:
                ol.d3(new z95((oc5) obj2, tL_error, tLObject, (String) obj, (byte) 3));
                break;
            case 10:
                dh5 dh5Var = (dh5) obj2;
                if (Objects.equals(dh5Var.a.e, (String) obj)) {
                    ol.d3(new ji4(dh5Var, tLObject, (byte) 26));
                    break;
                }
                break;
            case 11:
                ol.d3(new z95((mh5) obj2, tL_error, tLObject, (TLRPC.TL_channels_getParticipants) obj, (byte) 6));
                break;
            case 12:
                tv5 tv5Var = (tv5) obj2;
                String str = (String) obj;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    if (!vector.objects.isEmpty()) {
                        TLRPC.LangPackString langPackString = (TLRPC.LangPackString) vector.objects.get(0);
                        if (langPackString instanceof TLRPC.TL_langPackString) {
                            ol.d3(new ph4((Object) tv5Var, langPackString, (Object) str, (byte) 27));
                            break;
                        }
                    }
                }
                break;
            case 13:
                String str2 = LaunchActivity.C1;
                ol.d3(new z95((pd) obj2, tLObject, (u8) obj, tL_error, (byte) 10));
                break;
            case 14:
                String str3 = LaunchActivity.C1;
                ol.d3(new pw5((LaunchActivity) obj2, tLObject, (wtb) obj, false, (byte) 5));
                break;
            case 15:
                ol.d3(new z95((g96) obj2, (TLRPC.TL_chatInviteExported) obj, tL_error, tLObject, (byte) 11));
                break;
            case 16:
                ol.d3(new pw5((ca6) obj2, tLObject, (String) obj, false, (byte) 11));
                break;
            case 17:
                ol.d3(new pw5((z96) obj2, tLObject, (TLRPC.User) obj, false, (byte) 12));
                break;
            case 18:
                ol.d3(new z95((z96) obj2, tLObject, (HashSet) obj, tL_error, (byte) 13));
                break;
            case 19:
                sl6 sl6Var = (sl6) obj2;
                Bundle bundle = (Bundle) obj;
                if (tLObject != null && !(((TLRPC.auth_SentCode) tLObject).type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
                    ol.d3(new pw5(sl6Var, bundle, tLObject, (byte) 21));
                    break;
                } else {
                    ol.d3(new ki6(sl6Var, b3));
                    break;
                }
            case 20:
                ol.d3(new z95((xj6) obj2, tLObject, (String) obj, tL_error, (byte) 17));
                break;
            case 21:
                ol.d3(new pw5((vk6) obj2, tL_error, (TL_account.confirmPhone) obj, (byte) 25));
                break;
            case 22:
                ol.d3(new jl6((rl6) obj2, tLObject, (HashMap) obj, b5));
                break;
            case 23:
                ol.d3(new z95((rl6) obj2, tL_error, tLObject, (String) obj, (byte) 21));
                break;
            case 24:
                hw6 hw6Var = (hw6) obj2;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && qf4.r(tL_error.text)) {
                    hw6Var.getFileRefController().u(new Object[]{tL_messages_saveGif}, "gif");
                    break;
                }
                break;
            case 25:
                ol.d3(new jl6(obj2, (Object) tLObject, obj, (byte) 6));
                break;
            case 26:
                hw6 hw6Var2 = (hw6) obj2;
                c05 c05Var = (c05) obj;
                int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                if (tLObject instanceof TLRPC.TL_attachMenuBotsNotModified) {
                    hw6Var2.x1(null, 0L, currentTimeMillis, false);
                } else if (tLObject instanceof TLRPC.TL_attachMenuBots) {
                    TLRPC.TL_attachMenuBots tL_attachMenuBots = (TLRPC.TL_attachMenuBots) tLObject;
                    hw6Var2.x1(tL_attachMenuBots, tL_attachMenuBots.hash, currentTimeMillis, false);
                }
                if (c05Var != null) {
                    ol.d3(c05Var);
                    break;
                }
                break;
            case 27:
                ol.d3(new jl6((byte) 14, obj2, obj, tLObject));
                break;
            case 28:
                ol.d3(new jl6(obj2, (Object) tLObject, obj, (byte) 18));
                break;
            default:
                zg7 zg7Var = (zg7) obj2;
                ip2 ip2Var = (ip2) obj;
                if (tL_error == null) {
                    zg7Var.X3((TLRPC.Updates) tLObject, false);
                    if (ip2Var != null) {
                        ol.d3(ip2Var);
                        break;
                    }
                }
                break;
        }
    }
}
