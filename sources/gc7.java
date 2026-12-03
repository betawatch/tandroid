// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class gc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah7 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ gc7(ah7 ah7Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set set;
        byte b = this.a;
        ah7 ah7Var = this.b;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                ah7Var.n2 = false;
                SharedPreferences.Editor edit = ah7Var.Z3.edit();
                edit.putBoolean("EnableContactJoined", tLObject instanceof TLRPC.TL_boolFalse);
                edit.commit();
                ah7Var.getUserConfig().U = true;
                ah7Var.getUserConfig().u(false);
                break;
            case 1:
                if (tLObject instanceof TL_account.contentSettings) {
                    ah7Var.e5 = (TL_account.contentSettings) tLObject;
                    ah7Var.d5 = System.currentTimeMillis();
                }
                ah7Var.b5 = false;
                TL_account.contentSettings contentsettings = ah7Var.e5;
                if (contentsettings != null && (set = ah7Var.N3) != null) {
                    if (contentsettings.sensitive_enabled) {
                        set.add("sensitive");
                    } else {
                        set.remove("sensitive");
                    }
                    SharedPreferences sharedPreferences = ah7Var.a4;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putStringSet("ignoreRestrictionReasons", ah7Var.N3).apply();
                    }
                }
                ArrayList arrayList = ah7Var.c5;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((qic) obj).a(ah7Var.e5);
                    }
                    ah7Var.c5.clear();
                    ah7Var.c5 = null;
                }
                ah7Var.getNotificationCenter().k(es7.U3, new Object[0]);
                break;
            case 2:
                TLRPC.TL_help_recentMeUrls tL_help_recentMeUrls = (TLRPC.TL_help_recentMeUrls) tLObject;
                ah7Var.k4(tL_help_recentMeUrls.users, false);
                ah7Var.d4(tL_help_recentMeUrls.chats, false);
                ArrayList arrayList2 = ah7Var.s;
                arrayList2.clear();
                arrayList2.addAll(tL_help_recentMeUrls.urls);
                ah7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 3:
                ah7Var.m2--;
                if (tLObject instanceof TL_account.TL_reactionsNotifySettings) {
                    TL_account.TL_reactionsNotifySettings tL_reactionsNotifySettings = (TL_account.TL_reactionsNotifySettings) tLObject;
                    SharedPreferences.Editor edit2 = ah7Var.Z3.edit();
                    edit2.putBoolean("EnableReactionsMessages", tL_reactionsNotifySettings.messages_notify_from != null);
                    TL_account.ReactionNotificationsFrom reactionNotificationsFrom = tL_reactionsNotifySettings.messages_notify_from;
                    if (reactionNotificationsFrom != null) {
                        edit2.putBoolean("EnableReactionsMessagesContacts", reactionNotificationsFrom instanceof TL_account.TL_reactionNotificationsFromContacts);
                    }
                    edit2.putBoolean("EnableReactionsStories", tL_reactionsNotifySettings.stories_notify_from != null);
                    TL_account.ReactionNotificationsFrom reactionNotificationsFrom2 = tL_reactionsNotifySettings.stories_notify_from;
                    if (reactionNotificationsFrom2 != null) {
                        edit2.putBoolean("EnableReactionsStoriesContacts", reactionNotificationsFrom2 instanceof TL_account.TL_reactionNotificationsFromContacts);
                    }
                    edit2.putBoolean("EnableReactionsPreview", tL_reactionsNotifySettings.show_previews);
                    ah7Var.getNotificationsController().h0.a(tL_reactionsNotifySettings.sound, edit2, 0L, 0L, 4);
                    edit2.apply();
                }
                if (ah7Var.m2 == 0) {
                    ah7Var.getUserConfig().T = true;
                    ah7Var.getUserConfig().u(false);
                    break;
                }
                break;
            case 4:
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size2 = vector.objects.size();
                    int i2 = 0;
                    while (true) {
                        ah7 ah7Var2 = this.b;
                        if (i2 >= size2) {
                            ah7Var2.getUserConfig().x = true;
                            ah7Var2.getUserConfig().u(false);
                            ah7Var2.getNotificationCenter().k(2, 256);
                            ah7Var2.Y1 = false;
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
                                ah7Var2.getMessagesStorage().I1(j3, true);
                                TLRPC.Dialog dialog = (TLRPC.Dialog) ah7Var2.T.f(j3);
                                if (dialog != null && !dialog.unread_mark) {
                                    dialog.unread_mark = true;
                                    if (dialog.unread_count == 0) {
                                        ah7Var2.p2(j3, 0L, null);
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                }
                break;
            case 5:
                if (tLObject instanceof TL_account.TL_reactionsNotifySettings) {
                    TL_account.TL_reactionsNotifySettings tL_reactionsNotifySettings2 = (TL_account.TL_reactionsNotifySettings) tLObject;
                    SharedPreferences.Editor edit3 = ah7Var.Z3.edit();
                    edit3.putBoolean("EnableReactionsMessages", tL_reactionsNotifySettings2.messages_notify_from != null);
                    TL_account.ReactionNotificationsFrom reactionNotificationsFrom3 = tL_reactionsNotifySettings2.messages_notify_from;
                    if (reactionNotificationsFrom3 != null) {
                        edit3.putBoolean("EnableReactionsMessagesContacts", reactionNotificationsFrom3 instanceof TL_account.TL_reactionNotificationsFromContacts);
                    }
                    edit3.putBoolean("EnableReactionsStories", tL_reactionsNotifySettings2.stories_notify_from != null);
                    TL_account.ReactionNotificationsFrom reactionNotificationsFrom4 = tL_reactionsNotifySettings2.stories_notify_from;
                    if (reactionNotificationsFrom4 != null) {
                        edit3.putBoolean("EnableReactionsStoriesContacts", reactionNotificationsFrom4 instanceof TL_account.TL_reactionNotificationsFromContacts);
                    }
                    edit3.putBoolean("EnableReactionsPreview", tL_reactionsNotifySettings2.show_previews);
                    ah7Var.getNotificationsController().h0.a(tL_reactionsNotifySettings2.sound, edit3, 0L, 0L, 4);
                    edit3.apply();
                    ah7Var.getNotificationCenter().k(43, new Object[0]);
                    break;
                }
                break;
            case 6:
                ah7Var.M0 = false;
                ArrayList arrayList3 = ah7Var.O0;
                arrayList3.clear();
                if (tLObject instanceof Vector) {
                    arrayList3.addAll(((Vector) tLObject).objects);
                }
                ah7Var.getNotificationCenter().k(es7.R2, new Object[0]);
                break;
            default:
                ah7Var.Z3((TLRPC.Updates) tLObject, false);
                break;
        }
    }
}
