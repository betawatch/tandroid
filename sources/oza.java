// default package

import android.content.Context;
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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oza implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oza(Object obj, Object obj2, byte b) {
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
        pl1 f0;
        long[] jArr;
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 1;
        byte b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                d2b d2bVar = (d2b) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    kh7.s1(d2bVar.a).k4(updates.users, false);
                    kh7.s1(d2bVar.a).d4(updates.chats, false);
                }
                pl.e3(new qza((Object) d2bVar, (Object) tL_error, (Object) tLObject, (Object) inputSavedStarGift, (byte) 0));
                break;
            case 1:
                pl.e3(new mza(tLObject, (f) obj2, (String) obj, b2));
                break;
            case 2:
                pl.e3(new mza(obj2, (Object) tLObject, obj, (byte) 7));
                break;
            case 3:
                pl.e3(new wh1((o4b) obj2, tLObject, tL_error, (fkc) obj));
                break;
            case 4:
                o8b o8bVar = (o8b) obj2;
                xjc xjcVar = (xjc) obj;
                byte b5 = o8bVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof TL_stats.TL_statsGraph) {
                        try {
                            f0 = c9b.f0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), b5, o8bVar.m);
                        } catch (JSONException e) {
                            jSONException = e;
                            str3 = null;
                        }
                        try {
                            str4 = ((TL_stats.TL_statsGraph) tLObject).zoom_token;
                            if (b5 == 4 && (jArr = f0.a) != null && jArr.length > 0) {
                                long j = jArr[jArr.length - 1];
                                o8bVar.e = new nxa(f0, j);
                                o8bVar.c = j;
                            }
                            str3 = str4;
                            str4 = f0;
                        } catch (JSONException e2) {
                            jSONException = e2;
                            str3 = str4;
                            str4 = f0;
                            jSONException.printStackTrace();
                            if (tLObject instanceof TL_stats.TL_statsGraphError) {
                            }
                            str = str4;
                            str2 = str3;
                            pl.e3(new qza((Object) o8bVar, (Object) str, (Object) str2, (Object) xjcVar, (byte) 3));
                            return;
                        }
                    } else {
                        str3 = null;
                    }
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        o8bVar.l = false;
                        o8bVar.a = true;
                        o8bVar.b = ((TL_stats.TL_statsGraphError) tLObject).error;
                    }
                    str = str4;
                    str2 = str3;
                } else {
                    str = null;
                    str2 = null;
                }
                pl.e3(new qza((Object) o8bVar, (Object) str, (Object) str2, (Object) xjcVar, (byte) 3));
                break;
            case 5:
                pl.e3(new qza(obj2, tLObject, obj, tL_error, (byte) 4));
                break;
            case 6:
                pl.e3(new qza(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 7));
                break;
            case 7:
                pl.e3(new qza(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 6));
                break;
            case 8:
                fcb fcbVar = (fcb) obj2;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) obj;
                if (tLObject instanceof TLRPC.TL_messages_foundStickerSets) {
                    pl.e3(new mza((Object) fcbVar, (Object) tL_messages_searchStickerSets, tLObject, (byte) 15));
                    break;
                }
                break;
            case 9:
                pl.e3(new mza(obj2, (Object) tLObject, obj, (byte) 17));
                break;
            case 10:
                pl.e3(new qza(obj2, tLObject, obj, tL_error, (byte) 8));
                break;
            case 11:
                pl.e3(new mza(obj2, (Object) tLObject, obj, (byte) 22));
                break;
            case 12:
                pl.e3(new qza((zrb) obj2, (qd) obj, tLObject, tL_error));
                break;
            case 13:
                pl.e3(new mza(obj2, (Object) tLObject, obj, (byte) 28));
                break;
            case 14:
                pl.e3(new hyb((lyb) obj2, (String) obj, tL_error, b4));
                break;
            case 15:
                lyb lybVar = (lyb) obj2;
                TL_account.updateTheme updatetheme = (TL_account.updateTheme) obj;
                lybVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    pl.e3(new mza((Object) lybVar, (Object) tL_error, (Object) updatetheme, (byte) 29));
                    break;
                } else {
                    pl.e3(new xdb(lybVar, (TLRPC.TL_theme) tLObject, (byte) 25));
                    break;
                }
            case 16:
                pl.e3(new hyb(obj2, (Object) tLObject, obj, (byte) 2));
                break;
            case 17:
                pl.e3(new hyb((b7c) obj2, (String) obj, tLObject, b2));
                break;
            case 18:
                pl.e3(new qza(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 16));
                break;
            case 19:
                pl.e3(new qza(obj2, tLObject, obj, tL_error, (byte) 20));
                break;
            case 20:
                efc efcVar = (efc) obj2;
                byte[] bArr = (byte[]) obj;
                if (tL_error != null) {
                    pl.e3(new zec(efcVar, tL_error, (byte) 3));
                    break;
                } else {
                    pl.e3(new xec(efcVar, bArr, b3));
                    break;
                }
            case 21:
                pl.f3(new qza((ajc) obj2, (String) obj, tL_error, tLObject), 2L);
                break;
            case 22:
                pl.e3(new hyb(obj2, (Object) tLObject, obj, (byte) 20));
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
                pl.e3(new cxc((o3d) obj2, tLObject, (n3d) obj, tL_error, (byte) 7));
                break;
            default:
                pl.e3(new ixc((b4d) obj2, (int[]) obj, (byte) 13));
                break;
        }
    }
}
