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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class h71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ h71(hw6 hw6Var, ArrayList arrayList, long j, boolean z) {
        this.a = (byte) 3;
        this.d = hw6Var;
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
                ((x71) this.d).q0(this.c, this.b, (n71) this.e);
                return;
            case 1:
                d75 d75Var = (d75) this.d;
                long j = this.b;
                boolean z = this.c;
                wl3 wl3Var = (wl3) this.e;
                d75Var.getClass();
                ArrayList arrayList = new ArrayList();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                try {
                    try {
                        d75Var.f = null;
                    } catch (Exception e) {
                        d75Var.m(e);
                        r1 = e instanceof b75 ? e.getMessage() : "STORAGE_BROKEN";
                        Iterator it = linkedHashMap.values().iterator();
                        while (it.hasNext()) {
                            ((m65) it.next()).close();
                        }
                    }
                    try {
                        synchronized (d75.g) {
                            try {
                                d75Var.c(j);
                                c75 s = d75Var.s();
                                if (s.b != z || ((LinkedHashMap) s.e).isEmpty()) {
                                    if (z && !d75.i(d75Var.a)) {
                                        throw new b75("AUTH_UNAVAILABLE");
                                    }
                                    if (!((LinkedHashMap) s.e).isEmpty()) {
                                        d75Var.b(j, false);
                                        for (String str : ((LinkedHashMap) s.e).keySet()) {
                                            linkedHashMap.put(str, d75Var.h(s, str, j));
                                        }
                                    }
                                    s.b = z;
                                    ((LinkedHashMap) s.e).clear();
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        ((LinkedHashMap) s.e).put((String) entry.getKey(), d75Var.j(s, (String) entry.getKey(), (m65) entry.getValue(), arrayList, j));
                                    }
                                    s.c = false;
                                    synchronized (d75.g) {
                                        d75Var.c(j);
                                        d75Var.w(s, linkedHashMap);
                                        d75Var.d(s);
                                    }
                                }
                                Iterator it2 = linkedHashMap.values().iterator();
                                while (it2.hasNext()) {
                                    ((m65) it2.next()).close();
                                }
                                d75Var.e(arrayList);
                                ol.d3(new fe7((Object) d75Var, (Object) wl3Var, j, (Object) r1, (byte) 9));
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
                        ((m65) it3.next()).close();
                    }
                    d75Var.e(arrayList);
                    throw th3;
                }
                break;
            case 2:
                sc6 sc6Var = (sc6) this.d;
                long j2 = this.b;
                String str2 = (String) this.e;
                boolean z2 = this.c;
                if (sc6Var.x.d) {
                    ib5 ib5Var = sc6Var.x.a;
                    int i = sc6Var.a;
                    ed5 ed5Var = ib5Var.a;
                    if (i == 0) {
                        TLRPC.Peer peer = ed5Var.q2;
                        if (peer != null) {
                            ed5Var.g3.a(ed5Var.j1.a, t87.B1(peer), j2, str2, z2);
                            return;
                        }
                        return;
                    }
                    le2 le2Var = ed5Var.P2;
                    r1 = le2Var != null ? (TLRPC.GroupCallParticipant) le2Var.p.get(i) : null;
                    if (r1 != null) {
                        ed5Var.g3.a(ed5Var.j1.a, t87.B1(r1.peer), j2, str2, z2);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                hw6 hw6Var = (hw6) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                long j3 = this.b;
                boolean z3 = this.c;
                if (arrayList2 != null && j3 != 0) {
                    hw6Var.q0[z3 ? 1 : 0] = j3;
                }
                hw6Var.x0[z3 ? 1 : 0] = false;
                hw6Var.N0(z3, false);
                return;
            case 4:
                hw6 hw6Var2 = (hw6) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.c;
                long j4 = this.b;
                if (tLObject instanceof TLRPC.TL_messages_featuredStickers) {
                    TLRPC.TL_messages_featuredStickers tL_messages_featuredStickers = (TLRPC.TL_messages_featuredStickers) tLObject;
                    hw6Var2.v1(z4, tL_messages_featuredStickers.sets, tL_messages_featuredStickers.unread, tL_messages_featuredStickers.premium, false, (int) (System.currentTimeMillis() / 1000), tL_messages_featuredStickers.hash);
                    return;
                } else {
                    if (!(tLObject instanceof TLRPC.TL_messages_featuredStickersNotModified)) {
                        hw6Var2.v1(z4, null, null, false, false, (int) (System.currentTimeMillis() / 1000), j4);
                        return;
                    }
                    int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    ol.d3(new wt6(hw6Var2, z4, currentTimeMillis, b));
                    hw6Var2.K1(z4, null, null, currentTimeMillis, j4, false);
                    return;
                }
            case 5:
                zg7 zg7Var = (zg7) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z5 = this.c;
                long j5 = this.b;
                if (tLObject2 instanceof TLRPC.messages_Chats) {
                    ArrayList<TLRPC.Chat> arrayList3 = ((TLRPC.messages_Chats) tLObject2).chats;
                    zg7Var.b4(arrayList3, false);
                    bg7 bg7Var = new bg7();
                    bg7Var.a = z5;
                    bg7Var.b.addAll(arrayList3);
                    if (tLObject2 instanceof TLRPC.TL_messages_chatsSlice) {
                        bg7Var.c = Math.max(0, ((TLRPC.TL_messages_chatsSlice) tLObject2).count - arrayList3.size());
                    } else if (!zg7Var.getUserConfig().p()) {
                        boolean z6 = d21.a;
                    }
                    zg7Var.O4.put(Long.valueOf(j5), bg7Var);
                    zg7Var.getNotificationCenter().k(203, Long.valueOf(j5));
                    return;
                }
                if (tLObject2 instanceof TLRPC.Users) {
                    ArrayList<TLRPC.User> arrayList4 = ((TLRPC.Users) tLObject2).users;
                    zg7Var.i4(arrayList4, false);
                    bg7 bg7Var2 = new bg7();
                    bg7Var2.a = z5;
                    bg7Var2.b.addAll(arrayList4);
                    if (tLObject2 instanceof TLRPC.TL_usersSlice) {
                        bg7Var2.c = Math.max(0, ((TLRPC.TL_usersSlice) tLObject2).count - arrayList4.size());
                    } else if (!zg7Var.getUserConfig().p()) {
                        boolean z7 = d21.a;
                    }
                    zg7Var.O4.put(Long.valueOf(j5), bg7Var2);
                    zg7Var.getNotificationCenter().k(203, Long.valueOf(j5));
                    return;
                }
                return;
            case 6:
                zg7 zg7Var2 = (zg7) this.d;
                long j6 = this.b;
                am6 am6Var = (am6) this.e;
                boolean z8 = this.c;
                zg7Var2.q1.k(j6, am6Var);
                if (z8) {
                    zg7Var2.r1.delete(j6);
                    zg7Var2.a3(j6, false);
                    zg7Var2.getNotificationCenter().k(es7.u1, Long.valueOf(j6));
                    return;
                }
                return;
            case 7:
                zg7 zg7Var3 = (zg7) this.d;
                boolean z9 = this.c;
                long j7 = this.b;
                ArrayList arrayList5 = (ArrayList) this.e;
                if (z9) {
                    zg7Var3.getNotificationCenter().k(2, 64);
                }
                zg7Var3.y5(0, j7, arrayList5);
                zg7Var3.getNotificationCenter().k(3, new Object[0]);
                return;
            case 8:
                ((pj7) this.d).getMessagesController().K4(null, (rtb) this.e, this.c, this.b);
                return;
            case 9:
                ProfileActivity profileActivity = (ProfileActivity) this.d;
                long j8 = this.b;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z10 = this.c;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.getMessagesController().O1().r0(j8, arrayList6, z10, null);
                return;
            default:
                ((VideoPlayerHolderBase) this.d).lambda$seekTo$12(this.b, this.c, (Runnable) this.e);
                return;
        }
    }

    public /* synthetic */ h71(og0 og0Var, Object obj, boolean z, long j, byte b) {
        this.a = b;
        this.d = og0Var;
        this.e = obj;
        this.c = z;
        this.b = j;
    }

    public /* synthetic */ h71(byte b, long j, as7 as7Var, Object obj, boolean z) {
        this.a = b;
        this.d = as7Var;
        this.c = z;
        this.b = j;
        this.e = obj;
    }

    public /* synthetic */ h71(Object obj, long j, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.e = obj2;
        this.c = z;
    }

    public /* synthetic */ h71(Object obj, long j, boolean z, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
        this.e = obj2;
    }
}
