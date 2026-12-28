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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class sr0 extends ph0 {
    public static volatile sr0[] f = new sr0[4];
    public final i75 a;
    public final i75 b;
    public final Set c;
    public final LongSparseArray d;
    public final SharedPreferences e;

    public sr0(int i) {
        super(i);
        this.a = new i75((byte) 13);
        this.b = new i75((byte) 13);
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
            return n6f.w(gj7.w1(i).b2(Long.valueOf(j)));
        }
        gj7.w1(i).O0(Long.valueOf(-j));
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
        p5c p5cVar;
        p5c p5cVar2;
        p5c p5cVar3;
        long j;
        long j2;
        String str;
        long D;
        if (list == null || list.isEmpty() || this.c.remove(tLMethod)) {
            return true;
        }
        boolean z = tLMethod instanceof TLRPC.TL_messages_sendMessage;
        if (z) {
            p5cVar2 = ((TLRPC.TL_messages_sendMessage) tLMethod).peer;
        } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            p5cVar2 = ((TLRPC.TL_messages_sendMedia) tLMethod).peer;
        } else if (tLMethod instanceof bud) {
            p5cVar2 = ((bud) tLMethod).peer;
        } else if (tLMethod instanceof x2e) {
            p5cVar2 = ((x2e) tLMethod).peer;
        } else if (tLMethod instanceof gxd) {
            p5cVar2 = ((gxd) tLMethod).to_peer;
        } else if (tLMethod instanceof y2e) {
            p5cVar2 = ((y2e) tLMethod).peer;
        } else {
            p5cVar = null;
            final long m = fj3.m(p5cVar);
            if (p5cVar != null || m <= 0 || !n6f.x(getMessagesController().b2(Long.valueOf(m)))) {
                return true;
            }
            final long[] jArr = new long[list.size()];
            byte b = 0;
            for (int i = 0; i < list.size(); i++) {
                jArr[i] = ((xa7) list.get(i)).j1();
            }
            if (z) {
                j2 = ((TLRPC.TL_messages_sendMessage) tLMethod).random_id;
            } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                j2 = ((TLRPC.TL_messages_sendMedia) tLMethod).random_id;
            } else if (tLMethod instanceof bud) {
                j2 = ((bud) tLMethod).random_id;
            } else {
                if (!(tLMethod instanceof x2e)) {
                    if (tLMethod instanceof gxd) {
                        ArrayList<Long> arrayList = ((gxd) tLMethod).random_id;
                        int size = arrayList.size();
                        long j3 = 0;
                        j = 0;
                        int i2 = 0;
                        while (i2 < size) {
                            Long l = arrayList.get(i2);
                            i2++;
                            j3 = sy6.s(j3, l.longValue());
                            p5cVar = p5cVar;
                        }
                        p5cVar3 = p5cVar;
                        j2 = j3;
                    } else {
                        p5cVar3 = p5cVar;
                        j = 0;
                        if (tLMethod instanceof y2e) {
                            ArrayList<t7c> arrayList2 = ((y2e) tLMethod).multi_media;
                            int size2 = arrayList2.size();
                            int i3 = 0;
                            j2 = 0;
                            while (i3 < size2) {
                                t7c t7cVar = arrayList2.get(i3);
                                i3++;
                                j2 = sy6.s(j2, t7cVar.random_id);
                            }
                        } else {
                            j2 = 0;
                        }
                    }
                    if (!((!z ? ((TLRPC.TL_messages_sendMessage) tLMethod).reply_to : tLMethod instanceof TLRPC.TL_messages_sendMedia ? ((TLRPC.TL_messages_sendMedia) tLMethod).reply_to : tLMethod instanceof bud ? ((bud) tLMethod).reply_to : tLMethod instanceof x2e ? ((x2e) tLMethod).reply_to : tLMethod instanceof gxd ? ((gxd) tLMethod).reply_to : tLMethod instanceof y2e ? ((y2e) tLMethod).reply_to : null) instanceof v6c)) {
                        return true;
                    }
                    if ((tLMethod instanceof gxd) && ((gxd) tLMethod).top_msg_id != 0) {
                        return true;
                    }
                    if (z) {
                        str = ((TLRPC.TL_messages_sendMessage) tLMethod).message;
                    } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                        str = ((TLRPC.TL_messages_sendMedia) tLMethod).message;
                    } else if (tLMethod instanceof bud) {
                        str = ((bud) tLMethod).message;
                    } else {
                        if (tLMethod instanceof y2e) {
                            ArrayList<t7c> arrayList3 = ((y2e) tLMethod).multi_media;
                            int size3 = arrayList3.size();
                            int i4 = 0;
                            while (i4 < size3) {
                                t7c t7cVar2 = arrayList3.get(i4);
                                i4++;
                                t7c t7cVar3 = t7cVar2;
                                if (!TextUtils.isEmpty(t7cVar3.message)) {
                                    str = t7cVar3.message;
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
                        D = vfa.D();
                    }
                    if (TextUtils.isEmpty(str)) {
                        str = ki6.M0(2131743429, null);
                    } else if (str.length() > 16) {
                        str = str.substring(0, 16).concat("...");
                    }
                    final String str2 = str;
                    ql7 ql7Var = new ql7() { // from class: kr0
                        @Override // ql7
                        public final void a(int i5) {
                            sr0 sr0Var = sr0.this;
                            TLMethod tLMethod2 = tLMethod;
                            Runnable runnable2 = runnable;
                            if (i5 <= 0) {
                                sr0Var.c.add(tLMethod2);
                                nm.h3(runnable2);
                                return;
                            }
                            boolean z2 = tLMethod2 instanceof gxd;
                            if (z2) {
                                gxd gxdVar = (gxd) tLMethod2;
                                gxdVar.top_msg_id = i5;
                                gxdVar.flags |= 512;
                            } else {
                                v6c v6cVar = new v6c();
                                v6cVar.reply_to_msg_id = i5;
                                if (tLMethod2 instanceof TLRPC.TL_messages_sendMessage) {
                                    TLRPC.TL_messages_sendMessage tL_messages_sendMessage = (TLRPC.TL_messages_sendMessage) tLMethod2;
                                    tL_messages_sendMessage.reply_to = v6cVar;
                                    tL_messages_sendMessage.flags |= 1;
                                } else if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                    tL_messages_sendMedia.reply_to = v6cVar;
                                    tL_messages_sendMedia.flags |= 1;
                                } else if (tLMethod2 instanceof bud) {
                                    ((bud) tLMethod2).reply_to = v6cVar;
                                } else if (tLMethod2 instanceof x2e) {
                                    ((x2e) tLMethod2).reply_to = v6cVar;
                                } else if (z2) {
                                    gxd gxdVar2 = (gxd) tLMethod2;
                                    gxdVar2.reply_to = v6cVar;
                                    gxdVar2.flags |= 1;
                                } else if (tLMethod2 instanceof y2e) {
                                    y2e y2eVar = (y2e) tLMethod2;
                                    y2eVar.reply_to = v6cVar;
                                    y2eVar.flags |= 1;
                                }
                            }
                            sr0Var.getMessagesStorage().a.b(new v00(sr0Var, jArr, m, i5, runnable2));
                        }
                    };
                    final long m2 = fj3.m(p5cVar3);
                    LongSparseArray longSparseArray = this.d;
                    List list2 = (List) longSparseArray.get(m2);
                    if (list2 != null) {
                        list2.add(ql7Var);
                        return false;
                    }
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(ql7Var);
                    longSparseArray.put(m2, arrayList4);
                    awd awdVar = new awd();
                    awdVar.title = TextUtils.isEmpty(str2) ? "#New Chat" : str2;
                    awdVar.title_missing = true;
                    awdVar.peer = p5cVar3;
                    awdVar.random_id = D;
                    final long j4 = D;
                    getConnectionsManager().sendRequestTyped(awdVar, new lc(b), new w7f() { // from class: mr0
                        @Override // w7f
                        public final void a(Object obj, Object obj2) {
                            ArrayList<zsc> arrayList5;
                            ezc ezcVar = (ezc) obj;
                            sr0 sr0Var = sr0.this;
                            long j5 = m2;
                            if (ezcVar == null) {
                                sr0Var.g(-1, j5);
                                return;
                            }
                            ArrayList<zsc> arrayList6 = ezcVar.updates;
                            int size4 = arrayList6.size();
                            int i5 = 0;
                            int i6 = 0;
                            int i7 = 0;
                            while (i7 < size4) {
                                zsc zscVar = arrayList6.get(i7);
                                i7++;
                                zsc zscVar2 = zscVar;
                                if (zscVar2 instanceof uvc) {
                                    uvc uvcVar = (uvc) zscVar2;
                                    arrayList5 = arrayList6;
                                    if (uvcVar.random_id == j4) {
                                        i5 = uvcVar.id;
                                    }
                                } else {
                                    arrayList5 = arrayList6;
                                    if (zscVar2 instanceof gwc) {
                                        TLRPC.Message message = ((gwc) zscVar2).message;
                                        if (i6 == 0 && message != null && (message.action instanceof yec) && xa7.E0(message) == j5) {
                                            i6 = message.id;
                                        }
                                    }
                                }
                                arrayList6 = arrayList5;
                            }
                            if (i5 == 0) {
                                i5 = i6;
                            }
                            sr0Var.getMessagesController().f4(ezcVar, false);
                            if (i5 == 0) {
                                sr0Var.g(-1, j5);
                                return;
                            }
                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                            yec yecVar = new yec();
                            String str3 = str2;
                            yecVar.title = str3;
                            tL_messageService.action = yecVar;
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
                            tL_forumTopic.notify_settings = new iic();
                            tL_forumTopic.icon_color = 0;
                            tL_forumTopic.title_missing = true;
                            sr0Var.getMessagesController().m4.r(j5, tL_forumTopic, true);
                            sr0Var.g(i5, j5);
                            sr0Var.getNotificationCenter().k(yv7.S5, new qr0(j5, i5));
                        }
                    });
                    return false;
                }
                j2 = ((x2e) tLMethod).random_id;
            }
            p5cVar3 = p5cVar;
            j = 0;
            if (!((!z ? ((TLRPC.TL_messages_sendMessage) tLMethod).reply_to : tLMethod instanceof TLRPC.TL_messages_sendMedia ? ((TLRPC.TL_messages_sendMedia) tLMethod).reply_to : tLMethod instanceof bud ? ((bud) tLMethod).reply_to : tLMethod instanceof x2e ? ((x2e) tLMethod).reply_to : tLMethod instanceof gxd ? ((gxd) tLMethod).reply_to : tLMethod instanceof y2e ? ((y2e) tLMethod).reply_to : null) instanceof v6c)) {
            }
        }
        p5cVar = p5cVar2;
        final long m3 = fj3.m(p5cVar);
        return p5cVar != null ? true : true;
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
        getNotificationCenter().k(yv7.U5, new or0(j, nr0Var.b, j3));
    }

    public final void g(int i, long j) {
        LongSparseArray longSparseArray = this.d;
        List list = (List) longSparseArray.get(j);
        if (list != null) {
            longSparseArray.remove(j);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((ql7) it.next()).a(i);
            }
        }
    }

    public final void h(int i, long j) {
        long j2;
        i75 i75Var;
        long j3 = i;
        i75 i75Var2 = this.a;
        long j4 = j;
        LongSparseArray z = i75Var2.z(j4, j3);
        if (z != null) {
            int size = z.size();
            int i2 = 0;
            while (i2 < size) {
                nr0 nr0Var = (nr0) z.valueAt(i2);
                if (nr0Var.e) {
                    long j5 = j3;
                    getNotificationCenter().k(yv7.U5, new or0(j4, nr0Var.b, j5));
                    i75Var = i75Var2;
                    i75Var.K(j, j5, nr0Var.a);
                    j2 = j5;
                    i2--;
                    size--;
                } else {
                    j2 = j3;
                    i75Var = i75Var2;
                }
                i2++;
                j4 = j;
                i75Var2 = i75Var;
                j3 = j2;
            }
        }
    }

    public final void i(long j, long j2, boolean z) {
        this.e.edit().putBoolean(j + "_" + j2, z).apply();
    }
}
