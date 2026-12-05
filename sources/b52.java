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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class b52 extends od9 {
    public vk4 E;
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
    public final wj4 I = new wj4(0, 0);
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public final ArrayList O = new ArrayList();
    public final SparseArray P = new SparseArray();
    public final ArrayList Q = new ArrayList();
    public final HashMap R = new HashMap();
    public final ArrayList S = new ArrayList();
    public final co V = new co((int[]) null);
    public final p1 X = new p1(this, 17);

    public b52(c52 c52Var, Context context) {
        this.Y = c52Var;
        this.r = context;
    }

    @Override // bd9
    public final String F(int i) {
        return null;
    }

    @Override // bd9
    public final void G(td9 td9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // od9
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

    @Override // od9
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

    @Override // od9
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

    @Override // od9
    public final int R() {
        ArrayList arrayList = this.Q;
        if (arrayList.isEmpty()) {
            return 2;
        }
        return arrayList.size() + (!this.W ? 1 : 0) + 2;
    }

    @Override // od9
    public final View T(int i, View view) {
        hvb hvbVar = this.Y.c;
        q95 q95Var = (q95) view;
        if (q95Var == null) {
            q95Var = new q95(this.r, hvbVar);
            q95Var.setBackgroundColor(lvb.v0(lvb.e7, hvbVar) & (-218103809));
        }
        if (i == 0 || (i == 1 && this.s.isEmpty())) {
            q95Var.setAlpha(0.0f);
            return q95Var;
        }
        int i2 = i - 1;
        ArrayList arrayList = this.Q;
        if (i2 < arrayList.size()) {
            q95Var.setAlpha(1.0f);
            if (((ArrayList) this.R.get((String) arrayList.get(i2))) != null) {
                q95Var.setText((i2 != 0 || this.s.isEmpty()) ? ag6.e0(((e97) r0.get(0)).k.date, false) : ag6.M0(2131749298, null));
            }
        }
        return view;
    }

    @Override // od9
    public final void W(int i, int i2, ue9 ue9Var) {
        int i3 = i2;
        int i4 = ue9Var.f;
        View view = ue9Var.a;
        if (i4 == 2 || i4 == 3) {
            return;
        }
        HashMap hashMap = this.R;
        ArrayList arrayList = this.Q;
        boolean z = false;
        if (i4 == 0) {
            int i5 = i - 1;
            if (((ArrayList) hashMap.get((String) arrayList.get(i5))) != null) {
                ((q95) view).setText((i5 != 0 || this.s.isEmpty()) ? ag6.e0(((e97) r3.get(0)).k.date, false) : ag6.M0(2131749298, null));
                return;
            }
            return;
        }
        if (i4 == 1 || i4 == 4) {
            vla vlaVar = (vla) view;
            if (i == 0) {
                v42 v42Var = (v42) O(S(i3), Q(i3));
                int i6 = v42Var.a;
                if (i6 != 0) {
                    vlaVar.d(v42Var.b, v42Var.c, null, null, i6, false);
                } else {
                    vlaVar.d(v42Var.b, v42Var.c, v42Var.d.toUpperCase().substring(0, Math.min(v42Var.d.length(), 4)), v42Var.e, 0, false);
                }
                File file = v42Var.f;
                c52 c52Var = this.Y;
                if (file != null) {
                    vlaVar.b(c52Var.g0.containsKey(file.toString()), !c52Var.j0);
                    return;
                } else {
                    vlaVar.b(false, !c52Var.j0);
                    return;
                }
            }
            int i7 = i - 1;
            if (i7 != 0 || !this.s.isEmpty()) {
                i3--;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList2 != null) {
                e97 e97Var = (e97) arrayList2.get(i3);
                boolean z2 = vlaVar.getMessage() != null && vlaVar.getMessage().f1() == e97Var.f1();
                if (i3 != arrayList2.size() - 1 || (i7 == arrayList.size() - 1 && this.T)) {
                    z = true;
                }
                vlaVar.c(e97Var, z);
                vlaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, vlaVar, e97Var, z2, (byte) 0));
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
            pl.r(fz1Var);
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
            pl.f3(fz1Var2, 300L);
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
                Z(j2, j3, j4, xk4.k3[2], str, z);
                return;
            }
            vk4 vk4Var = (vk4) arrayList.get(i);
            byte b = vk4Var.d;
            if (b == 4) {
                TLObject tLObject = vk4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if (tLObject instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) tLObject).id;
                }
                j2 = j;
            } else if (b == 6) {
                tk4 tk4Var = vk4Var.g;
                j3 = tk4Var.b;
                j4 = tk4Var.c;
            }
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Runnable, w42] */
    public final void Z(final long j, final long j2, final long j3, vk4 vk4Var, final String str, boolean z) {
        c52 c52Var = this.Y;
        q42 q42Var = c52Var.K;
        p42 p42Var = c52Var.a0;
        Locale locale = Locale.ENGLISH;
        final String str2 = j + j2 + j3 + ((int) vk4Var.d) + str;
        String str3 = this.J;
        final boolean z2 = str3 != null && str3.equals(str2);
        boolean z3 = !z2 && z;
        this.E = vk4Var;
        this.y = j;
        this.F = j2;
        this.G = j3;
        w42 w42Var = this.w;
        if (w42Var != null) {
            pl.r(w42Var);
        }
        p1 p1Var = this.X;
        pl.r(p1Var);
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
        final k5 a = k5.a(nic.t0);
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
                    tL_messages_search.peer = kh7.s1(i3).j1(j6);
                    if (j7 > 0) {
                        tL_messages_search.min_date = (int) (j7 / 1000);
                    }
                    if (j8 > 0) {
                        tL_messages_search.max_date = (int) (j8 / 1000);
                    }
                    if (z4 && str4.equals(b52Var.K) && !arrayList5.isEmpty()) {
                        tL_messages_search.offset_id = ((e97) a10.g(1, arrayList5)).f1();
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
                        ak7.a0(i3).N0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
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
                        e97 e97Var = (e97) a10.g(1, arrayList5);
                        tL_messages_searchGlobal2.offset_id = e97Var.f1();
                        tL_messages_searchGlobal2.offset_rate = b52Var.H;
                        TLRPC.Peer peer = e97Var.k.peer_id;
                        long j9 = peer.channel_id;
                        if (j9 == 0) {
                            j9 = peer.chat_id;
                            if (j9 == 0) {
                                j5 = peer.user_id;
                                tL_messages_searchGlobal2.offset_peer = kh7.s1(i3).j1(j5);
                                tL_messages_searchGlobal = tL_messages_searchGlobal2;
                            }
                        }
                        j5 = -j9;
                        tL_messages_searchGlobal2.offset_peer = kh7.s1(i3).j1(j5);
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
                xk4.H1(b52Var.K, arrayList7);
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
                                e97 e97Var2 = new e97(k5Var4.a, messages_messages.messages.get(i5), false, true);
                                e97Var2.L5(str5, true);
                                arrayList8.add(e97Var2);
                            }
                        }
                        pl.e3(new fh1(b52.this, i4, tL_error, tLObject, k5Var4, z4, str5, arrayList8, j6, j7, arrayList4, arrayList7));
                    }
                });
            }
        };
        this.w = r0;
        pl.f3(r0, (!z2 || arrayList3.isEmpty()) ? 350L : 0L);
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
        xk4 xk4Var = c52Var.T;
        int i = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList3 = this.S;
            if (i >= arrayList3.size()) {
                break;
            }
            if (((vk4) arrayList3.get(i)).a()) {
                z3 = true;
            } else if (((vk4) arrayList3.get(i)).d == 4) {
                z4 = true;
            } else if (((vk4) arrayList3.get(i)).d == 6) {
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
                xk4Var.J1(arrayList, arrayList2, false);
                z2 = true;
                if (!z2) {
                    xk4Var.J1(null, null, false);
                }
                xk4Var.setEnabled(z2);
                Object tag = xk4Var.getTag();
                if (z2) {
                    if (tag == null) {
                        return;
                    }
                } else if (tag != null) {
                    return;
                }
                xk4Var.setTag(z2 ? 1 : null);
                animatorSet = c52Var.U;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z2) {
                    xk4Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                c52Var.U = animatorSet2;
                q42 q42Var = c52Var.K;
                Property property = View.TRANSLATION_Y;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(q42Var, (Property<q42, Float>) property, !z2 ? pl.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(xk4Var, (Property<xk4, Float>) property, !z2 ? 0.0f : -pl.M(44.0f)), ObjectAnimator.ofFloat(c52Var.V, (Property<vn4, Float>) property, !z2 ? pl.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(c52Var.a0, (Property<p42, Float>) property, z2 ? pl.M(44.0f) : 0.0f));
                c52Var.U.addListener(new a91((Object) this, (byte) 17));
                c52Var.U.setInterpolator(j63.g);
                c52Var.U.setDuration(180L);
                c52Var.U.start();
            }
        }
        z2 = false;
        if (!z2) {
        }
        xk4Var.setEnabled(z2);
        Object tag2 = xk4Var.getTag();
        if (z2) {
        }
        xk4Var.setTag(z2 ? 1 : null);
        animatorSet = c52Var.U;
        if (animatorSet != null) {
        }
        if (z2) {
        }
        AnimatorSet animatorSet22 = new AnimatorSet();
        c52Var.U = animatorSet22;
        q42 q42Var2 = c52Var.K;
        Property property2 = View.TRANSLATION_Y;
        animatorSet22.playTogether(ObjectAnimator.ofFloat(q42Var2, (Property<q42, Float>) property2, !z2 ? pl.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(xk4Var, (Property<xk4, Float>) property2, !z2 ? 0.0f : -pl.M(44.0f)), ObjectAnimator.ofFloat(c52Var.V, (Property<vn4, Float>) property2, !z2 ? pl.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(c52Var.a0, (Property<p42, Float>) property2, z2 ? pl.M(44.0f) : 0.0f));
        c52Var.U.addListener(new a91((Object) this, (byte) 17));
        c52Var.U.setInterpolator(j63.g);
        c52Var.U.setDuration(180L);
        c52Var.U.start();
    }

    @Override // od9, yd9
    public final void f() {
        X(false);
        this.Y.l0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        q95 q95Var;
        View view;
        hvb hvbVar = this.Y.c;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    vn4 vn4Var = new vn4(context, hvbVar);
                    vn4Var.setViewType(3);
                    vn4Var.setIsSingleCell(true);
                    q95Var = vn4Var;
                } else if (i != 4) {
                    view = new View(context);
                    view.setTag(-33024);
                    return wx6.h(view, view, -1, -2);
                }
            }
            vla vlaVar = new vla(i == 1 ? 1 : 2, hvbVar, context);
            vlaVar.setDrawDownloadIcon(false);
            view = vlaVar;
            return wx6.h(view, view, -1, -2);
        }
        q95Var = new q95(context, hvbVar);
        view = q95Var;
        return wx6.h(view, view, -1, -2);
    }
}
