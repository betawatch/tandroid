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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bwa implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bwa(Object obj, Object obj2, byte b) {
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
        qk1 e0;
        long[] jArr;
        byte b = this.a;
        byte b2 = 13;
        byte b3 = 0;
        byte b4 = 4;
        byte b5 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                sya syaVar = (sya) obj2;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ef7.s1(syaVar.a).j4(updates.users, false);
                    ef7.s1(syaVar.a).c4(updates.chats, false);
                }
                hl.d3(new cwa((Object) syaVar, (Object) tL_error, (Object) tLObject, (Object) inputSavedStarGift, (byte) 0));
                break;
            case 1:
                hl.d3(new lwa(tLObject, (f) obj2, (String) obj, b4));
                break;
            case 2:
                hl.d3(new lwa(obj2, (Object) tLObject, (Runnable) obj, (byte) 5));
                break;
            case 3:
                hl.d3(new xg1((e1b) obj2, tLObject, tL_error, (ngc) obj));
                break;
            case 4:
                c5b c5bVar = (c5b) obj2;
                fgc fgcVar = (fgc) obj;
                byte b6 = c5bVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof TL_stats.TL_statsGraph) {
                        try {
                            e0 = q5b.e0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), b6, c5bVar.m);
                        } catch (JSONException e) {
                            jSONException = e;
                            str3 = null;
                        }
                        try {
                            str4 = ((TL_stats.TL_statsGraph) tLObject).zoom_token;
                            if (b6 == 4 && (jArr = e0.a) != null && jArr.length > 0) {
                                long j = jArr[jArr.length - 1];
                                c5bVar.e = new cua(e0, j);
                                c5bVar.c = j;
                            }
                            str3 = str4;
                            str4 = e0;
                        } catch (JSONException e2) {
                            jSONException = e2;
                            str3 = str4;
                            str4 = e0;
                            jSONException.printStackTrace();
                            if (tLObject instanceof TL_stats.TL_statsGraphError) {
                            }
                            str = str4;
                            str2 = str3;
                            hl.d3(new cwa((Object) c5bVar, (Object) str, (Object) str2, (Object) fgcVar, (byte) 3));
                            return;
                        }
                    } else {
                        str3 = null;
                    }
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        c5bVar.l = false;
                        c5bVar.a = true;
                        c5bVar.b = ((TL_stats.TL_statsGraphError) tLObject).error;
                    }
                    str = str4;
                    str2 = str3;
                } else {
                    str = null;
                    str2 = null;
                }
                hl.d3(new cwa((Object) c5bVar, (Object) str, (Object) str2, (Object) fgcVar, (byte) 3));
                break;
            case 5:
                hl.d3(new cwa(obj2, tLObject, obj, tL_error, (byte) 4));
                break;
            case 6:
                hl.d3(new cwa(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 7));
                break;
            case 7:
                hl.d3(new cwa(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 6));
                break;
            case 8:
                v8b v8bVar = (v8b) obj2;
                TLRPC.TL_messages_searchStickerSets tL_messages_searchStickerSets = (TLRPC.TL_messages_searchStickerSets) obj;
                if (tLObject instanceof TLRPC.TL_messages_foundStickerSets) {
                    hl.d3(new lwa(v8bVar, tL_messages_searchStickerSets, (TLRPC.TL_messages_foundStickerSets) tLObject, b2));
                    break;
                }
                break;
            case 9:
                hl.d3(new lwa(obj2, (Object) tLObject, (Runnable) obj, (byte) 15));
                break;
            case 10:
                hl.d3(new cwa(obj2, tLObject, obj, tL_error, (byte) 8));
                break;
            case 11:
                hl.d3(new lwa(obj2, (Object) tLObject, obj, (byte) 20));
                break;
            case 12:
                hl.d3(new cwa((lob) obj2, (id) obj, tLObject, tL_error));
                break;
            case 13:
                hl.d3(new lwa(obj2, (Object) tLObject, obj, (byte) 26));
                break;
            case 14:
                hl.d3(new lwa(obj2, obj, (Object) tL_error, (byte) 28));
                break;
            case 15:
                vub vubVar = (vub) obj2;
                TL_account.updateTheme updatetheme = (TL_account.updateTheme) obj;
                vubVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    hl.d3(new lwa((Object) vubVar, (Object) tL_error, (Object) updatetheme, (byte) 27));
                    break;
                } else {
                    hl.d3(new pcb(vubVar, (TLRPC.TL_theme) tLObject, b2));
                    break;
                }
            case 16:
                hl.d3(new twb((uwb) obj2, tLObject, (SharedPreferences) obj, b3));
                break;
            case 17:
                hl.d3(new twb(b4, (m3c) obj2, (String) obj, tLObject));
                break;
            case 18:
                hl.d3(new cwa(obj2, (Object) tL_error, (Object) tLObject, obj, (byte) 16));
                break;
            case 19:
                hl.d3(new cwa(obj2, tLObject, obj, tL_error, (byte) 20));
                break;
            case 20:
                nbc nbcVar = (nbc) obj2;
                byte[] bArr = (byte[]) obj;
                if (tL_error != null) {
                    hl.d3(new ibc(nbcVar, tL_error, (byte) 3));
                    break;
                } else {
                    hl.d3(new gbc(nbcVar, bArr, b5));
                    break;
                }
            case 21:
                hl.e3(new cwa((ifc) obj2, (String) obj, tL_error, tLObject), 2L);
                break;
            case 22:
                hl.d3(new twb(obj2, (Object) tLObject, obj, (byte) 18));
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
                hl.d3(new mtc((yzc) obj2, tLObject, (xzc) obj, tL_error, (byte) 7));
                break;
            default:
                hl.d3(new uyc((j0d) obj2, (int[]) obj, b5));
                break;
        }
    }
}
