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
import org.telegram.tlgen.TLMethod_messages_getAttachedStickers;
import org.telegram.tlgen.TLMethod_messages_searchStickerSets;
import org.telegram.tlgen.TLMethod_phone_checkGroupCall;
import org.telegram.tlgen.TLMethod_stories_getStoriesViews;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class g3b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ g3b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:87:0x026b  */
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
        byte b = 4;
        byte b2 = 27;
        byte b3 = 18;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                Utilities.d.b(new r59(this.b, (Object) tLObject, (Object) tL_error, this.c, (byte) 27));
                break;
            case 1:
                ndb ndbVar = (ndb) this.b;
                ef efVar = (ef) this.c;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    cq7.w1(ndbVar.a).p4(tL_payments_uniqueStarGift.users, false);
                    cq7.w1(ndbVar.a).i4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        cn.g3(new xab((Object) ndbVar, (Object) tL_payments_uniqueStarGift, (byte) 9));
                        break;
                    }
                }
                cn.g3(new yka((Object) efVar, (Object) tL_error, (byte) 26));
                break;
            case 2:
                cn.g3(new bab((ndb) this.b, tLObject, (pxa) this.c, tL_error, (byte) 1));
                break;
            case 3:
                ndb ndbVar2 = (ndb) this.b;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.c;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    cq7.w1(ndbVar2.a).p4(updates.users, false);
                    cq7.w1(ndbVar2.a).i4(updates.chats, false);
                }
                cn.g3(new bab(ndbVar2, tL_error, tLObject, inputSavedStarGift, (byte) 3));
                break;
            case 4:
                cn.g3(new pxa((Object) tLObject, this.b, (String) this.c, b3));
                break;
            case 5:
                cn.g3(new pxa(this.b, (Object) tLObject, this.c, (byte) 19));
                break;
            case 6:
                cn.g3(new xj1((zfb) this.b, tLObject, tL_error, (cxc) this.c));
                break;
            case 7:
                zjb zjbVar = (zjb) this.b;
                uwc uwcVar = (uwc) this.c;
                byte b5 = zjbVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof TL_stats.TL_statsGraph) {
                        try {
                            sn1 m0 = mkb.m0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), b5, zjbVar.m);
                            try {
                                str4 = ((TL_stats.TL_statsGraph) tLObject).zoom_token;
                                if (b5 == 4 && (jArr = m0.a) != null && jArr.length > 0) {
                                    long j = jArr[jArr.length - 1];
                                    zjbVar.e = new u8b(m0, j);
                                    zjbVar.c = j;
                                }
                                str3 = str4;
                                str4 = m0;
                            } catch (JSONException e) {
                                jSONException = e;
                                str3 = str4;
                                str4 = m0;
                                jSONException.printStackTrace();
                                if (tLObject instanceof TL_stats.TL_statsGraphError) {
                                }
                                str = str4;
                                str2 = str3;
                                cn.g3(new bab(zjbVar, str, str2, uwcVar, (byte) 6));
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
                        zjbVar.l = false;
                        zjbVar.a = true;
                        zjbVar.b = ((TL_stats.TL_statsGraphError) tLObject).error;
                    }
                    str = str4;
                    str2 = str3;
                } else {
                    str = null;
                    str2 = null;
                }
                cn.g3(new bab(zjbVar, str, str2, uwcVar, (byte) 6));
                break;
            case 8:
                cn.g3(new bab((cmb) this.b, tLObject, (amb) this.c, tL_error, (byte) 7));
                break;
            case 9:
                cn.g3(new bab((jnb) this.b, tL_error, tLObject, (i57) this.c, (byte) 9));
                break;
            case 10:
                cn.g3(new bab((cr8) this.b, tL_error, tLObject, (TLMethod_messages_getAttachedStickers) this.c, (byte) 10));
                break;
            case 11:
                pnb pnbVar = (pnb) this.b;
                TLMethod_messages_searchStickerSets tLMethod_messages_searchStickerSets = (TLMethod_messages_searchStickerSets) this.c;
                if (tLObject instanceof TLRPC.TL_messages_foundStickerSets) {
                    cn.g3(new pxa(pnbVar, tLMethod_messages_searchStickerSets, (TLRPC.TL_messages_foundStickerSets) tLObject, b2));
                    break;
                }
                break;
            case 12:
                cn.g3(new pxa(this.b, (Object) tLObject, this.c, (byte) 29));
                break;
            case 13:
                cn.g3(new bab((job) this.b, tLObject, (cxc) this.c, tL_error, (byte) 11));
                break;
            case 14:
                cn.g3(new gob((ssb) this.b, tLObject, (cq7) this.c, b));
                break;
            case 15:
                cn.g3(new bab((q3c) this.b, (ef) this.c, tLObject, tL_error, (byte) 14));
                break;
            case 16:
                cn.g3(new gob((c7c) this.b, tLObject, (c7c) this.c, (byte) 10));
                break;
            case 17:
                cn.g3(new gob((hac) this.b, (String) this.c, tL_error, (byte) 12));
                break;
            case 18:
                hac hacVar = (hac) this.b;
                TLMethod_account_updateTheme tLMethod_account_updateTheme = (TLMethod_account_updateTheme) this.c;
                hacVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    cn.g3(new gob(hacVar, tL_error, tLMethod_account_updateTheme, (byte) 11));
                    break;
                } else {
                    cn.g3(new epb(hacVar, (TLRPC.TL_theme) tLObject, b2));
                    break;
                }
            case 19:
                cn.g3(new gob((mcc) this.b, tLObject, (SharedPreferences) this.c, (byte) 14));
                break;
            case 20:
                cn.g3(new gob((cjc) this.b, (String) this.c, tLObject, b3));
                break;
            case 21:
                cq7 cq7Var = (cq7) this.b;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) this.c;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && e41.a) {
                        StringBuilder sb = new StringBuilder("saving local transcription of msg_id=");
                        sb.append(tLMethod_messages_editMessage.id);
                        sb.append(" failed: ");
                        hd9.r(tL_error.text, sb);
                        break;
                    }
                } else {
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 22:
                cn.g3(new bab((onc) this.b, tL_error, tLObject, (TLRPC.TL_textWithEntities) this.c, (byte) 18));
                break;
            case 23:
                cn.g3(new bab((lrc) this.b, tLObject, (String) this.c, tL_error, (byte) 22));
                break;
            case 24:
                lrc lrcVar = (lrc) this.b;
                byte[] bArr = (byte[]) this.c;
                if (tL_error != null) {
                    cn.g3(new grc(lrcVar, tL_error, (byte) 2));
                    break;
                } else {
                    cn.g3(new frc(lrcVar, bArr, b4));
                    break;
                }
            case 25:
                cn.h3(new bab((kvc) this.b, (String) this.c, tL_error, tLObject, (byte) 25), 2L);
                break;
            case 26:
                cn.g3(new bab((dwc) this.b, (ef) this.c, tLObject, tL_error, (byte) 26));
                break;
            case 27:
                cn.g3(new l1d((a5d) this.b, tLObject, (TLMethod_stories_getStoriesViews) this.c, (byte) 3));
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
