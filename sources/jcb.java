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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class jcb extends FrameLayout implements View.OnClickListener, ap7 {
    public final m65 E;
    public final z08 F;
    public boolean G;
    public hd H;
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
    public final /* synthetic */ ocb a0;
    public final ej6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final l99 f;
    public final a66 h;
    public final fcb n;
    public final hcb r;
    public final View s;
    public final d51 w;
    public final d51 x;
    public final dcb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jcb(ocb ocbVar, Context context) {
        super(context);
        this.a0 = ocbVar;
        this.b = new ej6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = ocb.X1;
        m65 m65Var = new m65(context, ocbVar.J0);
        this.E = m65Var;
        dcb dcbVar = new dcb(this, context, ocbVar.J0, new acb(this, (byte) 4));
        this.y = dcbVar;
        int i2 = pqb.h5;
        nrb.h(i2, ocbVar.J0, dcbVar);
        dcbVar.setOnSearchTextChange(new bcb(this, (byte) 3));
        z08 z08Var = new z08(context, ocbVar.J0);
        this.F = z08Var;
        z08Var.h = new acb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, gl.M(56.0f) + gl.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, que.e(-1, -1, ep7.D1));
        l99 l99Var = new l99(context, ocbVar.J0);
        this.f = l99Var;
        l99Var.setClipToPadding(false);
        l99Var.setTranslateSelector(true);
        byte b = 2;
        fcb fcbVar = new fcb(this, context, ocbVar.J0, dcbVar, new z78(ocbVar, b));
        this.n = fcbVar;
        l99Var.setAdapter(fcbVar);
        fcbVar.h = l99Var;
        a66 a66Var = new a66();
        this.h = a66Var;
        l99Var.setLayoutManager(a66Var);
        l99Var.setOnScrollListener(new t52(this, b));
        l99Var.setOnItemClickListener(new kz9(this, context, (byte) 7));
        frameLayout.addView(l99Var, que.c(-1.0f, -1));
        ecb ecbVar = new ecb(this);
        ecbVar.n(350L);
        ecbVar.o(t43.h);
        ecbVar.C = false;
        ecbVar.m = false;
        l99Var.setItemAnimator(ecbVar);
        frameLayout.addView(dcbVar, que.e(-1, -2, 55));
        frameLayout.addView(m65Var, que.e(-1, 32, 55));
        addView(z08Var, que.e(-1, -2, 55));
        hcb hcbVar = new hcb(this, context);
        this.r = hcbVar;
        hcbVar.setClickable(true);
        hcbVar.setOrientation(1);
        hcbVar.setPadding(gl.M(10.0f) + ocbVar.u0, gl.M(10.0f), gl.M(10.0f) + ocbVar.u0, gl.M(10.0f));
        nrb.h(i2, ocbVar.J0, hcbVar);
        d51 d51Var = new d51(ocbVar.J0, context, true);
        this.w = d51Var;
        d51Var.setOnClickListener(new ccb(this, (byte) 1));
        d51Var.f();
        hcbVar.addView(d51Var, que.r(-1, 48, 87));
        d51 d51Var2 = new d51(ocbVar.J0, context, false);
        this.x = d51Var2;
        d51Var2.setOnClickListener(new ccb(this, b));
        d51Var2.f();
        hcbVar.addView(d51Var2, que.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        nrb.h(i2, ocbVar.J0, view);
        addView(view, que.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(hcbVar, que.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = gl.J3(cec.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || ck9.t(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = gl.J3(cec.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || ck9.t(" ", str, lowerCase2)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList = user.usernames;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.TL_username tL_username = arrayList.get(i);
                    if (tL_username.active && gl.J3(tL_username.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String lowerCase3 = gl.J3(chat.title).toLowerCase();
            if (lowerCase3.startsWith(str) || ck9.t(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = gl.J3(fd2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || ck9.t(" ", str, lowerCase4)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
            if (arrayList2 != null) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                    if (tL_username2.active && gl.J3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = ocb.X1;
            arrayList.addAll(ce7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                ej6 ej6Var = this.b;
                if (i2 >= ej6Var.m()) {
                    break;
                }
                long j = ej6Var.j(i2);
                if (!((Boolean) ej6Var.n(i2)).booleanValue()) {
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
        ocb ocbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(ocbVar.n1);
            hashMap.putAll(ocbVar.o1);
        } else if (i == 5) {
            arrayList.addAll(ocbVar.D1);
        } else if (i == 1) {
            int i2 = ocb.X1;
            ArrayList I0 = ocbVar.I0();
            for (int i3 = 0; i3 < I0.size(); i3 = a2f.c(i3, 1, ((TLRPC.User) I0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(ocbVar.q1);
        } else if (i == 3) {
            arrayList.addAll(ocbVar.r1);
            hashMap.putAll(ocbVar.s1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        dcb dcbVar = this.y;
        dcbVar.setText("");
        dcbVar.setVisibility(i == 0 ? 8 : 0);
        dcbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        l99 l99Var = this.f;
        if (i4 != 0) {
            l99Var.y0(0);
        }
        l99Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -b00.d(150.0f, Math.min(gl.M(150.0f), this.y.L), 0);
        while (true) {
            l99 l99Var = this.f;
            if (i >= l99Var.getChildCount()) {
                return f;
            }
            View childAt = l99Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        hd hdVar;
        if (i != ep7.T || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (hdVar = this.H) == null || this.I != chatFull.id) {
            return;
        }
        hdVar.b(350L);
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
        ocb ocbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = ocb.X1;
                TLRPC.User X1 = ce7.s1(ocbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !cec.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
            int i5 = ocb.X1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ocbVar.J0, context);
            alertDialog$Builder.a.U = sc6.M0(2131744184, null);
            km8.y(null, 2131752562, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = ocb.X1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ocbVar.J0, context2);
        alertDialog$Builder2.a.U = sc6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(sc6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new ps0((Object) this, j, (Object) arrayList, (byte) 10));
        km8.y(null, 2131752562, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        ocb ocbVar = this.a0;
        d51 d51Var = this.x;
        int i2 = 0;
        d51 d51Var2 = this.w;
        if (i == 0) {
            d51Var2.setShowZero(false);
            d51Var2.setEnabled(true);
            d51Var2.c(0, z);
            if (ocbVar.F1) {
                d51Var2.i(sc6.M0(2131744200, null), z, true);
            } else if (ocbVar.T1) {
                d51Var2.i(sc6.M0(2131744200, null), z, true);
            } else {
                int i3 = ocbVar.C1;
                if (i3 == 1) {
                    d51Var2.i(sc6.M0(ocbVar.E1 ? 2131744265 : 2131744204, null), z, true);
                } else {
                    d51Var2.i(sc6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            d51Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            d51Var2.setShowZero(false);
            d51Var2.setEnabled(true);
            d51Var2.i(sc6.M0(2131744199, null), z, true);
            d51Var2.c(arrayList.size(), z);
            d51Var.setVisibility(8);
            return;
        }
        hcb hcbVar = this.r;
        if (i == 3) {
            int size = ocb.N0(arrayList, this.d).size();
            ocbVar.t1 = size;
            d51Var2.i(sc6.M0(2131744200, null), z, true);
            d51Var2.setShowZero(false);
            hcbVar.a(size <= 0, z);
            d51Var2.c(size, z);
            d51Var2.setEnabled(size > 0);
            d51Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            d51Var2.setShowZero(false);
            d51Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                d51Var2.i(sc6.M0(2131744200, null), z, true);
                d51Var2.c(0, z);
            } else {
                d51Var2.i(sc6.M0(2131744205, null), z, true);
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
                int size2 = ocb.N0(ocbVar.n1, ocbVar.o1).size();
                ocbVar.p1 = size2;
                d51Var2.i(sc6.M0(2131744200, null), z, true);
                d51Var2.setShowZero(false);
                hcbVar.a(false, z);
                d51Var2.c(size2, z);
                d51Var2.setEnabled(true);
                d51Var.setVisibility(8);
                return;
            }
            return;
        }
        d51Var2.setShowZero(false);
        d51Var2.setEnabled(true);
        d51Var2.i(sc6.M0(2131744199, null), z, true);
        int i4 = ocb.X1;
        s8b O1 = ce7.s1(ocbVar.a).O1();
        if (!O1.O) {
            while (true) {
                ej6 ej6Var = this.b;
                if (i2 >= ej6Var.m()) {
                    break;
                }
                long j = ej6Var.j(i2);
                ((Boolean) ej6Var.n(i2)).getClass();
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
        ocb ocbVar = this.a0;
        ArrayList arrayList2 = ocbVar.D1;
        HashMap hashMap = ocbVar.s1;
        ArrayList arrayList3 = ocbVar.r1;
        ArrayList arrayList4 = ocbVar.q1;
        HashMap hashMap2 = ocbVar.o1;
        ArrayList arrayList5 = ocbVar.n1;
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
        if (this.a == 3 && (ocbVar.H1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    ocbVar.H1 = i2;
                }
            } else {
                this.S = ocbVar.H1;
                ocbVar.H1 = 3;
            }
        }
        HashSet N0 = ocb.N0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            if (i3 >= arrayList.size()) {
                break;
            }
            zbb zbbVar = (zbb) arrayList.get(i3);
            if (zbbVar != null) {
                byte b = zbbVar.i;
                if (b > 0) {
                    zbbVar.k = ocbVar.H1 == b;
                    zbbVar.l = false;
                } else {
                    TLRPC.User user = zbbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        zbbVar.k = contains;
                        zbbVar.l = !contains && N0.contains(Long.valueOf(zbbVar.g.id));
                    } else {
                        TLRPC.Chat chat = zbbVar.h;
                        if (chat != null) {
                            zbbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            zbbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            l99 l99Var = this.f;
            if (i4 >= l99Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = l99Var.getChildAt(i4);
            if ((childAt instanceof ncb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                zbb zbbVar2 = (zbb) arrayList.get(S);
                ncb ncbVar = (ncb) childAt;
                ncbVar.c(zbbVar2.k || zbbVar2.l, z);
                TLRPC.Chat chat2 = zbbVar2.h;
                if (chat2 != null) {
                    ncbVar.b(z, ocbVar.K0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (zbbVar2.l && !zbbVar2.k) {
                        r8 = 0.5f;
                    }
                    ncbVar.b(z, r8);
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
        fcb fcbVar;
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
        m65 m65Var = this.E;
        ocb ocbVar = this.a0;
        if (i3 != 0) {
            z08 z08Var = this.F;
            if (i3 == 1) {
                z08Var.e(sc6.M0(2131744219, null));
                z08Var.d(true);
                ((gd0) z08Var.e).c(false, 0.0f);
                arrayList4.add(zbb.d());
                arrayList4.add(zbb.c());
                arrayList4.size();
                arrayList4.add(zbb.e());
                arrayList4.add(zbb.f());
                M2 = gl.M(56.0f) + 0.0f + gl.M(150.0f) + gl.M(32.0f);
                m65Var.setText(sc6.M0(2131744220, null));
                i(z);
                this.G = true;
            } else if (i3 == 2) {
                z08Var.e(sc6.M0(2131744214, null));
                z08Var.d(true);
                ((gd0) z08Var.e).c(false, 0.0f);
                arrayList4.add(zbb.d());
                arrayList4.add(zbb.c());
                arrayList4.size();
                arrayList4.add(zbb.e());
                arrayList4.add(zbb.f());
                M2 = gl.M(56.0f) + 0.0f + gl.M(150.0f) + gl.M(32.0f);
                m65Var.setText(sc6.M0(2131744215, null));
                i(z);
                this.G = true;
            } else if (i3 == 3) {
                z08Var.e(sc6.M0(2131744212, null));
                z08Var.d(true);
                ((gd0) z08Var.e).c(false, 0.0f);
                arrayList4.add(zbb.d());
                arrayList4.add(zbb.c());
                arrayList4.size();
                arrayList4.add(zbb.e());
                arrayList4.add(zbb.f());
                M2 = gl.M(56.0f) + 0.0f + gl.M(150.0f) + gl.M(32.0f);
                m65Var.setText(sc6.M0(2131744213, null));
                i(z);
                this.G = true;
            } else if (i3 == 5) {
                z08Var.e(sc6.M0(2131744223, null));
                z08Var.d(ocbVar.I1);
                ((gd0) z08Var.e).c(false, 0.0f);
                arrayList4.add(zbb.d());
                arrayList4.add(zbb.c());
                arrayList4.size();
                arrayList4.add(zbb.e());
                arrayList4.add(zbb.f());
                M2 = gl.M(56.0f) + 0.0f + gl.M(150.0f) + gl.M(32.0f);
                m65Var.setText(sc6.M0(2131744224, null));
                i(z);
                this.G = true;
            } else if (i3 == 6) {
                z08Var.e(sc6.M0(2131744221, null));
                z08Var.d(true);
                ((gd0) z08Var.e).c(false, 0.0f);
                arrayList4.add(zbb.d());
                arrayList4.add(zbb.c());
                arrayList4.size();
                arrayList4.add(zbb.e());
                arrayList4.add(zbb.f());
                M2 = gl.M(56.0f) + 0.0f + gl.M(150.0f) + gl.M(32.0f);
                m65Var.setText(sc6.M0(2131744222, null));
                i(z);
                this.G = true;
            } else if (i3 == 4) {
                z08Var.e(sc6.M0(2131744216, null));
                z08Var.d(true);
                ((gd0) z08Var.e).c(false, 0.0f);
                arrayList4.add(zbb.d());
                arrayList4.add(zbb.c());
                arrayList4.size();
                arrayList4.add(zbb.e());
                arrayList4.add(zbb.f());
                M = gl.M(56.0f) + 0.0f + gl.M(150.0f) + gl.M(32.0f);
                m65Var.setText(sc6.M0(2131744217, null));
                i(z);
                this.G = true;
                boolean isEmpty = TextUtils.isEmpty(this.J);
                if (this.a != 0) {
                    String lowerCase = gl.J3(this.J).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = ocb.X1;
                        arrayList = new ArrayList();
                        ce7 s1 = ce7.s1(ocbVar.a);
                        ArrayList arrayList5 = s1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (s1.x(dialog)) {
                                boolean D = fg3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User X12 = s1.X1(Long.valueOf(j));
                                    if (X12 != null && !X12.bot && X12.id != 777000 && !cec.D(X12)) {
                                        arrayList.add(X12);
                                    }
                                } else if (fg3.y(j) && (M02 = s1.M0(Long.valueOf(-dialog.id))) != null && !fd2.c0(M02)) {
                                    arrayList.add(M02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = ocbVar.S1 && (i4 == 3 || i4 == 6);
                        ce7 s12 = ce7.s1(ocbVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = s12.y;
                        ConcurrentHashMap concurrentHashMap = uv2.r(ocbVar.a).g0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (ocbVar.U1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                uv2.r(ocbVar.a).A(0L, false);
                            }
                            ocbVar.U1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (fg3.D(dialog2.id)) {
                                TLRPC.User X13 = s12.X1(Long.valueOf(dialog2.id));
                                if (X13 != null && !X13.bot && X13.id != 777000 && !cec.D(X13) && !X13.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(X13.id)) != null))) {
                                    hashMap.put(Long.valueOf(X13.id), Boolean.TRUE);
                                    arrayList6.add(X13);
                                }
                            } else if (z3 && fg3.y(dialog2.id) && (M0 = s12.M0(Long.valueOf(-dialog2.id))) != null && !fd2.V(M0)) {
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
                                if (!hashMap.containsKey(l) && (X1 = s12.X1(l)) != null && !X1.bot && X1.id != 777000 && !cec.D(X1)) {
                                    arrayList6.add(X1);
                                    hashMap.put(Long.valueOf(X1.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet N0 = ocb.N0(arrayList8, hashMap2);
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
                                zbb i13 = zbb.i(user, contains, !contains && N0.contains(Long.valueOf(user.id)));
                                int i14 = this.a;
                                i13.m = i14 == 2 || i14 == 4;
                                arrayList4.add(i13);
                                f += gl.M(56.0f);
                                i10 = i12 + 1;
                                i2 = i11;
                            } else {
                                int i15 = i9;
                                int i16 = i10;
                                if (tLObject2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                                    boolean containsKey = hashMap2.containsKey(Long.valueOf(chat.id));
                                    i2 = i15;
                                    zbb zbbVar = new zbb(3, true);
                                    zbbVar.h = chat;
                                    zbbVar.k = containsKey;
                                    int i17 = this.a;
                                    zbbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(zbbVar);
                                    f += gl.M(56.0f);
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
                                zbb i19 = zbb.i(user2, contains2, !contains2 && N0.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += gl.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                zbb zbbVar2 = new zbb(3, true);
                                zbbVar2.h = chat2;
                                zbbVar2.k = containsKey2;
                                int i21 = this.a;
                                zbbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(zbbVar2);
                                f += gl.M(56.0f);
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
                            arrayList4.add(new zbb(5, false));
                            f += gl.M(150.0f);
                        }
                        l99 l99Var = this.f;
                        float measuredHeight = (l99Var != null ? ((l99Var.getMeasuredHeight() - l99Var.getPaddingTop()) - l99Var.getPaddingBottom()) + (ocbVar.d ? this.U : 0) : ((gl.q.y - gl.M(56.0f)) - gl.n) - gl.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            zbb zbbVar3 = new zbb(-1, false);
                            zbbVar3.p = (int) measuredHeight;
                            arrayList4.add(zbbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                fcbVar = this.n;
                if (fcbVar != null) {
                    if (!z || ocbVar.H1 == 0) {
                        fcbVar.f();
                    } else {
                        fcbVar.E(arrayList3, arrayList4);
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
            fcbVar = this.n;
            if (fcbVar != null) {
            }
            this.e.invalidate();
        }
        this.G = false;
        m65Var.setVisibility(8);
        int i22 = ocb.X1;
        int i23 = ocbVar.a;
        ArrayList arrayList10 = ocbVar.r1;
        ArrayList arrayList11 = ocbVar.n1;
        HashSet hashSet = ocbVar.u1;
        ArrayList arrayList12 = ocbVar.q1;
        ArrayList arrayList13 = ce7.s1(i23).O1().T;
        zbb zbbVar4 = new zbb(-1, false);
        zbbVar4.o = 24;
        arrayList4.add(zbbVar4);
        if (ocbVar.F1) {
            String M03 = sc6.M0(2131748535, null);
            zbb zbbVar5 = new zbb(11, false);
            zbbVar5.e = M03;
            arrayList4.add(zbbVar5);
            zbbVar4.o = gl.M(72.0f) + zbbVar4.o;
        } else if (ocbVar.z1 && (ocbVar.T1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M04 = ocbVar.T1 ? sc6.M0(2131744218, null) : sc6.M0(ocbVar.E1 ? 2131744266 : 2131744207, null);
            if (ocbVar.E1) {
                G = sc6.M0(2131744267, null);
            } else {
                int i24 = ocbVar.K1;
                G = i24 != Integer.MAX_VALUE ? sc6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : sc6.M0(2131744210, null);
            }
            zbb zbbVar6 = new zbb(4, false);
            zbbVar6.e = M04;
            zbbVar6.f = G;
            arrayList4.add(zbbVar6);
            zbbVar4.o = gl.M(72.0f) + zbbVar4.o;
        } else {
            String M05 = sc6.M0(ocbVar.E1 ? 2131744264 : 2131744164, null);
            zbb zbbVar7 = new zbb(8, false);
            zbbVar7.e = M05;
            arrayList4.add(zbbVar7);
            zbbVar4.o = gl.M(50.0f) + zbbVar4.o;
            TLRPC.InputPeer inputPeer = ocbVar.m1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                zbb i25 = zbb.i(pdc.h(ocbVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                zbbVar4.o = gl.M(62.0f) + zbbVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                zbb i26 = zbb.i(ce7.s1(ocbVar.a).X1(Long.valueOf(ocbVar.m1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                zbbVar4.o = gl.M(62.0f) + zbbVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M06 = ce7.s1(ocbVar.a).M0(Long.valueOf(ocbVar.m1.channel_id));
                    zbb zbbVar8 = new zbb(3, true);
                    zbbVar8.h = M06;
                    zbbVar8.k = false;
                    zbbVar8.n = true;
                    arrayList4.add(zbbVar8);
                    z5 = fd2.V(M06);
                    zbbVar4.o = gl.M(104.0f) + zbbVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M07 = ce7.s1(ocbVar.a).M0(Long.valueOf(ocbVar.m1.chat_id));
                    zbb zbbVar9 = new zbb(3, true);
                    zbbVar9.h = M07;
                    zbbVar9.k = false;
                    zbbVar9.n = true;
                    arrayList4.add(zbbVar9);
                    zbbVar4.o = gl.M(104.0f) + zbbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                zbb g = zbb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                zbbVar4.o = gl.M(12.0f) + zbbVar4.o;
                if (z4) {
                    String M08 = sc6.M0(ocbVar.E1 ? 2131744263 : 2131744159, null);
                    zbb zbbVar10 = new zbb(8, false);
                    zbbVar10.e = M08;
                    arrayList4.add(zbbVar10);
                    zbbVar4.o = gl.M(40.0f) + zbbVar4.o;
                }
                if (z4 || ocbVar.F1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    zbb h = zbb.h(4, ocbVar.p1, ocbVar.H1 == 4);
                    arrayList4.add(h);
                    zbbVar4.o = gl.M(56.0f) + zbbVar4.o;
                    if (ocbVar.p1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = ocbVar.o1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = ce7.s1(ocbVar.a).X1((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = ce7.s1(ocbVar.a).X1((Long) arrayList11.get(0));
                        }
                    }
                    zbb h2 = zbb.h(2, arrayList12.size(), ocbVar.H1 == 2);
                    arrayList4.add(h2);
                    zbbVar4.o = gl.M(56.0f) + zbbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = ce7.s1(ocbVar.a).X1((Long) arrayList12.get(0));
                    }
                    ArrayList I0 = ocbVar.I0();
                    zbb h3 = zbb.h(1, I0.size(), ocbVar.H1 == 1);
                    arrayList4.add(h3);
                    zbbVar4.o = gl.M(56.0f) + zbbVar4.o;
                    if (I0.size() == 1 && (I0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) I0.get(0);
                    }
                    zbb h4 = zbb.h(3, ocbVar.t1, ocbVar.H1 == 3);
                    arrayList4.add(h4);
                    zbbVar4.o = gl.M(56.0f) + zbbVar4.o;
                    if (ocbVar.t1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = ocbVar.s1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = ce7.s1(ocbVar.a).X1((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = ce7.s1(ocbVar.a).X1((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = ce7.s1(ocbVar.a).O1().N;
                    boolean z12 = ocbVar.E1;
                    arrayList4.add(zbb.g(gl.O2(i27 <= 0 ? sc6.M0(z12 ? 2131744274 : 2131744365, null) : sc6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), pqb.Xc, 0, new acb(this, (byte) 3), ocbVar.J0)));
                    zbbVar4.o = gl.M(80.0f) + zbbVar4.o;
                }
                if (!ocbVar.T1) {
                    if (ocbVar.E1 && !ocbVar.F1) {
                        if (ocbVar.A1) {
                            arrayList4.add(zbb.b(sc6.M0(2131748543, null), "", 5));
                            zbbVar4.o = gl.M(50.0f) + zbbVar4.o;
                            arrayList4.add(zbb.b(sc6.M0(2131748549, null), "", 6));
                            zbbVar4.o = gl.M(50.0f) + zbbVar4.o;
                            arrayList4.add(zbb.g(null));
                            zbbVar4.o = gl.M(12.0f) + zbbVar4.o;
                        } else {
                            arrayList4.add(zbb.b(sc6.M0(2131748548, null), "", 5));
                            zbbVar4.o = gl.M(50.0f) + zbbVar4.o;
                            arrayList4.add(zbb.g(sc6.M0(2131748547, null)));
                            zbbVar4.o = gl.M(30.0f) + zbbVar4.o;
                        }
                    }
                    if (ocbVar.E1) {
                        String M09 = sc6.M0(2131744276, null);
                        boolean z13 = ocbVar.v1;
                        zbb zbbVar11 = new zbb(7, false);
                        zbbVar11.c = (byte) 2;
                        zbbVar11.e = M09;
                        zbbVar11.k = z13;
                        arrayList4.add(zbbVar11);
                        zbbVar4.o = gl.M(50.0f) + zbbVar4.o;
                    }
                    if (!ocbVar.F1) {
                        String M010 = sc6.M0(2131744378, null);
                        boolean z14 = ocbVar.w1;
                        zbb zbbVar12 = new zbb(7, false);
                        zbbVar12.c = (byte) 0;
                        zbbVar12.e = M010;
                        zbbVar12.k = z14;
                        arrayList4.add(zbbVar12);
                        zbbVar4.o = gl.M(50.0f) + zbbVar4.o;
                    }
                    if (!ocbVar.E1 && !ocbVar.F1) {
                        String M011 = sc6.M0(z4 ? 2131744304 : z5 ? 2131744303 : 2131744298, null);
                        boolean z15 = ocbVar.x1;
                        zbb zbbVar13 = new zbb(7, false);
                        zbbVar13.c = (byte) 1;
                        zbbVar13.e = M011;
                        zbbVar13.k = z15;
                        arrayList4.add(zbbVar13);
                        zbbVar4.o = gl.M(50.0f) + zbbVar4.o;
                    }
                }
                z6 = ocbVar.E1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || ocbVar.F1) {
                    arrayList4.add(zbb.g(null));
                    zbbVar4.o = gl.M(12.0f) + zbbVar4.o;
                } else if (!ocbVar.T1 && ocbVar.y1 && ocbVar.W1 != null) {
                    if (z6) {
                        G3 = sc6.M0(z4 ? 2131744269 : z5 ? 2131744271 : 2131744270, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = ocbVar.K1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = sc6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(zbb.g(G3));
                    zbbVar4.o = gl.M(f2) + zbbVar4.o;
                }
                if (ocbVar.x1 || ocbVar.E1 || ocbVar.F1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = ocbVar.m1;
                    long m = inputPeer2 != null ? fg3.m(inputPeer2) : pdc.h(ocbVar.a).e();
                    ce7.s1(ocbVar.a).O1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(sc6.M0(2131744435, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                m8b b = ce7.s1(ocbVar.a).O1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(sc6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(zbb.b(sc6.M0(2131744457, null), sb, 1));
                    zbbVar4.o = gl.M(50.0f) + zbbVar4.o;
                }
                if (!ocbVar.T1 && ((!ocbVar.y1 || ocbVar.W1 == null) && !(z8 = ocbVar.E1) && !ocbVar.F1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = ocbVar.K1;
                        G2 = sc6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = sc6.M0(z4 ? 2131744269 : z7 ? 2131744271 : 2131744270, null);
                    }
                    arrayList4.add(zbb.g(G2));
                    zbbVar4.o = gl.M(f2) + zbbVar4.o;
                }
                if (ocbVar.x1 && ocbVar.y1 && ocbVar.W1 != null) {
                    String M012 = sc6.M0(2131744322, null);
                    BitmapDrawable bitmapDrawable = ocbVar.V1;
                    zbb zbbVar14 = new zbb(9, false);
                    zbbVar14.e = M012;
                    zbbVar14.d = bitmapDrawable;
                    zbbVar14.q = (byte) 0;
                    arrayList4.add(zbbVar14);
                    zbbVar4.o = gl.M(50.0f) + zbbVar4.o;
                    arrayList4.add(zbb.g(sc6.M0(2131744321, null)));
                    zbbVar4.o = gl.M(72.0f) + zbbVar4.o;
                }
                if (ocbVar.F1) {
                    arrayList4.add(zbb.b(sc6.M0(2131748543, null), "", 5));
                    zbbVar4.o = gl.M(50.0f) + zbbVar4.o;
                    arrayList4.add(zbb.g(null));
                    zbbVar4.o = gl.M(52.0f) + zbbVar4.o;
                }
                if (ocbVar.E1 && ocbVar.v1) {
                    String M013 = sc6.M0(2131748552, null);
                    zbb zbbVar15 = new zbb(8, false);
                    zbbVar15.e = M013;
                    arrayList4.add(zbbVar15);
                    zbbVar4.o = gl.M(40.0f) + zbbVar4.o;
                    zbb zbbVar16 = new zbb(10, false);
                    zbbVar16.q = (byte) 8;
                    arrayList4.add(zbbVar16);
                    zbbVar4.o = gl.M(75.0f) + zbbVar4.o;
                    arrayList4.add(zbb.g(sc6.M0(2131748550, null)));
                    zbbVar4.o = gl.M(50.0f) + zbbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            zbb g2 = zbb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            zbbVar4.o = gl.M(12.0f) + zbbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!ocbVar.T1) {
            }
            z6 = ocbVar.E1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(zbb.g(null));
            zbbVar4.o = gl.M(12.0f) + zbbVar4.o;
            if (ocbVar.x1) {
            }
            z7 = z5;
            if (!ocbVar.T1) {
                if (z8) {
                }
                arrayList4.add(zbb.g(G2));
                zbbVar4.o = gl.M(f2) + zbbVar4.o;
            }
            if (ocbVar.x1) {
                String M0122 = sc6.M0(2131744322, null);
                BitmapDrawable bitmapDrawable2 = ocbVar.V1;
                zbb zbbVar142 = new zbb(9, false);
                zbbVar142.e = M0122;
                zbbVar142.d = bitmapDrawable2;
                zbbVar142.q = (byte) 0;
                arrayList4.add(zbbVar142);
                zbbVar4.o = gl.M(50.0f) + zbbVar4.o;
                arrayList4.add(zbb.g(sc6.M0(2131744321, null)));
                zbbVar4.o = gl.M(72.0f) + zbbVar4.o;
            }
            if (ocbVar.F1) {
            }
            if (ocbVar.E1) {
                String M0132 = sc6.M0(2131748552, null);
                zbb zbbVar152 = new zbb(8, false);
                zbbVar152.e = M0132;
                arrayList4.add(zbbVar152);
                zbbVar4.o = gl.M(40.0f) + zbbVar4.o;
                zbb zbbVar162 = new zbb(10, false);
                zbbVar162.q = (byte) 8;
                arrayList4.add(zbbVar162);
                zbbVar4.o = gl.M(75.0f) + zbbVar4.o;
                arrayList4.add(zbb.g(sc6.M0(2131748550, null)));
                zbbVar4.o = gl.M(50.0f) + zbbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!ocbVar.T1) {
        }
        z6 = ocbVar.E1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(zbb.g(null));
        zbbVar4.o = gl.M(12.0f) + zbbVar4.o;
        if (ocbVar.x1) {
        }
        z7 = z5;
        if (!ocbVar.T1) {
        }
        if (ocbVar.x1) {
        }
        if (ocbVar.F1) {
        }
        if (ocbVar.E1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.J);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        fcbVar = this.n;
        if (fcbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        m65 m65Var = this.E;
        if (m65Var == null) {
            return;
        }
        byte b = 0;
        if (ocb.N0(this.c, this.d).size() > 0) {
            m65Var.a(sc6.M0(2131743277, null), new ccb(this, b));
            return;
        }
        if (z) {
            m65Var.setRightText(null);
            return;
        }
        ri riVar = m65Var.b;
        riVar.c(null, false, true);
        riVar.setOnClickListener(null);
        riVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        dcb dcbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet N0 = ocb.N0(this.c, this.d);
        int i = this.a;
        ocb ocbVar = this.a0;
        if (i == 3) {
            ocbVar.t1 = N0.size();
        } else if (i == 4) {
            ocbVar.p1 = N0.size();
        }
        ce7 s1 = ce7.s1(ocbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            dcbVar = this.y;
            ArrayList arrayList4 = dcbVar.e;
            arrayList = dcbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            xd5 xd5Var = (xd5) arrayList.get(i2);
            if (!N0.contains(Long.valueOf(xd5Var.getUid()))) {
                arrayList2.add(xd5Var);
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
                        xd5 xd5Var2 = new xd5(getContext(), X1, null, true, ocbVar.J0);
                        xd5Var2.setOnClickListener(this);
                        arrayList3.add(xd5Var2);
                    }
                } else if (((xd5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        l5a l5aVar = dcbVar.d;
        ArrayList arrayList5 = l5aVar.e;
        ArrayList arrayList6 = l5aVar.d;
        ArrayList arrayList7 = l5aVar.f;
        lcb lcbVar = (lcb) l5aVar.n;
        lcbVar.I = true;
        ArrayList arrayList8 = lcbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = l5aVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((xd5) arrayList2.get(i4)).setOnClickListener(null);
        }
        l5aVar.c();
        if (z) {
            l5aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            l5aVar.b = animatorSet;
            animatorSet.addListener(new kcb(l5aVar, arrayList2, objArr == true ? 1 : 0));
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
                xd5 xd5Var3 = (xd5) arrayList2.get(i5);
                arrayList5.add(xd5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(xd5Var3, (Property<xd5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(xd5Var3, (Property<xd5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(xd5Var3, (Property<xd5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                xd5 xd5Var4 = (xd5) arrayList3.get(i6);
                arrayList6.add(xd5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(xd5Var4, (Property<xd5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(xd5Var4, (Property<xd5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(xd5Var4, (Property<xd5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                l5aVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            l5aVar.b = null;
            l5aVar.c = false;
            lcbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            l5aVar.addView((View) arrayList3.get(i8));
        }
        l5aVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        dcb dcbVar = this.y;
        if (z || this.V || getTranslationX() != 0.0f) {
            this.O = false;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            dcbVar.setTranslationY(c);
        } else if (!this.O || Math.abs(this.P - c) > 1.0f) {
            this.O = true;
            ValueAnimator valueAnimator2 = this.Q;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.Q = null;
            }
            float translationY = dcbVar.getTranslationY();
            this.P = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new hoa(this, (byte) 18));
            this.Q.addListener(new zq9((Object) this, (byte) 27));
            this.Q.setInterpolator(new LinearInterpolator());
            this.Q.setDuration(180L);
            this.Q.start();
        }
        boolean z3 = this.G;
        z08 z08Var = this.F;
        if (!z3) {
            z08Var.setVisibility(8);
            return;
        }
        z08Var.setVisibility(0);
        float f = -z08Var.getHeight();
        int i = 0;
        while (true) {
            l99 l99Var = this.f;
            if (i >= l99Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = l99Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.R != z2) {
            this.R = z2;
            ((gd0) z08Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        z08Var.setTranslationY(Math.max(gl.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = ocb.X1;
        ep7.f(this.a0.a).b(this, ep7.T);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        dcb dcbVar = this.y;
        if (!dcbVar.e.contains(view)) {
            return;
        }
        xd5 xd5Var = (xd5) view;
        if (!xd5Var.E) {
            xd5 xd5Var2 = dcbVar.f;
            if (xd5Var2 != null) {
                xd5Var2.a();
                dcbVar.f = null;
            }
            dcbVar.f = xd5Var;
            xd5Var.b();
            return;
        }
        dcbVar.f = null;
        l5a l5aVar = dcbVar.d;
        lcb lcbVar = (lcb) l5aVar.n;
        lcbVar.I = true;
        lcbVar.e.remove(xd5Var);
        xd5Var.setOnClickListener(null);
        l5aVar.c();
        l5aVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        l5aVar.b = animatorSet;
        animatorSet.addListener(new xf8((Object) l5aVar, (Object) xd5Var, (byte) 18));
        ArrayList arrayList = l5aVar.h;
        arrayList.clear();
        arrayList.add(xd5Var);
        ArrayList arrayList2 = l5aVar.d;
        arrayList2.clear();
        l5aVar.e.clear();
        arrayList2.add(xd5Var);
        ArrayList arrayList3 = l5aVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(xd5Var, (Property<xd5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(xd5Var, (Property<xd5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(xd5Var, (Property<xd5, Float>) View.ALPHA, 1.0f, 0.0f));
        l5aVar.requestLayout();
        long uid = xd5Var.getUid();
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
        int i = ocb.X1;
        ep7.f(this.a0.a).n(this, ep7.T);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = ocb.X1;
        ocb ocbVar = this.a0;
        int i4 = ocbVar.f;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, gl.m + (this.a == 0 ? 0 : gl.M(56.0f)), 0, 0);
        boolean z = this.W;
        boolean z2 = ocbVar.d;
        hcb hcbVar = this.r;
        l99 l99Var = this.f;
        if (z != z2) {
            float c = c();
            if (ocbVar.d && c + Math.min(gl.M(150.0f), this.y.L) > l99Var.getPaddingTop()) {
                c66 c66Var = new c66(getContext(), 2, 0.7f);
                c66Var.a = 1;
                c66Var.p = -gl.M(56.0f);
                this.h.v0(c66Var);
            }
            int i5 = this.a;
            boolean z3 = ocbVar.d;
            View view = this.s;
            if (i5 == 0) {
                hcbVar.setTranslationY(z3 ? this.U : 0.0f);
                view.setTranslationY(ocbVar.d ? this.U : 0.0f);
            } else {
                int i6 = this.U;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = hcbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    hcbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                hcbVar.d = ofFloat;
                ofFloat.addUpdateListener(new gcb(hcbVar, (byte) 1));
                hcbVar.d.addListener(new zq9((Object) hcbVar, (byte) 28));
                hcbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = hcbVar.d;
                t43 t43Var = gb.w;
                valueAnimator2.setInterpolator(t43Var);
                hcbVar.d.start();
                view.setTranslationY(ocbVar.d ? this.U : -r5);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(t43Var).withEndAction(new acb(this, b)).start();
            }
            this.W = ocbVar.d;
        }
        l99Var.setPadding(0, 0, 0, hcbVar.getMeasuredHeight());
    }
}
