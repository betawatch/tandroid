// default package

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
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uc5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ uc5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        am1 am1Var;
        am1 am1Var2;
        byte b = this.a;
        am1 am1Var3 = null;
        byte b2 = 7;
        int i2 = 0;
        Object[] objArr = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                bm.f3(new eb5(tLObject, (ArrayList) obj3, (ArrayList) obj2, (j25) obj, (byte) 3));
                break;
            case 1:
                tj5 tj5Var = (tj5) obj3;
                String str = (String) obj;
                uj5 uj5Var = tj5Var.r;
                if (Objects.equals(tj5Var.h, (String) obj2) && (tLObject instanceof TLRPC.TL_messages_foundStickerSets)) {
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
                        if (!uj5Var.O || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    i = ((e) uj5Var).currentAccount;
                    ArrayList t0 = my6.d0(i).t0(uj5Var.f0());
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
                    bm.f3(new eb5(tj5Var, arrayList, arrayList3, str, (byte) 6));
                    break;
                }
                break;
            case 2:
                String str3 = LaunchActivity.D1;
                bm.f3(new j25(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 13));
                break;
            case 3:
                String str4 = LaunchActivity.D1;
                bm.f3(new j25(obj3, obj2, tLObject, (TLObject) obj, tL_error, (byte) 11));
                break;
            case 4:
                String str5 = LaunchActivity.D1;
                bm.f3(new j25(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 10));
                break;
            case 5:
                bm.f3(new j25((byte) 14, obj3, (Object) tLObject, obj2, obj, tL_error));
                break;
            case 6:
                bm.f3(new pz5((lj6) obj3, (de[]) obj2, (TLRPC.TL_messageMediaVenue) obj, (byte) 20));
                break;
            case 7:
                bm.f3(new j25((KeyEvent.Callback) obj3, tLObject, obj2, tL_error, (TLObject) obj, (byte) 16));
                break;
            case 8:
                bm.f3(new j25((KeyEvent.Callback) obj3, tLObject, obj2, tL_error, (TLObject) obj, (byte) 18));
                break;
            case 9:
                bm.f3(new j25((KeyEvent.Callback) obj3, tLObject, obj2, tL_error, (TLObject) obj, (byte) 17));
                break;
            case 10:
                bm.f3(new j25(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 19));
                break;
            case 11:
                my6 my6Var = (my6) obj3;
                TLRPC.TL_messages_faveSticker tL_messages_faveSticker = (TLRPC.TL_messages_faveSticker) obj;
                if (tL_error != null && vg4.r(tL_error.text) && obj2 != null) {
                    my6Var.getFileRefController().u(new Object[]{tL_messages_faveSticker}, obj2);
                    break;
                } else {
                    bm.f3(new lv6(my6Var, b2));
                    break;
                }
                break;
            case 12:
                my6 my6Var2 = (my6) obj3;
                TLRPC.TL_messages_saveRecentSticker tL_messages_saveRecentSticker = (TLRPC.TL_messages_saveRecentSticker) obj;
                if (tL_error != null && vg4.r(tL_error.text) && obj2 != null) {
                    my6Var2.getFileRefController().u(new Object[]{tL_messages_saveRecentSticker}, obj2);
                    break;
                }
                break;
            case 13:
                bm.f3(new u37(tL_error, (o61) obj3, (c81) obj2, (Runnable) obj, (byte) 5));
                break;
            case 14:
                id7 id7Var = (id7) obj3;
                String str6 = (String) obj2;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) obj;
                id7Var.getClass();
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        am1Var2 = pbb.g0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                        am1Var2 = null;
                    }
                    am1Var = am1Var2;
                } else {
                    if (tLObject instanceof TL_stats.TL_statsGraphError) {
                        bm.f3(new lo6((Object) id7Var, tLObject, (byte) 22));
                    }
                    am1Var = null;
                }
                bm.f3(new j25((byte) 20, (Object) id7Var, (Object) am1Var, (Object) str6, (Object) tL_loadAsyncGraph, tL_error));
                break;
            case 15:
                fd7 fd7Var = (fd7) obj3;
                String str7 = (String) obj2;
                obb obbVar = (obb) obj;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        am1Var3 = pbb.g0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), fd7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(fd7Var.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                bm.f3(new u37(fd7Var, am1Var3, str7, obbVar, (byte) 6));
                break;
            case 16:
                ij7 ij7Var = (ij7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_createChat tL_messages_createChat = (TLRPC.TL_messages_createChat) obj;
                if (tL_error == null) {
                    if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) tLObject;
                        ij7Var.Z3(tL_messages_invitedUsers.updates, false);
                        bm.f3(new ch2(ij7Var, tL_messages_invitedUsers, (byte) 9));
                        break;
                    }
                } else {
                    bm.f3(new yf7(ij7Var, tL_error, eVar, tL_messages_createChat, (byte) 2));
                    break;
                }
                break;
            case 17:
                ij7 ij7Var2 = (ij7) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_createChannel tL_channels_createChannel = (TLRPC.TL_channels_createChannel) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ij7Var2.Z3(updates, false);
                    bm.f3(new xe7(ij7Var2, updates, b2));
                    break;
                } else {
                    bm.f3(new yf7(ij7Var2, tL_error, eVar2, tL_channels_createChannel, (byte) 1));
                    break;
                }
            case 18:
                ij7 ij7Var3 = (ij7) obj3;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && vg4.r(tL_error.text)) {
                    ij7Var3.getFileRefController().u(new Object[]{tL_messages_saveGif}, obj2);
                    break;
                }
                break;
            case 19:
                bm.f3(new j25((byte) 22, obj3, (Object) tLObject, obj2, obj, tL_error));
                break;
            case 20:
                ij7 ij7Var4 = (ij7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                String str8 = (String) obj;
                if ((tLObject instanceof TLRPC.TL_boolTrue) && chatFull != null) {
                    bm.f3(new rn6((Object) ij7Var4, (Object) chatFull, (Object) str8, (byte) 29));
                    break;
                }
                break;
            case 21:
                ij7 ij7Var5 = (ij7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    boolean T = bf2.T(chat);
                    int i4 = tL_messages_affectedHistory.pts;
                    int i5 = tL_messages_affectedHistory.pts_count;
                    if (T) {
                        ij7Var5.W3(i4, i5, chat.id);
                    } else {
                        ij7Var5.X3(i4, -1, i5);
                    }
                    ij7Var5.getMessagesStorage().h2(chat != null ? -chat.id : user.id, null, false, 0, 0, false, null);
                    break;
                }
                break;
            case 22:
                ij7 ij7Var6 = (ij7) obj3;
                mg7 mg7Var = (mg7) obj2;
                kc2 kc2Var = (kc2) obj;
                ij7Var6.getClass();
                if (tLObject == null) {
                    if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                        if (kc2Var != null) {
                            kc2Var.run();
                            break;
                        }
                    } else if (mg7Var != null) {
                        mg7Var.run();
                        break;
                    }
                } else {
                    ij7Var6.Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new ug7(ij7Var6, (byte) 12));
                    if (mg7Var != null) {
                        mg7Var.run();
                        break;
                    }
                }
                break;
            case 23:
                bm.f3(new j25((KeyEvent.Callback) obj3, tLObject, obj2, tL_error, (TLObject) obj, (byte) 28));
                break;
            case 24:
                bm.f3(new u37((yt7) obj3, (hu1) obj2, tLObject, (qa5) obj, (byte) 14));
                break;
            case 25:
                bm.f3(new y88(obj3, (Object) tL_error, obj2, (Object) tLObject, obj, (byte) 1));
                break;
            case 26:
                p pVar = (p) obj3;
                p48 p48Var = (p48) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    bm.f3(new pa8(pVar, tL_error, tLObject2, (byte) 2));
                    break;
                } else {
                    bm.f3(new ra8((Object) pVar, tLObject, (Object) p48Var, (byte) (objArr == true ? 1 : 0)));
                    break;
                }
            case 27:
                p pVar2 = (p) obj3;
                pVar2.getClass();
                bm.f3(new y88((Object) pVar2, (Object) tL_error, (Object) tLObject, obj2, obj, (byte) 2));
                break;
            case 28:
                bm.f3(new u37((we8) obj3, tLObject, (TL_stories.StoryItem) obj2, (qmc) obj, (byte) 20));
                break;
            default:
                bm.f3(new u37((tj8) obj3, tLObject, (wkc) obj2, (TLRPC.Photo) obj, (byte) 24));
                break;
        }
    }
}
