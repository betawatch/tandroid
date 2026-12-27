// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import j$.util.Comparator$-CC;
import j$.util.Objects;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nob {
    public static final Comparator X = Comparator$-CC.comparingInt(new ho(20));
    public TL_stories.TL_storiesStealthMode B;
    public final jr7 K;
    public int N;
    public boolean R;
    public xz S;
    public final ArrayList T;
    public boolean U;
    public boolean V;
    public final HashSet W;
    public final int a;
    public final zob k;
    public final SharedPreferences l;
    public boolean n;
    public String o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public final HashSet t;
    public int u;
    public int v;
    public final qx3 w;
    public String y;
    public final dv6 b = new dv6();
    public final dv6 c = new dv6();
    public int d = 0;
    public final dv6 e = new dv6();
    public LongSparseIntArray f = new LongSparseIntArray();
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final dv6 i = new dv6();
    public final LongSparseIntArray j = new LongSparseIntArray();
    public final dv6 m = new dv6();
    public final dv6 x = new dv6();
    public boolean z = true;
    public boolean A = true;
    public final HashSet C = new HashSet();
    public final HashSet D = new HashSet();
    public final dv6 E = new dv6();
    public final dv6 F = new dv6();
    public final HashMap[] G = new HashMap[5];
    public final HashMap H = new HashMap();
    public final ArrayList I = new ArrayList();
    public final b21 J = new b21(this, 11);
    public final HashSet L = new HashSet();
    public final dv6 M = new dv6();
    public boolean O = false;
    public boolean P = false;
    public long Q = 0;

    public nob(int i) {
        this.o = "";
        byte b = 1;
        ArrayList arrayList = new ArrayList();
        this.T = arrayList;
        arrayList.add(new TLRPC.TL_inputPeerSelf());
        this.U = false;
        this.V = false;
        this.W = new HashSet();
        this.a = i;
        zob zobVar = new zob();
        zobVar.a = i;
        zobVar.b = ms7.b0(i);
        this.k = zobVar;
        SharedPreferences sharedPreferences = wp7.w1(i).d4;
        this.l = sharedPreferences;
        this.o = sharedPreferences.getString("last_stories_state", "");
        this.y = sharedPreferences.getString("last_stories_state_hidden", "");
        this.v = sharedPreferences.getInt("total_stores_hidden", 0);
        this.u = sharedPreferences.getInt("total_stores", 0);
        this.s = sharedPreferences.getBoolean("read_loaded", false);
        this.t = new HashSet(sharedPreferences.getStringSet("unsupported_stories_checked", new HashSet()));
        TL_stories.TL_storiesStealthMode tL_storiesStealthMode = null;
        String string = sharedPreferences.getString("stories_stealth_mode", null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                tL_storiesStealthMode = TL_stories.TL_storiesStealthMode.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            } catch (Throwable th) {
                lk4.g(th, true);
            }
        }
        this.B = tL_storiesStealthMode;
        zob zobVar2 = this.k;
        zobVar2.b.a.b(new uab((Object) zobVar2, (Object) new snb(this, b), (byte) 29));
        this.K = new jr7((Object) this, i, (byte) 26);
        this.w = new qx3(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0073, code lost:
    
        if (r6 >= (r4 << 2)) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008f, code lost:
    
        if ((r6 * 0.6d) >= r4) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TLRPC.Document B(int i, TL_stories.StoryItem storyItem) {
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document = storyItem.media.getDocument();
        if (document == null || (arrayList = storyItem.media.alt_documents) == null) {
            return document;
        }
        int size = arrayList.size();
        boolean z = false;
        TLRPC.Document document2 = document;
        int i2 = 0;
        while (i2 < size) {
            TLRPC.Document document3 = arrayList.get(i2);
            i2++;
            TLRPC.Document document4 = document3;
            if (document4 != null && hh7.W4(document4)) {
                long j = document4.size;
                if (j > 0 && j < document2.size) {
                    document2 = document4;
                }
            }
        }
        if (document2 != document) {
            double K0 = hh7.K0(document);
            double d = document.size << 3;
            if (K0 <= 0.0d) {
                K0 = 15.0d;
            }
            long max = (long) (d / Math.max(1.0d, K0));
            long b = fx3.b();
            if (!a.p() && !a.s()) {
                if (!O(i, document)) {
                    if (!O(i, document2)) {
                        if (F(i, document) != F(i, document2)) {
                            z = F(i, document);
                        }
                    }
                }
                z = true;
            }
            if (!z) {
                return document2;
            }
        }
        return document;
    }

    public static boolean F(int i, TLRPC.Document document) {
        String t = gk4.t(null, document);
        int lastIndexOf = t.lastIndexOf(46);
        if (gk4.I(i).V(t)) {
            return true;
        }
        File B = gk4.B(4);
        if (lastIndexOf > 0) {
            t = t.substring(0, lastIndexOf);
        }
        return new File(B, t.concat(".temp")).exists();
    }

    public static boolean O(int i, TLRPC.Document document) {
        if (!new File(gk4.B(6), gk4.t(null, document)).exists()) {
            gk4.I(i);
            if (!gk4.M(document, null, true, true).exists()) {
                return false;
            }
        }
        return true;
    }

    public static TL_stories.StoryItem e(TL_stories.StoryItem storyItem, TL_stories.StoryItem storyItem2) {
        if (storyItem2 == null) {
            return storyItem;
        }
        if (storyItem == null || !storyItem2.min) {
            return storyItem2;
        }
        storyItem.pinned = storyItem2.pinned;
        storyItem.isPublic = storyItem2.isPublic;
        storyItem.close_friends = storyItem2.close_friends;
        int i = storyItem2.date;
        if (i != 0) {
            storyItem.date = i;
        }
        int i2 = storyItem2.expire_date;
        if (i2 != 0) {
            storyItem.expire_date = i2;
        }
        storyItem.caption = storyItem2.caption;
        storyItem.entities = storyItem2.entities;
        TLRPC.MessageMedia messageMedia = storyItem2.media;
        if (messageMedia != null) {
            storyItem.media = messageMedia;
        }
        return storyItem;
    }

    public static String j0(List list) {
        if (list == null) {
            return "null";
        }
        String str = "";
        for (int i = 0; i < list.size(); i++) {
            try {
                if (i > 0) {
                    str = str + ", ";
                }
                str = str + ((TL_stories.StoryItem) list.get(i)).id + "@" + ((TL_stories.StoryItem) list.get(i)).dialogId;
            } catch (Exception unused) {
                return "err";
            }
        }
        return str;
    }

    public static String k0(ArrayList arrayList) {
        String str = "";
        for (int i = 0; i < arrayList.size(); i++) {
            try {
                if (i > 0) {
                    str = str + ", ";
                }
                TL_stories.StoryItem storyItem = ((hh7) arrayList.get(i)).l;
                str = storyItem == null ? str + "null" : str + storyItem.id + "@" + storyItem.dialogId;
            } catch (Exception unused) {
                return "err";
            }
        }
        return str;
    }

    public final cob A(long j, boolean z) {
        dv6 dv6Var = this.F;
        cob cobVar = (cob) dv6Var.f(j);
        if (cobVar != null || !z) {
            return cobVar;
        }
        cob cobVar2 = new cob(this.a, j, this);
        dv6Var.k(j, cobVar2);
        return cobVar2;
    }

    public final int C(boolean z) {
        return z ? this.z ? Math.max(1, this.v) : this.h.size() : this.p ? Math.max(1, this.u) : this.g.size();
    }

    public final int D(int i, long j) {
        if (j == 0) {
            return 0;
        }
        TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.i.f(j);
        if (peerStories == null) {
            peerStories = y(j);
        }
        if (peerStories == null) {
            return 0;
        }
        if (j == aee.h(this.a).e() && !Utilities.x((Collection) this.b.f(j))) {
            return 1;
        }
        int max = Math.max(peerStories.max_read_id, this.f.get(j, 0));
        boolean z = false;
        for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
            if (peerStories.stories.get(i2).media instanceof TLRPC.TL_messageMediaVideoStream) {
                return 3;
            }
            if ((i == 0 || peerStories.stories.get(i2).id == i) && peerStories.stories.get(i2).id > max) {
                if (peerStories.stories.get(i2).close_friends) {
                    return 2;
                }
                z = true;
            }
        }
        return (!P(j) && z) ? 1 : 0;
    }

    public final ArrayList E(long j) {
        return (ArrayList) this.b.f(j);
    }

    public final boolean G(long j) {
        TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.i.f(j);
        if (peerStories == null) {
            peerStories = y(j);
        }
        if (peerStories == null) {
            return false;
        }
        for (int size = peerStories.stories.size() - 1; size >= 0; size--) {
            TL_stories.StoryItem storyItem = peerStories.stories.get(size);
            if (storyItem != null && (storyItem.media instanceof TLRPC.TL_messageMediaVideoStream)) {
                return true;
            }
        }
        return false;
    }

    public final boolean H() {
        if (I()) {
            ArrayList arrayList = this.g;
            if (arrayList.isEmpty() || (arrayList.size() == 1 && cm3.n(((TL_stories.PeerStories) arrayList.get(0)).peer) == aee.h(this.a).n)) {
                return true;
            }
        }
        return false;
    }

    public final boolean I() {
        long j = aee.h(this.a).n;
        TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.i.f(j);
        return ((peerStories == null || peerStories.stories.isEmpty()) && Utilities.x((Collection) this.b.f(j))) ? false : true;
    }

    public final boolean J(long j) {
        if (j == 0) {
            return false;
        }
        if (L(j) || P(j)) {
            return true;
        }
        TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.i.f(j);
        if (peerStories == null) {
            peerStories = y(j);
        }
        return (peerStories == null || peerStories.stories.isEmpty()) ? false : true;
    }

    public final boolean K(long j) {
        TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.i.f(j);
        if (peerStories == null) {
            peerStories = y(j);
        }
        if (peerStories == null) {
            return false;
        }
        if (j == aee.h(this.a).e() && !Utilities.x((Collection) this.b.f(j))) {
            return true;
        }
        for (int i = 0; i < peerStories.stories.size(); i++) {
            TL_stories.StoryItem storyItem = peerStories.stories.get(i);
            if (storyItem != null && storyItem.id > peerStories.max_read_id) {
                return true;
            }
        }
        return false;
    }

    public final boolean L(long j) {
        ArrayList arrayList = (ArrayList) this.b.f(j);
        HashMap hashMap = (HashMap) this.e.f(j);
        if (arrayList == null || arrayList.isEmpty()) {
            return (hashMap == null || hashMap.isEmpty()) ? false : true;
        }
        return true;
    }

    public final boolean M(TL_stories.StoryView storyView) {
        if (storyView == null) {
            return false;
        }
        long j = storyView.user_id;
        dv6 dv6Var = this.M;
        if (dv6Var.d(j)) {
            return ((Boolean) dv6Var.f(storyView.user_id)).booleanValue();
        }
        if (this.Q == 0) {
            return storyView.blocked_my_stories_from || storyView.blocked;
        }
        return this.L.contains(Long.valueOf(storyView.user_id)) || storyView.blocked_my_stories_from || storyView.blocked;
    }

    public final boolean N(TLRPC.User user) {
        if (user != null) {
            return user.contact || user.id == wp7.w1(this.a).r4.s3.f();
        }
        return false;
    }

    public final boolean P(long j) {
        ArrayList arrayList = (ArrayList) this.b.f(j);
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        return ((mob) w50.g(1, arrayList)).M;
    }

    public final void Q(long j) {
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = this.C;
        if (hashSet.contains(valueOf)) {
            return;
        }
        hashSet.add(Long.valueOf(j));
        lk4.b("StoriesController loadAllStoriesForDialog " + j);
        dhd dhdVar = new dhd();
        int i = this.a;
        dhdVar.peer = wp7.w1(i).n1(j);
        ConnectionsManager.getInstance(i).sendRequest(dhdVar, new oz2(this, j, (byte) 6));
    }

    public final void R() {
        if (this.P || this.O) {
            return;
        }
        this.P = true;
        uzc uzcVar = new uzc();
        uzcVar.my_stories_from = true;
        uzcVar.offset = this.L.size();
        uzcVar.limit = 25;
        ConnectionsManager.getInstance(this.a).sendRequest(uzcVar, new rnb(this, (byte) 1));
    }

    public final void S(boolean z) {
        String str;
        boolean z2;
        if (z) {
            if (this.r) {
                return;
            }
        } else if (this.q) {
            return;
        }
        if (this.n) {
            return;
        }
        boolean z3 = true;
        if (z) {
            this.r = true;
        } else {
            this.q = true;
        }
        bhd bhdVar = new bhd();
        if (z) {
            str = this.y;
            z2 = this.z;
        } else {
            str = this.o;
            z2 = this.p;
        }
        if (!TextUtils.isEmpty(str)) {
            bhdVar.state = str;
        }
        if (!z2 || TextUtils.isEmpty(str)) {
            z3 = false;
        } else {
            bhdVar.next = true;
        }
        bhdVar.hidden = z;
        ConnectionsManager.getInstance(this.a).sendRequest(bhdVar, new vnb(this, z, bhdVar, z3));
    }

    public final void T() {
        if (this.U || this.V) {
            return;
        }
        this.U = true;
        ConnectionsManager.getInstance(this.a).sendRequest(new sqc((byte) 26), new rnb(this, (byte) 0));
    }

    public final void U(final TL_stories.PeerStories peerStories, final boolean z) {
        if (peerStories != null) {
            final long n = cm3.n(peerStories.peer);
            final long j = n * (z ? -1 : 1);
            Long valueOf = Long.valueOf(j);
            HashSet hashSet = this.D;
            if (hashSet.contains(valueOf)) {
                return;
            }
            ArrayList<Integer> arrayList = null;
            for (int i = 0; i < peerStories.stories.size(); i++) {
                if (peerStories.stories.get(i) instanceof TL_stories.TL_storyItemSkipped) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(Integer.valueOf(peerStories.stories.get(i).id));
                }
                if (arrayList != null && arrayList.size() > 14) {
                    break;
                }
            }
            if (arrayList != null) {
                hashSet.add(Long.valueOf(j));
                ghd ghdVar = new ghd();
                ghdVar.id = arrayList;
                int i2 = this.a;
                ghdVar.peer = wp7.w1(i2).n1(n);
                ConnectionsManager.getInstance(i2).sendRequest(ghdVar, new RequestDelegate() { // from class: unb
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        an.h3(new tj4(nob.this, j, z, peerStories, n, tLObject));
                    }
                });
            }
        }
    }

    public final void V() {
        byte b = 1;
        if (this.A) {
            this.n = true;
            snb snbVar = new snb(this, (byte) 2);
            zob zobVar = this.k;
            zobVar.b.a.b(new yob(zobVar, snbVar, b));
        } else {
            S(false);
            S(true);
        }
        this.A = false;
    }

    public final void W(int i, long j) {
        an.h3(new a12((Object) this, j, i, (byte) 8));
    }

    public final boolean X(TL_stories.PeerStories peerStories, TL_stories.StoryItem storyItem, boolean z) {
        if (storyItem != null && peerStories != null) {
            long n = cm3.n(peerStories.peer);
            if (storyItem.justUploaded) {
                storyItem.justUploaded = false;
            }
            int i = this.f.get(n);
            int max = Math.max(peerStories.max_read_id, Math.max(i, storyItem.id));
            int i2 = this.a;
            o48.o0.b(new f48(o48.n(i2), n, max, (byte) 1));
            peerStories.max_read_id = max;
            this.f.put(n, max);
            if (max > i) {
                if (!z) {
                    this.k.i(max, n);
                }
                lhd lhdVar = new lhd();
                lhdVar.peer = wp7.w1(i2).n1(n);
                lhdVar.max_id = storyItem.id;
                ConnectionsManager.getInstance(i2).sendRequest(lhdVar, null);
                q28.f(i2).k(q28.O5, new Object[0]);
                return true;
            }
        }
        return false;
    }

    public final void Y(long j, TL_stories.StoryItem storyItem) {
        ArrayList<TLRPC.PhotoSize> arrayList;
        if (storyItem.attachPath == null) {
            int i = this.a;
            if (bx3.q(i).f()) {
                TLRPC.MessageMedia messageMedia = storyItem.media;
                boolean z = messageMedia != null && hh7.W4(messageMedia.getDocument());
                storyItem.dialogId = j;
                TLRPC.MessageMedia messageMedia2 = storyItem.media;
                if (z) {
                    TLRPC.PhotoSize y = gk4.y(messageMedia2.getDocument().thumbs, 1000, false, null, false);
                    gk4.I(i).a0(B(i, storyItem), storyItem, 0, 1);
                    gk4.I(i).Y(mz5.c(y, storyItem.media.getDocument()), storyItem, "jpg", 0, 1);
                } else {
                    TLRPC.Photo photo = messageMedia2 == null ? null : messageMedia2.photo;
                    if (photo != null && (arrayList = photo.sizes) != null) {
                        gk4.I(i).Y(mz5.i(gk4.y(arrayList, ConnectionsManager.DEFAULT_DATACENTER_ID, false, null, false), photo), storyItem, "jpg", 0, 1);
                    }
                }
                if (storyItem.media_areas != null) {
                    for (int i2 = 0; i2 < Math.min(2, storyItem.media_areas.size()); i2++) {
                        if (storyItem.media_areas.get(i2) instanceof TL_stories.TL_mediaAreaSuggestedReaction) {
                            kl9 d = kl9.d(((TL_stories.TL_mediaAreaSuggestedReaction) storyItem.media_areas.get(i2)).reaction);
                            if (d.f != null) {
                                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) c57.e0(i).r.get(d.f);
                                if (tL_availableReaction != null) {
                                    gk4.I(i).a0(tL_availableReaction.select_animation, d, 0, 0);
                                }
                            } else {
                                pn pnVar = new pn(1, i, d.g);
                                pnVar.m = true;
                                pnVar.t();
                            }
                        }
                    }
                }
            }
        }
    }

    public final void Z(TL_stories.PeerStories peerStories) {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= peerStories.stories.size()) {
                break;
            }
            if (peerStories.stories.get(i2).id > peerStories.max_read_id) {
                i = i2;
                break;
            }
            i2++;
        }
        if (peerStories.stories.isEmpty()) {
            return;
        }
        long n = cm3.n(peerStories.peer);
        Y(n, peerStories.stories.get(i));
        if (i > 0) {
            Y(n, peerStories.stories.get(i - 1));
        }
        if (i < peerStories.stories.size() - 1) {
            Y(n, peerStories.stories.get(i + 1));
        }
    }

    public final void a(int i, long j, ArrayList arrayList) {
        cob A = A(j, true);
        A.getClass();
        nob nobVar = A.j;
        vhd vhdVar = new vhd();
        int i2 = A.a;
        vhdVar.peer = wp7.w1(i2).n1(A.b);
        vhdVar.album_id = i;
        vhdVar.add_stories = new ArrayList<>(arrayList.size());
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            vhdVar.add_stories.add(Integer.valueOf(((TL_stories.StoryItem) obj).id));
        }
        int size2 = arrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList.get(i4);
            i4++;
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
            ArrayList<Integer> arrayList2 = storyItem.albums;
            if (arrayList2 == null) {
                ArrayList<Integer> arrayList3 = new ArrayList<>();
                storyItem.albums = arrayList3;
                arrayList3.add(Integer.valueOf(i));
            } else if (!arrayList2.contains(Integer.valueOf(i))) {
                storyItem.albums.add(Integer.valueOf(i));
            }
        }
        ConnectionsManager.getInstance(i2).sendRequest(vhdVar, null);
        gob z = nobVar.z(0, i, A.b, false);
        if (z != null) {
            z.D(arrayList, true);
        }
        ArrayList arrayList4 = A.h;
        int size3 = arrayList4.size();
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList4.get(i5);
            i5++;
            gob z2 = nobVar.z(0, ((hob) obj3).a, A.b, false);
            if (z2 != null) {
                z2.E(i, vhdVar.add_stories, false);
            }
        }
    }

    public final void a0(TL_stories.TL_stories_allStories tL_stories_allStories, boolean z, boolean z2, boolean z3) {
        ArrayList<TL_stories.StoryItem> arrayList;
        ArrayList arrayList2 = this.h;
        ArrayList arrayList3 = this.g;
        if (!z3) {
            if (z) {
                arrayList2.clear();
            } else {
                arrayList3.clear();
            }
        }
        if (z31.a) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < tL_stories_allStories.peer_stories.size(); i++) {
                if (sb.length() != 0) {
                    sb.append(", ");
                }
                sb.append(cm3.n(tL_stories_allStories.peer_stories.get(i).peer));
            }
            lk4.b("StoriesController cache=" + z2 + " hidden=" + z + " processAllStoriesResponse {" + ((Object) sb) + "}");
        }
        int i2 = this.a;
        wp7.w1(i2).q4(tL_stories_allStories.users, z2);
        wp7.w1(i2).j4(tL_stories_allStories.chats, z2);
        int currentTime = ConnectionsManager.getInstance(i2).getCurrentTime();
        for (int i3 = 0; i3 < tL_stories_allStories.peer_stories.size(); i3++) {
            TL_stories.PeerStories peerStories = tL_stories_allStories.peer_stories.get(i3);
            long n = cm3.n(peerStories.peer);
            int i4 = 0;
            while (true) {
                int size = peerStories.stories.size();
                arrayList = peerStories.stories;
                if (i4 >= size) {
                    break;
                }
                TL_stories.StoryItem storyItem = arrayList.get(i4);
                if ((storyItem instanceof TL_stories.TL_storyItemDeleted) || ((storyItem instanceof TL_stories.TL_storyItem) && currentTime > storyItem.expire_date && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream))) {
                    o48.o0.b(new f48(o48.n(i2), n, storyItem.id, (byte) 0));
                    peerStories.stories.remove(i4);
                    i4--;
                }
                i4++;
            }
            if (arrayList.isEmpty()) {
                this.i.l(n);
            } else {
                d0(n, peerStories);
                int i5 = 0;
                while (i5 < 2) {
                    ArrayList arrayList4 = i5 == 0 ? arrayList2 : arrayList3;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList4.size()) {
                            break;
                        }
                        if (cm3.n(((TL_stories.PeerStories) arrayList4.get(i6)).peer) == n) {
                            arrayList4.remove(i6);
                            break;
                        }
                        i6++;
                    }
                    i5++;
                }
                if (n > 0) {
                    TLRPC.User b2 = wp7.w1(i2).b2(Long.valueOf(n));
                    if (b2 != null) {
                        if (b2.stories_hidden) {
                            d(peerStories);
                        } else {
                            arrayList3.add(peerStories);
                            Z(peerStories);
                        }
                    }
                } else {
                    TLRPC.Chat O0 = wp7.w1(i2).O0(Long.valueOf(-n));
                    if (O0 != null) {
                        if (O0.stories_hidden) {
                            d(peerStories);
                        } else {
                            arrayList3.add(peerStories);
                            Z(peerStories);
                        }
                    }
                }
            }
        }
        if (!z2) {
            ArrayList<TL_stories.PeerStories> arrayList5 = tL_stories_allStories.peer_stories;
            wd wdVar = new wd((byte) 10);
            zob zobVar = this.k;
            zobVar.b.a.b(new ab7(zobVar, arrayList5, z3, z, wdVar, (byte) 6));
        }
        jr7 jr7Var = this.K;
        an.r(jr7Var);
        jr7Var.run();
    }

    public final void b(int i, long j, TL_stories.StoryItem storyItem) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(storyItem);
        a(i, j, arrayList);
    }

    public final void b0(bec becVar) {
        TLRPC.User user;
        if (becVar.story == null) {
            return;
        }
        long n = cm3.n(becVar.peer);
        if (n == 0) {
            lk4.b("StoriesController can't update story dialogId == 0");
            return;
        }
        byte b = 3;
        zob zobVar = this.k;
        if (n > 0) {
            user = wp7.w1(this.a).b2(Long.valueOf(n));
            if (user != null && (N(user) || user.self)) {
                zobVar.b.a.b(new yob(zobVar, becVar, b));
            }
        } else {
            zobVar.b.a.b(new yob(zobVar, becVar, b));
            user = null;
        }
        an.h3(new oh9((Object) this, n, (Object) becVar, (Object) user, (byte) 10));
    }

    public final void c(long j, mob mobVar, dv6 dv6Var, boolean z) {
        ArrayList arrayList = (ArrayList) dv6Var.f(j);
        if (z && (arrayList == null || arrayList.isEmpty())) {
            this.d = 0;
        }
        if (arrayList == null) {
            arrayList = cz6.r(dv6Var, j);
        }
        arrayList.add(mobVar);
    }

    public final void c0(long j, TL_stories.PeerStories peerStories) {
        d0(j, peerStories);
        byte b = 1;
        zob zobVar = this.k;
        int i = this.a;
        if (j <= 0) {
            if (xg2.j0(wp7.w1(i).O0(Long.valueOf(-j)))) {
                zobVar.b.a.b(new xob(zobVar, peerStories, b));
            }
        } else {
            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(j));
            if (N(b2) || b2.self) {
                zobVar.b.a.b(new xob(zobVar, peerStories, b));
            }
        }
    }

    public final void d(TL_stories.PeerStories peerStories) {
        ArrayList arrayList;
        long n = cm3.n(peerStories.peer);
        int i = this.a;
        if (n == aee.h(i).e()) {
            return;
        }
        int i2 = 0;
        boolean z = false;
        while (true) {
            arrayList = this.h;
            if (i2 >= arrayList.size()) {
                break;
            }
            if (cm3.n(((TL_stories.PeerStories) arrayList.get(i2)).peer) == n) {
                z = true;
            }
            i2++;
        }
        if (!z) {
            arrayList.add(peerStories);
        }
        wp7.w1(i).B();
    }

    public final void d0(long j, TL_stories.PeerStories peerStories) {
        ArrayList<TL_stories.StoryItem> arrayList;
        ArrayList<TL_stories.StoryItem> arrayList2;
        dv6 dv6Var = this.i;
        TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) dv6Var.f(j);
        if (peerStories2 != null && (arrayList = peerStories2.stories) != null && !arrayList.isEmpty() && peerStories != null && (arrayList2 = peerStories.stories) != null && !arrayList2.isEmpty()) {
            for (int i = 0; i < peerStories.stories.size(); i++) {
                if (peerStories.stories.get(i) instanceof TL_stories.TL_storyItemSkipped) {
                    int i2 = peerStories.stories.get(i).id;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= peerStories2.stories.size()) {
                            break;
                        }
                        if (peerStories2.stories.get(i3).id == i2 && (peerStories2.stories.get(i3) instanceof TL_stories.TL_storyItem)) {
                            peerStories.stories.set(i, peerStories2.stories.get(i3));
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        dv6Var.k(j, peerStories);
    }

    public final void e0(int i, long j, ArrayList arrayList) {
        cob A = A(j, true);
        A.getClass();
        nob nobVar = A.j;
        vhd vhdVar = new vhd();
        int i2 = A.a;
        vhdVar.peer = wp7.w1(i2).n1(A.b);
        vhdVar.album_id = i;
        vhdVar.delete_stories = new ArrayList<>(arrayList.size());
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            vhdVar.delete_stories.add(Integer.valueOf(((TL_stories.StoryItem) obj).id));
        }
        int size2 = arrayList.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList.get(i5);
            i5++;
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj2;
            ArrayList<Integer> arrayList2 = storyItem.albums;
            if (arrayList2 != null) {
                arrayList2.remove(Integer.valueOf(i));
                if (storyItem.albums.isEmpty()) {
                    storyItem.albums = null;
                }
            }
        }
        ConnectionsManager.getInstance(i2).sendRequest(vhdVar, null);
        gob z = nobVar.z(0, i, A.b, false);
        if (z != null) {
            z.A(arrayList);
        }
        ArrayList arrayList3 = A.h;
        int size3 = arrayList3.size();
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            gob z2 = nobVar.z(0, ((hob) obj3).a, A.b, false);
            if (z2 != null) {
                z2.E(i, vhdVar.delete_stories, true);
            }
        }
    }

    public final void f(TL_stories.PeerStories peerStories) {
        TLRPC.Chat O0;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        ArrayList arrayList2;
        long n = cm3.n(peerStories.peer);
        TLRPC.User user = null;
        int i = this.a;
        if (n > 0) {
            TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(n));
            if (b2 == null) {
                lk4.b("StoriesController can't apply story user == null");
                return;
            } else {
                user = b2;
                O0 = null;
            }
        } else {
            O0 = wp7.w1(i).O0(Long.valueOf(-n));
            if (O0 == null) {
                lk4.b("StoriesController can't apply story chat == null");
                return;
            }
        }
        int i2 = 0;
        while (true) {
            arrayList = this.g;
            z = true;
            if (i2 >= arrayList.size()) {
                z2 = false;
                break;
            } else {
                if (cm3.n(((TL_stories.PeerStories) arrayList.get(i2)).peer) == n) {
                    arrayList.remove(i2);
                    z2 = true;
                    break;
                }
                i2++;
            }
        }
        int i3 = 0;
        while (true) {
            arrayList2 = this.h;
            if (i3 >= arrayList2.size()) {
                break;
            }
            if (cm3.n(((TL_stories.PeerStories) arrayList2.get(i3)).peer) == n) {
                arrayList2.remove(i3);
                z2 = true;
                break;
            }
            i3++;
        }
        if ((user == null || !user.stories_hidden) && (O0 == null || !O0.stories_hidden)) {
            z = false;
        }
        if (z31.a) {
            lk4.b("StoriesController move user stories to first hidden=" + z + " did=" + n);
        }
        if (z) {
            arrayList2.add(0, peerStories);
        } else {
            arrayList.add(0, peerStories);
        }
        if (!z2) {
            Q(n);
        }
        wp7.w1(i).B();
    }

    public final void f0(int i, long j, ege egeVar) {
        TL_stories.PeerStories x = x(j);
        if (x != null) {
            for (int i2 = 0; i2 < x.stories.size(); i2++) {
                if (x.stories.get(i2).id == i && !(x.stories.get(i2) instanceof TL_stories.TL_storyItemSkipped)) {
                    egeVar.a(x.stories.get(i2));
                    return;
                }
            }
        }
        long j2 = (i + j) << 12;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.E.f(j2);
        if (storyItem != null) {
            egeVar.a(storyItem);
            return;
        }
        ghd ghdVar = new ghd();
        ghdVar.id.add(Integer.valueOf(i));
        int i3 = this.a;
        ghdVar.peer = wp7.w1(i3).n1(j);
        ConnectionsManager.getInstance(i3).sendRequest(ghdVar, new xnb(this, j2, egeVar));
    }

    public final boolean g(long j) {
        TLRPC.Chat O0;
        if (j >= 0 || (O0 = wp7.w1(this.a).O0(Long.valueOf(-j))) == null) {
            return false;
        }
        if (O0.creator) {
            return true;
        }
        TLRPC.TL_chatAdminRights tL_chatAdminRights = O0.admin_rights;
        return tL_chatAdminRights != null && tL_chatAdminRights.edit_stories;
    }

    public final void g0(long j, boolean z) {
        LongSparseIntArray longSparseIntArray = this.j;
        if (z) {
            longSparseIntArray.put(j, 1);
        } else {
            longSparseIntArray.delete(j);
        }
    }

    public final boolean h(long j) {
        return aee.h(this.a).e() == j || g(j);
    }

    public final void h0(TL_stories.TL_storiesStealthMode tL_storiesStealthMode) {
        this.B = tL_storiesStealthMode;
        int i = this.a;
        q28.f(i).k(q28.M5, new Object[0]);
        SharedPreferences.Editor edit = wp7.w1(i).d4.edit();
        if (tL_storiesStealthMode == null) {
            edit.remove("stories_stealth_mode").apply();
            return;
        }
        SerializedData serializedData = new SerializedData(tL_storiesStealthMode.getObjectSize());
        tL_storiesStealthMode.serializeToStream(serializedData);
        edit.putString("stories_stealth_mode", Utilities.f(serializedData.toByteArray())).apply();
    }

    public final boolean i(long j) {
        TLRPC.User b2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        int i = this.a;
        if (j >= 0) {
            return j > 0 && (b2 = wp7.w1(i).b2(Long.valueOf(j))) != null && b2.bot && b2.bot_can_edit;
        }
        TLRPC.Chat O0 = wp7.w1(i).O0(Long.valueOf(-j));
        if (O0 == null || !xg2.R(O0)) {
            return false;
        }
        return O0.creator || ((tL_chatAdminRights = O0.admin_rights) != null && tL_chatAdminRights.post_stories);
    }

    public final void i0(long j, TL_stories.StoryItem storyItem, kl9 kl9Var) {
        if (storyItem == null) {
            return;
        }
        phd phdVar = new phd();
        phdVar.story_id = storyItem.id;
        int i = this.a;
        phdVar.peer = wp7.w1(i).n1(j);
        if (kl9Var == null) {
            phdVar.reaction = new TLRPC.TL_reactionEmpty();
            storyItem.flags &= -32769;
            storyItem.sent_reaction = null;
        } else if (kl9Var.g != 0) {
            TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = new TLRPC.TL_reactionCustomEmoji();
            tL_reactionCustomEmoji.document_id = kl9Var.g;
            phdVar.reaction = tL_reactionCustomEmoji;
            storyItem.flags |= 32768;
            storyItem.sent_reaction = tL_reactionCustomEmoji;
        } else if (kl9Var.f != null) {
            TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
            tL_reactionEmoji.emoticon = kl9Var.f;
            phdVar.reaction = tL_reactionEmoji;
            storyItem.flags |= 32768;
            storyItem.sent_reaction = tL_reactionEmoji;
        }
        s0(j, storyItem, false);
        ConnectionsManager.getInstance(i).sendRequest(phdVar, new bj2((byte) 0));
    }

    public final void j(long j, ege egeVar, boolean z, bqd bqdVar) {
        sgd sgdVar = new sgd();
        int i = this.a;
        sgdVar.peer = wp7.w1(i).n1(j);
        ConnectionsManager.getInstance(i).sendRequest(sgdVar, new jv0((Object) this, z, j, (Object) egeVar, (Object) bqdVar, (byte) 4), 1024);
    }

    public final void k(ArrayList arrayList) {
        int i;
        ArrayList<TL_stories.StoryItem> arrayList2;
        int i2 = 0;
        boolean z = false;
        while (true) {
            int size = arrayList.size();
            i = this.a;
            if (i2 >= size) {
                break;
            }
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList.get(i2);
            long n = cm3.n(peerStories.peer);
            int i3 = 0;
            while (true) {
                int size2 = peerStories.stories.size();
                arrayList2 = peerStories.stories;
                if (i3 >= size2) {
                    break;
                }
                if (epb.w(i, arrayList2.get(i3))) {
                    peerStories.stories.remove(i3);
                    i3--;
                }
                i3++;
            }
            if (arrayList2.isEmpty() && !L(n)) {
                this.i.l(n);
                arrayList.remove(peerStories);
                z = true;
            }
            i2++;
        }
        if (z) {
            q28.f(i).k(q28.E5, new Object[0]);
        }
    }

    public final void l(TL_stories.PeerStories peerStories) {
        if (peerStories == null || peerStories.stories == null) {
            return;
        }
        int i = 0;
        while (i < peerStories.stories.size()) {
            if (epb.w(this.a, peerStories.stories.get(i))) {
                peerStories.stories.remove(i);
                i--;
            }
            i++;
        }
        peerStories.checkedExpired = true;
    }

    public final void l0(long j, boolean z, boolean z2) {
        TL_stories.PeerStories peerStories;
        ArrayList arrayList = this.h;
        ArrayList arrayList2 = this.g;
        if (z) {
            arrayList2 = arrayList;
            arrayList = arrayList2;
        }
        byte b = 0;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                peerStories = null;
                break;
            } else {
                if (cm3.n(((TL_stories.PeerStories) arrayList.get(i)).peer) == j) {
                    peerStories = (TL_stories.PeerStories) arrayList.remove(i);
                    break;
                }
                i++;
            }
        }
        if (peerStories != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= arrayList2.size()) {
                    arrayList2.add(0, peerStories);
                    jr7 jr7Var = this.K;
                    an.r(jr7Var);
                    jr7Var.run();
                    break;
                }
                if (cm3.n(((TL_stories.PeerStories) arrayList2.get(i2)).peer) == j) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        int i3 = this.a;
        q28.f(i3).k(q28.E5, new Object[0]);
        wp7.w1(i3).B();
        if (z2) {
            if (j >= 0) {
                TLRPC.User b2 = wp7.w1(i3).b2(Long.valueOf(j));
                b2.stories_hidden = z;
                ms7.b0(i3).r1(Collections.singletonList(b2), null, false, true);
                wp7.w1(i3).p4(b2, false, false);
            } else {
                TLRPC.Chat O0 = wp7.w1(i3).O0(Long.valueOf(-j));
                O0.stories_hidden = z;
                ms7.b0(i3).r1(null, Collections.singletonList(O0), false, true);
                wp7.w1(i3).h4(O0, false);
            }
            shd shdVar = new shd();
            shdVar.peer = wp7.w1(i3).n1(j);
            shdVar.hidden = z;
            ConnectionsManager.getInstance(i3).sendRequest(shdVar, new bj2(b));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(TLRPC.TL_error tL_error) {
        boolean z;
        String str;
        int i = this.a;
        if (tL_error != null && (str = tL_error.text) != null) {
            long j = 0;
            z = true;
            if (str.startsWith("STORY_SEND_FLOOD_WEEKLY_")) {
                try {
                    j = Long.parseLong(tL_error.text.substring(24));
                } catch (Exception unused) {
                }
                this.S = new xz(2, 0, j);
            } else if (tL_error.text.startsWith("STORY_SEND_FLOOD_MONTHLY_")) {
                try {
                    j = Long.parseLong(tL_error.text.substring(25));
                } catch (Exception unused2) {
                }
                this.S = new xz(3, 0, j);
            } else if (tL_error.text.equals("STORIES_TOO_MUCH")) {
                this.S = new xz(1, 0, 0L);
            } else if (tL_error.text.equals("PREMIUM_ACCOUNT_REQUIRED")) {
                wp7 w1 = wp7.w1(i);
                if ("enabled".equals(w1.X3)) {
                    SharedPreferences.Editor edit = w1.d4.edit();
                    w1.X3 = "premium";
                    edit.putString("storiesPosting", "premium").apply();
                    q28.f(i).k(q28.c3, new Object[0]);
                }
            }
            if (z) {
                q28.f(i).k(q28.e3, new Object[0]);
            }
            return z;
        }
        z = false;
        if (z) {
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m0(long j, boolean z, boolean z2) {
        j0d j0dVar;
        int i = this.a;
        TLRPC.InputPeer n1 = wp7.w1(i).n1(j);
        if (n1 instanceof TLRPC.TL_inputPeerEmpty) {
            return;
        }
        this.M.k(j, Boolean.valueOf(z));
        Long valueOf = Long.valueOf(j);
        HashSet hashSet = this.L;
        if (hashSet.contains(valueOf) != z) {
            if (z) {
                hashSet.add(Long.valueOf(j));
                this.N++;
            } else {
                hashSet.remove(Long.valueOf(j));
                this.N--;
            }
        }
        if (z2) {
            if (z) {
                pzc pzcVar = new pzc();
                pzcVar.my_stories_from = true;
                pzcVar.id = n1;
                j0dVar = pzcVar;
            } else {
                j0d j0dVar2 = new j0d();
                j0dVar2.my_stories_from = true;
                j0dVar2.id = n1;
                j0dVar = j0dVar2;
            }
            ConnectionsManager.getInstance(i).sendRequest(j0dVar, null);
        }
        q28.f(i).k(q28.d3, new Object[0]);
    }

    public final xz n() {
        ArrayList<TL_stories.StoryItem> arrayList;
        int i = this.a;
        int f = aee.h(i).p() ? wp7.w1(i).r4.M1.f() : wp7.w1(i).r4.L1.f();
        ArrayList arrayList2 = (ArrayList) this.c.f(aee.h(i).e());
        int size = arrayList2 == null ? 0 : arrayList2.size();
        TL_stories.PeerStories x = x(aee.h(i).e());
        if (x != null && (arrayList = x.stories) != null) {
            size += arrayList.size();
        }
        if (size >= f) {
            return new xz(1, 0, 0L);
        }
        if (this.R) {
            return this.S;
        }
        sgd sgdVar = new sgd();
        sgdVar.peer = wp7.w1(i).n1(aee.h(i).e());
        ConnectionsManager.getInstance(i).sendRequest(sgdVar, new rnb(this, (byte) 5), 1024);
        return null;
    }

    public final void n0(long j, List list) {
        ArrayList arrayList;
        StringBuilder o = g09.o(j, "updateDeletedStoriesInLists ", " storyItems[");
        o.append(list.size());
        o.append("] {");
        o.append(j0(list));
        o.append("}");
        lk4.b(o.toString());
        gob z = z(0, -1, j, false);
        gob z2 = z(1, -1, j, false);
        if (z != null) {
            z.A(list);
        }
        if (z2 != null) {
            z2.A(list);
        }
        int i = 0;
        cob A = A(j, false);
        if (A == null || (arrayList = A.h) == null) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gob z3 = z(0, ((hob) obj).a, j, false);
            if (z3 != null) {
                z3.A(list);
            }
        }
    }

    public final void o(int i, long j) {
        String str = "239:" + j + ":" + i;
        HashSet hashSet = this.W;
        if (hashSet.contains(str) || this.t.contains(str)) {
            return;
        }
        hashSet.add(str);
        ghd ghdVar = new ghd();
        int i2 = this.a;
        ghdVar.peer = wp7.w1(i2).n1(j);
        ghdVar.id.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(i2).sendRequest(ghdVar, new ai((Object) this, i, (Object) str, j, (byte) 7));
    }

    public final void o0(long j, List list, boolean z) {
        TL_stories.PeerStories peerStories;
        boolean z2;
        int i = this.a;
        if (j > 0) {
            TLRPC.UserFull c2 = wp7.w1(i).c2(j);
            if (c2 == null) {
                return;
            }
            if (c2.stories == null) {
                if (!z) {
                    return;
                }
                TL_stories.TL_peerStories tL_peerStories = new TL_stories.TL_peerStories();
                c2.stories = tL_peerStories;
                tL_peerStories.peer = wp7.w1(i).C1(j);
                c2.stories.max_read_id = w(j);
            }
            peerStories = c2.stories;
        } else {
            TLRPC.ChatFull P0 = wp7.w1(i).P0(-j);
            if (P0 == null) {
                return;
            }
            if (P0.stories == null) {
                if (!z) {
                    return;
                }
                TL_stories.TL_peerStories tL_peerStories2 = new TL_stories.TL_peerStories();
                P0.stories = tL_peerStories2;
                tL_peerStories2.peer = wp7.w1(i).C1(j);
                P0.stories.max_read_id = w(j);
            }
            peerStories = P0.stories;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) list.get(i2);
            int i3 = 0;
            while (true) {
                if (i3 >= peerStories.stories.size()) {
                    z2 = false;
                    break;
                }
                if (peerStories.stories.get(i3).id == storyItem.id) {
                    boolean z3 = storyItem instanceof TL_stories.TL_storyItemDeleted;
                    ArrayList<TL_stories.StoryItem> arrayList = peerStories.stories;
                    z2 = true;
                    if (z3) {
                        arrayList.remove(i3);
                    } else {
                        TL_stories.StoryItem storyItem2 = arrayList.get(i3);
                        storyItem = e(storyItem2, storyItem);
                        peerStories.stories.set(i3, storyItem);
                        if (storyItem.attachPath == null) {
                            storyItem.attachPath = storyItem2.attachPath;
                        }
                        if (storyItem.firstFramePath == null) {
                            storyItem.firstFramePath = storyItem2.firstFramePath;
                        }
                        w50.q(storyItem.id, new StringBuilder("StoriesController update story for full peer storyId="));
                    }
                } else {
                    i3++;
                }
            }
            if (!z2) {
                if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    w50.q(storyItem.id, new StringBuilder("StoriesController story is not found, but already deleted storyId="));
                } else if (z) {
                    w50.q(storyItem.id, new StringBuilder("StoriesController add new story for full peer storyId="));
                    peerStories.stories.add(storyItem);
                    peerStories.checkedExpired = false;
                }
            }
        }
    }

    public final void p() {
        this.s = false;
        this.y = "";
        this.o = "";
        this.l.edit().putBoolean("stories_loaded", false).remove("last_stories_state").putBoolean("stories_loaded_hidden", false).remove("last_stories_state_hidden").putBoolean("read_loaded", false).apply();
        qx3 qx3Var = this.w;
        Objects.requireNonNull(qx3Var);
        an.h3(new ubb((Object) qx3Var, (byte) 17));
        V();
        if (this.s) {
            return;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(new ahd(), new rnb(this, (byte) 4));
    }

    public final void p0(long j, TL_stories.PeerStories peerStories) {
        TL_stories.PeerStories peerStories2;
        if (peerStories == null || (peerStories2 = (TL_stories.PeerStories) this.i.f(j)) == null) {
            return;
        }
        lk4.b("StoriesController update stories from full peer " + j);
        for (int i = 0; i < peerStories2.stories.size(); i++) {
            if (peerStories2.stories.get(i) instanceof TL_stories.TL_storyItemSkipped) {
                int i2 = peerStories2.stories.get(i).id;
                int i3 = 0;
                while (true) {
                    if (i3 >= peerStories.stories.size()) {
                        break;
                    }
                    if (peerStories.stories.get(i3).id == i2 && (peerStories.stories.get(i3) instanceof TL_stories.TL_storyItem)) {
                        peerStories2.stories.set(i, peerStories.stories.get(i3));
                        break;
                    }
                    i3++;
                }
            }
        }
    }

    public final void q(long j, String str, ege egeVar) {
        cob A = A(j, true);
        int i = A.a;
        if (A.i) {
            return;
        }
        A.i = true;
        tgd tgdVar = new tgd();
        tgdVar.stories = new ArrayList<>();
        tgdVar.peer = wp7.w1(i).n1(A.b);
        tgdVar.title = str;
        ConnectionsManager.getInstance(i).sendRequest(tgdVar, new z2b(A, egeVar, (byte) 13));
    }

    public final void q0(long j, List list, boolean z) {
        ArrayList arrayList;
        StringBuilder o = g09.o(j, "updateStoriesInLists ", " storyItems[");
        o.append(list.size());
        o.append("] {");
        o.append(j0(list));
        o.append("}");
        lk4.b(o.toString());
        gob z2 = z(0, -1, j, false);
        gob z3 = z(1, -1, j, false);
        if (z2 != null) {
            z2.D(list, z);
        }
        if (z3 != null) {
            z3.D(list, z);
        }
        ArrayList arrayList2 = this.I;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((bob) obj).D(list, z);
        }
        cob A = A(j, false);
        if (A == null || (arrayList = A.h) == null) {
            return;
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            gob z4 = z(0, ((hob) obj2).a, j, false);
            if (z4 != null) {
                z4.D(list, z);
            }
        }
    }

    public final void r(ArrayList arrayList, long j) {
        TLRPC.ChatFull P0;
        TL_stories.PeerStories peerStories;
        TLRPC.UserFull c2;
        vgd vgdVar = new vgd();
        int i = this.a;
        vgdVar.peer = wp7.w1(i).n1(j);
        dv6 dv6Var = this.i;
        TL_stories.PeerStories peerStories2 = (TL_stories.PeerStories) dv6Var.f(j);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i2);
            if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                if (peerStories2 != null) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= peerStories2.stories.size()) {
                            break;
                        }
                        if (peerStories2.stories.get(i3).id == storyItem.id) {
                            peerStories2.stories.remove(i3);
                            if (peerStories2.stories.isEmpty()) {
                                dv6Var.l(j);
                            }
                        } else {
                            i3++;
                        }
                    }
                }
                vgdVar.id.add(Integer.valueOf(storyItem.id));
            }
        }
        if (j < 0 ? !((P0 = wp7.w1(i).P0(-j)) == null || (peerStories = P0.stories) == null) : !((c2 = wp7.w1(i).c2(j)) == null || (peerStories = c2.stories) == null)) {
            peerStories2 = peerStories;
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i4);
            if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted) && peerStories2 != null) {
                int i5 = 0;
                while (true) {
                    if (i5 >= peerStories2.stories.size()) {
                        break;
                    }
                    if (peerStories2.stories.get(i5).id == storyItem2.id) {
                        peerStories2.stories.remove(i5);
                        break;
                    }
                    i5++;
                }
            }
        }
        ConnectionsManager.getInstance(i).sendRequest(vgdVar, new rnb(this, (byte) 2));
        n0(j, arrayList);
        ArrayList<Integer> arrayList2 = vgdVar.id;
        zob zobVar = this.k;
        zobVar.b.a.b(new oxa((Object) zobVar, (Object) arrayList2, j, (byte) 8));
        q28.f(i).k(q28.E5, new Object[0]);
    }

    public final void r0(long j, ArrayList arrayList, boolean z, qy1 qy1Var) {
        thd thdVar = new thd();
        thdVar.id = new ArrayList<>();
        TL_stories.PeerStories x = x(j);
        for (int i = 0; i < arrayList.size(); i++) {
            TL_stories.StoryItem storyItem = (TL_stories.StoryItem) arrayList.get(i);
            if (!(storyItem instanceof TL_stories.TL_storyItemDeleted)) {
                storyItem.pinned = z;
                thdVar.id.add(Integer.valueOf(storyItem.id));
                if (x != null) {
                    for (int i2 = 0; i2 < x.stories.size(); i2++) {
                        if (x.stories.get(i2).id == storyItem.id) {
                            x.stories.get(i2).pinned = z;
                            this.k.k(j, storyItem);
                        }
                    }
                }
            }
        }
        lk4.b("StoriesController updateStoriesPinned");
        q0(j, arrayList, false);
        o0(j, arrayList, false);
        thdVar.pinned = z;
        int i3 = this.a;
        thdVar.peer = wp7.w1(i3).n1(j);
        ConnectionsManager.getInstance(i3).sendRequest(thdVar, new sia(qy1Var, (byte) 7));
    }

    public final mob s(long j, TL_stories.StoryItem storyItem) {
        HashMap hashMap = (HashMap) this.e.f(j);
        if (hashMap == null || hashMap.isEmpty()) {
            return null;
        }
        return (mob) hashMap.get(Integer.valueOf(storyItem.id));
    }

    public final void s0(long j, TL_stories.StoryItem storyItem, boolean z) {
        String str;
        StringBuilder o = g09.o(j, "StoriesController updateStoryItem ", " ");
        if (storyItem == null) {
            str = "null";
        } else {
            str = storyItem.id + "@" + storyItem.dialogId;
        }
        o.append(str);
        lk4.b(o.toString());
        q0(j, Collections.singletonList(storyItem), z);
        this.k.k(j, storyItem);
        o0(j, Collections.singletonList(storyItem), false);
    }

    public final TL_stories.StoryItem t(int i, long j) {
        TL_stories.PeerStories peerStories = (TL_stories.PeerStories) this.i.f(j);
        if (peerStories == null) {
            return null;
        }
        for (int i2 = 0; i2 < peerStories.stories.size(); i2++) {
            if (peerStories.stories.get(i2).id == i) {
                return peerStories.stories.get(i2);
            }
        }
        return null;
    }

    public final void t0(long j, int i, TLRPC.Reaction reaction) {
        TL_stories.StoryItem t = t(i, j);
        if (t != null) {
            t.sent_reaction = reaction;
            int i2 = t.flags;
            if (reaction != null) {
                t.flags = i2 | 32768;
            } else {
                t.flags = i2 & (-32769);
            }
            s0(j, t, false);
        }
    }

    public final void u(ArrayList arrayList) {
        boolean z;
        TLRPC.User b2;
        int i = 0;
        while (i < arrayList.size()) {
            TL_stories.PeerStories peerStories = (TL_stories.PeerStories) arrayList.get(i);
            long n = cm3.n(peerStories.peer);
            if (n <= 0 || (b2 = wp7.w1(this.a).b2(Long.valueOf(n))) == null || N(b2)) {
                z = false;
            } else {
                arrayList.remove(i);
                i--;
                z = true;
            }
            int i2 = 0;
            while (i2 < peerStories.stories.size()) {
                if (peerStories.stories.get(i2) instanceof TL_stories.TL_storyItemDeleted) {
                    peerStories.stories.remove(i2);
                    i2--;
                }
                i2++;
            }
            if (!z && peerStories.stories.isEmpty() && !L(n)) {
                arrayList.remove(i);
                i--;
            }
            i++;
        }
    }

    public final String v(int i, long j) {
        hob b;
        cob A = A(j, false);
        if (A == null || (b = A.b(i)) == null) {
            return null;
        }
        return b.b;
    }

    public final int w(long j) {
        TL_stories.PeerStories x = x(j);
        if (x == null) {
            x = y(j);
        }
        return x != null ? Math.max(x.max_read_id, this.f.get(j, 0)) : this.f.get(j, 0);
    }

    public final TL_stories.PeerStories x(long j) {
        return (TL_stories.PeerStories) this.i.f(j);
    }

    public final TL_stories.PeerStories y(long j) {
        TL_stories.PeerStories peerStories;
        TL_stories.PeerStories peerStories2;
        int i = this.a;
        if (j > 0) {
            TLRPC.UserFull c2 = wp7.w1(i).c2(j);
            if (c2 != null && (peerStories2 = c2.stories) != null && !peerStories2.checkedExpired) {
                l(peerStories2);
            }
            if (c2 == null) {
                return null;
            }
            return c2.stories;
        }
        TLRPC.ChatFull P0 = wp7.w1(i).P0(-j);
        if (P0 != null && (peerStories = P0.stories) != null && !peerStories.checkedExpired) {
            l(peerStories);
        }
        if (P0 == null) {
            return null;
        }
        return P0.stories;
    }

    public final gob z(int i, int i2, long j, boolean z) {
        byte b = 0;
        if (i == 0 && i2 > 0) {
            Long valueOf = Long.valueOf(j);
            HashMap hashMap = this.H;
            HashMap hashMap2 = (HashMap) hashMap.get(valueOf);
            if (hashMap2 == null) {
                hashMap2 = new HashMap();
                hashMap.put(Long.valueOf(j), hashMap2);
            }
            HashMap hashMap3 = hashMap2;
            gob gobVar = (gob) hashMap3.get(Integer.valueOf(i2));
            if (gobVar != null || !z) {
                return gobVar;
            }
            gob gobVar2 = new gob(this.a, j, i, i2, new snb(this, b));
            hashMap3.put(Integer.valueOf(i2), gobVar2);
            return gobVar2;
        }
        HashMap[] hashMapArr = this.G;
        if (hashMapArr[i] == null) {
            hashMapArr[i] = new HashMap();
        }
        gob gobVar3 = (gob) hashMapArr[i].get(Long.valueOf(j));
        if (gobVar3 != null || !z) {
            return gobVar3;
        }
        if (i == 4) {
            HashMap hashMap4 = hashMapArr[i];
            Long valueOf2 = Long.valueOf(j);
            aob aobVar = new aob(this.a, j, null, new snb(this, b));
            hashMap4.put(valueOf2, aobVar);
            return aobVar;
        }
        HashMap hashMap5 = hashMapArr[i];
        Long valueOf3 = Long.valueOf(j);
        gob gobVar4 = new gob(this.a, j, i, i2, new snb(this, b));
        hashMap5.put(valueOf3, gobVar4);
        return gobVar4;
    }
}
