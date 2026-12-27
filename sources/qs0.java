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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class qs0 extends ii0 {
    public static volatile qs0[] f = new qs0[4];
    public final h3a a;
    public final h3a b;
    public final Set c;
    public final LongSparseArray d;
    public final SharedPreferences e;

    public qs0(int i) {
        super(i);
        this.a = new h3a((byte) 12);
        this.b = new h3a((byte) 12);
        this.c = DesugarCollections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
        this.d = new LongSparseArray();
        this.e = a.b.getSharedPreferences("bot_drafts" + i, 0);
    }

    public static qs0 b(int i) {
        qs0 qs0Var;
        qs0 qs0Var2 = f[i];
        if (qs0Var2 != null) {
            return qs0Var2;
        }
        synchronized (qs0.class) {
            qs0Var = f[i];
            if (qs0Var == null) {
                qs0[] qs0VarArr = f;
                qs0 qs0Var3 = new qs0(i);
                qs0VarArr[i] = qs0Var3;
                qs0Var = qs0Var3;
            }
        }
        return qs0Var;
    }

    public static boolean d(int i, long j) {
        if (j > 0) {
            return nee.w(wp7.w1(i).b2(Long.valueOf(j)));
        }
        wp7.w1(i).O0(Long.valueOf(-j));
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
        TLRPC.InputPeer inputPeer;
        TLRPC.InputPeer inputPeer2;
        TLRPC.InputPeer inputPeer3;
        long j;
        long j2;
        String str;
        long D;
        if (list == null || list.isEmpty() || this.c.remove(tLMethod)) {
            return true;
        }
        boolean z = tLMethod instanceof TLRPC.TL_messages_sendMessage;
        if (z) {
            inputPeer2 = ((TLRPC.TL_messages_sendMessage) tLMethod).peer;
        } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
            inputPeer2 = ((TLRPC.TL_messages_sendMedia) tLMethod).peer;
        } else if (tLMethod instanceof q0d) {
            inputPeer2 = ((q0d) tLMethod).peer;
        } else if (tLMethod instanceof p9d) {
            inputPeer2 = ((p9d) tLMethod).peer;
        } else if (tLMethod instanceof w3d) {
            inputPeer2 = ((w3d) tLMethod).to_peer;
        } else if (tLMethod instanceof q9d) {
            inputPeer2 = ((q9d) tLMethod).peer;
        } else {
            inputPeer = null;
            final long m = cm3.m(inputPeer);
            if (inputPeer != null || m <= 0 || !nee.x(getMessagesController().b2(Long.valueOf(m)))) {
                return true;
            }
            final long[] jArr = new long[list.size()];
            byte b = 0;
            for (int i = 0; i < list.size(); i++) {
                jArr[i] = ((hh7) list.get(i)).i1();
            }
            if (z) {
                j2 = ((TLRPC.TL_messages_sendMessage) tLMethod).random_id;
            } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                j2 = ((TLRPC.TL_messages_sendMedia) tLMethod).random_id;
            } else if (tLMethod instanceof q0d) {
                j2 = ((q0d) tLMethod).random_id;
            } else {
                if (!(tLMethod instanceof p9d)) {
                    if (tLMethod instanceof w3d) {
                        ArrayList<Long> arrayList = ((w3d) tLMethod).random_id;
                        int size = arrayList.size();
                        long j3 = 0;
                        j = 0;
                        int i2 = 0;
                        while (i2 < size) {
                            Long l = arrayList.get(i2);
                            i2++;
                            j3 = c57.s(j3, l.longValue());
                            inputPeer = inputPeer;
                        }
                        inputPeer3 = inputPeer;
                        j2 = j3;
                    } else {
                        inputPeer3 = inputPeer;
                        j = 0;
                        if (tLMethod instanceof q9d) {
                            ArrayList<TLRPC.TL_inputSingleMedia> arrayList2 = ((q9d) tLMethod).multi_media;
                            int size2 = arrayList2.size();
                            int i3 = 0;
                            j2 = 0;
                            while (i3 < size2) {
                                TLRPC.TL_inputSingleMedia tL_inputSingleMedia = arrayList2.get(i3);
                                i3++;
                                j2 = c57.s(j2, tL_inputSingleMedia.random_id);
                            }
                        } else {
                            j2 = 0;
                        }
                    }
                    if (!((!z ? ((TLRPC.TL_messages_sendMessage) tLMethod).reply_to : tLMethod instanceof TLRPC.TL_messages_sendMedia ? ((TLRPC.TL_messages_sendMedia) tLMethod).reply_to : tLMethod instanceof q0d ? ((q0d) tLMethod).reply_to : tLMethod instanceof p9d ? ((p9d) tLMethod).reply_to : tLMethod instanceof w3d ? ((w3d) tLMethod).reply_to : tLMethod instanceof q9d ? ((q9d) tLMethod).reply_to : null) instanceof TLRPC.TL_inputReplyToMessage)) {
                        return true;
                    }
                    if ((tLMethod instanceof w3d) && ((w3d) tLMethod).top_msg_id != 0) {
                        return true;
                    }
                    if (z) {
                        str = ((TLRPC.TL_messages_sendMessage) tLMethod).message;
                    } else if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                        str = ((TLRPC.TL_messages_sendMedia) tLMethod).message;
                    } else if (tLMethod instanceof q0d) {
                        str = ((q0d) tLMethod).message;
                    } else {
                        if (tLMethod instanceof q9d) {
                            ArrayList<TLRPC.TL_inputSingleMedia> arrayList3 = ((q9d) tLMethod).multi_media;
                            int size3 = arrayList3.size();
                            int i4 = 0;
                            while (i4 < size3) {
                                TLRPC.TL_inputSingleMedia tL_inputSingleMedia2 = arrayList3.get(i4);
                                i4++;
                                TLRPC.TL_inputSingleMedia tL_inputSingleMedia3 = tL_inputSingleMedia2;
                                if (!TextUtils.isEmpty(tL_inputSingleMedia3.message)) {
                                    str = tL_inputSingleMedia3.message;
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
                        D = xoa.D();
                    }
                    if (TextUtils.isEmpty(str)) {
                        str = oo6.M0(2131743429, null);
                    } else if (str.length() > 16) {
                        str = str.substring(0, 16).concat("...");
                    }
                    final String str2 = str;
                    fs7 fs7Var = new fs7() { // from class: is0
                        @Override // fs7
                        public final void a(int i5) {
                            qs0 qs0Var = qs0.this;
                            TLMethod tLMethod2 = tLMethod;
                            Runnable runnable2 = runnable;
                            if (i5 <= 0) {
                                qs0Var.c.add(tLMethod2);
                                an.h3(runnable2);
                                return;
                            }
                            boolean z2 = tLMethod2 instanceof w3d;
                            if (z2) {
                                w3d w3dVar = (w3d) tLMethod2;
                                w3dVar.top_msg_id = i5;
                                w3dVar.flags |= 512;
                            } else {
                                TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                                tL_inputReplyToMessage.reply_to_msg_id = i5;
                                if (tLMethod2 instanceof TLRPC.TL_messages_sendMessage) {
                                    TLRPC.TL_messages_sendMessage tL_messages_sendMessage = (TLRPC.TL_messages_sendMessage) tLMethod2;
                                    tL_messages_sendMessage.reply_to = tL_inputReplyToMessage;
                                    tL_messages_sendMessage.flags |= 1;
                                } else if (tLMethod2 instanceof TLRPC.TL_messages_sendMedia) {
                                    TLRPC.TL_messages_sendMedia tL_messages_sendMedia = (TLRPC.TL_messages_sendMedia) tLMethod2;
                                    tL_messages_sendMedia.reply_to = tL_inputReplyToMessage;
                                    tL_messages_sendMedia.flags |= 1;
                                } else if (tLMethod2 instanceof q0d) {
                                    ((q0d) tLMethod2).reply_to = tL_inputReplyToMessage;
                                } else if (tLMethod2 instanceof p9d) {
                                    ((p9d) tLMethod2).reply_to = tL_inputReplyToMessage;
                                } else if (z2) {
                                    w3d w3dVar2 = (w3d) tLMethod2;
                                    w3dVar2.reply_to = tL_inputReplyToMessage;
                                    w3dVar2.flags |= 1;
                                } else if (tLMethod2 instanceof q9d) {
                                    q9d q9dVar = (q9d) tLMethod2;
                                    q9dVar.reply_to = tL_inputReplyToMessage;
                                    q9dVar.flags |= 1;
                                }
                            }
                            qs0Var.getMessagesStorage().a.b(new k10(qs0Var, jArr, m, i5, runnable2));
                        }
                    };
                    final long m2 = cm3.m(inputPeer3);
                    LongSparseArray longSparseArray = this.d;
                    List list2 = (List) longSparseArray.get(m2);
                    if (list2 != null) {
                        list2.add(fs7Var);
                        return false;
                    }
                    ArrayList arrayList4 = new ArrayList(1);
                    arrayList4.add(fs7Var);
                    longSparseArray.put(m2, arrayList4);
                    q2d q2dVar = new q2d();
                    q2dVar.title = TextUtils.isEmpty(str2) ? "#New Chat" : str2;
                    q2dVar.title_missing = true;
                    q2dVar.peer = inputPeer3;
                    q2dVar.random_id = D;
                    final long j4 = D;
                    getConnectionsManager().sendRequestTyped(q2dVar, new oc(b), new xfe() { // from class: ks0
                        @Override // xfe
                        public final void a(Object obj, Object obj2) {
                            ArrayList<p8c> arrayList5;
                            TLRPC.Updates updates = (TLRPC.Updates) obj;
                            qs0 qs0Var = qs0.this;
                            long j5 = m2;
                            if (updates == null) {
                                qs0Var.g(-1, j5);
                                return;
                            }
                            ArrayList<p8c> arrayList6 = updates.updates;
                            int size4 = arrayList6.size();
                            int i5 = 0;
                            int i6 = 0;
                            int i7 = 0;
                            while (i7 < size4) {
                                p8c p8cVar = arrayList6.get(i7);
                                i7++;
                                p8c p8cVar2 = p8cVar;
                                if (p8cVar2 instanceof kbc) {
                                    kbc kbcVar = (kbc) p8cVar2;
                                    arrayList5 = arrayList6;
                                    if (kbcVar.random_id == j4) {
                                        i5 = kbcVar.id;
                                    }
                                } else {
                                    arrayList5 = arrayList6;
                                    if (p8cVar2 instanceof wbc) {
                                        TLRPC.Message message = ((wbc) p8cVar2).message;
                                        if (i6 == 0 && message != null && (message.action instanceof TLRPC.TL_messageActionTopicCreate) && hh7.E0(message) == j5) {
                                            i6 = message.id;
                                        }
                                    }
                                }
                                arrayList6 = arrayList5;
                            }
                            if (i5 == 0) {
                                i5 = i6;
                            }
                            qs0Var.getMessagesController().f4(updates, false);
                            if (i5 == 0) {
                                qs0Var.g(-1, j5);
                                return;
                            }
                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                            TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                            String str3 = str2;
                            tL_messageActionTopicCreate.title = str3;
                            tL_messageService.action = tL_messageActionTopicCreate;
                            tL_messageService.peer_id = qs0Var.getMessagesController().C1(j5);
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
                            tL_forumTopic.from_id = qs0Var.getMessagesController().C1(qs0Var.getUserConfig().n);
                            tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                            tL_forumTopic.icon_color = 0;
                            tL_forumTopic.title_missing = true;
                            qs0Var.getMessagesController().m4.r(j5, tL_forumTopic, true);
                            qs0Var.g(i5, j5);
                            qs0Var.getNotificationCenter().k(q28.S5, new os0(j5, i5));
                        }
                    });
                    return false;
                }
                j2 = ((p9d) tLMethod).random_id;
            }
            inputPeer3 = inputPeer;
            j = 0;
            if (!((!z ? ((TLRPC.TL_messages_sendMessage) tLMethod).reply_to : tLMethod instanceof TLRPC.TL_messages_sendMedia ? ((TLRPC.TL_messages_sendMedia) tLMethod).reply_to : tLMethod instanceof q0d ? ((q0d) tLMethod).reply_to : tLMethod instanceof p9d ? ((p9d) tLMethod).reply_to : tLMethod instanceof w3d ? ((w3d) tLMethod).reply_to : tLMethod instanceof q9d ? ((q9d) tLMethod).reply_to : null) instanceof TLRPC.TL_inputReplyToMessage)) {
            }
        }
        inputPeer = inputPeer2;
        final long m3 = cm3.m(inputPeer);
        return inputPeer != null ? true : true;
    }

    public final boolean c(int i, long j) {
        LongSparseArray B = this.a.B(j, i);
        if (B != null && B.size() > 0) {
            int size = B.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((ls0) B.valueAt(i2)).e) {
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
        ls0 ls0Var = (ls0) this.a.S(j, j3, j2);
        if (ls0Var == null) {
            return;
        }
        getNotificationCenter().k(q28.U5, new ms0(j, ls0Var.b, j3));
    }

    public final void g(int i, long j) {
        LongSparseArray longSparseArray = this.d;
        List list = (List) longSparseArray.get(j);
        if (list != null) {
            longSparseArray.remove(j);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((fs7) it.next()).a(i);
            }
        }
    }

    public final void h(int i, long j) {
        long j2;
        h3a h3aVar;
        long j3 = i;
        h3a h3aVar2 = this.a;
        long j4 = j;
        LongSparseArray B = h3aVar2.B(j4, j3);
        if (B != null) {
            int size = B.size();
            int i2 = 0;
            while (i2 < size) {
                ls0 ls0Var = (ls0) B.valueAt(i2);
                if (ls0Var.e) {
                    long j5 = j3;
                    getNotificationCenter().k(q28.U5, new ms0(j4, ls0Var.b, j5));
                    h3aVar = h3aVar2;
                    h3aVar.S(j, j5, ls0Var.a);
                    j2 = j5;
                    i2--;
                    size--;
                } else {
                    j2 = j3;
                    h3aVar = h3aVar2;
                }
                i2++;
                j4 = j;
                h3aVar2 = h3aVar;
                j3 = j2;
            }
        }
    }

    public final void i(long j, long j2, boolean z) {
        this.e.edit().putBoolean(j + "_" + j2, z).apply();
    }
}
