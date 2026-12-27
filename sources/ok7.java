// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ok7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wp7 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ ok7(wp7 wp7Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = wp7Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set set;
        byte b = this.a;
        b6c b6cVar = b6c.b;
        wp7 wp7Var = this.b;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                if (tLObject instanceof TL_account.TL_reactionsNotifySettings) {
                    TL_account.TL_reactionsNotifySettings tL_reactionsNotifySettings = (TL_account.TL_reactionsNotifySettings) tLObject;
                    SharedPreferences.Editor edit = wp7Var.c4.edit();
                    edit.putBoolean("EnableReactionsMessages", tL_reactionsNotifySettings.messages_notify_from != null);
                    b6c b6cVar2 = tL_reactionsNotifySettings.messages_notify_from;
                    if (b6cVar2 != null) {
                        edit.putBoolean("EnableReactionsMessagesContacts", b6cVar2 == b6cVar);
                    }
                    edit.putBoolean("EnableReactionsStories", tL_reactionsNotifySettings.stories_notify_from != null);
                    b6c b6cVar3 = tL_reactionsNotifySettings.stories_notify_from;
                    if (b6cVar3 != null) {
                        edit.putBoolean("EnableReactionsStoriesContacts", b6cVar3 == b6cVar);
                    }
                    edit.putBoolean("EnableReactionsPreview", tL_reactionsNotifySettings.show_previews);
                    wp7Var.getNotificationsController().k0.a(tL_reactionsNotifySettings.sound, edit, 0L, 0L, 4);
                    edit.apply();
                    wp7Var.getNotificationCenter().k(45, new Object[0]);
                    break;
                }
                break;
            case 1:
                if (tLObject instanceof sfc) {
                    wp7Var.k5 = (sfc) tLObject;
                    wp7Var.j5 = System.currentTimeMillis();
                }
                wp7Var.h5 = false;
                sfc sfcVar = wp7Var.k5;
                if (sfcVar != null && (set = wp7Var.Q3) != null) {
                    if (sfcVar.sensitive_enabled) {
                        set.add("sensitive");
                    } else {
                        set.remove("sensitive");
                    }
                    SharedPreferences sharedPreferences = wp7Var.d4;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putStringSet("ignoreRestrictionReasons", wp7Var.Q3).apply();
                    }
                }
                ArrayList arrayList = wp7Var.i5;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((ege) obj).a(wp7Var.k5);
                    }
                    wp7Var.i5.clear();
                    wp7Var.i5 = null;
                }
                wp7Var.getNotificationCenter().k(q28.Z3, new Object[0]);
                break;
            case 2:
                ft ftVar = wp7Var.r4;
                if (!wp7Var.getUserConfig().o() && (tLObject instanceof TLRPC.TL_help_appConfig)) {
                    TLRPC.JSONValue jSONValue = ((TLRPC.TL_help_appConfig) tLObject).config;
                    if (jSONValue instanceof TLRPC.TL_jsonObject) {
                        SharedPreferences.Editor edit2 = wp7Var.d4.edit();
                        ftVar.a(edit2, (TLRPC.TL_jsonObject) jSONValue);
                        edit2.apply();
                        ftVar.b();
                        break;
                    }
                }
                break;
            case 3:
                gjc gjcVar = (gjc) tLObject;
                wp7Var.q4(gjcVar.users, false);
                wp7Var.j4(gjcVar.chats, false);
                ArrayList arrayList2 = wp7Var.s;
                arrayList2.clear();
                arrayList2.addAll(gjcVar.urls);
                wp7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 4:
                wp7Var.p2--;
                if (tLObject instanceof TL_account.TL_reactionsNotifySettings) {
                    TL_account.TL_reactionsNotifySettings tL_reactionsNotifySettings2 = (TL_account.TL_reactionsNotifySettings) tLObject;
                    SharedPreferences.Editor edit3 = wp7Var.c4.edit();
                    edit3.putBoolean("EnableReactionsMessages", tL_reactionsNotifySettings2.messages_notify_from != null);
                    b6c b6cVar4 = tL_reactionsNotifySettings2.messages_notify_from;
                    if (b6cVar4 != null) {
                        edit3.putBoolean("EnableReactionsMessagesContacts", b6cVar4 == b6cVar);
                    }
                    edit3.putBoolean("EnableReactionsStories", tL_reactionsNotifySettings2.stories_notify_from != null);
                    b6c b6cVar5 = tL_reactionsNotifySettings2.stories_notify_from;
                    if (b6cVar5 != null) {
                        edit3.putBoolean("EnableReactionsStoriesContacts", b6cVar5 == b6cVar);
                    }
                    edit3.putBoolean("EnableReactionsPreview", tL_reactionsNotifySettings2.show_previews);
                    wp7Var.getNotificationsController().k0.a(tL_reactionsNotifySettings2.sound, edit3, 0L, 0L, 4);
                    edit3.apply();
                }
                if (wp7Var.p2 == 0) {
                    wp7Var.getUserConfig().W = true;
                    wp7Var.getUserConfig().u(false);
                    break;
                }
                break;
            case 5:
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size2 = vector.objects.size();
                    int i2 = 0;
                    while (true) {
                        wp7 wp7Var2 = this.b;
                        if (i2 >= size2) {
                            wp7Var2.getUserConfig().x = true;
                            wp7Var2.getUserConfig().u(false);
                            wp7Var2.getNotificationCenter().k(2, 256);
                            wp7Var2.b2 = false;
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
                                wp7Var2.getMessagesStorage().L1(j3, true);
                                TLRPC.Dialog dialog = (TLRPC.Dialog) wp7Var2.W.f(j3);
                                if (dialog != null && !dialog.unread_mark) {
                                    dialog.unread_mark = true;
                                    if (dialog.unread_count == 0) {
                                        wp7Var2.t2(j3, 0L, null);
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                }
                break;
            case 6:
                wp7Var.q2 = false;
                SharedPreferences.Editor edit4 = wp7Var.c4.edit();
                edit4.putBoolean("EnableContactJoined", tLObject instanceof TLRPC.TL_boolFalse);
                edit4.commit();
                wp7Var.getUserConfig().X = true;
                wp7Var.getUserConfig().u(false);
                break;
            case 7:
                wp7Var.P0 = false;
                ArrayList arrayList3 = wp7Var.R0;
                arrayList3.clear();
                if (tLObject instanceof Vector) {
                    arrayList3.addAll(((Vector) tLObject).objects);
                }
                wp7Var.getNotificationCenter().k(q28.T2, new Object[0]);
                break;
            default:
                wp7Var.f4((TLRPC.Updates) tLObject, false);
                break;
        }
    }
}
