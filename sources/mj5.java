// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mj5 {
    public static volatile mj5[] g = new mj5[4];
    public static final Object[] h = new Object[4];
    public final int a;
    public final lj5 b;
    public final lj5 c;
    public final lj5 d;
    public final SharedPreferences e;
    public final ArrayList f;

    static {
        for (int i = 0; i < 4; i++) {
            h[i] = new Object();
        }
    }

    public mj5(int i) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.a = i;
        this.b = new lj5(i);
        this.c = new lj5(i);
        this.d = new lj5(i);
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("hashtag_search_history" + i, 0);
        this.e = sharedPreferences;
        int i2 = sharedPreferences.getInt("count", 0);
        arrayList.clear();
        arrayList.ensureCapacity(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            String string = sharedPreferences.getString("e_" + i3, "");
            if (!string.startsWith("#") && !string.startsWith("$")) {
                string = "#".concat(string);
            }
            arrayList.add(string);
        }
    }

    public static mj5 a(int i) {
        mj5 mj5Var;
        mj5 mj5Var2 = g[i];
        if (mj5Var2 != null) {
            return mj5Var2;
        }
        synchronized (h[i]) {
            mj5Var = g[i];
            if (mj5Var == null) {
                mj5[] mj5VarArr = g;
                mj5 mj5Var3 = new mj5(i);
                mj5VarArr[i] = mj5Var3;
                mj5Var = mj5Var3;
            }
        }
        return mj5Var;
    }

    public final lj5 b(int i) {
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i == 3) {
            return this.d;
        }
        ql4.i("Unknown search type");
        return null;
    }

    public final void c(String str) {
        if (str.startsWith("#") || str.startsWith("$")) {
            ArrayList arrayList = this.f;
            int indexOf = arrayList.indexOf(str);
            if (indexOf != -1) {
                if (indexOf == 0) {
                    return;
                } else {
                    arrayList.remove(indexOf);
                }
            }
            arrayList.add(0, str);
            if (arrayList.size() >= 100) {
                arrayList.subList(99, arrayList.size()).clear();
            }
            d();
        }
    }

    public final void d() {
        SharedPreferences.Editor edit = this.e.edit();
        edit.clear();
        ArrayList arrayList = this.f;
        edit.putInt("count", arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            edit.putString(to9.k(i, "e_"), (String) arrayList.get(i));
        }
        edit.apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(final int i, final int i2, final int i3, String str) {
        final String str2;
        String str3;
        final String str4;
        final mj5 mj5Var;
        TLRPC.TL_channels_searchPosts tL_channels_searchPosts;
        final lj5 b = b(i2);
        String str5 = b.k;
        if (str5 == null && str == null) {
            return;
        }
        if (str == null) {
            str2 = str5;
        } else {
            if (str.isEmpty()) {
                return;
            }
            if (!TextUtils.equals(str, b.k)) {
                b.a();
            } else if (b.f) {
                return;
            }
            str2 = str;
        }
        b.k = str2;
        int indexOf = str2.indexOf(64);
        TLObject tLObject = null;
        if (indexOf >= 0) {
            String substring = str2.substring(indexOf + 1);
            str3 = str2.substring(0, indexOf);
            str4 = substring;
        } else {
            str3 = str2;
            str4 = null;
        }
        b.f = true;
        boolean isEmpty = TextUtils.isEmpty(str4);
        int i4 = this.a;
        if (isEmpty) {
            mj5Var = this;
        } else {
            TLObject c2 = qh7.s1(i4).c2(str4);
            if (c2 == null) {
                fjc a = qh7.s1(i4).a2().a(str4, null, new mkc() { // from class: hj5
                    @Override // mkc
                    public final void a(Object obj) {
                        mj5 mj5Var2 = mj5.this;
                        int i5 = mj5Var2.a;
                        lj5 lj5Var = b;
                        String str6 = lj5Var.k;
                        String str7 = str2;
                        if (TextUtils.equals(str6, str7)) {
                            TLObject c22 = qh7.s1(i5).c2(str4);
                            int i6 = i;
                            if (c22 != null) {
                                mj5Var2.e(i6, i2, i3, str7);
                                return;
                            }
                            if (r5[0] == lj5Var.e) {
                                lj5Var.e = null;
                                lj5Var.f = false;
                                lj5Var.n = true;
                                lj5Var.m = 0;
                                yt7.f(i5).k(yt7.K0, Integer.valueOf(i6), Integer.valueOf(lj5Var.m), Boolean.valueOf(lj5Var.n), Integer.valueOf(lj5Var.b()), Integer.valueOf(lj5Var.l), 0);
                            }
                        }
                    }
                });
                b.e = a;
                final Runnable[] runnableArr = {a};
                return;
            }
            mj5Var = this;
            tLObject = c2;
        }
        if (i2 == 1) {
            TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = new TLRPC.TL_messages_searchGlobal();
            tL_messages_searchGlobal.limit = 21;
            tL_messages_searchGlobal.q = str2;
            tL_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterEmpty();
            tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
            tL_channels_searchPosts = tL_messages_searchGlobal;
            if (b.i != null) {
                tL_messages_searchGlobal.offset_rate = b.g;
                tL_messages_searchGlobal.offset_id = b.h;
                tL_messages_searchGlobal.offset_peer = qh7.s1(i4).m1(b.i);
                tL_channels_searchPosts = tL_messages_searchGlobal;
            }
        } else if (tLObject != null) {
            TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
            tL_messages_search.filter = new TLRPC.TL_inputMessagesFilterEmpty();
            tL_messages_search.peer = qh7.k1(tLObject);
            tL_messages_search.q = str3;
            tL_messages_search.limit = 21;
            int i5 = b.h;
            tL_channels_searchPosts = tL_messages_search;
            if (i5 != 0) {
                tL_messages_search.offset_id = i5;
                tL_channels_searchPosts = tL_messages_search;
            }
        } else {
            TLRPC.TL_channels_searchPosts tL_channels_searchPosts2 = new TLRPC.TL_channels_searchPosts();
            tL_channels_searchPosts2.flags |= 1;
            tL_channels_searchPosts2.hashtag = str2;
            tL_channels_searchPosts2.limit = 21;
            tL_channels_searchPosts2.offset_peer = new TLRPC.TL_inputPeerEmpty();
            tL_channels_searchPosts = tL_channels_searchPosts2;
            if (b.i != null) {
                tL_channels_searchPosts2.offset_rate = b.g;
                tL_channels_searchPosts2.offset_id = b.h;
                tL_channels_searchPosts2.offset_peer = qh7.s1(i4).m1(b.i);
                tL_channels_searchPosts = tL_channels_searchPosts2;
            }
        }
        int sendRequest = ConnectionsManager.getInstance(i4).sendRequest(tL_channels_searchPosts, new RequestDelegate() { // from class: ij5
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject2, TLRPC.TL_error tL_error) {
                if (!(tLObject2 instanceof TLRPC.messages_Messages)) {
                    return;
                }
                final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                final ArrayList arrayList = new ArrayList();
                ArrayList<TLRPC.Message> arrayList2 = messages_messages.messages;
                int size = arrayList2.size();
                int i6 = 0;
                while (true) {
                    final mj5 mj5Var2 = mj5.this;
                    if (i6 >= size) {
                        final int[] iArr = r4;
                        final lj5 lj5Var = b;
                        final int i7 = i;
                        final int i8 = i3;
                        ul.e3(new Runnable() { // from class: jj5
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i9 = mj5.this.a;
                                int i10 = iArr[0];
                                lj5 lj5Var2 = lj5Var;
                                int i11 = lj5Var2.d;
                                HashMap hashMap = lj5Var2.b;
                                if (i10 == i11) {
                                    lj5Var2.d = -1;
                                    lj5Var2.f = false;
                                    TLRPC.messages_Messages messages_messages2 = messages_messages;
                                    lj5Var2.g = messages_messages2.next_rate;
                                    ArrayList arrayList3 = arrayList;
                                    int size2 = arrayList3.size();
                                    int i12 = 0;
                                    while (i12 < size2) {
                                        Object obj = arrayList3.get(i12);
                                        i12++;
                                        k97 k97Var = (k97) obj;
                                        kj5 kj5Var = new kj5(k97Var.k);
                                        Integer num = (Integer) hashMap.get(kj5Var);
                                        if (num == null) {
                                            int i13 = lj5Var2.j;
                                            lj5Var2.j = i13 - 1;
                                            num = Integer.valueOf(i13);
                                            hashMap.put(kj5Var, num);
                                            lj5Var2.a.add(k97Var);
                                        }
                                        TLRPC.Message message = k97Var.k;
                                        message.realId = message.id;
                                        message.id = num.intValue();
                                    }
                                    if (!messages_messages2.messages.isEmpty()) {
                                        TLRPC.Message message2 = (TLRPC.Message) f10.g(1, messages_messages2.messages);
                                        lj5Var2.h = message2.realId;
                                        lj5Var2.i = message2.peer_id;
                                    }
                                    gk7.a0(i9).o1(messages_messages2.users, messages_messages2.chats, true, true);
                                    qh7.s1(i9).k4(messages_messages2.users, false);
                                    qh7.s1(i9).d4(messages_messages2.chats, false);
                                    lj5Var2.n = messages_messages2.messages.size() < 21;
                                    lj5Var2.m = Math.max(messages_messages2.count, messages_messages2.messages.size());
                                    yt7 f = yt7.f(i9);
                                    Integer valueOf = Integer.valueOf(arrayList3.size());
                                    int i14 = i7;
                                    f.k(yt7.C, 0L, valueOf, arrayList3, Boolean.FALSE, 0, 0, 0, 0, 2, Boolean.TRUE, Integer.valueOf(i14), Integer.valueOf(i8), 0, 0, 7);
                                    yt7.f(i9).k(yt7.K0, Integer.valueOf(i14), Integer.valueOf(lj5Var2.m), Boolean.valueOf(lj5Var2.n), Integer.valueOf(lj5Var2.b()), Integer.valueOf(lj5Var2.l), 0);
                                }
                            }
                        });
                        return;
                    }
                    TLRPC.Message message = arrayList2.get(i6);
                    i6++;
                    k97 k97Var = new k97(mj5Var2.a, message, null, null, null, null, null, true, true, 0L, false, false, false, i2);
                    if (k97Var.A2()) {
                        k97Var.S2 = true;
                    }
                    k97Var.L5(str2, false);
                    arrayList.add(k97Var);
                }
            }
        });
        b.d = sendRequest;
        final int[] iArr = {sendRequest};
    }
}
