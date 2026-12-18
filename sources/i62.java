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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class i62 extends wm9 {
    public hp4 H;
    public long I;
    public long J;
    public int K;
    public String M;
    public String N;
    public String O;
    public boolean W;
    public int X;
    public boolean Z;
    public final /* synthetic */ j62 b0;
    public final Context r;
    public d62 w;
    public e02 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final ho4 L = new ho4(0, 0);
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public final ArrayList R = new ArrayList();
    public final SparseArray S = new SparseArray();
    public final ArrayList T = new ArrayList();
    public final HashMap U = new HashMap();
    public final ArrayList V = new ArrayList();
    public final ro Y = new ro((int[]) null);
    public final o1 a0 = new o1(this, 17);

    public i62(j62 j62Var, Context context) {
        this.b0 = j62Var;
        this.r = context;
    }

    @Override // jm9
    public final String F(int i) {
        return null;
    }

    @Override // jm9
    public final void G(bn9 bn9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // wm9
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

    @Override // wm9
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

    @Override // wm9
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

    @Override // wm9
    public final int R() {
        ArrayList arrayList = this.T;
        if (arrayList.isEmpty()) {
            return 2;
        }
        return arrayList.size() + (!this.Z ? 1 : 0) + 2;
    }

    @Override // wm9
    public final View T(int i, View view) {
        f6c f6cVar = this.b0.c;
        og5 og5Var = (og5) view;
        if (og5Var == null) {
            og5Var = new og5(this.r, f6cVar);
            og5Var.setBackgroundColor(j6c.u0(j6c.Y6, f6cVar) & (-218103809));
        }
        if (i == 0 || (i == 1 && this.s.isEmpty())) {
            og5Var.setAlpha(0.0f);
            return og5Var;
        }
        int i2 = i - 1;
        ArrayList arrayList = this.T;
        if (i2 < arrayList.size()) {
            og5Var.setAlpha(1.0f);
            if (((ArrayList) this.U.get((String) arrayList.get(i2))) != null) {
                og5Var.setText((i2 != 0 || this.s.isEmpty()) ? on6.e0(((ug7) r0.get(0)).k.date, false) : on6.M0(2131749237, null));
            }
        }
        return view;
    }

    @Override // wm9
    public final void W(int i, int i2, co9 co9Var) {
        int i3 = i2;
        int i4 = co9Var.f;
        View view = co9Var.a;
        if (i4 == 2 || i4 == 3) {
            return;
        }
        HashMap hashMap = this.U;
        ArrayList arrayList = this.T;
        boolean z = false;
        if (i4 == 0) {
            int i5 = i - 1;
            if (((ArrayList) hashMap.get((String) arrayList.get(i5))) != null) {
                ((og5) view).setText((i5 != 0 || this.s.isEmpty()) ? on6.e0(((ug7) r3.get(0)).k.date, false) : on6.M0(2131749237, null));
                return;
            }
            return;
        }
        if (i4 == 1 || i4 == 4) {
            jwa jwaVar = (jwa) view;
            if (i == 0) {
                c62 c62Var = (c62) O(S(i3), Q(i3));
                int i6 = c62Var.a;
                if (i6 != 0) {
                    jwaVar.d(c62Var.b, c62Var.c, null, null, i6, false);
                } else {
                    jwaVar.d(c62Var.b, c62Var.c, c62Var.d.toUpperCase().substring(0, Math.min(c62Var.d.length(), 4)), c62Var.e, 0, false);
                }
                File file = c62Var.f;
                j62 j62Var = this.b0;
                if (file != null) {
                    jwaVar.b(j62Var.j0.containsKey(file.toString()), !j62Var.m0);
                    return;
                } else {
                    jwaVar.b(false, !j62Var.m0);
                    return;
                }
            }
            int i7 = i - 1;
            if (i7 != 0 || !this.s.isEmpty()) {
                i3--;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList2 != null) {
                ug7 ug7Var = (ug7) arrayList2.get(i3);
                boolean z2 = jwaVar.getMessage() != null && jwaVar.getMessage().f1() == ug7Var.f1();
                if (i3 != arrayList2.size() - 1 || (i7 == arrayList.size() - 1 && this.W)) {
                    z = true;
                }
                jwaVar.c(ug7Var, z);
                jwaVar.getViewTreeObserver().addOnPreDrawListener(new h62(this, jwaVar, ug7Var, z2, (byte) 0));
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        j62 j62Var = this.b0;
        b62 b62Var = j62Var.P;
        x52 x52Var = j62Var.N;
        e02 e02Var = this.x;
        if (e02Var != null) {
            cm.r(e02Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (x52Var.getAdapter() != b62Var) {
                x52Var.setAdapter(b62Var);
            }
            f();
        } else {
            e02 e02Var2 = new e02(this, str, (byte) 14);
            this.x = e02Var2;
            cm.g3(e02Var2, 300L);
        }
        if (j62Var.o0 || !b62Var.f.isEmpty()) {
            return;
        }
        int i = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            ArrayList arrayList = this.V;
            if (i >= arrayList.size()) {
                Z(j2, j3, j4, jp4.o3[2], str, z);
                return;
            }
            hp4 hp4Var = (hp4) arrayList.get(i);
            byte b = hp4Var.d;
            if (b == 4) {
                TLObject tLObject = hp4Var.f;
                if (tLObject instanceof TLRPC.User) {
                    j = ((TLRPC.User) tLObject).id;
                } else if (tLObject instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) tLObject).id;
                }
                j2 = j;
            } else if (b == 6) {
                fp4 fp4Var = hp4Var.g;
                j3 = fp4Var.b;
                j4 = fp4Var.c;
            }
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [d62, java.lang.Runnable] */
    public final void Z(final long j, final long j2, final long j3, hp4 hp4Var, final String str, boolean z) {
        j62 j62Var = this.b0;
        x52 x52Var = j62Var.N;
        w52 w52Var = j62Var.d0;
        Locale locale = Locale.ENGLISH;
        final String str2 = j + j2 + j3 + ((int) hp4Var.d) + str;
        String str3 = this.M;
        final boolean z2 = str3 != null && str3.equals(str2);
        boolean z3 = !z2 && z;
        this.H = hp4Var;
        this.y = j;
        this.I = j2;
        this.J = j3;
        d62 d62Var = this.w;
        if (d62Var != null) {
            cm.r(d62Var);
        }
        o1 o1Var = this.a0;
        cm.r(o1Var);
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
            w52Var.setVisibility(0);
            f();
            this.X++;
            if (x52Var.getPinnedHeader() != null) {
                x52Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.W = true;
        f();
        if (!z2) {
            o1Var.run();
            w52Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.X;
        this.X = i;
        final k5 a = k5.a(ztc.w0);
        ?? r0 = new Runnable() { // from class: d62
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
                final i62 i62Var = i62.this;
                ArrayList arrayList5 = i62Var.R;
                final long j6 = j;
                final String str4 = str;
                final long j7 = j2;
                long j8 = j3;
                final boolean z4 = z2;
                if (j6 != 0) {
                    TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                    tL_messages_search.q = str4;
                    tL_messages_search.limit = 20;
                    tL_messages_search.filter = i62Var.H.e;
                    tL_messages_search.peer = ep7.s1(i3).j1(j6);
                    if (j7 > 0) {
                        tL_messages_search.min_date = (int) (j7 / 1000);
                    }
                    if (j8 > 0) {
                        tL_messages_search.max_date = (int) (j8 / 1000);
                    }
                    if (z4 && str4.equals(i62Var.N) && !arrayList5.isEmpty()) {
                        tL_messages_search.offset_id = ((ug7) y40.g(1, arrayList5)).f1();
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
                        sr7.a0(i3).P0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i2;
                    tL_messages_searchGlobal2.q = str4;
                    tL_messages_searchGlobal2.filter = i62Var.H.e;
                    if (j7 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                    }
                    if (j4 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j4 / 1000);
                    }
                    if (z4 && str4.equals(i62Var.N) && !arrayList5.isEmpty()) {
                        ug7 ug7Var = (ug7) y40.g(1, arrayList5);
                        tL_messages_searchGlobal2.offset_id = ug7Var.f1();
                        tL_messages_searchGlobal2.offset_rate = i62Var.K;
                        TLRPC.Peer peer = ug7Var.k.peer_id;
                        long j9 = peer.channel_id;
                        if (j9 == 0) {
                            j9 = peer.chat_id;
                            if (j9 == 0) {
                                j5 = peer.user_id;
                                tL_messages_searchGlobal2.offset_peer = ep7.s1(i3).j1(j5);
                                tL_messages_searchGlobal = tL_messages_searchGlobal2;
                            }
                        }
                        j5 = -j9;
                        tL_messages_searchGlobal2.offset_peer = ep7.s1(i3).j1(j5);
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    } else {
                        tL_messages_searchGlobal2.offset_rate = 0;
                        tL_messages_searchGlobal2.offset_id = 0;
                        tL_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                }
                i62Var.N = str4;
                i62Var.M = str2;
                final ArrayList arrayList7 = new ArrayList();
                jp4.I1(i62Var.N, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i4 = i;
                final k5 k5Var3 = k5Var;
                connectionsManager.sendRequest(tL_messages_searchGlobal, new RequestDelegate() { // from class: e62
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList8 = new ArrayList();
                        k5 k5Var4 = k5Var3;
                        String str5 = str4;
                        if (tL_error == null) {
                            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                            int size = messages_messages.messages.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                ug7 ug7Var2 = new ug7(k5Var4.a, messages_messages.messages.get(i5), false, true);
                                ug7Var2.R5(str5, true);
                                arrayList8.add(ug7Var2);
                            }
                        }
                        cm.f3(new ki1(i62.this, i4, tL_error, tLObject, k5Var4, z4, str5, arrayList8, j6, j7, arrayList4, arrayList7));
                    }
                });
            }
        };
        this.w = r0;
        cm.g3(r0, (!z2 || arrayList3.isEmpty()) ? 350L : 0L);
        j62Var.b0.setViewType(3);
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
        j62 j62Var = this.b0;
        jp4 jp4Var = j62Var.W;
        int i = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList3 = this.V;
            if (i >= arrayList3.size()) {
                break;
            }
            if (((hp4) arrayList3.get(i)).a()) {
                z3 = true;
            } else if (((hp4) arrayList3.get(i)).d == 4) {
                z4 = true;
            } else if (((hp4) arrayList3.get(i)).d == 6) {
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
                jp4Var.K1(arrayList, arrayList2, false);
                z2 = true;
                if (!z2) {
                    jp4Var.K1(null, null, false);
                }
                jp4Var.setEnabled(z2);
                Object tag = jp4Var.getTag();
                if (z2) {
                    if (tag == null) {
                        return;
                    }
                } else if (tag != null) {
                    return;
                }
                jp4Var.setTag(z2 ? 1 : null);
                animatorSet = j62Var.a0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z2) {
                    jp4Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                j62Var.a0 = animatorSet2;
                x52 x52Var = j62Var.N;
                Property property = View.TRANSLATION_Y;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(x52Var, (Property<x52, Float>) property, !z2 ? cm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(jp4Var, (Property<jp4, Float>) property, !z2 ? 0.0f : -cm.M(44.0f)), ObjectAnimator.ofFloat(j62Var.b0, (Property<js4, Float>) property, !z2 ? cm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(j62Var.d0, (Property<w52, Float>) property, z2 ? cm.M(44.0f) : 0.0f));
                j62Var.a0.addListener(new fa1((Object) this, (byte) 18));
                j62Var.a0.setInterpolator(i83.g);
                j62Var.a0.setDuration(180L);
                j62Var.a0.start();
            }
        }
        z2 = false;
        if (!z2) {
        }
        jp4Var.setEnabled(z2);
        Object tag2 = jp4Var.getTag();
        if (z2) {
        }
        jp4Var.setTag(z2 ? 1 : null);
        animatorSet = j62Var.a0;
        if (animatorSet != null) {
        }
        if (z2) {
        }
        AnimatorSet animatorSet22 = new AnimatorSet();
        j62Var.a0 = animatorSet22;
        x52 x52Var2 = j62Var.N;
        Property property2 = View.TRANSLATION_Y;
        animatorSet22.playTogether(ObjectAnimator.ofFloat(x52Var2, (Property<x52, Float>) property2, !z2 ? cm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(jp4Var, (Property<jp4, Float>) property2, !z2 ? 0.0f : -cm.M(44.0f)), ObjectAnimator.ofFloat(j62Var.b0, (Property<js4, Float>) property2, !z2 ? cm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(j62Var.d0, (Property<w52, Float>) property2, z2 ? cm.M(44.0f) : 0.0f));
        j62Var.a0.addListener(new fa1((Object) this, (byte) 18));
        j62Var.a0.setInterpolator(i83.g);
        j62Var.a0.setDuration(180L);
        j62Var.a0.start();
    }

    @Override // wm9, gn9
    public final void f() {
        X(false);
        this.b0.l0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        og5 og5Var;
        View view;
        f6c f6cVar = this.b0.c;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    js4 js4Var = new js4(context, f6cVar);
                    js4Var.setViewType(3);
                    js4Var.setIsSingleCell(true);
                    og5Var = js4Var;
                } else if (i != 4) {
                    view = new View(context);
                    view.setTag(-33024);
                    return ny6.g(view, view, -1, -2);
                }
            }
            jwa jwaVar = new jwa(i == 1 ? 1 : 2, f6cVar, context);
            jwaVar.setDrawDownloadIcon(false);
            view = jwaVar;
            return ny6.g(view, view, -1, -2);
        }
        og5Var = new og5(context, f6cVar);
        view = og5Var;
        return ny6.g(view, view, -1, -2);
    }
}
