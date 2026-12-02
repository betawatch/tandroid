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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class b52 extends hc9 {
    public kk4 E;
    public long F;
    public long G;
    public int H;
    public String J;
    public String K;
    public String L;
    public boolean T;
    public int U;
    public boolean W;
    public final /* synthetic */ c52 Y;
    public final Context r;
    public w42 w;
    public fz1 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final mj4 I = new mj4(0, 0);
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public final ArrayList O = new ArrayList();
    public final SparseArray P = new SparseArray();
    public final ArrayList Q = new ArrayList();
    public final HashMap R = new HashMap();
    public final ArrayList S = new ArrayList();
    public final bo V = new bo((int[]) null);
    public final p1 X = new p1(this, 17);

    public b52(c52 c52Var, Context context) {
        this.Y = c52Var;
        this.r = context;
    }

    @Override // ub9
    public final String F(int i) {
        return null;
    }

    @Override // ub9
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // hc9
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

    @Override // hc9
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

    @Override // hc9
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

    @Override // hc9
    public final int R() {
        ArrayList arrayList = this.Q;
        if (arrayList.isEmpty()) {
            return 2;
        }
        return arrayList.size() + (!this.W ? 1 : 0) + 2;
    }

    @Override // hc9
    public final View T(int i, View view) {
        stb stbVar = this.Y.c;
        h95 h95Var = (h95) view;
        if (h95Var == null) {
            h95Var = new h95(this.r, stbVar);
            h95Var.setBackgroundColor(xtb.v0(xtb.e7, stbVar) & (-218103809));
        }
        if (i == 0 || (i == 1 && this.s.isEmpty())) {
            h95Var.setAlpha(0.0f);
            return h95Var;
        }
        int i2 = i - 1;
        ArrayList arrayList = this.Q;
        if (i2 < arrayList.size()) {
            h95Var.setAlpha(1.0f);
            if (((ArrayList) this.R.get((String) arrayList.get(i2))) != null) {
                h95Var.setText((i2 != 0 || this.s.isEmpty()) ? pf6.e0(((t87) r0.get(0)).k.date, false) : pf6.M0(2131749298, null));
            }
        }
        return view;
    }

    @Override // hc9
    public final void W(int i, int i2, pd9 pd9Var) {
        int i3 = i2;
        int i4 = pd9Var.f;
        View view = pd9Var.a;
        if (i4 == 2 || i4 == 3) {
            return;
        }
        HashMap hashMap = this.R;
        ArrayList arrayList = this.Q;
        boolean z = false;
        if (i4 == 0) {
            int i5 = i - 1;
            if (((ArrayList) hashMap.get((String) arrayList.get(i5))) != null) {
                ((h95) view).setText((i5 != 0 || this.s.isEmpty()) ? pf6.e0(((t87) r3.get(0)).k.date, false) : pf6.M0(2131749298, null));
                return;
            }
            return;
        }
        if (i4 == 1 || i4 == 4) {
            oka okaVar = (oka) view;
            if (i == 0) {
                v42 v42Var = (v42) O(S(i3), Q(i3));
                int i6 = v42Var.a;
                if (i6 != 0) {
                    okaVar.d(v42Var.b, v42Var.c, null, null, i6, false);
                } else {
                    okaVar.d(v42Var.b, v42Var.c, v42Var.d.toUpperCase().substring(0, Math.min(v42Var.d.length(), 4)), v42Var.e, 0, false);
                }
                File file = v42Var.f;
                c52 c52Var = this.Y;
                if (file != null) {
                    okaVar.b(c52Var.g0.containsKey(file.toString()), !c52Var.j0);
                    return;
                } else {
                    okaVar.b(false, !c52Var.j0);
                    return;
                }
            }
            int i7 = i - 1;
            if (i7 != 0 || !this.s.isEmpty()) {
                i3--;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList2 != null) {
                t87 t87Var = (t87) arrayList2.get(i3);
                boolean z2 = okaVar.getMessage() != null && okaVar.getMessage().e1() == t87Var.e1();
                if (i3 != arrayList2.size() - 1 || (i7 == arrayList.size() - 1 && this.T)) {
                    z = true;
                }
                okaVar.c(t87Var, z);
                okaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, okaVar, t87Var, z2, (byte) 0));
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        c52 c52Var = this.Y;
        u42 u42Var = c52Var.M;
        q42 q42Var = c52Var.K;
        fz1 fz1Var = this.x;
        if (fz1Var != null) {
            ol.r(fz1Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (q42Var.getAdapter() != u42Var) {
                q42Var.setAdapter(u42Var);
            }
            f();
        } else {
            fz1 fz1Var2 = new fz1(this, str, (byte) 14);
            this.x = fz1Var2;
            ol.e3(fz1Var2, 300L);
        }
        if (c52Var.l0 || !u42Var.f.isEmpty()) {
            return;
        }
        int i = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            ArrayList arrayList = this.S;
            if (i >= arrayList.size()) {
                Z(j2, j3, j4, mk4.k3[2], str, z);
                return;
            }
            kk4 kk4Var = (kk4) arrayList.get(i);
            byte b = kk4Var.d;
            if (b == 4) {
                TLObject tLObject = kk4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if (tLObject instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) tLObject).id;
                }
                j2 = j;
            } else if (b == 6) {
                ik4 ik4Var = kk4Var.g;
                j3 = ik4Var.b;
                j4 = ik4Var.c;
            }
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Runnable, w42] */
    public final void Z(final long j, final long j2, final long j3, kk4 kk4Var, final String str, boolean z) {
        c52 c52Var = this.Y;
        q42 q42Var = c52Var.K;
        p42 p42Var = c52Var.a0;
        Locale locale = Locale.ENGLISH;
        final String str2 = j + j2 + j3 + ((int) kk4Var.d) + str;
        String str3 = this.J;
        final boolean z2 = str3 != null && str3.equals(str2);
        boolean z3 = !z2 && z;
        this.E = kk4Var;
        this.y = j;
        this.F = j2;
        this.G = j3;
        w42 w42Var = this.w;
        if (w42Var != null) {
            ol.r(w42Var);
        }
        p1 p1Var = this.X;
        ol.r(p1Var);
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
            p42Var.setVisibility(0);
            f();
            this.U++;
            if (q42Var.getPinnedHeader() != null) {
                q42Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.T = true;
        f();
        if (!z2) {
            p1Var.run();
            p42Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.U;
        this.U = i;
        final k5 a = k5.a(ygc.t0);
        ?? r0 = new Runnable() { // from class: w42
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
                final b52 b52Var = b52.this;
                ArrayList arrayList5 = b52Var.O;
                final long j6 = j;
                final String str4 = str;
                final long j7 = j2;
                long j8 = j3;
                final boolean z4 = z2;
                if (j6 != 0) {
                    TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                    tL_messages_search.q = str4;
                    tL_messages_search.limit = 20;
                    tL_messages_search.filter = b52Var.E.e;
                    tL_messages_search.peer = zg7.s1(i3).j1(j6);
                    if (j7 > 0) {
                        tL_messages_search.min_date = (int) (j7 / 1000);
                    }
                    if (j8 > 0) {
                        tL_messages_search.max_date = (int) (j8 / 1000);
                    }
                    if (z4 && str4.equals(b52Var.K) && !arrayList5.isEmpty()) {
                        tL_messages_search.offset_id = ((t87) z00.g(1, arrayList5)).e1();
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
                        pj7.a0(i3).M0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i2;
                    tL_messages_searchGlobal2.q = str4;
                    tL_messages_searchGlobal2.filter = b52Var.E.e;
                    if (j7 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                    }
                    if (j4 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j4 / 1000);
                    }
                    if (z4 && str4.equals(b52Var.K) && !arrayList5.isEmpty()) {
                        t87 t87Var = (t87) z00.g(1, arrayList5);
                        tL_messages_searchGlobal2.offset_id = t87Var.e1();
                        tL_messages_searchGlobal2.offset_rate = b52Var.H;
                        TLRPC.Peer peer = t87Var.k.peer_id;
                        long j9 = peer.channel_id;
                        if (j9 == 0) {
                            j9 = peer.chat_id;
                            if (j9 == 0) {
                                j5 = peer.user_id;
                                tL_messages_searchGlobal2.offset_peer = zg7.s1(i3).j1(j5);
                                tL_messages_searchGlobal = tL_messages_searchGlobal2;
                            }
                        }
                        j5 = -j9;
                        tL_messages_searchGlobal2.offset_peer = zg7.s1(i3).j1(j5);
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    } else {
                        tL_messages_searchGlobal2.offset_rate = 0;
                        tL_messages_searchGlobal2.offset_id = 0;
                        tL_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
                b52Var.K = str4;
                b52Var.J = str2;
                final ArrayList arrayList7 = new ArrayList();
                mk4.I1(b52Var.K, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i4 = i;
                final k5 k5Var3 = k5Var;
                connectionsManager.sendRequest(tL_messages_searchGlobal, new RequestDelegate() { // from class: x42
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList8 = new ArrayList();
                        k5 k5Var4 = k5Var3;
                        String str5 = str4;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            int size = messages_messages.messages.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                t87 t87Var2 = new t87(k5Var4.a, messages_messages.messages.get(i5), false, true);
                                t87Var2.K5(str5, true);
                                arrayList8.add(t87Var2);
                            }
                        }
                        ol.d3(new fh1(b52.this, i4, tL_error, tLObject, k5Var4, z4, str5, arrayList8, j6, j7, arrayList4, arrayList7));
                    }
                });
            }
        };
        this.w = r0;
        ol.e3(r0, (!z2 || arrayList3.isEmpty()) ? 350L : 0L);
        c52Var.V.setViewType(3);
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
        c52 c52Var = this.Y;
        mk4 mk4Var = c52Var.T;
        int i = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList3 = this.S;
            if (i >= arrayList3.size()) {
                break;
            }
            if (((kk4) arrayList3.get(i)).a()) {
                z3 = true;
            } else if (((kk4) arrayList3.get(i)).d == 4) {
                z4 = true;
            } else if (((kk4) arrayList3.get(i)).d == 6) {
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
                mk4Var.K1(arrayList, arrayList2, false);
                z2 = true;
                if (!z2) {
                    mk4Var.K1(null, null, false);
                }
                mk4Var.setEnabled(z2);
                Object tag = mk4Var.getTag();
                if (z2) {
                    if (tag == null) {
                        return;
                    }
                } else if (tag != null) {
                    return;
                }
                mk4Var.setTag(z2 ? 1 : null);
                animatorSet = c52Var.U;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z2) {
                    mk4Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                c52Var.U = animatorSet2;
                q42 q42Var = c52Var.K;
                Property property = View.TRANSLATION_Y;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(q42Var, (Property<q42, Float>) property, !z2 ? ol.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(mk4Var, (Property<mk4, Float>) property, !z2 ? 0.0f : -ol.M(44.0f)), ObjectAnimator.ofFloat(c52Var.V, (Property<ln4, Float>) property, !z2 ? ol.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(c52Var.a0, (Property<p42, Float>) property, z2 ? ol.M(44.0f) : 0.0f));
                c52Var.U.addListener(new z81((Object) this, (byte) 17));
                c52Var.U.setInterpolator(j63.g);
                c52Var.U.setDuration(180L);
                c52Var.U.start();
            }
        }
        z2 = false;
        if (!z2) {
        }
        mk4Var.setEnabled(z2);
        Object tag2 = mk4Var.getTag();
        if (z2) {
        }
        mk4Var.setTag(z2 ? 1 : null);
        animatorSet = c52Var.U;
        if (animatorSet != null) {
        }
        if (z2) {
        }
        AnimatorSet animatorSet22 = new AnimatorSet();
        c52Var.U = animatorSet22;
        q42 q42Var2 = c52Var.K;
        Property property2 = View.TRANSLATION_Y;
        animatorSet22.playTogether(ObjectAnimator.ofFloat(q42Var2, (Property<q42, Float>) property2, !z2 ? ol.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(mk4Var, (Property<mk4, Float>) property2, !z2 ? 0.0f : -ol.M(44.0f)), ObjectAnimator.ofFloat(c52Var.V, (Property<ln4, Float>) property2, !z2 ? ol.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(c52Var.a0, (Property<p42, Float>) property2, z2 ? ol.M(44.0f) : 0.0f));
        c52Var.U.addListener(new z81((Object) this, (byte) 17));
        c52Var.U.setInterpolator(j63.g);
        c52Var.U.setDuration(180L);
        c52Var.U.start();
    }

    @Override // hc9, sc9
    public final void f() {
        X(false);
        this.Y.l0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        h95 h95Var;
        View view;
        stb stbVar = this.Y.c;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ln4 ln4Var = new ln4(context, stbVar);
                    ln4Var.setViewType(3);
                    ln4Var.setIsSingleCell(true);
                    h95Var = ln4Var;
                } else if (i != 4) {
                    view = new View(context);
                    view.setTag(-33024);
                    return ny6.h(view, view, -1, -2);
                }
            }
            oka okaVar = new oka(i == 1 ? 1 : 2, stbVar, context);
            okaVar.setDrawDownloadIcon(false);
            view = okaVar;
            return ny6.h(view, view, -1, -2);
        }
        h95Var = new h95(context, stbVar);
        view = h95Var;
        return ny6.h(view, view, -1, -2);
    }
}
