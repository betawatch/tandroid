// default package

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tlgen.TLMethod_account_updateTheme;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_searchStickerSets;
import org.telegram.tlgen.TLMethod_phone_checkGroupCall;
import org.telegram.tlgen.TLMethod_stories_getStoriesViews;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nwa implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nwa(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x024c  */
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
        byte b = 28;
        byte b2 = 1;
        byte b3 = 3;
        byte b4 = 17;
        switch (this.a) {
            case 0:
                Utilities.d.b(new zz8(this.b, (Object) tLObject, (Object) tL_error, this.c, (byte) 25));
                break;
            case 1:
                Utilities.d.b(new zz8(this.b, (Object) tLObject, (Object) tL_error, this.c, (byte) 26));
                break;
            case 2:
                o6b o6bVar = (o6b) this.b;
                de deVar = (de) this.c;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    pk7.u1(o6bVar.a).m4(tL_payments_uniqueStarGift.users, false);
                    pk7.u1(o6bVar.a).f4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        bm.g3(new qma(o6bVar, tL_payments_uniqueStarGift, b));
                        break;
                    }
                }
                bm.g3(new qma((Object) deVar, (Object) tL_error, (byte) 29));
                break;
            case 3:
                bm.g3(new x3b(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 0));
                break;
            case 4:
                o6b o6bVar2 = (o6b) this.b;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.c;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    pk7.u1(o6bVar2.a).m4(updates.users, false);
                    pk7.u1(o6bVar2.a).f4(updates.chats, false);
                }
                bm.g3(new x3b((tw7) o6bVar2, tL_error, tLObject, (Object) inputSavedStarGift, (byte) 2));
                break;
            case 5:
                bm.g3(new dra(tLObject, (f) this.b, (String) this.c, b4));
                break;
            case 6:
                bm.g3(new dra(this.b, (Object) tLObject, this.c, (byte) 18));
                break;
            case 7:
                bm.g3(new ei1((a9b) this.b, tLObject, tL_error, (cqc) this.c));
                break;
            case 8:
                bdb bdbVar = (bdb) this.b;
                upc upcVar = (upc) this.c;
                byte b5 = bdbVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof TL_stats.TL_statsGraph) {
                        try {
                            xl1 f0 = pdb.f0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), b5, bdbVar.m);
                            try {
                                str4 = ((TL_stats.TL_statsGraph) tLObject).zoom_token;
                                if (b5 == 4 && (jArr = f0.a) != null && jArr.length > 0) {
                                    long j = jArr[jArr.length - 1];
                                    bdbVar.e = new y1b(f0, j);
                                    bdbVar.c = j;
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
                                bm.g3(new x3b((Object) bdbVar, (Object) str, (Object) str2, (Object) upcVar, (byte) 5));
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
                        bdbVar.l = false;
                        bdbVar.a = true;
                        bdbVar.b = ((TL_stats.TL_statsGraphError) tLObject).error;
                    }
                    str = str4;
                    str2 = str3;
                } else {
                    str = null;
                    str2 = null;
                }
                bm.g3(new x3b((Object) bdbVar, (Object) str, (Object) str2, (Object) upcVar, (byte) 5));
                break;
            case 9:
                bm.g3(new x3b(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 6));
                break;
            case 10:
                bm.g3(new x3b((tw7) this.b, tL_error, tLObject, this.c, (byte) 8));
                break;
            case 11:
                bm.g3(new x3b((tw7) this.b, tL_error, tLObject, this.c, (byte) 9));
                break;
            case 12:
                tgb tgbVar = (tgb) this.b;
                TLMethod_messages_searchStickerSets tLMethod_messages_searchStickerSets = (TLMethod_messages_searchStickerSets) this.c;
                if (tLObject instanceof TLRPC.TL_messages_foundStickerSets) {
                    bm.g3(new dra((Object) tgbVar, (Object) tLMethod_messages_searchStickerSets, tLObject, (byte) 26));
                    break;
                }
                break;
            case 13:
                bm.g3(new dra((lhb) this.b, tLObject, (Runnable) this.c, b));
                break;
            case 14:
                bm.g3(new x3b(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 10));
                break;
            case 15:
                bm.g3(new djb((vlb) this.b, tLObject, (pk7) this.c, b3));
                break;
            case 16:
                bm.g3(new x3b((byte) 13, this.b, this.c, (Object) tL_error, tLObject));
                break;
            case 17:
                bm.g3(new djb((o0c) this.b, tLObject, (o0c) this.c, (byte) 9));
                break;
            case 18:
                bm.g3(new djb((t3c) this.b, (String) this.c, tL_error, (byte) 11));
                break;
            case 19:
                t3c t3cVar = (t3c) this.b;
                TLMethod_account_updateTheme tLMethod_account_updateTheme = (TLMethod_account_updateTheme) this.c;
                t3cVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    bm.g3(new djb(t3cVar, tL_error, tLMethod_account_updateTheme, (byte) 10));
                    break;
                } else {
                    bm.g3(new ijb(t3cVar, (TLRPC.TL_theme) tLObject, b4));
                    break;
                }
            case 20:
                bm.g3(new djb((y5c) this.b, tLObject, (SharedPreferences) this.c, (byte) 13));
                break;
            case 21:
                bm.g3(new djb((occ) this.b, (String) this.c, tLObject, b4));
                break;
            case 22:
                pk7 pk7Var = (pk7) this.b;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) this.c;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && l21.a) {
                        StringBuilder sb = new StringBuilder("saving local transcription of msg_id=");
                        sb.append(tLMethod_messages_editMessage.id);
                        sb.append(" failed: ");
                        nu9.s(tL_error.text, sb);
                        break;
                    }
                } else {
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 23:
                bm.g3(new x3b((tw7) this.b, tL_error, tLObject, this.c, (byte) 17));
                break;
            case 24:
                bm.g3(new x3b(this.b, (Object) tLObject, this.c, (Object) tL_error, (byte) 21));
                break;
            case 25:
                lkc lkcVar = (lkc) this.b;
                byte[] bArr = (byte[]) this.c;
                if (tL_error != null) {
                    bm.g3(new hkc(lkcVar, tL_error, (byte) 2));
                    break;
                } else {
                    bm.g3(new gkc(lkcVar, bArr, b2));
                    break;
                }
            case 26:
                bm.h3(new x3b((loc) this.b, (String) this.c, tL_error, tLObject), 2L);
                break;
            case 27:
                bm.g3(new ptc((axc) this.b, tLObject, (TLMethod_stories_getStoriesViews) this.c, b3));
                break;
            case 28:
                VoIPPreNotificationService.lambda$acknowledge$3((Context) this.b, (Runnable) this.c, tLObject, tL_error);
                break;
            default:
                ((VoIPService) this.b).lambda$startGroupCheckShortpoll$67((TLMethod_phone_checkGroupCall) this.c, tLObject, tL_error);
                break;
        }
    }
}
