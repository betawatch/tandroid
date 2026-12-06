// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g52 extends xd9 {
    public xk4 E;
    public long F;
    public long G;
    public int H;
    public String J;
    public String K;
    public String L;
    public boolean T;
    public int U;
    public boolean W;
    public final /* synthetic */ h52 Y;
    public final Context r;
    public b52 w;
    public kz1 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final yj4 I = new yj4(0, 0);
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public final ArrayList O = new ArrayList();
    public final SparseArray P = new SparseArray();
    public final ArrayList Q = new ArrayList();
    public final HashMap R = new HashMap();
    public final ArrayList S = new ArrayList();
    public final io V = new io((int[]) null);
    public final p1 X = new p1(this, 17);

    public g52(h52 h52Var, Context context) {
        this.Y = h52Var;
        this.r = context;
    }

    @Override // kd9
    public final String F(int i) {
        return null;
    }

    @Override // kd9
    public final void G(ce9 ce9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // xd9
    public final int M(int i) {
        if (i == 0) {
            return this.s.size();
        }
        int i2 = i - 1;
        ArrayList arrayList = this.Q;
        int i3 = 1;
        if (i2 >= arrayList.size()) {
            return 1;
        }
        ArrayList arrayList2 = (ArrayList) this.R.get(arrayList.get(i2));
        if (arrayList2 == null) {
            return 0;
        }
        int size = arrayList2.size();
        if (i2 == 0 && this.s.isEmpty()) {
            i3 = 0;
        }
        return size + i3;
    }

    @Override // xd9
    public final Object O(int i, int i2) {
        ArrayList arrayList;
        if (i == 0) {
            if (i2 < this.s.size()) {
                return this.s.get(i2);
            }
            return null;
        }
        int i3 = i - 1;
        ArrayList arrayList2 = this.Q;
        if (i3 >= arrayList2.size() || (arrayList = (ArrayList) this.R.get(arrayList2.get(i3))) == null) {
            return null;
        }
        int i4 = i2 - ((i3 == 0 && this.s.isEmpty()) ? 0 : 1);
        if (i4 < 0 || i4 >= arrayList.size()) {
            return null;
        }
        return arrayList.get(i4);
    }

    @Override // xd9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i == R() - 1) {
            return 3;
        }
        int i3 = i - 1;
        if (i3 < this.Q.size()) {
            return (!(i3 == 0 && this.s.isEmpty()) && i2 == 0) ? 0 : 4;
        }
        return 2;
    }

    @Override // xd9
    public final int R() {
        ArrayList arrayList = this.Q;
        if (arrayList.isEmpty()) {
            return 2;
        }
        return arrayList.size() + (!this.W ? 1 : 0) + 2;
    }

    @Override // xd9
    public final View T(int i, View view) {
        nvb nvbVar = this.Y.c;
        w95 w95Var = (w95) view;
        if (w95Var == null) {
            w95Var = new w95(this.r, nvbVar);
            w95Var.setBackgroundColor(svb.w0(svb.e7, nvbVar) & (-218103809));
        }
        if (i == 0 || (i == 1 && this.s.isEmpty())) {
            w95Var.setAlpha(0.0f);
            return w95Var;
        }
        int i2 = i - 1;
        ArrayList arrayList = this.Q;
        if (i2 < arrayList.size()) {
            w95Var.setAlpha(1.0f);
            if (((ArrayList) this.R.get((String) arrayList.get(i2))) != null) {
                w95Var.setText((i2 != 0 || this.s.isEmpty()) ? fg6.e0(((k97) r0.get(0)).k.date, false) : fg6.M0(2131749299, null));
            }
        }
        return view;
    }

    @Override // xd9
    public final void W(int i, int i2, ef9 ef9Var) {
        int i3 = i2;
        int i4 = ef9Var.f;
        View view = ef9Var.a;
        if (i4 == 2 || i4 == 3) {
            return;
        }
        HashMap hashMap = this.R;
        ArrayList arrayList = this.Q;
        boolean z = false;
        if (i4 == 0) {
            int i5 = i - 1;
            if (((ArrayList) hashMap.get((String) arrayList.get(i5))) != null) {
                ((w95) view).setText((i5 != 0 || this.s.isEmpty()) ? fg6.e0(((k97) r3.get(0)).k.date, false) : fg6.M0(2131749299, null));
                return;
            }
            return;
        }
        if (i4 == 1 || i4 == 4) {
            hma hmaVar = (hma) view;
            if (i == 0) {
                a52 a52Var = (a52) O(S(i3), Q(i3));
                int i6 = a52Var.a;
                if (i6 != 0) {
                    hmaVar.d(a52Var.b, a52Var.c, null, null, i6, false);
                } else {
                    hmaVar.d(a52Var.b, a52Var.c, a52Var.d.toUpperCase().substring(0, Math.min(a52Var.d.length(), 4)), a52Var.e, 0, false);
                }
                File file = a52Var.f;
                h52 h52Var = this.Y;
                if (file != null) {
                    hmaVar.b(h52Var.g0.containsKey(file.toString()), !h52Var.j0);
                    return;
                } else {
                    hmaVar.b(false, !h52Var.j0);
                    return;
                }
            }
            int i7 = i - 1;
            if (i7 != 0 || !this.s.isEmpty()) {
                i3--;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList2 != null) {
                k97 k97Var = (k97) arrayList2.get(i3);
                boolean z2 = hmaVar.getMessage() != null && hmaVar.getMessage().f1() == k97Var.f1();
                if (i3 != arrayList2.size() - 1 || (i7 == arrayList.size() - 1 && this.T)) {
                    z = true;
                }
                hmaVar.c(k97Var, z);
                hmaVar.getViewTreeObserver().addOnPreDrawListener(new f52(this, hmaVar, k97Var, z2, (byte) 0));
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        h52 h52Var = this.Y;
        z42 z42Var = h52Var.M;
        v42 v42Var = h52Var.K;
        kz1 kz1Var = this.x;
        if (kz1Var != null) {
            ul.r(kz1Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (v42Var.getAdapter() != z42Var) {
                v42Var.setAdapter(z42Var);
            }
            f();
        } else {
            kz1 kz1Var2 = new kz1(this, str, (byte) 14);
            this.x = kz1Var2;
            ul.f3(kz1Var2, 300L);
        }
        if (h52Var.l0 || !z42Var.f.isEmpty()) {
            return;
        }
        int i = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            ArrayList arrayList = this.S;
            if (i >= arrayList.size()) {
                Z(j2, j3, j4, zk4.l3[2], str, z);
                return;
            }
            xk4 xk4Var = (xk4) arrayList.get(i);
            byte b = xk4Var.d;
            if (b == 4) {
                TLObject tLObject = xk4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if (tLObject instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) tLObject).id;
                }
                j2 = j;
            } else if (b == 6) {
                vk4 vk4Var = xk4Var.g;
                j3 = vk4Var.b;
                j4 = vk4Var.c;
            }
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [b52, java.lang.Runnable] */
    public final void Z(final long j, final long j2, final long j3, xk4 xk4Var, final String str, boolean z) {
        h52 h52Var = this.Y;
        v42 v42Var = h52Var.K;
        u42 u42Var = h52Var.a0;
        Locale locale = Locale.ENGLISH;
        final String str2 = j + j2 + j3 + ((int) xk4Var.d) + str;
        String str3 = this.J;
        final boolean z2 = str3 != null && str3.equals(str2);
        boolean z3 = !z2 && z;
        this.E = xk4Var;
        this.y = j;
        this.F = j2;
        this.G = j3;
        b52 b52Var = this.w;
        if (b52Var != null) {
            ul.r(b52Var);
        }
        p1 p1Var = this.X;
        ul.r(p1Var);
        if (z2 && z) {
            return;
        }
        ArrayList arrayList = this.N;
        ArrayList arrayList2 = this.M;
        ArrayList arrayList3 = this.O;
        if (z3) {
            arrayList3.clear();
            this.Q.clear();
            this.R.clear();
            this.T = true;
            u42Var.setVisibility(0);
            f();
            this.U++;
            if (v42Var.getPinnedHeader() != null) {
                v42Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.T = true;
        f();
        if (!z2) {
            p1Var.run();
            u42Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.U;
        this.U = i;
        final k5 a = k5.a(uic.t0);
        ?? r0 = new Runnable() { // from class: b52
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                k5 k5Var;
                int i2;
                long j4;
                final ArrayList arrayList4;
                long j5;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal;
                k5 k5Var2 = a;
                int i3 = k5Var2.a;
                final g52 g52Var = g52.this;
                ArrayList arrayList5 = g52Var.O;
                final long j6 = j;
                final String str4 = str;
                final long j7 = j2;
                long j8 = j3;
                final boolean z4 = z2;
                if (j6 != 0) {
                    TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                    tL_messages_search.q = str4;
                    tL_messages_search.limit = 20;
                    tL_messages_search.filter = g52Var.E.e;
                    tL_messages_search.peer = qh7.s1(i3).j1(j6);
                    if (j7 > 0) {
                        tL_messages_search.min_date = (int) (j7 / 1000);
                    }
                    if (j8 > 0) {
                        tL_messages_search.max_date = (int) (j8 / 1000);
                    }
                    if (z4 && str4.equals(g52Var.K) && !arrayList5.isEmpty()) {
                        tL_messages_search.offset_id = ((k97) f10.g(1, arrayList5)).f1();
                    } else {
                        tL_messages_search.offset_id = 0;
                    }
                    k5Var = k5Var2;
                    arrayList4 = null;
                    tL_messages_searchGlobal = tL_messages_search;
                } else {
                    if (TextUtils.isEmpty(str4)) {
                        k5Var = k5Var2;
                        i2 = 20;
                        j4 = j8;
                        arrayList4 = null;
                    } else {
                        ArrayList arrayList6 = new ArrayList();
                        j4 = j8;
                        k5Var = k5Var2;
                        i2 = 20;
                        gk7.a0(i3).N0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i2;
                    tL_messages_searchGlobal2.q = str4;
                    tL_messages_searchGlobal2.filter = g52Var.E.e;
                    if (j7 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                    }
                    if (j4 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j4 / 1000);
                    }
                    if (z4 && str4.equals(g52Var.K) && !arrayList5.isEmpty()) {
                        k97 k97Var = (k97) f10.g(1, arrayList5);
                        tL_messages_searchGlobal2.offset_id = k97Var.f1();
                        tL_messages_searchGlobal2.offset_rate = g52Var.H;
                        TLRPC.Peer peer = k97Var.k.peer_id;
                        long j9 = peer.channel_id;
                        if (j9 == 0) {
                            j9 = peer.chat_id;
                            if (j9 == 0) {
                                j5 = peer.user_id;
                                tL_messages_searchGlobal2.offset_peer = qh7.s1(i3).j1(j5);
                                tL_messages_searchGlobal = tL_messages_searchGlobal2;
                            }
                        }
                        j5 = -j9;
                        tL_messages_searchGlobal2.offset_peer = qh7.s1(i3).j1(j5);
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    } else {
                        tL_messages_searchGlobal2.offset_rate = 0;
                        tL_messages_searchGlobal2.offset_id = 0;
                        tL_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
                g52Var.K = str4;
                g52Var.J = str2;
                final ArrayList arrayList7 = new ArrayList();
                zk4.I1(g52Var.K, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i4 = i;
                final k5 k5Var3 = k5Var;
                connectionsManager.sendRequest(tL_messages_searchGlobal, new RequestDelegate() { // from class: c52
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList8 = new ArrayList();
                        k5 k5Var4 = k5Var3;
                        String str5 = str4;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            int size = messages_messages.messages.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                k97 k97Var2 = new k97(k5Var4.a, messages_messages.messages.get(i5), false, true);
                                k97Var2.L5(str5, true);
                                arrayList8.add(k97Var2);
                            }
                        }
                        ul.e3(new lh1(g52.this, i4, tL_error, tLObject, k5Var4, z4, str5, arrayList8, j6, j7, arrayList4, arrayList7));
                    }
                });
            }
        };
        this.w = r0;
        ul.f3(r0, (!z2 || arrayList3.isEmpty()) ? 350L : 0L);
        h52Var.V.setViewType(3);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        boolean z2;
        AnimatorSet animatorSet;
        h52 h52Var = this.Y;
        zk4 zk4Var = h52Var.T;
        int i = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList3 = this.S;
            if (i >= arrayList3.size()) {
                break;
            }
            if (((xk4) arrayList3.get(i)).a()) {
                z3 = true;
            } else if (((xk4) arrayList3.get(i)).d == 4) {
                z4 = true;
            } else if (((xk4) arrayList3.get(i)).d == 6) {
                z5 = true;
            }
            i++;
        }
        boolean z6 = ((arrayList == null || arrayList.isEmpty()) && (arrayList2 == null || arrayList2.isEmpty())) ? false : true;
        if ((z3 || z6 || !z) && z6) {
            if (arrayList == null || arrayList.isEmpty() || z4) {
                arrayList = null;
            }
            if (arrayList2 == null || arrayList2.isEmpty() || z5) {
                arrayList2 = null;
            }
            if (arrayList != null || arrayList2 != null) {
                zk4Var.K1(arrayList, arrayList2, false);
                z2 = true;
                if (!z2) {
                    zk4Var.K1(null, null, false);
                }
                zk4Var.setEnabled(z2);
                Object tag = zk4Var.getTag();
                if (z2) {
                    if (tag == null) {
                        return;
                    }
                } else if (tag != null) {
                    return;
                }
                zk4Var.setTag(z2 ? 1 : null);
                animatorSet = h52Var.U;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z2) {
                    zk4Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                h52Var.U = animatorSet2;
                v42 v42Var = h52Var.K;
                Property property = View.TRANSLATION_Y;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(v42Var, (Property<v42, Float>) property, !z2 ? ul.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(zk4Var, (Property<zk4, Float>) property, !z2 ? 0.0f : -ul.M(44.0f)), ObjectAnimator.ofFloat(h52Var.V, (Property<wn4, Float>) property, !z2 ? ul.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(h52Var.a0, (Property<u42, Float>) property, z2 ? ul.M(44.0f) : 0.0f));
                h52Var.U.addListener(new f91((Object) this, (byte) 17));
                h52Var.U.setInterpolator(n63.g);
                h52Var.U.setDuration(180L);
                h52Var.U.start();
            }
        }
        z2 = false;
        if (!z2) {
        }
        zk4Var.setEnabled(z2);
        Object tag2 = zk4Var.getTag();
        if (z2) {
        }
        zk4Var.setTag(z2 ? 1 : null);
        animatorSet = h52Var.U;
        if (animatorSet != null) {
        }
        if (z2) {
        }
        AnimatorSet animatorSet22 = new AnimatorSet();
        h52Var.U = animatorSet22;
        v42 v42Var2 = h52Var.K;
        Property property2 = View.TRANSLATION_Y;
        animatorSet22.playTogether(ObjectAnimator.ofFloat(v42Var2, (Property<v42, Float>) property2, !z2 ? ul.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(zk4Var, (Property<zk4, Float>) property2, !z2 ? 0.0f : -ul.M(44.0f)), ObjectAnimator.ofFloat(h52Var.V, (Property<wn4, Float>) property2, !z2 ? ul.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(h52Var.a0, (Property<u42, Float>) property2, z2 ? ul.M(44.0f) : 0.0f));
        h52Var.U.addListener(new f91((Object) this, (byte) 17));
        h52Var.U.setInterpolator(n63.g);
        h52Var.U.setDuration(180L);
        h52Var.U.start();
    }

    @Override // xd9, ie9
    public final void f() {
        X(false);
        this.Y.l0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ie9
    public final ef9 x(ViewGroup viewGroup, int i) {
        w95 w95Var;
        View view;
        nvb nvbVar = this.Y.c;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    wn4 wn4Var = new wn4(context, nvbVar);
                    wn4Var.setViewType(3);
                    wn4Var.setIsSingleCell(true);
                    w95Var = wn4Var;
                } else if (i != 4) {
                    view = new View(context);
                    view.setTag(-33024);
                    return ez6.h(view, view, -1, -2);
                }
            }
            hma hmaVar = new hma(i == 1 ? 1 : 2, nvbVar, context);
            hmaVar.setDrawDownloadIcon(false);
            view = hmaVar;
            return ez6.h(view, view, -1, -2);
        }
        w95Var = new w95(context, nvbVar);
        view = w95Var;
        return ez6.h(view, view, -1, -2);
    }
}
