// default package

import android.view.KeyEvent;
import android.widget.Toast;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class sh5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sh5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        byte b = this.a;
        wm1 wm1Var = null;
        byte b2 = 1;
        int i2 = 0;
        Object[] objArr = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                cm.f3(new yf5(tLObject, (ArrayList) obj3, (ArrayList) obj2, (q65) obj, (byte) 3));
                break;
            case 1:
                qo5 qo5Var = (qo5) obj3;
                String str = (String) obj;
                ro5 ro5Var = qo5Var.r;
                if (Objects.equals(qo5Var.h, (String) obj2) && (tLObject instanceof TLRPC.TL_messages_foundStickerSets)) {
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
                        if (!ro5Var.R || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    i = ((e) ro5Var).currentAccount;
                    ArrayList t0 = l47.d0(i).t0(ro5Var.l0());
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
                    cm.f3(new yf5(qo5Var, arrayList, arrayList3, str, (byte) 6));
                    break;
                }
                break;
            case 2:
                String str3 = LaunchActivity.G1;
                cm.f3(new q65(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 13));
                break;
            case 3:
                String str4 = LaunchActivity.G1;
                cm.f3(new q65(obj3, obj2, tLObject, (TLObject) obj, tL_error, (byte) 11));
                break;
            case 4:
                String str5 = LaunchActivity.G1;
                cm.f3(new q65(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 10));
                break;
            case 5:
                cm.f3(new q65((byte) 14, obj3, (Object) tLObject, obj2, obj, tL_error));
                break;
            case 6:
                cm.f3(new t46((vo6) obj3, (ee[]) obj2, (TLRPC.TL_messageMediaVenue) obj, (byte) 21));
                break;
            case 7:
                cm.f3(new q65((KeyEvent.Callback) obj3, tLObject, obj2, tL_error, (TLObject) obj, (byte) 16));
                break;
            case 8:
                cm.f3(new q65((KeyEvent.Callback) obj3, tLObject, obj2, tL_error, (TLObject) obj, (byte) 18));
                break;
            case 9:
                cm.f3(new q65((KeyEvent.Callback) obj3, tLObject, obj2, tL_error, (TLObject) obj, (byte) 17));
                break;
            case 10:
                cm.f3(new q65(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 19));
                break;
            case 11:
                ((qw6) obj3).e((ow6) obj2, (TLRPC.TL_upload_getCdnFile) obj, tLObject, tL_error);
                break;
            case 12:
                ((qw6) obj3).e((ow6) obj2, (TLRPC.TL_upload_getFile) obj, tLObject, tL_error);
                break;
            case 13:
                ((AtomicReference) obj3).set(tLObject);
                ((AtomicReference) obj2).set(tL_error);
                ((CountDownLatch) obj).countDown();
                break;
            case 14:
                l47 l47Var = (l47) obj3;
                TLRPC.TL_messages_faveSticker tL_messages_faveSticker = (TLRPC.TL_messages_faveSticker) obj;
                if (tL_error != null && mk4.r(tL_error.text) && obj2 != null) {
                    l47Var.getFileRefController().u(new Object[]{tL_messages_faveSticker}, obj2);
                    break;
                } else {
                    cm.f3(new k17(l47Var, (byte) 7));
                    break;
                }
                break;
            case 15:
                l47 l47Var2 = (l47) obj3;
                TLRPC.TL_messages_saveRecentSticker tL_messages_saveRecentSticker = (TLRPC.TL_messages_saveRecentSticker) obj;
                if (tL_error != null && mk4.r(tL_error.text) && obj2 != null) {
                    l47Var2.getFileRefController().u(new Object[]{tL_messages_saveRecentSticker}, obj2);
                    break;
                }
                break;
            case 16:
                cm.f3(new j37((Object) tL_error, obj3, obj2, obj, (byte) 6));
                break;
            case 17:
                ej7 ej7Var = (ej7) obj3;
                String str6 = (String) obj2;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) obj;
                ej7Var.getClass();
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        wm1Var = njb.m0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    cm.f3(new kg7(ej7Var, (TL_stats.TL_statsGraphError) tLObject, b2));
                }
                cm.f3(new q65((byte) 20, (Object) ej7Var, (Object) wm1Var, (Object) str6, (Object) tL_loadAsyncGraph, tL_error));
                break;
            case 18:
                bj7 bj7Var = (bj7) obj3;
                String str7 = (String) obj2;
                ly lyVar = (ly) obj;
                if (tLObject instanceof TL_stats.TL_statsGraph) {
                    try {
                        wm1Var = njb.m0(new JSONObject(((TL_stats.TL_statsGraph) tLObject).json.data), bj7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof TL_stats.TL_statsGraphError) {
                    Toast.makeText(bj7Var.getContext(), ((TL_stats.TL_statsGraphError) tLObject).error, 1).show();
                }
                cm.f3(new j37((Object) bj7Var, (Object) wm1Var, (Object) lyVar, str7, (byte) 7));
                break;
            case 19:
                ep7 ep7Var = (ep7) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_messages_createChat tL_messages_createChat = (TLRPC.TL_messages_createChat) obj;
                if (tL_error == null) {
                    if (tLObject instanceof TLRPC.TL_messages_invitedUsers) {
                        TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) tLObject;
                        ep7Var.Z3(tL_messages_invitedUsers.updates, false);
                        cm.f3(new fi2(ep7Var, tL_messages_invitedUsers, (byte) 9));
                        break;
                    }
                } else {
                    cm.f3(new tl7(ep7Var, tL_error, eVar, tL_messages_createChat, (byte) 2));
                    break;
                }
                break;
            case 20:
                ep7 ep7Var2 = (ep7) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_channels_createChannel tL_channels_createChannel = (TLRPC.TL_channels_createChannel) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ep7Var2.Z3(updates, false);
                    cm.f3(new kg7(ep7Var2, updates, (byte) 16));
                    break;
                } else {
                    cm.f3(new tl7(ep7Var2, tL_error, eVar2, tL_channels_createChannel, (byte) 1));
                    break;
                }
            case 21:
                ep7 ep7Var3 = (ep7) obj3;
                TLRPC.TL_messages_saveGif tL_messages_saveGif = (TLRPC.TL_messages_saveGif) obj;
                if (tL_error != null && mk4.r(tL_error.text)) {
                    ep7Var3.getFileRefController().u(new Object[]{tL_messages_saveGif}, obj2);
                    break;
                }
                break;
            case 22:
                cm.f3(new q65((byte) 22, obj3, (Object) tLObject, obj2, obj, tL_error));
                break;
            case 23:
                ep7 ep7Var4 = (ep7) obj3;
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) obj2;
                String str8 = (String) obj;
                if ((tLObject instanceof TLRPC.TL_boolTrue) && chatFull != null) {
                    cm.f3(new ln7((Object) ep7Var4, (Object) chatFull, (Object) str8, (byte) (objArr == true ? 1 : 0)));
                    break;
                }
                break;
            case 24:
                ep7 ep7Var5 = (ep7) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                if (tLObject != null) {
                    TLRPC.TL_messages_affectedHistory tL_messages_affectedHistory = (TLRPC.TL_messages_affectedHistory) tLObject;
                    boolean T = dg2.T(chat);
                    int i4 = tL_messages_affectedHistory.pts;
                    int i5 = tL_messages_affectedHistory.pts_count;
                    if (T) {
                        ep7Var5.W3(i4, i5, chat.id);
                    } else {
                        ep7Var5.X3(i4, -1, i5);
                    }
                    ep7Var5.getMessagesStorage().i2(chat != null ? -chat.id : user.id, null, false, 0, 0, false, null);
                    break;
                }
                break;
            case 25:
                ep7 ep7Var6 = (ep7) obj3;
                hm7 hm7Var = (hm7) obj2;
                nd2 nd2Var = (nd2) obj;
                ep7Var6.getClass();
                if (tLObject == null) {
                    if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                        if (nd2Var != null) {
                            nd2Var.run();
                            break;
                        }
                    } else if (hm7Var != null) {
                        hm7Var.run();
                        break;
                    }
                } else {
                    ep7Var6.Z3((TLRPC.Updates) tLObject, false);
                    cm.f3(new pm7(ep7Var6, (byte) 12));
                    if (hm7Var != null) {
                        hm7Var.run();
                        break;
                    }
                }
                break;
            case 26:
                cm.f3(new q65((KeyEvent.Callback) obj3, tLObject, obj2, tL_error, (TLObject) obj, (byte) 28));
                break;
            case 27:
                cm.f3(new j37(obj3, obj2, (Object) tLObject, obj, (byte) 15));
                break;
            case 28:
                cm.f3(new uf8(obj3, (Object) tL_error, obj2, (Object) tLObject, obj, (byte) 1));
                break;
            default:
                p pVar = (p) obj3;
                j18 j18Var = (j18) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                byte b3 = 2;
                if (!(tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo)) {
                    cm.f3(new mh8(pVar, tL_error, tLObject2, b3));
                    break;
                } else {
                    cm.f3(new yf8(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, j18Var, b3));
                    break;
                }
        }
    }
}
