// default package

import android.content.Context;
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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f4b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f4b(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0253  */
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
        byte b = 13;
        byte b2 = 12;
        byte b3 = 19;
        byte b4 = 1;
        byte b5 = 0;
        switch (this.a) {
            case 0:
                Utilities.d.b(new q69(this.b, (Object) tLObject, (Object) tL_error, this.c, (byte) 26));
                break;
            case 1:
                Utilities.d.b(new q69(this.b, (Object) tLObject, (Object) tL_error, this.c, (byte) 27));
                break;
            case 2:
                meb mebVar = (meb) this.b;
                ef efVar = (ef) this.c;
                if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    pq7.v1(mebVar.a).o4(tL_payments_uniqueStarGift.users, false);
                    pq7.v1(mebVar.a).h4(tL_payments_uniqueStarGift.chats, false);
                    if (tL_payments_uniqueStarGift.gift instanceof TL_stars.TL_starGiftUnique) {
                        cn.g3(new abb(mebVar, tL_payments_uniqueStarGift, b2));
                        break;
                    }
                }
                cn.g3(new abb(efVar, tL_error, b));
                break;
            case 3:
                cn.g3(new bbb((meb) this.b, tLObject, (sta) this.c, tL_error, (byte) 1));
                break;
            case 4:
                meb mebVar2 = (meb) this.b;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.c;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    pq7.v1(mebVar2.a).o4(updates.users, false);
                    pq7.v1(mebVar2.a).h4(updates.chats, false);
                }
                cn.g3(new bbb(mebVar2, tL_error, tLObject, inputSavedStarGift, (byte) 3));
                break;
            case 5:
                cn.g3(new sta(b3, tLObject, (e) this.b, (String) this.c));
                break;
            case 6:
                cn.g3(new sta(this.b, (Object) tLObject, this.c, (byte) 20));
                break;
            case 7:
                cn.g3(new zj1((ygb) this.b, tLObject, tL_error, (kyc) this.c));
                break;
            case 8:
                ykb ykbVar = (ykb) this.b;
                cyc cycVar = (cyc) this.c;
                byte b6 = ykbVar.i;
                String str4 = null;
                if (tL_error == null) {
                    if (tLObject instanceof TL_stats.TL_statsGraph) {
                        try {
                            un1 m0 = llb.m0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), b6, ykbVar.m);
                            try {
                                str4 = ((TL_stats.TL_statsGraph) tLObject).zoom_token;
                                if (b6 == 4 && (jArr = m0.a) != null && jArr.length > 0) {
                                    long j = jArr[jArr.length - 1];
                                    ykbVar.e = new t9b(m0, j);
                                    ykbVar.c = j;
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
                                str2 = str3;
                                str = str4;
                                cn.g3(new bbb(ykbVar, str, str2, cycVar, (byte) 6));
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
                        ykbVar.l = false;
                        ykbVar.a = true;
                        ykbVar.b = ((TL_stats.TL_statsGraphError) tLObject).error;
                    }
                    str2 = str3;
                    str = str4;
                } else {
                    str = null;
                    str2 = null;
                }
                cn.g3(new bbb(ykbVar, str, str2, cycVar, (byte) 6));
                break;
            case 9:
                cn.g3(new bbb((bnb) this.b, tLObject, (zmb) this.c, tL_error, (byte) 7));
                break;
            case 10:
                cn.g3(new bbb((iob) this.b, tL_error, tLObject, (x57) this.c, (byte) 9));
                break;
            case 11:
                cn.g3(new bbb((cs8) this.b, tL_error, tLObject, (TLMethod_messages_getAttachedStickers) this.c, (byte) 10));
                break;
            case 12:
                oob oobVar = (oob) this.b;
                TLMethod_messages_searchStickerSets tLMethod_messages_searchStickerSets = (TLMethod_messages_searchStickerSets) this.c;
                if (tLObject instanceof TLRPC.TL_messages_foundStickerSets) {
                    cn.g3(new sta((Object) oobVar, (Object) tLMethod_messages_searchStickerSets, tLObject, (byte) 28));
                    break;
                }
                break;
            case 13:
                cn.g3(new fpb((gpb) this.b, tLObject, (Runnable) this.c, b5));
                break;
            case 14:
                cn.g3(new bbb((ipb) this.b, tLObject, (kyc) this.c, tL_error, (byte) 11));
                break;
            case 15:
                cn.g3(new fpb(this.b, (Object) tLObject, this.c, (byte) 5));
                break;
            case 16:
                cn.g3(new bbb((w4c) this.b, (ef) this.c, tLObject, tL_error, (byte) 14));
                break;
            case 17:
                cn.g3(new fpb(this.b, (Object) tLObject, this.c, (byte) 11));
                break;
            case 18:
                cn.g3(new fpb((qbc) this.b, (String) this.c, tL_error, b));
                break;
            case 19:
                qbc qbcVar = (qbc) this.b;
                TLMethod_account_updateTheme tLMethod_account_updateTheme = (TLMethod_account_updateTheme) this.c;
                qbcVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_theme)) {
                    cn.g3(new fpb(qbcVar, tL_error, tLMethod_account_updateTheme, b2));
                    break;
                } else {
                    cn.g3(new y9c(qbcVar, (TLRPC.TL_theme) tLObject, b4));
                    break;
                }
            case 20:
                cn.g3(new fpb(this.b, (Object) tLObject, this.c, (byte) 15));
                break;
            case 21:
                cn.g3(new fpb(b3, (mkc) this.b, (String) this.c, tLObject));
                break;
            case 22:
                pq7 pq7Var = (pq7) this.b;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) this.c;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null && g41.a) {
                        StringBuilder sb = new StringBuilder("saving local transcription of msg_id=");
                        sb.append(tLMethod_messages_editMessage.id);
                        sb.append(" failed: ");
                        dg9.s(tL_error.text, sb);
                        break;
                    }
                } else {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    break;
                }
                break;
            case 23:
                cn.g3(new bbb((voc) this.b, tL_error, tLObject, (TLRPC.TL_textWithEntities) this.c, (byte) 18));
                break;
            case 24:
                cn.g3(new bbb((usc) this.b, tLObject, (String) this.c, tL_error, (byte) 22));
                break;
            case 25:
                usc uscVar = (usc) this.b;
                byte[] bArr = (byte[]) this.c;
                if (tL_error != null) {
                    cn.g3(new psc(uscVar, tL_error, (byte) 2));
                    break;
                } else {
                    cn.g3(new osc(uscVar, bArr, b4));
                    break;
                }
            case 26:
                cn.h3(new bbb((twc) this.b, (String) this.c, tL_error, tLObject, (byte) 25), 2L);
                break;
            case 27:
                cn.g3(new d0d((l6d) this.b, tLObject, (TLMethod_stories_getStoriesViews) this.c, (byte) 6));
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
