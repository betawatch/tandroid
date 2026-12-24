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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class a52 extends wh9 {
    public ml4 E;
    public long F;
    public long G;
    public int H;
    public String J;
    public String K;
    public String L;
    public boolean T;
    public int U;
    public boolean W;
    public final /* synthetic */ b52 Y;
    public final Context r;
    public v42 w;
    public dz1 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final nk4 I = new nk4(0, 0);
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public final ArrayList O = new ArrayList();
    public final SparseArray P = new SparseArray();
    public final ArrayList Q = new ArrayList();
    public final HashMap R = new HashMap();
    public final ArrayList S = new ArrayList();
    public final qo V = new qo((int[]) null);
    public final p1 X = new p1(this, 17);

    public a52(b52 b52Var, Context context) {
        this.Y = b52Var;
        this.r = context;
    }

    @Override // jh9
    public final String F(int i) {
        return null;
    }

    @Override // jh9
    public final void G(bi9 bi9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // wh9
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

    @Override // wh9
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

    @Override // wh9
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

    @Override // wh9
    public final int R() {
        ArrayList arrayList = this.Q;
        if (arrayList.isEmpty()) {
            return 2;
        }
        return arrayList.size() + (!this.W ? 1 : 0) + 2;
    }

    @Override // wh9
    public final View T(int i, View view) {
        k0c k0cVar = this.Y.c;
        ec5 ec5Var = (ec5) view;
        if (ec5Var == null) {
            ec5Var = new ec5(this.r, k0cVar);
            ec5Var.setBackgroundColor(p0c.u0(p0c.Y6, k0cVar) & (-218103809));
        }
        if (i == 0 || (i == 1 && this.s.isEmpty())) {
            ec5Var.setAlpha(0.0f);
            return ec5Var;
        }
        int i2 = i - 1;
        ArrayList arrayList = this.Q;
        if (i2 < arrayList.size()) {
            ec5Var.setAlpha(1.0f);
            if (((ArrayList) this.R.get((String) arrayList.get(i2))) != null) {
                ec5Var.setText((i2 != 0 || this.s.isEmpty()) ? wi6.e0(((fc7) r0.get(0)).k.date, false) : wi6.M0(2131749224, null));
            }
        }
        return view;
    }

    @Override // wh9
    public final void W(int i, int i2, cj9 cj9Var) {
        int i3 = i2;
        int i4 = cj9Var.f;
        View view = cj9Var.a;
        if (i4 == 2 || i4 == 3) {
            return;
        }
        HashMap hashMap = this.R;
        ArrayList arrayList = this.Q;
        boolean z = false;
        if (i4 == 0) {
            int i5 = i - 1;
            if (((ArrayList) hashMap.get((String) arrayList.get(i5))) != null) {
                ((ec5) view).setText((i5 != 0 || this.s.isEmpty()) ? wi6.e0(((fc7) r3.get(0)).k.date, false) : wi6.M0(2131749224, null));
                return;
            }
            return;
        }
        if (i4 == 1 || i4 == 4) {
            jqa jqaVar = (jqa) view;
            if (i == 0) {
                u42 u42Var = (u42) O(S(i3), Q(i3));
                int i6 = u42Var.a;
                if (i6 != 0) {
                    jqaVar.d(u42Var.b, u42Var.c, null, null, i6, false);
                } else {
                    jqaVar.d(u42Var.b, u42Var.c, u42Var.d.toUpperCase().substring(0, Math.min(u42Var.d.length(), 4)), u42Var.e, 0, false);
                }
                File file = u42Var.f;
                b52 b52Var = this.Y;
                if (file != null) {
                    jqaVar.b(b52Var.g0.containsKey(file.toString()), !b52Var.j0);
                    return;
                } else {
                    jqaVar.b(false, !b52Var.j0);
                    return;
                }
            }
            int i7 = i - 1;
            if (i7 != 0 || !this.s.isEmpty()) {
                i3--;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList2 != null) {
                fc7 fc7Var = (fc7) arrayList2.get(i3);
                boolean z2 = jqaVar.getMessage() != null && jqaVar.getMessage().i1() == fc7Var.i1();
                if (i3 != arrayList2.size() - 1 || (i7 == arrayList.size() - 1 && this.T)) {
                    z = true;
                }
                jqaVar.c(fc7Var, z);
                jqaVar.getViewTreeObserver().addOnPreDrawListener(new z42(this, jqaVar, fc7Var, z2, (byte) 0));
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        b52 b52Var = this.Y;
        t42 t42Var = b52Var.M;
        p42 p42Var = b52Var.K;
        dz1 dz1Var = this.x;
        if (dz1Var != null) {
            bm.r(dz1Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (p42Var.getAdapter() != t42Var) {
                p42Var.setAdapter(t42Var);
            }
            f();
        } else {
            dz1 dz1Var2 = new dz1(this, str, (byte) 13);
            this.x = dz1Var2;
            bm.h3(dz1Var2, 300L);
        }
        if (b52Var.l0 || !t42Var.f.isEmpty()) {
            return;
        }
        int i = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            ArrayList arrayList = this.S;
            if (i >= arrayList.size()) {
                Z(j2, j3, j4, ol4.k3[2], str, z);
                return;
            }
            ml4 ml4Var = (ml4) arrayList.get(i);
            byte b = ml4Var.d;
            if (b == 4) {
                TLObject tLObject = ml4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if (tLObject instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) tLObject).id;
                }
                j2 = j;
            } else if (b == 6) {
                kl4 kl4Var = ml4Var.g;
                j3 = kl4Var.b;
                j4 = kl4Var.c;
            }
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Runnable, v42] */
    public final void Z(final long j, final long j2, final long j3, ml4 ml4Var, final String str, boolean z) {
        b52 b52Var = this.Y;
        p42 p42Var = b52Var.K;
        o42 o42Var = b52Var.a0;
        Locale locale = Locale.ENGLISH;
        final String str2 = j + j2 + j3 + ((int) ml4Var.d) + str;
        String str3 = this.J;
        final boolean z2 = str3 != null && str3.equals(str2);
        boolean z3 = !z2 && z;
        this.E = ml4Var;
        this.y = j;
        this.F = j2;
        this.G = j3;
        v42 v42Var = this.w;
        if (v42Var != null) {
            bm.r(v42Var);
        }
        p1 p1Var = this.X;
        bm.r(p1Var);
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
            o42Var.setVisibility(0);
            f();
            this.U++;
            if (p42Var.getPinnedHeader() != null) {
                p42Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.T = true;
        f();
        if (!z2) {
            p1Var.run();
            o42Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.U;
        this.U = i;
        final k5 a = k5.a(znc.t0);
        ?? r0 = new Runnable() { // from class: v42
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
                final a52 a52Var = a52.this;
                ArrayList arrayList5 = a52Var.O;
                final long j6 = j;
                final String str4 = str;
                final long j7 = j2;
                long j8 = j3;
                final boolean z4 = z2;
                if (j6 != 0) {
                    TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
                    tLMethod_messages_search.q = str4;
                    tLMethod_messages_search.limit = 20;
                    tLMethod_messages_search.filter = a52Var.E.e;
                    tLMethod_messages_search.peer = pk7.u1(i3).l1(j6);
                    if (j7 > 0) {
                        tLMethod_messages_search.min_date = (int) (j7 / 1000);
                    }
                    if (j8 > 0) {
                        tLMethod_messages_search.max_date = (int) (j8 / 1000);
                    }
                    if (z4 && str4.equals(a52Var.K) && !arrayList5.isEmpty()) {
                        tLMethod_messages_search.offset_id = ((fc7) o40.h(1, arrayList5)).i1();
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
                        en7.a0(i3).P0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    }
                    TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal2 = new TLMethod_messages_searchGlobal();
                    tLMethod_messages_searchGlobal2.limit = i2;
                    tLMethod_messages_searchGlobal2.q = str4;
                    tLMethod_messages_searchGlobal2.filter = a52Var.E.e;
                    if (j7 > 0) {
                        tLMethod_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                    }
                    if (j4 > 0) {
                        tLMethod_messages_searchGlobal2.max_date = (int) (j4 / 1000);
                    }
                    if (z4 && str4.equals(a52Var.K) && !arrayList5.isEmpty()) {
                        fc7 fc7Var = (fc7) o40.h(1, arrayList5);
                        tLMethod_messages_searchGlobal2.offset_id = fc7Var.i1();
                        tLMethod_messages_searchGlobal2.offset_rate = a52Var.H;
                        TLRPC.Peer peer = fc7Var.k.peer_id;
                        long j9 = peer.channel_id;
                        if (j9 == 0) {
                            j9 = peer.chat_id;
                            if (j9 == 0) {
                                j5 = peer.user_id;
                                tLMethod_messages_searchGlobal2.offset_peer = pk7.u1(i3).l1(j5);
                                tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                            }
                        }
                        j5 = -j9;
                        tLMethod_messages_searchGlobal2.offset_peer = pk7.u1(i3).l1(j5);
                        tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                    } else {
                        tLMethod_messages_searchGlobal2.offset_rate = 0;
                        tLMethod_messages_searchGlobal2.offset_id = 0;
                        tLMethod_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                    }
                }
                a52Var.K = str4;
                a52Var.J = str2;
                final ArrayList arrayList7 = new ArrayList();
                ol4.J1(a52Var.K, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i4 = i;
                final k5 k5Var3 = k5Var;
                connectionsManager.sendRequest(tLMethod_messages_searchGlobal, new RequestDelegate() { // from class: w42
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList8 = new ArrayList();
                        k5 k5Var4 = k5Var3;
                        String str5 = str4;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            int size = messages_messages.messages.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                fc7 fc7Var2 = new fc7(k5Var4.a, messages_messages.messages.get(i5), false, true);
                                fc7Var2.W5(str5, true);
                                arrayList8.add(fc7Var2);
                            }
                        }
                        bm.g3(new nh1(a52.this, i4, tL_error, tLObject, k5Var4, z4, str5, arrayList8, j6, j7, arrayList4, arrayList7));
                    }
                });
            }
        };
        this.w = r0;
        bm.h3(r0, (!z2 || arrayList3.isEmpty()) ? 350L : 0L);
        b52Var.V.setViewType(3);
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
        b52 b52Var = this.Y;
        ol4 ol4Var = b52Var.T;
        int i = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList3 = this.S;
            if (i >= arrayList3.size()) {
                break;
            }
            if (((ml4) arrayList3.get(i)).a()) {
                z3 = true;
            } else if (((ml4) arrayList3.get(i)).d == 4) {
                z4 = true;
            } else if (((ml4) arrayList3.get(i)).d == 6) {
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
                ol4Var.L1(arrayList, arrayList2, false);
                z2 = true;
                if (!z2) {
                    ol4Var.L1(null, null, false);
                }
                ol4Var.setEnabled(z2);
                Object tag = ol4Var.getTag();
                if (z2) {
                    if (tag == null) {
                        return;
                    }
                } else if (tag != null) {
                    return;
                }
                ol4Var.setTag(z2 ? 1 : null);
                animatorSet = b52Var.U;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z2) {
                    ol4Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                b52Var.U = animatorSet2;
                p42 p42Var = b52Var.K;
                Property property = View.TRANSLATION_Y;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(p42Var, (Property<p42, Float>) property, !z2 ? bm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(ol4Var, (Property<ol4, Float>) property, !z2 ? 0.0f : -bm.M(44.0f)), ObjectAnimator.ofFloat(b52Var.V, (Property<po4, Float>) property, !z2 ? bm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(b52Var.a0, (Property<o42, Float>) property, z2 ? bm.M(44.0f) : 0.0f));
                b52Var.U.addListener(new l91((Object) this, (byte) 17));
                b52Var.U.setInterpolator(a73.g);
                b52Var.U.setDuration(180L);
                b52Var.U.start();
            }
        }
        z2 = false;
        if (!z2) {
        }
        ol4Var.setEnabled(z2);
        Object tag2 = ol4Var.getTag();
        if (z2) {
        }
        ol4Var.setTag(z2 ? 1 : null);
        animatorSet = b52Var.U;
        if (animatorSet != null) {
        }
        if (z2) {
        }
        AnimatorSet animatorSet22 = new AnimatorSet();
        b52Var.U = animatorSet22;
        p42 p42Var2 = b52Var.K;
        Property property2 = View.TRANSLATION_Y;
        animatorSet22.playTogether(ObjectAnimator.ofFloat(p42Var2, (Property<p42, Float>) property2, !z2 ? bm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(ol4Var, (Property<ol4, Float>) property2, !z2 ? 0.0f : -bm.M(44.0f)), ObjectAnimator.ofFloat(b52Var.V, (Property<po4, Float>) property2, !z2 ? bm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(b52Var.a0, (Property<o42, Float>) property2, z2 ? bm.M(44.0f) : 0.0f));
        b52Var.U.addListener(new l91((Object) this, (byte) 17));
        b52Var.U.setInterpolator(a73.g);
        b52Var.U.setDuration(180L);
        b52Var.U.start();
    }

    @Override // wh9, gi9
    public final void f() {
        X(false);
        this.Y.l0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        ec5 ec5Var;
        View view;
        k0c k0cVar = this.Y.c;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    po4 po4Var = new po4(context, k0cVar);
                    po4Var.setViewType(3);
                    po4Var.setIsSingleCell(true);
                    ec5Var = po4Var;
                } else if (i != 4) {
                    view = new View(context);
                    view.setTag(-33024);
                    return j47.h(view, view, -1, -2);
                }
            }
            jqa jqaVar = new jqa(i == 1 ? 1 : 2, k0cVar, context);
            jqaVar.setDrawDownloadIcon(false);
            view = jqaVar;
            return j47.h(view, view, -1, -2);
        }
        ec5Var = new ec5(context, k0cVar);
        view = ec5Var;
        return j47.h(view, view, -1, -2);
    }
}
