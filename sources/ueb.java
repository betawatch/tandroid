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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class ueb extends FrameLayout implements View.OnClickListener, kr7 {
    public final m85 E;
    public final j38 F;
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
    public final /* synthetic */ zeb a0;
    public final fl6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final ub9 f;
    public final a86 h;
    public final peb n;
    public final seb r;
    public final View s;
    public final o51 w;
    public final o51 x;
    public final neb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ueb(zeb zebVar, Context context) {
        super(context);
        this.a0 = zebVar;
        this.b = new fl6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = zeb.T1;
        m85 m85Var = new m85(context, zebVar.H0);
        this.E = m85Var;
        neb nebVar = new neb(this, context, zebVar.H0, new keb(this, (byte) 4));
        this.y = nebVar;
        int i2 = etb.h5;
        cub.h(i2, zebVar.H0, nebVar);
        nebVar.setOnSearchTextChange(new leb(this, (byte) 3));
        j38 j38Var = new j38(context, zebVar.H0);
        this.F = j38Var;
        j38Var.h = new keb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, gl.M(56.0f) + gl.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, vxe.e(-1, -1, or7.D1));
        ub9 ub9Var = new ub9(context, zebVar.H0);
        this.f = ub9Var;
        ub9Var.setClipToPadding(false);
        ub9Var.setTranslateSelector(true);
        byte b = 2;
        peb pebVar = new peb(this, context, zebVar.H0, nebVar, new ka8(zebVar, b));
        this.n = pebVar;
        ub9Var.setAdapter(pebVar);
        pebVar.h = ub9Var;
        a86 a86Var = new a86();
        this.h = a86Var;
        ub9Var.setLayoutManager(a86Var);
        ub9Var.setOnScrollListener(new l62(this, b));
        ub9Var.setOnItemClickListener(new u1a(this, context, (byte) 7));
        frameLayout.addView(ub9Var, vxe.c(-1.0f, -1));
        oeb oebVar = new oeb(this);
        oebVar.n(350L);
        oebVar.o(q53.h);
        oebVar.C = false;
        oebVar.m = false;
        ub9Var.setItemAnimator(oebVar);
        frameLayout.addView(nebVar, vxe.e(-1, -2, 55));
        frameLayout.addView(m85Var, vxe.e(-1, 32, 55));
        addView(j38Var, vxe.e(-1, -2, 55));
        seb sebVar = new seb(this, context);
        this.r = sebVar;
        sebVar.setClickable(true);
        sebVar.setOrientation(1);
        sebVar.setPadding(gl.M(10.0f) + zebVar.s0, gl.M(10.0f), gl.M(10.0f) + zebVar.s0, gl.M(10.0f));
        cub.h(i2, zebVar.H0, sebVar);
        o51 o51Var = new o51(zebVar.H0, context, true);
        this.w = o51Var;
        o51Var.setOnClickListener(new meb(this, (byte) 1));
        o51Var.f();
        sebVar.addView(o51Var, vxe.r(-1, 48, 87));
        o51 o51Var2 = new o51(zebVar.H0, context, false);
        this.x = o51Var2;
        o51Var2.setOnClickListener(new meb(this, b));
        o51Var2.f();
        sebVar.addView(o51Var2, vxe.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        cub.h(i2, zebVar.H0, view);
        addView(view, vxe.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(sebVar, vxe.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = gl.J3(rgc.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || nm9.s(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = gl.J3(rgc.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || nm9.s(" ", str, lowerCase2)) {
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
            if (lowerCase3.startsWith(str) || nm9.s(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = gl.J3(ae2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || nm9.s(" ", str, lowerCase4)) {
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
            int i = zeb.T1;
            arrayList.addAll(fg7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                fl6 fl6Var = this.b;
                if (i2 >= fl6Var.m()) {
                    break;
                }
                long j = fl6Var.j(i2);
                if (!((Boolean) fl6Var.n(i2)).booleanValue()) {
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
        zeb zebVar = this.a0;
        if (i == 4) {
            arrayList.addAll(zebVar.j1);
            hashMap.putAll(zebVar.k1);
        } else if (i == 5) {
            arrayList.addAll(zebVar.z1);
        } else if (i == 1) {
            int i2 = zeb.T1;
            ArrayList C0 = zebVar.C0();
            for (int i3 = 0; i3 < C0.size(); i3 = ute.c(i3, 1, ((TLRPC.User) C0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(zebVar.m1);
        } else if (i == 3) {
            arrayList.addAll(zebVar.n1);
            hashMap.putAll(zebVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        neb nebVar = this.y;
        nebVar.setText("");
        nebVar.setVisibility(i == 0 ? 8 : 0);
        nebVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        ub9 ub9Var = this.f;
        if (i4 != 0) {
            ub9Var.z0(0);
        }
        ub9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -m00.d(150.0f, Math.min(gl.M(150.0f), this.y.L), 0);
        while (true) {
            ub9 ub9Var = this.f;
            if (i >= ub9Var.getChildCount()) {
                return f;
            }
            View childAt = ub9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        hd hdVar;
        if (i != or7.T || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (hdVar = this.H) == null || this.I != chatFull.id) {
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
        zeb zebVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = zeb.T1;
                TLRPC.User X1 = fg7.s1(zebVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !rgc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
            int i5 = zeb.T1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zebVar.H0, context);
            alertDialog$Builder.a.U = ue6.M0(2131744179, null);
            zo8.y(null, 2131752562, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = zeb.T1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, zebVar.H0, context2);
        alertDialog$Builder2.a.U = ue6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(ue6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new bt0((Object) this, j, (Object) arrayList, (byte) 10));
        zo8.y(null, 2131752562, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        zeb zebVar = this.a0;
        o51 o51Var = this.x;
        int i2 = 0;
        o51 o51Var2 = this.w;
        if (i == 0) {
            o51Var2.setShowZero(false);
            o51Var2.setEnabled(true);
            o51Var2.c(0, z);
            if (zebVar.B1) {
                o51Var2.i(ue6.M0(2131744195, null), z, true);
            } else if (zebVar.P1) {
                o51Var2.i(ue6.M0(2131744195, null), z, true);
            } else {
                int i3 = zebVar.y1;
                if (i3 == 1) {
                    o51Var2.i(ue6.M0(zebVar.A1 ? 2131744260 : 2131744199, null), z, true);
                } else {
                    o51Var2.i(ue6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            o51Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            o51Var2.setShowZero(false);
            o51Var2.setEnabled(true);
            o51Var2.i(ue6.M0(2131744194, null), z, true);
            o51Var2.c(arrayList.size(), z);
            o51Var.setVisibility(8);
            return;
        }
        seb sebVar = this.r;
        if (i == 3) {
            int size = zeb.H0(arrayList, this.d).size();
            zebVar.p1 = size;
            o51Var2.i(ue6.M0(2131744195, null), z, true);
            o51Var2.setShowZero(false);
            sebVar.a(size <= 0, z);
            o51Var2.c(size, z);
            o51Var2.setEnabled(size > 0);
            o51Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            o51Var2.setShowZero(false);
            o51Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                o51Var2.i(ue6.M0(2131744195, null), z, true);
                o51Var2.c(0, z);
            } else {
                o51Var2.i(ue6.M0(2131744200, null), z, true);
                o51Var2.c(arrayList.size(), z);
            }
            o51Var.setVisibility(8);
            return;
        }
        if (i == 5) {
            o51Var2.setShowZero(true);
            o51Var2.setEnabled(!arrayList.isEmpty());
            o51Var2.c(arrayList.size(), z);
            o51Var.setVisibility(8);
            return;
        }
        if (i != 6) {
            if (i == 4) {
                int size2 = zeb.H0(zebVar.j1, zebVar.k1).size();
                zebVar.l1 = size2;
                o51Var2.i(ue6.M0(2131744195, null), z, true);
                o51Var2.setShowZero(false);
                sebVar.a(false, z);
                o51Var2.c(size2, z);
                o51Var2.setEnabled(true);
                o51Var.setVisibility(8);
                return;
            }
            return;
        }
        o51Var2.setShowZero(false);
        o51Var2.setEnabled(true);
        o51Var2.i(ue6.M0(2131744194, null), z, true);
        int i4 = zeb.T1;
        ebb O1 = fg7.s1(zebVar.a).O1();
        if (!O1.O) {
            while (true) {
                fl6 fl6Var = this.b;
                if (i2 >= fl6Var.m()) {
                    break;
                }
                long j = fl6Var.j(i2);
                ((Boolean) fl6Var.n(i2)).getClass();
                O1.L.contains(Long.valueOf(j));
                i2++;
            }
        } else {
            o51Var2.c(arrayList.size(), z);
        }
        o51Var.setVisibility(8);
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int S;
        zeb zebVar = this.a0;
        ArrayList arrayList2 = zebVar.z1;
        HashMap hashMap = zebVar.o1;
        ArrayList arrayList3 = zebVar.n1;
        ArrayList arrayList4 = zebVar.m1;
        HashMap hashMap2 = zebVar.k1;
        ArrayList arrayList5 = zebVar.j1;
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
        if (this.a == 3 && (zebVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    zebVar.D1 = i2;
                }
            } else {
                this.S = zebVar.D1;
                zebVar.D1 = 3;
            }
        }
        HashSet H0 = zeb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            if (i3 >= arrayList.size()) {
                break;
            }
            jeb jebVar = (jeb) arrayList.get(i3);
            if (jebVar != null) {
                byte b = jebVar.i;
                if (b > 0) {
                    jebVar.k = zebVar.D1 == b;
                    jebVar.l = false;
                } else {
                    TLRPC.User user = jebVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        jebVar.k = contains;
                        jebVar.l = !contains && H0.contains(Long.valueOf(jebVar.g.id));
                    } else {
                        TLRPC.Chat chat = jebVar.h;
                        if (chat != null) {
                            jebVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            jebVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            ub9 ub9Var = this.f;
            if (i4 >= ub9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = ub9Var.getChildAt(i4);
            if ((childAt instanceof yeb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                jeb jebVar2 = (jeb) arrayList.get(S);
                yeb yebVar = (yeb) childAt;
                yebVar.c(jebVar2.k || jebVar2.l, z);
                TLRPC.Chat chat2 = jebVar2.h;
                if (chat2 != null) {
                    yebVar.b(z, zebVar.E0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (jebVar2.l && !jebVar2.k) {
                        r8 = 0.5f;
                    }
                    yebVar.b(z, r8);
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
        peb pebVar;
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
        m85 m85Var = this.E;
        zeb zebVar = this.a0;
        if (i3 != 0) {
            j38 j38Var = this.F;
            if (i3 == 1) {
                j38Var.e(ue6.M0(2131744214, null));
                j38Var.d(true);
                ((qd0) j38Var.e).c(false, 0.0f);
                arrayList4.add(jeb.d());
                arrayList4.add(jeb.c());
                arrayList4.size();
                arrayList4.add(jeb.e());
                arrayList4.add(jeb.f());
                M2 = gl.M(56.0f) + 0.0f + gl.M(150.0f) + gl.M(32.0f);
                m85Var.setText(ue6.M0(2131744215, null));
                i(z);
                this.G = true;
            } else if (i3 == 2) {
                j38Var.e(ue6.M0(2131744209, null));
                j38Var.d(true);
                ((qd0) j38Var.e).c(false, 0.0f);
                arrayList4.add(jeb.d());
                arrayList4.add(jeb.c());
                arrayList4.size();
                arrayList4.add(jeb.e());
                arrayList4.add(jeb.f());
                M2 = gl.M(56.0f) + 0.0f + gl.M(150.0f) + gl.M(32.0f);
                m85Var.setText(ue6.M0(2131744210, null));
                i(z);
                this.G = true;
            } else if (i3 == 3) {
                j38Var.e(ue6.M0(2131744207, null));
                j38Var.d(true);
                ((qd0) j38Var.e).c(false, 0.0f);
                arrayList4.add(jeb.d());
                arrayList4.add(jeb.c());
                arrayList4.size();
                arrayList4.add(jeb.e());
                arrayList4.add(jeb.f());
                M2 = gl.M(56.0f) + 0.0f + gl.M(150.0f) + gl.M(32.0f);
                m85Var.setText(ue6.M0(2131744208, null));
                i(z);
                this.G = true;
            } else if (i3 == 5) {
                j38Var.e(ue6.M0(2131744218, null));
                j38Var.d(zebVar.E1);
                ((qd0) j38Var.e).c(false, 0.0f);
                arrayList4.add(jeb.d());
                arrayList4.add(jeb.c());
                arrayList4.size();
                arrayList4.add(jeb.e());
                arrayList4.add(jeb.f());
                M2 = gl.M(56.0f) + 0.0f + gl.M(150.0f) + gl.M(32.0f);
                m85Var.setText(ue6.M0(2131744219, null));
                i(z);
                this.G = true;
            } else if (i3 == 6) {
                j38Var.e(ue6.M0(2131744216, null));
                j38Var.d(true);
                ((qd0) j38Var.e).c(false, 0.0f);
                arrayList4.add(jeb.d());
                arrayList4.add(jeb.c());
                arrayList4.size();
                arrayList4.add(jeb.e());
                arrayList4.add(jeb.f());
                M2 = gl.M(56.0f) + 0.0f + gl.M(150.0f) + gl.M(32.0f);
                m85Var.setText(ue6.M0(2131744217, null));
                i(z);
                this.G = true;
            } else if (i3 == 4) {
                j38Var.e(ue6.M0(2131744211, null));
                j38Var.d(true);
                ((qd0) j38Var.e).c(false, 0.0f);
                arrayList4.add(jeb.d());
                arrayList4.add(jeb.c());
                arrayList4.size();
                arrayList4.add(jeb.e());
                arrayList4.add(jeb.f());
                M = gl.M(56.0f) + 0.0f + gl.M(150.0f) + gl.M(32.0f);
                m85Var.setText(ue6.M0(2131744212, null));
                i(z);
                this.G = true;
                boolean isEmpty = TextUtils.isEmpty(this.J);
                if (this.a != 0) {
                    String lowerCase = gl.J3(this.J).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = zeb.T1;
                        arrayList = new ArrayList();
                        fg7 s1 = fg7.s1(zebVar.a);
                        ArrayList arrayList5 = s1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (s1.x(dialog)) {
                                boolean D = bh3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User X12 = s1.X1(Long.valueOf(j));
                                    if (X12 != null && !X12.bot && X12.id != 777000 && !rgc.D(X12)) {
                                        arrayList.add(X12);
                                    }
                                } else if (bh3.y(j) && (M02 = s1.M0(Long.valueOf(-dialog.id))) != null && !ae2.c0(M02)) {
                                    arrayList.add(M02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = zebVar.O1 && (i4 == 3 || i4 == 6);
                        fg7 s12 = fg7.s1(zebVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = s12.y;
                        ConcurrentHashMap concurrentHashMap = pw2.r(zebVar.a).g0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (zebVar.Q1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                pw2.r(zebVar.a).A(0L, false);
                            }
                            zebVar.Q1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (bh3.D(dialog2.id)) {
                                TLRPC.User X13 = s12.X1(Long.valueOf(dialog2.id));
                                if (X13 != null && !X13.bot && X13.id != 777000 && !rgc.D(X13) && !X13.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(X13.id)) != null))) {
                                    hashMap.put(Long.valueOf(X13.id), Boolean.TRUE);
                                    arrayList6.add(X13);
                                }
                            } else if (z3 && bh3.y(dialog2.id) && (M0 = s12.M0(Long.valueOf(-dialog2.id))) != null && !ae2.V(M0)) {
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
                                if (!hashMap.containsKey(l) && (X1 = s12.X1(l)) != null && !X1.bot && X1.id != 777000 && !rgc.D(X1)) {
                                    arrayList6.add(X1);
                                    hashMap.put(Long.valueOf(X1.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet H0 = zeb.H0(arrayList8, hashMap2);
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
                                jeb i13 = jeb.i(user, contains, !contains && H0.contains(Long.valueOf(user.id)));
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
                                    jeb jebVar = new jeb(3, true);
                                    jebVar.h = chat;
                                    jebVar.k = containsKey;
                                    int i17 = this.a;
                                    jebVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(jebVar);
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
                                jeb i19 = jeb.i(user2, contains2, !contains2 && H0.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += gl.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                jeb jebVar2 = new jeb(3, true);
                                jebVar2.h = chat2;
                                jebVar2.k = containsKey2;
                                int i21 = this.a;
                                jebVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(jebVar2);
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
                            arrayList4.add(new jeb(5, false));
                            f += gl.M(150.0f);
                        }
                        ub9 ub9Var = this.f;
                        float measuredHeight = (ub9Var != null ? ((ub9Var.getMeasuredHeight() - ub9Var.getPaddingTop()) - ub9Var.getPaddingBottom()) + (zebVar.d ? this.U : 0) : ((gl.q.y - gl.M(56.0f)) - gl.n) - gl.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            jeb jebVar3 = new jeb(-1, false);
                            jebVar3.p = (int) measuredHeight;
                            arrayList4.add(jebVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                pebVar = this.n;
                if (pebVar != null) {
                    if (!z || zebVar.D1 == 0) {
                        pebVar.f();
                    } else {
                        pebVar.E(arrayList3, arrayList4);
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
            pebVar = this.n;
            if (pebVar != null) {
            }
            this.e.invalidate();
        }
        this.G = false;
        m85Var.setVisibility(8);
        int i22 = zeb.T1;
        int i23 = zebVar.a;
        ArrayList arrayList10 = zebVar.n1;
        ArrayList arrayList11 = zebVar.j1;
        HashSet hashSet = zebVar.q1;
        ArrayList arrayList12 = zebVar.m1;
        ArrayList arrayList13 = fg7.s1(i23).O1().T;
        jeb jebVar4 = new jeb(-1, false);
        jebVar4.o = 24;
        arrayList4.add(jebVar4);
        if (zebVar.B1) {
            String M03 = ue6.M0(2131748532, null);
            jeb jebVar5 = new jeb(11, false);
            jebVar5.e = M03;
            arrayList4.add(jebVar5);
            jebVar4.o = gl.M(72.0f) + jebVar4.o;
        } else if (zebVar.v1 && (zebVar.P1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M04 = zebVar.P1 ? ue6.M0(2131744213, null) : ue6.M0(zebVar.A1 ? 2131744261 : 2131744202, null);
            if (zebVar.A1) {
                G = ue6.M0(2131744262, null);
            } else {
                int i24 = zebVar.G1;
                G = i24 != Integer.MAX_VALUE ? ue6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : ue6.M0(2131744205, null);
            }
            jeb jebVar6 = new jeb(4, false);
            jebVar6.e = M04;
            jebVar6.f = G;
            arrayList4.add(jebVar6);
            jebVar4.o = gl.M(72.0f) + jebVar4.o;
        } else {
            String M05 = ue6.M0(zebVar.A1 ? 2131744259 : 2131744159, null);
            jeb jebVar7 = new jeb(8, false);
            jebVar7.e = M05;
            arrayList4.add(jebVar7);
            jebVar4.o = gl.M(50.0f) + jebVar4.o;
            TLRPC.InputPeer inputPeer = zebVar.i1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                jeb i25 = jeb.i(dgc.h(zebVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                jebVar4.o = gl.M(62.0f) + jebVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                jeb i26 = jeb.i(fg7.s1(zebVar.a).X1(Long.valueOf(zebVar.i1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                jebVar4.o = gl.M(62.0f) + jebVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M06 = fg7.s1(zebVar.a).M0(Long.valueOf(zebVar.i1.channel_id));
                    jeb jebVar8 = new jeb(3, true);
                    jebVar8.h = M06;
                    jebVar8.k = false;
                    jebVar8.n = true;
                    arrayList4.add(jebVar8);
                    z5 = ae2.V(M06);
                    jebVar4.o = gl.M(104.0f) + jebVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M07 = fg7.s1(zebVar.a).M0(Long.valueOf(zebVar.i1.chat_id));
                    jeb jebVar9 = new jeb(3, true);
                    jebVar9.h = M07;
                    jebVar9.k = false;
                    jebVar9.n = true;
                    arrayList4.add(jebVar9);
                    jebVar4.o = gl.M(104.0f) + jebVar4.o;
                    z5 = false;
                    z4 = false;
                }
                jeb g = jeb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                jebVar4.o = gl.M(12.0f) + jebVar4.o;
                if (z4) {
                    String M08 = ue6.M0(zebVar.A1 ? 2131744258 : 2131744154, null);
                    jeb jebVar10 = new jeb(8, false);
                    jebVar10.e = M08;
                    arrayList4.add(jebVar10);
                    jebVar4.o = gl.M(40.0f) + jebVar4.o;
                }
                if (z4 || zebVar.B1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    jeb h = jeb.h(4, zebVar.l1, zebVar.D1 == 4);
                    arrayList4.add(h);
                    jebVar4.o = gl.M(56.0f) + jebVar4.o;
                    if (zebVar.l1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = zebVar.k1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = fg7.s1(zebVar.a).X1((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = fg7.s1(zebVar.a).X1((Long) arrayList11.get(0));
                        }
                    }
                    jeb h2 = jeb.h(2, arrayList12.size(), zebVar.D1 == 2);
                    arrayList4.add(h2);
                    jebVar4.o = gl.M(56.0f) + jebVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = fg7.s1(zebVar.a).X1((Long) arrayList12.get(0));
                    }
                    ArrayList C0 = zebVar.C0();
                    jeb h3 = jeb.h(1, C0.size(), zebVar.D1 == 1);
                    arrayList4.add(h3);
                    jebVar4.o = gl.M(56.0f) + jebVar4.o;
                    if (C0.size() == 1 && (C0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) C0.get(0);
                    }
                    jeb h4 = jeb.h(3, zebVar.p1, zebVar.D1 == 3);
                    arrayList4.add(h4);
                    jebVar4.o = gl.M(56.0f) + jebVar4.o;
                    if (zebVar.p1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = zebVar.o1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = fg7.s1(zebVar.a).X1((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = fg7.s1(zebVar.a).X1((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = fg7.s1(zebVar.a).O1().N;
                    boolean z12 = zebVar.A1;
                    arrayList4.add(jeb.g(gl.O2(i27 <= 0 ? ue6.M0(z12 ? 2131744269 : 2131744360, null) : ue6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), etb.Xc, 0, new keb(this, (byte) 3), zebVar.H0)));
                    jebVar4.o = gl.M(80.0f) + jebVar4.o;
                }
                if (!zebVar.P1) {
                    if (zebVar.A1 && !zebVar.B1) {
                        if (zebVar.w1) {
                            arrayList4.add(jeb.b(ue6.M0(2131748540, null), "", 5));
                            jebVar4.o = gl.M(50.0f) + jebVar4.o;
                            arrayList4.add(jeb.b(ue6.M0(2131748546, null), "", 6));
                            jebVar4.o = gl.M(50.0f) + jebVar4.o;
                            arrayList4.add(jeb.g(null));
                            jebVar4.o = gl.M(12.0f) + jebVar4.o;
                        } else {
                            arrayList4.add(jeb.b(ue6.M0(2131748545, null), "", 5));
                            jebVar4.o = gl.M(50.0f) + jebVar4.o;
                            arrayList4.add(jeb.g(ue6.M0(2131748544, null)));
                            jebVar4.o = gl.M(30.0f) + jebVar4.o;
                        }
                    }
                    if (zebVar.A1) {
                        String M09 = ue6.M0(2131744271, null);
                        boolean z13 = zebVar.r1;
                        jeb jebVar11 = new jeb(7, false);
                        jebVar11.c = (byte) 2;
                        jebVar11.e = M09;
                        jebVar11.k = z13;
                        arrayList4.add(jebVar11);
                        jebVar4.o = gl.M(50.0f) + jebVar4.o;
                    }
                    if (!zebVar.B1) {
                        String M010 = ue6.M0(2131744373, null);
                        boolean z14 = zebVar.s1;
                        jeb jebVar12 = new jeb(7, false);
                        jebVar12.c = (byte) 0;
                        jebVar12.e = M010;
                        jebVar12.k = z14;
                        arrayList4.add(jebVar12);
                        jebVar4.o = gl.M(50.0f) + jebVar4.o;
                    }
                    if (!zebVar.A1 && !zebVar.B1) {
                        String M011 = ue6.M0(z4 ? 2131744299 : z5 ? 2131744298 : 2131744293, null);
                        boolean z15 = zebVar.t1;
                        jeb jebVar13 = new jeb(7, false);
                        jebVar13.c = (byte) 1;
                        jebVar13.e = M011;
                        jebVar13.k = z15;
                        arrayList4.add(jebVar13);
                        jebVar4.o = gl.M(50.0f) + jebVar4.o;
                    }
                }
                z6 = zebVar.A1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || zebVar.B1) {
                    arrayList4.add(jeb.g(null));
                    jebVar4.o = gl.M(12.0f) + jebVar4.o;
                } else if (!zebVar.P1 && zebVar.u1 && zebVar.S1 != null) {
                    if (z6) {
                        G3 = ue6.M0(z4 ? 2131744264 : z5 ? 2131744266 : 2131744265, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = zebVar.G1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = ue6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(jeb.g(G3));
                    jebVar4.o = gl.M(f2) + jebVar4.o;
                }
                if (zebVar.t1 || zebVar.A1 || zebVar.B1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = zebVar.i1;
                    long m = inputPeer2 != null ? bh3.m(inputPeer2) : dgc.h(zebVar.a).e();
                    fg7.s1(zebVar.a).O1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(ue6.M0(2131744430, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                yab b = fg7.s1(zebVar.a).O1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(ue6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(jeb.b(ue6.M0(2131744452, null), sb, 1));
                    jebVar4.o = gl.M(50.0f) + jebVar4.o;
                }
                if (!zebVar.P1 && ((!zebVar.u1 || zebVar.S1 == null) && !(z8 = zebVar.A1) && !zebVar.B1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = zebVar.G1;
                        G2 = ue6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = ue6.M0(z4 ? 2131744264 : z7 ? 2131744266 : 2131744265, null);
                    }
                    arrayList4.add(jeb.g(G2));
                    jebVar4.o = gl.M(f2) + jebVar4.o;
                }
                if (zebVar.t1 && zebVar.u1 && zebVar.S1 != null) {
                    String M012 = ue6.M0(2131744317, null);
                    BitmapDrawable bitmapDrawable = zebVar.R1;
                    jeb jebVar14 = new jeb(9, false);
                    jebVar14.e = M012;
                    jebVar14.d = bitmapDrawable;
                    jebVar14.q = (byte) 0;
                    arrayList4.add(jebVar14);
                    jebVar4.o = gl.M(50.0f) + jebVar4.o;
                    arrayList4.add(jeb.g(ue6.M0(2131744316, null)));
                    jebVar4.o = gl.M(72.0f) + jebVar4.o;
                }
                if (zebVar.B1) {
                    arrayList4.add(jeb.b(ue6.M0(2131748540, null), "", 5));
                    jebVar4.o = gl.M(50.0f) + jebVar4.o;
                    arrayList4.add(jeb.g(null));
                    jebVar4.o = gl.M(52.0f) + jebVar4.o;
                }
                if (zebVar.A1 && zebVar.r1) {
                    String M013 = ue6.M0(2131748549, null);
                    jeb jebVar15 = new jeb(8, false);
                    jebVar15.e = M013;
                    arrayList4.add(jebVar15);
                    jebVar4.o = gl.M(40.0f) + jebVar4.o;
                    jeb jebVar16 = new jeb(10, false);
                    jebVar16.q = (byte) 8;
                    arrayList4.add(jebVar16);
                    jebVar4.o = gl.M(75.0f) + jebVar4.o;
                    arrayList4.add(jeb.g(ue6.M0(2131748547, null)));
                    jebVar4.o = gl.M(50.0f) + jebVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            jeb g2 = jeb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            jebVar4.o = gl.M(12.0f) + jebVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!zebVar.P1) {
            }
            z6 = zebVar.A1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(jeb.g(null));
            jebVar4.o = gl.M(12.0f) + jebVar4.o;
            if (zebVar.t1) {
            }
            z7 = z5;
            if (!zebVar.P1) {
                if (z8) {
                }
                arrayList4.add(jeb.g(G2));
                jebVar4.o = gl.M(f2) + jebVar4.o;
            }
            if (zebVar.t1) {
                String M0122 = ue6.M0(2131744317, null);
                BitmapDrawable bitmapDrawable2 = zebVar.R1;
                jeb jebVar142 = new jeb(9, false);
                jebVar142.e = M0122;
                jebVar142.d = bitmapDrawable2;
                jebVar142.q = (byte) 0;
                arrayList4.add(jebVar142);
                jebVar4.o = gl.M(50.0f) + jebVar4.o;
                arrayList4.add(jeb.g(ue6.M0(2131744316, null)));
                jebVar4.o = gl.M(72.0f) + jebVar4.o;
            }
            if (zebVar.B1) {
            }
            if (zebVar.A1) {
                String M0132 = ue6.M0(2131748549, null);
                jeb jebVar152 = new jeb(8, false);
                jebVar152.e = M0132;
                arrayList4.add(jebVar152);
                jebVar4.o = gl.M(40.0f) + jebVar4.o;
                jeb jebVar162 = new jeb(10, false);
                jebVar162.q = (byte) 8;
                arrayList4.add(jebVar162);
                jebVar4.o = gl.M(75.0f) + jebVar4.o;
                arrayList4.add(jeb.g(ue6.M0(2131748547, null)));
                jebVar4.o = gl.M(50.0f) + jebVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!zebVar.P1) {
        }
        z6 = zebVar.A1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(jeb.g(null));
        jebVar4.o = gl.M(12.0f) + jebVar4.o;
        if (zebVar.t1) {
        }
        z7 = z5;
        if (!zebVar.P1) {
        }
        if (zebVar.t1) {
        }
        if (zebVar.B1) {
        }
        if (zebVar.A1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.J);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        pebVar = this.n;
        if (pebVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        m85 m85Var = this.E;
        if (m85Var == null) {
            return;
        }
        byte b = 0;
        if (zeb.H0(this.c, this.d).size() > 0) {
            m85Var.a(ue6.M0(2131743272, null), new meb(this, b));
            return;
        }
        if (z) {
            m85Var.setRightText(null);
            return;
        }
        ri riVar = m85Var.b;
        riVar.c(null, false, true);
        riVar.setOnClickListener(null);
        riVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        neb nebVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet H0 = zeb.H0(this.c, this.d);
        int i = this.a;
        zeb zebVar = this.a0;
        if (i == 3) {
            zebVar.p1 = H0.size();
        } else if (i == 4) {
            zebVar.l1 = H0.size();
        }
        fg7 s1 = fg7.s1(zebVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            nebVar = this.y;
            ArrayList arrayList4 = nebVar.e;
            arrayList = nebVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            zf5 zf5Var = (zf5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(zf5Var.getUid()))) {
                arrayList2.add(zf5Var);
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
                        zf5 zf5Var2 = new zf5(getContext(), X1, null, true, zebVar.H0);
                        zf5Var2.setOnClickListener(this);
                        arrayList3.add(zf5Var2);
                    }
                } else if (((zf5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        w7a w7aVar = nebVar.d;
        ArrayList arrayList5 = w7aVar.e;
        ArrayList arrayList6 = w7aVar.d;
        ArrayList arrayList7 = w7aVar.f;
        web webVar = (web) w7aVar.n;
        webVar.I = true;
        ArrayList arrayList8 = webVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = w7aVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((zf5) arrayList2.get(i4)).setOnClickListener(null);
        }
        w7aVar.c();
        if (z) {
            w7aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            w7aVar.b = animatorSet;
            animatorSet.addListener(new veb(w7aVar, arrayList2, objArr == true ? 1 : 0));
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
                zf5 zf5Var3 = (zf5) arrayList2.get(i5);
                arrayList5.add(zf5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(zf5Var3, (Property<zf5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(zf5Var3, (Property<zf5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(zf5Var3, (Property<zf5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                zf5 zf5Var4 = (zf5) arrayList3.get(i6);
                arrayList6.add(zf5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(zf5Var4, (Property<zf5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(zf5Var4, (Property<zf5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(zf5Var4, (Property<zf5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                w7aVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            w7aVar.b = null;
            w7aVar.c = false;
            webVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            w7aVar.addView((View) arrayList3.get(i8));
        }
        w7aVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        neb nebVar = this.y;
        if (z || this.V || getTranslationX() != 0.0f) {
            this.O = false;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            nebVar.setTranslationY(c);
        } else if (!this.O || Math.abs(this.P - c) > 1.0f) {
            this.O = true;
            ValueAnimator valueAnimator2 = this.Q;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.Q = null;
            }
            float translationY = nebVar.getTranslationY();
            this.P = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new nia(this, (byte) 22));
            this.Q.addListener(new za9((Object) this, (byte) 29));
            this.Q.setInterpolator(new LinearInterpolator());
            this.Q.setDuration(180L);
            this.Q.start();
        }
        boolean z3 = this.G;
        j38 j38Var = this.F;
        if (!z3) {
            j38Var.setVisibility(8);
            return;
        }
        j38Var.setVisibility(0);
        float f = -j38Var.getHeight();
        int i = 0;
        while (true) {
            ub9 ub9Var = this.f;
            if (i >= ub9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = ub9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.R != z2) {
            this.R = z2;
            ((qd0) j38Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        j38Var.setTranslationY(Math.max(gl.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = zeb.T1;
        or7.f(this.a0.a).b(this, or7.T);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        neb nebVar = this.y;
        if (!nebVar.e.contains(view)) {
            return;
        }
        zf5 zf5Var = (zf5) view;
        if (!zf5Var.E) {
            zf5 zf5Var2 = nebVar.f;
            if (zf5Var2 != null) {
                zf5Var2.a();
                nebVar.f = null;
            }
            nebVar.f = zf5Var;
            zf5Var.b();
            return;
        }
        nebVar.f = null;
        w7a w7aVar = nebVar.d;
        web webVar = (web) w7aVar.n;
        webVar.I = true;
        webVar.e.remove(zf5Var);
        zf5Var.setOnClickListener(null);
        w7aVar.c();
        w7aVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        w7aVar.b = animatorSet;
        animatorSet.addListener(new ki8((Object) w7aVar, (Object) zf5Var, (byte) 18));
        ArrayList arrayList = w7aVar.h;
        arrayList.clear();
        arrayList.add(zf5Var);
        ArrayList arrayList2 = w7aVar.d;
        arrayList2.clear();
        w7aVar.e.clear();
        arrayList2.add(zf5Var);
        ArrayList arrayList3 = w7aVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(zf5Var, (Property<zf5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(zf5Var, (Property<zf5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(zf5Var, (Property<zf5, Float>) View.ALPHA, 1.0f, 0.0f));
        w7aVar.requestLayout();
        long uid = zf5Var.getUid();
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
        int i = zeb.T1;
        or7.f(this.a0.a).n(this, or7.T);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = zeb.T1;
        zeb zebVar = this.a0;
        int i4 = zebVar.e;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, gl.m + (this.a == 0 ? 0 : gl.M(56.0f)), 0, 0);
        boolean z = this.W;
        boolean z2 = zebVar.d;
        seb sebVar = this.r;
        ub9 ub9Var = this.f;
        if (z != z2) {
            float c = c();
            if (zebVar.d && c + Math.min(gl.M(150.0f), this.y.L) > ub9Var.getPaddingTop()) {
                c86 c86Var = new c86(getContext(), 2, 0.7f);
                c86Var.a = 1;
                c86Var.p = -gl.M(56.0f);
                this.h.v0(c86Var);
            }
            int i5 = this.a;
            boolean z3 = zebVar.d;
            View view = this.s;
            if (i5 == 0) {
                sebVar.setTranslationY(z3 ? this.U : 0.0f);
                view.setTranslationY(zebVar.d ? this.U : 0.0f);
            } else {
                int i6 = this.U;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = sebVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    sebVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                sebVar.d = ofFloat;
                ofFloat.addUpdateListener(new qeb(sebVar, (byte) 1));
                sebVar.d.addListener(new reb(sebVar, b));
                sebVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = sebVar.d;
                q53 q53Var = gb.w;
                valueAnimator2.setInterpolator(q53Var);
                sebVar.d.start();
                view.setTranslationY(zebVar.d ? this.U : -r5);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(q53Var).withEndAction(new keb(this, b)).start();
            }
            this.W = zebVar.d;
        }
        ub9Var.setPadding(0, 0, 0, sebVar.getMeasuredHeight());
    }
}
