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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ktb extends FrameLayout implements View.OnClickListener, a38 {
    public final mh5 H;
    public final qf8 I;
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
    public final fv6 b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public final HashMap d;
    public final /* synthetic */ ptb d0;
    public final FrameLayout e;
    public final oo9 f;
    public final xh6 h;
    public final gtb n;
    public final itb r;
    public final View s;
    public final z71 w;
    public final z71 x;
    public final etb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ktb(ptb ptbVar, Context context) {
        super(context);
        this.d0 = ptbVar;
        this.b = new fv6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.V = -1;
        int i = ptb.W1;
        mh5 mh5Var = new mh5(context, ptbVar.K0);
        this.H = mh5Var;
        etb etbVar = new etb(this, context, ptbVar.K0, new btb(this, (byte) 4));
        this.y = etbVar;
        int i2 = ord.b5;
        qsd.h(i2, ptbVar.K0, etbVar);
        etbVar.setOnSearchTextChange(new ctb(this, (byte) 3));
        qf8 qf8Var = new qf8(context, ptbVar.K0);
        this.I = qf8Var;
        qf8Var.h = new btb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, an.M(56.0f) + an.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, tzg.e(-1, -1, e38.D1));
        oo9 oo9Var = new oo9(context, ptbVar.K0);
        this.f = oo9Var;
        oo9Var.setClipToPadding(false);
        oo9Var.setTranslateSelector(true);
        byte b = 2;
        gtb gtbVar = new gtb(this, context, ptbVar.K0, etbVar, new tm8(ptbVar, b));
        this.n = gtbVar;
        oo9Var.setAdapter(gtbVar);
        gtbVar.h = oo9Var;
        xh6 xh6Var = new xh6();
        this.h = xh6Var;
        oo9Var.setLayoutManager(xh6Var);
        oo9Var.setOnScrollListener(new x82(this, b));
        oo9Var.setOnItemClickListener(new m6a((Object) this, (Object) context, (byte) 11));
        frameLayout.addView(oo9Var, tzg.c(-1.0f, -1));
        ftb ftbVar = new ftb(this);
        ftbVar.n(350L);
        ftbVar.o(d93.h);
        ftbVar.C = false;
        ftbVar.m = false;
        oo9Var.setItemAnimator(ftbVar);
        frameLayout.addView(etbVar, tzg.e(-1, -2, 55));
        frameLayout.addView(mh5Var, tzg.e(-1, 32, 55));
        addView(qf8Var, tzg.e(-1, -2, 55));
        itb itbVar = new itb(this, context);
        this.r = itbVar;
        itbVar.setClickable(true);
        itbVar.setOrientation(1);
        itbVar.setPadding(an.M(10.0f) + ptbVar.v0, an.M(10.0f), an.M(10.0f) + ptbVar.v0, an.M(10.0f));
        qsd.h(i2, ptbVar.K0, itbVar);
        z71 z71Var = new z71(ptbVar.K0, context, true);
        this.w = z71Var;
        z71Var.setOnClickListener(new dtb(this, (byte) 1));
        z71Var.f();
        itbVar.addView(z71Var, tzg.r(-1, 48, 87));
        z71 z71Var2 = new z71(ptbVar.K0, context, false);
        this.x = z71Var2;
        z71Var2.setOnClickListener(new dtb(this, b));
        z71Var2.f();
        itbVar.addView(z71Var2, tzg.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        qsd.h(i2, ptbVar.K0, view);
        addView(view, tzg.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(itbVar, tzg.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = an.N3(zfe.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || de9.s(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = an.N3(zfe.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || de9.s(" ", str, lowerCase2)) {
                return true;
            }
            ArrayList<cgc> arrayList = user.usernames;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    cgc cgcVar = arrayList.get(i);
                    if (cgcVar.active && an.N3(cgcVar.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String lowerCase3 = an.N3(chat.title).toLowerCase();
            if (lowerCase3.startsWith(str) || de9.s(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = an.N3(yg2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || de9.s(" ", str, lowerCase4)) {
                return true;
            }
            ArrayList<cgc> arrayList2 = chat.usernames;
            if (arrayList2 != null) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    cgc cgcVar2 = arrayList2.get(i2);
                    if (cgcVar2.active && an.N3(cgcVar2.username).toLowerCase().startsWith(str)) {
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
            int i = ptb.W1;
            arrayList.addAll(kq7.w1(this.d0.a).S1().L);
            int i2 = 0;
            while (true) {
                fv6 fv6Var = this.b;
                if (i2 >= fv6Var.m()) {
                    break;
                }
                long j = fv6Var.j(i2);
                if (!((Boolean) fv6Var.n(i2)).booleanValue()) {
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
        ptb ptbVar = this.d0;
        if (i == 4) {
            arrayList.addAll(ptbVar.m1);
            hashMap.putAll(ptbVar.n1);
        } else if (i == 5) {
            arrayList.addAll(ptbVar.C1);
        } else if (i == 1) {
            int i2 = ptb.W1;
            ArrayList D0 = ptbVar.D0();
            for (int i3 = 0; i3 < D0.size(); i3 = kuf.f(i3, 1, ((TLRPC.User) D0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(ptbVar.p1);
        } else if (i == 3) {
            arrayList.addAll(ptbVar.q1);
            hashMap.putAll(ptbVar.r1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        etb etbVar = this.y;
        etbVar.setText("");
        etbVar.setVisibility(i == 0 ? 8 : 0);
        etbVar.P = true;
        this.M = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        oo9 oo9Var = this.f;
        if (i4 != 0) {
            oo9Var.B0(0);
        }
        oo9Var.requestLayout();
        this.V = -1;
    }

    public final float c() {
        int i = 0;
        float f = -w50.d(150.0f, Math.min(an.M(150.0f), this.y.O), 0);
        while (true) {
            oo9 oo9Var = this.f;
            if (i >= oo9Var.getChildCount()) {
                return f;
            }
            View childAt = oo9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        df dfVar;
        if (i != e38.V || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (dfVar = this.K) == null || this.L != chatFull.id) {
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
        ptb ptbVar = this.d0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = ptb.W1;
                TLRPC.User b2 = kq7.w1(ptbVar.a).b2(Long.valueOf(j2));
                if (b2 != null && !zfe.D(b2) && !b2.bot && b2.id != 777000 && j2 != 0) {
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
            int i5 = ptb.W1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ptbVar.K0, context);
            alertDialog$Builder.a.X = qo6.M0(2131743988, null);
            g19.z(null, 2131752532, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = ptb.W1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ptbVar.K0, context2);
        alertDialog$Builder2.a.X = qo6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(qo6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new hv0((Object) this, j, (Object) arrayList, (byte) 10));
        g19.z(null, 2131752532, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        ptb ptbVar = this.d0;
        z71 z71Var = this.x;
        int i2 = 0;
        z71 z71Var2 = this.w;
        if (i == 0) {
            z71Var2.setShowZero(false);
            z71Var2.setEnabled(true);
            z71Var2.c(0, z);
            if (ptbVar.E1) {
                z71Var2.i(qo6.M0(2131744004, null), z, true);
            } else if (ptbVar.S1) {
                z71Var2.i(qo6.M0(2131744004, null), z, true);
            } else {
                int i3 = ptbVar.B1;
                if (i3 == 1) {
                    z71Var2.i(qo6.M0(ptbVar.D1 ? 2131744069 : 2131744008, null), z, true);
                } else {
                    z71Var2.i(qo6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            z71Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            z71Var2.setShowZero(false);
            z71Var2.setEnabled(true);
            z71Var2.i(qo6.M0(2131744003, null), z, true);
            z71Var2.c(arrayList.size(), z);
            z71Var.setVisibility(8);
            return;
        }
        itb itbVar = this.r;
        if (i == 3) {
            int size = ptb.I0(arrayList, this.d).size();
            ptbVar.s1 = size;
            z71Var2.i(qo6.M0(2131744004, null), z, true);
            z71Var2.setShowZero(false);
            itbVar.a(size <= 0, z);
            z71Var2.c(size, z);
            z71Var2.setEnabled(size > 0);
            z71Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            z71Var2.setShowZero(false);
            z71Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                z71Var2.i(qo6.M0(2131744004, null), z, true);
                z71Var2.c(0, z);
            } else {
                z71Var2.i(qo6.M0(2131744009, null), z, true);
                z71Var2.c(arrayList.size(), z);
            }
            z71Var.setVisibility(8);
            return;
        }
        if (i == 5) {
            z71Var2.setShowZero(true);
            z71Var2.setEnabled(!arrayList.isEmpty());
            z71Var2.c(arrayList.size(), z);
            z71Var.setVisibility(8);
            return;
        }
        if (i != 6) {
            if (i == 4) {
                int size2 = ptb.I0(ptbVar.m1, ptbVar.n1).size();
                ptbVar.o1 = size2;
                z71Var2.i(qo6.M0(2131744004, null), z, true);
                z71Var2.setShowZero(false);
                itbVar.a(false, z);
                z71Var2.c(size2, z);
                z71Var2.setEnabled(true);
                z71Var.setVisibility(8);
                return;
            }
            return;
        }
        z71Var2.setShowZero(false);
        z71Var2.setEnabled(true);
        z71Var2.i(qo6.M0(2131744003, null), z, true);
        int i4 = ptb.W1;
        npb S1 = kq7.w1(ptbVar.a).S1();
        if (!S1.O) {
            while (true) {
                fv6 fv6Var = this.b;
                if (i2 >= fv6Var.m()) {
                    break;
                }
                long j = fv6Var.j(i2);
                ((Boolean) fv6Var.n(i2)).getClass();
                S1.L.contains(Long.valueOf(j));
                i2++;
            }
        } else {
            z71Var2.c(arrayList.size(), z);
        }
        z71Var.setVisibility(8);
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int U;
        ptb ptbVar = this.d0;
        ArrayList arrayList2 = ptbVar.C1;
        HashMap hashMap = ptbVar.r1;
        ArrayList arrayList3 = ptbVar.q1;
        ArrayList arrayList4 = ptbVar.p1;
        HashMap hashMap2 = ptbVar.n1;
        ArrayList arrayList5 = ptbVar.m1;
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
        if (this.a == 3 && (ptbVar.G1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.V;
                if (i2 != -1) {
                    ptbVar.G1 = i2;
                }
            } else {
                this.V = ptbVar.G1;
                ptbVar.G1 = 3;
            }
        }
        HashSet I0 = ptb.I0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.P;
            if (i3 >= arrayList.size()) {
                break;
            }
            atb atbVar = (atb) arrayList.get(i3);
            if (atbVar != null) {
                byte b = atbVar.i;
                if (b > 0) {
                    atbVar.k = ptbVar.G1 == b;
                    atbVar.l = false;
                } else {
                    TLRPC.User user = atbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        atbVar.k = contains;
                        atbVar.l = !contains && I0.contains(Long.valueOf(atbVar.g.id));
                    } else {
                        TLRPC.Chat chat = atbVar.h;
                        if (chat != null) {
                            atbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            atbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            oo9 oo9Var = this.f;
            if (i4 >= oo9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = oo9Var.getChildAt(i4);
            if ((childAt instanceof otb) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                atb atbVar2 = (atb) arrayList.get(U);
                otb otbVar = (otb) childAt;
                otbVar.c(atbVar2.k || atbVar2.l, z);
                TLRPC.Chat chat2 = atbVar2.h;
                if (chat2 != null) {
                    otbVar.b(z, ptbVar.F0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (atbVar2.l && !atbVar2.k) {
                        r8 = 0.5f;
                    }
                    otbVar.b(z, r8);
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
        gtb gtbVar;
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
        mh5 mh5Var = this.H;
        ptb ptbVar = this.d0;
        if (i3 != 0) {
            qf8 qf8Var = this.I;
            if (i3 == 1) {
                qf8Var.e(qo6.M0(2131744023, null));
                qf8Var.d(true);
                ((yf0) qf8Var.e).c(false, 0.0f);
                arrayList4.add(atb.d());
                arrayList4.add(atb.c());
                arrayList4.size();
                arrayList4.add(atb.e());
                arrayList4.add(atb.f());
                M2 = an.M(56.0f) + 0.0f + an.M(150.0f) + an.M(32.0f);
                mh5Var.setText(qo6.M0(2131744024, null));
                i(z);
                this.J = true;
            } else if (i3 == 2) {
                qf8Var.e(qo6.M0(2131744018, null));
                qf8Var.d(true);
                ((yf0) qf8Var.e).c(false, 0.0f);
                arrayList4.add(atb.d());
                arrayList4.add(atb.c());
                arrayList4.size();
                arrayList4.add(atb.e());
                arrayList4.add(atb.f());
                M2 = an.M(56.0f) + 0.0f + an.M(150.0f) + an.M(32.0f);
                mh5Var.setText(qo6.M0(2131744019, null));
                i(z);
                this.J = true;
            } else if (i3 == 3) {
                qf8Var.e(qo6.M0(2131744016, null));
                qf8Var.d(true);
                ((yf0) qf8Var.e).c(false, 0.0f);
                arrayList4.add(atb.d());
                arrayList4.add(atb.c());
                arrayList4.size();
                arrayList4.add(atb.e());
                arrayList4.add(atb.f());
                M2 = an.M(56.0f) + 0.0f + an.M(150.0f) + an.M(32.0f);
                mh5Var.setText(qo6.M0(2131744017, null));
                i(z);
                this.J = true;
            } else if (i3 == 5) {
                qf8Var.e(qo6.M0(2131744027, null));
                qf8Var.d(ptbVar.H1);
                ((yf0) qf8Var.e).c(false, 0.0f);
                arrayList4.add(atb.d());
                arrayList4.add(atb.c());
                arrayList4.size();
                arrayList4.add(atb.e());
                arrayList4.add(atb.f());
                M2 = an.M(56.0f) + 0.0f + an.M(150.0f) + an.M(32.0f);
                mh5Var.setText(qo6.M0(2131744028, null));
                i(z);
                this.J = true;
            } else if (i3 == 6) {
                qf8Var.e(qo6.M0(2131744025, null));
                qf8Var.d(true);
                ((yf0) qf8Var.e).c(false, 0.0f);
                arrayList4.add(atb.d());
                arrayList4.add(atb.c());
                arrayList4.size();
                arrayList4.add(atb.e());
                arrayList4.add(atb.f());
                M2 = an.M(56.0f) + 0.0f + an.M(150.0f) + an.M(32.0f);
                mh5Var.setText(qo6.M0(2131744026, null));
                i(z);
                this.J = true;
            } else if (i3 == 4) {
                qf8Var.e(qo6.M0(2131744020, null));
                qf8Var.d(true);
                ((yf0) qf8Var.e).c(false, 0.0f);
                arrayList4.add(atb.d());
                arrayList4.add(atb.c());
                arrayList4.size();
                arrayList4.add(atb.e());
                arrayList4.add(atb.f());
                M = an.M(56.0f) + 0.0f + an.M(150.0f) + an.M(32.0f);
                mh5Var.setText(qo6.M0(2131744021, null));
                i(z);
                this.J = true;
                boolean isEmpty = TextUtils.isEmpty(this.M);
                if (this.a != 0) {
                    String lowerCase = an.N3(this.M).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = ptb.W1;
                        arrayList = new ArrayList();
                        kq7 w1 = kq7.w1(ptbVar.a);
                        ArrayList arrayList5 = w1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (w1.x(dialog)) {
                                boolean D = dm3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User b22 = w1.b2(Long.valueOf(j));
                                    if (b22 != null && !b22.bot && b22.id != 777000 && !zfe.D(b22)) {
                                        arrayList.add(b22);
                                    }
                                } else if (dm3.y(j) && (O02 = w1.O0(Long.valueOf(-dialog.id))) != null && !yg2.c0(O02)) {
                                    arrayList.add(O02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = ptbVar.R1 && (i4 == 3 || i4 == 6);
                        kq7 w12 = kq7.w1(ptbVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = w12.y;
                        ConcurrentHashMap concurrentHashMap = b03.r(ptbVar.a).j0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (ptbVar.T1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                b03.r(ptbVar.a).A(0L, false);
                            }
                            ptbVar.T1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (dm3.D(dialog2.id)) {
                                TLRPC.User b23 = w12.b2(Long.valueOf(dialog2.id));
                                if (b23 != null && !b23.bot && b23.id != 777000 && !zfe.D(b23) && !b23.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(b23.id)) != null))) {
                                    hashMap.put(Long.valueOf(b23.id), Boolean.TRUE);
                                    arrayList6.add(b23);
                                }
                            } else if (z3 && dm3.y(dialog2.id) && (O0 = w12.O0(Long.valueOf(-dialog2.id))) != null && !yg2.V(O0)) {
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
                                if (!hashMap.containsKey(l) && (b2 = w12.b2(l)) != null && !b2.bot && b2.id != 777000 && !zfe.D(b2)) {
                                    arrayList6.add(b2);
                                    hashMap.put(Long.valueOf(b2.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet I0 = ptb.I0(arrayList8, hashMap2);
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
                                atb i13 = atb.i(user, contains, !contains && I0.contains(Long.valueOf(user.id)));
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
                                    atb atbVar = new atb(3, true);
                                    atbVar.h = chat;
                                    atbVar.k = containsKey;
                                    int i17 = this.a;
                                    atbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(atbVar);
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
                                atb i19 = atb.i(user2, contains2, !contains2 && I0.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += an.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                atb atbVar2 = new atb(3, true);
                                atbVar2.h = chat2;
                                atbVar2.k = containsKey2;
                                int i21 = this.a;
                                atbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(atbVar2);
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
                            arrayList4.add(new atb(5, false));
                            f += an.M(150.0f);
                        }
                        oo9 oo9Var = this.f;
                        float measuredHeight = (oo9Var != null ? ((oo9Var.getMeasuredHeight() - oo9Var.getPaddingTop()) - oo9Var.getPaddingBottom()) + (ptbVar.d ? this.a0 : 0) : ((an.q.y - an.M(56.0f)) - an.n) - an.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            atb atbVar3 = new atb(-1, false);
                            atbVar3.p = (int) measuredHeight;
                            arrayList4.add(atbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                gtbVar = this.n;
                if (gtbVar != null) {
                    if (!z || ptbVar.G1 == 0) {
                        gtbVar.f();
                    } else {
                        gtbVar.E(arrayList3, arrayList4);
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
            gtbVar = this.n;
            if (gtbVar != null) {
            }
            this.e.invalidate();
        }
        this.J = false;
        mh5Var.setVisibility(8);
        int i22 = ptb.W1;
        int i23 = ptbVar.a;
        ArrayList arrayList10 = ptbVar.q1;
        ArrayList arrayList11 = ptbVar.m1;
        HashSet hashSet = ptbVar.t1;
        ArrayList arrayList12 = ptbVar.p1;
        ArrayList arrayList13 = kq7.w1(i23).S1().T;
        atb atbVar4 = new atb(-1, false);
        atbVar4.o = 24;
        arrayList4.add(atbVar4);
        if (ptbVar.E1) {
            String M0 = qo6.M0(2131748428, null);
            atb atbVar5 = new atb(11, false);
            atbVar5.e = M0;
            arrayList4.add(atbVar5);
            atbVar4.o = an.M(72.0f) + atbVar4.o;
        } else if (ptbVar.y1 && (ptbVar.S1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M02 = ptbVar.S1 ? qo6.M0(2131744022, null) : qo6.M0(ptbVar.D1 ? 2131744070 : 2131744011, null);
            if (ptbVar.D1) {
                G = qo6.M0(2131744071, null);
            } else {
                int i24 = ptbVar.J1;
                G = i24 != Integer.MAX_VALUE ? qo6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : qo6.M0(2131744014, null);
            }
            atb atbVar6 = new atb(4, false);
            atbVar6.e = M02;
            atbVar6.f = G;
            arrayList4.add(atbVar6);
            atbVar4.o = an.M(72.0f) + atbVar4.o;
        } else {
            String M03 = qo6.M0(ptbVar.D1 ? 2131744068 : 2131743968, null);
            atb atbVar7 = new atb(8, false);
            atbVar7.e = M03;
            arrayList4.add(atbVar7);
            atbVar4.o = an.M(50.0f) + atbVar4.o;
            TLRPC.InputPeer inputPeer = ptbVar.l1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                atb i25 = atb.i(mfe.h(ptbVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                atbVar4.o = an.M(62.0f) + atbVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                atb i26 = atb.i(kq7.w1(ptbVar.a).b2(Long.valueOf(ptbVar.l1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                atbVar4.o = an.M(62.0f) + atbVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat O03 = kq7.w1(ptbVar.a).O0(Long.valueOf(ptbVar.l1.channel_id));
                    atb atbVar8 = new atb(3, true);
                    atbVar8.h = O03;
                    atbVar8.k = false;
                    atbVar8.n = true;
                    arrayList4.add(atbVar8);
                    z5 = yg2.V(O03);
                    atbVar4.o = an.M(104.0f) + atbVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat O04 = kq7.w1(ptbVar.a).O0(Long.valueOf(ptbVar.l1.chat_id));
                    atb atbVar9 = new atb(3, true);
                    atbVar9.h = O04;
                    atbVar9.k = false;
                    atbVar9.n = true;
                    arrayList4.add(atbVar9);
                    atbVar4.o = an.M(104.0f) + atbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                atb g = atb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                atbVar4.o = an.M(12.0f) + atbVar4.o;
                if (z4) {
                    String M04 = qo6.M0(ptbVar.D1 ? 2131744067 : 2131743963, null);
                    atb atbVar10 = new atb(8, false);
                    atbVar10.e = M04;
                    arrayList4.add(atbVar10);
                    atbVar4.o = an.M(40.0f) + atbVar4.o;
                }
                if (z4 || ptbVar.E1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    atb h = atb.h(4, ptbVar.o1, ptbVar.G1 == 4);
                    arrayList4.add(h);
                    atbVar4.o = an.M(56.0f) + atbVar4.o;
                    if (ptbVar.o1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = ptbVar.n1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = kq7.w1(ptbVar.a).b2((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = kq7.w1(ptbVar.a).b2((Long) arrayList11.get(0));
                        }
                    }
                    atb h2 = atb.h(2, arrayList12.size(), ptbVar.G1 == 2);
                    arrayList4.add(h2);
                    atbVar4.o = an.M(56.0f) + atbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = kq7.w1(ptbVar.a).b2((Long) arrayList12.get(0));
                    }
                    ArrayList D0 = ptbVar.D0();
                    atb h3 = atb.h(1, D0.size(), ptbVar.G1 == 1);
                    arrayList4.add(h3);
                    atbVar4.o = an.M(56.0f) + atbVar4.o;
                    if (D0.size() == 1 && (D0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) D0.get(0);
                    }
                    atb h4 = atb.h(3, ptbVar.s1, ptbVar.G1 == 3);
                    arrayList4.add(h4);
                    atbVar4.o = an.M(56.0f) + atbVar4.o;
                    if (ptbVar.s1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = ptbVar.r1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = kq7.w1(ptbVar.a).b2((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = kq7.w1(ptbVar.a).b2((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = kq7.w1(ptbVar.a).S1().N;
                    boolean z12 = ptbVar.D1;
                    arrayList4.add(atb.g(an.S2(i27 <= 0 ? qo6.M0(z12 ? 2131744078 : 2131744169, null) : qo6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), ord.Rc, 0, new btb(this, (byte) 3), ptbVar.K0)));
                    atbVar4.o = an.M(80.0f) + atbVar4.o;
                }
                if (!ptbVar.S1) {
                    if (ptbVar.D1 && !ptbVar.E1) {
                        if (ptbVar.z1) {
                            arrayList4.add(atb.b(qo6.M0(2131748436, null), "", 5));
                            atbVar4.o = an.M(50.0f) + atbVar4.o;
                            arrayList4.add(atb.b(qo6.M0(2131748442, null), "", 6));
                            atbVar4.o = an.M(50.0f) + atbVar4.o;
                            arrayList4.add(atb.g(null));
                            atbVar4.o = an.M(12.0f) + atbVar4.o;
                        } else {
                            arrayList4.add(atb.b(qo6.M0(2131748441, null), "", 5));
                            atbVar4.o = an.M(50.0f) + atbVar4.o;
                            arrayList4.add(atb.g(qo6.M0(2131748440, null)));
                            atbVar4.o = an.M(30.0f) + atbVar4.o;
                        }
                    }
                    if (ptbVar.D1) {
                        String M05 = qo6.M0(2131744080, null);
                        boolean z13 = ptbVar.u1;
                        atb atbVar11 = new atb(7, false);
                        atbVar11.c = (byte) 2;
                        atbVar11.e = M05;
                        atbVar11.k = z13;
                        arrayList4.add(atbVar11);
                        atbVar4.o = an.M(50.0f) + atbVar4.o;
                    }
                    if (!ptbVar.E1) {
                        String M06 = qo6.M0(2131744182, null);
                        boolean z14 = ptbVar.v1;
                        atb atbVar12 = new atb(7, false);
                        atbVar12.c = (byte) 0;
                        atbVar12.e = M06;
                        atbVar12.k = z14;
                        arrayList4.add(atbVar12);
                        atbVar4.o = an.M(50.0f) + atbVar4.o;
                    }
                    if (!ptbVar.D1 && !ptbVar.E1) {
                        String M07 = qo6.M0(z4 ? 2131744108 : z5 ? 2131744107 : 2131744102, null);
                        boolean z15 = ptbVar.w1;
                        atb atbVar13 = new atb(7, false);
                        atbVar13.c = (byte) 1;
                        atbVar13.e = M07;
                        atbVar13.k = z15;
                        arrayList4.add(atbVar13);
                        atbVar4.o = an.M(50.0f) + atbVar4.o;
                    }
                }
                z6 = ptbVar.D1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || ptbVar.E1) {
                    arrayList4.add(atb.g(null));
                    atbVar4.o = an.M(12.0f) + atbVar4.o;
                } else if (!ptbVar.S1 && ptbVar.x1 && ptbVar.V1 != null) {
                    if (z6) {
                        G3 = qo6.M0(z4 ? 2131744073 : z5 ? 2131744075 : 2131744074, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = ptbVar.J1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = qo6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(atb.g(G3));
                    atbVar4.o = an.M(f2) + atbVar4.o;
                }
                if (ptbVar.w1 || ptbVar.D1 || ptbVar.E1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = ptbVar.l1;
                    long m = inputPeer2 != null ? dm3.m(inputPeer2) : mfe.h(ptbVar.a).e();
                    kq7.w1(ptbVar.a).S1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(qo6.M0(2131744239, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                gpb b = kq7.w1(ptbVar.a).S1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(qo6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(atb.b(qo6.M0(2131744261, null), sb, 1));
                    atbVar4.o = an.M(50.0f) + atbVar4.o;
                }
                if (!ptbVar.S1 && ((!ptbVar.x1 || ptbVar.V1 == null) && !(z8 = ptbVar.D1) && !ptbVar.E1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = ptbVar.J1;
                        G2 = qo6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = qo6.M0(z4 ? 2131744073 : z7 ? 2131744075 : 2131744074, null);
                    }
                    arrayList4.add(atb.g(G2));
                    atbVar4.o = an.M(f2) + atbVar4.o;
                }
                if (ptbVar.w1 && ptbVar.x1 && ptbVar.V1 != null) {
                    String M08 = qo6.M0(2131744126, null);
                    BitmapDrawable bitmapDrawable = ptbVar.U1;
                    atb atbVar14 = new atb(9, false);
                    atbVar14.e = M08;
                    atbVar14.d = bitmapDrawable;
                    atbVar14.q = (byte) 0;
                    arrayList4.add(atbVar14);
                    atbVar4.o = an.M(50.0f) + atbVar4.o;
                    arrayList4.add(atb.g(qo6.M0(2131744125, null)));
                    atbVar4.o = an.M(72.0f) + atbVar4.o;
                }
                if (ptbVar.E1) {
                    arrayList4.add(atb.b(qo6.M0(2131748436, null), "", 5));
                    atbVar4.o = an.M(50.0f) + atbVar4.o;
                    arrayList4.add(atb.g(null));
                    atbVar4.o = an.M(52.0f) + atbVar4.o;
                }
                if (ptbVar.D1 && ptbVar.u1) {
                    String M09 = qo6.M0(2131748445, null);
                    atb atbVar15 = new atb(8, false);
                    atbVar15.e = M09;
                    arrayList4.add(atbVar15);
                    atbVar4.o = an.M(40.0f) + atbVar4.o;
                    atb atbVar16 = new atb(10, false);
                    atbVar16.q = (byte) 8;
                    arrayList4.add(atbVar16);
                    atbVar4.o = an.M(75.0f) + atbVar4.o;
                    arrayList4.add(atb.g(qo6.M0(2131748443, null)));
                    atbVar4.o = an.M(50.0f) + atbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            atb g2 = atb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            atbVar4.o = an.M(12.0f) + atbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!ptbVar.S1) {
            }
            z6 = ptbVar.D1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(atb.g(null));
            atbVar4.o = an.M(12.0f) + atbVar4.o;
            if (ptbVar.w1) {
            }
            z7 = z5;
            if (!ptbVar.S1) {
                if (z8) {
                }
                arrayList4.add(atb.g(G2));
                atbVar4.o = an.M(f2) + atbVar4.o;
            }
            if (ptbVar.w1) {
                String M082 = qo6.M0(2131744126, null);
                BitmapDrawable bitmapDrawable2 = ptbVar.U1;
                atb atbVar142 = new atb(9, false);
                atbVar142.e = M082;
                atbVar142.d = bitmapDrawable2;
                atbVar142.q = (byte) 0;
                arrayList4.add(atbVar142);
                atbVar4.o = an.M(50.0f) + atbVar4.o;
                arrayList4.add(atb.g(qo6.M0(2131744125, null)));
                atbVar4.o = an.M(72.0f) + atbVar4.o;
            }
            if (ptbVar.E1) {
            }
            if (ptbVar.D1) {
                String M092 = qo6.M0(2131748445, null);
                atb atbVar152 = new atb(8, false);
                atbVar152.e = M092;
                arrayList4.add(atbVar152);
                atbVar4.o = an.M(40.0f) + atbVar4.o;
                atb atbVar162 = new atb(10, false);
                atbVar162.q = (byte) 8;
                arrayList4.add(atbVar162);
                atbVar4.o = an.M(75.0f) + atbVar4.o;
                arrayList4.add(atb.g(qo6.M0(2131748443, null)));
                atbVar4.o = an.M(50.0f) + atbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!ptbVar.S1) {
        }
        z6 = ptbVar.D1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(atb.g(null));
        atbVar4.o = an.M(12.0f) + atbVar4.o;
        if (ptbVar.w1) {
        }
        z7 = z5;
        if (!ptbVar.S1) {
        }
        if (ptbVar.w1) {
        }
        if (ptbVar.E1) {
        }
        if (ptbVar.D1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.M);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        gtbVar = this.n;
        if (gtbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        mh5 mh5Var = this.H;
        if (mh5Var == null) {
            return;
        }
        byte b = 0;
        if (ptb.I0(this.c, this.d).size() > 0) {
            mh5Var.a(qo6.M0(2131743079, null), new dtb(this, b));
            return;
        }
        if (z) {
            mh5Var.setRightText(null);
            return;
        }
        mk mkVar = mh5Var.b;
        mkVar.c(null, false, true);
        mkVar.setOnClickListener(null);
        mkVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        etb etbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet I0 = ptb.I0(this.c, this.d);
        int i = this.a;
        ptb ptbVar = this.d0;
        if (i == 3) {
            ptbVar.s1 = I0.size();
        } else if (i == 4) {
            ptbVar.o1 = I0.size();
        }
        kq7 w1 = kq7.w1(ptbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            etbVar = this.y;
            ArrayList arrayList4 = etbVar.e;
            arrayList = etbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            cp5 cp5Var = (cp5) arrayList.get(i2);
            if (!I0.contains(Long.valueOf(cp5Var.getUid()))) {
                arrayList2.add(cp5Var);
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
                        cp5 cp5Var2 = new cp5(getContext(), b2, null, true, ptbVar.K0);
                        cp5Var2.setOnClickListener(this);
                        arrayList3.add(cp5Var2);
                    }
                } else if (((cp5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        fla flaVar = etbVar.d;
        ArrayList arrayList5 = flaVar.e;
        ArrayList arrayList6 = flaVar.d;
        ArrayList arrayList7 = flaVar.f;
        mtb mtbVar = (mtb) flaVar.n;
        mtbVar.L = true;
        ArrayList arrayList8 = mtbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = flaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((cp5) arrayList2.get(i4)).setOnClickListener(null);
        }
        flaVar.c();
        if (z) {
            flaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            flaVar.b = animatorSet;
            animatorSet.addListener(new ltb(flaVar, arrayList2, objArr == true ? 1 : 0));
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
                cp5 cp5Var3 = (cp5) arrayList2.get(i5);
                arrayList5.add(cp5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(cp5Var3, (Property<cp5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(cp5Var3, (Property<cp5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(cp5Var3, (Property<cp5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                cp5 cp5Var4 = (cp5) arrayList3.get(i6);
                arrayList6.add(cp5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(cp5Var4, (Property<cp5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(cp5Var4, (Property<cp5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(cp5Var4, (Property<cp5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                flaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            flaVar.b = null;
            flaVar.c = false;
            mtbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            flaVar.addView((View) arrayList3.get(i8));
        }
        flaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.Q;
        boolean z2 = false;
        etb etbVar = this.y;
        if (z || this.b0 || getTranslationX() != 0.0f) {
            this.R = false;
            ValueAnimator valueAnimator = this.T;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.T = null;
            }
            etbVar.setTranslationY(c);
        } else if (!this.R || Math.abs(this.S - c) > 1.0f) {
            this.R = true;
            ValueAnimator valueAnimator2 = this.T;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.T = null;
            }
            float translationY = etbVar.getTranslationY();
            this.S = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.T = ofFloat;
            ofFloat.addUpdateListener(new yrb(this, (byte) 2));
            this.T.addListener(new wcb(this, (byte) 9));
            this.T.setInterpolator(new LinearInterpolator());
            this.T.setDuration(180L);
            this.T.start();
        }
        boolean z3 = this.J;
        qf8 qf8Var = this.I;
        if (!z3) {
            qf8Var.setVisibility(8);
            return;
        }
        qf8Var.setVisibility(0);
        float f = -qf8Var.getHeight();
        int i = 0;
        while (true) {
            oo9 oo9Var = this.f;
            if (i >= oo9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = oo9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.U != z2) {
            this.U = z2;
            ((yf0) qf8Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        qf8Var.setTranslationY(Math.max(an.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = ptb.W1;
        e38.f(this.d0.a).b(this, e38.V);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        etb etbVar = this.y;
        if (!etbVar.e.contains(view)) {
            return;
        }
        cp5 cp5Var = (cp5) view;
        if (!cp5Var.H) {
            cp5 cp5Var2 = etbVar.f;
            if (cp5Var2 != null) {
                cp5Var2.a();
                etbVar.f = null;
            }
            etbVar.f = cp5Var;
            cp5Var.b();
            return;
        }
        etbVar.f = null;
        fla flaVar = etbVar.d;
        mtb mtbVar = (mtb) flaVar.n;
        mtbVar.L = true;
        mtbVar.e.remove(cp5Var);
        cp5Var.setOnClickListener(null);
        flaVar.c();
        flaVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        flaVar.b = animatorSet;
        animatorSet.addListener(new ah8((Object) flaVar, (Object) cp5Var, (byte) 20));
        ArrayList arrayList = flaVar.h;
        arrayList.clear();
        arrayList.add(cp5Var);
        ArrayList arrayList2 = flaVar.d;
        arrayList2.clear();
        flaVar.e.clear();
        arrayList2.add(cp5Var);
        ArrayList arrayList3 = flaVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(cp5Var, (Property<cp5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(cp5Var, (Property<cp5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(cp5Var, (Property<cp5, Float>) View.ALPHA, 1.0f, 0.0f));
        flaVar.requestLayout();
        long uid = cp5Var.getUid();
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
        int i = ptb.W1;
        e38.f(this.d0.a).n(this, e38.V);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = ptb.W1;
        ptb ptbVar = this.d0;
        int i4 = ptbVar.e;
        if (i4 > 0) {
            this.a0 = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, an.m + (this.a == 0 ? 0 : an.M(56.0f)), 0, 0);
        boolean z = this.c0;
        boolean z2 = ptbVar.d;
        itb itbVar = this.r;
        oo9 oo9Var = this.f;
        if (z != z2) {
            float c = c();
            if (ptbVar.d && c + Math.min(an.M(150.0f), this.y.O) > oo9Var.getPaddingTop()) {
                zh6 zh6Var = new zh6(getContext(), 2, 0.7f);
                zh6Var.a = 1;
                zh6Var.p = -an.M(56.0f);
                this.h.v0(zh6Var);
            }
            int i5 = this.a;
            boolean z3 = ptbVar.d;
            View view = this.s;
            if (i5 == 0) {
                itbVar.setTranslationY(z3 ? this.a0 : 0.0f);
                view.setTranslationY(ptbVar.d ? this.a0 : 0.0f);
            } else {
                int i6 = this.a0;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = itbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    itbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                itbVar.d = ofFloat;
                ofFloat.addUpdateListener(new htb(itbVar, (byte) 1));
                itbVar.d.addListener(new wcb(itbVar, (byte) 10));
                itbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = itbVar.d;
                d93 d93Var = kb.w;
                valueAnimator2.setInterpolator(d93Var);
                itbVar.d.start();
                view.setTranslationY(ptbVar.d ? this.a0 : -r5);
                this.b0 = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(d93Var).withEndAction(new btb(this, b)).start();
            }
            this.c0 = ptbVar.d;
        }
        oo9Var.setPadding(0, 0, 0, itbVar.getMeasuredHeight());
    }
}
