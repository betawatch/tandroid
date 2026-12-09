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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u0b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u0b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ff  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        String str2;
        String str3;
        JSONException jSONException;
        am1 f0;
        long[] jArr;
        byte b = this.a;
        byte b2 = 6;
        byte b3 = 1;
        byte b4 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                h3b h3bVar = (h3b) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    xi7.s1(h3bVar.a).k4(updates.users, false);
                    xi7.s1(h3bVar.a).d4(updates.chats, false);
                }
                bm.f3(new x0b((Object) h3bVar, (Object) tL_error, (Object) tLObject, (Object) inputSavedStarGift, (byte) 0));
                break;
            case 1:
                bm.f3(new n0b(tLObject, (f) obj2, (String) obj, b2));
                break;
            case 2:
                bm.f3(new n0b(obj2, (Object) tLObject, obj, (byte) 7));
                break;
            case 3:
                bm.f3(new gi1((s5b) obj2, tLObject, tL_error, (glc) obj));
                break;
            case 4:
                t9b t9bVar = (t9b) obj2;
                ykc ykcVar = (ykc) obj;
                byte b5 = t9bVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof TL_stats.TL_statsGraph) {
                        try {
                            f0 = hab.f0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), b5, t9bVar.m);
                        } catch (JSONException e) {
                            jSONException = e;
                            str3 = null;
                        }
                        try {
                            str4 = ((TL_stats.TL_statsGraph) tLObject).zoom_token;
                            if (b5 == 4 && (jArr = f0.a) != null && jArr.length > 0) {
                                long j = jArr[jArr.length - 1];
                                t9bVar.e = new sya(f0, j);
                                t9bVar.c = j;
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
                            bm.f3(new x0b((Object) t9bVar, (Object) str, (Object) str2, (Object) ykcVar, (byte) 3));
                            return;
                        }
                    } else {
                        str3 = null;
                    }
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        t9bVar.l = false;
                        t9bVar.a = true;
                        t9bVar.b = ((TL_stats.TL_statsGraphError) tLObject).error;
                    }
                    str = str4;
                    str2 = str3;
                } else {
                    str = null;
                    str2 = null;
                }
                bm.f3(new x0b((Object) t9bVar, (Object) str, (Object) str2, (Object) ykcVar, (byte) 3));
                break;
            case 5:
                bm.f3(new x0b(obj2, tLObject, obj, tL_error, (byte) 4));
                break;
            case 6:
                bm.f3(new x0b(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 7));
                break;
            case 7:
                bm.f3(new x0b(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 6));
                break;
            case 8:
                ldb ldbVar = (ldb) obj2;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) obj;
                if (tLObject instanceof TLRPC.TL_messages_foundStickerSets) {
                    bm.f3(new n0b((Object) ldbVar, (Object) tL_messages_searchStickerSets, tLObject, (byte) 15));
                    break;
                }
                break;
            case 9:
                bm.f3(new n0b(obj2, (Object) tLObject, obj, (byte) 17));
                break;
            case 10:
                bm.f3(new x0b(obj2, tLObject, obj, tL_error, (byte) 8));
                break;
            case 11:
                bm.f3(new n0b(obj2, (Object) tLObject, obj, (byte) 22));
                break;
            case 12:
                bm.f3(new x0b((ctb) obj2, (de) obj, tLObject, tL_error));
                break;
            case 13:
                bm.f3(new n0b(obj2, (Object) tLObject, obj, (byte) 28));
                break;
            case 14:
                bm.f3(new izb((mzb) obj2, (String) obj, tL_error, b4));
                break;
            case 15:
                mzb mzbVar = (mzb) obj2;
                TL_account.updateTheme updatetheme = (TL_account.updateTheme) obj;
                mzbVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    bm.f3(new n0b((Object) mzbVar, (Object) tL_error, (Object) updatetheme, (byte) 29));
                    break;
                } else {
                    bm.f3(new rqb((Object) mzbVar, tLObject, (byte) 5));
                    break;
                }
            case 16:
                bm.f3(new izb(obj2, (Object) tLObject, obj, (byte) 2));
                break;
            case 17:
                bm.f3(new izb((b8c) obj2, (String) obj, tLObject, b2));
                break;
            case 18:
                bm.f3(new x0b(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 16));
                break;
            case 19:
                bm.f3(new x0b(obj2, tLObject, obj, tL_error, (byte) 20));
                break;
            case 20:
                fgc fgcVar = (fgc) obj2;
                byte[] bArr = (byte[]) obj;
                if (tL_error != null) {
                    bm.f3(new agc(fgcVar, tL_error, (byte) 3));
                    break;
                } else {
                    bm.f3(new yfc(fgcVar, bArr, b3));
                    break;
                }
            case 21:
                bm.g3(new x0b((akc) obj2, (String) obj, tL_error, tLObject), 2L);
                break;
            case 22:
                bm.f3(new izb(obj2, (Object) tLObject, obj, (byte) 20));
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
                bm.f3(new cyc((q4d) obj2, tLObject, (p4d) obj, tL_error, (byte) 7));
                break;
            default:
                bm.f3(new gwc((e5d) obj2, (int[]) obj, (byte) 23));
                break;
        }
    }
}
