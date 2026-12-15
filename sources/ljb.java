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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ljb extends FrameLayout implements View.OnClickListener, kv7 {
    public final sb5 E;
    public final l78 F;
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
    public final /* synthetic */ rjb a0;
    public final ro6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final ag9 f;
    public final lb6 h;
    public final hjb n;
    public final jjb r;
    public final View s;
    public final o61 w;
    public final o61 x;
    public final fjb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ljb(rjb rjbVar, Context context) {
        super(context);
        this.a0 = rjbVar;
        this.b = new ro6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = rjb.T1;
        sb5 sb5Var = new sb5(context, rjbVar.H0);
        this.E = sb5Var;
        fjb fjbVar = new fjb(this, context, rjbVar.H0, new cjb(this, (byte) 4));
        this.y = fjbVar;
        int i2 = vxb.b5;
        xyb.h(i2, rjbVar.H0, fjbVar);
        fjbVar.setOnSearchTextChange(new djb(this, (byte) 3));
        l78 l78Var = new l78(context, rjbVar.H0);
        this.F = l78Var;
        l78Var.h = new cjb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, bm.M(56.0f) + bm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, x2f.e(-1, -1, ov7.D1));
        ag9 ag9Var = new ag9(context, rjbVar.H0);
        this.f = ag9Var;
        ag9Var.setClipToPadding(false);
        ag9Var.setTranslateSelector(true);
        byte b = 2;
        hjb hjbVar = new hjb(this, context, rjbVar.H0, fjbVar, new pe8(rjbVar, b));
        this.n = hjbVar;
        ag9Var.setAdapter(hjbVar);
        hjbVar.h = ag9Var;
        lb6 lb6Var = new lb6();
        this.h = lb6Var;
        ag9Var.setLayoutManager(lb6Var);
        ag9Var.setOnScrollListener(new e72(this, b));
        ag9Var.setOnItemClickListener(new u0a(this, context, (byte) 9));
        frameLayout.addView(ag9Var, x2f.c(-1.0f, -1));
        gjb gjbVar = new gjb(this);
        gjbVar.n(350L);
        gjbVar.o(f73.h);
        gjbVar.C = false;
        gjbVar.m = false;
        ag9Var.setItemAnimator(gjbVar);
        frameLayout.addView(fjbVar, x2f.e(-1, -2, 55));
        frameLayout.addView(sb5Var, x2f.e(-1, 32, 55));
        addView(l78Var, x2f.e(-1, -2, 55));
        jjb jjbVar = new jjb(this, context);
        this.r = jjbVar;
        jjbVar.setClickable(true);
        jjbVar.setOrientation(1);
        jjbVar.setPadding(bm.M(10.0f) + rjbVar.s0, bm.M(10.0f), bm.M(10.0f) + rjbVar.s0, bm.M(10.0f));
        xyb.h(i2, rjbVar.H0, jjbVar);
        o61 o61Var = new o61(rjbVar.H0, context, true);
        this.w = o61Var;
        o61Var.setOnClickListener(new ejb(this, (byte) 1));
        o61Var.f();
        jjbVar.addView(o61Var, x2f.r(-1, 48, 87));
        o61 o61Var2 = new o61(rjbVar.H0, context, false);
        this.x = o61Var2;
        o61Var2.setOnClickListener(new ejb(this, b));
        o61Var2.f();
        jjbVar.addView(o61Var2, x2f.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        xyb.h(i2, rjbVar.H0, view);
        addView(view, x2f.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(jjbVar, x2f.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = bm.L3(klc.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || ms9.s(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = bm.L3(klc.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || ms9.s(" ", str, lowerCase2)) {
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
            if (lowerCase3.startsWith(str) || ms9.s(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = bm.L3(bf2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || ms9.s(" ", str, lowerCase4)) {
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
            int i = rjb.T1;
            arrayList.addAll(ij7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                ro6 ro6Var = this.b;
                if (i2 >= ro6Var.m()) {
                    break;
                }
                long j = ro6Var.j(i2);
                if (!((Boolean) ro6Var.n(i2)).booleanValue()) {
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
        rjb rjbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(rjbVar.j1);
            hashMap.putAll(rjbVar.k1);
        } else if (i == 5) {
            arrayList.addAll(rjbVar.z1);
        } else if (i == 1) {
            int i2 = rjb.T1;
            ArrayList C0 = rjbVar.C0();
            for (int i3 = 0; i3 < C0.size(); i3 = s9f.c(i3, 1, ((TLRPC.User) C0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(rjbVar.m1);
        } else if (i == 3) {
            arrayList.addAll(rjbVar.n1);
            hashMap.putAll(rjbVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        fjb fjbVar = this.y;
        fjbVar.setText("");
        fjbVar.setVisibility(i == 0 ? 8 : 0);
        fjbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        ag9 ag9Var = this.f;
        if (i4 != 0) {
            ag9Var.A0(0);
        }
        ag9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -o40.d(150.0f, Math.min(bm.M(150.0f), this.y.L), 0);
        while (true) {
            ag9 ag9Var = this.f;
            if (i >= ag9Var.getChildCount()) {
                return f;
            }
            View childAt = ag9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        de deVar;
        if (i != ov7.V || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (deVar = this.H) == null || this.I != chatFull.id) {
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
        rjb rjbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = rjb.T1;
                TLRPC.User X1 = ij7.s1(rjbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !klc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
            int i5 = rjb.T1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rjbVar.H0, context);
            alertDialog$Builder.a.U = fi6.M0(2131744095, null);
            zs8.z(null, 2131752564, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = rjb.T1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, rjbVar.H0, context2);
        alertDialog$Builder2.a.U = fi6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(fi6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new yt0((Object) this, j, (Object) arrayList, (byte) 10));
        zs8.z(null, 2131752564, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        rjb rjbVar = this.a0;
        o61 o61Var = this.x;
        int i2 = 0;
        o61 o61Var2 = this.w;
        if (i == 0) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            o61Var2.c(0, z);
            if (rjbVar.B1) {
                o61Var2.i(fi6.M0(2131744111, null), z, true);
            } else if (rjbVar.P1) {
                o61Var2.i(fi6.M0(2131744111, null), z, true);
            } else {
                int i3 = rjbVar.y1;
                if (i3 == 1) {
                    o61Var2.i(fi6.M0(rjbVar.A1 ? 2131744176 : 2131744115, null), z, true);
                } else {
                    o61Var2.i(fi6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            o61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            o61Var2.i(fi6.M0(2131744110, null), z, true);
            o61Var2.c(arrayList.size(), z);
            o61Var.setVisibility(8);
            return;
        }
        jjb jjbVar = this.r;
        if (i == 3) {
            int size = rjb.H0(arrayList, this.d).size();
            rjbVar.p1 = size;
            o61Var2.i(fi6.M0(2131744111, null), z, true);
            o61Var2.setShowZero(false);
            jjbVar.a(size <= 0, z);
            o61Var2.c(size, z);
            o61Var2.setEnabled(size > 0);
            o61Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            o61Var2.setShowZero(false);
            o61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                o61Var2.i(fi6.M0(2131744111, null), z, true);
                o61Var2.c(0, z);
            } else {
                o61Var2.i(fi6.M0(2131744116, null), z, true);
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
                int size2 = rjb.H0(rjbVar.j1, rjbVar.k1).size();
                rjbVar.l1 = size2;
                o61Var2.i(fi6.M0(2131744111, null), z, true);
                o61Var2.setShowZero(false);
                jjbVar.a(false, z);
                o61Var2.c(size2, z);
                o61Var2.setEnabled(true);
                o61Var.setVisibility(8);
                return;
            }
            return;
        }
        o61Var2.setShowZero(false);
        o61Var2.setEnabled(true);
        o61Var2.i(fi6.M0(2131744110, null), z, true);
        int i4 = rjb.T1;
        yfb O1 = ij7.s1(rjbVar.a).O1();
        if (!O1.O) {
            while (true) {
                ro6 ro6Var = this.b;
                if (i2 >= ro6Var.m()) {
                    break;
                }
                long j = ro6Var.j(i2);
                ((Boolean) ro6Var.n(i2)).getClass();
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
        rjb rjbVar = this.a0;
        ArrayList arrayList2 = rjbVar.z1;
        HashMap hashMap = rjbVar.o1;
        ArrayList arrayList3 = rjbVar.n1;
        ArrayList arrayList4 = rjbVar.m1;
        HashMap hashMap2 = rjbVar.k1;
        ArrayList arrayList5 = rjbVar.j1;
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
        if (this.a == 3 && (rjbVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    rjbVar.D1 = i2;
                }
            } else {
                this.S = rjbVar.D1;
                rjbVar.D1 = 3;
            }
        }
        HashSet H0 = rjb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            if (i3 >= arrayList.size()) {
                break;
            }
            bjb bjbVar = (bjb) arrayList.get(i3);
            if (bjbVar != null) {
                byte b = bjbVar.i;
                if (b > 0) {
                    bjbVar.k = rjbVar.D1 == b;
                    bjbVar.l = false;
                } else {
                    TLRPC.User user = bjbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        bjbVar.k = contains;
                        bjbVar.l = !contains && H0.contains(Long.valueOf(bjbVar.g.id));
                    } else {
                        TLRPC.Chat chat = bjbVar.h;
                        if (chat != null) {
                            bjbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            bjbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            ag9 ag9Var = this.f;
            if (i4 >= ag9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = ag9Var.getChildAt(i4);
            if ((childAt instanceof qjb) && (T = RecyclerView.T(childAt)) >= 0 && T < arrayList.size()) {
                bjb bjbVar2 = (bjb) arrayList.get(T);
                qjb qjbVar = (qjb) childAt;
                qjbVar.c(bjbVar2.k || bjbVar2.l, z);
                TLRPC.Chat chat2 = bjbVar2.h;
                if (chat2 != null) {
                    qjbVar.b(z, rjbVar.E0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (bjbVar2.l && !bjbVar2.k) {
                        r8 = 0.5f;
                    }
                    qjbVar.b(z, r8);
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
        hjb hjbVar;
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
        sb5 sb5Var = this.E;
        rjb rjbVar = this.a0;
        if (i3 != 0) {
            l78 l78Var = this.F;
            if (i3 == 1) {
                l78Var.e(fi6.M0(2131744130, null));
                l78Var.d(true);
                ((pe0) l78Var.e).c(false, 0.0f);
                arrayList4.add(bjb.d());
                arrayList4.add(bjb.c());
                arrayList4.size();
                arrayList4.add(bjb.e());
                arrayList4.add(bjb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                sb5Var.setText(fi6.M0(2131744131, null));
                i(z);
                this.G = true;
            } else if (i3 == 2) {
                l78Var.e(fi6.M0(2131744125, null));
                l78Var.d(true);
                ((pe0) l78Var.e).c(false, 0.0f);
                arrayList4.add(bjb.d());
                arrayList4.add(bjb.c());
                arrayList4.size();
                arrayList4.add(bjb.e());
                arrayList4.add(bjb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                sb5Var.setText(fi6.M0(2131744126, null));
                i(z);
                this.G = true;
            } else if (i3 == 3) {
                l78Var.e(fi6.M0(2131744123, null));
                l78Var.d(true);
                ((pe0) l78Var.e).c(false, 0.0f);
                arrayList4.add(bjb.d());
                arrayList4.add(bjb.c());
                arrayList4.size();
                arrayList4.add(bjb.e());
                arrayList4.add(bjb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                sb5Var.setText(fi6.M0(2131744124, null));
                i(z);
                this.G = true;
            } else if (i3 == 5) {
                l78Var.e(fi6.M0(2131744134, null));
                l78Var.d(rjbVar.E1);
                ((pe0) l78Var.e).c(false, 0.0f);
                arrayList4.add(bjb.d());
                arrayList4.add(bjb.c());
                arrayList4.size();
                arrayList4.add(bjb.e());
                arrayList4.add(bjb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                sb5Var.setText(fi6.M0(2131744135, null));
                i(z);
                this.G = true;
            } else if (i3 == 6) {
                l78Var.e(fi6.M0(2131744132, null));
                l78Var.d(true);
                ((pe0) l78Var.e).c(false, 0.0f);
                arrayList4.add(bjb.d());
                arrayList4.add(bjb.c());
                arrayList4.size();
                arrayList4.add(bjb.e());
                arrayList4.add(bjb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                sb5Var.setText(fi6.M0(2131744133, null));
                i(z);
                this.G = true;
            } else if (i3 == 4) {
                l78Var.e(fi6.M0(2131744127, null));
                l78Var.d(true);
                ((pe0) l78Var.e).c(false, 0.0f);
                arrayList4.add(bjb.d());
                arrayList4.add(bjb.c());
                arrayList4.size();
                arrayList4.add(bjb.e());
                arrayList4.add(bjb.f());
                M = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                sb5Var.setText(fi6.M0(2131744128, null));
                i(z);
                this.G = true;
                boolean isEmpty = TextUtils.isEmpty(this.J);
                if (this.a != 0) {
                    String lowerCase = bm.L3(this.J).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = rjb.T1;
                        arrayList = new ArrayList();
                        ij7 s1 = ij7.s1(rjbVar.a);
                        ArrayList arrayList5 = s1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (s1.x(dialog)) {
                                boolean D = ri3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User X12 = s1.X1(Long.valueOf(j));
                                    if (X12 != null && !X12.bot && X12.id != 777000 && !klc.D(X12)) {
                                        arrayList.add(X12);
                                    }
                                } else if (ri3.y(j) && (M02 = s1.M0(Long.valueOf(-dialog.id))) != null && !bf2.c0(M02)) {
                                    arrayList.add(M02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = rjbVar.O1 && (i4 == 3 || i4 == 6);
                        ij7 s12 = ij7.s1(rjbVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = s12.y;
                        ConcurrentHashMap concurrentHashMap = by2.r(rjbVar.a).g0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (rjbVar.Q1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                by2.r(rjbVar.a).A(0L, false);
                            }
                            rjbVar.Q1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (ri3.D(dialog2.id)) {
                                TLRPC.User X13 = s12.X1(Long.valueOf(dialog2.id));
                                if (X13 != null && !X13.bot && X13.id != 777000 && !klc.D(X13) && !X13.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(X13.id)) != null))) {
                                    hashMap.put(Long.valueOf(X13.id), Boolean.TRUE);
                                    arrayList6.add(X13);
                                }
                            } else if (z3 && ri3.y(dialog2.id) && (M0 = s12.M0(Long.valueOf(-dialog2.id))) != null && !bf2.V(M0)) {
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
                                if (!hashMap.containsKey(l) && (X1 = s12.X1(l)) != null && !X1.bot && X1.id != 777000 && !klc.D(X1)) {
                                    arrayList6.add(X1);
                                    hashMap.put(Long.valueOf(X1.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet H0 = rjb.H0(arrayList8, hashMap2);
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
                                bjb i13 = bjb.i(user, contains, !contains && H0.contains(Long.valueOf(user.id)));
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
                                    bjb bjbVar = new bjb(3, true);
                                    bjbVar.h = chat;
                                    bjbVar.k = containsKey;
                                    int i17 = this.a;
                                    bjbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(bjbVar);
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
                                bjb i19 = bjb.i(user2, contains2, !contains2 && H0.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += bm.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                bjb bjbVar2 = new bjb(3, true);
                                bjbVar2.h = chat2;
                                bjbVar2.k = containsKey2;
                                int i21 = this.a;
                                bjbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(bjbVar2);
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
                            arrayList4.add(new bjb(5, false));
                            f += bm.M(150.0f);
                        }
                        ag9 ag9Var = this.f;
                        float measuredHeight = (ag9Var != null ? ((ag9Var.getMeasuredHeight() - ag9Var.getPaddingTop()) - ag9Var.getPaddingBottom()) + (rjbVar.d ? this.U : 0) : ((bm.q.y - bm.M(56.0f)) - bm.n) - bm.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            bjb bjbVar3 = new bjb(-1, false);
                            bjbVar3.p = (int) measuredHeight;
                            arrayList4.add(bjbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                hjbVar = this.n;
                if (hjbVar != null) {
                    if (!z || rjbVar.D1 == 0) {
                        hjbVar.f();
                    } else {
                        hjbVar.E(arrayList3, arrayList4);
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
            hjbVar = this.n;
            if (hjbVar != null) {
            }
            this.e.invalidate();
        }
        this.G = false;
        sb5Var.setVisibility(8);
        int i22 = rjb.T1;
        int i23 = rjbVar.a;
        ArrayList arrayList10 = rjbVar.n1;
        ArrayList arrayList11 = rjbVar.j1;
        HashSet hashSet = rjbVar.q1;
        ArrayList arrayList12 = rjbVar.m1;
        ArrayList arrayList13 = ij7.s1(i23).O1().T;
        bjb bjbVar4 = new bjb(-1, false);
        bjbVar4.o = 24;
        arrayList4.add(bjbVar4);
        if (rjbVar.B1) {
            String M03 = fi6.M0(2131748507, null);
            bjb bjbVar5 = new bjb(11, false);
            bjbVar5.e = M03;
            arrayList4.add(bjbVar5);
            bjbVar4.o = bm.M(72.0f) + bjbVar4.o;
        } else if (rjbVar.v1 && (rjbVar.P1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M04 = rjbVar.P1 ? fi6.M0(2131744129, null) : fi6.M0(rjbVar.A1 ? 2131744177 : 2131744118, null);
            if (rjbVar.A1) {
                G = fi6.M0(2131744178, null);
            } else {
                int i24 = rjbVar.G1;
                G = i24 != Integer.MAX_VALUE ? fi6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : fi6.M0(2131744121, null);
            }
            bjb bjbVar6 = new bjb(4, false);
            bjbVar6.e = M04;
            bjbVar6.f = G;
            arrayList4.add(bjbVar6);
            bjbVar4.o = bm.M(72.0f) + bjbVar4.o;
        } else {
            String M05 = fi6.M0(rjbVar.A1 ? 2131744175 : 2131744075, null);
            bjb bjbVar7 = new bjb(8, false);
            bjbVar7.e = M05;
            arrayList4.add(bjbVar7);
            bjbVar4.o = bm.M(50.0f) + bjbVar4.o;
            TLRPC.InputPeer inputPeer = rjbVar.i1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                bjb i25 = bjb.i(wkc.h(rjbVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                bjbVar4.o = bm.M(62.0f) + bjbVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                bjb i26 = bjb.i(ij7.s1(rjbVar.a).X1(Long.valueOf(rjbVar.i1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                bjbVar4.o = bm.M(62.0f) + bjbVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M06 = ij7.s1(rjbVar.a).M0(Long.valueOf(rjbVar.i1.channel_id));
                    bjb bjbVar8 = new bjb(3, true);
                    bjbVar8.h = M06;
                    bjbVar8.k = false;
                    bjbVar8.n = true;
                    arrayList4.add(bjbVar8);
                    z5 = bf2.V(M06);
                    bjbVar4.o = bm.M(104.0f) + bjbVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M07 = ij7.s1(rjbVar.a).M0(Long.valueOf(rjbVar.i1.chat_id));
                    bjb bjbVar9 = new bjb(3, true);
                    bjbVar9.h = M07;
                    bjbVar9.k = false;
                    bjbVar9.n = true;
                    arrayList4.add(bjbVar9);
                    bjbVar4.o = bm.M(104.0f) + bjbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                bjb g = bjb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                bjbVar4.o = bm.M(12.0f) + bjbVar4.o;
                if (z4) {
                    String M08 = fi6.M0(rjbVar.A1 ? 2131744174 : 2131744070, null);
                    bjb bjbVar10 = new bjb(8, false);
                    bjbVar10.e = M08;
                    arrayList4.add(bjbVar10);
                    bjbVar4.o = bm.M(40.0f) + bjbVar4.o;
                }
                if (z4 || rjbVar.B1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    bjb h = bjb.h(4, rjbVar.l1, rjbVar.D1 == 4);
                    arrayList4.add(h);
                    bjbVar4.o = bm.M(56.0f) + bjbVar4.o;
                    if (rjbVar.l1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = rjbVar.k1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = ij7.s1(rjbVar.a).X1((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = ij7.s1(rjbVar.a).X1((Long) arrayList11.get(0));
                        }
                    }
                    bjb h2 = bjb.h(2, arrayList12.size(), rjbVar.D1 == 2);
                    arrayList4.add(h2);
                    bjbVar4.o = bm.M(56.0f) + bjbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = ij7.s1(rjbVar.a).X1((Long) arrayList12.get(0));
                    }
                    ArrayList C0 = rjbVar.C0();
                    bjb h3 = bjb.h(1, C0.size(), rjbVar.D1 == 1);
                    arrayList4.add(h3);
                    bjbVar4.o = bm.M(56.0f) + bjbVar4.o;
                    if (C0.size() == 1 && (C0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) C0.get(0);
                    }
                    bjb h4 = bjb.h(3, rjbVar.p1, rjbVar.D1 == 3);
                    arrayList4.add(h4);
                    bjbVar4.o = bm.M(56.0f) + bjbVar4.o;
                    if (rjbVar.p1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = rjbVar.o1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = ij7.s1(rjbVar.a).X1((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = ij7.s1(rjbVar.a).X1((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = ij7.s1(rjbVar.a).O1().N;
                    boolean z12 = rjbVar.A1;
                    arrayList4.add(bjb.g(bm.Q2(i27 <= 0 ? fi6.M0(z12 ? 2131744185 : 2131744276, null) : fi6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), vxb.Rc, 0, new cjb(this, (byte) 3), rjbVar.H0)));
                    bjbVar4.o = bm.M(80.0f) + bjbVar4.o;
                }
                if (!rjbVar.P1) {
                    if (rjbVar.A1 && !rjbVar.B1) {
                        if (rjbVar.w1) {
                            arrayList4.add(bjb.b(fi6.M0(2131748515, null), "", 5));
                            bjbVar4.o = bm.M(50.0f) + bjbVar4.o;
                            arrayList4.add(bjb.b(fi6.M0(2131748521, null), "", 6));
                            bjbVar4.o = bm.M(50.0f) + bjbVar4.o;
                            arrayList4.add(bjb.g(null));
                            bjbVar4.o = bm.M(12.0f) + bjbVar4.o;
                        } else {
                            arrayList4.add(bjb.b(fi6.M0(2131748520, null), "", 5));
                            bjbVar4.o = bm.M(50.0f) + bjbVar4.o;
                            arrayList4.add(bjb.g(fi6.M0(2131748519, null)));
                            bjbVar4.o = bm.M(30.0f) + bjbVar4.o;
                        }
                    }
                    if (rjbVar.A1) {
                        String M09 = fi6.M0(2131744187, null);
                        boolean z13 = rjbVar.r1;
                        bjb bjbVar11 = new bjb(7, false);
                        bjbVar11.c = (byte) 2;
                        bjbVar11.e = M09;
                        bjbVar11.k = z13;
                        arrayList4.add(bjbVar11);
                        bjbVar4.o = bm.M(50.0f) + bjbVar4.o;
                    }
                    if (!rjbVar.B1) {
                        String M010 = fi6.M0(2131744289, null);
                        boolean z14 = rjbVar.s1;
                        bjb bjbVar12 = new bjb(7, false);
                        bjbVar12.c = (byte) 0;
                        bjbVar12.e = M010;
                        bjbVar12.k = z14;
                        arrayList4.add(bjbVar12);
                        bjbVar4.o = bm.M(50.0f) + bjbVar4.o;
                    }
                    if (!rjbVar.A1 && !rjbVar.B1) {
                        String M011 = fi6.M0(z4 ? 2131744215 : z5 ? 2131744214 : 2131744209, null);
                        boolean z15 = rjbVar.t1;
                        bjb bjbVar13 = new bjb(7, false);
                        bjbVar13.c = (byte) 1;
                        bjbVar13.e = M011;
                        bjbVar13.k = z15;
                        arrayList4.add(bjbVar13);
                        bjbVar4.o = bm.M(50.0f) + bjbVar4.o;
                    }
                }
                z6 = rjbVar.A1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || rjbVar.B1) {
                    arrayList4.add(bjb.g(null));
                    bjbVar4.o = bm.M(12.0f) + bjbVar4.o;
                } else if (!rjbVar.P1 && rjbVar.u1 && rjbVar.S1 != null) {
                    if (z6) {
                        G3 = fi6.M0(z4 ? 2131744180 : z5 ? 2131744182 : 2131744181, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = rjbVar.G1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = fi6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(bjb.g(G3));
                    bjbVar4.o = bm.M(f2) + bjbVar4.o;
                }
                if (rjbVar.t1 || rjbVar.A1 || rjbVar.B1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = rjbVar.i1;
                    long m = inputPeer2 != null ? ri3.m(inputPeer2) : wkc.h(rjbVar.a).e();
                    ij7.s1(rjbVar.a).O1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(fi6.M0(2131744346, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                sfb b = ij7.s1(rjbVar.a).O1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(fi6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(bjb.b(fi6.M0(2131744368, null), sb, 1));
                    bjbVar4.o = bm.M(50.0f) + bjbVar4.o;
                }
                if (!rjbVar.P1 && ((!rjbVar.u1 || rjbVar.S1 == null) && !(z8 = rjbVar.A1) && !rjbVar.B1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = rjbVar.G1;
                        G2 = fi6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = fi6.M0(z4 ? 2131744180 : z7 ? 2131744182 : 2131744181, null);
                    }
                    arrayList4.add(bjb.g(G2));
                    bjbVar4.o = bm.M(f2) + bjbVar4.o;
                }
                if (rjbVar.t1 && rjbVar.u1 && rjbVar.S1 != null) {
                    String M012 = fi6.M0(2131744233, null);
                    BitmapDrawable bitmapDrawable = rjbVar.R1;
                    bjb bjbVar14 = new bjb(9, false);
                    bjbVar14.e = M012;
                    bjbVar14.d = bitmapDrawable;
                    bjbVar14.q = (byte) 0;
                    arrayList4.add(bjbVar14);
                    bjbVar4.o = bm.M(50.0f) + bjbVar4.o;
                    arrayList4.add(bjb.g(fi6.M0(2131744232, null)));
                    bjbVar4.o = bm.M(72.0f) + bjbVar4.o;
                }
                if (rjbVar.B1) {
                    arrayList4.add(bjb.b(fi6.M0(2131748515, null), "", 5));
                    bjbVar4.o = bm.M(50.0f) + bjbVar4.o;
                    arrayList4.add(bjb.g(null));
                    bjbVar4.o = bm.M(52.0f) + bjbVar4.o;
                }
                if (rjbVar.A1 && rjbVar.r1) {
                    String M013 = fi6.M0(2131748524, null);
                    bjb bjbVar15 = new bjb(8, false);
                    bjbVar15.e = M013;
                    arrayList4.add(bjbVar15);
                    bjbVar4.o = bm.M(40.0f) + bjbVar4.o;
                    bjb bjbVar16 = new bjb(10, false);
                    bjbVar16.q = (byte) 8;
                    arrayList4.add(bjbVar16);
                    bjbVar4.o = bm.M(75.0f) + bjbVar4.o;
                    arrayList4.add(bjb.g(fi6.M0(2131748522, null)));
                    bjbVar4.o = bm.M(50.0f) + bjbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            bjb g2 = bjb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            bjbVar4.o = bm.M(12.0f) + bjbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!rjbVar.P1) {
            }
            z6 = rjbVar.A1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(bjb.g(null));
            bjbVar4.o = bm.M(12.0f) + bjbVar4.o;
            if (rjbVar.t1) {
            }
            z7 = z5;
            if (!rjbVar.P1) {
                if (z8) {
                }
                arrayList4.add(bjb.g(G2));
                bjbVar4.o = bm.M(f2) + bjbVar4.o;
            }
            if (rjbVar.t1) {
                String M0122 = fi6.M0(2131744233, null);
                BitmapDrawable bitmapDrawable2 = rjbVar.R1;
                bjb bjbVar142 = new bjb(9, false);
                bjbVar142.e = M0122;
                bjbVar142.d = bitmapDrawable2;
                bjbVar142.q = (byte) 0;
                arrayList4.add(bjbVar142);
                bjbVar4.o = bm.M(50.0f) + bjbVar4.o;
                arrayList4.add(bjb.g(fi6.M0(2131744232, null)));
                bjbVar4.o = bm.M(72.0f) + bjbVar4.o;
            }
            if (rjbVar.B1) {
            }
            if (rjbVar.A1) {
                String M0132 = fi6.M0(2131748524, null);
                bjb bjbVar152 = new bjb(8, false);
                bjbVar152.e = M0132;
                arrayList4.add(bjbVar152);
                bjbVar4.o = bm.M(40.0f) + bjbVar4.o;
                bjb bjbVar162 = new bjb(10, false);
                bjbVar162.q = (byte) 8;
                arrayList4.add(bjbVar162);
                bjbVar4.o = bm.M(75.0f) + bjbVar4.o;
                arrayList4.add(bjb.g(fi6.M0(2131748522, null)));
                bjbVar4.o = bm.M(50.0f) + bjbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!rjbVar.P1) {
        }
        z6 = rjbVar.A1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(bjb.g(null));
        bjbVar4.o = bm.M(12.0f) + bjbVar4.o;
        if (rjbVar.t1) {
        }
        z7 = z5;
        if (!rjbVar.P1) {
        }
        if (rjbVar.t1) {
        }
        if (rjbVar.B1) {
        }
        if (rjbVar.A1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.J);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        hjbVar = this.n;
        if (hjbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        sb5 sb5Var = this.E;
        if (sb5Var == null) {
            return;
        }
        byte b = 0;
        if (rjb.H0(this.c, this.d).size() > 0) {
            sb5Var.a(fi6.M0(2131743188, null), new ejb(this, b));
            return;
        }
        if (z) {
            sb5Var.setRightText(null);
            return;
        }
        mj mjVar = sb5Var.b;
        mjVar.c(null, false, true);
        mjVar.setOnClickListener(null);
        mjVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        fjb fjbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet H0 = rjb.H0(this.c, this.d);
        int i = this.a;
        rjb rjbVar = this.a0;
        if (i == 3) {
            rjbVar.p1 = H0.size();
        } else if (i == 4) {
            rjbVar.l1 = H0.size();
        }
        ij7 s1 = ij7.s1(rjbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            fjbVar = this.y;
            ArrayList arrayList4 = fjbVar.e;
            arrayList = fjbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            gj5 gj5Var = (gj5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(gj5Var.getUid()))) {
                arrayList2.add(gj5Var);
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
                        gj5 gj5Var2 = new gj5(getContext(), X1, null, true, rjbVar.H0);
                        gj5Var2.setOnClickListener(this);
                        arrayList3.add(gj5Var2);
                    }
                } else if (((gj5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        vba vbaVar = fjbVar.d;
        ArrayList arrayList5 = vbaVar.e;
        ArrayList arrayList6 = vbaVar.d;
        ArrayList arrayList7 = vbaVar.f;
        ojb ojbVar = (ojb) vbaVar.n;
        ojbVar.I = true;
        ArrayList arrayList8 = ojbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = vbaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((gj5) arrayList2.get(i4)).setOnClickListener(null);
        }
        vbaVar.c();
        if (z) {
            vbaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            vbaVar.b = animatorSet;
            animatorSet.addListener(new njb(vbaVar, arrayList2, objArr == true ? 1 : 0));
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
                gj5 gj5Var3 = (gj5) arrayList2.get(i5);
                arrayList5.add(gj5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(gj5Var3, (Property<gj5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(gj5Var3, (Property<gj5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(gj5Var3, (Property<gj5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                gj5 gj5Var4 = (gj5) arrayList3.get(i6);
                arrayList6.add(gj5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(gj5Var4, (Property<gj5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(gj5Var4, (Property<gj5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(gj5Var4, (Property<gj5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                vbaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            vbaVar.b = null;
            vbaVar.c = false;
            ojbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            vbaVar.addView((View) arrayList3.get(i8));
        }
        vbaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        fjb fjbVar = this.y;
        if (z || this.V || getTranslationX() != 0.0f) {
            this.O = false;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            fjbVar.setTranslationY(c);
        } else if (!this.O || Math.abs(this.P - c) > 1.0f) {
            this.O = true;
            ValueAnimator valueAnimator2 = this.Q;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.Q = null;
            }
            float translationY = fjbVar.getTranslationY();
            this.P = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new aaa(this, (byte) 29));
            this.Q.addListener(new ecb(this, (byte) 6));
            this.Q.setInterpolator(new LinearInterpolator());
            this.Q.setDuration(180L);
            this.Q.start();
        }
        boolean z3 = this.G;
        l78 l78Var = this.F;
        if (!z3) {
            l78Var.setVisibility(8);
            return;
        }
        l78Var.setVisibility(0);
        float f = -l78Var.getHeight();
        int i = 0;
        while (true) {
            ag9 ag9Var = this.f;
            if (i >= ag9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = ag9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.R != z2) {
            this.R = z2;
            ((pe0) l78Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        l78Var.setTranslationY(Math.max(bm.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = rjb.T1;
        ov7.f(this.a0.a).b(this, ov7.V);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        fjb fjbVar = this.y;
        if (!fjbVar.e.contains(view)) {
            return;
        }
        gj5 gj5Var = (gj5) view;
        if (!gj5Var.E) {
            gj5 gj5Var2 = fjbVar.f;
            if (gj5Var2 != null) {
                gj5Var2.a();
                fjbVar.f = null;
            }
            fjbVar.f = gj5Var;
            gj5Var.b();
            return;
        }
        fjbVar.f = null;
        vba vbaVar = fjbVar.d;
        ojb ojbVar = (ojb) vbaVar.n;
        ojbVar.I = true;
        ojbVar.e.remove(gj5Var);
        gj5Var.setOnClickListener(null);
        vbaVar.c();
        vbaVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        vbaVar.b = animatorSet;
        animatorSet.addListener(new w88((Object) vbaVar, (Object) gj5Var, (byte) 20));
        ArrayList arrayList = vbaVar.h;
        arrayList.clear();
        arrayList.add(gj5Var);
        ArrayList arrayList2 = vbaVar.d;
        arrayList2.clear();
        vbaVar.e.clear();
        arrayList2.add(gj5Var);
        ArrayList arrayList3 = vbaVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(gj5Var, (Property<gj5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(gj5Var, (Property<gj5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(gj5Var, (Property<gj5, Float>) View.ALPHA, 1.0f, 0.0f));
        vbaVar.requestLayout();
        long uid = gj5Var.getUid();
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
        int i = rjb.T1;
        ov7.f(this.a0.a).n(this, ov7.V);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = rjb.T1;
        rjb rjbVar = this.a0;
        int i4 = rjbVar.e;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, bm.m + (this.a == 0 ? 0 : bm.M(56.0f)), 0, 0);
        boolean z = this.W;
        boolean z2 = rjbVar.d;
        jjb jjbVar = this.r;
        ag9 ag9Var = this.f;
        if (z != z2) {
            float c = c();
            if (rjbVar.d && c + Math.min(bm.M(150.0f), this.y.L) > ag9Var.getPaddingTop()) {
                nb6 nb6Var = new nb6(getContext(), 2, 0.7f);
                nb6Var.a = 1;
                nb6Var.p = -bm.M(56.0f);
                this.h.v0(nb6Var);
            }
            int i5 = this.a;
            boolean z3 = rjbVar.d;
            View view = this.s;
            if (i5 == 0) {
                jjbVar.setTranslationY(z3 ? this.U : 0.0f);
                view.setTranslationY(rjbVar.d ? this.U : 0.0f);
            } else {
                int i6 = this.U;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = jjbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    jjbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                jjbVar.d = ofFloat;
                ofFloat.addUpdateListener(new ijb(jjbVar, (byte) 1));
                jjbVar.d.addListener(new ecb(jjbVar, (byte) 7));
                jjbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = jjbVar.d;
                f73 f73Var = kb.w;
                valueAnimator2.setInterpolator(f73Var);
                jjbVar.d.start();
                view.setTranslationY(rjbVar.d ? this.U : -r5);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(f73Var).withEndAction(new cjb(this, b)).start();
            }
            this.W = rjbVar.d;
        }
        ag9Var.setPadding(0, 0, 0, jjbVar.getMeasuredHeight());
    }
}
