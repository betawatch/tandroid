// default package

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g1b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g1b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0200  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        String str2;
        String str3;
        JSONException jSONException;
        xl1 g0;
        long[] jArr;
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 7;
        byte b4 = 1;
        byte b5 = 23;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                am.f3(new j0b(tLObject, (f) obj2, (String) obj, b3));
                break;
            case 1:
                am.f3(new j0b(obj2, (Object) tLObject, obj, (byte) 8));
                break;
            case 2:
                am.f3(new ei1((o5b) obj2, tLObject, tL_error, (xkc) obj));
                break;
            case 3:
                o9b o9bVar = (o9b) obj2;
                pkc pkcVar = (pkc) obj;
                byte b6 = o9bVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof TL_stats.TL_statsGraph) {
                        try {
                            g0 = cab.g0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), b6, o9bVar.m);
                        } catch (JSONException e) {
                            jSONException = e;
                            str3 = null;
                        }
                        try {
                            str4 = ((TL_stats.TL_statsGraph) tLObject).zoom_token;
                            if (b6 == 4 && (jArr = g0.a) != null && jArr.length > 0) {
                                long j = jArr[jArr.length - 1];
                                o9bVar.e = new mya(g0, j);
                                o9bVar.c = j;
                            }
                            str3 = str4;
                            str4 = g0;
                        } catch (JSONException e2) {
                            jSONException = e2;
                            str3 = str4;
                            str4 = g0;
                            jSONException.printStackTrace();
                            if (tLObject instanceof TL_stats.TL_statsGraphError) {
                            }
                            str = str4;
                            str2 = str3;
                            am.f3(new p0b((Object) o9bVar, (Object) str, (Object) str2, (Object) pkcVar, (byte) 3));
                            return;
                        }
                    } else {
                        str3 = null;
                    }
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        o9bVar.l = false;
                        o9bVar.a = true;
                        o9bVar.b = ((TL_stats.TL_statsGraphError) tLObject).error;
                    }
                    str = str4;
                    str2 = str3;
                } else {
                    str = null;
                    str2 = null;
                }
                am.f3(new p0b((Object) o9bVar, (Object) str, (Object) str2, (Object) pkcVar, (byte) 3));
                break;
            case 4:
                am.f3(new p0b(obj2, tLObject, obj, tL_error, (byte) 4));
                break;
            case 5:
                am.f3(new p0b(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 7));
                break;
            case 6:
                am.f3(new p0b(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 6));
                break;
            case 7:
                gdb gdbVar = (gdb) obj2;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) obj;
                if (tLObject instanceof TLRPC.TL_messages_foundStickerSets) {
                    am.f3(new j0b((Object) gdbVar, (Object) tL_messages_searchStickerSets, tLObject, (byte) 16));
                    break;
                }
                break;
            case 8:
                am.f3(new j0b(obj2, (Object) tLObject, obj, (byte) 18));
                break;
            case 9:
                am.f3(new p0b(obj2, tLObject, obj, tL_error, (byte) 8));
                break;
            case 10:
                am.f3(new j0b((zhb) obj2, tLObject, (li7) obj, b5));
                break;
            case 11:
                am.f3(new p0b((xsb) obj2, (ce) obj, tLObject, tL_error));
                break;
            case 12:
                am.f3(new j0b(obj2, (Object) tLObject, obj, (byte) 29));
                break;
            case 13:
                am.f3(new ezb((hzb) obj2, (String) obj, tL_error));
                break;
            case 14:
                hzb hzbVar = (hzb) obj2;
                TL_account.updateTheme updatetheme = (TL_account.updateTheme) obj;
                hzbVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    am.f3(new ezb(hzbVar, tL_error, updatetheme, b2));
                    break;
                } else {
                    am.f3(new nqb((Object) hzbVar, tLObject, (byte) 5));
                    break;
                }
            case 15:
                am.f3(new ezb((f1c) obj2, tLObject, (SharedPreferences) obj, (byte) 3));
                break;
            case 16:
                am.f3(new ezb((v7c) obj2, (String) obj, tLObject, b3));
                break;
            case 17:
                am.f3(new p0b(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 15));
                break;
            case 18:
                am.f3(new p0b(obj2, tLObject, obj, tL_error, (byte) 19));
                break;
            case 19:
                tfc tfcVar = (tfc) obj2;
                byte[] bArr = (byte[]) obj;
                if (tL_error != null) {
                    am.f3(new pfc(tfcVar, tL_error, (byte) 2));
                    break;
                } else {
                    am.f3(new ofc(tfcVar, bArr, b4));
                    break;
                }
            case 20:
                am.g3(new p0b((qjc) obj2, (String) obj, tL_error, tLObject), 2L);
                break;
            case 21:
                am.f3(new ezb((orc) obj2, tLObject, (TL_stories.TL_stories_getStoriesViews) obj, (byte) 21));
                break;
            case 22:
                VoIPPreNotificationService.lambda$acknowledge$3((Context) obj2, (Runnable) obj, tLObject, tL_error);
                break;
            case 23:
                ((VoIPService) obj2).lambda$startGroupCheckShortpoll$67((TL_phone.checkGroupCall) obj, tLObject, tL_error);
                break;
            case 24:
                ((VoIPService) obj2).lambda$startOutgoingCall$10((byte[]) obj, tLObject, tL_error);
                break;
            case 25:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$35((k5) obj, tLObject, tL_error);
                break;
            case 26:
                am.f3(new uxc((g4d) obj2, tLObject, (f4d) obj, tL_error, (byte) 6));
                break;
            default:
                am.f3(new xvc((u4d) obj2, (int[]) obj, b5));
                break;
        }
    }
}
