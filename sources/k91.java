// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class k91 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ k91(i57 i57Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = i57Var;
        this.e = arrayList;
        this.b = j;
        this.c = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.String] */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ((ba1) this.d).y0(this.c, this.b, (q91) this.e);
                return;
            case 1:
                lf5 lf5Var = (lf5) this.d;
                long j = this.b;
                boolean z = this.c;
                jq3 jq3Var = (jq3) this.e;
                lf5Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        lf5Var.f = null;
                    } catch (Exception e) {
                        lf5Var.m(e);
                        r1 = e instanceof jf5 ? e.getMessage() : "STORAGE_BROKEN";
                        Iterator it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                            ((ue5) it.next()).close();
                        }
                    }
                    try {
                        synchronized (lf5.g) {
                            try {
                                lf5Var.c(j);
                                kf5 s = lf5Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !lf5.i(lf5Var.a)) {
                                        throw new jf5("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        lf5Var.b(j, false);
                                        for (String str : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str, lf5Var.h(s, str, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), lf5Var.j(s, (String) entry.getKey(), (ue5) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (lf5.g) {
                                        lf5Var.c(j);
                                        lf5Var.w(s, linkedHashMap);
                                        lf5Var.d(s);
                                    }
                                }
                                Iterator it2 = linkedHashMap.values().iterator();
                                while (it2.hasNext()) {
                                    ((ue5) it2.next()).close();
                                }
                                lf5Var.e(arrayList);
                                cn.g3(new bn7((Object) lf5Var, (Object) jq3Var, j, (Object) r1, (byte) 9));
                                return;
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    Iterator it3 = linkedHashMap.values().iterator();
                    while (it3.hasNext()) {
                        ((ue5) it3.next()).close();
                    }
                    lf5Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                xl6 xl6Var = (xl6) this.d;
                long j2 = this.b;
                String str2 = (String) this.e;
                boolean z2 = this.c;
                if (xl6Var.x.d) {
                    yj5 yj5Var = xl6Var.x.a;
                    int i = xl6Var.a;
                    ul5 ul5Var = yj5Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = ul5Var.t2;
                        if (peer != null) {
                            ul5Var.j3.a(ul5Var.m1.a, qh7.F1(peer), j2, str2, z2);
                            return;
                        }
                        return;
                    }
                    dh2 dh2Var = ul5Var.S2;
                    r1 = dh2Var != null ? (TLRPC.GroupCallParticipant) dh2Var.p.get(i) : null;
                    if (r1 != null) {
                        ul5Var.j3.a(ul5Var.m1.a, qh7.F1(r1.peer), j2, str2, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                i57 i57Var = (i57) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    i57Var.t0[z3 ? 1 : 0] = j3;
                }
                i57Var.A0[z3 ? 1 : 0] = false;
                i57Var.O0(z3, false);
                return;
            case 4:
                i57 i57Var2 = (i57) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    i57Var2.w1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else {
                    if (!(tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified)) {
                        i57Var2.w1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                        return;
                    }
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    cn.g3(new w27(i57Var2, z4, currentTimeMillis, b));
                    i57Var2.L1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                }
            case 5:
                cq7 cq7Var = (cq7) this.d;
                long j5 = this.b;
                jv6 jv6Var = (jv6) this.e;
                boolean z5 = this.c;
                cq7Var.v1.k(j5, jv6Var);
                if (z5) {
                    cq7Var.w1.delete(j5);
                    cq7Var.f3(j5, false);
                    cq7Var.getNotificationCenter().k(v28.w1, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                cq7 cq7Var2 = (cq7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z6 = this.c;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    cq7Var2.i4(arrayList3, false);
                    dp7 dp7Var = new dp7();
                    dp7Var.a = z6;
                    dp7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        dp7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!cq7Var2.getUserConfig().p()) {
                        boolean z7 = e41.a;
                    }
                    cq7Var2.W4.put(Long.valueOf(j6), dp7Var);
                    cq7Var2.getNotificationCenter().k(v28.l3, Long.valueOf(j6));
                    return;
                }
                if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    cq7Var2.p4(arrayList4, false);
                    dp7 dp7Var2 = new dp7();
                    dp7Var2.a = z6;
                    dp7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        dp7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!cq7Var2.getUserConfig().p()) {
                        boolean z8 = e41.a;
                    }
                    cq7Var2.W4.put(Long.valueOf(j6), dp7Var2);
                    cq7Var2.getNotificationCenter().k(v28.l3, Long.valueOf(j6));
                    return;
                }
                return;
            case 7:
                cq7 cq7Var3 = (cq7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    cq7Var3.getNotificationCenter().k(2, 64);
                }
                cq7Var3.F5(0, j7, arrayList5);
                cq7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((qs7) this.d).getMessagesController().R4(null, (y6c) this.e, this.c, this.b);
                return;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) this.d;
                long j8 = this.b;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z10 = this.c;
                RectF rectF = ProfileActivity.o7;
                profileActivity.getMessagesController().S1().r0(j8, arrayList6, z10, null);
                return;
            default:
                ((VideoPlayerHolderBase) this.d).lambda$seekTo$12(this.b, this.c, (Runnable) this.e);
                return;
        }
    }

    public /* synthetic */ k91(li0 li0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = li0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public /* synthetic */ k91(byte b, long j, r28 r28Var, Object obj, boolean z) {
        this.a = b;
        this.d = r28Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public /* synthetic */ k91(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public /* synthetic */ k91(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
