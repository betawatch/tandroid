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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u42 extends p99 {
    public vi4 E;
    public long F;
    public long G;
    public int H;
    public String J;
    public String K;
    public String L;
    public boolean T;
    public int U;
    public boolean W;
    public final /* synthetic */ v42 Y;
    public final Context r;
    public p42 w;
    public zy1 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final wh4 I = new wh4(0, 0);
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public final ArrayList O = new ArrayList();
    public final SparseArray P = new SparseArray();
    public final ArrayList Q = new ArrayList();
    public final HashMap R = new HashMap();
    public final ArrayList S = new ArrayList();
    public final qo V = new qo((int[]) null);
    public final p1 X = new p1(this, 15);

    public u42(v42 v42Var, Context context) {
        this.Y = v42Var;
        this.r = context;
    }

    @Override // c99
    public final String F(int i) {
        return null;
    }

    @Override // c99
    public final void G(u99 u99Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // p99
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

    @Override // p99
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

    @Override // p99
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

    @Override // p99
    public final int R() {
        ArrayList arrayList = this.Q;
        if (arrayList.isEmpty()) {
            return 2;
        }
        return arrayList.size() + (!this.W ? 1 : 0) + 2;
    }

    @Override // p99
    public final View T(int i, View view) {
        wqb wqbVar = this.Y.a;
        h75 h75Var = (h75) view;
        if (h75Var == null) {
            h75Var = new h75(this.r, wqbVar);
            h75Var.setBackgroundColor(brb.v0(brb.e7, wqbVar) & (-218103809));
        }
        if (i == 0 || (i == 1 && this.s.isEmpty())) {
            h75Var.setAlpha(0.0f);
            return h75Var;
        }
        int i2 = i - 1;
        ArrayList arrayList = this.Q;
        if (i2 < arrayList.size()) {
            h75Var.setAlpha(1.0f);
            if (((ArrayList) this.R.get((String) arrayList.get(i2))) != null) {
                h75Var.setText((i2 != 0 || this.s.isEmpty()) ? nd6.e0(((s67) r0.get(0)).k.date, false) : nd6.M0(2131749274, null));
            }
        }
        return view;
    }

    @Override // p99
    public final void W(int i, int i2, xa9 xa9Var) {
        int i3 = i2;
        int i4 = xa9Var.f;
        View view = xa9Var.a;
        if (i4 == 2 || i4 == 3) {
            return;
        }
        HashMap hashMap = this.R;
        ArrayList arrayList = this.Q;
        boolean z = false;
        if (i4 == 0) {
            int i5 = i - 1;
            if (((ArrayList) hashMap.get((String) arrayList.get(i5))) != null) {
                ((h75) view).setText((i5 != 0 || this.s.isEmpty()) ? nd6.e0(((s67) r3.get(0)).k.date, false) : nd6.M0(2131749274, null));
                return;
            }
            return;
        }
        if (i4 == 1 || i4 == 4) {
            tha thaVar = (tha) view;
            if (i == 0) {
                o42 o42Var = (o42) O(S(i3), Q(i3));
                int i6 = o42Var.a;
                if (i6 != 0) {
                    thaVar.d(o42Var.b, o42Var.c, null, null, i6, false);
                } else {
                    thaVar.d(o42Var.b, o42Var.c, o42Var.d.toUpperCase().substring(0, Math.min(o42Var.d.length(), 4)), o42Var.e, 0, false);
                }
                File file = o42Var.f;
                v42 v42Var = this.Y;
                if (file != null) {
                    thaVar.b(v42Var.S.containsKey(file.toString()), !v42Var.V);
                    return;
                } else {
                    thaVar.b(false, !v42Var.V);
                    return;
                }
            }
            int i7 = i - 1;
            if (i7 != 0 || !this.s.isEmpty()) {
                i3--;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList2 != null) {
                s67 s67Var = (s67) arrayList2.get(i3);
                boolean z2 = thaVar.getMessage() != null && thaVar.getMessage().e1() == s67Var.e1();
                if (i3 != arrayList2.size() - 1 || (i7 == arrayList.size() - 1 && this.T)) {
                    z = true;
                }
                thaVar.c(s67Var, z);
                thaVar.getViewTreeObserver().addOnPreDrawListener(new t42(this, thaVar, s67Var, z2, (byte) 0));
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        v42 v42Var = this.Y;
        n42 n42Var = v42Var.w;
        j42 j42Var = v42Var.r;
        zy1 zy1Var = this.x;
        if (zy1Var != null) {
            hm.r(zy1Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (j42Var.getAdapter() != n42Var) {
                j42Var.setAdapter(n42Var);
            }
            f();
        } else {
            zy1 zy1Var2 = new zy1(this, str, (byte) 15);
            this.x = zy1Var2;
            hm.d3(zy1Var2, 300L);
        }
        if (v42Var.a0 || !n42Var.f.isEmpty()) {
            return;
        }
        int i = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            ArrayList arrayList = this.S;
            if (i >= arrayList.size()) {
                Z(j2, j3, j4, xi4.k3[2], str, z);
                return;
            }
            vi4 vi4Var = (vi4) arrayList.get(i);
            byte b = vi4Var.d;
            if (b == 4) {
                TLObject tLObject = vi4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if (tLObject instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) tLObject).id;
                }
                j2 = j;
            } else if (b == 6) {
                ti4 ti4Var = vi4Var.g;
                j3 = ti4Var.b;
                j4 = ti4Var.c;
            }
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Runnable, p42] */
    public final void Z(final long j, final long j2, final long j3, vi4 vi4Var, final String str, boolean z) {
        v42 v42Var = this.Y;
        j42 j42Var = v42Var.r;
        i42 i42Var = v42Var.M;
        Locale locale = Locale.ENGLISH;
        final String str2 = j + j2 + j3 + ((int) vi4Var.d) + str;
        String str3 = this.J;
        final boolean z2 = str3 != null && str3.equals(str2);
        boolean z3 = !z2 && z;
        this.E = vi4Var;
        this.y = j;
        this.F = j2;
        this.G = j3;
        p42 p42Var = this.w;
        if (p42Var != null) {
            hm.r(p42Var);
        }
        p1 p1Var = this.X;
        hm.r(p1Var);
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
            i42Var.setVisibility(0);
            f();
            this.U++;
            if (j42Var.getPinnedHeader() != null) {
                j42Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.T = true;
        f();
        if (!z2) {
            p1Var.run();
            i42Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.U;
        this.U = i;
        final k5 a = k5.a(aec.t0);
        ?? r0 = new Runnable() { // from class: p42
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
                final u42 u42Var = u42.this;
                ArrayList arrayList5 = u42Var.O;
                final long j6 = j;
                final String str4 = str;
                final long j7 = j2;
                long j8 = j3;
                final boolean z4 = z2;
                if (j6 != 0) {
                    TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                    tL_messages_search.q = str4;
                    tL_messages_search.limit = 20;
                    tL_messages_search.filter = u42Var.E.e;
                    tL_messages_search.peer = ye7.t1(i3).k1(j6);
                    if (j7 > 0) {
                        tL_messages_search.min_date = (int) (j7 / 1000);
                    }
                    if (j8 > 0) {
                        tL_messages_search.max_date = (int) (j8 / 1000);
                    }
                    if (z4 && str4.equals(u42Var.K) && !arrayList5.isEmpty()) {
                        tL_messages_search.offset_id = ((s67) b10.g(1, arrayList5)).e1();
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
                        nh7.a0(i3).M0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i2;
                    tL_messages_searchGlobal2.q = str4;
                    tL_messages_searchGlobal2.filter = u42Var.E.e;
                    if (j7 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                    }
                    if (j4 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j4 / 1000);
                    }
                    if (z4 && str4.equals(u42Var.K) && !arrayList5.isEmpty()) {
                        s67 s67Var = (s67) b10.g(1, arrayList5);
                        tL_messages_searchGlobal2.offset_id = s67Var.e1();
                        tL_messages_searchGlobal2.offset_rate = u42Var.H;
                        TLRPC.Peer peer = s67Var.k.peer_id;
                        long j9 = peer.channel_id;
                        if (j9 == 0) {
                            j9 = peer.chat_id;
                            if (j9 == 0) {
                                j5 = peer.user_id;
                                tL_messages_searchGlobal2.offset_peer = ye7.t1(i3).k1(j5);
                                tL_messages_searchGlobal = tL_messages_searchGlobal2;
                            }
                        }
                        j5 = -j9;
                        tL_messages_searchGlobal2.offset_peer = ye7.t1(i3).k1(j5);
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    } else {
                        tL_messages_searchGlobal2.offset_rate = 0;
                        tL_messages_searchGlobal2.offset_id = 0;
                        tL_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
                u42Var.K = str4;
                u42Var.J = str2;
                final ArrayList arrayList7 = new ArrayList();
                xi4.D1(u42Var.K, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i4 = i;
                final k5 k5Var3 = k5Var;
                connectionsManager.sendRequest(tL_messages_searchGlobal, new RequestDelegate() { // from class: q42
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList8 = new ArrayList();
                        k5 k5Var4 = k5Var3;
                        String str5 = str4;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            int size = messages_messages.messages.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                s67 s67Var2 = new s67(k5Var4.a, messages_messages.messages.get(i5), false, true);
                                s67Var2.J5(str5, true);
                                arrayList8.add(s67Var2);
                            }
                        }
                        hm.c3(new eh1(u42.this, i4, tL_error, tLObject, k5Var4, z4, str5, arrayList8, j6, j7, arrayList4, arrayList7));
                    }
                });
            }
        };
        this.w = r0;
        hm.d3(r0, (!z2 || arrayList3.isEmpty()) ? 350L : 0L);
        v42Var.K.setViewType(3);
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
        v42 v42Var = this.Y;
        xi4 xi4Var = v42Var.I;
        int i = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList3 = this.S;
            if (i >= arrayList3.size()) {
                break;
            }
            if (((vi4) arrayList3.get(i)).a()) {
                z3 = true;
            } else if (((vi4) arrayList3.get(i)).d == 4) {
                z4 = true;
            } else if (((vi4) arrayList3.get(i)).d == 6) {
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
                xi4Var.F1(arrayList, arrayList2, false);
                z2 = true;
                if (!z2) {
                    xi4Var.F1(null, null, false);
                }
                xi4Var.setEnabled(z2);
                Object tag = xi4Var.getTag();
                if (z2) {
                    if (tag == null) {
                        return;
                    }
                } else if (tag != null) {
                    return;
                }
                xi4Var.setTag(z2 ? 1 : null);
                animatorSet = v42Var.J;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z2) {
                    xi4Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                v42Var.J = animatorSet2;
                j42 j42Var = v42Var.r;
                Property property = View.TRANSLATION_Y;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(j42Var, (Property<j42, Float>) property, !z2 ? hm.L(44.0f) : 0.0f), ObjectAnimator.ofFloat(xi4Var, (Property<xi4, Float>) property, !z2 ? 0.0f : -hm.L(44.0f)), ObjectAnimator.ofFloat(v42Var.K, (Property<xl4, Float>) property, !z2 ? hm.L(44.0f) : 0.0f), ObjectAnimator.ofFloat(v42Var.M, (Property<i42, Float>) property, z2 ? hm.L(44.0f) : 0.0f));
                v42Var.J.addListener(new c91((Object) this, (byte) 18));
                v42Var.J.setInterpolator(r53.g);
                v42Var.J.setDuration(180L);
                v42Var.J.start();
            }
        }
        z2 = false;
        if (!z2) {
        }
        xi4Var.setEnabled(z2);
        Object tag2 = xi4Var.getTag();
        if (z2) {
        }
        xi4Var.setTag(z2 ? 1 : null);
        animatorSet = v42Var.J;
        if (animatorSet != null) {
        }
        if (z2) {
        }
        AnimatorSet animatorSet22 = new AnimatorSet();
        v42Var.J = animatorSet22;
        j42 j42Var2 = v42Var.r;
        Property property2 = View.TRANSLATION_Y;
        animatorSet22.playTogether(ObjectAnimator.ofFloat(j42Var2, (Property<j42, Float>) property2, !z2 ? hm.L(44.0f) : 0.0f), ObjectAnimator.ofFloat(xi4Var, (Property<xi4, Float>) property2, !z2 ? 0.0f : -hm.L(44.0f)), ObjectAnimator.ofFloat(v42Var.K, (Property<xl4, Float>) property2, !z2 ? hm.L(44.0f) : 0.0f), ObjectAnimator.ofFloat(v42Var.M, (Property<i42, Float>) property2, z2 ? hm.L(44.0f) : 0.0f));
        v42Var.J.addListener(new c91((Object) this, (byte) 18));
        v42Var.J.setInterpolator(r53.g);
        v42Var.J.setDuration(180L);
        v42Var.J.start();
    }

    @Override // p99, aa9
    public final void f() {
        X(false);
        this.Y.Y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        h75 h75Var;
        View view;
        wqb wqbVar = this.Y.a;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    xl4 xl4Var = new xl4(context, wqbVar);
                    xl4Var.setViewType(3);
                    xl4Var.setIsSingleCell(true);
                    h75Var = xl4Var;
                } else if (i != 4) {
                    view = new View(context);
                    view.setTag(-33024);
                    return ow6.h(view, view, -1, -2);
                }
            }
            tha thaVar = new tha(i == 1 ? 1 : 2, wqbVar, context);
            thaVar.setDrawDownloadIcon(false);
            view = thaVar;
            return ow6.h(view, view, -1, -2);
        }
        h75Var = new h75(context, wqbVar);
        view = h75Var;
        return ow6.h(view, view, -1, -2);
    }
}
