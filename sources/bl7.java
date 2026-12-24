// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class bl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ bl7(pq7 pq7Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set set;
        byte b = this.a;
        pq7 pq7Var = this.b;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                if (tLObject instanceof TL_account.TL_reactionsNotifySettings) {
                    TL_account.TL_reactionsNotifySettings tL_reactionsNotifySettings = (TL_account.TL_reactionsNotifySettings) tLObject;
                    SharedPreferences.Editor edit = pq7Var.c4.edit();
                    edit.putBoolean("EnableReactionsMessages", tL_reactionsNotifySettings.messages_notify_from != null);
                    TL_account.ReactionNotificationsFrom reactionNotificationsFrom = tL_reactionsNotifySettings.messages_notify_from;
                    if (reactionNotificationsFrom != null) {
                        edit.putBoolean("EnableReactionsMessagesContacts", reactionNotificationsFrom instanceof TL_account.TL_reactionNotificationsFromContacts);
                    }
                    edit.putBoolean("EnableReactionsStories", tL_reactionsNotifySettings.stories_notify_from != null);
                    TL_account.ReactionNotificationsFrom reactionNotificationsFrom2 = tL_reactionsNotifySettings.stories_notify_from;
                    if (reactionNotificationsFrom2 != null) {
                        edit.putBoolean("EnableReactionsStoriesContacts", reactionNotificationsFrom2 instanceof TL_account.TL_reactionNotificationsFromContacts);
                    }
                    edit.putBoolean("EnableReactionsPreview", tL_reactionsNotifySettings.show_previews);
                    pq7Var.getNotificationsController().k0.a(tL_reactionsNotifySettings.sound, edit, 0L, 0L, 4);
                    edit.apply();
                    pq7Var.getNotificationCenter().k(45, new Object[0]);
                    break;
                }
                break;
            case 1:
                pq7Var.q2 = false;
                SharedPreferences.Editor edit2 = pq7Var.c4.edit();
                edit2.putBoolean("EnableContactJoined", tLObject instanceof TLRPC.TL_boolFalse);
                edit2.commit();
                pq7Var.getUserConfig().X = true;
                pq7Var.getUserConfig().u(false);
                break;
            case 2:
                if (tLObject instanceof TL_account.contentSettings) {
                    pq7Var.k5 = (TL_account.contentSettings) tLObject;
                    pq7Var.j5 = System.currentTimeMillis();
                }
                pq7Var.h5 = false;
                TL_account.contentSettings contentsettings = pq7Var.k5;
                if (contentsettings != null && (set = pq7Var.Q3) != null) {
                    if (contentsettings.sensitive_enabled) {
                        set.add("sensitive");
                    } else {
                        set.remove("sensitive");
                    }
                    SharedPreferences sharedPreferences = pq7Var.d4;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putStringSet("ignoreRestrictionReasons", pq7Var.Q3).apply();
                    }
                }
                ArrayList arrayList = pq7Var.i5;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((kyc) obj).a(pq7Var.k5);
                    }
                    pq7Var.i5.clear();
                    pq7Var.i5 = null;
                }
                pq7Var.getNotificationCenter().k(j38.Z3, new Object[0]);
                break;
            case 3:
                ht htVar = pq7Var.r4;
                if (!pq7Var.getUserConfig().o() && (tLObject instanceof TLRPC.TL_help_appConfig)) {
                    TLRPC.JSONValue jSONValue = ((TLRPC.TL_help_appConfig) tLObject).config;
                    if (jSONValue instanceof TLRPC.TL_jsonObject) {
                        SharedPreferences.Editor edit3 = pq7Var.d4.edit();
                        htVar.a(edit3, (TLRPC.TL_jsonObject) jSONValue);
                        edit3.apply();
                        htVar.b();
                        break;
                    }
                }
                break;
            case 4:
                pq7Var.p2--;
                if (tLObject instanceof TL_account.TL_reactionsNotifySettings) {
                    TL_account.TL_reactionsNotifySettings tL_reactionsNotifySettings2 = (TL_account.TL_reactionsNotifySettings) tLObject;
                    SharedPreferences.Editor edit4 = pq7Var.c4.edit();
                    edit4.putBoolean("EnableReactionsMessages", tL_reactionsNotifySettings2.messages_notify_from != null);
                    TL_account.ReactionNotificationsFrom reactionNotificationsFrom3 = tL_reactionsNotifySettings2.messages_notify_from;
                    if (reactionNotificationsFrom3 != null) {
                        edit4.putBoolean("EnableReactionsMessagesContacts", reactionNotificationsFrom3 instanceof TL_account.TL_reactionNotificationsFromContacts);
                    }
                    edit4.putBoolean("EnableReactionsStories", tL_reactionsNotifySettings2.stories_notify_from != null);
                    TL_account.ReactionNotificationsFrom reactionNotificationsFrom4 = tL_reactionsNotifySettings2.stories_notify_from;
                    if (reactionNotificationsFrom4 != null) {
                        edit4.putBoolean("EnableReactionsStoriesContacts", reactionNotificationsFrom4 instanceof TL_account.TL_reactionNotificationsFromContacts);
                    }
                    edit4.putBoolean("EnableReactionsPreview", tL_reactionsNotifySettings2.show_previews);
                    pq7Var.getNotificationsController().k0.a(tL_reactionsNotifySettings2.sound, edit4, 0L, 0L, 4);
                    edit4.apply();
                }
                if (pq7Var.p2 == 0) {
                    pq7Var.getUserConfig().W = true;
                    pq7Var.getUserConfig().u(false);
                    break;
                }
                break;
            case 5:
                TLRPC.TL_help_recentMeUrls tL_help_recentMeUrls = (TLRPC.TL_help_recentMeUrls) tLObject;
                pq7Var.o4(tL_help_recentMeUrls.users, false);
                pq7Var.h4(tL_help_recentMeUrls.chats, false);
                ArrayList arrayList2 = pq7Var.s;
                arrayList2.clear();
                arrayList2.addAll(tL_help_recentMeUrls.urls);
                pq7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 6:
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size2 = vector.objects.size();
                    int i2 = 0;
                    while (true) {
                        pq7 pq7Var2 = this.b;
                        if (i2 >= size2) {
                            pq7Var2.getUserConfig().x = true;
                            pq7Var2.getUserConfig().u(false);
                            pq7Var2.getNotificationCenter().k(2, 256);
                            pq7Var2.b2 = false;
                            break;
                        } else {
                            TLRPC.DialogPeer dialogPeer = (TLRPC.DialogPeer) vector.objects.get(i2);
                            if (dialogPeer instanceof TLRPC.TL_dialogPeer) {
                                TLRPC.Peer peer = ((TLRPC.TL_dialogPeer) dialogPeer).peer;
                                long j = peer.user_id;
                                if (j == 0) {
                                    long j2 = peer.chat_id;
                                    j = j2 != 0 ? -j2 : -peer.channel_id;
                                }
                                long j3 = j;
                                pq7Var2.getMessagesStorage().K1(j3, true);
                                TLRPC.Dialog dialog = (TLRPC.Dialog) pq7Var2.W.f(j3);
                                if (dialog != null && !dialog.unread_mark) {
                                    dialog.unread_mark = true;
                                    if (dialog.unread_count == 0) {
                                        pq7Var2.s2(j3, 0L, null);
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                }
                break;
            case 7:
                pq7Var.P0 = false;
                ArrayList arrayList3 = pq7Var.R0;
                arrayList3.clear();
                if (tLObject instanceof Vector) {
                    arrayList3.addAll(((Vector) tLObject).objects);
                }
                pq7Var.getNotificationCenter().k(j38.T2, new Object[0]);
                break;
            default:
                pq7Var.d4((TLRPC.Updates) tLObject, false);
                break;
        }
    }
}
