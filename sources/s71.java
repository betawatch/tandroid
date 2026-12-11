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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class s71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ s71(rx6 rx6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = rx6Var;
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
                ((i81) this.d).r0(this.c, this.b, (y71) this.e);
                return;
            case 1:
                w85 w85Var = (w85) this.d;
                long j = this.b;
                boolean z = this.c;
                fm3 fm3Var = (fm3) this.e;
                w85Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        w85Var.f = null;
                    } catch (Exception e) {
                        w85Var.m(e);
                        r1 = e instanceof u85 ? e.getMessage() : "STORAGE_BROKEN";
                        Iterator it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                            ((g85) it.next()).close();
                        }
                    }
                    try {
                        synchronized (w85.g) {
                            try {
                                w85Var.c(j);
                                v85 s = w85Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !w85.i(w85Var.a)) {
                                        throw new u85("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        w85Var.b(j, false);
                                        for (String str : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str, w85Var.h(s, str, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), w85Var.j(s, (String) entry.getKey(), (g85) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (w85.g) {
                                        w85Var.c(j);
                                        w85Var.w(s, linkedHashMap);
                                        w85Var.d(s);
                                    }
                                }
                                Iterator it2 = linkedHashMap.values().iterator();
                                while (it2.hasNext()) {
                                    ((g85) it2.next()).close();
                                }
                                w85Var.e(arrayList);
                                am.f3(new rf7((Object) w85Var, (Object) fm3Var, j, (Object) r1, (byte) 9));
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
                        ((g85) it3.next()).close();
                    }
                    w85Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                le6 le6Var = (le6) this.d;
                long j2 = this.b;
                String str2 = (String) this.e;
                boolean z2 = this.c;
                if (le6Var.x.d) {
                    cd5 cd5Var = le6Var.x.a;
                    int i = le6Var.a;
                    xe5 xe5Var = cd5Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = xe5Var.q2;
                        if (peer != null) {
                            xe5Var.g3.a(xe5Var.j1.a, ca7.C1(peer), j2, str2, z2);
                            return;
                        }
                        return;
                    }
                    te2 te2Var = xe5Var.P2;
                    r1 = te2Var != null ? (TLRPC.GroupCallParticipant) te2Var.p.get(i) : null;
                    if (r1 != null) {
                        xe5Var.g3.a(xe5Var.j1.a, ca7.C1(r1.peer), j2, str2, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                rx6 rx6Var = (rx6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    rx6Var.q0[z3 ? 1 : 0] = j3;
                }
                rx6Var.x0[z3 ? 1 : 0] = false;
                rx6Var.N0(z3, false);
                return;
            case 4:
                rx6 rx6Var2 = (rx6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    rx6Var2.v1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else {
                    if (!(tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified)) {
                        rx6Var2.v1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                        return;
                    }
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    am.f3(new gv6(rx6Var2, z4, currentTimeMillis, b));
                    rx6Var2.K1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                }
            case 5:
                li7 li7Var = (li7) this.d;
                long j5 = this.b;
                vn6 vn6Var = (vn6) this.e;
                boolean z5 = this.c;
                li7Var.s1.k(j5, vn6Var);
                if (z5) {
                    li7Var.t1.delete(j5);
                    li7Var.b3(j5, false);
                    li7Var.getNotificationCenter().k(ru7.w1, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                li7 li7Var2 = (li7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z6 = this.c;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    li7Var2.d4(arrayList3, false);
                    lh7 lh7Var = new lh7();
                    lh7Var.a = z6;
                    lh7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        lh7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!li7Var2.getUserConfig().p()) {
                        boolean z7 = o21.a;
                    }
                    li7Var2.S4.put(Long.valueOf(j6), lh7Var);
                    li7Var2.getNotificationCenter().k(ru7.i3, Long.valueOf(j6));
                    return;
                }
                if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    li7Var2.k4(arrayList4, false);
                    lh7 lh7Var2 = new lh7();
                    lh7Var2.a = z6;
                    lh7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        lh7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!li7Var2.getUserConfig().p()) {
                        boolean z8 = o21.a;
                    }
                    li7Var2.S4.put(Long.valueOf(j6), lh7Var2);
                    li7Var2.getNotificationCenter().k(ru7.i3, Long.valueOf(j6));
                    return;
                }
                return;
            case 7:
                li7 li7Var3 = (li7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    li7Var3.getNotificationCenter().k(2, 64);
                }
                li7Var3.A5(0, j7, arrayList5);
                li7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((zk7) this.d).getMessagesController().M4(null, (dwb) this.e, this.c, this.b);
                return;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) this.d;
                long j8 = this.b;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z10 = this.c;
                RectF rectF = ProfileActivity.s7;
                profileActivity.getMessagesController().O1().r0(j8, arrayList6, z10, null);
                return;
            default:
                ((VideoPlayerHolderBase) this.d).lambda$seekTo$12(this.b, this.c, (Runnable) this.e);
                return;
        }
    }

    public /* synthetic */ s71(zg0 zg0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = zg0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public /* synthetic */ s71(byte b, long j, nu7 nu7Var, Object obj, boolean z) {
        this.a = b;
        this.d = nu7Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public /* synthetic */ s71(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public /* synthetic */ s71(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
