// default package

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Set;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ka7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ TLObject c;

    public /* synthetic */ ka7(gg7 gg7Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = gg7Var;
        this.c = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set set;
        byte b = this.a;
        tqc tqcVar = tqc.b;
        gg7 gg7Var = this.b;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                gg7Var.P0 = false;
                ArrayList arrayList = gg7Var.R0;
                arrayList.clear();
                if (tLObject instanceof Vector) {
                    arrayList.addAll(((Vector) tLObject).objects);
                }
                gg7Var.getNotificationCenter().k(ws7.T2, new Object[0]);
                break;
            case 1:
                gg7Var.q2 = false;
                SharedPreferences.Editor edit = gg7Var.c4.edit();
                edit.putBoolean("EnableContactJoined", loa.d(flb.a, tLObject));
                edit.commit();
                gg7Var.getUserConfig().X = true;
                gg7Var.getUserConfig().u(false);
                break;
            case 2:
                if (tLObject instanceof bed) {
                    gg7Var.k5 = (bed) tLObject;
                    gg7Var.j5 = System.currentTimeMillis();
                }
                gg7Var.h5 = false;
                bed bedVar = gg7Var.k5;
                if (bedVar != null && (set = gg7Var.Q3) != null) {
                    if (bedVar.sensitive_enabled) {
                        set.add("sensitive");
                    } else {
                        set.remove("sensitive");
                    }
                    SharedPreferences sharedPreferences = gg7Var.d4;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putStringSet("ignoreRestrictionReasons", gg7Var.Q3).apply();
                    }
                }
                ArrayList arrayList2 = gg7Var.i5;
                if (arrayList2 != null) {
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        ((yjf) obj).a(gg7Var.k5);
                    }
                    gg7Var.i5.clear();
                    gg7Var.i5 = null;
                }
                gg7Var.getNotificationCenter().k(ws7.Z3, new Object[0]);
                break;
            case 3:
                us usVar = gg7Var.r4;
                if (!gg7Var.getUserConfig().o() && (tLObject instanceof ijd)) {
                    u8c u8cVar = ((ijd) tLObject).config;
                    if (u8cVar instanceof z8c) {
                        SharedPreferences.Editor edit2 = gg7Var.d4.edit();
                        usVar.a(edit2, (z8c) u8cVar);
                        edit2.apply();
                        usVar.b();
                        break;
                    }
                }
                break;
            case 4:
                mkd mkdVar = (mkd) tLObject;
                gg7Var.o4(mkdVar.users, false);
                gg7Var.h4(mkdVar.chats, false);
                ArrayList arrayList3 = gg7Var.s;
                arrayList3.clear();
                arrayList3.addAll(mkdVar.urls);
                gg7Var.getNotificationCenter().k(3, new Object[0]);
                break;
            case 5:
                gg7Var.p2--;
                if (tLObject instanceof yqc) {
                    yqc yqcVar = (yqc) tLObject;
                    SharedPreferences.Editor edit3 = gg7Var.c4.edit();
                    edit3.putBoolean("EnableReactionsMessages", yqcVar.messages_notify_from != null);
                    tqc tqcVar2 = yqcVar.messages_notify_from;
                    if (tqcVar2 != null) {
                        edit3.putBoolean("EnableReactionsMessagesContacts", tqcVar2 == tqcVar);
                    }
                    edit3.putBoolean("EnableReactionsStories", yqcVar.stories_notify_from != null);
                    tqc tqcVar3 = yqcVar.stories_notify_from;
                    if (tqcVar3 != null) {
                        edit3.putBoolean("EnableReactionsStoriesContacts", tqcVar3 == tqcVar);
                    }
                    edit3.putBoolean("EnableReactionsPreview", yqcVar.show_previews);
                    gg7Var.getNotificationsController().k0.a(yqcVar.sound, edit3, 0L, 0L, 4);
                    edit3.apply();
                }
                if (gg7Var.p2 == 0) {
                    gg7Var.getUserConfig().W = true;
                    gg7Var.getUserConfig().u(false);
                    break;
                }
                break;
            case 6:
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    int size2 = vector.objects.size();
                    int i2 = 0;
                    while (true) {
                        gg7 gg7Var2 = this.b;
                        if (i2 >= size2) {
                            gg7Var2.getUserConfig().x = true;
                            gg7Var2.getUserConfig().u(false);
                            gg7Var2.getNotificationCenter().k(2, 256);
                            gg7Var2.b2 = false;
                            break;
                        } else {
                            avb avbVar = (avb) vector.objects.get(i2);
                            if (avbVar instanceof bvb) {
                                bnc bncVar = ((bvb) avbVar).peer;
                                long j = bncVar.user_id;
                                if (j == 0) {
                                    long j2 = bncVar.chat_id;
                                    j = j2 != 0 ? -j2 : -bncVar.channel_id;
                                }
                                long j3 = j;
                                gg7Var2.getMessagesStorage().M1(j3, true);
                                qub qubVar = (qub) gg7Var2.W.f(j3);
                                if (qubVar != null && !qubVar.unread_mark) {
                                    qubVar.unread_mark = true;
                                    if (qubVar.unread_count == 0) {
                                        gg7Var2.t2(j3, 0L, null);
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                }
                break;
            case 7:
                if (tLObject instanceof yqc) {
                    yqc yqcVar2 = (yqc) tLObject;
                    SharedPreferences.Editor edit4 = gg7Var.c4.edit();
                    edit4.putBoolean("EnableReactionsMessages", yqcVar2.messages_notify_from != null);
                    tqc tqcVar4 = yqcVar2.messages_notify_from;
                    if (tqcVar4 != null) {
                        edit4.putBoolean("EnableReactionsMessagesContacts", tqcVar4 == tqcVar);
                    }
                    edit4.putBoolean("EnableReactionsStories", yqcVar2.stories_notify_from != null);
                    tqc tqcVar5 = yqcVar2.stories_notify_from;
                    if (tqcVar5 != null) {
                        edit4.putBoolean("EnableReactionsStoriesContacts", tqcVar5 == tqcVar);
                    }
                    edit4.putBoolean("EnableReactionsPreview", yqcVar2.show_previews);
                    gg7Var.getNotificationsController().k0.a(yqcVar2.sound, edit4, 0L, 0L, 4);
                    edit4.apply();
                    gg7Var.getNotificationCenter().k(45, new Object[0]);
                    break;
                }
                break;
            default:
                gg7Var.d4((g8d) tLObject, false);
                break;
        }
    }
}
