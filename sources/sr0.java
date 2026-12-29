// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.LongSparseArray;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class sr0 extends ph0 {
    public static volatile sr0[] f = new sr0[4];
    public final j75 a;
    public final j75 b;
    public final Set c;
    public final LongSparseArray d;
    public final SharedPreferences e;

    public sr0(int i) {
        super(i);
        this.a = new j75((byte) 13);
        this.b = new j75((byte) 13);
        this.c = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.d = new LongSparseArray();
        this.e = a.b.getSharedPreferences("bot_drafts" + i, 0);
    }

    public static sr0 b(int i) {
        sr0 sr0Var;
        sr0 sr0Var2 = f[i];
        if (sr0Var2 != null) {
            return sr0Var2;
        }
        synchronized (sr0.class) {
            sr0Var = f[i];
            if (sr0Var == null) {
                sr0[] sr0VarArr = f;
                sr0 sr0Var3 = new sr0(i);
                sr0VarArr[i] = sr0Var3;
                sr0Var = sr0Var3;
            }
        }
        return sr0Var;
    }

    public static boolean d(int i, long j) {
        if (j > 0) {
            return faf.w(mk7.w1(i).b2(Long.valueOf(j)));
        }
        mk7.w1(i).O0(Long.valueOf(-j));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(final TLMethod tLMethod, List list, final Runnable runnable) {
        g8c g8cVar;
        g8c g8cVar2;
        g8c g8cVar3;
        long j;
        long j2;
        String str;
        long D;
        if (list == null || list.isEmpty() || this.c.remove(tLMethod)) {
            return true;
        }
        boolean z = tLMethod instanceof TLRPC.TL_messages_sendMessage;
        if (z) {
            g8cVar2 = ((TLRPC.TL_messages_sendMessage) tLMethod).peer;
        } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            g8cVar2 = ((TLRPC.TL_messages_sendMedia) tLMethod).peer;
        } else if (tLMethod instanceof wwd) {
            g8cVar2 = ((wwd) tLMethod).peer;
        } else if (tLMethod instanceof u5e) {
            g8cVar2 = ((u5e) tLMethod).peer;
        } else if (tLMethod instanceof b0e) {
            g8cVar2 = ((b0e) tLMethod).to_peer;
        } else if (tLMethod instanceof v5e) {
            g8cVar2 = ((v5e) tLMethod).peer;
        } else {
            g8cVar = null;
            final long m = gj3.m(g8cVar);
            if (g8cVar != null || m <= 0 || !faf.x(getMessagesController().b2(Long.valueOf(m)))) {
                return true;
            }
            final long[] jArr = new long[list.size()];
            byte b = 0;
            for (int i = 0; i < list.size(); i++) {
                jArr[i] = ((dc7) list.get(i)).j1();
            }
            if (z) {
                j2 = ((TLRPC.TL_messages_sendMessage) tLMethod).random_id;
            } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                j2 = ((TLRPC.TL_messages_sendMedia) tLMethod).random_id;
            } else if (tLMethod instanceof wwd) {
                j2 = ((wwd) tLMethod).random_id;
            } else {
                if (!(tLMethod instanceof u5e)) {
                    if (tLMethod instanceof b0e) {
                        ArrayList<Long> arrayList = ((b0e) tLMethod).random_id;
                        int size = arrayList.size();
                        long j3 = 0;
                        j = 0;
                        int i2 = 0;
                        while (i2 < size) {
                            Long l = arrayList.get(i2);
                            i2++;
                            j3 = zz6.s(j3, l.longValue());
                            g8cVar = g8cVar;
                        }
                        g8cVar3 = g8cVar;
                        j2 = j3;
                    } else {
                        g8cVar3 = g8cVar;
                        j = 0;
                        if (tLMethod instanceof v5e) {
                            ArrayList<kac> arrayList2 = ((v5e) tLMethod).multi_media;
                            int size2 = arrayList2.size();
                            int i3 = 0;
                            j2 = 0;
                            while (i3 < size2) {
                                kac kacVar = arrayList2.get(i3);
                                i3++;
                                j2 = zz6.s(j2, kacVar.random_id);
                            }
                        } else {
                            j2 = 0;
                        }
                    }
                    if (!((!z ? ((TLRPC.TL_messages_sendMessage) tLMethod).reply_to : tLMethod instanceof TLRPC.TL_messages_sendMedia ? ((TLRPC.TL_messages_sendMedia) tLMethod).reply_to : tLMethod instanceof wwd ? ((wwd) tLMethod).reply_to : tLMethod instanceof u5e ? ((u5e) tLMethod).reply_to : tLMethod instanceof b0e ? ((b0e) tLMethod).reply_to : tLMethod instanceof v5e ? ((v5e) tLMethod).reply_to : null) instanceof m9c)) {
                        return true;
                    }
                    if ((tLMethod instanceof b0e) && ((b0e) tLMethod).top_msg_id != 0) {
                        return true;
                    }
                    if (z) {
                        str = ((TLRPC.TL_messages_sendMessage) tLMethod).message;
                    } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                        str = ((TLRPC.TL_messages_sendMedia) tLMethod).message;
                    } else if (tLMethod instanceof wwd) {
                        str = ((wwd) tLMethod).message;
                    } else {
                        if (tLMethod instanceof v5e) {
                            ArrayList<kac> arrayList3 = ((v5e) tLMethod).multi_media;
                            int size3 = arrayList3.size();
                            int i4 = 0;
                            while (i4 < size3) {
                                kac kacVar2 = arrayList3.get(i4);
                                i4++;
                                kac kacVar3 = kacVar2;
                                if (!TextUtils.isEmpty(kacVar3.message)) {
                                    str = kacVar3.message;
                                    break;
                                }
                            }
                        }
                        str = null;
                    }
                    if (j2 != j) {
                        D = ~j2;
                    } else {
                        getSendMessagesHelper().getClass();
                        D = oha.D();
                    }
                    if (TextUtils.isEmpty(str)) {
                        str = fj6.M0(2131743395, null);
                    } else if (str.length() > 16) {
                        str = str.substring(0, 16).concat("...");
                    }
                    final String str2 = str;
                    vm7 vm7Var = new vm7() { // from class: kr0
                        @Override // vm7
                        public final void a(int i5) {
                            sr0 sr0Var = sr0.this;
                            TLMethod tLMethod2 = tLMethod;
                            Runnable runnable2 = runnable;
                            if (i5 <= 0) {
                                sr0Var.c.add(tLMethod2);
                                nm.h3(runnable2);
                                return;
                            }
                            boolean z2 = tLMethod2 instanceof b0e;
                            if (z2) {
                                b0e b0eVar = (b0e) tLMethod2;
                                b0eVar.top_msg_id = i5;
                                b0eVar.flags |= 512;
                            } else {
                                m9c m9cVar = new m9c();
                                m9cVar.reply_to_msg_id = i5;
                                if (tLMethod2 instanceof TLRPC.TL_messages_sendMessage) {
                                    TLRPC.TL_messages_sendMessage tL_messages_sendMessage = (TLRPC.TL_messages_sendMessage) tLMethod2;
                                    tL_messages_sendMessage.reply_to = m9cVar;
                                    tL_messages_sendMessage.flags |= 1;
                                } else if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                    tL_messages_sendMedia.reply_to = m9cVar;
                                    tL_messages_sendMedia.flags |= 1;
                                } else if (tLMethod2 instanceof wwd) {
                                    ((wwd) tLMethod2).reply_to = m9cVar;
                                } else if (tLMethod2 instanceof u5e) {
                                    ((u5e) tLMethod2).reply_to = m9cVar;
                                } else if (z2) {
                                    b0e b0eVar2 = (b0e) tLMethod2;
                                    b0eVar2.reply_to = m9cVar;
                                    b0eVar2.flags |= 1;
                                } else if (tLMethod2 instanceof v5e) {
                                    v5e v5eVar = (v5e) tLMethod2;
                                    v5eVar.reply_to = m9cVar;
                                    v5eVar.flags |= 1;
                                }
                            }
                            sr0Var.getMessagesStorage().a.b(new v00(sr0Var, jArr, m, i5, runnable2));
                        }
                    };
                    final long m2 = gj3.m(g8cVar3);
                    LongSparseArray longSparseArray = this.d;
                    List list2 = (List) longSparseArray.get(m2);
                    if (list2 != null) {
                        list2.add(vm7Var);
                        return false;
                    }
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(vm7Var);
                    longSparseArray.put(m2, arrayList4);
                    vyd vydVar = new vyd();
                    vydVar.title = TextUtils.isEmpty(str2) ? "#New Chat" : str2;
                    vydVar.title_missing = true;
                    vydVar.peer = g8cVar3;
                    vydVar.random_id = D;
                    final long j4 = D;
                    getConnectionsManager().sendRequestTyped(vydVar, new lc(b), new nbf() { // from class: mr0
                        @Override // nbf
                        public final void a(Object obj, Object obj2) {
                            ArrayList<rvc> arrayList5;
                            y1d y1dVar = (y1d) obj;
                            sr0 sr0Var = sr0.this;
                            long j5 = m2;
                            if (y1dVar == null) {
                                sr0Var.g(-1, j5);
                                return;
                            }
                            ArrayList<rvc> arrayList6 = y1dVar.updates;
                            int size4 = arrayList6.size();
                            int i5 = 0;
                            int i6 = 0;
                            int i7 = 0;
                            while (i7 < size4) {
                                rvc rvcVar = arrayList6.get(i7);
                                i7++;
                                rvc rvcVar2 = rvcVar;
                                if (rvcVar2 instanceof nyc) {
                                    nyc nycVar = (nyc) rvcVar2;
                                    arrayList5 = arrayList6;
                                    if (nycVar.random_id == j4) {
                                        i5 = nycVar.id;
                                    }
                                } else {
                                    arrayList5 = arrayList6;
                                    if (rvcVar2 instanceof zyc) {
                                        TLRPC.Message message = ((zyc) rvcVar2).message;
                                        if (i6 == 0 && message != null && (message.action instanceof qhc) && dc7.E0(message) == j5) {
                                            i6 = message.id;
                                        }
                                    }
                                }
                                arrayList6 = arrayList5;
                            }
                            if (i5 == 0) {
                                i5 = i6;
                            }
                            sr0Var.getMessagesController().d4(y1dVar, false);
                            if (i5 == 0) {
                                sr0Var.g(-1, j5);
                                return;
                            }
                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                            qhc qhcVar = new qhc();
                            String str3 = str2;
                            qhcVar.title = str3;
                            tL_messageService.action = qhcVar;
                            tL_messageService.peer_id = sr0Var.getMessagesController().C1(j5);
                            tL_messageService.dialog_id = j5;
                            tL_messageService.id = i5;
                            tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                            tL_forumTopic.id = i5;
                            tL_forumTopic.my = true;
                            tL_forumTopic.flags |= 2;
                            tL_forumTopic.topicStartMessage = tL_messageService;
                            tL_forumTopic.title = str3;
                            tL_forumTopic.top_message = i5;
                            tL_forumTopic.topMessage = tL_messageService;
                            tL_forumTopic.from_id = sr0Var.getMessagesController().C1(sr0Var.getUserConfig().n);
                            tL_forumTopic.notify_settings = new alc();
                            tL_forumTopic.icon_color = 0;
                            tL_forumTopic.title_missing = true;
                            sr0Var.getMessagesController().m4.r(j5, tL_forumTopic, true);
                            sr0Var.g(i5, j5);
                            sr0Var.getNotificationCenter().k(ex7.S5, new qr0(j5, i5));
                        }
                    });
                    return false;
                }
                j2 = ((u5e) tLMethod).random_id;
            }
            g8cVar3 = g8cVar;
            j = 0;
            if (!((!z ? ((TLRPC.TL_messages_sendMessage) tLMethod).reply_to : tLMethod instanceof TLRPC.TL_messages_sendMedia ? ((TLRPC.TL_messages_sendMedia) tLMethod).reply_to : tLMethod instanceof wwd ? ((wwd) tLMethod).reply_to : tLMethod instanceof u5e ? ((u5e) tLMethod).reply_to : tLMethod instanceof b0e ? ((b0e) tLMethod).reply_to : tLMethod instanceof v5e ? ((v5e) tLMethod).reply_to : null) instanceof m9c)) {
            }
        }
        g8cVar = g8cVar2;
        final long m3 = gj3.m(g8cVar);
        return g8cVar != null ? true : true;
    }

    public final boolean c(int i, long j) {
        LongSparseArray z = this.a.z(j, i);
        if (z != null && z.size() > 0) {
            int size = z.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((nr0) z.valueAt(i2)).e) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean e(long j, long j2) {
        return this.e.getBoolean(j + "_" + j2, false);
    }

    public final void f(long j, int i, long j2) {
        long j3 = i;
        nr0 nr0Var = (nr0) this.a.K(j, j3, j2);
        if (nr0Var == null) {
            return;
        }
        getNotificationCenter().k(ex7.U5, new or0(j, nr0Var.b, j3));
    }

    public final void g(int i, long j) {
        LongSparseArray longSparseArray = this.d;
        List list = (List) longSparseArray.get(j);
        if (list != null) {
            longSparseArray.remove(j);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((vm7) it.next()).a(i);
            }
        }
    }

    public final void h(int i, long j) {
        long j2;
        j75 j75Var;
        long j3 = i;
        j75 j75Var2 = this.a;
        long j4 = j;
        LongSparseArray z = j75Var2.z(j4, j3);
        if (z != null) {
            int size = z.size();
            int i2 = 0;
            while (i2 < size) {
                nr0 nr0Var = (nr0) z.valueAt(i2);
                if (nr0Var.e) {
                    long j5 = j3;
                    getNotificationCenter().k(ex7.U5, new or0(j4, nr0Var.b, j5));
                    j75Var = j75Var2;
                    j75Var.K(j, j5, nr0Var.a);
                    j2 = j5;
                    i2--;
                    size--;
                } else {
                    j2 = j3;
                    j75Var = j75Var2;
                }
                i2++;
                j4 = j;
                j75Var2 = j75Var;
                j3 = j2;
            }
        }
    }

    public final void i(long j, long j2, boolean z) {
        this.e.edit().putBoolean(j + "_" + j2, z).apply();
    }
}
