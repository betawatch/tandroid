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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kr0 extends jh0 {
    public static volatile kr0[] f = new kr0[4];
    public final jt2 a;
    public final jt2 b;
    public final Set c;
    public final LongSparseArray d;
    public final SharedPreferences e;

    public kr0(int i) {
        super(i);
        this.a = new jt2((byte) 12);
        this.b = new jt2((byte) 12);
        this.c = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.d = new LongSparseArray();
        this.e = a.b.getSharedPreferences("bot_drafts" + i, 0);
    }

    public static kr0 b(int i) {
        kr0 kr0Var;
        kr0 kr0Var2 = f[i];
        if (kr0Var2 != null) {
            return kr0Var2;
        }
        synchronized (kr0.class) {
            kr0Var = f[i];
            if (kr0Var == null) {
                kr0[] kr0VarArr = f;
                kr0 kr0Var3 = new kr0(i);
                kr0VarArr[i] = kr0Var3;
                kr0Var = kr0Var3;
            }
        }
        return kr0Var;
    }

    public static boolean d(int i, long j) {
        if (j > 0) {
            return iif.w(gg7.w1(i).b2(Long.valueOf(j)));
        }
        gg7.w1(i).O0(Long.valueOf(-j));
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
        h4c h4cVar;
        h4c h4cVar2;
        h4c h4cVar3;
        long j;
        long j2;
        String str;
        long D;
        if (list == null || list.isEmpty() || this.c.remove(tLMethod)) {
            return true;
        }
        boolean z = tLMethod instanceof TLRPC.TL_messages_sendMessage;
        if (z) {
            h4cVar2 = ((TLRPC.TL_messages_sendMessage) tLMethod).peer;
        } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            h4cVar2 = ((TLRPC.TL_messages_sendMedia) tLMethod).peer;
        } else if (tLMethod instanceof y5e) {
            h4cVar2 = ((y5e) tLMethod).peer;
        } else if (tLMethod instanceof vee) {
            h4cVar2 = ((vee) tLMethod).peer;
        } else if (tLMethod instanceof c9e) {
            h4cVar2 = ((c9e) tLMethod).to_peer;
        } else if (tLMethod instanceof wee) {
            h4cVar2 = ((wee) tLMethod).peer;
        } else {
            h4cVar = null;
            final long m = nth.m(h4cVar);
            if (h4cVar != null || m <= 0 || !iif.x(getMessagesController().b2(Long.valueOf(m)))) {
                return true;
            }
            final long[] jArr = new long[list.size()];
            byte b = 0;
            for (int i = 0; i < list.size(); i++) {
                jArr[i] = ((z77) list.get(i)).j1();
            }
            if (z) {
                j2 = ((TLRPC.TL_messages_sendMessage) tLMethod).random_id;
            } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                j2 = ((TLRPC.TL_messages_sendMedia) tLMethod).random_id;
            } else if (tLMethod instanceof y5e) {
                j2 = ((y5e) tLMethod).random_id;
            } else {
                if (!(tLMethod instanceof vee)) {
                    if (tLMethod instanceof c9e) {
                        ArrayList<Long> arrayList = ((c9e) tLMethod).random_id;
                        int size = arrayList.size();
                        long j3 = 0;
                        j = 0;
                        int i2 = 0;
                        while (i2 < size) {
                            Long l = arrayList.get(i2);
                            i2++;
                            j3 = cw6.s(j3, l.longValue());
                            h4cVar = h4cVar;
                        }
                        h4cVar3 = h4cVar;
                        j2 = j3;
                    } else {
                        h4cVar3 = h4cVar;
                        j = 0;
                        if (tLMethod instanceof wee) {
                            ArrayList<m6c> arrayList2 = ((wee) tLMethod).multi_media;
                            int size2 = arrayList2.size();
                            int i3 = 0;
                            j2 = 0;
                            while (i3 < size2) {
                                m6c m6cVar = arrayList2.get(i3);
                                i3++;
                                j2 = cw6.s(j2, m6cVar.random_id);
                            }
                        } else {
                            j2 = 0;
                        }
                    }
                    if (!((!z ? ((TLRPC.TL_messages_sendMessage) tLMethod).reply_to : tLMethod instanceof TLRPC.TL_messages_sendMedia ? ((TLRPC.TL_messages_sendMedia) tLMethod).reply_to : tLMethod instanceof y5e ? ((y5e) tLMethod).reply_to : tLMethod instanceof vee ? ((vee) tLMethod).reply_to : tLMethod instanceof c9e ? ((c9e) tLMethod).reply_to : tLMethod instanceof wee ? ((wee) tLMethod).reply_to : null) instanceof n5c)) {
                        return true;
                    }
                    if ((tLMethod instanceof c9e) && ((c9e) tLMethod).top_msg_id != 0) {
                        return true;
                    }
                    if (z) {
                        str = ((TLRPC.TL_messages_sendMessage) tLMethod).message;
                    } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                        str = ((TLRPC.TL_messages_sendMedia) tLMethod).message;
                    } else if (tLMethod instanceof y5e) {
                        str = ((y5e) tLMethod).message;
                    } else {
                        if (tLMethod instanceof wee) {
                            ArrayList<m6c> arrayList3 = ((wee) tLMethod).multi_media;
                            int size3 = arrayList3.size();
                            int i4 = 0;
                            while (i4 < size3) {
                                m6c m6cVar2 = arrayList3.get(i4);
                                i4++;
                                m6c m6cVar3 = m6cVar2;
                                if (!TextUtils.isEmpty(m6cVar3.message)) {
                                    str = m6cVar3.message;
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
                        D = hba.D();
                    }
                    if (TextUtils.isEmpty(str)) {
                        str = rf6.M0(2131743393, null);
                    } else if (str.length() > 16) {
                        str = str.substring(0, 16).concat("...");
                    }
                    final String str2 = str;
                    pi7 pi7Var = new pi7() { // from class: cr0
                        @Override // pi7
                        public final void a(int i5) {
                            kr0 kr0Var = kr0.this;
                            TLMethod tLMethod2 = tLMethod;
                            Runnable runnable2 = runnable;
                            if (i5 <= 0) {
                                kr0Var.c.add(tLMethod2);
                                pm.h3(runnable2);
                                return;
                            }
                            boolean z2 = tLMethod2 instanceof c9e;
                            if (z2) {
                                c9e c9eVar = (c9e) tLMethod2;
                                c9eVar.top_msg_id = i5;
                                c9eVar.flags |= 512;
                            } else {
                                n5c n5cVar = new n5c();
                                n5cVar.reply_to_msg_id = i5;
                                if (tLMethod2 instanceof TLRPC.TL_messages_sendMessage) {
                                    TLRPC.TL_messages_sendMessage tL_messages_sendMessage = (TLRPC.TL_messages_sendMessage) tLMethod2;
                                    tL_messages_sendMessage.reply_to = n5cVar;
                                    tL_messages_sendMessage.flags |= 1;
                                } else if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                    tL_messages_sendMedia.reply_to = n5cVar;
                                    tL_messages_sendMedia.flags |= 1;
                                } else if (tLMethod2 instanceof y5e) {
                                    ((y5e) tLMethod2).reply_to = n5cVar;
                                } else if (tLMethod2 instanceof vee) {
                                    ((vee) tLMethod2).reply_to = n5cVar;
                                } else if (z2) {
                                    c9e c9eVar2 = (c9e) tLMethod2;
                                    c9eVar2.reply_to = n5cVar;
                                    c9eVar2.flags |= 1;
                                } else if (tLMethod2 instanceof wee) {
                                    wee weeVar = (wee) tLMethod2;
                                    weeVar.reply_to = n5cVar;
                                    weeVar.flags |= 1;
                                }
                            }
                            kr0Var.getMessagesStorage().a.b(new t00(kr0Var, jArr, m, i5, runnable2));
                        }
                    };
                    final long m2 = nth.m(h4cVar3);
                    LongSparseArray longSparseArray = this.d;
                    List list2 = (List) longSparseArray.get(m2);
                    if (list2 != null) {
                        list2.add(pi7Var);
                        return false;
                    }
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(pi7Var);
                    longSparseArray.put(m2, arrayList4);
                    w7e w7eVar = new w7e();
                    w7eVar.title = TextUtils.isEmpty(str2) ? "#New Chat" : str2;
                    w7eVar.title_missing = true;
                    w7eVar.peer = h4cVar3;
                    w7eVar.random_id = D;
                    final long j4 = D;
                    getConnectionsManager().sendRequestTyped(w7eVar, new mc(b), new rjf() { // from class: er0
                        @Override // rjf
                        public final void a(Object obj, Object obj2) {
                            ArrayList<a2d> arrayList5;
                            g8d g8dVar = (g8d) obj;
                            kr0 kr0Var = kr0.this;
                            long j5 = m2;
                            if (g8dVar == null) {
                                kr0Var.g(-1, j5);
                                return;
                            }
                            ArrayList<a2d> arrayList6 = g8dVar.updates;
                            int size4 = arrayList6.size();
                            int i5 = 0;
                            int i6 = 0;
                            int i7 = 0;
                            while (i7 < size4) {
                                a2d a2dVar = arrayList6.get(i7);
                                i7++;
                                a2d a2dVar2 = a2dVar;
                                if (a2dVar2 instanceof v4d) {
                                    v4d v4dVar = (v4d) a2dVar2;
                                    arrayList5 = arrayList6;
                                    if (v4dVar.random_id == j4) {
                                        i5 = v4dVar.id;
                                    }
                                } else {
                                    arrayList5 = arrayList6;
                                    if (a2dVar2 instanceof h5d) {
                                        fac facVar = ((h5d) a2dVar2).message;
                                        if (i6 == 0 && facVar != null && (facVar.action instanceof zdc) && z77.E0(facVar) == j5) {
                                            i6 = facVar.id;
                                        }
                                    }
                                }
                                arrayList6 = arrayList5;
                            }
                            if (i5 == 0) {
                                i5 = i6;
                            }
                            kr0Var.getMessagesController().d4(g8dVar, false);
                            if (i5 == 0) {
                                kr0Var.g(-1, j5);
                                return;
                            }
                            gyb gybVar = new gyb();
                            whc whcVar = new whc();
                            zdc zdcVar = new zdc();
                            String str3 = str2;
                            zdcVar.title = str3;
                            whcVar.action = zdcVar;
                            whcVar.peer_id = kr0Var.getMessagesController().C1(j5);
                            whcVar.dialog_id = j5;
                            whcVar.id = i5;
                            whcVar.date = (int) (System.currentTimeMillis() / 1000);
                            gybVar.id = i5;
                            gybVar.my = true;
                            gybVar.flags |= 2;
                            gybVar.topicStartMessage = whcVar;
                            gybVar.title = str3;
                            gybVar.top_message = i5;
                            gybVar.topMessage = whcVar;
                            gybVar.from_id = kr0Var.getMessagesController().C1(kr0Var.getUserConfig().n);
                            gybVar.notify_settings = new lnc();
                            gybVar.icon_color = 0;
                            gybVar.title_missing = true;
                            kr0Var.getMessagesController().m4.r(j5, gybVar, true);
                            kr0Var.g(i5, j5);
                            kr0Var.getNotificationCenter().k(ws7.S5, new ir0(j5, i5));
                        }
                    });
                    return false;
                }
                j2 = ((vee) tLMethod).random_id;
            }
            h4cVar3 = h4cVar;
            j = 0;
            if (!((!z ? ((TLRPC.TL_messages_sendMessage) tLMethod).reply_to : tLMethod instanceof TLRPC.TL_messages_sendMedia ? ((TLRPC.TL_messages_sendMedia) tLMethod).reply_to : tLMethod instanceof y5e ? ((y5e) tLMethod).reply_to : tLMethod instanceof vee ? ((vee) tLMethod).reply_to : tLMethod instanceof c9e ? ((c9e) tLMethod).reply_to : tLMethod instanceof wee ? ((wee) tLMethod).reply_to : null) instanceof n5c)) {
            }
        }
        h4cVar = h4cVar2;
        final long m3 = nth.m(h4cVar);
        return h4cVar != null ? true : true;
    }

    public final boolean c(int i, long j) {
        LongSparseArray k = this.a.k(j, i);
        if (k != null && k.size() > 0) {
            int size = k.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((fr0) k.valueAt(i2)).e) {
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
        fr0 fr0Var = (fr0) this.a.q(j, j3, j2);
        if (fr0Var == null) {
            return;
        }
        getNotificationCenter().k(ws7.U5, new gr0(j, fr0Var.b, j3));
    }

    public final void g(int i, long j) {
        LongSparseArray longSparseArray = this.d;
        List list = (List) longSparseArray.get(j);
        if (list != null) {
            longSparseArray.remove(j);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((pi7) it.next()).a(i);
            }
        }
    }

    public final void h(int i, long j) {
        long j2;
        jt2 jt2Var;
        long j3 = i;
        jt2 jt2Var2 = this.a;
        long j4 = j;
        LongSparseArray k = jt2Var2.k(j4, j3);
        if (k != null) {
            int size = k.size();
            int i2 = 0;
            while (i2 < size) {
                fr0 fr0Var = (fr0) k.valueAt(i2);
                if (fr0Var.e) {
                    long j5 = j3;
                    getNotificationCenter().k(ws7.U5, new gr0(j4, fr0Var.b, j5));
                    jt2Var = jt2Var2;
                    jt2Var.q(j, j5, fr0Var.a);
                    j2 = j5;
                    i2--;
                    size--;
                } else {
                    j2 = j3;
                    jt2Var = jt2Var2;
                }
                i2++;
                j4 = j;
                jt2Var2 = jt2Var;
                j3 = j2;
            }
        }
    }

    public final void i(long j, long j2, boolean z) {
        this.e.edit().putBoolean(j + "_" + j2, z).apply();
    }
}
