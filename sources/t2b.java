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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t2b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t2b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e6  */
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
        byte b2 = 5;
        byte b3 = 9;
        byte b4 = 2;
        byte b5 = 23;
        byte b6 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                bm.f3(new jza(tLObject, (f) obj2, (String) obj, b3));
                break;
            case 1:
                bm.f3(new jza(obj2, (Object) tLObject, obj, (byte) 10));
                break;
            case 2:
                bm.f3(new hi1((d7b) obj2, tLObject, tL_error, (xmc) obj));
                break;
            case 3:
                ebb ebbVar = (ebb) obj2;
                pmc pmcVar = (pmc) obj;
                byte b7 = ebbVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof TL_stats.TL_statsGraph) {
                        try {
                            am1 g0 = sbb.g0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), b7, ebbVar.m);
                            try {
                                str4 = ((TL_stats.TL_statsGraph) tLObject).zoom_token;
                                if (b7 == 4 && (jArr = g0.a) != null && jArr.length > 0) {
                                    long j = jArr[jArr.length - 1];
                                    ebbVar.e = new zza(g0, j);
                                    ebbVar.c = j;
                                }
                                str3 = str4;
                                str4 = g0;
                            } catch (JSONException e) {
                                jSONException = e;
                                str3 = str4;
                                str4 = g0;
                                jSONException.printStackTrace();
                                if (tLObject instanceof TL_stats.TL_statsGraphError) {
                                }
                                str2 = str3;
                                str = str4;
                                bm.f3(new a2b((Object) ebbVar, (Object) str, (Object) str2, (Object) pmcVar, (byte) 4));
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
                        ebbVar.l = false;
                        ebbVar.a = true;
                        ebbVar.b = ((TL_stats.TL_statsGraphError) tLObject).error;
                    }
                    str2 = str3;
                    str = str4;
                } else {
                    str = null;
                    str2 = null;
                }
                bm.f3(new a2b((Object) ebbVar, (Object) str, (Object) str2, (Object) pmcVar, (byte) 4));
                break;
            case 4:
                bm.f3(new a2b(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 5));
                break;
            case 5:
                bm.f3(new a2b(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 8));
                break;
            case 6:
                bm.f3(new a2b(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 7));
                break;
            case 7:
                web webVar = (web) obj2;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) obj;
                if (tLObject instanceof TLRPC.TL_messages_foundStickerSets) {
                    bm.f3(new jza((Object) webVar, (Object) tL_messages_searchStickerSets, tLObject, (byte) 18));
                    break;
                }
                break;
            case 8:
                bm.f3(new jza(obj2, (Object) tLObject, obj, (byte) 20));
                break;
            case 9:
                bm.f3(new a2b(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 9));
                break;
            case 10:
                bm.f3(new jza(obj2, (Object) tLObject, obj, (byte) 25));
                break;
            case 11:
                bm.f3(new a2b(obj2, obj, (Object) tLObject, (Object) tL_error, (byte) 12));
                break;
            case 12:
                bm.f3(new fub((byb) obj2, tLObject, (byb) obj, b6));
                break;
            case 13:
                bm.f3(new fub((f1c) obj2, (String) obj, tL_error, (byte) 3));
                break;
            case 14:
                f1c f1cVar = (f1c) obj2;
                TL_account.updateTheme updatetheme = (TL_account.updateTheme) obj;
                f1cVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    bm.f3(new fub(f1cVar, tL_error, updatetheme, b4));
                    break;
                } else {
                    bm.f3(new gsb(f1cVar, (TLRPC.TL_theme) tLObject, b2));
                    break;
                }
            case 15:
                bm.f3(new fub((f3c) obj2, tLObject, (SharedPreferences) obj, b2));
                break;
            case 16:
                bm.f3(new fub((v9c) obj2, (String) obj, tLObject, b3));
                break;
            case 17:
                bm.f3(new a2b(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 16));
                break;
            case 18:
                bm.f3(new a2b(obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 20));
                break;
            case 19:
                thc thcVar = (thc) obj2;
                byte[] bArr = (byte[]) obj;
                if (tL_error != null) {
                    bm.f3(new phc(thcVar, tL_error, b4));
                    break;
                } else {
                    bm.f3(new ohc(thcVar, bArr, b6));
                    break;
                }
            case 20:
                bm.g3(new a2b(obj2, obj, (Object) tL_error, (Object) tLObject, (byte) 23), 2L);
                break;
            case 21:
                bm.f3(new fub((ptc) obj2, tLObject, (TL_stories.TL_stories_getStoriesViews) obj, b5));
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
                bm.f3(new vzc((j6d) obj2, tLObject, (i6d) obj, tL_error, (byte) 7));
                break;
            default:
                bm.f3(new xxc((x6d) obj2, (int[]) obj, b5));
                break;
        }
    }
}
