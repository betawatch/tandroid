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
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dva implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dva(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0209  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        String str2;
        String str3;
        JSONException jSONException;
        long[] jArr;
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 28;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                sxa sxaVar = (sxa) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ye7.t1(sxaVar.a).k4(updates.users, false);
                    ye7.t1(sxaVar.a).d4(updates.chats, false);
                }
                hm.c3(new as8((kp7) sxaVar, tL_error, tLObject, (Object) inputSavedStarGift, (byte) 29));
                break;
            case 1:
                hm.c3(new cu9(tLObject, (f) obj2, (String) obj, b3));
                break;
            case 2:
                hm.c3(new cu9(obj2, (Object) tLObject, obj, (byte) 29));
                break;
            case 3:
                hm.c3(new vh1((e0b) obj2, tLObject, tL_error, (rfc) obj));
                break;
            case 4:
                c4b c4bVar = (c4b) obj2;
                jfc jfcVar = (jfc) obj;
                byte b4 = c4bVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof TL_stats.TL_statsGraph) {
                        try {
                            ol1 f0 = q4b.f0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), b4, c4bVar.m);
                            try {
                                str4 = ((TL_stats.TL_statsGraph) tLObject).zoom_token;
                                if (b4 == 4 && (jArr = f0.a) != null && jArr.length > 0) {
                                    long j = jArr[jArr.length - 1];
                                    c4bVar.e = new dta(f0, j);
                                    c4bVar.c = j;
                                }
                                str3 = str4;
                                str4 = f0;
                            } catch (JSONException e) {
                                jSONException = e;
                                str3 = str4;
                                str4 = f0;
                                jSONException.printStackTrace();
                                if (tLObject instanceof TL_stats.TL_statsGraphError) {
                                }
                                str = str4;
                                str2 = str3;
                                hm.c3(new gwa((Object) c4bVar, (Object) str, (Object) str2, (Object) jfcVar, (byte) 2));
                                return;
                            }
                        } catch (JSONException e2) {
                            jSONException = e2;
                            str3 = null;
                        }
                    } else {
                        str3 = null;
                    }
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        c4bVar.l = false;
                        c4bVar.a = true;
                        c4bVar.b = ((TL_stats.TL_statsGraphError) tLObject).error;
                    }
                    str = str4;
                    str2 = str3;
                } else {
                    str = null;
                    str2 = null;
                }
                hm.c3(new gwa((Object) c4bVar, (Object) str, (Object) str2, (Object) jfcVar, (byte) 2));
                break;
            case 5:
                hm.c3(new gwa(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 3));
                break;
            case 6:
                hm.c3(new gwa(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 6));
                break;
            case 7:
                hm.c3(new gwa(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 5));
                break;
            case 8:
                v7b v7bVar = (v7b) obj2;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) obj;
                if (tLObject instanceof TLRPC.TL_messages_foundStickerSets) {
                    hm.c3(new kza(v7bVar, tL_messages_searchStickerSets, (TLRPC.TL_messages_foundStickerSets) tLObject, (byte) 7));
                    break;
                }
                break;
            case 9:
                hm.c3(new kza((m8b) obj2, tLObject, (Runnable) obj, (byte) 9));
                break;
            case 10:
                hm.c3(new gwa(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 7));
                break;
            case 11:
                hm.c3(new kza((rcb) obj2, tLObject, (ye7) obj, (byte) 14));
                break;
            case 12:
                hm.c3(new gwa(obj2, obj, (Object) tLObject, (Object) tL_error, (byte) 10));
                break;
            case 13:
                hm.c3(new kza((arb) obj2, tLObject, (arb) obj, (byte) 20));
                break;
            case 14:
                hm.c3(new kza((aub) obj2, (String) obj, tL_error, (byte) 22));
                break;
            case 15:
                aub aubVar = (aub) obj2;
                TL_account.updateTheme updatetheme = (TL_account.updateTheme) obj;
                aubVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    hm.c3(new kza(aubVar, tL_error, updatetheme, (byte) 21));
                    break;
                } else {
                    hm.c3(new wbb((Object) aubVar, tLObject, (byte) 10));
                    break;
                }
            case 16:
                hm.c3(new kza((yvb) obj2, tLObject, (SharedPreferences) obj, (byte) 24));
                break;
            case 17:
                hm.c3(new kza((q2c) obj2, (String) obj, tLObject, b3));
                break;
            case 18:
                hm.c3(new gwa(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 15));
                break;
            case 19:
                hm.c3(new gwa(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 19));
                break;
            case 20:
                rac racVar = (rac) obj2;
                byte[] bArr = (byte[]) obj;
                if (tL_error != null) {
                    hm.c3(new lac(racVar, tL_error, (byte) 3));
                    break;
                } else {
                    hm.c3(new jac(racVar, bArr, b2));
                    break;
                }
            case 21:
                hm.d3(new gwa(obj2, obj, (Object) tL_error, (Object) tLObject, (byte) 22), 2L);
                break;
            case 22:
                hm.c3(new c9c((jmc) obj2, tLObject, (TL_stories.TL_stories_getStoriesViews) obj));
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
                hm.c3(new msc((qyc) obj2, tLObject, (pyc) obj, tL_error, (byte) 6));
                break;
            default:
                hm.c3(new xmc((czc) obj2, (int[]) obj, b3));
                break;
        }
    }
}
