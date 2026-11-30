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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tua implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tua(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01fe  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        String str2;
        String str3;
        JSONException jSONException;
        qk1 d0;
        long[] jArr;
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 4;
        byte b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                kxa kxaVar = (kxa) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ce7.s1(kxaVar.a).j4(updates.users, false);
                    ce7.s1(kxaVar.a).c4(updates.chats, false);
                }
                gl.d3(new uua((Object) kxaVar, (Object) tL_error, (Object) tLObject, (Object) inputSavedStarGift, (byte) 0));
                break;
            case 1:
                gl.d3(new dva(tLObject, (f) obj2, (String) obj, b3));
                break;
            case 2:
                gl.d3(new dva(obj2, (Object) tLObject, (Runnable) obj, (byte) 5));
                break;
            case 3:
                gl.d3(new xg1((wza) obj2, tLObject, tL_error, (gfc) obj));
                break;
            case 4:
                w3b w3bVar = (w3b) obj2;
                yec yecVar = (yec) obj;
                byte b5 = w3bVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof TL_stats.TL_statsGraph) {
                        try {
                            d0 = k4b.d0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), b5, w3bVar.m);
                        } catch (JSONException e) {
                            jSONException = e;
                            str3 = null;
                        }
                        try {
                            str4 = ((TL_stats.TL_statsGraph) tLObject).zoom_token;
                            if (b5 == 4 && (jArr = d0.a) != null && jArr.length > 0) {
                                long j = jArr[jArr.length - 1];
                                w3bVar.e = new usa(d0, j);
                                w3bVar.c = j;
                            }
                            str3 = str4;
                            str4 = d0;
                        } catch (JSONException e2) {
                            jSONException = e2;
                            str3 = str4;
                            str4 = d0;
                            jSONException.printStackTrace();
                            if (tLObject instanceof TL_stats.TL_statsGraphError) {
                            }
                            str = str4;
                            str2 = str3;
                            gl.d3(new uua((Object) w3bVar, (Object) str, (Object) str2, (Object) yecVar, (byte) 3));
                            return;
                        }
                    } else {
                        str3 = null;
                    }
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        w3bVar.l = false;
                        w3bVar.a = true;
                        w3bVar.b = ((TL_stats.TL_statsGraphError) tLObject).error;
                    }
                    str = str4;
                    str2 = str3;
                } else {
                    str = null;
                    str2 = null;
                }
                gl.d3(new uua((Object) w3bVar, (Object) str, (Object) str2, (Object) yecVar, (byte) 3));
                break;
            case 5:
                gl.d3(new uua(obj2, tLObject, obj, tL_error, (byte) 4));
                break;
            case 6:
                gl.d3(new uua(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 7));
                break;
            case 7:
                gl.d3(new uua(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 6));
                break;
            case 8:
                o7b o7bVar = (o7b) obj2;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) obj;
                if (tLObject instanceof TLRPC.TL_messages_foundStickerSets) {
                    gl.d3(new dva((Object) o7bVar, (Object) tL_messages_searchStickerSets, tLObject, (byte) 13));
                    break;
                }
                break;
            case 9:
                gl.d3(new dva(obj2, (Object) tLObject, (Runnable) obj, (byte) 15));
                break;
            case 10:
                gl.d3(new uua(obj2, tLObject, obj, tL_error, (byte) 8));
                break;
            case 11:
                gl.d3(new dva(obj2, (Object) tLObject, obj, (byte) 20));
                break;
            case 12:
                gl.d3(new uua((dnb) obj2, (hd) obj, tLObject, tL_error));
                break;
            case 13:
                gl.d3(new dva(obj2, (Object) tLObject, obj, (byte) 26));
                break;
            case 14:
                gl.d3(new dva(obj2, obj, (Object) tL_error, (byte) 28));
                break;
            case 15:
                ntb ntbVar = (ntb) obj2;
                TL_account.updateTheme updatetheme = (TL_account.updateTheme) obj;
                ntbVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    gl.d3(new dva((Object) ntbVar, (Object) tL_error, (Object) updatetheme, (byte) 27));
                    break;
                } else {
                    gl.d3(new pbb((Object) ntbVar, tLObject, (byte) 12));
                    break;
                }
            case 16:
                gl.d3(new nvb((ovb) obj2, tLObject, (SharedPreferences) obj, b4));
                break;
            case 17:
                gl.d3(new nvb(b3, (f2c) obj2, (String) obj, tLObject));
                break;
            case 18:
                gl.d3(new uua(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 16));
                break;
            case 19:
                gl.d3(new uua(obj2, tLObject, obj, tL_error, (byte) 20));
                break;
            case 20:
                gac gacVar = (gac) obj2;
                byte[] bArr = (byte[]) obj;
                if (tL_error != null) {
                    gl.d3(new bac(gacVar, tL_error, (byte) 3));
                    break;
                } else {
                    gl.d3(new z9c(gacVar, bArr, b2));
                    break;
                }
            case 21:
                gl.e3(new uua((bec) obj2, (String) obj, tL_error, tLObject), 2L);
                break;
            case 22:
                gl.d3(new nvb(obj2, (Object) tLObject, obj, (byte) 18));
                break;
            case 23:
                VoIPPreNotificationService.lambda$acknowledge$3((Context) obj2, (Runnable) obj, tLObject, tL_error);
                break;
            case 24:
                ((VoIPService) obj2).lambda$startGroupCheckShortpoll$67((TL_phone.checkGroupCall) obj, tLObject, tL_error);
                break;
            case 25:
                ((VoIPService) obj2).lambda$startOutgoingCall$10((byte[]) obj, tLObject, tL_error);
                break;
            case 26:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$35((k5) obj, tLObject, tL_error);
                break;
            case 27:
                gl.d3(new csc((gyc) obj2, tLObject, (fyc) obj, tL_error, (byte) 7));
                break;
            default:
                gl.d3(new ryc((syc) obj2, (int[]) obj, b4));
                break;
        }
    }
}
