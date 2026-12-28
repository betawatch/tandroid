// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ae7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ ae7(gj7 gj7Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set set;
        byte b = this.a;
        clc clcVar = clc.b;
        gj7 gj7Var = this.b;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                if (tLObject instanceof dlc) {
                    dlc dlcVar = (dlc) tLObject;
                    SharedPreferences.Editor edit = gj7Var.c4.edit();
                    edit.putBoolean("EnableReactionsMessages", dlcVar.messages_notify_from != null);
                    clc clcVar2 = dlcVar.messages_notify_from;
                    if (clcVar2 != null) {
                        edit.putBoolean("EnableReactionsMessagesContacts", clcVar2 == clcVar);
                    }
                    edit.putBoolean("EnableReactionsStories", dlcVar.stories_notify_from != null);
                    clc clcVar3 = dlcVar.stories_notify_from;
                    if (clcVar3 != null) {
                        edit.putBoolean("EnableReactionsStoriesContacts", clcVar3 == clcVar);
                    }
                    edit.putBoolean("EnableReactionsPreview", dlcVar.show_previews);
                    gj7Var.getNotificationsController().k0.a(dlcVar.sound, edit, 0L, 0L, 4);
                    edit.apply();
                    gj7Var.getNotificationCenter().k(45, new Object[0]);
                    break;
                }
                break;
            case 1:
                if (tLObject instanceof f3d) {
                    gj7Var.k5 = (f3d) tLObject;
                    gj7Var.j5 = System.currentTimeMillis();
                }
                gj7Var.h5 = false;
                f3d f3dVar = gj7Var.k5;
                if (f3dVar != null && (set = gj7Var.Q3) != null) {
                    if (f3dVar.sensitive_enabled) {
                        set.add("sensitive");
                    } else {
                        set.remove("sensitive");
                    }
                    SharedPreferences sharedPreferences = gj7Var.d4;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putStringSet("ignoreRestrictionReasons", gj7Var.Q3).apply();
                    }
                }
                ArrayList arrayList = gj7Var.i5;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((d8f) obj).a(gj7Var.k5);
                    }
                    gj7Var.i5.clear();
                    gj7Var.i5 = null;
                }
                gj7Var.getNotificationCenter().k(yv7.Z3, new Object[0]);
                break;
            case 2:
                ss ssVar = gj7Var.r4;
                if (!gj7Var.getUserConfig().o() && (tLObject instanceof l8d)) {
                    y9c y9cVar = ((l8d) tLObject).config;
                    if (y9cVar instanceof dac) {
                        SharedPreferences.Editor edit2 = gj7Var.d4.edit();
                        ssVar.a(edit2, (dac) y9cVar);
                        edit2.apply();
                        ssVar.b();
                        break;
                    }
                }
                break;
            case 3:
                m9d m9dVar = (m9d) tLObject;
                gj7Var.q4(m9dVar.users, false);
                gj7Var.j4(m9dVar.chats, false);
                ArrayList arrayList2 = gj7Var.s;
                arrayList2.clear();
                arrayList2.addAll(m9dVar.urls);
                gj7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 4:
                gj7Var.p2--;
                if (tLObject instanceof dlc) {
                    dlc dlcVar2 = (dlc) tLObject;
                    SharedPreferences.Editor edit3 = gj7Var.c4.edit();
                    edit3.putBoolean("EnableReactionsMessages", dlcVar2.messages_notify_from != null);
                    clc clcVar4 = dlcVar2.messages_notify_from;
                    if (clcVar4 != null) {
                        edit3.putBoolean("EnableReactionsMessagesContacts", clcVar4 == clcVar);
                    }
                    edit3.putBoolean("EnableReactionsStories", dlcVar2.stories_notify_from != null);
                    clc clcVar5 = dlcVar2.stories_notify_from;
                    if (clcVar5 != null) {
                        edit3.putBoolean("EnableReactionsStoriesContacts", clcVar5 == clcVar);
                    }
                    edit3.putBoolean("EnableReactionsPreview", dlcVar2.show_previews);
                    gj7Var.getNotificationsController().k0.a(dlcVar2.sound, edit3, 0L, 0L, 4);
                    edit3.apply();
                }
                if (gj7Var.p2 == 0) {
                    gj7Var.getUserConfig().W = true;
                    gj7Var.getUserConfig().u(false);
                    break;
                }
                break;
            case 5:
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size2 = vector.objects.size();
                    int i2 = 0;
                    while (true) {
                        gj7 gj7Var2 = this.b;
                        if (i2 >= size2) {
                            gj7Var2.getUserConfig().x = true;
                            gj7Var2.getUserConfig().u(false);
                            gj7Var2.getNotificationCenter().k(2, 256);
                            gj7Var2.b2 = false;
                            break;
                        } else {
                            eyb eybVar = (eyb) vector.objects.get(i2);
                            if (eybVar instanceof fyb) {
                                cic cicVar = ((fyb) eybVar).peer;
                                long j = cicVar.user_id;
                                if (j == 0) {
                                    long j2 = cicVar.chat_id;
                                    j = j2 != 0 ? -j2 : -cicVar.channel_id;
                                }
                                long j3 = j;
                                gj7Var2.getMessagesStorage().L1(j3, true);
                                yxb yxbVar = (yxb) gj7Var2.W.f(j3);
                                if (yxbVar != null && !yxbVar.unread_mark) {
                                    yxbVar.unread_mark = true;
                                    if (yxbVar.unread_count == 0) {
                                        gj7Var2.t2(j3, 0L, null);
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                }
                break;
            case 6:
                gj7Var.q2 = false;
                SharedPreferences.Editor edit4 = gj7Var.c4.edit();
                edit4.putBoolean("EnableContactJoined", emb.d(hqb.a, tLObject));
                edit4.commit();
                gj7Var.getUserConfig().X = true;
                gj7Var.getUserConfig().u(false);
                break;
            case 7:
                gj7Var.P0 = false;
                ArrayList arrayList3 = gj7Var.R0;
                arrayList3.clear();
                if (tLObject instanceof Vector) {
                    arrayList3.addAll(((Vector) tLObject).objects);
                }
                gj7Var.getNotificationCenter().k(yv7.T2, new Object[0]);
                break;
            default:
                gj7Var.f4((ezc) tLObject, false);
                break;
        }
    }
}
