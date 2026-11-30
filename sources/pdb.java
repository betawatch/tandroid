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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class pdb extends FrameLayout implements View.OnClickListener, hq7 {
    public final p75 E;
    public final f28 F;
    public boolean G;
    public id H;
    public long I;
    public String J;
    public final ArrayList K;
    public final ArrayList L;
    public final ArrayList M;
    public boolean N;
    public boolean O;
    public float P;
    public ValueAnimator Q;
    public boolean R;
    public int S;
    public boolean T;
    public int U;
    public boolean V;
    public boolean W;
    public int a;
    public final /* synthetic */ udb a0;
    public final ik6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final ra9 f;
    public final e76 h;
    public final ldb n;
    public final ndb r;
    public final View s;
    public final d51 w;
    public final d51 x;
    public final jdb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pdb(udb udbVar, Context context) {
        super(context);
        this.a0 = udbVar;
        this.b = new ik6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = udb.X1;
        p75 p75Var = new p75(context, udbVar.J0);
        this.E = p75Var;
        jdb jdbVar = new jdb(this, context, udbVar.J0, new gdb(this, (byte) 4));
        this.y = jdbVar;
        int i2 = xrb.h5;
        vsb.h(i2, udbVar.J0, jdbVar);
        jdbVar.setOnSearchTextChange(new hdb(this, (byte) 3));
        f28 f28Var = new f28(context, udbVar.J0);
        this.F = f28Var;
        f28Var.h = new gdb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, hl.M(56.0f) + hl.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, rwe.e(-1, -1, lq7.D1));
        ra9 ra9Var = new ra9(context, udbVar.J0);
        this.f = ra9Var;
        ra9Var.setClipToPadding(false);
        ra9Var.setTranslateSelector(true);
        byte b = 2;
        ldb ldbVar = new ldb(this, context, udbVar.J0, jdbVar, new g98(udbVar, b));
        this.n = ldbVar;
        ra9Var.setAdapter(ldbVar);
        ldbVar.h = ra9Var;
        e76 e76Var = new e76();
        this.h = e76Var;
        ra9Var.setLayoutManager(e76Var);
        ra9Var.setOnScrollListener(new t52(this, b));
        ra9Var.setOnItemClickListener(new r0a(this, context, (byte) 7));
        frameLayout.addView(ra9Var, rwe.c(-1.0f, -1));
        kdb kdbVar = new kdb(this);
        kdbVar.n(350L);
        kdbVar.o(v43.h);
        kdbVar.C = false;
        kdbVar.m = false;
        ra9Var.setItemAnimator(kdbVar);
        frameLayout.addView(jdbVar, rwe.e(-1, -2, 55));
        frameLayout.addView(p75Var, rwe.e(-1, 32, 55));
        addView(f28Var, rwe.e(-1, -2, 55));
        ndb ndbVar = new ndb(this, context);
        this.r = ndbVar;
        ndbVar.setClickable(true);
        ndbVar.setOrientation(1);
        ndbVar.setPadding(hl.M(10.0f) + udbVar.u0, hl.M(10.0f), hl.M(10.0f) + udbVar.u0, hl.M(10.0f));
        vsb.h(i2, udbVar.J0, ndbVar);
        d51 d51Var = new d51(udbVar.J0, context, true);
        this.w = d51Var;
        d51Var.setOnClickListener(new idb(this, (byte) 1));
        d51Var.f();
        ndbVar.addView(d51Var, rwe.r(-1, 48, 87));
        d51 d51Var2 = new d51(udbVar.J0, context, false);
        this.x = d51Var2;
        d51Var2.setOnClickListener(new idb(this, b));
        d51Var2.f();
        ndbVar.addView(d51Var2, rwe.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        vsb.h(i2, udbVar.J0, view);
        addView(view, rwe.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(ndbVar, rwe.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = hl.J3(jfc.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || jl9.s(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = hl.J3(jfc.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || jl9.s(" ", str, lowerCase2)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList = user.usernames;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.TL_username tL_username = arrayList.get(i);
                    if (tL_username.active && hl.J3(tL_username.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String lowerCase3 = hl.J3(chat.title).toLowerCase();
            if (lowerCase3.startsWith(str) || jl9.s(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = hl.J3(gd2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || jl9.s(" ", str, lowerCase4)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
            if (arrayList2 != null) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                    if (tL_username2.active && hl.J3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = udb.X1;
            arrayList.addAll(ef7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                ik6 ik6Var = this.b;
                if (i2 >= ik6Var.m()) {
                    break;
                }
                long j = ik6Var.j(i2);
                if (!((Boolean) ik6Var.n(i2)).booleanValue()) {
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
        udb udbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(udbVar.n1);
            hashMap.putAll(udbVar.o1);
        } else if (i == 5) {
            arrayList.addAll(udbVar.D1);
        } else if (i == 1) {
            int i2 = udb.X1;
            ArrayList I0 = udbVar.I0();
            for (int i3 = 0; i3 < I0.size(); i3 = rse.c(i3, 1, ((TLRPC.User) I0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(udbVar.q1);
        } else if (i == 3) {
            arrayList.addAll(udbVar.r1);
            hashMap.putAll(udbVar.s1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        jdb jdbVar = this.y;
        jdbVar.setText("");
        jdbVar.setVisibility(i == 0 ? 8 : 0);
        jdbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        ra9 ra9Var = this.f;
        if (i4 != 0) {
            ra9Var.y0(0);
        }
        ra9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -b00.d(150.0f, Math.min(hl.M(150.0f), this.y.L), 0);
        while (true) {
            ra9 ra9Var = this.f;
            if (i >= ra9Var.getChildCount()) {
                return f;
            }
            View childAt = ra9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        id idVar;
        if (i != lq7.T || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (idVar = this.H) == null || this.I != chatFull.id) {
            return;
        }
        idVar.b(350L);
        this.H = null;
        this.I = -1L;
        e(chatFull.id, chatFull.participants);
    }

    public final void e(long j, TLRPC.ChatParticipants chatParticipants) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = this.a;
        int i2 = 0;
        boolean z = i == 1 || i == 2;
        udb udbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = udb.X1;
                TLRPC.User X1 = ef7.s1(udbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !jfc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
                    if (!z || X1.contact) {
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
            this.y.M = true;
            return;
        }
        if (arrayList.isEmpty()) {
            Context context = getContext();
            int i5 = udb.X1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, udbVar.J0, context);
            alertDialog$Builder.a.U = xd6.M0(2131744184, null);
            tn8.y(null, 2131752562, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = udb.X1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, udbVar.J0, context2);
        alertDialog$Builder2.a.U = xd6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(xd6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new ps0((Object) this, j, (Object) arrayList, (byte) 10));
        tn8.y(null, 2131752562, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        udb udbVar = this.a0;
        d51 d51Var = this.x;
        int i2 = 0;
        d51 d51Var2 = this.w;
        if (i == 0) {
            d51Var2.setShowZero(false);
            d51Var2.setEnabled(true);
            d51Var2.c(0, z);
            if (udbVar.F1) {
                d51Var2.i(xd6.M0(2131744200, null), z, true);
            } else if (udbVar.T1) {
                d51Var2.i(xd6.M0(2131744200, null), z, true);
            } else {
                int i3 = udbVar.C1;
                if (i3 == 1) {
                    d51Var2.i(xd6.M0(udbVar.E1 ? 2131744265 : 2131744204, null), z, true);
                } else {
                    d51Var2.i(xd6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            d51Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            d51Var2.setShowZero(false);
            d51Var2.setEnabled(true);
            d51Var2.i(xd6.M0(2131744199, null), z, true);
            d51Var2.c(arrayList.size(), z);
            d51Var.setVisibility(8);
            return;
        }
        ndb ndbVar = this.r;
        if (i == 3) {
            int size = udb.N0(arrayList, this.d).size();
            udbVar.t1 = size;
            d51Var2.i(xd6.M0(2131744200, null), z, true);
            d51Var2.setShowZero(false);
            ndbVar.a(size <= 0, z);
            d51Var2.c(size, z);
            d51Var2.setEnabled(size > 0);
            d51Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            d51Var2.setShowZero(false);
            d51Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                d51Var2.i(xd6.M0(2131744200, null), z, true);
                d51Var2.c(0, z);
            } else {
                d51Var2.i(xd6.M0(2131744205, null), z, true);
                d51Var2.c(arrayList.size(), z);
            }
            d51Var.setVisibility(8);
            return;
        }
        if (i == 5) {
            d51Var2.setShowZero(true);
            d51Var2.setEnabled(!arrayList.isEmpty());
            d51Var2.c(arrayList.size(), z);
            d51Var.setVisibility(8);
            return;
        }
        if (i != 6) {
            if (i == 4) {
                int size2 = udb.N0(udbVar.n1, udbVar.o1).size();
                udbVar.p1 = size2;
                d51Var2.i(xd6.M0(2131744200, null), z, true);
                d51Var2.setShowZero(false);
                ndbVar.a(false, z);
                d51Var2.c(size2, z);
                d51Var2.setEnabled(true);
                d51Var.setVisibility(8);
                return;
            }
            return;
        }
        d51Var2.setShowZero(false);
        d51Var2.setEnabled(true);
        d51Var2.i(xd6.M0(2131744199, null), z, true);
        int i4 = udb.X1;
        z9b O1 = ef7.s1(udbVar.a).O1();
        if (!O1.O) {
            while (true) {
                ik6 ik6Var = this.b;
                if (i2 >= ik6Var.m()) {
                    break;
                }
                long j = ik6Var.j(i2);
                ((Boolean) ik6Var.n(i2)).getClass();
                O1.L.contains(Long.valueOf(j));
                i2++;
            }
        } else {
            d51Var2.c(arrayList.size(), z);
        }
        d51Var.setVisibility(8);
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int S;
        udb udbVar = this.a0;
        ArrayList arrayList2 = udbVar.D1;
        HashMap hashMap = udbVar.s1;
        ArrayList arrayList3 = udbVar.r1;
        ArrayList arrayList4 = udbVar.q1;
        HashMap hashMap2 = udbVar.o1;
        ArrayList arrayList5 = udbVar.n1;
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
        if (this.a == 3 && (udbVar.H1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    udbVar.H1 = i2;
                }
            } else {
                this.S = udbVar.H1;
                udbVar.H1 = 3;
            }
        }
        HashSet N0 = udb.N0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            if (i3 >= arrayList.size()) {
                break;
            }
            fdb fdbVar = (fdb) arrayList.get(i3);
            if (fdbVar != null) {
                byte b = fdbVar.i;
                if (b > 0) {
                    fdbVar.k = udbVar.H1 == b;
                    fdbVar.l = false;
                } else {
                    TLRPC.User user = fdbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        fdbVar.k = contains;
                        fdbVar.l = !contains && N0.contains(Long.valueOf(fdbVar.g.id));
                    } else {
                        TLRPC.Chat chat = fdbVar.h;
                        if (chat != null) {
                            fdbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            fdbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            ra9 ra9Var = this.f;
            if (i4 >= ra9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = ra9Var.getChildAt(i4);
            if ((childAt instanceof tdb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                fdb fdbVar2 = (fdb) arrayList.get(S);
                tdb tdbVar = (tdb) childAt;
                tdbVar.c(fdbVar2.k || fdbVar2.l, z);
                TLRPC.Chat chat2 = fdbVar2.h;
                if (chat2 != null) {
                    tdbVar.b(z, udbVar.K0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (fdbVar2.l && !fdbVar2.k) {
                        r8 = 0.5f;
                    }
                    tdbVar.b(z, r8);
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
        ldb ldbVar;
        boolean z2;
        boolean z3;
        float f;
        ArrayList arrayList;
        TLRPC.User X1;
        TLRPC.Chat M0;
        int i;
        ArrayList arrayList2;
        int i2;
        TLRPC.Chat M02;
        boolean z4;
        boolean z5;
        String G;
        float f2;
        boolean z6;
        boolean z7;
        boolean z8;
        String G2;
        String G3;
        ArrayList arrayList3 = this.L;
        arrayList3.clear();
        ArrayList arrayList4 = this.M;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        int i3 = this.a;
        p75 p75Var = this.E;
        udb udbVar = this.a0;
        if (i3 != 0) {
            f28 f28Var = this.F;
            if (i3 == 1) {
                f28Var.e(xd6.M0(2131744219, null));
                f28Var.d(true);
                ((gd0) f28Var.e).c(false, 0.0f);
                arrayList4.add(fdb.d());
                arrayList4.add(fdb.c());
                arrayList4.size();
                arrayList4.add(fdb.e());
                arrayList4.add(fdb.f());
                M2 = hl.M(56.0f) + 0.0f + hl.M(150.0f) + hl.M(32.0f);
                p75Var.setText(xd6.M0(2131744220, null));
                i(z);
                this.G = true;
            } else if (i3 == 2) {
                f28Var.e(xd6.M0(2131744214, null));
                f28Var.d(true);
                ((gd0) f28Var.e).c(false, 0.0f);
                arrayList4.add(fdb.d());
                arrayList4.add(fdb.c());
                arrayList4.size();
                arrayList4.add(fdb.e());
                arrayList4.add(fdb.f());
                M2 = hl.M(56.0f) + 0.0f + hl.M(150.0f) + hl.M(32.0f);
                p75Var.setText(xd6.M0(2131744215, null));
                i(z);
                this.G = true;
            } else if (i3 == 3) {
                f28Var.e(xd6.M0(2131744212, null));
                f28Var.d(true);
                ((gd0) f28Var.e).c(false, 0.0f);
                arrayList4.add(fdb.d());
                arrayList4.add(fdb.c());
                arrayList4.size();
                arrayList4.add(fdb.e());
                arrayList4.add(fdb.f());
                M2 = hl.M(56.0f) + 0.0f + hl.M(150.0f) + hl.M(32.0f);
                p75Var.setText(xd6.M0(2131744213, null));
                i(z);
                this.G = true;
            } else if (i3 == 5) {
                f28Var.e(xd6.M0(2131744223, null));
                f28Var.d(udbVar.I1);
                ((gd0) f28Var.e).c(false, 0.0f);
                arrayList4.add(fdb.d());
                arrayList4.add(fdb.c());
                arrayList4.size();
                arrayList4.add(fdb.e());
                arrayList4.add(fdb.f());
                M2 = hl.M(56.0f) + 0.0f + hl.M(150.0f) + hl.M(32.0f);
                p75Var.setText(xd6.M0(2131744224, null));
                i(z);
                this.G = true;
            } else if (i3 == 6) {
                f28Var.e(xd6.M0(2131744221, null));
                f28Var.d(true);
                ((gd0) f28Var.e).c(false, 0.0f);
                arrayList4.add(fdb.d());
                arrayList4.add(fdb.c());
                arrayList4.size();
                arrayList4.add(fdb.e());
                arrayList4.add(fdb.f());
                M2 = hl.M(56.0f) + 0.0f + hl.M(150.0f) + hl.M(32.0f);
                p75Var.setText(xd6.M0(2131744222, null));
                i(z);
                this.G = true;
            } else if (i3 == 4) {
                f28Var.e(xd6.M0(2131744216, null));
                f28Var.d(true);
                ((gd0) f28Var.e).c(false, 0.0f);
                arrayList4.add(fdb.d());
                arrayList4.add(fdb.c());
                arrayList4.size();
                arrayList4.add(fdb.e());
                arrayList4.add(fdb.f());
                M = hl.M(56.0f) + 0.0f + hl.M(150.0f) + hl.M(32.0f);
                p75Var.setText(xd6.M0(2131744217, null));
                i(z);
                this.G = true;
                boolean isEmpty = TextUtils.isEmpty(this.J);
                if (this.a != 0) {
                    String lowerCase = hl.J3(this.J).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = udb.X1;
                        arrayList = new ArrayList();
                        ef7 s1 = ef7.s1(udbVar.a);
                        ArrayList arrayList5 = s1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (s1.x(dialog)) {
                                boolean D = ig3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User X12 = s1.X1(Long.valueOf(j));
                                    if (X12 != null && !X12.bot && X12.id != 777000 && !jfc.D(X12)) {
                                        arrayList.add(X12);
                                    }
                                } else if (ig3.y(j) && (M02 = s1.M0(Long.valueOf(-dialog.id))) != null && !gd2.c0(M02)) {
                                    arrayList.add(M02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = udbVar.S1 && (i4 == 3 || i4 == 6);
                        ef7 s12 = ef7.s1(udbVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = s12.y;
                        ConcurrentHashMap concurrentHashMap = wv2.r(udbVar.a).g0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (udbVar.U1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                wv2.r(udbVar.a).A(0L, false);
                            }
                            udbVar.U1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (ig3.D(dialog2.id)) {
                                TLRPC.User X13 = s12.X1(Long.valueOf(dialog2.id));
                                if (X13 != null && !X13.bot && X13.id != 777000 && !jfc.D(X13) && !X13.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(X13.id)) != null))) {
                                    hashMap.put(Long.valueOf(X13.id), Boolean.TRUE);
                                    arrayList6.add(X13);
                                }
                            } else if (z3 && ig3.y(dialog2.id) && (M0 = s12.M0(Long.valueOf(-dialog2.id))) != null && !gd2.V(M0)) {
                                hashMap.put(Long.valueOf(-M0.id), Boolean.TRUE);
                                arrayList6.add(M0);
                            }
                            i7++;
                            z9 = z11;
                        }
                        if (concurrentHashMap != null) {
                            Iterator it = concurrentHashMap.entrySet().iterator();
                            while (it.hasNext()) {
                                Long l = (Long) ((Map.Entry) it.next()).getKey();
                                l.getClass();
                                if (!hashMap.containsKey(l) && (X1 = s12.X1(l)) != null && !X1.bot && X1.id != 777000 && !jfc.D(X1)) {
                                    arrayList6.add(X1);
                                    hashMap.put(Long.valueOf(X1.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet N0 = udb.N0(arrayList8, hashMap2);
                    ArrayList arrayList9 = this.K;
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
                                fdb i13 = fdb.i(user, contains, !contains && N0.contains(Long.valueOf(user.id)));
                                int i14 = this.a;
                                i13.m = i14 == 2 || i14 == 4;
                                arrayList4.add(i13);
                                f += hl.M(56.0f);
                                i10 = i12 + 1;
                                i2 = i11;
                            } else {
                                int i15 = i9;
                                int i16 = i10;
                                if (tLObject2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                                    boolean containsKey = hashMap2.containsKey(Long.valueOf(chat.id));
                                    i2 = i15;
                                    fdb fdbVar = new fdb(3, true);
                                    fdbVar.h = chat;
                                    fdbVar.k = containsKey;
                                    int i17 = this.a;
                                    fdbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(fdbVar);
                                    f += hl.M(56.0f);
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
                                fdb i19 = fdb.i(user2, contains2, !contains2 && N0.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += hl.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                fdb fdbVar2 = new fdb(3, true);
                                fdbVar2.h = chat2;
                                fdbVar2.k = containsKey2;
                                int i21 = this.a;
                                fdbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(fdbVar2);
                                f += hl.M(56.0f);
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
                            arrayList4.add(new fdb(5, false));
                            f += hl.M(150.0f);
                        }
                        ra9 ra9Var = this.f;
                        float measuredHeight = (ra9Var != null ? ((ra9Var.getMeasuredHeight() - ra9Var.getPaddingTop()) - ra9Var.getPaddingBottom()) + (udbVar.d ? this.U : 0) : ((hl.q.y - hl.M(56.0f)) - hl.n) - hl.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            fdb fdbVar3 = new fdb(-1, false);
                            fdbVar3.p = (int) measuredHeight;
                            arrayList4.add(fdbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                ldbVar = this.n;
                if (ldbVar != null) {
                    if (!z || udbVar.H1 == 0) {
                        ldbVar.f();
                    } else {
                        ldbVar.E(arrayList3, arrayList4);
                    }
                }
                this.e.invalidate();
            }
            M = M2;
            boolean isEmpty2 = TextUtils.isEmpty(this.J);
            if (this.a != 0) {
            }
            if (this.h.t) {
            }
            ldbVar = this.n;
            if (ldbVar != null) {
            }
            this.e.invalidate();
        }
        this.G = false;
        p75Var.setVisibility(8);
        int i22 = udb.X1;
        int i23 = udbVar.a;
        ArrayList arrayList10 = udbVar.r1;
        ArrayList arrayList11 = udbVar.n1;
        HashSet hashSet = udbVar.u1;
        ArrayList arrayList12 = udbVar.q1;
        ArrayList arrayList13 = ef7.s1(i23).O1().T;
        fdb fdbVar4 = new fdb(-1, false);
        fdbVar4.o = 24;
        arrayList4.add(fdbVar4);
        if (udbVar.F1) {
            String M03 = xd6.M0(2131748535, null);
            fdb fdbVar5 = new fdb(11, false);
            fdbVar5.e = M03;
            arrayList4.add(fdbVar5);
            fdbVar4.o = hl.M(72.0f) + fdbVar4.o;
        } else if (udbVar.z1 && (udbVar.T1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M04 = udbVar.T1 ? xd6.M0(2131744218, null) : xd6.M0(udbVar.E1 ? 2131744266 : 2131744207, null);
            if (udbVar.E1) {
                G = xd6.M0(2131744267, null);
            } else {
                int i24 = udbVar.K1;
                G = i24 != Integer.MAX_VALUE ? xd6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : xd6.M0(2131744210, null);
            }
            fdb fdbVar6 = new fdb(4, false);
            fdbVar6.e = M04;
            fdbVar6.f = G;
            arrayList4.add(fdbVar6);
            fdbVar4.o = hl.M(72.0f) + fdbVar4.o;
        } else {
            String M05 = xd6.M0(udbVar.E1 ? 2131744264 : 2131744164, null);
            fdb fdbVar7 = new fdb(8, false);
            fdbVar7.e = M05;
            arrayList4.add(fdbVar7);
            fdbVar4.o = hl.M(50.0f) + fdbVar4.o;
            TLRPC.InputPeer inputPeer = udbVar.m1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                fdb i25 = fdb.i(wec.h(udbVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                fdbVar4.o = hl.M(62.0f) + fdbVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                fdb i26 = fdb.i(ef7.s1(udbVar.a).X1(Long.valueOf(udbVar.m1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                fdbVar4.o = hl.M(62.0f) + fdbVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M06 = ef7.s1(udbVar.a).M0(Long.valueOf(udbVar.m1.channel_id));
                    fdb fdbVar8 = new fdb(3, true);
                    fdbVar8.h = M06;
                    fdbVar8.k = false;
                    fdbVar8.n = true;
                    arrayList4.add(fdbVar8);
                    z5 = gd2.V(M06);
                    fdbVar4.o = hl.M(104.0f) + fdbVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M07 = ef7.s1(udbVar.a).M0(Long.valueOf(udbVar.m1.chat_id));
                    fdb fdbVar9 = new fdb(3, true);
                    fdbVar9.h = M07;
                    fdbVar9.k = false;
                    fdbVar9.n = true;
                    arrayList4.add(fdbVar9);
                    fdbVar4.o = hl.M(104.0f) + fdbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                fdb g = fdb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                fdbVar4.o = hl.M(12.0f) + fdbVar4.o;
                if (z4) {
                    String M08 = xd6.M0(udbVar.E1 ? 2131744263 : 2131744159, null);
                    fdb fdbVar10 = new fdb(8, false);
                    fdbVar10.e = M08;
                    arrayList4.add(fdbVar10);
                    fdbVar4.o = hl.M(40.0f) + fdbVar4.o;
                }
                if (z4 || udbVar.F1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    fdb h = fdb.h(4, udbVar.p1, udbVar.H1 == 4);
                    arrayList4.add(h);
                    fdbVar4.o = hl.M(56.0f) + fdbVar4.o;
                    if (udbVar.p1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = udbVar.o1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = ef7.s1(udbVar.a).X1((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = ef7.s1(udbVar.a).X1((Long) arrayList11.get(0));
                        }
                    }
                    fdb h2 = fdb.h(2, arrayList12.size(), udbVar.H1 == 2);
                    arrayList4.add(h2);
                    fdbVar4.o = hl.M(56.0f) + fdbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = ef7.s1(udbVar.a).X1((Long) arrayList12.get(0));
                    }
                    ArrayList I0 = udbVar.I0();
                    fdb h3 = fdb.h(1, I0.size(), udbVar.H1 == 1);
                    arrayList4.add(h3);
                    fdbVar4.o = hl.M(56.0f) + fdbVar4.o;
                    if (I0.size() == 1 && (I0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) I0.get(0);
                    }
                    fdb h4 = fdb.h(3, udbVar.t1, udbVar.H1 == 3);
                    arrayList4.add(h4);
                    fdbVar4.o = hl.M(56.0f) + fdbVar4.o;
                    if (udbVar.t1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = udbVar.s1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = ef7.s1(udbVar.a).X1((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = ef7.s1(udbVar.a).X1((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = ef7.s1(udbVar.a).O1().N;
                    boolean z12 = udbVar.E1;
                    arrayList4.add(fdb.g(hl.O2(i27 <= 0 ? xd6.M0(z12 ? 2131744274 : 2131744365, null) : xd6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), xrb.Xc, 0, new gdb(this, (byte) 3), udbVar.J0)));
                    fdbVar4.o = hl.M(80.0f) + fdbVar4.o;
                }
                if (!udbVar.T1) {
                    if (udbVar.E1 && !udbVar.F1) {
                        if (udbVar.A1) {
                            arrayList4.add(fdb.b(xd6.M0(2131748543, null), "", 5));
                            fdbVar4.o = hl.M(50.0f) + fdbVar4.o;
                            arrayList4.add(fdb.b(xd6.M0(2131748549, null), "", 6));
                            fdbVar4.o = hl.M(50.0f) + fdbVar4.o;
                            arrayList4.add(fdb.g(null));
                            fdbVar4.o = hl.M(12.0f) + fdbVar4.o;
                        } else {
                            arrayList4.add(fdb.b(xd6.M0(2131748548, null), "", 5));
                            fdbVar4.o = hl.M(50.0f) + fdbVar4.o;
                            arrayList4.add(fdb.g(xd6.M0(2131748547, null)));
                            fdbVar4.o = hl.M(30.0f) + fdbVar4.o;
                        }
                    }
                    if (udbVar.E1) {
                        String M09 = xd6.M0(2131744276, null);
                        boolean z13 = udbVar.v1;
                        fdb fdbVar11 = new fdb(7, false);
                        fdbVar11.c = (byte) 2;
                        fdbVar11.e = M09;
                        fdbVar11.k = z13;
                        arrayList4.add(fdbVar11);
                        fdbVar4.o = hl.M(50.0f) + fdbVar4.o;
                    }
                    if (!udbVar.F1) {
                        String M010 = xd6.M0(2131744378, null);
                        boolean z14 = udbVar.w1;
                        fdb fdbVar12 = new fdb(7, false);
                        fdbVar12.c = (byte) 0;
                        fdbVar12.e = M010;
                        fdbVar12.k = z14;
                        arrayList4.add(fdbVar12);
                        fdbVar4.o = hl.M(50.0f) + fdbVar4.o;
                    }
                    if (!udbVar.E1 && !udbVar.F1) {
                        String M011 = xd6.M0(z4 ? 2131744304 : z5 ? 2131744303 : 2131744298, null);
                        boolean z15 = udbVar.x1;
                        fdb fdbVar13 = new fdb(7, false);
                        fdbVar13.c = (byte) 1;
                        fdbVar13.e = M011;
                        fdbVar13.k = z15;
                        arrayList4.add(fdbVar13);
                        fdbVar4.o = hl.M(50.0f) + fdbVar4.o;
                    }
                }
                z6 = udbVar.E1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || udbVar.F1) {
                    arrayList4.add(fdb.g(null));
                    fdbVar4.o = hl.M(12.0f) + fdbVar4.o;
                } else if (!udbVar.T1 && udbVar.y1 && udbVar.W1 != null) {
                    if (z6) {
                        G3 = xd6.M0(z4 ? 2131744269 : z5 ? 2131744271 : 2131744270, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = udbVar.K1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = xd6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(fdb.g(G3));
                    fdbVar4.o = hl.M(f2) + fdbVar4.o;
                }
                if (udbVar.x1 || udbVar.E1 || udbVar.F1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = udbVar.m1;
                    long m = inputPeer2 != null ? ig3.m(inputPeer2) : wec.h(udbVar.a).e();
                    ef7.s1(udbVar.a).O1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(xd6.M0(2131744435, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                t9b b = ef7.s1(udbVar.a).O1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(xd6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(fdb.b(xd6.M0(2131744457, null), sb, 1));
                    fdbVar4.o = hl.M(50.0f) + fdbVar4.o;
                }
                if (!udbVar.T1 && ((!udbVar.y1 || udbVar.W1 == null) && !(z8 = udbVar.E1) && !udbVar.F1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = udbVar.K1;
                        G2 = xd6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = xd6.M0(z4 ? 2131744269 : z7 ? 2131744271 : 2131744270, null);
                    }
                    arrayList4.add(fdb.g(G2));
                    fdbVar4.o = hl.M(f2) + fdbVar4.o;
                }
                if (udbVar.x1 && udbVar.y1 && udbVar.W1 != null) {
                    String M012 = xd6.M0(2131744322, null);
                    BitmapDrawable bitmapDrawable = udbVar.V1;
                    fdb fdbVar14 = new fdb(9, false);
                    fdbVar14.e = M012;
                    fdbVar14.d = bitmapDrawable;
                    fdbVar14.q = (byte) 0;
                    arrayList4.add(fdbVar14);
                    fdbVar4.o = hl.M(50.0f) + fdbVar4.o;
                    arrayList4.add(fdb.g(xd6.M0(2131744321, null)));
                    fdbVar4.o = hl.M(72.0f) + fdbVar4.o;
                }
                if (udbVar.F1) {
                    arrayList4.add(fdb.b(xd6.M0(2131748543, null), "", 5));
                    fdbVar4.o = hl.M(50.0f) + fdbVar4.o;
                    arrayList4.add(fdb.g(null));
                    fdbVar4.o = hl.M(52.0f) + fdbVar4.o;
                }
                if (udbVar.E1 && udbVar.v1) {
                    String M013 = xd6.M0(2131748552, null);
                    fdb fdbVar15 = new fdb(8, false);
                    fdbVar15.e = M013;
                    arrayList4.add(fdbVar15);
                    fdbVar4.o = hl.M(40.0f) + fdbVar4.o;
                    fdb fdbVar16 = new fdb(10, false);
                    fdbVar16.q = (byte) 8;
                    arrayList4.add(fdbVar16);
                    fdbVar4.o = hl.M(75.0f) + fdbVar4.o;
                    arrayList4.add(fdb.g(xd6.M0(2131748550, null)));
                    fdbVar4.o = hl.M(50.0f) + fdbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            fdb g2 = fdb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            fdbVar4.o = hl.M(12.0f) + fdbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!udbVar.T1) {
            }
            z6 = udbVar.E1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(fdb.g(null));
            fdbVar4.o = hl.M(12.0f) + fdbVar4.o;
            if (udbVar.x1) {
            }
            z7 = z5;
            if (!udbVar.T1) {
                if (z8) {
                }
                arrayList4.add(fdb.g(G2));
                fdbVar4.o = hl.M(f2) + fdbVar4.o;
            }
            if (udbVar.x1) {
                String M0122 = xd6.M0(2131744322, null);
                BitmapDrawable bitmapDrawable2 = udbVar.V1;
                fdb fdbVar142 = new fdb(9, false);
                fdbVar142.e = M0122;
                fdbVar142.d = bitmapDrawable2;
                fdbVar142.q = (byte) 0;
                arrayList4.add(fdbVar142);
                fdbVar4.o = hl.M(50.0f) + fdbVar4.o;
                arrayList4.add(fdb.g(xd6.M0(2131744321, null)));
                fdbVar4.o = hl.M(72.0f) + fdbVar4.o;
            }
            if (udbVar.F1) {
            }
            if (udbVar.E1) {
                String M0132 = xd6.M0(2131748552, null);
                fdb fdbVar152 = new fdb(8, false);
                fdbVar152.e = M0132;
                arrayList4.add(fdbVar152);
                fdbVar4.o = hl.M(40.0f) + fdbVar4.o;
                fdb fdbVar162 = new fdb(10, false);
                fdbVar162.q = (byte) 8;
                arrayList4.add(fdbVar162);
                fdbVar4.o = hl.M(75.0f) + fdbVar4.o;
                arrayList4.add(fdb.g(xd6.M0(2131748550, null)));
                fdbVar4.o = hl.M(50.0f) + fdbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!udbVar.T1) {
        }
        z6 = udbVar.E1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(fdb.g(null));
        fdbVar4.o = hl.M(12.0f) + fdbVar4.o;
        if (udbVar.x1) {
        }
        z7 = z5;
        if (!udbVar.T1) {
        }
        if (udbVar.x1) {
        }
        if (udbVar.F1) {
        }
        if (udbVar.E1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.J);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        ldbVar = this.n;
        if (ldbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        p75 p75Var = this.E;
        if (p75Var == null) {
            return;
        }
        byte b = 0;
        if (udb.N0(this.c, this.d).size() > 0) {
            p75Var.a(xd6.M0(2131743277, null), new idb(this, b));
            return;
        }
        if (z) {
            p75Var.setRightText(null);
            return;
        }
        si siVar = p75Var.b;
        siVar.c(null, false, true);
        siVar.setOnClickListener(null);
        siVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        jdb jdbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet N0 = udb.N0(this.c, this.d);
        int i = this.a;
        udb udbVar = this.a0;
        if (i == 3) {
            udbVar.t1 = N0.size();
        } else if (i == 4) {
            udbVar.p1 = N0.size();
        }
        ef7 s1 = ef7.s1(udbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            jdbVar = this.y;
            ArrayList arrayList4 = jdbVar.e;
            arrayList = jdbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            bf5 bf5Var = (bf5) arrayList.get(i2);
            if (!N0.contains(Long.valueOf(bf5Var.getUid()))) {
                arrayList2.add(bf5Var);
            }
            i2++;
        }
        Iterator it = N0.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    Object X1 = longValue >= 0 ? s1.X1(l) : s1.M0(l);
                    if (X1 != null) {
                        bf5 bf5Var2 = new bf5(getContext(), X1, null, true, udbVar.J0);
                        bf5Var2.setOnClickListener(this);
                        arrayList3.add(bf5Var2);
                    }
                } else if (((bf5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        s6a s6aVar = jdbVar.d;
        ArrayList arrayList5 = s6aVar.e;
        ArrayList arrayList6 = s6aVar.d;
        ArrayList arrayList7 = s6aVar.f;
        rdb rdbVar = (rdb) s6aVar.n;
        rdbVar.I = true;
        ArrayList arrayList8 = rdbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = s6aVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((bf5) arrayList2.get(i4)).setOnClickListener(null);
        }
        s6aVar.c();
        if (z) {
            s6aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            s6aVar.b = animatorSet;
            animatorSet.addListener(new qdb(s6aVar, arrayList2, objArr == true ? 1 : 0));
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
                bf5 bf5Var3 = (bf5) arrayList2.get(i5);
                arrayList5.add(bf5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(bf5Var3, (Property<bf5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(bf5Var3, (Property<bf5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(bf5Var3, (Property<bf5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                bf5 bf5Var4 = (bf5) arrayList3.get(i6);
                arrayList6.add(bf5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(bf5Var4, (Property<bf5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(bf5Var4, (Property<bf5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(bf5Var4, (Property<bf5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                s6aVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            s6aVar.b = null;
            s6aVar.c = false;
            rdbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            s6aVar.addView((View) arrayList3.get(i8));
        }
        s6aVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        jdb jdbVar = this.y;
        if (z || this.V || getTranslationX() != 0.0f) {
            this.O = false;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            jdbVar.setTranslationY(c);
        } else if (!this.O || Math.abs(this.P - c) > 1.0f) {
            this.O = true;
            ValueAnimator valueAnimator2 = this.Q;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.Q = null;
            }
            float translationY = jdbVar.getTranslationY();
            this.P = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new opa(this, (byte) 18));
            this.Q.addListener(new gs9((Object) this, (byte) 27));
            this.Q.setInterpolator(new LinearInterpolator());
            this.Q.setDuration(180L);
            this.Q.start();
        }
        boolean z3 = this.G;
        f28 f28Var = this.F;
        if (!z3) {
            f28Var.setVisibility(8);
            return;
        }
        f28Var.setVisibility(0);
        float f = -f28Var.getHeight();
        int i = 0;
        while (true) {
            ra9 ra9Var = this.f;
            if (i >= ra9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = ra9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.R != z2) {
            this.R = z2;
            ((gd0) f28Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        f28Var.setTranslationY(Math.max(hl.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = udb.X1;
        lq7.f(this.a0.a).b(this, lq7.T);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jdb jdbVar = this.y;
        if (!jdbVar.e.contains(view)) {
            return;
        }
        bf5 bf5Var = (bf5) view;
        if (!bf5Var.E) {
            bf5 bf5Var2 = jdbVar.f;
            if (bf5Var2 != null) {
                bf5Var2.a();
                jdbVar.f = null;
            }
            jdbVar.f = bf5Var;
            bf5Var.b();
            return;
        }
        jdbVar.f = null;
        s6a s6aVar = jdbVar.d;
        rdb rdbVar = (rdb) s6aVar.n;
        rdbVar.I = true;
        rdbVar.e.remove(bf5Var);
        bf5Var.setOnClickListener(null);
        s6aVar.c();
        s6aVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        s6aVar.b = animatorSet;
        animatorSet.addListener(new fh8((Object) s6aVar, (Object) bf5Var, (byte) 18));
        ArrayList arrayList = s6aVar.h;
        arrayList.clear();
        arrayList.add(bf5Var);
        ArrayList arrayList2 = s6aVar.d;
        arrayList2.clear();
        s6aVar.e.clear();
        arrayList2.add(bf5Var);
        ArrayList arrayList3 = s6aVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(bf5Var, (Property<bf5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(bf5Var, (Property<bf5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(bf5Var, (Property<bf5, Float>) View.ALPHA, 1.0f, 0.0f));
        s6aVar.requestLayout();
        long uid = bf5Var.getUid();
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
        int i = udb.X1;
        lq7.f(this.a0.a).n(this, lq7.T);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = udb.X1;
        udb udbVar = this.a0;
        int i4 = udbVar.f;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, hl.m + (this.a == 0 ? 0 : hl.M(56.0f)), 0, 0);
        boolean z = this.W;
        boolean z2 = udbVar.d;
        ndb ndbVar = this.r;
        ra9 ra9Var = this.f;
        if (z != z2) {
            float c = c();
            if (udbVar.d && c + Math.min(hl.M(150.0f), this.y.L) > ra9Var.getPaddingTop()) {
                g76 g76Var = new g76(getContext(), 2, 0.7f);
                g76Var.a = 1;
                g76Var.p = -hl.M(56.0f);
                this.h.v0(g76Var);
            }
            int i5 = this.a;
            boolean z3 = udbVar.d;
            View view = this.s;
            if (i5 == 0) {
                ndbVar.setTranslationY(z3 ? this.U : 0.0f);
                view.setTranslationY(udbVar.d ? this.U : 0.0f);
            } else {
                int i6 = this.U;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = ndbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    ndbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                ndbVar.d = ofFloat;
                ofFloat.addUpdateListener(new mdb(ndbVar, (byte) 1));
                ndbVar.d.addListener(new gs9((Object) ndbVar, (byte) 28));
                ndbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = ndbVar.d;
                v43 v43Var = hb.w;
                valueAnimator2.setInterpolator(v43Var);
                ndbVar.d.start();
                view.setTranslationY(udbVar.d ? this.U : -r5);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(v43Var).withEndAction(new gdb(this, b)).start();
            }
            this.W = udbVar.d;
        }
        ra9Var.setPadding(0, 0, 0, ndbVar.getMeasuredHeight());
    }
}
