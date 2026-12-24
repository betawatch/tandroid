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
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f72 extends po9 {
    public nq4 H;
    public long I;
    public long J;
    public int K;
    public String M;
    public String N;
    public String O;
    public boolean W;
    public int X;
    public boolean Z;
    public final /* synthetic */ g72 b0;
    public final Context r;
    public a72 w;
    public c12 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final op4 L = new op4(0, 0);
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public final ArrayList R = new ArrayList();
    public final SparseArray S = new SparseArray();
    public final ArrayList T = new ArrayList();
    public final HashMap U = new HashMap();
    public final ArrayList V = new ArrayList();
    public final rp Y = new rp((int[]) null);
    public final o1 a0 = new o1(this, 17);

    public f72(g72 g72Var, Context context) {
        this.b0 = g72Var;
        this.r = context;
    }

    @Override // co9
    public final String F(int i) {
        return null;
    }

    @Override // co9
    public final void G(uo9 uo9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // po9
    public final int M(int i) {
        if (i == 0) {
            return this.s.size();
        }
        int i2 = i - 1;
        ArrayList arrayList = this.T;
        int i3 = 1;
        if (i2 >= arrayList.size()) {
            return 1;
        }
        ArrayList arrayList2 = (ArrayList) this.U.get(arrayList.get(i2));
        if (arrayList2 == null) {
            return 0;
        }
        int size = arrayList2.size();
        if (i2 == 0 && this.s.isEmpty()) {
            i3 = 0;
        }
        return size + i3;
    }

    @Override // po9
    public final Object O(int i, int i2) {
        ArrayList arrayList;
        if (i == 0) {
            if (i2 < this.s.size()) {
                return this.s.get(i2);
            }
            return null;
        }
        int i3 = i - 1;
        ArrayList arrayList2 = this.T;
        if (i3 >= arrayList2.size() || (arrayList = (ArrayList) this.U.get(arrayList2.get(i3))) == null) {
            return null;
        }
        int i4 = i2 - ((i3 == 0 && this.s.isEmpty()) ? 0 : 1);
        if (i4 < 0 || i4 >= arrayList.size()) {
            return null;
        }
        return arrayList.get(i4);
    }

    @Override // po9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i == R() - 1) {
            return 3;
        }
        int i3 = i - 1;
        if (i3 < this.T.size()) {
            return (!(i3 == 0 && this.s.isEmpty()) && i2 == 0) ? 0 : 4;
        }
        return 2;
    }

    @Override // po9
    public final int R() {
        ArrayList arrayList = this.T;
        if (arrayList.isEmpty()) {
            return 2;
        }
        return arrayList.size() + (!this.Z ? 1 : 0) + 2;
    }

    @Override // po9
    public final View T(int i, View view) {
        h8c h8cVar = this.b0.c;
        vh5 vh5Var = (vh5) view;
        if (vh5Var == null) {
            vh5Var = new vh5(this.r, h8cVar);
            vh5Var.setBackgroundColor(l8c.u0(l8c.Y6, h8cVar) & (-218103809));
        }
        if (i == 0 || (i == 1 && this.s.isEmpty())) {
            vh5Var.setAlpha(0.0f);
            return vh5Var;
        }
        int i2 = i - 1;
        ArrayList arrayList = this.T;
        if (i2 < arrayList.size()) {
            vh5Var.setAlpha(1.0f);
            if (((ArrayList) this.U.get((String) arrayList.get(i2))) != null) {
                vh5Var.setText((i2 != 0 || this.s.isEmpty()) ? xo6.e0(((fi7) r0.get(0)).k.date, false) : xo6.M0(2131749191, null));
            }
        }
        return view;
    }

    @Override // po9
    public final void W(int i, int i2, vp9 vp9Var) {
        int i3 = i2;
        int i4 = vp9Var.f;
        View view = vp9Var.a;
        if (i4 == 2 || i4 == 3) {
            return;
        }
        HashMap hashMap = this.U;
        ArrayList arrayList = this.T;
        boolean z = false;
        if (i4 == 0) {
            int i5 = i - 1;
            if (((ArrayList) hashMap.get((String) arrayList.get(i5))) != null) {
                ((vh5) view).setText((i5 != 0 || this.s.isEmpty()) ? xo6.e0(((fi7) r3.get(0)).k.date, false) : xo6.M0(2131749191, null));
                return;
            }
            return;
        }
        if (i4 == 1 || i4 == 4) {
            aya ayaVar = (aya) view;
            if (i == 0) {
                z62 z62Var = (z62) O(S(i3), Q(i3));
                int i6 = z62Var.a;
                if (i6 != 0) {
                    ayaVar.d(z62Var.b, z62Var.c, null, null, i6, false);
                } else {
                    ayaVar.d(z62Var.b, z62Var.c, z62Var.d.toUpperCase().substring(0, Math.min(z62Var.d.length(), 4)), z62Var.e, 0, false);
                }
                File file = z62Var.f;
                g72 g72Var = this.b0;
                if (file != null) {
                    ayaVar.b(g72Var.j0.containsKey(file.toString()), !g72Var.m0);
                    return;
                } else {
                    ayaVar.b(false, !g72Var.m0);
                    return;
                }
            }
            int i7 = i - 1;
            if (i7 != 0 || !this.s.isEmpty()) {
                i3--;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList2 != null) {
                fi7 fi7Var = (fi7) arrayList2.get(i3);
                boolean z2 = ayaVar.getMessage() != null && ayaVar.getMessage().i1() == fi7Var.i1();
                if (i3 != arrayList2.size() - 1 || (i7 == arrayList.size() - 1 && this.W)) {
                    z = true;
                }
                ayaVar.c(fi7Var, z);
                ayaVar.getViewTreeObserver().addOnPreDrawListener(new e72(this, ayaVar, fi7Var, z2, (byte) 0));
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        g72 g72Var = this.b0;
        y62 y62Var = g72Var.P;
        u62 u62Var = g72Var.N;
        c12 c12Var = this.x;
        if (c12Var != null) {
            cn.r(c12Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (u62Var.getAdapter() != y62Var) {
                u62Var.setAdapter(y62Var);
            }
            f();
        } else {
            c12 c12Var2 = new c12(this, str, (byte) 15);
            this.x = c12Var2;
            cn.h3(c12Var2, 300L);
        }
        if (g72Var.o0 || !y62Var.f.isEmpty()) {
            return;
        }
        int i = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            ArrayList arrayList = this.V;
            if (i >= arrayList.size()) {
                Z(j2, j3, j4, pq4.n3[2], str, z);
                return;
            }
            nq4 nq4Var = (nq4) arrayList.get(i);
            byte b = nq4Var.d;
            if (b == 4) {
                TLObject tLObject = nq4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if (tLObject instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) tLObject).id;
                }
                j2 = j;
            } else if (b == 6) {
                lq4 lq4Var = nq4Var.g;
                j3 = lq4Var.b;
                j4 = lq4Var.c;
            }
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [a72, java.lang.Runnable] */
    public final void Z(final long j, final long j2, final long j3, nq4 nq4Var, final String str, boolean z) {
        g72 g72Var = this.b0;
        u62 u62Var = g72Var.N;
        t62 t62Var = g72Var.d0;
        Locale locale = Locale.ENGLISH;
        final String str2 = j + j2 + j3 + ((int) nq4Var.d) + str;
        String str3 = this.M;
        final boolean z2 = str3 != null && str3.equals(str2);
        boolean z3 = !z2 && z;
        this.H = nq4Var;
        this.y = j;
        this.I = j2;
        this.J = j3;
        a72 a72Var = this.w;
        if (a72Var != null) {
            cn.r(a72Var);
        }
        o1 o1Var = this.a0;
        cn.r(o1Var);
        if (z2 && z) {
            return;
        }
        ArrayList arrayList = this.Q;
        ArrayList arrayList2 = this.P;
        ArrayList arrayList3 = this.R;
        if (z3) {
            arrayList3.clear();
            this.T.clear();
            this.U.clear();
            this.W = true;
            t62Var.setVisibility(0);
            f();
            this.X++;
            if (u62Var.getPinnedHeader() != null) {
                u62Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.W = true;
        f();
        if (!z2) {
            o1Var.run();
            t62Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.X;
        this.X = i;
        final k5 a = k5.a(hwc.w0);
        ?? r0 = new Runnable() { // from class: a72
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                k5 k5Var;
                int i2;
                long j4;
                final ArrayList arrayList4;
                long j5;
                TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal;
                k5 k5Var2 = a;
                int i3 = k5Var2.a;
                final f72 f72Var = f72.this;
                ArrayList arrayList5 = f72Var.R;
                final long j6 = j;
                final String str4 = str;
                final long j7 = j2;
                long j8 = j3;
                final boolean z4 = z2;
                if (j6 != 0) {
                    TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
                    tLMethod_messages_search.q = str4;
                    tLMethod_messages_search.limit = 20;
                    tLMethod_messages_search.filter = f72Var.H.e;
                    tLMethod_messages_search.peer = pq7.v1(i3).m1(j6);
                    if (j7 > 0) {
                        tLMethod_messages_search.min_date = (int) (j7 / 1000);
                    }
                    if (j8 > 0) {
                        tLMethod_messages_search.max_date = (int) (j8 / 1000);
                    }
                    if (z4 && str4.equals(f72Var.N) && !arrayList5.isEmpty()) {
                        tLMethod_messages_search.offset_id = ((fi7) y50.g(1, arrayList5)).i1();
                    } else {
                        tLMethod_messages_search.offset_id = 0;
                    }
                    k5Var = k5Var2;
                    arrayList4 = null;
                    tLMethod_messages_searchGlobal = tLMethod_messages_search;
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
                        et7.a0(i3).P0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    }
                    TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal2 = new TLMethod_messages_searchGlobal();
                    tLMethod_messages_searchGlobal2.limit = i2;
                    tLMethod_messages_searchGlobal2.q = str4;
                    tLMethod_messages_searchGlobal2.filter = f72Var.H.e;
                    if (j7 > 0) {
                        tLMethod_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                    }
                    if (j4 > 0) {
                        tLMethod_messages_searchGlobal2.max_date = (int) (j4 / 1000);
                    }
                    if (z4 && str4.equals(f72Var.N) && !arrayList5.isEmpty()) {
                        fi7 fi7Var = (fi7) y50.g(1, arrayList5);
                        tLMethod_messages_searchGlobal2.offset_id = fi7Var.i1();
                        tLMethod_messages_searchGlobal2.offset_rate = f72Var.K;
                        TLRPC.Peer peer = fi7Var.k.peer_id;
                        long j9 = peer.channel_id;
                        if (j9 == 0) {
                            j9 = peer.chat_id;
                            if (j9 == 0) {
                                j5 = peer.user_id;
                                tLMethod_messages_searchGlobal2.offset_peer = pq7.v1(i3).m1(j5);
                                tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                            }
                        }
                        j5 = -j9;
                        tLMethod_messages_searchGlobal2.offset_peer = pq7.v1(i3).m1(j5);
                        tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                    } else {
                        tLMethod_messages_searchGlobal2.offset_rate = 0;
                        tLMethod_messages_searchGlobal2.offset_id = 0;
                        tLMethod_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                    }
                }
                f72Var.N = str4;
                f72Var.M = str2;
                final ArrayList arrayList7 = new ArrayList();
                pq4.J1(f72Var.N, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i4 = i;
                final k5 k5Var3 = k5Var;
                connectionsManager.sendRequest(tLMethod_messages_searchGlobal, new RequestDelegate() { // from class: b72
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList8 = new ArrayList();
                        k5 k5Var4 = k5Var3;
                        String str5 = str4;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            int size = messages_messages.messages.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                fi7 fi7Var2 = new fi7(k5Var4.a, messages_messages.messages.get(i5), false, true);
                                fi7Var2.Y5(str5, true);
                                arrayList8.add(fi7Var2);
                            }
                        }
                        cn.g3(new ij1(f72.this, i4, tL_error, tLObject, k5Var4, z4, str5, arrayList8, j6, j7, arrayList4, arrayList7));
                    }
                });
            }
        };
        this.w = r0;
        cn.h3(r0, (!z2 || arrayList3.isEmpty()) ? 350L : 0L);
        g72Var.b0.setViewType(3);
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
        g72 g72Var = this.b0;
        pq4 pq4Var = g72Var.W;
        int i = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList3 = this.V;
            if (i >= arrayList3.size()) {
                break;
            }
            if (((nq4) arrayList3.get(i)).a()) {
                z3 = true;
            } else if (((nq4) arrayList3.get(i)).d == 4) {
                z4 = true;
            } else if (((nq4) arrayList3.get(i)).d == 6) {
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
                pq4Var.L1(arrayList, arrayList2, false);
                z2 = true;
                if (!z2) {
                    pq4Var.L1(null, null, false);
                }
                pq4Var.setEnabled(z2);
                Object tag = pq4Var.getTag();
                if (z2) {
                    if (tag == null) {
                        return;
                    }
                } else if (tag != null) {
                    return;
                }
                pq4Var.setTag(z2 ? 1 : null);
                animatorSet = g72Var.a0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z2) {
                    pq4Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                g72Var.a0 = animatorSet2;
                u62 u62Var = g72Var.N;
                Property property = View.TRANSLATION_Y;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(u62Var, (Property<u62, Float>) property, !z2 ? cn.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(pq4Var, (Property<pq4, Float>) property, !z2 ? 0.0f : -cn.M(44.0f)), ObjectAnimator.ofFloat(g72Var.b0, (Property<pt4, Float>) property, !z2 ? cn.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(g72Var.d0, (Property<t62, Float>) property, z2 ? cn.M(44.0f) : 0.0f));
                g72Var.a0.addListener(new q01(this, (byte) 20));
                g72Var.a0.setInterpolator(m93.g);
                g72Var.a0.setDuration(180L);
                g72Var.a0.start();
            }
        }
        z2 = false;
        if (!z2) {
        }
        pq4Var.setEnabled(z2);
        Object tag2 = pq4Var.getTag();
        if (z2) {
        }
        pq4Var.setTag(z2 ? 1 : null);
        animatorSet = g72Var.a0;
        if (animatorSet != null) {
        }
        if (z2) {
        }
        AnimatorSet animatorSet22 = new AnimatorSet();
        g72Var.a0 = animatorSet22;
        u62 u62Var2 = g72Var.N;
        Property property2 = View.TRANSLATION_Y;
        animatorSet22.playTogether(ObjectAnimator.ofFloat(u62Var2, (Property<u62, Float>) property2, !z2 ? cn.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(pq4Var, (Property<pq4, Float>) property2, !z2 ? 0.0f : -cn.M(44.0f)), ObjectAnimator.ofFloat(g72Var.b0, (Property<pt4, Float>) property2, !z2 ? cn.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(g72Var.d0, (Property<t62, Float>) property2, z2 ? cn.M(44.0f) : 0.0f));
        g72Var.a0.addListener(new q01(this, (byte) 20));
        g72Var.a0.setInterpolator(m93.g);
        g72Var.a0.setDuration(180L);
        g72Var.a0.start();
    }

    @Override // po9, zo9
    public final void f() {
        X(false);
        this.b0.l0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        vh5 vh5Var;
        View view;
        h8c h8cVar = this.b0.c;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    pt4 pt4Var = new pt4(context, h8cVar);
                    pt4Var.setViewType(3);
                    pt4Var.setIsSingleCell(true);
                    vh5Var = pt4Var;
                } else if (i != 4) {
                    view = new View(context);
                    view.setTag(-33024);
                    return yz6.g(view, view, -1, -2);
                }
            }
            aya ayaVar = new aya(i == 1 ? 1 : 2, h8cVar, context);
            ayaVar.setDrawDownloadIcon(false);
            view = ayaVar;
            return yz6.g(view, view, -1, -2);
        }
        vh5Var = new vh5(context, h8cVar);
        view = vh5Var;
        return yz6.g(view, view, -1, -2);
    }
}
