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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m81 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ m81(l47 l47Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = l47Var;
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
                ((c91) this.d).x0(this.c, this.b, (s81) this.e);
                return;
            case 1:
                ge5 ge5Var = (ge5) this.d;
                long j = this.b;
                boolean z = this.c;
                gp3 gp3Var = (gp3) this.e;
                ge5Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        ge5Var.f = null;
                    } catch (Exception e) {
                        ge5Var.m(e);
                        r1 = e instanceof ee5 ? e.getMessage() : "STORAGE_BROKEN";
                        Iterator it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                            ((pd5) it.next()).close();
                        }
                    }
                    try {
                        synchronized (ge5.g) {
                            try {
                                ge5Var.c(j);
                                fe5 s = ge5Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !ge5.i(ge5Var.a)) {
                                        throw new ee5("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        ge5Var.b(j, false);
                                        for (String str : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str, ge5Var.h(s, str, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), ge5Var.j(s, (String) entry.getKey(), (pd5) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (ge5.g) {
                                        ge5Var.c(j);
                                        ge5Var.w(s, linkedHashMap);
                                        ge5Var.d(s);
                                    }
                                }
                                Iterator it2 = linkedHashMap.values().iterator();
                                while (it2.hasNext()) {
                                    ((pd5) it2.next()).close();
                                }
                                ge5Var.e(arrayList);
                                cm.f3(new jm7((Object) ge5Var, (Object) gp3Var, j, (Object) r1, (byte) 9));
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
                        ((pd5) it3.next()).close();
                    }
                    ge5Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                qk6 qk6Var = (qk6) this.d;
                long j2 = this.b;
                String str2 = (String) this.e;
                boolean z2 = this.c;
                if (qk6Var.x.d) {
                    vi5 vi5Var = qk6Var.x.a;
                    int i = qk6Var.a;
                    rk5 rk5Var = vi5Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = rk5Var.t2;
                        if (peer != null) {
                            rk5Var.j3.a(rk5Var.m1.a, ug7.C1(peer), j2, str2, z2);
                            return;
                        }
                        return;
                    }
                    bg2 bg2Var = rk5Var.S2;
                    r1 = bg2Var != null ? (TLRPC.GroupCallParticipant) bg2Var.p.get(i) : null;
                    if (r1 != null) {
                        rk5Var.j3.a(rk5Var.m1.a, ug7.C1(r1.peer), j2, str2, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                l47 l47Var = (l47) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    l47Var.t0[z3 ? 1 : 0] = j3;
                }
                l47Var.A0[z3 ? 1 : 0] = false;
                l47Var.N0(z3, false);
                return;
            case 4:
                l47 l47Var2 = (l47) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    l47Var2.v1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else {
                    if (!(tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified)) {
                        l47Var2.v1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                        return;
                    }
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    cm.f3(new a27(l47Var2, z4, currentTimeMillis, b));
                    l47Var2.K1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                }
            case 5:
                ep7 ep7Var = (ep7) this.d;
                long j5 = this.b;
                cu6 cu6Var = (cu6) this.e;
                boolean z5 = this.c;
                ep7Var.v1.k(j5, cu6Var);
                if (z5) {
                    ep7Var.w1.delete(j5);
                    ep7Var.b3(j5, false);
                    ep7Var.getNotificationCenter().k(v18.w1, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                ep7 ep7Var2 = (ep7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z6 = this.c;
                long j6 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    ep7Var2.d4(arrayList3, false);
                    fo7 fo7Var = new fo7();
                    fo7Var.a = z6;
                    fo7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        fo7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!ep7Var2.getUserConfig().p()) {
                        boolean z7 = g31.a;
                    }
                    ep7Var2.V4.put(Long.valueOf(j6), fo7Var);
                    ep7Var2.getNotificationCenter().k(v18.i3, Long.valueOf(j6));
                    return;
                }
                if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    ep7Var2.k4(arrayList4, false);
                    fo7 fo7Var2 = new fo7();
                    fo7Var2.a = z6;
                    fo7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        fo7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!ep7Var2.getUserConfig().p()) {
                        boolean z8 = g31.a;
                    }
                    ep7Var2.V4.put(Long.valueOf(j6), fo7Var2);
                    ep7Var2.getNotificationCenter().k(v18.i3, Long.valueOf(j6));
                    return;
                }
                return;
            case 7:
                ep7 ep7Var3 = (ep7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    ep7Var3.getNotificationCenter().k(2, 64);
                }
                ep7Var3.A5(0, j7, arrayList5);
                ep7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((sr7) this.d).getMessagesController().M4(null, (e6c) this.e, this.c, this.b);
                return;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) this.d;
                long j8 = this.b;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z10 = this.c;
                RectF rectF = ProfileActivity.v7;
                profileActivity.getMessagesController().O1().r0(j8, arrayList6, z10, null);
                return;
            default:
                ((VideoPlayerHolderBase) this.d).lambda$seekTo$12(this.b, this.c, (Runnable) this.e);
                return;
        }
    }

    public /* synthetic */ m81(kh0 kh0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = kh0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public /* synthetic */ m81(byte b, long j, r18 r18Var, Object obj, boolean z) {
        this.a = b;
        this.d = r18Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public /* synthetic */ m81(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public /* synthetic */ m81(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
