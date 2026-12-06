// default package

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.Toast;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ua5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        vl1 vl1Var;
        vl1 vl1Var2;
        byte b = this.a;
        vl1 vl1Var3 = null;
        int i2 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ul.e3(new oa5(tLObject, (ArrayList) obj3, (ArrayList) obj2, (r05) obj, (byte) 2));
                break;
            case 1:
                vh5 vh5Var = (vh5) obj3;
                String str = (String) obj;
                wh5 wh5Var = vh5Var.r;
                if (Objects.equals(vh5Var.h, (String) obj2) && (tLObject instanceof TLRPC.TL_messages_foundStickerSets)) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList<TLRPC.StickerSetCovered> arrayList2 = ((TLRPC.TL_messages_foundStickerSets) tLObject).sets;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        TLRPC.StickerSetCovered stickerSetCovered = arrayList2.get(i3);
                        i3++;
                        TLRPC.StickerSetCovered stickerSetCovered2 = stickerSetCovered;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = new TLRPC.TL_messages_stickerSet();
                        TLRPC.StickerSet stickerSet = stickerSetCovered2.set;
                        tL_messages_stickerSet.set = stickerSet;
                        tL_messages_stickerSet.documents = stickerSetCovered2.covers;
                        if (!wh5Var.O || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    i = ((e) wh5Var).currentAccount;
                    ArrayList t0 = yw6.d0(i).t0(wh5Var.e0());
                    int size2 = t0.size();
                    while (i2 < size2) {
                        Object obj4 = t0.get(i2);
                        i2++;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj4;
                        String str2 = tL_messages_stickerSet2.set.short_name;
                        Locale locale = Locale.ROOT;
                        if (str2.toLowerCase(locale).contains(trim) || tL_messages_stickerSet2.set.title.toLowerCase(locale).contains(trim)) {
                            arrayList3.add(tL_messages_stickerSet2);
                        }
                    }
                    ul.e3(new oa5(vh5Var, arrayList, arrayList3, str, (byte) 5));
                    break;
                }
                break;
            case 2:
                String str3 = LaunchActivity.C1;
                ul.e3(new r05(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 12));
                break;
            case 3:
                String str4 = LaunchActivity.C1;
                ul.e3(new r05(obj3, obj2, tLObject, (TLObject) obj, tL_error, (byte) 10));
                break;
            case 4:
                String str5 = LaunchActivity.C1;
                ul.e3(new r05(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 13));
                break;
            case 5:
                ul.e3(new r05((byte) 14, obj3, (Object) tLObject, obj2, obj, tL_error));
                break;
            case 6:
                ul.e3(new dx5((lh6) obj3, (wd[]) obj2, (TLRPC.TL_messageMediaVenue) obj, (byte) 19));
                break;
            case 7:
                ul.e3(new r05((KeyEvent.Callback) obj3, tLObject, obj2, tL_error, (TLObject) obj, (byte) 16));
                break;
            case 8:
                ul.e3(new r05((KeyEvent.Callback) obj3, tLObject, obj2, tL_error, (TLObject) obj, (byte) 18));
                break;
            case 9:
                ul.e3(new r05((KeyEvent.Callback) obj3, tLObject, obj2, tL_error, (TLObject) obj, (byte) 17));
                break;
            case 10:
                ul.e3(new r05(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 19));
                break;
            case 11:
                yw6 yw6Var = (yw6) obj3;
                TLRPC.TL_messages_faveSticker tL_messages_faveSticker = (TLRPC.TL_messages_faveSticker) obj;
                if (tL_error != null && eg4.r(tL_error.text) && obj2 != null) {
                    yw6Var.getFileRefController().u(new Object[]{tL_messages_faveSticker}, obj2);
                    break;
                } else {
                    ul.e3(new xt6(yw6Var, (byte) 7));
                    break;
                }
            case 12:
                yw6 yw6Var2 = (yw6) obj3;
                TLRPC.TL_messages_saveRecentSticker tL_messages_saveRecentSticker = (TLRPC.TL_messages_saveRecentSticker) obj;
                if (tL_error != null && eg4.r(tL_error.text) && obj2 != null) {
                    yw6Var2.getFileRefController().u(new Object[]{tL_messages_saveRecentSticker}, obj2);
                    break;
                }
                break;
            case 13:
                ul.e3(new c37(tL_error, (g61) obj3, (u71) obj2, (Runnable) obj, (byte) 4));
                break;
            case 14:
                tb7 tb7Var = (tb7) obj3;
                String str6 = (String) obj2;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) obj;
                tb7Var.getClass();
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        vl1Var2 = l9b.f0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                        vl1Var2 = null;
                    }
                    vl1Var = vl1Var2;
                } else {
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        ul.e3(new qq6((Object) tb7Var, tLObject, (byte) 20));
                    }
                    vl1Var = null;
                }
                ul.e3(new r05((byte) 21, (Object) tb7Var, (Object) vl1Var, (Object) str6, (Object) tL_loadAsyncGraph, tL_error));
                break;
            case 15:
                qb7 qb7Var = (qb7) obj3;
                String str7 = (String) obj2;
                k9b k9bVar = (k9b) obj;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        vl1Var3 = l9b.f0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), qb7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(qb7Var.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                ul.e3(new c37(qb7Var, vl1Var3, str7, k9bVar, (byte) 5));
                break;
            case 16:
                qh7 qh7Var = (qh7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_createChat tL_messages_createChat = (TLRPC.TL_messages_createChat) obj;
                if (tL_error == null) {
                    if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) tLObject;
                        qh7Var.Z3(tL_messages_invitedUsers.updates, false);
                        ul.e3(new qg2(qh7Var, tL_messages_invitedUsers, (byte) 9));
                        break;
                    }
                } else {
                    ul.e3(new ie7(qh7Var, tL_error, eVar, tL_messages_createChat, (byte) 2));
                    break;
                }
                break;
            case 17:
                qh7 qh7Var2 = (qh7) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_createChannel tL_channels_createChannel = (TLRPC.TL_channels_createChannel) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    qh7Var2.Z3(updates, false);
                    ul.e3(new od7(qh7Var2, updates, (byte) 5));
                    break;
                } else {
                    ul.e3(new ie7(qh7Var2, tL_error, eVar2, tL_channels_createChannel, (byte) 1));
                    break;
                }
            case 18:
                qh7 qh7Var3 = (qh7) obj3;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && eg4.r(tL_error.text)) {
                    qh7Var3.getFileRefController().u(new Object[]{tL_messages_saveGif}, obj2);
                    break;
                }
                break;
            case 19:
                ul.e3(new r05((byte) 23, obj3, (Object) tLObject, obj2, obj, tL_error));
                break;
            case 20:
                qh7 qh7Var4 = (qh7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                String str8 = (String) obj;
                if ((tLObject instanceof TLRPC.TL_boolTrue) && chatFull != null) {
                    ul.e3(new ql6(qh7Var4, chatFull, str8, (byte) 28));
                    break;
                }
                break;
            case 21:
                qh7 qh7Var5 = (qh7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    boolean T = se2.T(chat);
                    int i4 = tL_messages_affectedHistory.pts;
                    int i5 = tL_messages_affectedHistory.pts_count;
                    if (T) {
                        qh7Var5.W3(i4, i5, chat.id);
                    } else {
                        qh7Var5.X3(i4, -1, i5);
                    }
                    qh7Var5.getMessagesStorage().f2(chat != null ? -chat.id : user.id, null, false, 0, 0, false, null);
                    break;
                }
                break;
            case 22:
                qh7 qh7Var6 = (qh7) obj3;
                we7 we7Var = (we7) obj2;
                cc2 cc2Var = (cc2) obj;
                qh7Var6.getClass();
                if (tLObject == null) {
                    if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                        if (cc2Var != null) {
                            cc2Var.run();
                            break;
                        }
                    } else if (we7Var != null) {
                        we7Var.run();
                        break;
                    }
                } else {
                    qh7Var6.Z3((TLRPC.Updates) tLObject, false);
                    ul.e3(new ef7(qh7Var6, (byte) 12));
                    if (we7Var != null) {
                        we7Var.run();
                        break;
                    }
                }
                break;
            case 23:
                ul.e3(new r05((KeyEvent.Callback) obj3, tLObject, obj2, tL_error, (TLObject) obj, (byte) 29));
                break;
            case 24:
                ul.e3(new c37((hs7) obj3, (hu1) obj2, tLObject, (v85) obj, (byte) 13));
                break;
            case 25:
                ul.e3(new rv7((n78) obj3, tL_error, (Bundle) obj2, tLObject, (TLRPC.TL_auth_resendCode) obj, (byte) 2));
                break;
            case 26:
                p pVar = (p) obj3;
                b58 b58Var = (b58) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    ul.e3(new s88(pVar, tL_error, tLObject2, (byte) 2));
                    break;
                } else {
                    ul.e3(new ci7((Object) pVar, tLObject, (Object) b58Var, (byte) 27));
                    break;
                }
            case 27:
                p pVar2 = (p) obj3;
                pVar2.getClass();
                ul.e3(new rv7(pVar2, tL_error, tLObject, (String) obj2, (TL_account.getPassword) obj, (byte) 3));
                break;
            case 28:
                ul.e3(new c37((yc8) obj3, tLObject, (TL_stories.StoryItem) obj2, (mkc) obj, (byte) 19));
                break;
            default:
                ul.e3(new c37((wh8) obj3, tLObject, (uic) obj2, (TLRPC.Photo) obj, (byte) 23));
                break;
        }
    }
}
