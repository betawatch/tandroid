// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class lsb extends FrameLayout implements View.OnClickListener, m28 {
    public final kh5 H;
    public final qe8 I;
    public boolean J;
    public df K;
    public long L;
    public String M;
    public final ArrayList N;
    public final ArrayList O;
    public final ArrayList P;
    public boolean Q;
    public boolean R;
    public float S;
    public ValueAnimator T;
    public boolean U;
    public int V;
    public boolean W;
    public int a;
    public int a0;
    public final dv6 b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public final HashMap d;
    public final /* synthetic */ qsb d0;
    public final FrameLayout e;
    public final pn9 f;
    public final vh6 h;
    public final hsb n;
    public final jsb r;
    public final View s;
    public final y71 w;
    public final y71 x;
    public final fsb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lsb(qsb qsbVar, Context context) {
        super(context);
        this.d0 = qsbVar;
        this.b = new dv6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.V = -1;
        int i = qsb.W1;
        kh5 kh5Var = new kh5(context, qsbVar.K0);
        this.H = kh5Var;
        fsb fsbVar = new fsb(this, context, qsbVar.K0, new csb(this, (byte) 4));
        this.y = fsbVar;
        int i2 = fqd.b5;
        hrd.h(i2, qsbVar.K0, fsbVar);
        fsbVar.setOnSearchTextChange(new dsb(this, (byte) 3));
        qe8 qe8Var = new qe8(context, qsbVar.K0);
        this.I = qe8Var;
        qe8Var.h = new csb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, an.M(56.0f) + an.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, hyg.e(-1, -1, q28.D1));
        pn9 pn9Var = new pn9(context, qsbVar.K0);
        this.f = pn9Var;
        pn9Var.setClipToPadding(false);
        pn9Var.setTranslateSelector(true);
        byte b = 2;
        hsb hsbVar = new hsb(this, context, qsbVar.K0, fsbVar, new tl8(qsbVar, b));
        this.n = hsbVar;
        pn9Var.setAdapter(hsbVar);
        hsbVar.h = pn9Var;
        vh6 vh6Var = new vh6();
        this.h = vh6Var;
        pn9Var.setLayoutManager(vh6Var);
        pn9Var.setOnScrollListener(new w82(this, b));
        pn9Var.setOnItemClickListener(new m5a((Object) this, (Object) context, (byte) 11));
        frameLayout.addView(pn9Var, hyg.c(-1.0f, -1));
        gsb gsbVar = new gsb(this);
        gsbVar.n(350L);
        gsbVar.o(c93.h);
        gsbVar.C = false;
        gsbVar.m = false;
        pn9Var.setItemAnimator(gsbVar);
        frameLayout.addView(fsbVar, hyg.e(-1, -2, 55));
        frameLayout.addView(kh5Var, hyg.e(-1, 32, 55));
        addView(qe8Var, hyg.e(-1, -2, 55));
        jsb jsbVar = new jsb(this, context);
        this.r = jsbVar;
        jsbVar.setClickable(true);
        jsbVar.setOrientation(1);
        jsbVar.setPadding(an.M(10.0f) + qsbVar.v0, an.M(10.0f), an.M(10.0f) + qsbVar.v0, an.M(10.0f));
        hrd.h(i2, qsbVar.K0, jsbVar);
        y71 y71Var = new y71(qsbVar.K0, context, true);
        this.w = y71Var;
        y71Var.setOnClickListener(new esb(this, (byte) 1));
        y71Var.f();
        jsbVar.addView(y71Var, hyg.r(-1, 48, 87));
        y71 y71Var2 = new y71(qsbVar.K0, context, false);
        this.x = y71Var2;
        y71Var2.setOnClickListener(new esb(this, b));
        y71Var2.f();
        jsbVar.addView(y71Var2, hyg.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        hrd.h(i2, qsbVar.K0, view);
        addView(view, hyg.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(jsbVar, hyg.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = an.N3(nee.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || dd9.s(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = an.N3(nee.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || dd9.s(" ", str, lowerCase2)) {
                return true;
            }
            ArrayList<uec> arrayList = user.usernames;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    uec uecVar = arrayList.get(i);
                    if (uecVar.active && an.N3(uecVar.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String lowerCase3 = an.N3(chat.title).toLowerCase();
            if (lowerCase3.startsWith(str) || dd9.s(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = an.N3(xg2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || dd9.s(" ", str, lowerCase4)) {
                return true;
            }
            ArrayList<uec> arrayList2 = chat.usernames;
            if (arrayList2 != null) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    uec uecVar2 = arrayList2.get(i2);
                    if (uecVar2.active && an.N3(uecVar2.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void a(boolean z) {
        if (this.a == 6) {
            ArrayList arrayList = this.c;
            arrayList.clear();
            int i = qsb.W1;
            arrayList.addAll(wp7.w1(this.d0.a).S1().L);
            int i2 = 0;
            while (true) {
                dv6 dv6Var = this.b;
                if (i2 >= dv6Var.m()) {
                    break;
                }
                long j = dv6Var.j(i2);
                if (!((Boolean) dv6Var.n(i2)).booleanValue()) {
                    arrayList.remove(Long.valueOf(j));
                } else if (!arrayList.contains(Long.valueOf(j))) {
                    arrayList.add(Long.valueOf(j));
                }
                i2++;
            }
            if (z) {
                h(true);
                f(true);
                g(true);
            }
        }
    }

    public final void b(int i) {
        this.a = i;
        this.b.b();
        ArrayList arrayList = this.c;
        arrayList.clear();
        HashMap hashMap = this.d;
        hashMap.clear();
        qsb qsbVar = this.d0;
        if (i == 4) {
            arrayList.addAll(qsbVar.m1);
            hashMap.putAll(qsbVar.n1);
        } else if (i == 5) {
            arrayList.addAll(qsbVar.C1);
        } else if (i == 1) {
            int i2 = qsb.W1;
            ArrayList D0 = qsbVar.D0();
            for (int i3 = 0; i3 < D0.size(); i3 = vsf.f(i3, 1, ((TLRPC.User) D0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(qsbVar.p1);
        } else if (i == 3) {
            arrayList.addAll(qsbVar.q1);
            hashMap.putAll(qsbVar.r1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        fsb fsbVar = this.y;
        fsbVar.setText("");
        fsbVar.setVisibility(i == 0 ? 8 : 0);
        fsbVar.P = true;
        this.M = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        pn9 pn9Var = this.f;
        if (i4 != 0) {
            pn9Var.B0(0);
        }
        pn9Var.requestLayout();
        this.V = -1;
    }

    public final float c() {
        int i = 0;
        float f = -w50.d(150.0f, Math.min(an.M(150.0f), this.y.O), 0);
        while (true) {
            pn9 pn9Var = this.f;
            if (i >= pn9Var.getChildCount()) {
                return f;
            }
            View childAt = pn9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        df dfVar;
        if (i != q28.V || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (dfVar = this.K) == null || this.L != chatFull.id) {
            return;
        }
        dfVar.b(350L);
        this.K = null;
        this.L = -1L;
        e(chatFull.id, chatFull.participants);
    }

    public final void e(long j, TLRPC.ChatParticipants chatParticipants) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = this.a;
        int i2 = 0;
        boolean z = i == 1 || i == 2;
        qsb qsbVar = this.d0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = qsb.W1;
                TLRPC.User b2 = wp7.w1(qsbVar.a).b2(Long.valueOf(j2));
                if (b2 != null && !nee.D(b2) && !b2.bot && b2.id != 777000 && j2 != 0) {
                    if (!z || b2.contact) {
                        arrayList.add(Long.valueOf(j2));
                    } else {
                        arrayList2.add(Long.valueOf(j2));
                    }
                    this.c.remove(Long.valueOf(j2));
                }
            }
        }
        if (arrayList2.isEmpty()) {
            this.d.put(Long.valueOf(j), arrayList);
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                this.b.k(((Long) obj).longValue(), Boolean.TRUE);
            }
            j(true);
            f(true);
            g(true);
            this.y.P = true;
            return;
        }
        if (arrayList.isEmpty()) {
            Context context = getContext();
            int i5 = qsb.W1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qsbVar.K0, context);
            alertDialog$Builder.a.X = oo6.M0(2131743988, null);
            g09.z(null, 2131752532, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = qsb.W1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, qsbVar.K0, context2);
        alertDialog$Builder2.a.X = oo6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(oo6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new hv0((Object) this, j, (Object) arrayList, (byte) 10));
        g09.z(null, 2131752532, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        qsb qsbVar = this.d0;
        y71 y71Var = this.x;
        int i2 = 0;
        y71 y71Var2 = this.w;
        if (i == 0) {
            y71Var2.setShowZero(false);
            y71Var2.setEnabled(true);
            y71Var2.c(0, z);
            if (qsbVar.E1) {
                y71Var2.i(oo6.M0(2131744004, null), z, true);
            } else if (qsbVar.S1) {
                y71Var2.i(oo6.M0(2131744004, null), z, true);
            } else {
                int i3 = qsbVar.B1;
                if (i3 == 1) {
                    y71Var2.i(oo6.M0(qsbVar.D1 ? 2131744069 : 2131744008, null), z, true);
                } else {
                    y71Var2.i(oo6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            y71Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            y71Var2.setShowZero(false);
            y71Var2.setEnabled(true);
            y71Var2.i(oo6.M0(2131744003, null), z, true);
            y71Var2.c(arrayList.size(), z);
            y71Var.setVisibility(8);
            return;
        }
        jsb jsbVar = this.r;
        if (i == 3) {
            int size = qsb.I0(arrayList, this.d).size();
            qsbVar.s1 = size;
            y71Var2.i(oo6.M0(2131744004, null), z, true);
            y71Var2.setShowZero(false);
            jsbVar.a(size <= 0, z);
            y71Var2.c(size, z);
            y71Var2.setEnabled(size > 0);
            y71Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            y71Var2.setShowZero(false);
            y71Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                y71Var2.i(oo6.M0(2131744004, null), z, true);
                y71Var2.c(0, z);
            } else {
                y71Var2.i(oo6.M0(2131744009, null), z, true);
                y71Var2.c(arrayList.size(), z);
            }
            y71Var.setVisibility(8);
            return;
        }
        if (i == 5) {
            y71Var2.setShowZero(true);
            y71Var2.setEnabled(!arrayList.isEmpty());
            y71Var2.c(arrayList.size(), z);
            y71Var.setVisibility(8);
            return;
        }
        if (i != 6) {
            if (i == 4) {
                int size2 = qsb.I0(qsbVar.m1, qsbVar.n1).size();
                qsbVar.o1 = size2;
                y71Var2.i(oo6.M0(2131744004, null), z, true);
                y71Var2.setShowZero(false);
                jsbVar.a(false, z);
                y71Var2.c(size2, z);
                y71Var2.setEnabled(true);
                y71Var.setVisibility(8);
                return;
            }
            return;
        }
        y71Var2.setShowZero(false);
        y71Var2.setEnabled(true);
        y71Var2.i(oo6.M0(2131744003, null), z, true);
        int i4 = qsb.W1;
        nob S1 = wp7.w1(qsbVar.a).S1();
        if (!S1.O) {
            while (true) {
                dv6 dv6Var = this.b;
                if (i2 >= dv6Var.m()) {
                    break;
                }
                long j = dv6Var.j(i2);
                ((Boolean) dv6Var.n(i2)).getClass();
                S1.L.contains(Long.valueOf(j));
                i2++;
            }
        } else {
            y71Var2.c(arrayList.size(), z);
        }
        y71Var.setVisibility(8);
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int U;
        qsb qsbVar = this.d0;
        ArrayList arrayList2 = qsbVar.C1;
        HashMap hashMap = qsbVar.r1;
        ArrayList arrayList3 = qsbVar.q1;
        ArrayList arrayList4 = qsbVar.p1;
        HashMap hashMap2 = qsbVar.n1;
        ArrayList arrayList5 = qsbVar.m1;
        int i = this.a;
        HashMap hashMap3 = this.d;
        ArrayList arrayList6 = this.c;
        if (i == 4) {
            arrayList5.clear();
            hashMap2.clear();
            arrayList5.addAll(arrayList6);
            hashMap2.putAll(hashMap3);
        } else if (i == 2) {
            arrayList4.clear();
            arrayList4.addAll(arrayList6);
        } else if (i == 3) {
            arrayList3.clear();
            hashMap.clear();
            arrayList3.addAll(arrayList6);
            hashMap.putAll(hashMap3);
        } else if (i == 0) {
            arrayList2.clear();
            arrayList2.addAll(arrayList6);
        }
        if (this.a == 3 && (qsbVar.G1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.V;
                if (i2 != -1) {
                    qsbVar.G1 = i2;
                }
            } else {
                this.V = qsbVar.G1;
                qsbVar.G1 = 3;
            }
        }
        HashSet I0 = qsb.I0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.P;
            if (i3 >= arrayList.size()) {
                break;
            }
            bsb bsbVar = (bsb) arrayList.get(i3);
            if (bsbVar != null) {
                byte b = bsbVar.i;
                if (b > 0) {
                    bsbVar.k = qsbVar.G1 == b;
                    bsbVar.l = false;
                } else {
                    TLRPC.User user = bsbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        bsbVar.k = contains;
                        bsbVar.l = !contains && I0.contains(Long.valueOf(bsbVar.g.id));
                    } else {
                        TLRPC.Chat chat = bsbVar.h;
                        if (chat != null) {
                            bsbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            bsbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            pn9 pn9Var = this.f;
            if (i4 >= pn9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = pn9Var.getChildAt(i4);
            if ((childAt instanceof psb) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                bsb bsbVar2 = (bsb) arrayList.get(U);
                psb psbVar = (psb) childAt;
                psbVar.c(bsbVar2.k || bsbVar2.l, z);
                TLRPC.Chat chat2 = bsbVar2.h;
                if (chat2 != null) {
                    psbVar.b(z, qsbVar.F0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (bsbVar2.l && !bsbVar2.k) {
                        r8 = 0.5f;
                    }
                    psbVar.b(z, r8);
                }
            }
            i4++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x091e  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0ca6  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0cad  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x049c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(boolean z) {
        float M;
        float M2;
        hsb hsbVar;
        boolean z2;
        boolean z3;
        float f;
        ArrayList arrayList;
        TLRPC.User b2;
        TLRPC.Chat O0;
        int i;
        ArrayList arrayList2;
        int i2;
        TLRPC.Chat O02;
        boolean z4;
        boolean z5;
        String G;
        float f2;
        boolean z6;
        boolean z7;
        boolean z8;
        String G2;
        String G3;
        ArrayList arrayList3 = this.O;
        arrayList3.clear();
        ArrayList arrayList4 = this.P;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        int i3 = this.a;
        kh5 kh5Var = this.H;
        qsb qsbVar = this.d0;
        if (i3 != 0) {
            qe8 qe8Var = this.I;
            if (i3 == 1) {
                qe8Var.e(oo6.M0(2131744023, null));
                qe8Var.d(true);
                ((yf0) qe8Var.e).c(false, 0.0f);
                arrayList4.add(bsb.d());
                arrayList4.add(bsb.c());
                arrayList4.size();
                arrayList4.add(bsb.e());
                arrayList4.add(bsb.f());
                M2 = an.M(56.0f) + 0.0f + an.M(150.0f) + an.M(32.0f);
                kh5Var.setText(oo6.M0(2131744024, null));
                i(z);
                this.J = true;
            } else if (i3 == 2) {
                qe8Var.e(oo6.M0(2131744018, null));
                qe8Var.d(true);
                ((yf0) qe8Var.e).c(false, 0.0f);
                arrayList4.add(bsb.d());
                arrayList4.add(bsb.c());
                arrayList4.size();
                arrayList4.add(bsb.e());
                arrayList4.add(bsb.f());
                M2 = an.M(56.0f) + 0.0f + an.M(150.0f) + an.M(32.0f);
                kh5Var.setText(oo6.M0(2131744019, null));
                i(z);
                this.J = true;
            } else if (i3 == 3) {
                qe8Var.e(oo6.M0(2131744016, null));
                qe8Var.d(true);
                ((yf0) qe8Var.e).c(false, 0.0f);
                arrayList4.add(bsb.d());
                arrayList4.add(bsb.c());
                arrayList4.size();
                arrayList4.add(bsb.e());
                arrayList4.add(bsb.f());
                M2 = an.M(56.0f) + 0.0f + an.M(150.0f) + an.M(32.0f);
                kh5Var.setText(oo6.M0(2131744017, null));
                i(z);
                this.J = true;
            } else if (i3 == 5) {
                qe8Var.e(oo6.M0(2131744027, null));
                qe8Var.d(qsbVar.H1);
                ((yf0) qe8Var.e).c(false, 0.0f);
                arrayList4.add(bsb.d());
                arrayList4.add(bsb.c());
                arrayList4.size();
                arrayList4.add(bsb.e());
                arrayList4.add(bsb.f());
                M2 = an.M(56.0f) + 0.0f + an.M(150.0f) + an.M(32.0f);
                kh5Var.setText(oo6.M0(2131744028, null));
                i(z);
                this.J = true;
            } else if (i3 == 6) {
                qe8Var.e(oo6.M0(2131744025, null));
                qe8Var.d(true);
                ((yf0) qe8Var.e).c(false, 0.0f);
                arrayList4.add(bsb.d());
                arrayList4.add(bsb.c());
                arrayList4.size();
                arrayList4.add(bsb.e());
                arrayList4.add(bsb.f());
                M2 = an.M(56.0f) + 0.0f + an.M(150.0f) + an.M(32.0f);
                kh5Var.setText(oo6.M0(2131744026, null));
                i(z);
                this.J = true;
            } else if (i3 == 4) {
                qe8Var.e(oo6.M0(2131744020, null));
                qe8Var.d(true);
                ((yf0) qe8Var.e).c(false, 0.0f);
                arrayList4.add(bsb.d());
                arrayList4.add(bsb.c());
                arrayList4.size();
                arrayList4.add(bsb.e());
                arrayList4.add(bsb.f());
                M = an.M(56.0f) + 0.0f + an.M(150.0f) + an.M(32.0f);
                kh5Var.setText(oo6.M0(2131744021, null));
                i(z);
                this.J = true;
                boolean isEmpty = TextUtils.isEmpty(this.M);
                if (this.a != 0) {
                    String lowerCase = an.N3(this.M).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = qsb.W1;
                        arrayList = new ArrayList();
                        wp7 w1 = wp7.w1(qsbVar.a);
                        ArrayList arrayList5 = w1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (w1.x(dialog)) {
                                boolean D = cm3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User b22 = w1.b2(Long.valueOf(j));
                                    if (b22 != null && !b22.bot && b22.id != 777000 && !nee.D(b22)) {
                                        arrayList.add(b22);
                                    }
                                } else if (cm3.y(j) && (O02 = w1.O0(Long.valueOf(-dialog.id))) != null && !xg2.c0(O02)) {
                                    arrayList.add(O02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = qsbVar.R1 && (i4 == 3 || i4 == 6);
                        wp7 w12 = wp7.w1(qsbVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = w12.y;
                        ConcurrentHashMap concurrentHashMap = a03.r(qsbVar.a).j0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (qsbVar.T1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                a03.r(qsbVar.a).A(0L, false);
                            }
                            qsbVar.T1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (cm3.D(dialog2.id)) {
                                TLRPC.User b23 = w12.b2(Long.valueOf(dialog2.id));
                                if (b23 != null && !b23.bot && b23.id != 777000 && !nee.D(b23) && !b23.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(b23.id)) != null))) {
                                    hashMap.put(Long.valueOf(b23.id), Boolean.TRUE);
                                    arrayList6.add(b23);
                                }
                            } else if (z3 && cm3.y(dialog2.id) && (O0 = w12.O0(Long.valueOf(-dialog2.id))) != null && !xg2.V(O0)) {
                                hashMap.put(Long.valueOf(-O0.id), Boolean.TRUE);
                                arrayList6.add(O0);
                            }
                            i7++;
                            z9 = z11;
                        }
                        if (concurrentHashMap != null) {
                            Iterator it = concurrentHashMap.entrySet().iterator();
                            while (it.hasNext()) {
                                Long l = (Long) ((Map.Entry) it.next()).getKey();
                                l.getClass();
                                if (!hashMap.containsKey(l) && (b2 = w12.b2(l)) != null && !b2.bot && b2.id != 777000 && !nee.D(b2)) {
                                    arrayList6.add(b2);
                                    hashMap.put(Long.valueOf(b2.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet I0 = qsb.I0(arrayList8, hashMap2);
                    ArrayList arrayList9 = this.N;
                    if (z2) {
                        if (!z) {
                            arrayList9.clear();
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                TLObject tLObject = (TLObject) arrayList.get(i8);
                                if (tLObject instanceof TLRPC.User ? arrayList8.contains(Long.valueOf(((TLRPC.User) tLObject).id)) : tLObject instanceof TLRPC.Chat ? hashMap2.containsKey(Long.valueOf(((TLRPC.Chat) tLObject).id)) : false) {
                                    arrayList9.add(tLObject);
                                }
                            }
                        }
                        int i9 = 0;
                        int i10 = 0;
                        while (i9 < arrayList9.size()) {
                            TLObject tLObject2 = (TLObject) arrayList9.get(i9);
                            if (tLObject2 instanceof TLRPC.User) {
                                TLRPC.User user = (TLRPC.User) tLObject2;
                                boolean contains = arrayList8.contains(Long.valueOf(user.id));
                                int i11 = i9;
                                int i12 = i10;
                                bsb i13 = bsb.i(user, contains, !contains && I0.contains(Long.valueOf(user.id)));
                                int i14 = this.a;
                                i13.m = i14 == 2 || i14 == 4;
                                arrayList4.add(i13);
                                f += an.M(56.0f);
                                i10 = i12 + 1;
                                i2 = i11;
                            } else {
                                int i15 = i9;
                                int i16 = i10;
                                if (tLObject2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                                    boolean containsKey = hashMap2.containsKey(Long.valueOf(chat.id));
                                    i2 = i15;
                                    bsb bsbVar = new bsb(3, true);
                                    bsbVar.h = chat;
                                    bsbVar.k = containsKey;
                                    int i17 = this.a;
                                    bsbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(bsbVar);
                                    f += an.M(56.0f);
                                    i10 = i16 + 1;
                                } else {
                                    i2 = i15;
                                    i10 = i16;
                                }
                            }
                            i9 = i2 + 1;
                        }
                        i = i10;
                    } else {
                        i = 0;
                    }
                    int i18 = 0;
                    while (i18 < arrayList.size()) {
                        TLObject tLObject3 = (TLObject) arrayList.get(i18);
                        if ((!z2 || !arrayList9.contains(tLObject3)) && d(lowerCase, tLObject3)) {
                            if (tLObject3 instanceof TLRPC.User) {
                                TLRPC.User user2 = (TLRPC.User) tLObject3;
                                boolean contains2 = arrayList8.contains(Long.valueOf(user2.id));
                                bsb i19 = bsb.i(user2, contains2, !contains2 && I0.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += an.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                bsb bsbVar2 = new bsb(3, true);
                                bsbVar2.h = chat2;
                                bsbVar2.k = containsKey2;
                                int i21 = this.a;
                                bsbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(bsbVar2);
                                f += an.M(56.0f);
                                i++;
                                i18++;
                                arrayList8 = arrayList2;
                            }
                        }
                        arrayList2 = arrayList8;
                        i18++;
                        arrayList8 = arrayList2;
                    }
                    if (!z2) {
                        if (i == 0) {
                            arrayList4.add(new bsb(5, false));
                            f += an.M(150.0f);
                        }
                        pn9 pn9Var = this.f;
                        float measuredHeight = (pn9Var != null ? ((pn9Var.getMeasuredHeight() - pn9Var.getPaddingTop()) - pn9Var.getPaddingBottom()) + (qsbVar.d ? this.a0 : 0) : ((an.q.y - an.M(56.0f)) - an.n) - an.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            bsb bsbVar3 = new bsb(-1, false);
                            bsbVar3.p = (int) measuredHeight;
                            arrayList4.add(bsbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                hsbVar = this.n;
                if (hsbVar != null) {
                    if (!z || qsbVar.G1 == 0) {
                        hsbVar.f();
                    } else {
                        hsbVar.E(arrayList3, arrayList4);
                    }
                }
                this.e.invalidate();
            }
            M = M2;
            boolean isEmpty2 = TextUtils.isEmpty(this.M);
            if (this.a != 0) {
            }
            if (this.h.t) {
            }
            hsbVar = this.n;
            if (hsbVar != null) {
            }
            this.e.invalidate();
        }
        this.J = false;
        kh5Var.setVisibility(8);
        int i22 = qsb.W1;
        int i23 = qsbVar.a;
        ArrayList arrayList10 = qsbVar.q1;
        ArrayList arrayList11 = qsbVar.m1;
        HashSet hashSet = qsbVar.t1;
        ArrayList arrayList12 = qsbVar.p1;
        ArrayList arrayList13 = wp7.w1(i23).S1().T;
        bsb bsbVar4 = new bsb(-1, false);
        bsbVar4.o = 24;
        arrayList4.add(bsbVar4);
        if (qsbVar.E1) {
            String M0 = oo6.M0(2131748428, null);
            bsb bsbVar5 = new bsb(11, false);
            bsbVar5.e = M0;
            arrayList4.add(bsbVar5);
            bsbVar4.o = an.M(72.0f) + bsbVar4.o;
        } else if (qsbVar.y1 && (qsbVar.S1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M02 = qsbVar.S1 ? oo6.M0(2131744022, null) : oo6.M0(qsbVar.D1 ? 2131744070 : 2131744011, null);
            if (qsbVar.D1) {
                G = oo6.M0(2131744071, null);
            } else {
                int i24 = qsbVar.J1;
                G = i24 != Integer.MAX_VALUE ? oo6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : oo6.M0(2131744014, null);
            }
            bsb bsbVar6 = new bsb(4, false);
            bsbVar6.e = M02;
            bsbVar6.f = G;
            arrayList4.add(bsbVar6);
            bsbVar4.o = an.M(72.0f) + bsbVar4.o;
        } else {
            String M03 = oo6.M0(qsbVar.D1 ? 2131744068 : 2131743968, null);
            bsb bsbVar7 = new bsb(8, false);
            bsbVar7.e = M03;
            arrayList4.add(bsbVar7);
            bsbVar4.o = an.M(50.0f) + bsbVar4.o;
            TLRPC.InputPeer inputPeer = qsbVar.l1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                bsb i25 = bsb.i(aee.h(qsbVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                bsbVar4.o = an.M(62.0f) + bsbVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                bsb i26 = bsb.i(wp7.w1(qsbVar.a).b2(Long.valueOf(qsbVar.l1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                bsbVar4.o = an.M(62.0f) + bsbVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat O03 = wp7.w1(qsbVar.a).O0(Long.valueOf(qsbVar.l1.channel_id));
                    bsb bsbVar8 = new bsb(3, true);
                    bsbVar8.h = O03;
                    bsbVar8.k = false;
                    bsbVar8.n = true;
                    arrayList4.add(bsbVar8);
                    z5 = xg2.V(O03);
                    bsbVar4.o = an.M(104.0f) + bsbVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat O04 = wp7.w1(qsbVar.a).O0(Long.valueOf(qsbVar.l1.chat_id));
                    bsb bsbVar9 = new bsb(3, true);
                    bsbVar9.h = O04;
                    bsbVar9.k = false;
                    bsbVar9.n = true;
                    arrayList4.add(bsbVar9);
                    bsbVar4.o = an.M(104.0f) + bsbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                bsb g = bsb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                bsbVar4.o = an.M(12.0f) + bsbVar4.o;
                if (z4) {
                    String M04 = oo6.M0(qsbVar.D1 ? 2131744067 : 2131743963, null);
                    bsb bsbVar10 = new bsb(8, false);
                    bsbVar10.e = M04;
                    arrayList4.add(bsbVar10);
                    bsbVar4.o = an.M(40.0f) + bsbVar4.o;
                }
                if (z4 || qsbVar.E1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    bsb h = bsb.h(4, qsbVar.o1, qsbVar.G1 == 4);
                    arrayList4.add(h);
                    bsbVar4.o = an.M(56.0f) + bsbVar4.o;
                    if (qsbVar.o1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = qsbVar.n1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = wp7.w1(qsbVar.a).b2((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = wp7.w1(qsbVar.a).b2((Long) arrayList11.get(0));
                        }
                    }
                    bsb h2 = bsb.h(2, arrayList12.size(), qsbVar.G1 == 2);
                    arrayList4.add(h2);
                    bsbVar4.o = an.M(56.0f) + bsbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = wp7.w1(qsbVar.a).b2((Long) arrayList12.get(0));
                    }
                    ArrayList D0 = qsbVar.D0();
                    bsb h3 = bsb.h(1, D0.size(), qsbVar.G1 == 1);
                    arrayList4.add(h3);
                    bsbVar4.o = an.M(56.0f) + bsbVar4.o;
                    if (D0.size() == 1 && (D0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) D0.get(0);
                    }
                    bsb h4 = bsb.h(3, qsbVar.s1, qsbVar.G1 == 3);
                    arrayList4.add(h4);
                    bsbVar4.o = an.M(56.0f) + bsbVar4.o;
                    if (qsbVar.s1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = qsbVar.r1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = wp7.w1(qsbVar.a).b2((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = wp7.w1(qsbVar.a).b2((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = wp7.w1(qsbVar.a).S1().N;
                    boolean z12 = qsbVar.D1;
                    arrayList4.add(bsb.g(an.S2(i27 <= 0 ? oo6.M0(z12 ? 2131744078 : 2131744169, null) : oo6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), fqd.Rc, 0, new csb(this, (byte) 3), qsbVar.K0)));
                    bsbVar4.o = an.M(80.0f) + bsbVar4.o;
                }
                if (!qsbVar.S1) {
                    if (qsbVar.D1 && !qsbVar.E1) {
                        if (qsbVar.z1) {
                            arrayList4.add(bsb.b(oo6.M0(2131748436, null), "", 5));
                            bsbVar4.o = an.M(50.0f) + bsbVar4.o;
                            arrayList4.add(bsb.b(oo6.M0(2131748442, null), "", 6));
                            bsbVar4.o = an.M(50.0f) + bsbVar4.o;
                            arrayList4.add(bsb.g(null));
                            bsbVar4.o = an.M(12.0f) + bsbVar4.o;
                        } else {
                            arrayList4.add(bsb.b(oo6.M0(2131748441, null), "", 5));
                            bsbVar4.o = an.M(50.0f) + bsbVar4.o;
                            arrayList4.add(bsb.g(oo6.M0(2131748440, null)));
                            bsbVar4.o = an.M(30.0f) + bsbVar4.o;
                        }
                    }
                    if (qsbVar.D1) {
                        String M05 = oo6.M0(2131744080, null);
                        boolean z13 = qsbVar.u1;
                        bsb bsbVar11 = new bsb(7, false);
                        bsbVar11.c = (byte) 2;
                        bsbVar11.e = M05;
                        bsbVar11.k = z13;
                        arrayList4.add(bsbVar11);
                        bsbVar4.o = an.M(50.0f) + bsbVar4.o;
                    }
                    if (!qsbVar.E1) {
                        String M06 = oo6.M0(2131744182, null);
                        boolean z14 = qsbVar.v1;
                        bsb bsbVar12 = new bsb(7, false);
                        bsbVar12.c = (byte) 0;
                        bsbVar12.e = M06;
                        bsbVar12.k = z14;
                        arrayList4.add(bsbVar12);
                        bsbVar4.o = an.M(50.0f) + bsbVar4.o;
                    }
                    if (!qsbVar.D1 && !qsbVar.E1) {
                        String M07 = oo6.M0(z4 ? 2131744108 : z5 ? 2131744107 : 2131744102, null);
                        boolean z15 = qsbVar.w1;
                        bsb bsbVar13 = new bsb(7, false);
                        bsbVar13.c = (byte) 1;
                        bsbVar13.e = M07;
                        bsbVar13.k = z15;
                        arrayList4.add(bsbVar13);
                        bsbVar4.o = an.M(50.0f) + bsbVar4.o;
                    }
                }
                z6 = qsbVar.D1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || qsbVar.E1) {
                    arrayList4.add(bsb.g(null));
                    bsbVar4.o = an.M(12.0f) + bsbVar4.o;
                } else if (!qsbVar.S1 && qsbVar.x1 && qsbVar.V1 != null) {
                    if (z6) {
                        G3 = oo6.M0(z4 ? 2131744073 : z5 ? 2131744075 : 2131744074, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = qsbVar.J1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = oo6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(bsb.g(G3));
                    bsbVar4.o = an.M(f2) + bsbVar4.o;
                }
                if (qsbVar.w1 || qsbVar.D1 || qsbVar.E1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = qsbVar.l1;
                    long m = inputPeer2 != null ? cm3.m(inputPeer2) : aee.h(qsbVar.a).e();
                    wp7.w1(qsbVar.a).S1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(oo6.M0(2131744239, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                hob b = wp7.w1(qsbVar.a).S1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(oo6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(bsb.b(oo6.M0(2131744261, null), sb, 1));
                    bsbVar4.o = an.M(50.0f) + bsbVar4.o;
                }
                if (!qsbVar.S1 && ((!qsbVar.x1 || qsbVar.V1 == null) && !(z8 = qsbVar.D1) && !qsbVar.E1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = qsbVar.J1;
                        G2 = oo6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = oo6.M0(z4 ? 2131744073 : z7 ? 2131744075 : 2131744074, null);
                    }
                    arrayList4.add(bsb.g(G2));
                    bsbVar4.o = an.M(f2) + bsbVar4.o;
                }
                if (qsbVar.w1 && qsbVar.x1 && qsbVar.V1 != null) {
                    String M08 = oo6.M0(2131744126, null);
                    BitmapDrawable bitmapDrawable = qsbVar.U1;
                    bsb bsbVar14 = new bsb(9, false);
                    bsbVar14.e = M08;
                    bsbVar14.d = bitmapDrawable;
                    bsbVar14.q = (byte) 0;
                    arrayList4.add(bsbVar14);
                    bsbVar4.o = an.M(50.0f) + bsbVar4.o;
                    arrayList4.add(bsb.g(oo6.M0(2131744125, null)));
                    bsbVar4.o = an.M(72.0f) + bsbVar4.o;
                }
                if (qsbVar.E1) {
                    arrayList4.add(bsb.b(oo6.M0(2131748436, null), "", 5));
                    bsbVar4.o = an.M(50.0f) + bsbVar4.o;
                    arrayList4.add(bsb.g(null));
                    bsbVar4.o = an.M(52.0f) + bsbVar4.o;
                }
                if (qsbVar.D1 && qsbVar.u1) {
                    String M09 = oo6.M0(2131748445, null);
                    bsb bsbVar15 = new bsb(8, false);
                    bsbVar15.e = M09;
                    arrayList4.add(bsbVar15);
                    bsbVar4.o = an.M(40.0f) + bsbVar4.o;
                    bsb bsbVar16 = new bsb(10, false);
                    bsbVar16.q = (byte) 8;
                    arrayList4.add(bsbVar16);
                    bsbVar4.o = an.M(75.0f) + bsbVar4.o;
                    arrayList4.add(bsb.g(oo6.M0(2131748443, null)));
                    bsbVar4.o = an.M(50.0f) + bsbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            bsb g2 = bsb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            bsbVar4.o = an.M(12.0f) + bsbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!qsbVar.S1) {
            }
            z6 = qsbVar.D1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(bsb.g(null));
            bsbVar4.o = an.M(12.0f) + bsbVar4.o;
            if (qsbVar.w1) {
            }
            z7 = z5;
            if (!qsbVar.S1) {
                if (z8) {
                }
                arrayList4.add(bsb.g(G2));
                bsbVar4.o = an.M(f2) + bsbVar4.o;
            }
            if (qsbVar.w1) {
                String M082 = oo6.M0(2131744126, null);
                BitmapDrawable bitmapDrawable2 = qsbVar.U1;
                bsb bsbVar142 = new bsb(9, false);
                bsbVar142.e = M082;
                bsbVar142.d = bitmapDrawable2;
                bsbVar142.q = (byte) 0;
                arrayList4.add(bsbVar142);
                bsbVar4.o = an.M(50.0f) + bsbVar4.o;
                arrayList4.add(bsb.g(oo6.M0(2131744125, null)));
                bsbVar4.o = an.M(72.0f) + bsbVar4.o;
            }
            if (qsbVar.E1) {
            }
            if (qsbVar.D1) {
                String M092 = oo6.M0(2131748445, null);
                bsb bsbVar152 = new bsb(8, false);
                bsbVar152.e = M092;
                arrayList4.add(bsbVar152);
                bsbVar4.o = an.M(40.0f) + bsbVar4.o;
                bsb bsbVar162 = new bsb(10, false);
                bsbVar162.q = (byte) 8;
                arrayList4.add(bsbVar162);
                bsbVar4.o = an.M(75.0f) + bsbVar4.o;
                arrayList4.add(bsb.g(oo6.M0(2131748443, null)));
                bsbVar4.o = an.M(50.0f) + bsbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!qsbVar.S1) {
        }
        z6 = qsbVar.D1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(bsb.g(null));
        bsbVar4.o = an.M(12.0f) + bsbVar4.o;
        if (qsbVar.w1) {
        }
        z7 = z5;
        if (!qsbVar.S1) {
        }
        if (qsbVar.w1) {
        }
        if (qsbVar.E1) {
        }
        if (qsbVar.D1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.M);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        hsbVar = this.n;
        if (hsbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        kh5 kh5Var = this.H;
        if (kh5Var == null) {
            return;
        }
        byte b = 0;
        if (qsb.I0(this.c, this.d).size() > 0) {
            kh5Var.a(oo6.M0(2131743079, null), new esb(this, b));
            return;
        }
        if (z) {
            kh5Var.setRightText(null);
            return;
        }
        mk mkVar = kh5Var.b;
        mkVar.c(null, false, true);
        mkVar.setOnClickListener(null);
        mkVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        fsb fsbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet I0 = qsb.I0(this.c, this.d);
        int i = this.a;
        qsb qsbVar = this.d0;
        if (i == 3) {
            qsbVar.s1 = I0.size();
        } else if (i == 4) {
            qsbVar.o1 = I0.size();
        }
        wp7 w1 = wp7.w1(qsbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            fsbVar = this.y;
            ArrayList arrayList4 = fsbVar.e;
            arrayList = fsbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            ap5 ap5Var = (ap5) arrayList.get(i2);
            if (!I0.contains(Long.valueOf(ap5Var.getUid()))) {
                arrayList2.add(ap5Var);
            }
            i2++;
        }
        Iterator it = I0.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    Object b2 = longValue >= 0 ? w1.b2(l) : w1.O0(l);
                    if (b2 != null) {
                        ap5 ap5Var2 = new ap5(getContext(), b2, null, true, qsbVar.K0);
                        ap5Var2.setOnClickListener(this);
                        arrayList3.add(ap5Var2);
                    }
                } else if (((ap5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        fka fkaVar = fsbVar.d;
        ArrayList arrayList5 = fkaVar.e;
        ArrayList arrayList6 = fkaVar.d;
        ArrayList arrayList7 = fkaVar.f;
        nsb nsbVar = (nsb) fkaVar.n;
        nsbVar.L = true;
        ArrayList arrayList8 = nsbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = fkaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((ap5) arrayList2.get(i4)).setOnClickListener(null);
        }
        fkaVar.c();
        if (z) {
            fkaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            fkaVar.b = animatorSet;
            animatorSet.addListener(new msb(fkaVar, arrayList2, objArr == true ? 1 : 0));
            arrayList7.clear();
            arrayList6.clear();
            arrayList5.clear();
            int i5 = 0;
            while (true) {
                int size = arrayList2.size();
                property = View.ALPHA;
                property2 = View.SCALE_Y;
                property3 = View.SCALE_X;
                if (i5 >= size) {
                    break;
                }
                ap5 ap5Var3 = (ap5) arrayList2.get(i5);
                arrayList5.add(ap5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(ap5Var3, (Property<ap5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ap5Var3, (Property<ap5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ap5Var3, (Property<ap5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                ap5 ap5Var4 = (ap5) arrayList3.get(i6);
                arrayList6.add(ap5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(ap5Var4, (Property<ap5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ap5Var4, (Property<ap5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ap5Var4, (Property<ap5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                fkaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            fkaVar.b = null;
            fkaVar.c = false;
            nsbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            fkaVar.addView((View) arrayList3.get(i8));
        }
        fkaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.Q;
        boolean z2 = false;
        fsb fsbVar = this.y;
        if (z || this.b0 || getTranslationX() != 0.0f) {
            this.R = false;
            ValueAnimator valueAnimator = this.T;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.T = null;
            }
            fsbVar.setTranslationY(c);
        } else if (!this.R || Math.abs(this.S - c) > 1.0f) {
            this.R = true;
            ValueAnimator valueAnimator2 = this.T;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.T = null;
            }
            float translationY = fsbVar.getTranslationY();
            this.S = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.T = ofFloat;
            ofFloat.addUpdateListener(new zqb(this, (byte) 2));
            this.T.addListener(new xbb(this, (byte) 9));
            this.T.setInterpolator(new LinearInterpolator());
            this.T.setDuration(180L);
            this.T.start();
        }
        boolean z3 = this.J;
        qe8 qe8Var = this.I;
        if (!z3) {
            qe8Var.setVisibility(8);
            return;
        }
        qe8Var.setVisibility(0);
        float f = -qe8Var.getHeight();
        int i = 0;
        while (true) {
            pn9 pn9Var = this.f;
            if (i >= pn9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = pn9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.U != z2) {
            this.U = z2;
            ((yf0) qe8Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        qe8Var.setTranslationY(Math.max(an.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = qsb.W1;
        q28.f(this.d0.a).b(this, q28.V);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        fsb fsbVar = this.y;
        if (!fsbVar.e.contains(view)) {
            return;
        }
        ap5 ap5Var = (ap5) view;
        if (!ap5Var.H) {
            ap5 ap5Var2 = fsbVar.f;
            if (ap5Var2 != null) {
                ap5Var2.a();
                fsbVar.f = null;
            }
            fsbVar.f = ap5Var;
            ap5Var.b();
            return;
        }
        fsbVar.f = null;
        fka fkaVar = fsbVar.d;
        nsb nsbVar = (nsb) fkaVar.n;
        nsbVar.L = true;
        nsbVar.e.remove(ap5Var);
        ap5Var.setOnClickListener(null);
        fkaVar.c();
        fkaVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        fkaVar.b = animatorSet;
        animatorSet.addListener(new ag8((Object) fkaVar, (Object) ap5Var, (byte) 20));
        ArrayList arrayList = fkaVar.h;
        arrayList.clear();
        arrayList.add(ap5Var);
        ArrayList arrayList2 = fkaVar.d;
        arrayList2.clear();
        fkaVar.e.clear();
        arrayList2.add(ap5Var);
        ArrayList arrayList3 = fkaVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(ap5Var, (Property<ap5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(ap5Var, (Property<ap5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(ap5Var, (Property<ap5, Float>) View.ALPHA, 1.0f, 0.0f));
        fkaVar.requestLayout();
        long uid = ap5Var.getUid();
        Iterator it = this.d.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            ArrayList arrayList4 = this.c;
            if (!hasNext) {
                arrayList4.remove(Long.valueOf(uid));
                g(true);
                f(true);
                return;
            } else {
                Map.Entry entry = (Map.Entry) it.next();
                if (((ArrayList) entry.getValue()).contains(Long.valueOf(uid))) {
                    it.remove();
                    arrayList4.addAll((Collection) entry.getValue());
                    arrayList4.remove(Long.valueOf(uid));
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = qsb.W1;
        q28.f(this.d0.a).n(this, q28.V);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = qsb.W1;
        qsb qsbVar = this.d0;
        int i4 = qsbVar.e;
        if (i4 > 0) {
            this.a0 = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, an.m + (this.a == 0 ? 0 : an.M(56.0f)), 0, 0);
        boolean z = this.c0;
        boolean z2 = qsbVar.d;
        jsb jsbVar = this.r;
        pn9 pn9Var = this.f;
        if (z != z2) {
            float c = c();
            if (qsbVar.d && c + Math.min(an.M(150.0f), this.y.O) > pn9Var.getPaddingTop()) {
                xh6 xh6Var = new xh6(getContext(), 2, 0.7f);
                xh6Var.a = 1;
                xh6Var.p = -an.M(56.0f);
                this.h.v0(xh6Var);
            }
            int i5 = this.a;
            boolean z3 = qsbVar.d;
            View view = this.s;
            if (i5 == 0) {
                jsbVar.setTranslationY(z3 ? this.a0 : 0.0f);
                view.setTranslationY(qsbVar.d ? this.a0 : 0.0f);
            } else {
                int i6 = this.a0;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = jsbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    jsbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                jsbVar.d = ofFloat;
                ofFloat.addUpdateListener(new isb(jsbVar, (byte) 1));
                jsbVar.d.addListener(new xbb(jsbVar, (byte) 10));
                jsbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = jsbVar.d;
                c93 c93Var = kb.w;
                valueAnimator2.setInterpolator(c93Var);
                jsbVar.d.start();
                view.setTranslationY(qsbVar.d ? this.a0 : -r5);
                this.b0 = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(c93Var).withEndAction(new csb(this, b)).start();
            }
            this.c0 = qsbVar.d;
        }
        pn9Var.setPadding(0, 0, 0, jsbVar.getMeasuredHeight());
    }
}
