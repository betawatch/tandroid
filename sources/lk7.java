// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class lk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq7 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ lk7(cq7 cq7Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set set;
        byte b = this.a;
        cq7 cq7Var = this.b;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                if (tLObject instanceof TL_account.TL_reactionsNotifySettings) {
                    TL_account.TL_reactionsNotifySettings tL_reactionsNotifySettings = (TL_account.TL_reactionsNotifySettings) tLObject;
                    SharedPreferences.Editor edit = cq7Var.c4.edit();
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
                    cq7Var.getNotificationsController().k0.a(tL_reactionsNotifySettings.sound, edit, 0L, 0L, 4);
                    edit.apply();
                    cq7Var.getNotificationCenter().k(45, new Object[0]);
                    break;
                }
                break;
            case 1:
                cq7Var.q2 = false;
                SharedPreferences.Editor edit2 = cq7Var.c4.edit();
                edit2.putBoolean("EnableContactJoined", tLObject instanceof TLRPC.TL_boolFalse);
                edit2.commit();
                cq7Var.getUserConfig().X = true;
                cq7Var.getUserConfig().u(false);
                break;
            case 2:
                if (tLObject instanceof TL_account.contentSettings) {
                    cq7Var.k5 = (TL_account.contentSettings) tLObject;
                    cq7Var.j5 = System.currentTimeMillis();
                }
                cq7Var.h5 = false;
                TL_account.contentSettings contentsettings = cq7Var.k5;
                if (contentsettings != null && (set = cq7Var.Q3) != null) {
                    if (contentsettings.sensitive_enabled) {
                        set.add("sensitive");
                    } else {
                        set.remove("sensitive");
                    }
                    SharedPreferences sharedPreferences = cq7Var.d4;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putStringSet("ignoreRestrictionReasons", cq7Var.Q3).apply();
                    }
                }
                ArrayList arrayList = cq7Var.i5;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((cxc) obj).a(cq7Var.k5);
                    }
                    cq7Var.i5.clear();
                    cq7Var.i5 = null;
                }
                cq7Var.getNotificationCenter().k(v28.Z3, new Object[0]);
                break;
            case 3:
                ht htVar = cq7Var.r4;
                if (!cq7Var.getUserConfig().o() && (tLObject instanceof TLRPC.TL_help_appConfig)) {
                    TLRPC.JSONValue jSONValue = ((TLRPC.TL_help_appConfig) tLObject).config;
                    if (jSONValue instanceof TLRPC.TL_jsonObject) {
                        SharedPreferences.Editor edit3 = cq7Var.d4.edit();
                        htVar.a(edit3, (TLRPC.TL_jsonObject) jSONValue);
                        edit3.apply();
                        htVar.b();
                        break;
                    }
                }
                break;
            case 4:
                cq7Var.p2--;
                if (tLObject instanceof TL_account.TL_reactionsNotifySettings) {
                    TL_account.TL_reactionsNotifySettings tL_reactionsNotifySettings2 = (TL_account.TL_reactionsNotifySettings) tLObject;
                    SharedPreferences.Editor edit4 = cq7Var.c4.edit();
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
                    cq7Var.getNotificationsController().k0.a(tL_reactionsNotifySettings2.sound, edit4, 0L, 0L, 4);
                    edit4.apply();
                }
                if (cq7Var.p2 == 0) {
                    cq7Var.getUserConfig().W = true;
                    cq7Var.getUserConfig().u(false);
                    break;
                }
                break;
            case 5:
                TLRPC.TL_help_recentMeUrls tL_help_recentMeUrls = (TLRPC.TL_help_recentMeUrls) tLObject;
                cq7Var.p4(tL_help_recentMeUrls.users, false);
                cq7Var.i4(tL_help_recentMeUrls.chats, false);
                ArrayList arrayList2 = cq7Var.s;
                arrayList2.clear();
                arrayList2.addAll(tL_help_recentMeUrls.urls);
                cq7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 6:
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size2 = vector.objects.size();
                    int i2 = 0;
                    while (true) {
                        cq7 cq7Var2 = this.b;
                        if (i2 >= size2) {
                            cq7Var2.getUserConfig().x = true;
                            cq7Var2.getUserConfig().u(false);
                            cq7Var2.getNotificationCenter().k(2, 256);
                            cq7Var2.b2 = false;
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
                                cq7Var2.getMessagesStorage().K1(j3, true);
                                TLRPC.Dialog dialog = (TLRPC.Dialog) cq7Var2.W.f(j3);
                                if (dialog != null && !dialog.unread_mark) {
                                    dialog.unread_mark = true;
                                    if (dialog.unread_count == 0) {
                                        cq7Var2.t2(j3, 0L, null);
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                }
                break;
            case 7:
                cq7Var.P0 = false;
                ArrayList arrayList3 = cq7Var.R0;
                arrayList3.clear();
                if (tLObject instanceof Vector) {
                    arrayList3.addAll(((Vector) tLObject).objects);
                }
                cq7Var.getNotificationCenter().k(v28.T2, new Object[0]);
                break;
            default:
                cq7Var.e4((TLRPC.Updates) tLObject, false);
                break;
        }
    }
}
