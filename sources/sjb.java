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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class sjb extends FrameLayout implements View.OnClickListener, nv7 {
    public final ub5 E;
    public final o78 F;
    public boolean G;
    public de H;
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
    public final /* synthetic */ yjb a0;
    public final to6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final dg9 f;
    public final nb6 h;
    public final ojb n;
    public final qjb r;
    public final View s;
    public final o61 w;
    public final o61 x;
    public final mjb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sjb(yjb yjbVar, Context context) {
        super(context);
        this.a0 = yjbVar;
        this.b = new to6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = yjb.T1;
        ub5 ub5Var = new ub5(context, yjbVar.H0);
        this.E = ub5Var;
        mjb mjbVar = new mjb(this, context, yjbVar.H0, new jjb(this, (byte) 4));
        this.y = mjbVar;
        int i2 = cyb.b5;
        ezb.h(i2, yjbVar.H0, mjbVar);
        mjbVar.setOnSearchTextChange(new kjb(this, (byte) 3));
        o78 o78Var = new o78(context, yjbVar.H0);
        this.F = o78Var;
        o78Var.h = new jjb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, bm.M(56.0f) + bm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, h3f.e(-1, -1, rv7.D1));
        dg9 dg9Var = new dg9(context, yjbVar.H0);
        this.f = dg9Var;
        dg9Var.setClipToPadding(false);
        dg9Var.setTranslateSelector(true);
        byte b = 2;
        ojb ojbVar = new ojb(this, context, yjbVar.H0, mjbVar, new se8(yjbVar, b));
        this.n = ojbVar;
        dg9Var.setAdapter(ojbVar);
        ojbVar.h = dg9Var;
        nb6 nb6Var = new nb6();
        this.h = nb6Var;
        dg9Var.setLayoutManager(nb6Var);
        dg9Var.setOnScrollListener(new e72(this, b));
        dg9Var.setOnItemClickListener(new x0a(this, context, (byte) 9));
        frameLayout.addView(dg9Var, h3f.c(-1.0f, -1));
        njb njbVar = new njb(this);
        njbVar.n(350L);
        njbVar.o(f73.h);
        njbVar.C = false;
        njbVar.m = false;
        dg9Var.setItemAnimator(njbVar);
        frameLayout.addView(mjbVar, h3f.e(-1, -2, 55));
        frameLayout.addView(ub5Var, h3f.e(-1, 32, 55));
        addView(o78Var, h3f.e(-1, -2, 55));
        qjb qjbVar = new qjb(this, context);
        this.r = qjbVar;
        qjbVar.setClickable(true);
        qjbVar.setOrientation(1);
        qjbVar.setPadding(bm.M(10.0f) + yjbVar.s0, bm.M(10.0f), bm.M(10.0f) + yjbVar.s0, bm.M(10.0f));
        ezb.h(i2, yjbVar.H0, qjbVar);
        o61 o61Var = new o61(yjbVar.H0, context, true);
        this.w = o61Var;
        o61Var.setOnClickListener(new ljb(this, (byte) 1));
        o61Var.f();
        qjbVar.addView(o61Var, h3f.r(-1, 48, 87));
        o61 o61Var2 = new o61(yjbVar.H0, context, false);
        this.x = o61Var2;
        o61Var2.setOnClickListener(new ljb(this, b));
        o61Var2.f();
        qjbVar.addView(o61Var2, h3f.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        ezb.h(i2, yjbVar.H0, view);
        addView(view, h3f.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(qjbVar, h3f.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = bm.L3(rlc.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || ps9.s(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = bm.L3(rlc.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || ps9.s(" ", str, lowerCase2)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList = user.usernames;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.TL_username tL_username = arrayList.get(i);
                    if (tL_username.active && bm.L3(tL_username.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String lowerCase3 = bm.L3(chat.title).toLowerCase();
            if (lowerCase3.startsWith(str) || ps9.s(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = bm.L3(bf2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || ps9.s(" ", str, lowerCase4)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
            if (arrayList2 != null) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                    if (tL_username2.active && bm.L3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = yjb.T1;
            arrayList.addAll(lj7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                to6 to6Var = this.b;
                if (i2 >= to6Var.m()) {
                    break;
                }
                long j = to6Var.j(i2);
                if (!((Boolean) to6Var.n(i2)).booleanValue()) {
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
        yjb yjbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(yjbVar.j1);
            hashMap.putAll(yjbVar.k1);
        } else if (i == 5) {
            arrayList.addAll(yjbVar.z1);
        } else if (i == 1) {
            int i2 = yjb.T1;
            ArrayList C0 = yjbVar.C0();
            for (int i3 = 0; i3 < C0.size(); i3 = caf.c(i3, 1, ((TLRPC.User) C0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(yjbVar.m1);
        } else if (i == 3) {
            arrayList.addAll(yjbVar.n1);
            hashMap.putAll(yjbVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        mjb mjbVar = this.y;
        mjbVar.setText("");
        mjbVar.setVisibility(i == 0 ? 8 : 0);
        mjbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        dg9 dg9Var = this.f;
        if (i4 != 0) {
            dg9Var.A0(0);
        }
        dg9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -o40.d(150.0f, Math.min(bm.M(150.0f), this.y.L), 0);
        while (true) {
            dg9 dg9Var = this.f;
            if (i >= dg9Var.getChildCount()) {
                return f;
            }
            View childAt = dg9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        de deVar;
        if (i != rv7.V || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (deVar = this.H) == null || this.I != chatFull.id) {
            return;
        }
        deVar.b(350L);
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
        yjb yjbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = yjb.T1;
                TLRPC.User X1 = lj7.s1(yjbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !rlc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
            int i5 = yjb.T1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yjbVar.H0, context);
            alertDialog$Builder.a.U = hi6.M0(2131744095, null);
            ct8.z(null, 2131752564, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = yjb.T1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, yjbVar.H0, context2);
        alertDialog$Builder2.a.U = hi6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(hi6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new yt0((Object) this, j, (Object) arrayList, (byte) 10));
        ct8.z(null, 2131752564, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        yjb yjbVar = this.a0;
        o61 o61Var = this.x;
        int i2 = 0;
        o61 o61Var2 = this.w;
        if (i == 0) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            o61Var2.c(0, z);
            if (yjbVar.B1) {
                o61Var2.i(hi6.M0(2131744111, null), z, true);
            } else if (yjbVar.P1) {
                o61Var2.i(hi6.M0(2131744111, null), z, true);
            } else {
                int i3 = yjbVar.y1;
                if (i3 == 1) {
                    o61Var2.i(hi6.M0(yjbVar.A1 ? 2131744176 : 2131744115, null), z, true);
                } else {
                    o61Var2.i(hi6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            o61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            o61Var2.i(hi6.M0(2131744110, null), z, true);
            o61Var2.c(arrayList.size(), z);
            o61Var.setVisibility(8);
            return;
        }
        qjb qjbVar = this.r;
        if (i == 3) {
            int size = yjb.H0(arrayList, this.d).size();
            yjbVar.p1 = size;
            o61Var2.i(hi6.M0(2131744111, null), z, true);
            o61Var2.setShowZero(false);
            qjbVar.a(size <= 0, z);
            o61Var2.c(size, z);
            o61Var2.setEnabled(size > 0);
            o61Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                o61Var2.i(hi6.M0(2131744111, null), z, true);
                o61Var2.c(0, z);
            } else {
                o61Var2.i(hi6.M0(2131744116, null), z, true);
                o61Var2.c(arrayList.size(), z);
            }
            o61Var.setVisibility(8);
            return;
        }
        if (i == 5) {
            o61Var2.setShowZero(true);
            o61Var2.setEnabled(!arrayList.isEmpty());
            o61Var2.c(arrayList.size(), z);
            o61Var.setVisibility(8);
            return;
        }
        if (i != 6) {
            if (i == 4) {
                int size2 = yjb.H0(yjbVar.j1, yjbVar.k1).size();
                yjbVar.l1 = size2;
                o61Var2.i(hi6.M0(2131744111, null), z, true);
                o61Var2.setShowZero(false);
                qjbVar.a(false, z);
                o61Var2.c(size2, z);
                o61Var2.setEnabled(true);
                o61Var.setVisibility(8);
                return;
            }
            return;
        }
        o61Var2.setShowZero(false);
        o61Var2.setEnabled(true);
        o61Var2.i(hi6.M0(2131744110, null), z, true);
        int i4 = yjb.T1;
        bgb O1 = lj7.s1(yjbVar.a).O1();
        if (!O1.O) {
            while (true) {
                to6 to6Var = this.b;
                if (i2 >= to6Var.m()) {
                    break;
                }
                long j = to6Var.j(i2);
                ((Boolean) to6Var.n(i2)).getClass();
                O1.L.contains(Long.valueOf(j));
                i2++;
            }
        } else {
            o61Var2.c(arrayList.size(), z);
        }
        o61Var.setVisibility(8);
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int T;
        yjb yjbVar = this.a0;
        ArrayList arrayList2 = yjbVar.z1;
        HashMap hashMap = yjbVar.o1;
        ArrayList arrayList3 = yjbVar.n1;
        ArrayList arrayList4 = yjbVar.m1;
        HashMap hashMap2 = yjbVar.k1;
        ArrayList arrayList5 = yjbVar.j1;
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
        if (this.a == 3 && (yjbVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    yjbVar.D1 = i2;
                }
            } else {
                this.S = yjbVar.D1;
                yjbVar.D1 = 3;
            }
        }
        HashSet H0 = yjb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            if (i3 >= arrayList.size()) {
                break;
            }
            ijb ijbVar = (ijb) arrayList.get(i3);
            if (ijbVar != null) {
                byte b = ijbVar.i;
                if (b > 0) {
                    ijbVar.k = yjbVar.D1 == b;
                    ijbVar.l = false;
                } else {
                    TLRPC.User user = ijbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        ijbVar.k = contains;
                        ijbVar.l = !contains && H0.contains(Long.valueOf(ijbVar.g.id));
                    } else {
                        TLRPC.Chat chat = ijbVar.h;
                        if (chat != null) {
                            ijbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            ijbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            dg9 dg9Var = this.f;
            if (i4 >= dg9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = dg9Var.getChildAt(i4);
            if ((childAt instanceof xjb) && (T = RecyclerView.T(childAt)) >= 0 && T < arrayList.size()) {
                ijb ijbVar2 = (ijb) arrayList.get(T);
                xjb xjbVar = (xjb) childAt;
                xjbVar.c(ijbVar2.k || ijbVar2.l, z);
                TLRPC.Chat chat2 = ijbVar2.h;
                if (chat2 != null) {
                    xjbVar.b(z, yjbVar.E0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (ijbVar2.l && !ijbVar2.k) {
                        r8 = 0.5f;
                    }
                    xjbVar.b(z, r8);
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
        ojb ojbVar;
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
        ub5 ub5Var = this.E;
        yjb yjbVar = this.a0;
        if (i3 != 0) {
            o78 o78Var = this.F;
            if (i3 == 1) {
                o78Var.e(hi6.M0(2131744130, null));
                o78Var.d(true);
                ((pe0) o78Var.e).c(false, 0.0f);
                arrayList4.add(ijb.d());
                arrayList4.add(ijb.c());
                arrayList4.size();
                arrayList4.add(ijb.e());
                arrayList4.add(ijb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                ub5Var.setText(hi6.M0(2131744131, null));
                i(z);
                this.G = true;
            } else if (i3 == 2) {
                o78Var.e(hi6.M0(2131744125, null));
                o78Var.d(true);
                ((pe0) o78Var.e).c(false, 0.0f);
                arrayList4.add(ijb.d());
                arrayList4.add(ijb.c());
                arrayList4.size();
                arrayList4.add(ijb.e());
                arrayList4.add(ijb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                ub5Var.setText(hi6.M0(2131744126, null));
                i(z);
                this.G = true;
            } else if (i3 == 3) {
                o78Var.e(hi6.M0(2131744123, null));
                o78Var.d(true);
                ((pe0) o78Var.e).c(false, 0.0f);
                arrayList4.add(ijb.d());
                arrayList4.add(ijb.c());
                arrayList4.size();
                arrayList4.add(ijb.e());
                arrayList4.add(ijb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                ub5Var.setText(hi6.M0(2131744124, null));
                i(z);
                this.G = true;
            } else if (i3 == 5) {
                o78Var.e(hi6.M0(2131744134, null));
                o78Var.d(yjbVar.E1);
                ((pe0) o78Var.e).c(false, 0.0f);
                arrayList4.add(ijb.d());
                arrayList4.add(ijb.c());
                arrayList4.size();
                arrayList4.add(ijb.e());
                arrayList4.add(ijb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                ub5Var.setText(hi6.M0(2131744135, null));
                i(z);
                this.G = true;
            } else if (i3 == 6) {
                o78Var.e(hi6.M0(2131744132, null));
                o78Var.d(true);
                ((pe0) o78Var.e).c(false, 0.0f);
                arrayList4.add(ijb.d());
                arrayList4.add(ijb.c());
                arrayList4.size();
                arrayList4.add(ijb.e());
                arrayList4.add(ijb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                ub5Var.setText(hi6.M0(2131744133, null));
                i(z);
                this.G = true;
            } else if (i3 == 4) {
                o78Var.e(hi6.M0(2131744127, null));
                o78Var.d(true);
                ((pe0) o78Var.e).c(false, 0.0f);
                arrayList4.add(ijb.d());
                arrayList4.add(ijb.c());
                arrayList4.size();
                arrayList4.add(ijb.e());
                arrayList4.add(ijb.f());
                M = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                ub5Var.setText(hi6.M0(2131744128, null));
                i(z);
                this.G = true;
                boolean isEmpty = TextUtils.isEmpty(this.J);
                if (this.a != 0) {
                    String lowerCase = bm.L3(this.J).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = yjb.T1;
                        arrayList = new ArrayList();
                        lj7 s1 = lj7.s1(yjbVar.a);
                        ArrayList arrayList5 = s1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (s1.x(dialog)) {
                                boolean D = si3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User X12 = s1.X1(Long.valueOf(j));
                                    if (X12 != null && !X12.bot && X12.id != 777000 && !rlc.D(X12)) {
                                        arrayList.add(X12);
                                    }
                                } else if (si3.y(j) && (M02 = s1.M0(Long.valueOf(-dialog.id))) != null && !bf2.c0(M02)) {
                                    arrayList.add(M02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = yjbVar.O1 && (i4 == 3 || i4 == 6);
                        lj7 s12 = lj7.s1(yjbVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = s12.y;
                        ConcurrentHashMap concurrentHashMap = by2.r(yjbVar.a).g0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (yjbVar.Q1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                by2.r(yjbVar.a).A(0L, false);
                            }
                            yjbVar.Q1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (si3.D(dialog2.id)) {
                                TLRPC.User X13 = s12.X1(Long.valueOf(dialog2.id));
                                if (X13 != null && !X13.bot && X13.id != 777000 && !rlc.D(X13) && !X13.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(X13.id)) != null))) {
                                    hashMap.put(Long.valueOf(X13.id), Boolean.TRUE);
                                    arrayList6.add(X13);
                                }
                            } else if (z3 && si3.y(dialog2.id) && (M0 = s12.M0(Long.valueOf(-dialog2.id))) != null && !bf2.V(M0)) {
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
                                if (!hashMap.containsKey(l) && (X1 = s12.X1(l)) != null && !X1.bot && X1.id != 777000 && !rlc.D(X1)) {
                                    arrayList6.add(X1);
                                    hashMap.put(Long.valueOf(X1.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet H0 = yjb.H0(arrayList8, hashMap2);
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
                                ijb i13 = ijb.i(user, contains, !contains && H0.contains(Long.valueOf(user.id)));
                                int i14 = this.a;
                                i13.m = i14 == 2 || i14 == 4;
                                arrayList4.add(i13);
                                f += bm.M(56.0f);
                                i10 = i12 + 1;
                                i2 = i11;
                            } else {
                                int i15 = i9;
                                int i16 = i10;
                                if (tLObject2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                                    boolean containsKey = hashMap2.containsKey(Long.valueOf(chat.id));
                                    i2 = i15;
                                    ijb ijbVar = new ijb(3, true);
                                    ijbVar.h = chat;
                                    ijbVar.k = containsKey;
                                    int i17 = this.a;
                                    ijbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(ijbVar);
                                    f += bm.M(56.0f);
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
                                ijb i19 = ijb.i(user2, contains2, !contains2 && H0.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += bm.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                ijb ijbVar2 = new ijb(3, true);
                                ijbVar2.h = chat2;
                                ijbVar2.k = containsKey2;
                                int i21 = this.a;
                                ijbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(ijbVar2);
                                f += bm.M(56.0f);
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
                            arrayList4.add(new ijb(5, false));
                            f += bm.M(150.0f);
                        }
                        dg9 dg9Var = this.f;
                        float measuredHeight = (dg9Var != null ? ((dg9Var.getMeasuredHeight() - dg9Var.getPaddingTop()) - dg9Var.getPaddingBottom()) + (yjbVar.d ? this.U : 0) : ((bm.q.y - bm.M(56.0f)) - bm.n) - bm.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            ijb ijbVar3 = new ijb(-1, false);
                            ijbVar3.p = (int) measuredHeight;
                            arrayList4.add(ijbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                ojbVar = this.n;
                if (ojbVar != null) {
                    if (!z || yjbVar.D1 == 0) {
                        ojbVar.f();
                    } else {
                        ojbVar.E(arrayList3, arrayList4);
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
            ojbVar = this.n;
            if (ojbVar != null) {
            }
            this.e.invalidate();
        }
        this.G = false;
        ub5Var.setVisibility(8);
        int i22 = yjb.T1;
        int i23 = yjbVar.a;
        ArrayList arrayList10 = yjbVar.n1;
        ArrayList arrayList11 = yjbVar.j1;
        HashSet hashSet = yjbVar.q1;
        ArrayList arrayList12 = yjbVar.m1;
        ArrayList arrayList13 = lj7.s1(i23).O1().T;
        ijb ijbVar4 = new ijb(-1, false);
        ijbVar4.o = 24;
        arrayList4.add(ijbVar4);
        if (yjbVar.B1) {
            String M03 = hi6.M0(2131748507, null);
            ijb ijbVar5 = new ijb(11, false);
            ijbVar5.e = M03;
            arrayList4.add(ijbVar5);
            ijbVar4.o = bm.M(72.0f) + ijbVar4.o;
        } else if (yjbVar.v1 && (yjbVar.P1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M04 = yjbVar.P1 ? hi6.M0(2131744129, null) : hi6.M0(yjbVar.A1 ? 2131744177 : 2131744118, null);
            if (yjbVar.A1) {
                G = hi6.M0(2131744178, null);
            } else {
                int i24 = yjbVar.G1;
                G = i24 != Integer.MAX_VALUE ? hi6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : hi6.M0(2131744121, null);
            }
            ijb ijbVar6 = new ijb(4, false);
            ijbVar6.e = M04;
            ijbVar6.f = G;
            arrayList4.add(ijbVar6);
            ijbVar4.o = bm.M(72.0f) + ijbVar4.o;
        } else {
            String M05 = hi6.M0(yjbVar.A1 ? 2131744175 : 2131744075, null);
            ijb ijbVar7 = new ijb(8, false);
            ijbVar7.e = M05;
            arrayList4.add(ijbVar7);
            ijbVar4.o = bm.M(50.0f) + ijbVar4.o;
            TLRPC.InputPeer inputPeer = yjbVar.i1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                ijb i25 = ijb.i(dlc.h(yjbVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                ijbVar4.o = bm.M(62.0f) + ijbVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                ijb i26 = ijb.i(lj7.s1(yjbVar.a).X1(Long.valueOf(yjbVar.i1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                ijbVar4.o = bm.M(62.0f) + ijbVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M06 = lj7.s1(yjbVar.a).M0(Long.valueOf(yjbVar.i1.channel_id));
                    ijb ijbVar8 = new ijb(3, true);
                    ijbVar8.h = M06;
                    ijbVar8.k = false;
                    ijbVar8.n = true;
                    arrayList4.add(ijbVar8);
                    z5 = bf2.V(M06);
                    ijbVar4.o = bm.M(104.0f) + ijbVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M07 = lj7.s1(yjbVar.a).M0(Long.valueOf(yjbVar.i1.chat_id));
                    ijb ijbVar9 = new ijb(3, true);
                    ijbVar9.h = M07;
                    ijbVar9.k = false;
                    ijbVar9.n = true;
                    arrayList4.add(ijbVar9);
                    ijbVar4.o = bm.M(104.0f) + ijbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                ijb g = ijb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                ijbVar4.o = bm.M(12.0f) + ijbVar4.o;
                if (z4) {
                    String M08 = hi6.M0(yjbVar.A1 ? 2131744174 : 2131744070, null);
                    ijb ijbVar10 = new ijb(8, false);
                    ijbVar10.e = M08;
                    arrayList4.add(ijbVar10);
                    ijbVar4.o = bm.M(40.0f) + ijbVar4.o;
                }
                if (z4 || yjbVar.B1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    ijb h = ijb.h(4, yjbVar.l1, yjbVar.D1 == 4);
                    arrayList4.add(h);
                    ijbVar4.o = bm.M(56.0f) + ijbVar4.o;
                    if (yjbVar.l1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = yjbVar.k1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = lj7.s1(yjbVar.a).X1((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = lj7.s1(yjbVar.a).X1((Long) arrayList11.get(0));
                        }
                    }
                    ijb h2 = ijb.h(2, arrayList12.size(), yjbVar.D1 == 2);
                    arrayList4.add(h2);
                    ijbVar4.o = bm.M(56.0f) + ijbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = lj7.s1(yjbVar.a).X1((Long) arrayList12.get(0));
                    }
                    ArrayList C0 = yjbVar.C0();
                    ijb h3 = ijb.h(1, C0.size(), yjbVar.D1 == 1);
                    arrayList4.add(h3);
                    ijbVar4.o = bm.M(56.0f) + ijbVar4.o;
                    if (C0.size() == 1 && (C0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) C0.get(0);
                    }
                    ijb h4 = ijb.h(3, yjbVar.p1, yjbVar.D1 == 3);
                    arrayList4.add(h4);
                    ijbVar4.o = bm.M(56.0f) + ijbVar4.o;
                    if (yjbVar.p1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = yjbVar.o1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = lj7.s1(yjbVar.a).X1((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = lj7.s1(yjbVar.a).X1((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = lj7.s1(yjbVar.a).O1().N;
                    boolean z12 = yjbVar.A1;
                    arrayList4.add(ijb.g(bm.Q2(i27 <= 0 ? hi6.M0(z12 ? 2131744185 : 2131744276, null) : hi6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), cyb.Rc, 0, new jjb(this, (byte) 3), yjbVar.H0)));
                    ijbVar4.o = bm.M(80.0f) + ijbVar4.o;
                }
                if (!yjbVar.P1) {
                    if (yjbVar.A1 && !yjbVar.B1) {
                        if (yjbVar.w1) {
                            arrayList4.add(ijb.b(hi6.M0(2131748515, null), "", 5));
                            ijbVar4.o = bm.M(50.0f) + ijbVar4.o;
                            arrayList4.add(ijb.b(hi6.M0(2131748521, null), "", 6));
                            ijbVar4.o = bm.M(50.0f) + ijbVar4.o;
                            arrayList4.add(ijb.g(null));
                            ijbVar4.o = bm.M(12.0f) + ijbVar4.o;
                        } else {
                            arrayList4.add(ijb.b(hi6.M0(2131748520, null), "", 5));
                            ijbVar4.o = bm.M(50.0f) + ijbVar4.o;
                            arrayList4.add(ijb.g(hi6.M0(2131748519, null)));
                            ijbVar4.o = bm.M(30.0f) + ijbVar4.o;
                        }
                    }
                    if (yjbVar.A1) {
                        String M09 = hi6.M0(2131744187, null);
                        boolean z13 = yjbVar.r1;
                        ijb ijbVar11 = new ijb(7, false);
                        ijbVar11.c = (byte) 2;
                        ijbVar11.e = M09;
                        ijbVar11.k = z13;
                        arrayList4.add(ijbVar11);
                        ijbVar4.o = bm.M(50.0f) + ijbVar4.o;
                    }
                    if (!yjbVar.B1) {
                        String M010 = hi6.M0(2131744289, null);
                        boolean z14 = yjbVar.s1;
                        ijb ijbVar12 = new ijb(7, false);
                        ijbVar12.c = (byte) 0;
                        ijbVar12.e = M010;
                        ijbVar12.k = z14;
                        arrayList4.add(ijbVar12);
                        ijbVar4.o = bm.M(50.0f) + ijbVar4.o;
                    }
                    if (!yjbVar.A1 && !yjbVar.B1) {
                        String M011 = hi6.M0(z4 ? 2131744215 : z5 ? 2131744214 : 2131744209, null);
                        boolean z15 = yjbVar.t1;
                        ijb ijbVar13 = new ijb(7, false);
                        ijbVar13.c = (byte) 1;
                        ijbVar13.e = M011;
                        ijbVar13.k = z15;
                        arrayList4.add(ijbVar13);
                        ijbVar4.o = bm.M(50.0f) + ijbVar4.o;
                    }
                }
                z6 = yjbVar.A1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || yjbVar.B1) {
                    arrayList4.add(ijb.g(null));
                    ijbVar4.o = bm.M(12.0f) + ijbVar4.o;
                } else if (!yjbVar.P1 && yjbVar.u1 && yjbVar.S1 != null) {
                    if (z6) {
                        G3 = hi6.M0(z4 ? 2131744180 : z5 ? 2131744182 : 2131744181, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = yjbVar.G1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = hi6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(ijb.g(G3));
                    ijbVar4.o = bm.M(f2) + ijbVar4.o;
                }
                if (yjbVar.t1 || yjbVar.A1 || yjbVar.B1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = yjbVar.i1;
                    long m = inputPeer2 != null ? si3.m(inputPeer2) : dlc.h(yjbVar.a).e();
                    lj7.s1(yjbVar.a).O1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(hi6.M0(2131744346, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                vfb b = lj7.s1(yjbVar.a).O1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(hi6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(ijb.b(hi6.M0(2131744368, null), sb, 1));
                    ijbVar4.o = bm.M(50.0f) + ijbVar4.o;
                }
                if (!yjbVar.P1 && ((!yjbVar.u1 || yjbVar.S1 == null) && !(z8 = yjbVar.A1) && !yjbVar.B1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = yjbVar.G1;
                        G2 = hi6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = hi6.M0(z4 ? 2131744180 : z7 ? 2131744182 : 2131744181, null);
                    }
                    arrayList4.add(ijb.g(G2));
                    ijbVar4.o = bm.M(f2) + ijbVar4.o;
                }
                if (yjbVar.t1 && yjbVar.u1 && yjbVar.S1 != null) {
                    String M012 = hi6.M0(2131744233, null);
                    BitmapDrawable bitmapDrawable = yjbVar.R1;
                    ijb ijbVar14 = new ijb(9, false);
                    ijbVar14.e = M012;
                    ijbVar14.d = bitmapDrawable;
                    ijbVar14.q = (byte) 0;
                    arrayList4.add(ijbVar14);
                    ijbVar4.o = bm.M(50.0f) + ijbVar4.o;
                    arrayList4.add(ijb.g(hi6.M0(2131744232, null)));
                    ijbVar4.o = bm.M(72.0f) + ijbVar4.o;
                }
                if (yjbVar.B1) {
                    arrayList4.add(ijb.b(hi6.M0(2131748515, null), "", 5));
                    ijbVar4.o = bm.M(50.0f) + ijbVar4.o;
                    arrayList4.add(ijb.g(null));
                    ijbVar4.o = bm.M(52.0f) + ijbVar4.o;
                }
                if (yjbVar.A1 && yjbVar.r1) {
                    String M013 = hi6.M0(2131748524, null);
                    ijb ijbVar15 = new ijb(8, false);
                    ijbVar15.e = M013;
                    arrayList4.add(ijbVar15);
                    ijbVar4.o = bm.M(40.0f) + ijbVar4.o;
                    ijb ijbVar16 = new ijb(10, false);
                    ijbVar16.q = (byte) 8;
                    arrayList4.add(ijbVar16);
                    ijbVar4.o = bm.M(75.0f) + ijbVar4.o;
                    arrayList4.add(ijb.g(hi6.M0(2131748522, null)));
                    ijbVar4.o = bm.M(50.0f) + ijbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            ijb g2 = ijb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            ijbVar4.o = bm.M(12.0f) + ijbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!yjbVar.P1) {
            }
            z6 = yjbVar.A1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(ijb.g(null));
            ijbVar4.o = bm.M(12.0f) + ijbVar4.o;
            if (yjbVar.t1) {
            }
            z7 = z5;
            if (!yjbVar.P1) {
                if (z8) {
                }
                arrayList4.add(ijb.g(G2));
                ijbVar4.o = bm.M(f2) + ijbVar4.o;
            }
            if (yjbVar.t1) {
                String M0122 = hi6.M0(2131744233, null);
                BitmapDrawable bitmapDrawable2 = yjbVar.R1;
                ijb ijbVar142 = new ijb(9, false);
                ijbVar142.e = M0122;
                ijbVar142.d = bitmapDrawable2;
                ijbVar142.q = (byte) 0;
                arrayList4.add(ijbVar142);
                ijbVar4.o = bm.M(50.0f) + ijbVar4.o;
                arrayList4.add(ijb.g(hi6.M0(2131744232, null)));
                ijbVar4.o = bm.M(72.0f) + ijbVar4.o;
            }
            if (yjbVar.B1) {
            }
            if (yjbVar.A1) {
                String M0132 = hi6.M0(2131748524, null);
                ijb ijbVar152 = new ijb(8, false);
                ijbVar152.e = M0132;
                arrayList4.add(ijbVar152);
                ijbVar4.o = bm.M(40.0f) + ijbVar4.o;
                ijb ijbVar162 = new ijb(10, false);
                ijbVar162.q = (byte) 8;
                arrayList4.add(ijbVar162);
                ijbVar4.o = bm.M(75.0f) + ijbVar4.o;
                arrayList4.add(ijb.g(hi6.M0(2131748522, null)));
                ijbVar4.o = bm.M(50.0f) + ijbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!yjbVar.P1) {
        }
        z6 = yjbVar.A1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(ijb.g(null));
        ijbVar4.o = bm.M(12.0f) + ijbVar4.o;
        if (yjbVar.t1) {
        }
        z7 = z5;
        if (!yjbVar.P1) {
        }
        if (yjbVar.t1) {
        }
        if (yjbVar.B1) {
        }
        if (yjbVar.A1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.J);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        ojbVar = this.n;
        if (ojbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        ub5 ub5Var = this.E;
        if (ub5Var == null) {
            return;
        }
        byte b = 0;
        if (yjb.H0(this.c, this.d).size() > 0) {
            ub5Var.a(hi6.M0(2131743188, null), new ljb(this, b));
            return;
        }
        if (z) {
            ub5Var.setRightText(null);
            return;
        }
        mj mjVar = ub5Var.b;
        mjVar.c(null, false, true);
        mjVar.setOnClickListener(null);
        mjVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        mjb mjbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet H0 = yjb.H0(this.c, this.d);
        int i = this.a;
        yjb yjbVar = this.a0;
        if (i == 3) {
            yjbVar.p1 = H0.size();
        } else if (i == 4) {
            yjbVar.l1 = H0.size();
        }
        lj7 s1 = lj7.s1(yjbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            mjbVar = this.y;
            ArrayList arrayList4 = mjbVar.e;
            arrayList = mjbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            ij5 ij5Var = (ij5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(ij5Var.getUid()))) {
                arrayList2.add(ij5Var);
            }
            i2++;
        }
        Iterator it = H0.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            int i3 = 0;
            while (true) {
                if (i3 >= arrayList.size()) {
                    Object X1 = longValue >= 0 ? s1.X1(l) : s1.M0(l);
                    if (X1 != null) {
                        ij5 ij5Var2 = new ij5(getContext(), X1, null, true, yjbVar.H0);
                        ij5Var2.setOnClickListener(this);
                        arrayList3.add(ij5Var2);
                    }
                } else if (((ij5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        yba ybaVar = mjbVar.d;
        ArrayList arrayList5 = ybaVar.e;
        ArrayList arrayList6 = ybaVar.d;
        ArrayList arrayList7 = ybaVar.f;
        vjb vjbVar = (vjb) ybaVar.n;
        vjbVar.I = true;
        ArrayList arrayList8 = vjbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = ybaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((ij5) arrayList2.get(i4)).setOnClickListener(null);
        }
        ybaVar.c();
        if (z) {
            ybaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            ybaVar.b = animatorSet;
            animatorSet.addListener(new ujb(ybaVar, arrayList2, objArr == true ? 1 : 0));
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
                ij5 ij5Var3 = (ij5) arrayList2.get(i5);
                arrayList5.add(ij5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(ij5Var3, (Property<ij5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ij5Var3, (Property<ij5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ij5Var3, (Property<ij5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                ij5 ij5Var4 = (ij5) arrayList3.get(i6);
                arrayList6.add(ij5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(ij5Var4, (Property<ij5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ij5Var4, (Property<ij5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ij5Var4, (Property<ij5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                ybaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            ybaVar.b = null;
            ybaVar.c = false;
            vjbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            ybaVar.addView((View) arrayList3.get(i8));
        }
        ybaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        mjb mjbVar = this.y;
        if (z || this.V || getTranslationX() != 0.0f) {
            this.O = false;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            mjbVar.setTranslationY(c);
        } else if (!this.O || Math.abs(this.P - c) > 1.0f) {
            this.O = true;
            ValueAnimator valueAnimator2 = this.Q;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.Q = null;
            }
            float translationY = mjbVar.getTranslationY();
            this.P = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new daa(this, (byte) 29));
            this.Q.addListener(new hcb(this, (byte) 6));
            this.Q.setInterpolator(new LinearInterpolator());
            this.Q.setDuration(180L);
            this.Q.start();
        }
        boolean z3 = this.G;
        o78 o78Var = this.F;
        if (!z3) {
            o78Var.setVisibility(8);
            return;
        }
        o78Var.setVisibility(0);
        float f = -o78Var.getHeight();
        int i = 0;
        while (true) {
            dg9 dg9Var = this.f;
            if (i >= dg9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = dg9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.R != z2) {
            this.R = z2;
            ((pe0) o78Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        o78Var.setTranslationY(Math.max(bm.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = yjb.T1;
        rv7.f(this.a0.a).b(this, rv7.V);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        mjb mjbVar = this.y;
        if (!mjbVar.e.contains(view)) {
            return;
        }
        ij5 ij5Var = (ij5) view;
        if (!ij5Var.E) {
            ij5 ij5Var2 = mjbVar.f;
            if (ij5Var2 != null) {
                ij5Var2.a();
                mjbVar.f = null;
            }
            mjbVar.f = ij5Var;
            ij5Var.b();
            return;
        }
        mjbVar.f = null;
        yba ybaVar = mjbVar.d;
        vjb vjbVar = (vjb) ybaVar.n;
        vjbVar.I = true;
        vjbVar.e.remove(ij5Var);
        ij5Var.setOnClickListener(null);
        ybaVar.c();
        ybaVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        ybaVar.b = animatorSet;
        animatorSet.addListener(new z88((Object) ybaVar, (Object) ij5Var, (byte) 20));
        ArrayList arrayList = ybaVar.h;
        arrayList.clear();
        arrayList.add(ij5Var);
        ArrayList arrayList2 = ybaVar.d;
        arrayList2.clear();
        ybaVar.e.clear();
        arrayList2.add(ij5Var);
        ArrayList arrayList3 = ybaVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(ij5Var, (Property<ij5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(ij5Var, (Property<ij5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(ij5Var, (Property<ij5, Float>) View.ALPHA, 1.0f, 0.0f));
        ybaVar.requestLayout();
        long uid = ij5Var.getUid();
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
        int i = yjb.T1;
        rv7.f(this.a0.a).n(this, rv7.V);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = yjb.T1;
        yjb yjbVar = this.a0;
        int i4 = yjbVar.e;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, bm.m + (this.a == 0 ? 0 : bm.M(56.0f)), 0, 0);
        boolean z = this.W;
        boolean z2 = yjbVar.d;
        qjb qjbVar = this.r;
        dg9 dg9Var = this.f;
        if (z != z2) {
            float c = c();
            if (yjbVar.d && c + Math.min(bm.M(150.0f), this.y.L) > dg9Var.getPaddingTop()) {
                pb6 pb6Var = new pb6(getContext(), 2, 0.7f);
                pb6Var.a = 1;
                pb6Var.p = -bm.M(56.0f);
                this.h.v0(pb6Var);
            }
            int i5 = this.a;
            boolean z3 = yjbVar.d;
            View view = this.s;
            if (i5 == 0) {
                qjbVar.setTranslationY(z3 ? this.U : 0.0f);
                view.setTranslationY(yjbVar.d ? this.U : 0.0f);
            } else {
                int i6 = this.U;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = qjbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    qjbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                qjbVar.d = ofFloat;
                ofFloat.addUpdateListener(new pjb(qjbVar, (byte) 1));
                qjbVar.d.addListener(new hcb(qjbVar, (byte) 7));
                qjbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = qjbVar.d;
                f73 f73Var = kb.w;
                valueAnimator2.setInterpolator(f73Var);
                qjbVar.d.start();
                view.setTranslationY(yjbVar.d ? this.U : -r5);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(f73Var).withEndAction(new jjb(this, b)).start();
            }
            this.W = yjbVar.d;
        }
        dg9Var.setPadding(0, 0, 0, qjbVar.getMeasuredHeight());
    }
}
