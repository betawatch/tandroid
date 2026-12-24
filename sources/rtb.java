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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class rtb extends FrameLayout implements View.OnClickListener, f38 {
    public final vh5 H;
    public final vf8 I;
    public boolean J;
    public ef K;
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
    public final mv6 b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public final HashMap d;
    public final /* synthetic */ wtb d0;
    public final FrameLayout e;
    public final uo9 f;
    public final di6 h;
    public final ntb n;
    public final ptb r;
    public final View s;
    public final f81 w;
    public final f81 x;
    public final ltb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rtb(wtb wtbVar, Context context) {
        super(context);
        this.d0 = wtbVar;
        this.b = new mv6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.V = -1;
        int i = wtb.W1;
        vh5 vh5Var = new vh5(context, wtbVar.K0);
        this.H = vh5Var;
        ltb ltbVar = new ltb(this, context, wtbVar.K0, new itb(this, (byte) 4));
        this.y = ltbVar;
        int i2 = l8c.b5;
        n9c.h(i2, wtbVar.K0, ltbVar);
        ltbVar.setOnSearchTextChange(new jtb(this, (byte) 3));
        vf8 vf8Var = new vf8(context, wtbVar.K0);
        this.I = vf8Var;
        vf8Var.h = new itb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, cn.M(56.0f) + cn.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, mgf.e(-1, -1, j38.D1));
        uo9 uo9Var = new uo9(context, wtbVar.K0);
        this.f = uo9Var;
        uo9Var.setClipToPadding(false);
        uo9Var.setTranslateSelector(true);
        byte b = 2;
        ntb ntbVar = new ntb(this, context, wtbVar.K0, ltbVar, new xm8(wtbVar, b));
        this.n = ntbVar;
        uo9Var.setAdapter(ntbVar);
        ntbVar.h = uo9Var;
        di6 di6Var = new di6();
        this.h = di6Var;
        uo9Var.setLayoutManager(di6Var);
        uo9Var.setOnScrollListener(new e92(this, b));
        uo9Var.setOnItemClickListener(new l9a((Object) this, (Object) context, (byte) 10));
        frameLayout.addView(uo9Var, mgf.c(-1.0f, -1));
        mtb mtbVar = new mtb(this);
        mtbVar.n(350L);
        mtbVar.o(m93.h);
        mtbVar.C = false;
        mtbVar.m = false;
        uo9Var.setItemAnimator(mtbVar);
        frameLayout.addView(ltbVar, mgf.e(-1, -2, 55));
        frameLayout.addView(vh5Var, mgf.e(-1, 32, 55));
        addView(vf8Var, mgf.e(-1, -2, 55));
        ptb ptbVar = new ptb(this, context);
        this.r = ptbVar;
        ptbVar.setClickable(true);
        ptbVar.setOrientation(1);
        ptbVar.setPadding(cn.M(10.0f) + wtbVar.v0, cn.M(10.0f), cn.M(10.0f) + wtbVar.v0, cn.M(10.0f));
        n9c.h(i2, wtbVar.K0, ptbVar);
        f81 f81Var = new f81(wtbVar.K0, context, true);
        this.w = f81Var;
        f81Var.setOnClickListener(new ktb(this, (byte) 1));
        f81Var.f();
        ptbVar.addView(f81Var, mgf.r(-1, 48, 87));
        f81 f81Var2 = new f81(wtbVar.K0, context, false);
        this.x = f81Var2;
        f81Var2.setOnClickListener(new ktb(this, b));
        f81Var2.f();
        ptbVar.addView(f81Var2, mgf.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        n9c.h(i2, wtbVar.K0, view);
        addView(view, mgf.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(ptbVar, mgf.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = cn.M3(uwc.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || dg9.t(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = cn.M3(uwc.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || dg9.t(" ", str, lowerCase2)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList = user.usernames;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.TL_username tL_username = arrayList.get(i);
                    if (tL_username.active && cn.M3(tL_username.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String lowerCase3 = cn.M3(chat.title).toLowerCase();
            if (lowerCase3.startsWith(str) || dg9.t(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = cn.M3(hh2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || dg9.t(" ", str, lowerCase4)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
            if (arrayList2 != null) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                    if (tL_username2.active && cn.M3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = wtb.W1;
            arrayList.addAll(pq7.v1(this.d0.a).R1().L);
            int i2 = 0;
            while (true) {
                mv6 mv6Var = this.b;
                if (i2 >= mv6Var.m()) {
                    break;
                }
                long j = mv6Var.j(i2);
                if (!((Boolean) mv6Var.n(i2)).booleanValue()) {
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
        wtb wtbVar = this.d0;
        if (i == 4) {
            arrayList.addAll(wtbVar.m1);
            hashMap.putAll(wtbVar.n1);
        } else if (i == 5) {
            arrayList.addAll(wtbVar.C1);
        } else if (i == 1) {
            int i2 = wtb.W1;
            ArrayList D0 = wtbVar.D0();
            for (int i3 = 0; i3 < D0.size(); i3 = ide.f(i3, 1, ((TLRPC.User) D0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(wtbVar.p1);
        } else if (i == 3) {
            arrayList.addAll(wtbVar.q1);
            hashMap.putAll(wtbVar.r1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        ltb ltbVar = this.y;
        ltbVar.setText("");
        ltbVar.setVisibility(i == 0 ? 8 : 0);
        ltbVar.P = true;
        this.M = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        uo9 uo9Var = this.f;
        if (i4 != 0) {
            uo9Var.B0(0);
        }
        uo9Var.requestLayout();
        this.V = -1;
    }

    public final float c() {
        int i = 0;
        float f = -y50.d(150.0f, Math.min(cn.M(150.0f), this.y.O), 0);
        while (true) {
            uo9 uo9Var = this.f;
            if (i >= uo9Var.getChildCount()) {
                return f;
            }
            View childAt = uo9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        ef efVar;
        if (i != j38.V || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (efVar = this.K) == null || this.L != chatFull.id) {
            return;
        }
        efVar.b(350L);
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
        wtb wtbVar = this.d0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = wtb.W1;
                TLRPC.User a2 = pq7.v1(wtbVar.a).a2(Long.valueOf(j2));
                if (a2 != null && !uwc.D(a2) && !a2.bot && a2.id != 777000 && j2 != 0) {
                    if (!z || a2.contact) {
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
            int i5 = wtb.W1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wtbVar.K0, context);
            alertDialog$Builder.a.X = xo6.M0(2131743985, null);
            j19.z(null, 2131752532, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = wtb.W1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wtbVar.K0, context2);
        alertDialog$Builder2.a.X = xo6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(xo6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new mv0((Object) this, j, (Object) arrayList, (byte) 10));
        j19.z(null, 2131752532, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        wtb wtbVar = this.d0;
        f81 f81Var = this.x;
        int i2 = 0;
        f81 f81Var2 = this.w;
        if (i == 0) {
            f81Var2.setShowZero(false);
            f81Var2.setEnabled(true);
            f81Var2.c(0, z);
            if (wtbVar.E1) {
                f81Var2.i(xo6.M0(2131744001, null), z, true);
            } else if (wtbVar.S1) {
                f81Var2.i(xo6.M0(2131744001, null), z, true);
            } else {
                int i3 = wtbVar.B1;
                if (i3 == 1) {
                    f81Var2.i(xo6.M0(wtbVar.D1 ? 2131744066 : 2131744005, null), z, true);
                } else {
                    f81Var2.i(xo6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            f81Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            f81Var2.setShowZero(false);
            f81Var2.setEnabled(true);
            f81Var2.i(xo6.M0(2131744000, null), z, true);
            f81Var2.c(arrayList.size(), z);
            f81Var.setVisibility(8);
            return;
        }
        ptb ptbVar = this.r;
        if (i == 3) {
            int size = wtb.I0(arrayList, this.d).size();
            wtbVar.s1 = size;
            f81Var2.i(xo6.M0(2131744001, null), z, true);
            f81Var2.setShowZero(false);
            ptbVar.a(size <= 0, z);
            f81Var2.c(size, z);
            f81Var2.setEnabled(size > 0);
            f81Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            f81Var2.setShowZero(false);
            f81Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                f81Var2.i(xo6.M0(2131744001, null), z, true);
                f81Var2.c(0, z);
            } else {
                f81Var2.i(xo6.M0(2131744006, null), z, true);
                f81Var2.c(arrayList.size(), z);
            }
            f81Var.setVisibility(8);
            return;
        }
        if (i == 5) {
            f81Var2.setShowZero(true);
            f81Var2.setEnabled(!arrayList.isEmpty());
            f81Var2.c(arrayList.size(), z);
            f81Var.setVisibility(8);
            return;
        }
        if (i != 6) {
            if (i == 4) {
                int size2 = wtb.I0(wtbVar.m1, wtbVar.n1).size();
                wtbVar.o1 = size2;
                f81Var2.i(xo6.M0(2131744001, null), z, true);
                f81Var2.setShowZero(false);
                ptbVar.a(false, z);
                f81Var2.c(size2, z);
                f81Var2.setEnabled(true);
                f81Var.setVisibility(8);
                return;
            }
            return;
        }
        f81Var2.setShowZero(false);
        f81Var2.setEnabled(true);
        f81Var2.i(xo6.M0(2131744000, null), z, true);
        int i4 = wtb.W1;
        upb R1 = pq7.v1(wtbVar.a).R1();
        if (!R1.O) {
            while (true) {
                mv6 mv6Var = this.b;
                if (i2 >= mv6Var.m()) {
                    break;
                }
                long j = mv6Var.j(i2);
                ((Boolean) mv6Var.n(i2)).getClass();
                R1.L.contains(Long.valueOf(j));
                i2++;
            }
        } else {
            f81Var2.c(arrayList.size(), z);
        }
        f81Var.setVisibility(8);
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int U;
        wtb wtbVar = this.d0;
        ArrayList arrayList2 = wtbVar.C1;
        HashMap hashMap = wtbVar.r1;
        ArrayList arrayList3 = wtbVar.q1;
        ArrayList arrayList4 = wtbVar.p1;
        HashMap hashMap2 = wtbVar.n1;
        ArrayList arrayList5 = wtbVar.m1;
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
        if (this.a == 3 && (wtbVar.G1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.V;
                if (i2 != -1) {
                    wtbVar.G1 = i2;
                }
            } else {
                this.V = wtbVar.G1;
                wtbVar.G1 = 3;
            }
        }
        HashSet I0 = wtb.I0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.P;
            if (i3 >= arrayList.size()) {
                break;
            }
            htb htbVar = (htb) arrayList.get(i3);
            if (htbVar != null) {
                byte b = htbVar.i;
                if (b > 0) {
                    htbVar.k = wtbVar.G1 == b;
                    htbVar.l = false;
                } else {
                    TLRPC.User user = htbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        htbVar.k = contains;
                        htbVar.l = !contains && I0.contains(Long.valueOf(htbVar.g.id));
                    } else {
                        TLRPC.Chat chat = htbVar.h;
                        if (chat != null) {
                            htbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            htbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            uo9 uo9Var = this.f;
            if (i4 >= uo9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = uo9Var.getChildAt(i4);
            if ((childAt instanceof vtb) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                htb htbVar2 = (htb) arrayList.get(U);
                vtb vtbVar = (vtb) childAt;
                vtbVar.c(htbVar2.k || htbVar2.l, z);
                TLRPC.Chat chat2 = htbVar2.h;
                if (chat2 != null) {
                    vtbVar.b(z, wtbVar.F0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (htbVar2.l && !htbVar2.k) {
                        r8 = 0.5f;
                    }
                    vtbVar.b(z, r8);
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
        ntb ntbVar;
        boolean z2;
        boolean z3;
        float f;
        ArrayList arrayList;
        TLRPC.User a2;
        TLRPC.Chat N0;
        int i;
        ArrayList arrayList2;
        int i2;
        TLRPC.Chat N02;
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
        vh5 vh5Var = this.H;
        wtb wtbVar = this.d0;
        if (i3 != 0) {
            vf8 vf8Var = this.I;
            if (i3 == 1) {
                vf8Var.e(xo6.M0(2131744020, null));
                vf8Var.d(true);
                ((ag0) vf8Var.e).c(false, 0.0f);
                arrayList4.add(htb.d());
                arrayList4.add(htb.c());
                arrayList4.size();
                arrayList4.add(htb.e());
                arrayList4.add(htb.f());
                M2 = cn.M(56.0f) + 0.0f + cn.M(150.0f) + cn.M(32.0f);
                vh5Var.setText(xo6.M0(2131744021, null));
                i(z);
                this.J = true;
            } else if (i3 == 2) {
                vf8Var.e(xo6.M0(2131744015, null));
                vf8Var.d(true);
                ((ag0) vf8Var.e).c(false, 0.0f);
                arrayList4.add(htb.d());
                arrayList4.add(htb.c());
                arrayList4.size();
                arrayList4.add(htb.e());
                arrayList4.add(htb.f());
                M2 = cn.M(56.0f) + 0.0f + cn.M(150.0f) + cn.M(32.0f);
                vh5Var.setText(xo6.M0(2131744016, null));
                i(z);
                this.J = true;
            } else if (i3 == 3) {
                vf8Var.e(xo6.M0(2131744013, null));
                vf8Var.d(true);
                ((ag0) vf8Var.e).c(false, 0.0f);
                arrayList4.add(htb.d());
                arrayList4.add(htb.c());
                arrayList4.size();
                arrayList4.add(htb.e());
                arrayList4.add(htb.f());
                M2 = cn.M(56.0f) + 0.0f + cn.M(150.0f) + cn.M(32.0f);
                vh5Var.setText(xo6.M0(2131744014, null));
                i(z);
                this.J = true;
            } else if (i3 == 5) {
                vf8Var.e(xo6.M0(2131744024, null));
                vf8Var.d(wtbVar.H1);
                ((ag0) vf8Var.e).c(false, 0.0f);
                arrayList4.add(htb.d());
                arrayList4.add(htb.c());
                arrayList4.size();
                arrayList4.add(htb.e());
                arrayList4.add(htb.f());
                M2 = cn.M(56.0f) + 0.0f + cn.M(150.0f) + cn.M(32.0f);
                vh5Var.setText(xo6.M0(2131744025, null));
                i(z);
                this.J = true;
            } else if (i3 == 6) {
                vf8Var.e(xo6.M0(2131744022, null));
                vf8Var.d(true);
                ((ag0) vf8Var.e).c(false, 0.0f);
                arrayList4.add(htb.d());
                arrayList4.add(htb.c());
                arrayList4.size();
                arrayList4.add(htb.e());
                arrayList4.add(htb.f());
                M2 = cn.M(56.0f) + 0.0f + cn.M(150.0f) + cn.M(32.0f);
                vh5Var.setText(xo6.M0(2131744023, null));
                i(z);
                this.J = true;
            } else if (i3 == 4) {
                vf8Var.e(xo6.M0(2131744017, null));
                vf8Var.d(true);
                ((ag0) vf8Var.e).c(false, 0.0f);
                arrayList4.add(htb.d());
                arrayList4.add(htb.c());
                arrayList4.size();
                arrayList4.add(htb.e());
                arrayList4.add(htb.f());
                M = cn.M(56.0f) + 0.0f + cn.M(150.0f) + cn.M(32.0f);
                vh5Var.setText(xo6.M0(2131744018, null));
                i(z);
                this.J = true;
                boolean isEmpty = TextUtils.isEmpty(this.M);
                if (this.a != 0) {
                    String lowerCase = cn.M3(this.M).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = wtb.W1;
                        arrayList = new ArrayList();
                        pq7 v1 = pq7.v1(wtbVar.a);
                        ArrayList arrayList5 = v1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (v1.x(dialog)) {
                                boolean D = km3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User a22 = v1.a2(Long.valueOf(j));
                                    if (a22 != null && !a22.bot && a22.id != 777000 && !uwc.D(a22)) {
                                        arrayList.add(a22);
                                    }
                                } else if (km3.y(j) && (N02 = v1.N0(Long.valueOf(-dialog.id))) != null && !hh2.c0(N02)) {
                                    arrayList.add(N02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = wtbVar.R1 && (i4 == 3 || i4 == 6);
                        pq7 v12 = pq7.v1(wtbVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = v12.y;
                        ConcurrentHashMap concurrentHashMap = j03.r(wtbVar.a).j0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (wtbVar.T1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                j03.r(wtbVar.a).A(0L, false);
                            }
                            wtbVar.T1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (km3.D(dialog2.id)) {
                                TLRPC.User a23 = v12.a2(Long.valueOf(dialog2.id));
                                if (a23 != null && !a23.bot && a23.id != 777000 && !uwc.D(a23) && !a23.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(a23.id)) != null))) {
                                    hashMap.put(Long.valueOf(a23.id), Boolean.TRUE);
                                    arrayList6.add(a23);
                                }
                            } else if (z3 && km3.y(dialog2.id) && (N0 = v12.N0(Long.valueOf(-dialog2.id))) != null && !hh2.V(N0)) {
                                hashMap.put(Long.valueOf(-N0.id), Boolean.TRUE);
                                arrayList6.add(N0);
                            }
                            i7++;
                            z9 = z11;
                        }
                        if (concurrentHashMap != null) {
                            Iterator it = concurrentHashMap.entrySet().iterator();
                            while (it.hasNext()) {
                                Long l = (Long) ((Map.Entry) it.next()).getKey();
                                l.getClass();
                                if (!hashMap.containsKey(l) && (a2 = v12.a2(l)) != null && !a2.bot && a2.id != 777000 && !uwc.D(a2)) {
                                    arrayList6.add(a2);
                                    hashMap.put(Long.valueOf(a2.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet I0 = wtb.I0(arrayList8, hashMap2);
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
                                htb i13 = htb.i(user, contains, !contains && I0.contains(Long.valueOf(user.id)));
                                int i14 = this.a;
                                i13.m = i14 == 2 || i14 == 4;
                                arrayList4.add(i13);
                                f += cn.M(56.0f);
                                i10 = i12 + 1;
                                i2 = i11;
                            } else {
                                int i15 = i9;
                                int i16 = i10;
                                if (tLObject2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                                    boolean containsKey = hashMap2.containsKey(Long.valueOf(chat.id));
                                    i2 = i15;
                                    htb htbVar = new htb(3, true);
                                    htbVar.h = chat;
                                    htbVar.k = containsKey;
                                    int i17 = this.a;
                                    htbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(htbVar);
                                    f += cn.M(56.0f);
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
                                htb i19 = htb.i(user2, contains2, !contains2 && I0.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += cn.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                htb htbVar2 = new htb(3, true);
                                htbVar2.h = chat2;
                                htbVar2.k = containsKey2;
                                int i21 = this.a;
                                htbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(htbVar2);
                                f += cn.M(56.0f);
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
                            arrayList4.add(new htb(5, false));
                            f += cn.M(150.0f);
                        }
                        uo9 uo9Var = this.f;
                        float measuredHeight = (uo9Var != null ? ((uo9Var.getMeasuredHeight() - uo9Var.getPaddingTop()) - uo9Var.getPaddingBottom()) + (wtbVar.d ? this.a0 : 0) : ((cn.q.y - cn.M(56.0f)) - cn.n) - cn.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            htb htbVar3 = new htb(-1, false);
                            htbVar3.p = (int) measuredHeight;
                            arrayList4.add(htbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                ntbVar = this.n;
                if (ntbVar != null) {
                    if (!z || wtbVar.G1 == 0) {
                        ntbVar.f();
                    } else {
                        ntbVar.E(arrayList3, arrayList4);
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
            ntbVar = this.n;
            if (ntbVar != null) {
            }
            this.e.invalidate();
        }
        this.J = false;
        vh5Var.setVisibility(8);
        int i22 = wtb.W1;
        int i23 = wtbVar.a;
        ArrayList arrayList10 = wtbVar.q1;
        ArrayList arrayList11 = wtbVar.m1;
        HashSet hashSet = wtbVar.t1;
        ArrayList arrayList12 = wtbVar.p1;
        ArrayList arrayList13 = pq7.v1(i23).R1().T;
        htb htbVar4 = new htb(-1, false);
        htbVar4.o = 24;
        arrayList4.add(htbVar4);
        if (wtbVar.E1) {
            String M0 = xo6.M0(2131748425, null);
            htb htbVar5 = new htb(11, false);
            htbVar5.e = M0;
            arrayList4.add(htbVar5);
            htbVar4.o = cn.M(72.0f) + htbVar4.o;
        } else if (wtbVar.y1 && (wtbVar.S1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M02 = wtbVar.S1 ? xo6.M0(2131744019, null) : xo6.M0(wtbVar.D1 ? 2131744067 : 2131744008, null);
            if (wtbVar.D1) {
                G = xo6.M0(2131744068, null);
            } else {
                int i24 = wtbVar.J1;
                G = i24 != Integer.MAX_VALUE ? xo6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : xo6.M0(2131744011, null);
            }
            htb htbVar6 = new htb(4, false);
            htbVar6.e = M02;
            htbVar6.f = G;
            arrayList4.add(htbVar6);
            htbVar4.o = cn.M(72.0f) + htbVar4.o;
        } else {
            String M03 = xo6.M0(wtbVar.D1 ? 2131744065 : 2131743965, null);
            htb htbVar7 = new htb(8, false);
            htbVar7.e = M03;
            arrayList4.add(htbVar7);
            htbVar4.o = cn.M(50.0f) + htbVar4.o;
            TLRPC.InputPeer inputPeer = wtbVar.l1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                htb i25 = htb.i(hwc.h(wtbVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                htbVar4.o = cn.M(62.0f) + htbVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                htb i26 = htb.i(pq7.v1(wtbVar.a).a2(Long.valueOf(wtbVar.l1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                htbVar4.o = cn.M(62.0f) + htbVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat N03 = pq7.v1(wtbVar.a).N0(Long.valueOf(wtbVar.l1.channel_id));
                    htb htbVar8 = new htb(3, true);
                    htbVar8.h = N03;
                    htbVar8.k = false;
                    htbVar8.n = true;
                    arrayList4.add(htbVar8);
                    z5 = hh2.V(N03);
                    htbVar4.o = cn.M(104.0f) + htbVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat N04 = pq7.v1(wtbVar.a).N0(Long.valueOf(wtbVar.l1.chat_id));
                    htb htbVar9 = new htb(3, true);
                    htbVar9.h = N04;
                    htbVar9.k = false;
                    htbVar9.n = true;
                    arrayList4.add(htbVar9);
                    htbVar4.o = cn.M(104.0f) + htbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                htb g = htb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                htbVar4.o = cn.M(12.0f) + htbVar4.o;
                if (z4) {
                    String M04 = xo6.M0(wtbVar.D1 ? 2131744064 : 2131743960, null);
                    htb htbVar10 = new htb(8, false);
                    htbVar10.e = M04;
                    arrayList4.add(htbVar10);
                    htbVar4.o = cn.M(40.0f) + htbVar4.o;
                }
                if (z4 || wtbVar.E1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    htb h = htb.h(4, wtbVar.o1, wtbVar.G1 == 4);
                    arrayList4.add(h);
                    htbVar4.o = cn.M(56.0f) + htbVar4.o;
                    if (wtbVar.o1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = wtbVar.n1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = pq7.v1(wtbVar.a).a2((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = pq7.v1(wtbVar.a).a2((Long) arrayList11.get(0));
                        }
                    }
                    htb h2 = htb.h(2, arrayList12.size(), wtbVar.G1 == 2);
                    arrayList4.add(h2);
                    htbVar4.o = cn.M(56.0f) + htbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = pq7.v1(wtbVar.a).a2((Long) arrayList12.get(0));
                    }
                    ArrayList D0 = wtbVar.D0();
                    htb h3 = htb.h(1, D0.size(), wtbVar.G1 == 1);
                    arrayList4.add(h3);
                    htbVar4.o = cn.M(56.0f) + htbVar4.o;
                    if (D0.size() == 1 && (D0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) D0.get(0);
                    }
                    htb h4 = htb.h(3, wtbVar.s1, wtbVar.G1 == 3);
                    arrayList4.add(h4);
                    htbVar4.o = cn.M(56.0f) + htbVar4.o;
                    if (wtbVar.s1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = wtbVar.r1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = pq7.v1(wtbVar.a).a2((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = pq7.v1(wtbVar.a).a2((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = pq7.v1(wtbVar.a).R1().N;
                    boolean z12 = wtbVar.D1;
                    arrayList4.add(htb.g(cn.R2(i27 <= 0 ? xo6.M0(z12 ? 2131744075 : 2131744166, null) : xo6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), l8c.Rc, 0, new itb(this, (byte) 3), wtbVar.K0)));
                    htbVar4.o = cn.M(80.0f) + htbVar4.o;
                }
                if (!wtbVar.S1) {
                    if (wtbVar.D1 && !wtbVar.E1) {
                        if (wtbVar.z1) {
                            arrayList4.add(htb.b(xo6.M0(2131748433, null), "", 5));
                            htbVar4.o = cn.M(50.0f) + htbVar4.o;
                            arrayList4.add(htb.b(xo6.M0(2131748439, null), "", 6));
                            htbVar4.o = cn.M(50.0f) + htbVar4.o;
                            arrayList4.add(htb.g(null));
                            htbVar4.o = cn.M(12.0f) + htbVar4.o;
                        } else {
                            arrayList4.add(htb.b(xo6.M0(2131748438, null), "", 5));
                            htbVar4.o = cn.M(50.0f) + htbVar4.o;
                            arrayList4.add(htb.g(xo6.M0(2131748437, null)));
                            htbVar4.o = cn.M(30.0f) + htbVar4.o;
                        }
                    }
                    if (wtbVar.D1) {
                        String M05 = xo6.M0(2131744077, null);
                        boolean z13 = wtbVar.u1;
                        htb htbVar11 = new htb(7, false);
                        htbVar11.c = (byte) 2;
                        htbVar11.e = M05;
                        htbVar11.k = z13;
                        arrayList4.add(htbVar11);
                        htbVar4.o = cn.M(50.0f) + htbVar4.o;
                    }
                    if (!wtbVar.E1) {
                        String M06 = xo6.M0(2131744179, null);
                        boolean z14 = wtbVar.v1;
                        htb htbVar12 = new htb(7, false);
                        htbVar12.c = (byte) 0;
                        htbVar12.e = M06;
                        htbVar12.k = z14;
                        arrayList4.add(htbVar12);
                        htbVar4.o = cn.M(50.0f) + htbVar4.o;
                    }
                    if (!wtbVar.D1 && !wtbVar.E1) {
                        String M07 = xo6.M0(z4 ? 2131744105 : z5 ? 2131744104 : 2131744099, null);
                        boolean z15 = wtbVar.w1;
                        htb htbVar13 = new htb(7, false);
                        htbVar13.c = (byte) 1;
                        htbVar13.e = M07;
                        htbVar13.k = z15;
                        arrayList4.add(htbVar13);
                        htbVar4.o = cn.M(50.0f) + htbVar4.o;
                    }
                }
                z6 = wtbVar.D1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || wtbVar.E1) {
                    arrayList4.add(htb.g(null));
                    htbVar4.o = cn.M(12.0f) + htbVar4.o;
                } else if (!wtbVar.S1 && wtbVar.x1 && wtbVar.V1 != null) {
                    if (z6) {
                        G3 = xo6.M0(z4 ? 2131744070 : z5 ? 2131744072 : 2131744071, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = wtbVar.J1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = xo6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(htb.g(G3));
                    htbVar4.o = cn.M(f2) + htbVar4.o;
                }
                if (wtbVar.w1 || wtbVar.D1 || wtbVar.E1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = wtbVar.l1;
                    long m = inputPeer2 != null ? km3.m(inputPeer2) : hwc.h(wtbVar.a).e();
                    pq7.v1(wtbVar.a).R1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(xo6.M0(2131744236, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                npb b = pq7.v1(wtbVar.a).R1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(xo6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(htb.b(xo6.M0(2131744258, null), sb, 1));
                    htbVar4.o = cn.M(50.0f) + htbVar4.o;
                }
                if (!wtbVar.S1 && ((!wtbVar.x1 || wtbVar.V1 == null) && !(z8 = wtbVar.D1) && !wtbVar.E1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = wtbVar.J1;
                        G2 = xo6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = xo6.M0(z4 ? 2131744070 : z7 ? 2131744072 : 2131744071, null);
                    }
                    arrayList4.add(htb.g(G2));
                    htbVar4.o = cn.M(f2) + htbVar4.o;
                }
                if (wtbVar.w1 && wtbVar.x1 && wtbVar.V1 != null) {
                    String M08 = xo6.M0(2131744123, null);
                    BitmapDrawable bitmapDrawable = wtbVar.U1;
                    htb htbVar14 = new htb(9, false);
                    htbVar14.e = M08;
                    htbVar14.d = bitmapDrawable;
                    htbVar14.q = (byte) 0;
                    arrayList4.add(htbVar14);
                    htbVar4.o = cn.M(50.0f) + htbVar4.o;
                    arrayList4.add(htb.g(xo6.M0(2131744122, null)));
                    htbVar4.o = cn.M(72.0f) + htbVar4.o;
                }
                if (wtbVar.E1) {
                    arrayList4.add(htb.b(xo6.M0(2131748433, null), "", 5));
                    htbVar4.o = cn.M(50.0f) + htbVar4.o;
                    arrayList4.add(htb.g(null));
                    htbVar4.o = cn.M(52.0f) + htbVar4.o;
                }
                if (wtbVar.D1 && wtbVar.u1) {
                    String M09 = xo6.M0(2131748442, null);
                    htb htbVar15 = new htb(8, false);
                    htbVar15.e = M09;
                    arrayList4.add(htbVar15);
                    htbVar4.o = cn.M(40.0f) + htbVar4.o;
                    htb htbVar16 = new htb(10, false);
                    htbVar16.q = (byte) 8;
                    arrayList4.add(htbVar16);
                    htbVar4.o = cn.M(75.0f) + htbVar4.o;
                    arrayList4.add(htb.g(xo6.M0(2131748440, null)));
                    htbVar4.o = cn.M(50.0f) + htbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            htb g2 = htb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            htbVar4.o = cn.M(12.0f) + htbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!wtbVar.S1) {
            }
            z6 = wtbVar.D1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(htb.g(null));
            htbVar4.o = cn.M(12.0f) + htbVar4.o;
            if (wtbVar.w1) {
            }
            z7 = z5;
            if (!wtbVar.S1) {
                if (z8) {
                }
                arrayList4.add(htb.g(G2));
                htbVar4.o = cn.M(f2) + htbVar4.o;
            }
            if (wtbVar.w1) {
                String M082 = xo6.M0(2131744123, null);
                BitmapDrawable bitmapDrawable2 = wtbVar.U1;
                htb htbVar142 = new htb(9, false);
                htbVar142.e = M082;
                htbVar142.d = bitmapDrawable2;
                htbVar142.q = (byte) 0;
                arrayList4.add(htbVar142);
                htbVar4.o = cn.M(50.0f) + htbVar4.o;
                arrayList4.add(htb.g(xo6.M0(2131744122, null)));
                htbVar4.o = cn.M(72.0f) + htbVar4.o;
            }
            if (wtbVar.E1) {
            }
            if (wtbVar.D1) {
                String M092 = xo6.M0(2131748442, null);
                htb htbVar152 = new htb(8, false);
                htbVar152.e = M092;
                arrayList4.add(htbVar152);
                htbVar4.o = cn.M(40.0f) + htbVar4.o;
                htb htbVar162 = new htb(10, false);
                htbVar162.q = (byte) 8;
                arrayList4.add(htbVar162);
                htbVar4.o = cn.M(75.0f) + htbVar4.o;
                arrayList4.add(htb.g(xo6.M0(2131748440, null)));
                htbVar4.o = cn.M(50.0f) + htbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!wtbVar.S1) {
        }
        z6 = wtbVar.D1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(htb.g(null));
        htbVar4.o = cn.M(12.0f) + htbVar4.o;
        if (wtbVar.w1) {
        }
        z7 = z5;
        if (!wtbVar.S1) {
        }
        if (wtbVar.w1) {
        }
        if (wtbVar.E1) {
        }
        if (wtbVar.D1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.M);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        ntbVar = this.n;
        if (ntbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        vh5 vh5Var = this.H;
        if (vh5Var == null) {
            return;
        }
        byte b = 0;
        if (wtb.I0(this.c, this.d).size() > 0) {
            vh5Var.a(xo6.M0(2131743076, null), new ktb(this, b));
            return;
        }
        if (z) {
            vh5Var.setRightText(null);
            return;
        }
        nk nkVar = vh5Var.b;
        nkVar.c(null, false, true);
        nkVar.setOnClickListener(null);
        nkVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        ltb ltbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet I0 = wtb.I0(this.c, this.d);
        int i = this.a;
        wtb wtbVar = this.d0;
        if (i == 3) {
            wtbVar.s1 = I0.size();
        } else if (i == 4) {
            wtbVar.o1 = I0.size();
        }
        pq7 v1 = pq7.v1(wtbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            ltbVar = this.y;
            ArrayList arrayList4 = ltbVar.e;
            arrayList = ltbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            lp5 lp5Var = (lp5) arrayList.get(i2);
            if (!I0.contains(Long.valueOf(lp5Var.getUid()))) {
                arrayList2.add(lp5Var);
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
                    Object a2 = longValue >= 0 ? v1.a2(l) : v1.N0(l);
                    if (a2 != null) {
                        lp5 lp5Var2 = new lp5(getContext(), a2, null, true, wtbVar.K0);
                        lp5Var2.setOnClickListener(this);
                        arrayList3.add(lp5Var2);
                    }
                } else if (((lp5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        nla nlaVar = ltbVar.d;
        ArrayList arrayList5 = nlaVar.e;
        ArrayList arrayList6 = nlaVar.d;
        ArrayList arrayList7 = nlaVar.f;
        ttb ttbVar = (ttb) nlaVar.n;
        ttbVar.L = true;
        ArrayList arrayList8 = ttbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = nlaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((lp5) arrayList2.get(i4)).setOnClickListener(null);
        }
        nlaVar.c();
        if (z) {
            nlaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            nlaVar.b = animatorSet;
            animatorSet.addListener(new stb(nlaVar, arrayList2, objArr == true ? 1 : 0));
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
                lp5 lp5Var3 = (lp5) arrayList2.get(i5);
                arrayList5.add(lp5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(lp5Var3, (Property<lp5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(lp5Var3, (Property<lp5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(lp5Var3, (Property<lp5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                lp5 lp5Var4 = (lp5) arrayList3.get(i6);
                arrayList6.add(lp5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(lp5Var4, (Property<lp5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(lp5Var4, (Property<lp5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(lp5Var4, (Property<lp5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                nlaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            nlaVar.b = null;
            nlaVar.c = false;
            ttbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            nlaVar.addView((View) arrayList3.get(i8));
        }
        nlaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.Q;
        byte b = 8;
        boolean z2 = false;
        byte b2 = 1;
        ltb ltbVar = this.y;
        if (z || this.b0 || getTranslationX() != 0.0f) {
            this.R = false;
            ValueAnimator valueAnimator = this.T;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.T = null;
            }
            ltbVar.setTranslationY(c);
        } else if (!this.R || Math.abs(this.S - c) > 1.0f) {
            this.R = true;
            ValueAnimator valueAnimator2 = this.T;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.T = null;
            }
            float translationY = ltbVar.getTranslationY();
            this.S = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.T = ofFloat;
            ofFloat.addUpdateListener(new usb(this, b2));
            this.T.addListener(new qib(this, b));
            this.T.setInterpolator(new LinearInterpolator());
            this.T.setDuration(180L);
            this.T.start();
        }
        boolean z3 = this.J;
        vf8 vf8Var = this.I;
        if (!z3) {
            vf8Var.setVisibility(8);
            return;
        }
        vf8Var.setVisibility(0);
        float f = -vf8Var.getHeight();
        int i = 0;
        while (true) {
            uo9 uo9Var = this.f;
            if (i >= uo9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = uo9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.U != z2) {
            this.U = z2;
            ((ag0) vf8Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        vf8Var.setTranslationY(Math.max(cn.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = wtb.W1;
        j38.f(this.d0.a).b(this, j38.V);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ltb ltbVar = this.y;
        if (!ltbVar.e.contains(view)) {
            return;
        }
        lp5 lp5Var = (lp5) view;
        if (!lp5Var.H) {
            lp5 lp5Var2 = ltbVar.f;
            if (lp5Var2 != null) {
                lp5Var2.a();
                ltbVar.f = null;
            }
            ltbVar.f = lp5Var;
            lp5Var.b();
            return;
        }
        ltbVar.f = null;
        nla nlaVar = ltbVar.d;
        ttb ttbVar = (ttb) nlaVar.n;
        ttbVar.L = true;
        ttbVar.e.remove(lp5Var);
        lp5Var.setOnClickListener(null);
        nlaVar.c();
        nlaVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        nlaVar.b = animatorSet;
        animatorSet.addListener(new fh8((Object) nlaVar, (Object) lp5Var, (byte) 20));
        ArrayList arrayList = nlaVar.h;
        arrayList.clear();
        arrayList.add(lp5Var);
        ArrayList arrayList2 = nlaVar.d;
        arrayList2.clear();
        nlaVar.e.clear();
        arrayList2.add(lp5Var);
        ArrayList arrayList3 = nlaVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(lp5Var, (Property<lp5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(lp5Var, (Property<lp5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(lp5Var, (Property<lp5, Float>) View.ALPHA, 1.0f, 0.0f));
        nlaVar.requestLayout();
        long uid = lp5Var.getUid();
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
        int i = wtb.W1;
        j38.f(this.d0.a).n(this, j38.V);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = wtb.W1;
        wtb wtbVar = this.d0;
        int i4 = wtbVar.e;
        if (i4 > 0) {
            this.a0 = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, cn.m + (this.a == 0 ? 0 : cn.M(56.0f)), 0, 0);
        boolean z = this.c0;
        boolean z2 = wtbVar.d;
        ptb ptbVar = this.r;
        uo9 uo9Var = this.f;
        if (z != z2) {
            float c = c();
            if (wtbVar.d && c + Math.min(cn.M(150.0f), this.y.O) > uo9Var.getPaddingTop()) {
                fi6 fi6Var = new fi6(getContext(), 2, 0.7f);
                fi6Var.a = 1;
                fi6Var.p = -cn.M(56.0f);
                this.h.v0(fi6Var);
            }
            int i5 = this.a;
            boolean z3 = wtbVar.d;
            View view = this.s;
            if (i5 == 0) {
                ptbVar.setTranslationY(z3 ? this.a0 : 0.0f);
                view.setTranslationY(wtbVar.d ? this.a0 : 0.0f);
            } else {
                int i6 = this.a0;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = ptbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    ptbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                ptbVar.d = ofFloat;
                ofFloat.addUpdateListener(new otb(ptbVar, (byte) 1));
                ptbVar.d.addListener(new qib(ptbVar, (byte) 9));
                ptbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = ptbVar.d;
                m93 m93Var = kb.w;
                valueAnimator2.setInterpolator(m93Var);
                ptbVar.d.start();
                view.setTranslationY(wtbVar.d ? this.a0 : -r5);
                this.b0 = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(m93Var).withEndAction(new itb(this, b)).start();
            }
            this.c0 = wtbVar.d;
        }
        uo9Var.setPadding(0, 0, 0, ptbVar.getMeasuredHeight());
    }
}
