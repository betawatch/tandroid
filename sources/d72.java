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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d72 extends pn9 {
    public lq4 H;
    public long I;
    public long J;
    public int K;
    public String M;
    public String N;
    public String O;
    public boolean W;
    public int X;
    public boolean Z;
    public final /* synthetic */ e72 b0;
    public final Context r;
    public y62 w;
    public a12 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final mp4 L = new mp4(0, 0);
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public final ArrayList R = new ArrayList();
    public final SparseArray S = new SparseArray();
    public final ArrayList T = new ArrayList();
    public final HashMap U = new HashMap();
    public final ArrayList V = new ArrayList();
    public final rp Y = new rp((int[]) null);
    public final o1 a0 = new o1(this, 17);

    public d72(e72 e72Var, Context context) {
        this.b0 = e72Var;
        this.r = context;
    }

    @Override // cn9
    public final String F(int i) {
        return null;
    }

    @Override // cn9
    public final void G(un9 un9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // pn9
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

    @Override // pn9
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

    @Override // pn9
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

    @Override // pn9
    public final int R() {
        ArrayList arrayList = this.T;
        if (arrayList.isEmpty()) {
            return 2;
        }
        return arrayList.size() + (!this.Z ? 1 : 0) + 2;
    }

    @Override // pn9
    public final View T(int i, View view) {
        z6c z6cVar = this.b0.c;
        rh5 rh5Var = (rh5) view;
        if (rh5Var == null) {
            rh5Var = new rh5(this.r, z6cVar);
            rh5Var.setBackgroundColor(d7c.u0(d7c.Y6, z6cVar) & (-218103809));
        }
        if (i == 0 || (i == 1 && this.s.isEmpty())) {
            rh5Var.setAlpha(0.0f);
            return rh5Var;
        }
        int i2 = i - 1;
        ArrayList arrayList = this.T;
        if (i2 < arrayList.size()) {
            rh5Var.setAlpha(1.0f);
            if (((ArrayList) this.U.get((String) arrayList.get(i2))) != null) {
                rh5Var.setText((i2 != 0 || this.s.isEmpty()) ? uo6.e0(((qh7) r0.get(0)).k.date, false) : uo6.M0(2131749194, null));
            }
        }
        return view;
    }

    @Override // pn9
    public final void W(int i, int i2, vo9 vo9Var) {
        int i3 = i2;
        int i4 = vo9Var.f;
        View view = vo9Var.a;
        if (i4 == 2 || i4 == 3) {
            return;
        }
        HashMap hashMap = this.U;
        ArrayList arrayList = this.T;
        boolean z = false;
        if (i4 == 0) {
            int i5 = i - 1;
            if (((ArrayList) hashMap.get((String) arrayList.get(i5))) != null) {
                ((rh5) view).setText((i5 != 0 || this.s.isEmpty()) ? uo6.e0(((qh7) r3.get(0)).k.date, false) : uo6.M0(2131749194, null));
                return;
            }
            return;
        }
        if (i4 == 1 || i4 == 4) {
            zwa zwaVar = (zwa) view;
            if (i == 0) {
                x62 x62Var = (x62) O(S(i3), Q(i3));
                int i6 = x62Var.a;
                if (i6 != 0) {
                    zwaVar.d(x62Var.b, x62Var.c, null, null, i6, false);
                } else {
                    zwaVar.d(x62Var.b, x62Var.c, x62Var.d.toUpperCase().substring(0, Math.min(x62Var.d.length(), 4)), x62Var.e, 0, false);
                }
                File file = x62Var.f;
                e72 e72Var = this.b0;
                if (file != null) {
                    zwaVar.b(e72Var.j0.containsKey(file.toString()), !e72Var.m0);
                    return;
                } else {
                    zwaVar.b(false, !e72Var.m0);
                    return;
                }
            }
            int i7 = i - 1;
            if (i7 != 0 || !this.s.isEmpty()) {
                i3--;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList2 != null) {
                qh7 qh7Var = (qh7) arrayList2.get(i3);
                boolean z2 = zwaVar.getMessage() != null && zwaVar.getMessage().i1() == qh7Var.i1();
                if (i3 != arrayList2.size() - 1 || (i7 == arrayList.size() - 1 && this.W)) {
                    z = true;
                }
                zwaVar.c(qh7Var, z);
                zwaVar.getViewTreeObserver().addOnPreDrawListener(new c72(this, zwaVar, qh7Var, z2, (byte) 0));
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        e72 e72Var = this.b0;
        w62 w62Var = e72Var.P;
        s62 s62Var = e72Var.N;
        a12 a12Var = this.x;
        if (a12Var != null) {
            cn.r(a12Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (s62Var.getAdapter() != w62Var) {
                s62Var.setAdapter(w62Var);
            }
            f();
        } else {
            a12 a12Var2 = new a12(this, str, (byte) 15);
            this.x = a12Var2;
            cn.h3(a12Var2, 300L);
        }
        if (e72Var.o0 || !w62Var.f.isEmpty()) {
            return;
        }
        int i = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            ArrayList arrayList = this.V;
            if (i >= arrayList.size()) {
                Z(j2, j3, j4, nq4.n3[2], str, z);
                return;
            }
            lq4 lq4Var = (lq4) arrayList.get(i);
            byte b = lq4Var.d;
            if (b == 4) {
                TLObject tLObject = lq4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if (tLObject instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) tLObject).id;
                }
                j2 = j;
            } else if (b == 6) {
                jq4 jq4Var = lq4Var.g;
                j3 = jq4Var.b;
                j4 = jq4Var.c;
            }
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Runnable, y62] */
    public final void Z(final long j, final long j2, final long j3, lq4 lq4Var, final String str, boolean z) {
        e72 e72Var = this.b0;
        s62 s62Var = e72Var.N;
        r62 r62Var = e72Var.d0;
        Locale locale = Locale.ENGLISH;
        final String str2 = j + j2 + j3 + ((int) lq4Var.d) + str;
        String str3 = this.M;
        final boolean z2 = str3 != null && str3.equals(str2);
        boolean z3 = !z2 && z;
        this.H = lq4Var;
        this.y = j;
        this.I = j2;
        this.J = j3;
        y62 y62Var = this.w;
        if (y62Var != null) {
            cn.r(y62Var);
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
            r62Var.setVisibility(0);
            f();
            this.X++;
            if (s62Var.getPinnedHeader() != null) {
                s62Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.W = true;
        f();
        if (!z2) {
            o1Var.run();
            r62Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.X;
        this.X = i;
        final k5 a = k5.a(yuc.w0);
        ?? r0 = new Runnable() { // from class: y62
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
                final d72 d72Var = d72.this;
                ArrayList arrayList5 = d72Var.R;
                final long j6 = j;
                final String str4 = str;
                final long j7 = j2;
                long j8 = j3;
                final boolean z4 = z2;
                if (j6 != 0) {
                    TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
                    tLMethod_messages_search.q = str4;
                    tLMethod_messages_search.limit = 20;
                    tLMethod_messages_search.filter = d72Var.H.e;
                    tLMethod_messages_search.peer = cq7.w1(i3).n1(j6);
                    if (j7 > 0) {
                        tLMethod_messages_search.min_date = (int) (j7 / 1000);
                    }
                    if (j8 > 0) {
                        tLMethod_messages_search.max_date = (int) (j8 / 1000);
                    }
                    if (z4 && str4.equals(d72Var.N) && !arrayList5.isEmpty()) {
                        tLMethod_messages_search.offset_id = ((qh7) y50.g(1, arrayList5)).i1();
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
                        qs7.a0(i3).P0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    }
                    TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal2 = new TLMethod_messages_searchGlobal();
                    tLMethod_messages_searchGlobal2.limit = i2;
                    tLMethod_messages_searchGlobal2.q = str4;
                    tLMethod_messages_searchGlobal2.filter = d72Var.H.e;
                    if (j7 > 0) {
                        tLMethod_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                    }
                    if (j4 > 0) {
                        tLMethod_messages_searchGlobal2.max_date = (int) (j4 / 1000);
                    }
                    if (z4 && str4.equals(d72Var.N) && !arrayList5.isEmpty()) {
                        qh7 qh7Var = (qh7) y50.g(1, arrayList5);
                        tLMethod_messages_searchGlobal2.offset_id = qh7Var.i1();
                        tLMethod_messages_searchGlobal2.offset_rate = d72Var.K;
                        TLRPC.Peer peer = qh7Var.k.peer_id;
                        long j9 = peer.channel_id;
                        if (j9 == 0) {
                            j9 = peer.chat_id;
                            if (j9 == 0) {
                                j5 = peer.user_id;
                                tLMethod_messages_searchGlobal2.offset_peer = cq7.w1(i3).n1(j5);
                                tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                            }
                        }
                        j5 = -j9;
                        tLMethod_messages_searchGlobal2.offset_peer = cq7.w1(i3).n1(j5);
                        tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                    } else {
                        tLMethod_messages_searchGlobal2.offset_rate = 0;
                        tLMethod_messages_searchGlobal2.offset_id = 0;
                        tLMethod_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                    }
                }
                d72Var.N = str4;
                d72Var.M = str2;
                final ArrayList arrayList7 = new ArrayList();
                nq4.K1(d72Var.N, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i4 = i;
                final k5 k5Var3 = k5Var;
                connectionsManager.sendRequest(tLMethod_messages_searchGlobal, new RequestDelegate() { // from class: z62
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList8 = new ArrayList();
                        k5 k5Var4 = k5Var3;
                        String str5 = str4;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            int size = messages_messages.messages.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                qh7 qh7Var2 = new qh7(k5Var4.a, messages_messages.messages.get(i5), false, true);
                                qh7Var2.Y5(str5, true);
                                arrayList8.add(qh7Var2);
                            }
                        }
                        cn.g3(new gj1(d72.this, i4, tL_error, tLObject, k5Var4, z4, str5, arrayList8, j6, j7, arrayList4, arrayList7));
                    }
                });
            }
        };
        this.w = r0;
        cn.h3(r0, (!z2 || arrayList3.isEmpty()) ? 350L : 0L);
        e72Var.b0.setViewType(3);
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
        e72 e72Var = this.b0;
        nq4 nq4Var = e72Var.W;
        int i = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList3 = this.V;
            if (i >= arrayList3.size()) {
                break;
            }
            if (((lq4) arrayList3.get(i)).a()) {
                z3 = true;
            } else if (((lq4) arrayList3.get(i)).d == 4) {
                z4 = true;
            } else if (((lq4) arrayList3.get(i)).d == 6) {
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
                nq4Var.M1(arrayList, arrayList2, false);
                z2 = true;
                if (!z2) {
                    nq4Var.M1(null, null, false);
                }
                nq4Var.setEnabled(z2);
                Object tag = nq4Var.getTag();
                if (z2) {
                    if (tag == null) {
                        return;
                    }
                } else if (tag != null) {
                    return;
                }
                nq4Var.setTag(z2 ? 1 : null);
                animatorSet = e72Var.a0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z2) {
                    nq4Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                e72Var.a0 = animatorSet2;
                s62 s62Var = e72Var.N;
                Property property = View.TRANSLATION_Y;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(s62Var, (Property<s62, Float>) property, !z2 ? cn.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(nq4Var, (Property<nq4, Float>) property, !z2 ? 0.0f : -cn.M(44.0f)), ObjectAnimator.ofFloat(e72Var.b0, (Property<nt4, Float>) property, !z2 ? cn.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(e72Var.d0, (Property<r62, Float>) property, z2 ? cn.M(44.0f) : 0.0f));
                e72Var.a0.addListener(new p01(this, (byte) 20));
                e72Var.a0.setInterpolator(k93.g);
                e72Var.a0.setDuration(180L);
                e72Var.a0.start();
            }
        }
        z2 = false;
        if (!z2) {
        }
        nq4Var.setEnabled(z2);
        Object tag2 = nq4Var.getTag();
        if (z2) {
        }
        nq4Var.setTag(z2 ? 1 : null);
        animatorSet = e72Var.a0;
        if (animatorSet != null) {
        }
        if (z2) {
        }
        AnimatorSet animatorSet22 = new AnimatorSet();
        e72Var.a0 = animatorSet22;
        s62 s62Var2 = e72Var.N;
        Property property2 = View.TRANSLATION_Y;
        animatorSet22.playTogether(ObjectAnimator.ofFloat(s62Var2, (Property<s62, Float>) property2, !z2 ? cn.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(nq4Var, (Property<nq4, Float>) property2, !z2 ? 0.0f : -cn.M(44.0f)), ObjectAnimator.ofFloat(e72Var.b0, (Property<nt4, Float>) property2, !z2 ? cn.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(e72Var.d0, (Property<r62, Float>) property2, z2 ? cn.M(44.0f) : 0.0f));
        e72Var.a0.addListener(new p01(this, (byte) 20));
        e72Var.a0.setInterpolator(k93.g);
        e72Var.a0.setDuration(180L);
        e72Var.a0.start();
    }

    @Override // pn9, zn9
    public final void f() {
        X(false);
        this.b0.l0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        rh5 rh5Var;
        View view;
        z6c z6cVar = this.b0.c;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    nt4 nt4Var = new nt4(context, z6cVar);
                    nt4Var.setViewType(3);
                    nt4Var.setIsSingleCell(true);
                    rh5Var = nt4Var;
                } else if (i != 4) {
                    view = new View(context);
                    view.setTag(-33024);
                    return jz6.h(view, view, -1, -2);
                }
            }
            zwa zwaVar = new zwa(i == 1 ? 1 : 2, z6cVar, context);
            zwaVar.setDrawDownloadIcon(false);
            view = zwaVar;
            return jz6.h(view, view, -1, -2);
        }
        rh5Var = new rh5(context, z6cVar);
        view = rh5Var;
        return jz6.h(view, view, -1, -2);
    }
}
