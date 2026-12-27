// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class oda {
    public nda a;
    public ArrayList k;
    public ArrayList l;
    public String n;
    public final boolean o;
    public ArrayList q;
    public HashMap r;
    public final ArrayList b = new ArrayList();
    public String c = null;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final fv6 f = new fv6();
    public final ArrayList g = new ArrayList();
    public final fv6 h = new fv6();
    public final fv6 i = new fv6();
    public final ArrayList j = new ArrayList();
    public final int m = mfe.w0;
    public boolean p = true;
    public boolean s = false;

    public oda(boolean z) {
        this.o = z;
    }

    public final void a(CharSequence charSequence) {
        if (charSequence != null) {
            Matcher matcher = Pattern.compile("(^|\\s)#[^0-9][\\w@.]+").matcher(charSequence);
            boolean z = false;
            while (matcher.find()) {
                int start = matcher.start();
                int end = matcher.end();
                if (charSequence.charAt(start) != '@' && charSequence.charAt(start) != '#') {
                    start++;
                }
                String charSequence2 = charSequence.subSequence(start, end).toString();
                if (this.r == null) {
                    this.r = new HashMap();
                    this.q = new ArrayList();
                }
                mda mdaVar = (mda) this.r.get(charSequence2);
                if (mdaVar == null) {
                    mdaVar = new mda();
                    mdaVar.a = charSequence2;
                    this.r.put(charSequence2, mdaVar);
                } else {
                    this.q.remove(mdaVar);
                }
                mdaVar.b = (int) (System.currentTimeMillis() / 1000);
                this.q.add(0, mdaVar);
                z = true;
            }
            if (z) {
                at7.b0(this.m).a.b(new wy9(this, this.q, (byte) 22));
            }
        }
    }

    public final void b() {
        this.e.clear();
        this.f.b();
        this.d.clear();
    }

    public final void c() {
        this.q = new ArrayList();
        this.r = new HashMap();
        at7.b0(this.m).a.b(new lda(this, (byte) 1));
    }

    public boolean d(TLObject tLObject) {
        return true;
    }

    public final boolean e() {
        return this.b.size() > 0;
    }

    public final void f(ArrayList arrayList, ArrayList arrayList2) {
        int size;
        TLRPC.Chat chat;
        this.k = arrayList;
        this.l = arrayList2;
        fv6 fv6Var = this.f;
        if (fv6Var.m() != 0) {
            int i = 0;
            if (arrayList != null) {
                size = arrayList.size();
            } else if (arrayList2 == null) {
                return;
            } else {
                size = 0;
            }
            int size2 = (arrayList2 == null ? 0 : arrayList2.size()) + size;
            while (i < size2) {
                Object obj = i < size ? arrayList.get(i) : arrayList2.get(i - size);
                if (obj instanceof xr3) {
                    obj = ((xr3) obj).a;
                }
                if (obj instanceof qwa) {
                    obj = ((qwa) obj).b;
                }
                boolean z = obj instanceof TLRPC.User;
                ArrayList arrayList3 = this.d;
                ArrayList arrayList4 = this.e;
                if (z) {
                    TLRPC.User user = (TLRPC.User) obj;
                    TLRPC.User user2 = (TLRPC.User) fv6Var.f(user.id);
                    if (user2 != null) {
                        arrayList4.remove(user2);
                        arrayList3.remove(user2);
                        fv6Var.l(user2.id);
                    }
                    long j = user.id;
                    fv6 fv6Var2 = this.h;
                    TLObject tLObject = (TLObject) fv6Var2.f(j);
                    if (tLObject != null) {
                        this.g.remove(tLObject);
                        fv6Var2.l(user.id);
                    }
                    long j2 = user.id;
                    fv6 fv6Var3 = this.i;
                    Object f = fv6Var3.f(j2);
                    if (f != null) {
                        this.j.remove(f);
                        fv6Var3.l(user.id);
                    }
                } else if ((obj instanceof TLRPC.Chat) && (chat = (TLRPC.Chat) fv6Var.f(-((TLRPC.Chat) obj).id)) != null) {
                    arrayList4.remove(chat);
                    arrayList3.remove(chat);
                    fv6Var.l(-chat.id);
                }
                i++;
            }
        }
    }

    public final void g(String str, boolean z, boolean z2, boolean z3, boolean z4, long j, boolean z5, int i, int i2) {
        h(str, z, z2, z3, z4, false, j, z5, i, i2, 0L, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0198 A[LOOP:2: B:56:0x0192->B:58:0x0198, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(final String str, boolean z, final boolean z2, final boolean z3, boolean z4, final boolean z5, long j, boolean z6, int i, final int i2, final long j2, final Runnable runnable) {
        int i3;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        int i4;
        int size;
        int i5;
        boolean z11;
        String str2;
        TLRPC.ChannelParticipantsFilter tL_channelParticipantsSearch;
        ArrayList arrayList = this.b;
        int size2 = arrayList.size();
        int i6 = 0;
        while (true) {
            i3 = this.m;
            if (i6 >= size2) {
                break;
            }
            Object obj = arrayList.get(i6);
            i6++;
            ConnectionsManager.getInstance(i3).cancelRequest(((Integer) obj).intValue(), true);
        }
        arrayList.clear();
        ArrayList arrayList2 = this.d;
        fv6 fv6Var = this.f;
        ArrayList arrayList3 = this.e;
        fv6 fv6Var2 = this.h;
        ArrayList arrayList4 = this.g;
        fv6 fv6Var3 = this.i;
        ArrayList arrayList5 = this.j;
        if (str == null) {
            arrayList4.clear();
            fv6Var2.b();
            arrayList3.clear();
            fv6Var.b();
            arrayList2.clear();
            arrayList5.clear();
            fv6Var3.b();
            this.a.k(i2);
            return;
        }
        ArrayList arrayList6 = new ArrayList();
        if (str.length() > 0) {
            if (j != 0) {
                wyc wycVar = new wyc();
                if (i == 1) {
                    tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsAdmins();
                    wycVar.filter = tL_channelParticipantsSearch;
                } else if (i == 3) {
                    tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsBanned();
                    wycVar.filter = tL_channelParticipantsSearch;
                } else if (i == 0) {
                    tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsKicked();
                    wycVar.filter = tL_channelParticipantsSearch;
                } else {
                    tL_channelParticipantsSearch = new TLRPC.TL_channelParticipantsSearch();
                    wycVar.filter = tL_channelParticipantsSearch;
                }
                tL_channelParticipantsSearch.q = str;
                wycVar.limit = 50;
                wycVar.offset = 0;
                wycVar.channel = kq7.w1(i3).j1(j);
                z8 = z4;
                arrayList6.add(new Pair(wycVar, new wl1((Object) this, (Object) str, z8, (byte) 14)));
            } else {
                z8 = z4;
                this.n = str.toLowerCase();
            }
            z7 = true;
            z9 = false;
        } else {
            z7 = true;
            z8 = z4;
            arrayList4.clear();
            fv6Var2.b();
            z9 = true;
        }
        if (z) {
            if (str.length() <= 0) {
                arrayList3.clear();
                fv6Var.b();
                arrayList2.clear();
                z10 = false;
                if (!z5 && z6 && str.startsWith("+") && str.length() > 3) {
                    arrayList5.clear();
                    fv6Var3.b();
                    String i7 = wn8.i(str, false);
                    ArrayList arrayList7 = b03.r(i3).i0;
                    size = arrayList7.size();
                    z11 = false;
                    for (i5 = 0; i5 < size; i5++) {
                        TLRPC.User b2 = kq7.w1(i3).b2(Long.valueOf(((TLRPC.TL_contact) arrayList7.get(i5)).user_id));
                        if (b2 != null && (str2 = b2.phone) != null && str2.startsWith(i7)) {
                            if (!z11) {
                                z11 = b2.phone.length() == i7.length() ? z7 : false;
                            }
                            arrayList5.add(b2);
                            fv6Var3.k(b2.id, b2);
                        }
                    }
                    if (!z11) {
                        arrayList5.add("section");
                        arrayList5.add(i7);
                    }
                    z10 = false;
                }
                AtomicInteger atomicInteger = new AtomicInteger(0);
                ArrayList arrayList8 = new ArrayList();
                i4 = 0;
                while (i4 < arrayList6.size()) {
                    TLMethod<?> tLMethod = (TLMethod) ((Pair) arrayList6.get(i4)).first;
                    arrayList8.add(null);
                    final AtomicInteger atomicInteger2 = new AtomicInteger();
                    final AtomicInteger atomicInteger3 = atomicInteger;
                    final ArrayList arrayList9 = arrayList8;
                    final int i8 = i4;
                    final ArrayList arrayList10 = arrayList6;
                    atomicInteger2.set(ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new RequestDelegate() { // from class: jda
                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                            final oda odaVar = oda.this;
                            final ArrayList arrayList11 = arrayList9;
                            final int i9 = i8;
                            final AtomicInteger atomicInteger4 = atomicInteger2;
                            final AtomicInteger atomicInteger5 = atomicInteger3;
                            final ArrayList arrayList12 = arrayList10;
                            final int i10 = i2;
                            final Runnable runnable2 = runnable;
                            an.h3(new Runnable() { // from class: kda
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Pair pair = new Pair(tLObject, tL_error);
                                    ArrayList arrayList13 = arrayList11;
                                    arrayList13.set(i9, pair);
                                    Integer valueOf = Integer.valueOf(atomicInteger4.get());
                                    oda odaVar2 = oda.this;
                                    ArrayList arrayList14 = odaVar2.b;
                                    if (arrayList14.contains(valueOf)) {
                                        arrayList14.remove(valueOf);
                                        int incrementAndGet = atomicInteger5.incrementAndGet();
                                        ArrayList arrayList15 = arrayList12;
                                        if (incrementAndGet == arrayList15.size()) {
                                            for (int i11 = 0; i11 < arrayList15.size(); i11++) {
                                                RequestDelegate requestDelegate = (RequestDelegate) ((Pair) arrayList15.get(i11)).second;
                                                Pair pair2 = (Pair) arrayList13.get(i11);
                                                if (pair2 != null) {
                                                    requestDelegate.run((TLObject) pair2.first, (TLRPC.TL_error) pair2.second);
                                                }
                                            }
                                            odaVar2.i();
                                            ArrayList arrayList16 = odaVar2.k;
                                            if (arrayList16 != null) {
                                                odaVar2.f(arrayList16, odaVar2.l);
                                            }
                                            ArrayList arrayList17 = odaVar2.d;
                                            ArrayList arrayList18 = odaVar2.e;
                                            fv6 fv6Var4 = odaVar2.f;
                                            nda ndaVar = odaVar2.a;
                                            if (ndaVar != null) {
                                                fv6 H = ndaVar.H();
                                                if (H != null) {
                                                    int m = H.m();
                                                    for (int i12 = 0; i12 < m; i12++) {
                                                        TLRPC.User user = (TLRPC.User) fv6Var4.f(H.j(i12));
                                                        if (user != null) {
                                                            arrayList18.remove(user);
                                                            arrayList17.remove(user);
                                                            fv6Var4.l(user.id);
                                                        }
                                                    }
                                                }
                                                fv6 F = odaVar2.a.F();
                                                if (F != null) {
                                                    int m2 = F.m();
                                                    for (int i13 = 0; i13 < m2; i13++) {
                                                        TLRPC.User user2 = (TLRPC.User) fv6Var4.f(F.j(i13));
                                                        if (user2 != null) {
                                                            arrayList18.remove(user2);
                                                            arrayList17.remove(user2);
                                                            fv6Var4.l(user2.id);
                                                        }
                                                    }
                                                }
                                            }
                                            odaVar2.a.k(i10);
                                            Runnable runnable3 = runnable2;
                                            if (runnable3 != null) {
                                                runnable3.run();
                                            }
                                        }
                                    }
                                }
                            });
                        }
                    }));
                    arrayList.add(Integer.valueOf(atomicInteger2.get()));
                    i4 = i8 + 1;
                    arrayList6 = arrayList10;
                    atomicInteger = atomicInteger3;
                    arrayList8 = arrayList9;
                }
                if (z10) {
                    return;
                }
                this.a.k(i2);
                return;
            }
            o1d o1dVar = new o1d();
            o1dVar.q = str;
            o1dVar.limit = 20;
            final boolean z12 = z8;
            arrayList6.add(new Pair(o1dVar, new RequestDelegate() { // from class: ida
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    boolean z13;
                    boolean z14;
                    boolean z15;
                    boolean z16;
                    fv6 fv6Var4;
                    TLRPC.Chat chat;
                    TLRPC.User user;
                    TLRPC.TL_contacts_found tL_contacts_found;
                    fv6 fv6Var5;
                    ArrayList<TLRPC.Peer> arrayList11;
                    boolean z17;
                    TLRPC.Chat chat2;
                    TLRPC.User user2;
                    fv6 fv6Var6;
                    oda odaVar = oda.this;
                    boolean z18 = odaVar.o;
                    int i9 = odaVar.m;
                    ArrayList arrayList12 = odaVar.d;
                    ArrayList arrayList13 = odaVar.e;
                    fv6 fv6Var7 = odaVar.f;
                    if (odaVar.a.J(i2) && tL_error == null) {
                        TLRPC.TL_contacts_found tL_contacts_found2 = (TLRPC.TL_contacts_found) tLObject;
                        arrayList13.clear();
                        fv6Var7.b();
                        arrayList12.clear();
                        kq7.w1(i9).j4(tL_contacts_found2.chats, false);
                        kq7.w1(i9).q4(tL_contacts_found2.users, false);
                        at7.b0(i9).r1(tL_contacts_found2.users, tL_contacts_found2.chats, true, true);
                        fv6 fv6Var8 = new fv6();
                        fv6 fv6Var9 = new fv6();
                        for (int i10 = 0; i10 < tL_contacts_found2.chats.size(); i10++) {
                            TLRPC.Chat chat3 = tL_contacts_found2.chats.get(i10);
                            fv6Var8.k(chat3.id, chat3);
                        }
                        for (int i11 = 0; i11 < tL_contacts_found2.users.size(); i11++) {
                            TLRPC.User user3 = tL_contacts_found2.users.get(i11);
                            fv6Var9.k(user3.id, user3);
                        }
                        int i12 = 0;
                        while (true) {
                            z13 = z2;
                            z14 = z5;
                            z15 = z3;
                            z16 = z12;
                            if (i12 >= 2) {
                                break;
                            }
                            if (i12 != 0) {
                                arrayList11 = tL_contacts_found2.results;
                            } else if (z18) {
                                arrayList11 = tL_contacts_found2.my_results;
                            } else {
                                z17 = z18;
                                i12++;
                                fv6Var8 = fv6Var8;
                                z18 = z17;
                            }
                            z17 = z18;
                            int i13 = 0;
                            while (i13 < arrayList11.size()) {
                                TLRPC.Peer peer = arrayList11.get(i13);
                                boolean z19 = z16;
                                int i14 = i13;
                                long j3 = peer.user_id;
                                if (j3 != 0) {
                                    user2 = (TLRPC.User) fv6Var9.f(j3);
                                    chat2 = null;
                                } else {
                                    long j4 = peer.chat_id;
                                    if (j4 != 0) {
                                        chat2 = (TLRPC.Chat) fv6Var8.f(j4);
                                    } else {
                                        long j5 = peer.channel_id;
                                        if (j5 != 0) {
                                            chat2 = (TLRPC.Chat) fv6Var8.f(j5);
                                        } else {
                                            chat2 = null;
                                            user2 = null;
                                        }
                                    }
                                    user2 = null;
                                }
                                if (chat2 != null) {
                                    if (z13 && ((!z14 || yg2.b(chat2)) && ((odaVar.p || !yg2.r0(chat2)) && odaVar.d(chat2)))) {
                                        arrayList13.add(chat2);
                                        fv6Var7.k(-chat2.id, chat2);
                                    }
                                } else if (user2 != null && !z14 && ((z15 || !user2.bot) && ((z19 || !user2.self) && ((odaVar.p || i12 != 1 || user2.contact) && odaVar.d(user2))))) {
                                    arrayList13.add(user2);
                                    fv6Var6 = fv6Var8;
                                    fv6Var7.k(user2.id, user2);
                                    fv6Var8 = fv6Var6;
                                    i13 = i14 + 1;
                                    z16 = z19;
                                }
                                fv6Var6 = fv6Var8;
                                fv6Var8 = fv6Var6;
                                i13 = i14 + 1;
                                z16 = z19;
                            }
                            i12++;
                            fv6Var8 = fv6Var8;
                            z18 = z17;
                        }
                        fv6 fv6Var10 = fv6Var8;
                        if (!z18) {
                            int i15 = 0;
                            while (i15 < tL_contacts_found2.my_results.size()) {
                                TLRPC.Peer peer2 = tL_contacts_found2.my_results.get(i15);
                                long j6 = peer2.user_id;
                                if (j6 != 0) {
                                    fv6Var4 = fv6Var10;
                                    user = (TLRPC.User) fv6Var9.f(j6);
                                    chat = null;
                                } else {
                                    long j7 = peer2.chat_id;
                                    if (j7 != 0) {
                                        fv6Var4 = fv6Var10;
                                        chat = (TLRPC.Chat) fv6Var4.f(j7);
                                    } else {
                                        fv6Var4 = fv6Var10;
                                        long j8 = peer2.channel_id;
                                        if (j8 != 0) {
                                            chat = (TLRPC.Chat) fv6Var4.f(j8);
                                        } else {
                                            chat = null;
                                            user = null;
                                        }
                                    }
                                    user = null;
                                }
                                long j9 = j2;
                                if (chat == null) {
                                    tL_contacts_found = tL_contacts_found2;
                                    fv6Var5 = fv6Var9;
                                    if (user != null && !z14 && ((z15 || !user.bot) && ((z16 || !user.self) && user.id != j9 && odaVar.d(user)))) {
                                        arrayList12.add(user);
                                        fv6Var7.k(user.id, user);
                                    }
                                } else if (!z13 || (z14 && !yg2.b(chat))) {
                                    tL_contacts_found = tL_contacts_found2;
                                    fv6Var5 = fv6Var9;
                                } else {
                                    tL_contacts_found = tL_contacts_found2;
                                    fv6Var5 = fv6Var9;
                                    if ((-chat.id) != j9 && odaVar.d(chat)) {
                                        arrayList12.add(chat);
                                        fv6Var7.k(-chat.id, chat);
                                    }
                                }
                                i15++;
                                tL_contacts_found2 = tL_contacts_found;
                                fv6Var9 = fv6Var5;
                                fv6Var10 = fv6Var4;
                            }
                        }
                        odaVar.c = str.toLowerCase();
                    }
                }
            }));
        }
        z10 = z9;
        if (!z5) {
            arrayList5.clear();
            fv6Var3.b();
            String i72 = wn8.i(str, false);
            ArrayList arrayList72 = b03.r(i3).i0;
            size = arrayList72.size();
            z11 = false;
            while (i5 < size) {
            }
            if (!z11) {
            }
            z10 = false;
        }
        AtomicInteger atomicInteger4 = new AtomicInteger(0);
        ArrayList arrayList82 = new ArrayList();
        i4 = 0;
        while (i4 < arrayList6.size()) {
        }
        if (z10) {
        }
    }

    public final void i() {
        fv6 fv6Var = this.f;
        if (fv6Var.m() != 0) {
            fv6 fv6Var2 = this.h;
            int m = fv6Var2.m();
            for (int i = 0; i < m; i++) {
                TLRPC.User user = (TLRPC.User) fv6Var.f(fv6Var2.j(i));
                if (user != null) {
                    this.e.remove(user);
                    this.d.remove(user);
                    fv6Var.l(user.id);
                }
            }
        }
    }
}
