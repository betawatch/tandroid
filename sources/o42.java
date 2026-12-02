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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class o42 extends pb9 {
    public qj4 E;
    public long F;
    public long G;
    public int H;
    public String J;
    public String K;
    public String L;
    public boolean T;
    public int U;
    public boolean W;
    public final /* synthetic */ p42 Y;
    public final Context r;
    public j42 w;
    public sy1 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final ri4 I = new ri4(0, 0);
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public final ArrayList O = new ArrayList();
    public final SparseArray P = new SparseArray();
    public final ArrayList Q = new ArrayList();
    public final HashMap R = new HashMap();
    public final ArrayList S = new ArrayList();
    public final on V = new on((int[]) null);
    public final p1 X = new p1(this, 17);

    public o42(p42 p42Var, Context context) {
        this.Y = p42Var;
        this.r = context;
    }

    @Override // cb9
    public final String F(int i) {
        return null;
    }

    @Override // cb9
    public final void G(ub9 ub9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // pb9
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

    @Override // pb9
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

    @Override // pb9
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

    @Override // pb9
    public final int R() {
        ArrayList arrayList = this.Q;
        if (arrayList.isEmpty()) {
            return 2;
        }
        return arrayList.size() + (!this.W ? 1 : 0) + 2;
    }

    @Override // pb9
    public final View T(int i, View view) {
        atb atbVar = this.Y.c;
        m85 m85Var = (m85) view;
        if (m85Var == null) {
            m85Var = new m85(this.r, atbVar);
            m85Var.setBackgroundColor(etb.v0(etb.e7, atbVar) & (-218103809));
        }
        if (i == 0 || (i == 1 && this.s.isEmpty())) {
            m85Var.setAlpha(0.0f);
            return m85Var;
        }
        int i2 = i - 1;
        ArrayList arrayList = this.Q;
        if (i2 < arrayList.size()) {
            m85Var.setAlpha(1.0f);
            if (((ArrayList) this.R.get((String) arrayList.get(i2))) != null) {
                m85Var.setText((i2 != 0 || this.s.isEmpty()) ? ue6.e0(((z77) r0.get(0)).k.date, false) : ue6.M0(2131749298, null));
            }
        }
        return view;
    }

    @Override // pb9
    public final void W(int i, int i2, zc9 zc9Var) {
        int i3 = i2;
        int i4 = zc9Var.f;
        View view = zc9Var.a;
        if (i4 == 2 || i4 == 3) {
            return;
        }
        HashMap hashMap = this.R;
        ArrayList arrayList = this.Q;
        boolean z = false;
        if (i4 == 0) {
            int i5 = i - 1;
            if (((ArrayList) hashMap.get((String) arrayList.get(i5))) != null) {
                ((m85) view).setText((i5 != 0 || this.s.isEmpty()) ? ue6.e0(((z77) r3.get(0)).k.date, false) : ue6.M0(2131749298, null));
                return;
            }
            return;
        }
        if (i4 == 1 || i4 == 4) {
            yja yjaVar = (yja) view;
            if (i == 0) {
                i42 i42Var = (i42) O(S(i3), Q(i3));
                int i6 = i42Var.a;
                if (i6 != 0) {
                    yjaVar.d(i42Var.b, i42Var.c, null, null, i6, false);
                } else {
                    yjaVar.d(i42Var.b, i42Var.c, i42Var.d.toUpperCase().substring(0, Math.min(i42Var.d.length(), 4)), i42Var.e, 0, false);
                }
                File file = i42Var.f;
                p42 p42Var = this.Y;
                if (file != null) {
                    yjaVar.b(p42Var.g0.containsKey(file.toString()), !p42Var.j0);
                    return;
                } else {
                    yjaVar.b(false, !p42Var.j0);
                    return;
                }
            }
            int i7 = i - 1;
            if (i7 != 0 || !this.s.isEmpty()) {
                i3--;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList2 != null) {
                z77 z77Var = (z77) arrayList2.get(i3);
                boolean z2 = yjaVar.getMessage() != null && yjaVar.getMessage().e1() == z77Var.e1();
                if (i3 != arrayList2.size() - 1 || (i7 == arrayList.size() - 1 && this.T)) {
                    z = true;
                }
                yjaVar.c(z77Var, z);
                yjaVar.getViewTreeObserver().addOnPreDrawListener(new n42(this, yjaVar, z77Var, z2, (byte) 0));
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        p42 p42Var = this.Y;
        h42 h42Var = p42Var.M;
        d42 d42Var = p42Var.K;
        sy1 sy1Var = this.x;
        if (sy1Var != null) {
            gl.r(sy1Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (d42Var.getAdapter() != h42Var) {
                d42Var.setAdapter(h42Var);
            }
            f();
        } else {
            sy1 sy1Var2 = new sy1(this, str, (byte) 14);
            this.x = sy1Var2;
            gl.e3(sy1Var2, 300L);
        }
        if (p42Var.l0 || !h42Var.f.isEmpty()) {
            return;
        }
        int i = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            ArrayList arrayList = this.S;
            if (i >= arrayList.size()) {
                Z(j2, j3, j4, sj4.k3[2], str, z);
                return;
            }
            qj4 qj4Var = (qj4) arrayList.get(i);
            byte b = qj4Var.d;
            if (b == 4) {
                TLObject tLObject = qj4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if (tLObject instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) tLObject).id;
                }
                j2 = j;
            } else if (b == 6) {
                oj4 oj4Var = qj4Var.g;
                j3 = oj4Var.b;
                j4 = oj4Var.c;
            }
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [j42, java.lang.Runnable] */
    public final void Z(final long j, final long j2, final long j3, qj4 qj4Var, final String str, boolean z) {
        p42 p42Var = this.Y;
        d42 d42Var = p42Var.K;
        c42 c42Var = p42Var.a0;
        Locale locale = Locale.ENGLISH;
        final String str2 = j + j2 + j3 + ((int) qj4Var.d) + str;
        String str3 = this.J;
        final boolean z2 = str3 != null && str3.equals(str2);
        boolean z3 = !z2 && z;
        this.E = qj4Var;
        this.y = j;
        this.F = j2;
        this.G = j3;
        j42 j42Var = this.w;
        if (j42Var != null) {
            gl.r(j42Var);
        }
        p1 p1Var = this.X;
        gl.r(p1Var);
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
            c42Var.setVisibility(0);
            f();
            this.U++;
            if (d42Var.getPinnedHeader() != null) {
                d42Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.T = true;
        f();
        if (!z2) {
            p1Var.run();
            c42Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.U;
        this.U = i;
        final k5 a = k5.a(dgc.t0);
        ?? r0 = new Runnable() { // from class: j42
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
                final o42 o42Var = o42.this;
                ArrayList arrayList5 = o42Var.O;
                final long j6 = j;
                final String str4 = str;
                final long j7 = j2;
                long j8 = j3;
                final boolean z4 = z2;
                if (j6 != 0) {
                    TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                    tL_messages_search.q = str4;
                    tL_messages_search.limit = 20;
                    tL_messages_search.filter = o42Var.E.e;
                    tL_messages_search.peer = fg7.s1(i3).j1(j6);
                    if (j7 > 0) {
                        tL_messages_search.min_date = (int) (j7 / 1000);
                    }
                    if (j8 > 0) {
                        tL_messages_search.max_date = (int) (j8 / 1000);
                    }
                    if (z4 && str4.equals(o42Var.K) && !arrayList5.isEmpty()) {
                        tL_messages_search.offset_id = ((z77) m00.g(1, arrayList5)).e1();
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
                        vi7.a0(i3).M0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i2;
                    tL_messages_searchGlobal2.q = str4;
                    tL_messages_searchGlobal2.filter = o42Var.E.e;
                    if (j7 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                    }
                    if (j4 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j4 / 1000);
                    }
                    if (z4 && str4.equals(o42Var.K) && !arrayList5.isEmpty()) {
                        z77 z77Var = (z77) m00.g(1, arrayList5);
                        tL_messages_searchGlobal2.offset_id = z77Var.e1();
                        tL_messages_searchGlobal2.offset_rate = o42Var.H;
                        TLRPC.Peer peer = z77Var.k.peer_id;
                        long j9 = peer.channel_id;
                        if (j9 == 0) {
                            j9 = peer.chat_id;
                            if (j9 == 0) {
                                j5 = peer.user_id;
                                tL_messages_searchGlobal2.offset_peer = fg7.s1(i3).j1(j5);
                                tL_messages_searchGlobal = tL_messages_searchGlobal2;
                            }
                        }
                        j5 = -j9;
                        tL_messages_searchGlobal2.offset_peer = fg7.s1(i3).j1(j5);
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    } else {
                        tL_messages_searchGlobal2.offset_rate = 0;
                        tL_messages_searchGlobal2.offset_id = 0;
                        tL_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
                o42Var.K = str4;
                o42Var.J = str2;
                final ArrayList arrayList7 = new ArrayList();
                sj4.H1(o42Var.K, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i4 = i;
                final k5 k5Var3 = k5Var;
                connectionsManager.sendRequest(tL_messages_searchGlobal, new RequestDelegate() { // from class: k42
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList8 = new ArrayList();
                        k5 k5Var4 = k5Var3;
                        String str5 = str4;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            int size = messages_messages.messages.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                z77 z77Var2 = new z77(k5Var4.a, messages_messages.messages.get(i5), false, true);
                                z77Var2.J5(str5, true);
                                arrayList8.add(z77Var2);
                            }
                        }
                        gl.d3(new sg1(o42.this, i4, tL_error, tLObject, k5Var4, z4, str5, arrayList8, j6, j7, arrayList4, arrayList7));
                    }
                });
            }
        };
        this.w = r0;
        gl.e3(r0, (!z2 || arrayList3.isEmpty()) ? 350L : 0L);
        p42Var.V.setViewType(3);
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
        p42 p42Var = this.Y;
        sj4 sj4Var = p42Var.T;
        int i = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList3 = this.S;
            if (i >= arrayList3.size()) {
                break;
            }
            if (((qj4) arrayList3.get(i)).a()) {
                z3 = true;
            } else if (((qj4) arrayList3.get(i)).d == 4) {
                z4 = true;
            } else if (((qj4) arrayList3.get(i)).d == 6) {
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
                sj4Var.J1(arrayList, arrayList2, false);
                z2 = true;
                if (!z2) {
                    sj4Var.J1(null, null, false);
                }
                sj4Var.setEnabled(z2);
                Object tag = sj4Var.getTag();
                if (z2) {
                    if (tag == null) {
                        return;
                    }
                } else if (tag != null) {
                    return;
                }
                sj4Var.setTag(z2 ? 1 : null);
                animatorSet = p42Var.U;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z2) {
                    sj4Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                p42Var.U = animatorSet2;
                d42 d42Var = p42Var.K;
                Property property = View.TRANSLATION_Y;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(d42Var, (Property<d42, Float>) property, !z2 ? gl.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(sj4Var, (Property<sj4, Float>) property, !z2 ? 0.0f : -gl.M(44.0f)), ObjectAnimator.ofFloat(p42Var.V, (Property<rm4, Float>) property, !z2 ? gl.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(p42Var.a0, (Property<c42, Float>) property, z2 ? gl.M(44.0f) : 0.0f));
                p42Var.U.addListener(new n81((Object) this, (byte) 17));
                p42Var.U.setInterpolator(q53.g);
                p42Var.U.setDuration(180L);
                p42Var.U.start();
            }
        }
        z2 = false;
        if (!z2) {
        }
        sj4Var.setEnabled(z2);
        Object tag2 = sj4Var.getTag();
        if (z2) {
        }
        sj4Var.setTag(z2 ? 1 : null);
        animatorSet = p42Var.U;
        if (animatorSet != null) {
        }
        if (z2) {
        }
        AnimatorSet animatorSet22 = new AnimatorSet();
        p42Var.U = animatorSet22;
        d42 d42Var2 = p42Var.K;
        Property property2 = View.TRANSLATION_Y;
        animatorSet22.playTogether(ObjectAnimator.ofFloat(d42Var2, (Property<d42, Float>) property2, !z2 ? gl.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(sj4Var, (Property<sj4, Float>) property2, !z2 ? 0.0f : -gl.M(44.0f)), ObjectAnimator.ofFloat(p42Var.V, (Property<rm4, Float>) property2, !z2 ? gl.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(p42Var.a0, (Property<c42, Float>) property2, z2 ? gl.M(44.0f) : 0.0f));
        p42Var.U.addListener(new n81((Object) this, (byte) 17));
        p42Var.U.setInterpolator(q53.g);
        p42Var.U.setDuration(180L);
        p42Var.U.start();
    }

    @Override // pb9, cc9
    public final void f() {
        X(false);
        this.Y.l0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        m85 m85Var;
        View view;
        atb atbVar = this.Y.c;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    rm4 rm4Var = new rm4(context, atbVar);
                    rm4Var.setViewType(3);
                    rm4Var.setIsSingleCell(true);
                    m85Var = rm4Var;
                } else if (i != 4) {
                    view = new View(context);
                    view.setTag(-33024);
                    return rw6.h(view, view, -1, -2);
                }
            }
            yja yjaVar = new yja(i == 1 ? 1 : 2, atbVar, context);
            yjaVar.setDrawDownloadIcon(false);
            view = yjaVar;
            return rw6.h(view, view, -1, -2);
        }
        m85Var = new m85(context, atbVar);
        view = m85Var;
        return rw6.h(view, view, -1, -2);
    }
}
