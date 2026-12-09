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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class k52 extends cf9 {
    public bl4 E;
    public long F;
    public long G;
    public int H;
    public String J;
    public String K;
    public String L;
    public boolean T;
    public int U;
    public boolean W;
    public final /* synthetic */ l52 Y;
    public final Context r;
    public f52 w;
    public kz1 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final ck4 I = new ck4(0, 0);
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public final ArrayList O = new ArrayList();
    public final SparseArray P = new SparseArray();
    public final ArrayList Q = new ArrayList();
    public final HashMap R = new HashMap();
    public final ArrayList S = new ArrayList();
    public final po V = new po((int[]) null);
    public final p1 X = new p1(this, 17);

    public k52(l52 l52Var, Context context) {
        this.Y = l52Var;
        this.r = context;
    }

    @Override // pe9
    public final String F(int i) {
        return null;
    }

    @Override // pe9
    public final void G(hf9 hf9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // cf9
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

    @Override // cf9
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

    @Override // cf9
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

    @Override // cf9
    public final int R() {
        ArrayList arrayList = this.Q;
        if (arrayList.isEmpty()) {
            return 2;
        }
        return arrayList.size() + (!this.W ? 1 : 0) + 2;
    }

    @Override // cf9
    public final View T(int i, View view) {
        iwb iwbVar = this.Y.c;
        bb5 bb5Var = (bb5) view;
        if (bb5Var == null) {
            bb5Var = new bb5(this.r, iwbVar);
            bb5Var.setBackgroundColor(nwb.w0(nwb.e7, iwbVar) & (-218103809));
        }
        if (i == 0 || (i == 1 && this.s.isEmpty())) {
            bb5Var.setAlpha(0.0f);
            return bb5Var;
        }
        int i2 = i - 1;
        ArrayList arrayList = this.Q;
        if (i2 < arrayList.size()) {
            bb5Var.setAlpha(1.0f);
            if (((ArrayList) this.R.get((String) arrayList.get(i2))) != null) {
                bb5Var.setText((i2 != 0 || this.s.isEmpty()) ? kh6.e0(((pa7) r0.get(0)).k.date, false) : kh6.M0(2131749290, null));
            }
        }
        return view;
    }

    @Override // cf9
    public final void W(int i, int i2, ig9 ig9Var) {
        int i3 = i2;
        int i4 = ig9Var.f;
        View view = ig9Var.a;
        if (i4 == 2 || i4 == 3) {
            return;
        }
        HashMap hashMap = this.R;
        ArrayList arrayList = this.Q;
        boolean z = false;
        if (i4 == 0) {
            int i5 = i - 1;
            if (((ArrayList) hashMap.get((String) arrayList.get(i5))) != null) {
                ((bb5) view).setText((i5 != 0 || this.s.isEmpty()) ? kh6.e0(((pa7) r3.get(0)).k.date, false) : kh6.M0(2131749290, null));
                return;
            }
            return;
        }
        if (i4 == 1 || i4 == 4) {
            dna dnaVar = (dna) view;
            if (i == 0) {
                e52 e52Var = (e52) O(S(i3), Q(i3));
                int i6 = e52Var.a;
                if (i6 != 0) {
                    dnaVar.d(e52Var.b, e52Var.c, null, null, i6, false);
                } else {
                    dnaVar.d(e52Var.b, e52Var.c, e52Var.d.toUpperCase().substring(0, Math.min(e52Var.d.length(), 4)), e52Var.e, 0, false);
                }
                File file = e52Var.f;
                l52 l52Var = this.Y;
                if (file != null) {
                    dnaVar.b(l52Var.g0.containsKey(file.toString()), !l52Var.j0);
                    return;
                } else {
                    dnaVar.b(false, !l52Var.j0);
                    return;
                }
            }
            int i7 = i - 1;
            if (i7 != 0 || !this.s.isEmpty()) {
                i3--;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList2 != null) {
                pa7 pa7Var = (pa7) arrayList2.get(i3);
                boolean z2 = dnaVar.getMessage() != null && dnaVar.getMessage().f1() == pa7Var.f1();
                if (i3 != arrayList2.size() - 1 || (i7 == arrayList.size() - 1 && this.T)) {
                    z = true;
                }
                dnaVar.c(pa7Var, z);
                dnaVar.getViewTreeObserver().addOnPreDrawListener(new j52(this, dnaVar, pa7Var, z2, (byte) 0));
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        l52 l52Var = this.Y;
        d52 d52Var = l52Var.M;
        z42 z42Var = l52Var.K;
        kz1 kz1Var = this.x;
        if (kz1Var != null) {
            bm.r(kz1Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (z42Var.getAdapter() != d52Var) {
                z42Var.setAdapter(d52Var);
            }
            f();
        } else {
            kz1 kz1Var2 = new kz1(this, str, (byte) 15);
            this.x = kz1Var2;
            bm.g3(kz1Var2, 300L);
        }
        if (l52Var.l0 || !d52Var.f.isEmpty()) {
            return;
        }
        int i = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            ArrayList arrayList = this.S;
            if (i >= arrayList.size()) {
                Z(j2, j3, j4, dl4.l3[2], str, z);
                return;
            }
            bl4 bl4Var = (bl4) arrayList.get(i);
            byte b = bl4Var.d;
            if (b == 4) {
                TLObject tLObject = bl4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if (tLObject instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) tLObject).id;
                }
                j2 = j;
            } else if (b == 6) {
                zk4 zk4Var = bl4Var.g;
                j3 = zk4Var.b;
                j4 = zk4Var.c;
            }
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [f52, java.lang.Runnable] */
    public final void Z(final long j, final long j2, final long j3, bl4 bl4Var, final String str, boolean z) {
        l52 l52Var = this.Y;
        z42 z42Var = l52Var.K;
        y42 y42Var = l52Var.a0;
        Locale locale = Locale.ENGLISH;
        final String str2 = j + j2 + j3 + ((int) bl4Var.d) + str;
        String str3 = this.J;
        final boolean z2 = str3 != null && str3.equals(str2);
        boolean z3 = !z2 && z;
        this.E = bl4Var;
        this.y = j;
        this.F = j2;
        this.G = j3;
        f52 f52Var = this.w;
        if (f52Var != null) {
            bm.r(f52Var);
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
            y42Var.setVisibility(0);
            f();
            this.U++;
            if (z42Var.getPinnedHeader() != null) {
                z42Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.T = true;
        f();
        if (!z2) {
            p1Var.run();
            y42Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.U;
        this.U = i;
        final k5 a = k5.a(njc.t0);
        ?? r0 = new Runnable() { // from class: f52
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
                final k52 k52Var = k52.this;
                ArrayList arrayList5 = k52Var.O;
                final long j6 = j;
                final String str4 = str;
                final long j7 = j2;
                long j8 = j3;
                final boolean z4 = z2;
                if (j6 != 0) {
                    TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                    tL_messages_search.q = str4;
                    tL_messages_search.limit = 20;
                    tL_messages_search.filter = k52Var.E.e;
                    tL_messages_search.peer = xi7.s1(i3).j1(j6);
                    if (j7 > 0) {
                        tL_messages_search.min_date = (int) (j7 / 1000);
                    }
                    if (j8 > 0) {
                        tL_messages_search.max_date = (int) (j8 / 1000);
                    }
                    if (z4 && str4.equals(k52Var.K) && !arrayList5.isEmpty()) {
                        tL_messages_search.offset_id = ((pa7) k10.g(1, arrayList5)).f1();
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
                        ml7.a0(i3).N0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i2;
                    tL_messages_searchGlobal2.q = str4;
                    tL_messages_searchGlobal2.filter = k52Var.E.e;
                    if (j7 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                    }
                    if (j4 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j4 / 1000);
                    }
                    if (z4 && str4.equals(k52Var.K) && !arrayList5.isEmpty()) {
                        pa7 pa7Var = (pa7) k10.g(1, arrayList5);
                        tL_messages_searchGlobal2.offset_id = pa7Var.f1();
                        tL_messages_searchGlobal2.offset_rate = k52Var.H;
                        TLRPC.Peer peer = pa7Var.k.peer_id;
                        long j9 = peer.channel_id;
                        if (j9 == 0) {
                            j9 = peer.chat_id;
                            if (j9 == 0) {
                                j5 = peer.user_id;
                                tL_messages_searchGlobal2.offset_peer = xi7.s1(i3).j1(j5);
                                tL_messages_searchGlobal = tL_messages_searchGlobal2;
                            }
                        }
                        j5 = -j9;
                        tL_messages_searchGlobal2.offset_peer = xi7.s1(i3).j1(j5);
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    } else {
                        tL_messages_searchGlobal2.offset_rate = 0;
                        tL_messages_searchGlobal2.offset_id = 0;
                        tL_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
                k52Var.K = str4;
                k52Var.J = str2;
                final ArrayList arrayList7 = new ArrayList();
                dl4.I1(k52Var.K, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i4 = i;
                final k5 k5Var3 = k5Var;
                connectionsManager.sendRequest(tL_messages_searchGlobal, new RequestDelegate() { // from class: g52
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList8 = new ArrayList();
                        k5 k5Var4 = k5Var3;
                        String str5 = str4;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            int size = messages_messages.messages.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                pa7 pa7Var2 = new pa7(k5Var4.a, messages_messages.messages.get(i5), false, true);
                                pa7Var2.L5(str5, true);
                                arrayList8.add(pa7Var2);
                            }
                        }
                        bm.f3(new ph1(k52.this, i4, tL_error, tLObject, k5Var4, z4, str5, arrayList8, j6, j7, arrayList4, arrayList7));
                    }
                });
            }
        };
        this.w = r0;
        bm.g3(r0, (!z2 || arrayList3.isEmpty()) ? 350L : 0L);
        l52Var.V.setViewType(3);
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
        l52 l52Var = this.Y;
        dl4 dl4Var = l52Var.T;
        int i = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList3 = this.S;
            if (i >= arrayList3.size()) {
                break;
            }
            if (((bl4) arrayList3.get(i)).a()) {
                z3 = true;
            } else if (((bl4) arrayList3.get(i)).d == 4) {
                z4 = true;
            } else if (((bl4) arrayList3.get(i)).d == 6) {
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
                dl4Var.K1(arrayList, arrayList2, false);
                z2 = true;
                if (!z2) {
                    dl4Var.K1(null, null, false);
                }
                dl4Var.setEnabled(z2);
                Object tag = dl4Var.getTag();
                if (z2) {
                    if (tag == null) {
                        return;
                    }
                } else if (tag != null) {
                    return;
                }
                dl4Var.setTag(z2 ? 1 : null);
                animatorSet = l52Var.U;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z2) {
                    dl4Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                l52Var.U = animatorSet2;
                z42 z42Var = l52Var.K;
                Property property = View.TRANSLATION_Y;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(z42Var, (Property<z42, Float>) property, !z2 ? bm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(dl4Var, (Property<dl4, Float>) property, !z2 ? 0.0f : -bm.M(44.0f)), ObjectAnimator.ofFloat(l52Var.V, (Property<bo4, Float>) property, !z2 ? bm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(l52Var.a0, (Property<y42, Float>) property, z2 ? bm.M(44.0f) : 0.0f));
                l52Var.U.addListener(new l91((Object) this, (byte) 17));
                l52Var.U.setInterpolator(t63.g);
                l52Var.U.setDuration(180L);
                l52Var.U.start();
            }
        }
        z2 = false;
        if (!z2) {
        }
        dl4Var.setEnabled(z2);
        Object tag2 = dl4Var.getTag();
        if (z2) {
        }
        dl4Var.setTag(z2 ? 1 : null);
        animatorSet = l52Var.U;
        if (animatorSet != null) {
        }
        if (z2) {
        }
        AnimatorSet animatorSet22 = new AnimatorSet();
        l52Var.U = animatorSet22;
        z42 z42Var2 = l52Var.K;
        Property property2 = View.TRANSLATION_Y;
        animatorSet22.playTogether(ObjectAnimator.ofFloat(z42Var2, (Property<z42, Float>) property2, !z2 ? bm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(dl4Var, (Property<dl4, Float>) property2, !z2 ? 0.0f : -bm.M(44.0f)), ObjectAnimator.ofFloat(l52Var.V, (Property<bo4, Float>) property2, !z2 ? bm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(l52Var.a0, (Property<y42, Float>) property2, z2 ? bm.M(44.0f) : 0.0f));
        l52Var.U.addListener(new l91((Object) this, (byte) 17));
        l52Var.U.setInterpolator(t63.g);
        l52Var.U.setDuration(180L);
        l52Var.U.start();
    }

    @Override // cf9, mf9
    public final void f() {
        X(false);
        this.Y.l0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        bb5 bb5Var;
        View view;
        iwb iwbVar = this.Y.c;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    bo4 bo4Var = new bo4(context, iwbVar);
                    bo4Var.setViewType(3);
                    bo4Var.setIsSingleCell(true);
                    bb5Var = bo4Var;
                } else if (i != 4) {
                    view = new View(context);
                    view.setTag(-33024);
                    return j07.h(view, view, -1, -2);
                }
            }
            dna dnaVar = new dna(i == 1 ? 1 : 2, iwbVar, context);
            dnaVar.setDrawDownloadIcon(false);
            view = dnaVar;
            return j07.h(view, view, -1, -2);
        }
        bb5Var = new bb5(context, iwbVar);
        view = bb5Var;
        return j07.h(view, view, -1, -2);
    }
}
