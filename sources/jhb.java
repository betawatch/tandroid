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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class jhb extends FrameLayout implements View.OnClickListener, ut7 {
    public final w95 E;
    public final q58 F;
    public boolean G;
    public wd H;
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
    public final /* synthetic */ ohb a0;
    public final qm6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final ce9 f;
    public final l96 h;
    public final fhb n;
    public final hhb r;
    public final View s;
    public final g61 w;
    public final g61 x;
    public final dhb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jhb(ohb ohbVar, Context context) {
        super(context);
        this.a0 = ohbVar;
        this.b = new qm6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = ohb.T1;
        w95 w95Var = new w95(context, ohbVar.H0);
        this.E = w95Var;
        dhb dhbVar = new dhb(this, context, ohbVar.H0, new ahb(this, (byte) 4));
        this.y = dhbVar;
        int i2 = svb.h5;
        qwb.h(i2, ohbVar.H0, dhbVar);
        dhbVar.setOnSearchTextChange(new bhb(this, (byte) 3));
        q58 q58Var = new q58(context, ohbVar.H0);
        this.F = q58Var;
        q58Var.h = new ahb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, ul.M(56.0f) + ul.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, n0f.e(-1, -1, yt7.D1));
        ce9 ce9Var = new ce9(context, ohbVar.H0);
        this.f = ce9Var;
        ce9Var.setClipToPadding(false);
        ce9Var.setTranslateSelector(true);
        byte b = 2;
        fhb fhbVar = new fhb(this, context, ohbVar.H0, dhbVar, new rc8(ohbVar, b));
        this.n = fhbVar;
        ce9Var.setAdapter(fhbVar);
        fhbVar.h = ce9Var;
        l96 l96Var = new l96();
        this.h = l96Var;
        ce9Var.setLayoutManager(l96Var);
        ce9Var.setOnScrollListener(new d72(this, b));
        ce9Var.setOnItemClickListener(new b7a(this, context, (byte) 7));
        frameLayout.addView(ce9Var, n0f.c(-1.0f, -1));
        ehb ehbVar = new ehb(this);
        ehbVar.n(350L);
        ehbVar.o(n63.h);
        ehbVar.C = false;
        ehbVar.m = false;
        ce9Var.setItemAnimator(ehbVar);
        frameLayout.addView(dhbVar, n0f.e(-1, -2, 55));
        frameLayout.addView(w95Var, n0f.e(-1, 32, 55));
        addView(q58Var, n0f.e(-1, -2, 55));
        hhb hhbVar = new hhb(this, context);
        this.r = hhbVar;
        hhbVar.setClickable(true);
        hhbVar.setOrientation(1);
        hhbVar.setPadding(ul.M(10.0f) + ohbVar.s0, ul.M(10.0f), ul.M(10.0f) + ohbVar.s0, ul.M(10.0f));
        qwb.h(i2, ohbVar.H0, hhbVar);
        g61 g61Var = new g61(ohbVar.H0, context, true);
        this.w = g61Var;
        g61Var.setOnClickListener(new chb(this, (byte) 1));
        g61Var.f();
        hhbVar.addView(g61Var, n0f.r(-1, 48, 87));
        g61 g61Var2 = new g61(ohbVar.H0, context, false);
        this.x = g61Var2;
        g61Var2.setOnClickListener(new chb(this, b));
        g61Var2.f();
        hhbVar.addView(g61Var2, n0f.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        qwb.h(i2, ohbVar.H0, view);
        addView(view, n0f.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(hhbVar, n0f.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = ul.K3(ijc.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || to9.t(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = ul.K3(ijc.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || to9.t(" ", str, lowerCase2)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList = user.usernames;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.TL_username tL_username = arrayList.get(i);
                    if (tL_username.active && ul.K3(tL_username.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String lowerCase3 = ul.K3(chat.title).toLowerCase();
            if (lowerCase3.startsWith(str) || to9.t(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = ul.K3(se2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || to9.t(" ", str, lowerCase4)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
            if (arrayList2 != null) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                    if (tL_username2.active && ul.K3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = ohb.T1;
            arrayList.addAll(qh7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                qm6 qm6Var = this.b;
                if (i2 >= qm6Var.m()) {
                    break;
                }
                long j = qm6Var.j(i2);
                if (!((Boolean) qm6Var.n(i2)).booleanValue()) {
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
        ohb ohbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(ohbVar.j1);
            hashMap.putAll(ohbVar.k1);
        } else if (i == 5) {
            arrayList.addAll(ohbVar.z1);
        } else if (i == 1) {
            int i2 = ohb.T1;
            ArrayList C0 = ohbVar.C0();
            for (int i3 = 0; i3 < C0.size(); i3 = o7f.c(i3, 1, ((TLRPC.User) C0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(ohbVar.m1);
        } else if (i == 3) {
            arrayList.addAll(ohbVar.n1);
            hashMap.putAll(ohbVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        dhb dhbVar = this.y;
        dhbVar.setText("");
        dhbVar.setVisibility(i == 0 ? 8 : 0);
        dhbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        ce9 ce9Var = this.f;
        if (i4 != 0) {
            ce9Var.z0(0);
        }
        ce9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -f10.d(150.0f, Math.min(ul.M(150.0f), this.y.L), 0);
        while (true) {
            ce9 ce9Var = this.f;
            if (i >= ce9Var.getChildCount()) {
                return f;
            }
            View childAt = ce9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        wd wdVar;
        if (i != yt7.V || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (wdVar = this.H) == null || this.I != chatFull.id) {
            return;
        }
        wdVar.d(350L);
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
        ohb ohbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = ohb.T1;
                TLRPC.User X1 = qh7.s1(ohbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !ijc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
            int i5 = ohb.T1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ohbVar.H0, context);
            alertDialog$Builder.a.U = fg6.M0(2131744134, null);
            er8.y(null, 2131752563, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = ohb.T1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ohbVar.H0, context2);
        alertDialog$Builder2.a.U = fg6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(fg6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new tt0((Object) this, j, (Object) arrayList, (byte) 10));
        er8.y(null, 2131752563, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        ohb ohbVar = this.a0;
        g61 g61Var = this.x;
        int i2 = 0;
        g61 g61Var2 = this.w;
        if (i == 0) {
            g61Var2.setShowZero(false);
            g61Var2.setEnabled(true);
            g61Var2.c(0, z);
            if (ohbVar.B1) {
                g61Var2.i(fg6.M0(2131744150, null), z, true);
            } else if (ohbVar.P1) {
                g61Var2.i(fg6.M0(2131744150, null), z, true);
            } else {
                int i3 = ohbVar.y1;
                if (i3 == 1) {
                    g61Var2.i(fg6.M0(ohbVar.A1 ? 2131744215 : 2131744154, null), z, true);
                } else {
                    g61Var2.i(fg6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            g61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            g61Var2.setShowZero(false);
            g61Var2.setEnabled(true);
            g61Var2.i(fg6.M0(2131744149, null), z, true);
            g61Var2.c(arrayList.size(), z);
            g61Var.setVisibility(8);
            return;
        }
        hhb hhbVar = this.r;
        if (i == 3) {
            int size = ohb.H0(arrayList, this.d).size();
            ohbVar.p1 = size;
            g61Var2.i(fg6.M0(2131744150, null), z, true);
            g61Var2.setShowZero(false);
            hhbVar.a(size <= 0, z);
            g61Var2.c(size, z);
            g61Var2.setEnabled(size > 0);
            g61Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            g61Var2.setShowZero(false);
            g61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                g61Var2.i(fg6.M0(2131744150, null), z, true);
                g61Var2.c(0, z);
            } else {
                g61Var2.i(fg6.M0(2131744155, null), z, true);
                g61Var2.c(arrayList.size(), z);
            }
            g61Var.setVisibility(8);
            return;
        }
        if (i == 5) {
            g61Var2.setShowZero(true);
            g61Var2.setEnabled(!arrayList.isEmpty());
            g61Var2.c(arrayList.size(), z);
            g61Var.setVisibility(8);
            return;
        }
        if (i != 6) {
            if (i == 4) {
                int size2 = ohb.H0(ohbVar.j1, ohbVar.k1).size();
                ohbVar.l1 = size2;
                g61Var2.i(fg6.M0(2131744150, null), z, true);
                g61Var2.setShowZero(false);
                hhbVar.a(false, z);
                g61Var2.c(size2, z);
                g61Var2.setEnabled(true);
                g61Var.setVisibility(8);
                return;
            }
            return;
        }
        g61Var2.setShowZero(false);
        g61Var2.setEnabled(true);
        g61Var2.i(fg6.M0(2131744149, null), z, true);
        int i4 = ohb.T1;
        vdb O1 = qh7.s1(ohbVar.a).O1();
        if (!O1.O) {
            while (true) {
                qm6 qm6Var = this.b;
                if (i2 >= qm6Var.m()) {
                    break;
                }
                long j = qm6Var.j(i2);
                ((Boolean) qm6Var.n(i2)).getClass();
                O1.L.contains(Long.valueOf(j));
                i2++;
            }
        } else {
            g61Var2.c(arrayList.size(), z);
        }
        g61Var.setVisibility(8);
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int S;
        ohb ohbVar = this.a0;
        ArrayList arrayList2 = ohbVar.z1;
        HashMap hashMap = ohbVar.o1;
        ArrayList arrayList3 = ohbVar.n1;
        ArrayList arrayList4 = ohbVar.m1;
        HashMap hashMap2 = ohbVar.k1;
        ArrayList arrayList5 = ohbVar.j1;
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
        if (this.a == 3 && (ohbVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    ohbVar.D1 = i2;
                }
            } else {
                this.S = ohbVar.D1;
                ohbVar.D1 = 3;
            }
        }
        HashSet H0 = ohb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            if (i3 >= arrayList.size()) {
                break;
            }
            zgb zgbVar = (zgb) arrayList.get(i3);
            if (zgbVar != null) {
                byte b = zgbVar.i;
                if (b > 0) {
                    zgbVar.k = ohbVar.D1 == b;
                    zgbVar.l = false;
                } else {
                    TLRPC.User user = zgbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        zgbVar.k = contains;
                        zgbVar.l = !contains && H0.contains(Long.valueOf(zgbVar.g.id));
                    } else {
                        TLRPC.Chat chat = zgbVar.h;
                        if (chat != null) {
                            zgbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            zgbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            ce9 ce9Var = this.f;
            if (i4 >= ce9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = ce9Var.getChildAt(i4);
            if ((childAt instanceof nhb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                zgb zgbVar2 = (zgb) arrayList.get(S);
                nhb nhbVar = (nhb) childAt;
                nhbVar.c(zgbVar2.k || zgbVar2.l, z);
                TLRPC.Chat chat2 = zgbVar2.h;
                if (chat2 != null) {
                    nhbVar.b(z, ohbVar.E0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (zgbVar2.l && !zgbVar2.k) {
                        r8 = 0.5f;
                    }
                    nhbVar.b(z, r8);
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
        fhb fhbVar;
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
        w95 w95Var = this.E;
        ohb ohbVar = this.a0;
        if (i3 != 0) {
            q58 q58Var = this.F;
            if (i3 == 1) {
                q58Var.e(fg6.M0(2131744169, null));
                q58Var.d(true);
                ((je0) q58Var.e).c(false, 0.0f);
                arrayList4.add(zgb.d());
                arrayList4.add(zgb.c());
                arrayList4.size();
                arrayList4.add(zgb.e());
                arrayList4.add(zgb.f());
                M2 = ul.M(56.0f) + 0.0f + ul.M(150.0f) + ul.M(32.0f);
                w95Var.setText(fg6.M0(2131744170, null));
                i(z);
                this.G = true;
            } else if (i3 == 2) {
                q58Var.e(fg6.M0(2131744164, null));
                q58Var.d(true);
                ((je0) q58Var.e).c(false, 0.0f);
                arrayList4.add(zgb.d());
                arrayList4.add(zgb.c());
                arrayList4.size();
                arrayList4.add(zgb.e());
                arrayList4.add(zgb.f());
                M2 = ul.M(56.0f) + 0.0f + ul.M(150.0f) + ul.M(32.0f);
                w95Var.setText(fg6.M0(2131744165, null));
                i(z);
                this.G = true;
            } else if (i3 == 3) {
                q58Var.e(fg6.M0(2131744162, null));
                q58Var.d(true);
                ((je0) q58Var.e).c(false, 0.0f);
                arrayList4.add(zgb.d());
                arrayList4.add(zgb.c());
                arrayList4.size();
                arrayList4.add(zgb.e());
                arrayList4.add(zgb.f());
                M2 = ul.M(56.0f) + 0.0f + ul.M(150.0f) + ul.M(32.0f);
                w95Var.setText(fg6.M0(2131744163, null));
                i(z);
                this.G = true;
            } else if (i3 == 5) {
                q58Var.e(fg6.M0(2131744173, null));
                q58Var.d(ohbVar.E1);
                ((je0) q58Var.e).c(false, 0.0f);
                arrayList4.add(zgb.d());
                arrayList4.add(zgb.c());
                arrayList4.size();
                arrayList4.add(zgb.e());
                arrayList4.add(zgb.f());
                M2 = ul.M(56.0f) + 0.0f + ul.M(150.0f) + ul.M(32.0f);
                w95Var.setText(fg6.M0(2131744174, null));
                i(z);
                this.G = true;
            } else if (i3 == 6) {
                q58Var.e(fg6.M0(2131744171, null));
                q58Var.d(true);
                ((je0) q58Var.e).c(false, 0.0f);
                arrayList4.add(zgb.d());
                arrayList4.add(zgb.c());
                arrayList4.size();
                arrayList4.add(zgb.e());
                arrayList4.add(zgb.f());
                M2 = ul.M(56.0f) + 0.0f + ul.M(150.0f) + ul.M(32.0f);
                w95Var.setText(fg6.M0(2131744172, null));
                i(z);
                this.G = true;
            } else if (i3 == 4) {
                q58Var.e(fg6.M0(2131744166, null));
                q58Var.d(true);
                ((je0) q58Var.e).c(false, 0.0f);
                arrayList4.add(zgb.d());
                arrayList4.add(zgb.c());
                arrayList4.size();
                arrayList4.add(zgb.e());
                arrayList4.add(zgb.f());
                M = ul.M(56.0f) + 0.0f + ul.M(150.0f) + ul.M(32.0f);
                w95Var.setText(fg6.M0(2131744167, null));
                i(z);
                this.G = true;
                boolean isEmpty = TextUtils.isEmpty(this.J);
                if (this.a != 0) {
                    String lowerCase = ul.K3(this.J).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = ohb.T1;
                        arrayList = new ArrayList();
                        qh7 s1 = qh7.s1(ohbVar.a);
                        ArrayList arrayList5 = s1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (s1.x(dialog)) {
                                boolean D = ai3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User X12 = s1.X1(Long.valueOf(j));
                                    if (X12 != null && !X12.bot && X12.id != 777000 && !ijc.D(X12)) {
                                        arrayList.add(X12);
                                    }
                                } else if (ai3.y(j) && (M02 = s1.M0(Long.valueOf(-dialog.id))) != null && !se2.c0(M02)) {
                                    arrayList.add(M02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = ohbVar.O1 && (i4 == 3 || i4 == 6);
                        qh7 s12 = qh7.s1(ohbVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = s12.y;
                        ConcurrentHashMap concurrentHashMap = nx2.r(ohbVar.a).g0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (ohbVar.Q1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                nx2.r(ohbVar.a).A(0L, false);
                            }
                            ohbVar.Q1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (ai3.D(dialog2.id)) {
                                TLRPC.User X13 = s12.X1(Long.valueOf(dialog2.id));
                                if (X13 != null && !X13.bot && X13.id != 777000 && !ijc.D(X13) && !X13.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(X13.id)) != null))) {
                                    hashMap.put(Long.valueOf(X13.id), Boolean.TRUE);
                                    arrayList6.add(X13);
                                }
                            } else if (z3 && ai3.y(dialog2.id) && (M0 = s12.M0(Long.valueOf(-dialog2.id))) != null && !se2.V(M0)) {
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
                                if (!hashMap.containsKey(l) && (X1 = s12.X1(l)) != null && !X1.bot && X1.id != 777000 && !ijc.D(X1)) {
                                    arrayList6.add(X1);
                                    hashMap.put(Long.valueOf(X1.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet H0 = ohb.H0(arrayList8, hashMap2);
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
                                zgb i13 = zgb.i(user, contains, !contains && H0.contains(Long.valueOf(user.id)));
                                int i14 = this.a;
                                i13.m = i14 == 2 || i14 == 4;
                                arrayList4.add(i13);
                                f += ul.M(56.0f);
                                i10 = i12 + 1;
                                i2 = i11;
                            } else {
                                int i15 = i9;
                                int i16 = i10;
                                if (tLObject2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                                    boolean containsKey = hashMap2.containsKey(Long.valueOf(chat.id));
                                    i2 = i15;
                                    zgb zgbVar = new zgb(3, true);
                                    zgbVar.h = chat;
                                    zgbVar.k = containsKey;
                                    int i17 = this.a;
                                    zgbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(zgbVar);
                                    f += ul.M(56.0f);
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
                                zgb i19 = zgb.i(user2, contains2, !contains2 && H0.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += ul.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                zgb zgbVar2 = new zgb(3, true);
                                zgbVar2.h = chat2;
                                zgbVar2.k = containsKey2;
                                int i21 = this.a;
                                zgbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(zgbVar2);
                                f += ul.M(56.0f);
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
                            arrayList4.add(new zgb(5, false));
                            f += ul.M(150.0f);
                        }
                        ce9 ce9Var = this.f;
                        float measuredHeight = (ce9Var != null ? ((ce9Var.getMeasuredHeight() - ce9Var.getPaddingTop()) - ce9Var.getPaddingBottom()) + (ohbVar.d ? this.U : 0) : ((ul.q.y - ul.M(56.0f)) - ul.n) - ul.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            zgb zgbVar3 = new zgb(-1, false);
                            zgbVar3.p = (int) measuredHeight;
                            arrayList4.add(zgbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                fhbVar = this.n;
                if (fhbVar != null) {
                    if (!z || ohbVar.D1 == 0) {
                        fhbVar.f();
                    } else {
                        fhbVar.E(arrayList3, arrayList4);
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
            fhbVar = this.n;
            if (fhbVar != null) {
            }
            this.e.invalidate();
        }
        this.G = false;
        w95Var.setVisibility(8);
        int i22 = ohb.T1;
        int i23 = ohbVar.a;
        ArrayList arrayList10 = ohbVar.n1;
        ArrayList arrayList11 = ohbVar.j1;
        HashSet hashSet = ohbVar.q1;
        ArrayList arrayList12 = ohbVar.m1;
        ArrayList arrayList13 = qh7.s1(i23).O1().T;
        zgb zgbVar4 = new zgb(-1, false);
        zgbVar4.o = 24;
        arrayList4.add(zgbVar4);
        if (ohbVar.B1) {
            String M03 = fg6.M0(2131748533, null);
            zgb zgbVar5 = new zgb(11, false);
            zgbVar5.e = M03;
            arrayList4.add(zgbVar5);
            zgbVar4.o = ul.M(72.0f) + zgbVar4.o;
        } else if (ohbVar.v1 && (ohbVar.P1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M04 = ohbVar.P1 ? fg6.M0(2131744168, null) : fg6.M0(ohbVar.A1 ? 2131744216 : 2131744157, null);
            if (ohbVar.A1) {
                G = fg6.M0(2131744217, null);
            } else {
                int i24 = ohbVar.G1;
                G = i24 != Integer.MAX_VALUE ? fg6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : fg6.M0(2131744160, null);
            }
            zgb zgbVar6 = new zgb(4, false);
            zgbVar6.e = M04;
            zgbVar6.f = G;
            arrayList4.add(zgbVar6);
            zgbVar4.o = ul.M(72.0f) + zgbVar4.o;
        } else {
            String M05 = fg6.M0(ohbVar.A1 ? 2131744214 : 2131744114, null);
            zgb zgbVar7 = new zgb(8, false);
            zgbVar7.e = M05;
            arrayList4.add(zgbVar7);
            zgbVar4.o = ul.M(50.0f) + zgbVar4.o;
            TLRPC.InputPeer inputPeer = ohbVar.i1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                zgb i25 = zgb.i(uic.h(ohbVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                zgbVar4.o = ul.M(62.0f) + zgbVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                zgb i26 = zgb.i(qh7.s1(ohbVar.a).X1(Long.valueOf(ohbVar.i1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                zgbVar4.o = ul.M(62.0f) + zgbVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M06 = qh7.s1(ohbVar.a).M0(Long.valueOf(ohbVar.i1.channel_id));
                    zgb zgbVar8 = new zgb(3, true);
                    zgbVar8.h = M06;
                    zgbVar8.k = false;
                    zgbVar8.n = true;
                    arrayList4.add(zgbVar8);
                    z5 = se2.V(M06);
                    zgbVar4.o = ul.M(104.0f) + zgbVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M07 = qh7.s1(ohbVar.a).M0(Long.valueOf(ohbVar.i1.chat_id));
                    zgb zgbVar9 = new zgb(3, true);
                    zgbVar9.h = M07;
                    zgbVar9.k = false;
                    zgbVar9.n = true;
                    arrayList4.add(zgbVar9);
                    zgbVar4.o = ul.M(104.0f) + zgbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                zgb g = zgb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                zgbVar4.o = ul.M(12.0f) + zgbVar4.o;
                if (z4) {
                    String M08 = fg6.M0(ohbVar.A1 ? 2131744213 : 2131744109, null);
                    zgb zgbVar10 = new zgb(8, false);
                    zgbVar10.e = M08;
                    arrayList4.add(zgbVar10);
                    zgbVar4.o = ul.M(40.0f) + zgbVar4.o;
                }
                if (z4 || ohbVar.B1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    zgb h = zgb.h(4, ohbVar.l1, ohbVar.D1 == 4);
                    arrayList4.add(h);
                    zgbVar4.o = ul.M(56.0f) + zgbVar4.o;
                    if (ohbVar.l1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = ohbVar.k1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = qh7.s1(ohbVar.a).X1((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = qh7.s1(ohbVar.a).X1((Long) arrayList11.get(0));
                        }
                    }
                    zgb h2 = zgb.h(2, arrayList12.size(), ohbVar.D1 == 2);
                    arrayList4.add(h2);
                    zgbVar4.o = ul.M(56.0f) + zgbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = qh7.s1(ohbVar.a).X1((Long) arrayList12.get(0));
                    }
                    ArrayList C0 = ohbVar.C0();
                    zgb h3 = zgb.h(1, C0.size(), ohbVar.D1 == 1);
                    arrayList4.add(h3);
                    zgbVar4.o = ul.M(56.0f) + zgbVar4.o;
                    if (C0.size() == 1 && (C0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) C0.get(0);
                    }
                    zgb h4 = zgb.h(3, ohbVar.p1, ohbVar.D1 == 3);
                    arrayList4.add(h4);
                    zgbVar4.o = ul.M(56.0f) + zgbVar4.o;
                    if (ohbVar.p1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = ohbVar.o1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = qh7.s1(ohbVar.a).X1((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = qh7.s1(ohbVar.a).X1((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = qh7.s1(ohbVar.a).O1().N;
                    boolean z12 = ohbVar.A1;
                    arrayList4.add(zgb.g(ul.P2(i27 <= 0 ? fg6.M0(z12 ? 2131744224 : 2131744315, null) : fg6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), svb.Xc, 0, new ahb(this, (byte) 3), ohbVar.H0)));
                    zgbVar4.o = ul.M(80.0f) + zgbVar4.o;
                }
                if (!ohbVar.P1) {
                    if (ohbVar.A1 && !ohbVar.B1) {
                        if (ohbVar.w1) {
                            arrayList4.add(zgb.b(fg6.M0(2131748541, null), "", 5));
                            zgbVar4.o = ul.M(50.0f) + zgbVar4.o;
                            arrayList4.add(zgb.b(fg6.M0(2131748547, null), "", 6));
                            zgbVar4.o = ul.M(50.0f) + zgbVar4.o;
                            arrayList4.add(zgb.g(null));
                            zgbVar4.o = ul.M(12.0f) + zgbVar4.o;
                        } else {
                            arrayList4.add(zgb.b(fg6.M0(2131748546, null), "", 5));
                            zgbVar4.o = ul.M(50.0f) + zgbVar4.o;
                            arrayList4.add(zgb.g(fg6.M0(2131748545, null)));
                            zgbVar4.o = ul.M(30.0f) + zgbVar4.o;
                        }
                    }
                    if (ohbVar.A1) {
                        String M09 = fg6.M0(2131744226, null);
                        boolean z13 = ohbVar.r1;
                        zgb zgbVar11 = new zgb(7, false);
                        zgbVar11.c = (byte) 2;
                        zgbVar11.e = M09;
                        zgbVar11.k = z13;
                        arrayList4.add(zgbVar11);
                        zgbVar4.o = ul.M(50.0f) + zgbVar4.o;
                    }
                    if (!ohbVar.B1) {
                        String M010 = fg6.M0(2131744328, null);
                        boolean z14 = ohbVar.s1;
                        zgb zgbVar12 = new zgb(7, false);
                        zgbVar12.c = (byte) 0;
                        zgbVar12.e = M010;
                        zgbVar12.k = z14;
                        arrayList4.add(zgbVar12);
                        zgbVar4.o = ul.M(50.0f) + zgbVar4.o;
                    }
                    if (!ohbVar.A1 && !ohbVar.B1) {
                        String M011 = fg6.M0(z4 ? 2131744254 : z5 ? 2131744253 : 2131744248, null);
                        boolean z15 = ohbVar.t1;
                        zgb zgbVar13 = new zgb(7, false);
                        zgbVar13.c = (byte) 1;
                        zgbVar13.e = M011;
                        zgbVar13.k = z15;
                        arrayList4.add(zgbVar13);
                        zgbVar4.o = ul.M(50.0f) + zgbVar4.o;
                    }
                }
                z6 = ohbVar.A1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || ohbVar.B1) {
                    arrayList4.add(zgb.g(null));
                    zgbVar4.o = ul.M(12.0f) + zgbVar4.o;
                } else if (!ohbVar.P1 && ohbVar.u1 && ohbVar.S1 != null) {
                    if (z6) {
                        G3 = fg6.M0(z4 ? 2131744219 : z5 ? 2131744221 : 2131744220, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = ohbVar.G1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = fg6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(zgb.g(G3));
                    zgbVar4.o = ul.M(f2) + zgbVar4.o;
                }
                if (ohbVar.t1 || ohbVar.A1 || ohbVar.B1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = ohbVar.i1;
                    long m = inputPeer2 != null ? ai3.m(inputPeer2) : uic.h(ohbVar.a).e();
                    qh7.s1(ohbVar.a).O1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(fg6.M0(2131744385, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                pdb b = qh7.s1(ohbVar.a).O1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(fg6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(zgb.b(fg6.M0(2131744407, null), sb, 1));
                    zgbVar4.o = ul.M(50.0f) + zgbVar4.o;
                }
                if (!ohbVar.P1 && ((!ohbVar.u1 || ohbVar.S1 == null) && !(z8 = ohbVar.A1) && !ohbVar.B1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = ohbVar.G1;
                        G2 = fg6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = fg6.M0(z4 ? 2131744219 : z7 ? 2131744221 : 2131744220, null);
                    }
                    arrayList4.add(zgb.g(G2));
                    zgbVar4.o = ul.M(f2) + zgbVar4.o;
                }
                if (ohbVar.t1 && ohbVar.u1 && ohbVar.S1 != null) {
                    String M012 = fg6.M0(2131744272, null);
                    BitmapDrawable bitmapDrawable = ohbVar.R1;
                    zgb zgbVar14 = new zgb(9, false);
                    zgbVar14.e = M012;
                    zgbVar14.d = bitmapDrawable;
                    zgbVar14.q = (byte) 0;
                    arrayList4.add(zgbVar14);
                    zgbVar4.o = ul.M(50.0f) + zgbVar4.o;
                    arrayList4.add(zgb.g(fg6.M0(2131744271, null)));
                    zgbVar4.o = ul.M(72.0f) + zgbVar4.o;
                }
                if (ohbVar.B1) {
                    arrayList4.add(zgb.b(fg6.M0(2131748541, null), "", 5));
                    zgbVar4.o = ul.M(50.0f) + zgbVar4.o;
                    arrayList4.add(zgb.g(null));
                    zgbVar4.o = ul.M(52.0f) + zgbVar4.o;
                }
                if (ohbVar.A1 && ohbVar.r1) {
                    String M013 = fg6.M0(2131748550, null);
                    zgb zgbVar15 = new zgb(8, false);
                    zgbVar15.e = M013;
                    arrayList4.add(zgbVar15);
                    zgbVar4.o = ul.M(40.0f) + zgbVar4.o;
                    zgb zgbVar16 = new zgb(10, false);
                    zgbVar16.q = (byte) 8;
                    arrayList4.add(zgbVar16);
                    zgbVar4.o = ul.M(75.0f) + zgbVar4.o;
                    arrayList4.add(zgb.g(fg6.M0(2131748548, null)));
                    zgbVar4.o = ul.M(50.0f) + zgbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            zgb g2 = zgb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            zgbVar4.o = ul.M(12.0f) + zgbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!ohbVar.P1) {
            }
            z6 = ohbVar.A1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(zgb.g(null));
            zgbVar4.o = ul.M(12.0f) + zgbVar4.o;
            if (ohbVar.t1) {
            }
            z7 = z5;
            if (!ohbVar.P1) {
                if (z8) {
                }
                arrayList4.add(zgb.g(G2));
                zgbVar4.o = ul.M(f2) + zgbVar4.o;
            }
            if (ohbVar.t1) {
                String M0122 = fg6.M0(2131744272, null);
                BitmapDrawable bitmapDrawable2 = ohbVar.R1;
                zgb zgbVar142 = new zgb(9, false);
                zgbVar142.e = M0122;
                zgbVar142.d = bitmapDrawable2;
                zgbVar142.q = (byte) 0;
                arrayList4.add(zgbVar142);
                zgbVar4.o = ul.M(50.0f) + zgbVar4.o;
                arrayList4.add(zgb.g(fg6.M0(2131744271, null)));
                zgbVar4.o = ul.M(72.0f) + zgbVar4.o;
            }
            if (ohbVar.B1) {
            }
            if (ohbVar.A1) {
                String M0132 = fg6.M0(2131748550, null);
                zgb zgbVar152 = new zgb(8, false);
                zgbVar152.e = M0132;
                arrayList4.add(zgbVar152);
                zgbVar4.o = ul.M(40.0f) + zgbVar4.o;
                zgb zgbVar162 = new zgb(10, false);
                zgbVar162.q = (byte) 8;
                arrayList4.add(zgbVar162);
                zgbVar4.o = ul.M(75.0f) + zgbVar4.o;
                arrayList4.add(zgb.g(fg6.M0(2131748548, null)));
                zgbVar4.o = ul.M(50.0f) + zgbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!ohbVar.P1) {
        }
        z6 = ohbVar.A1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(zgb.g(null));
        zgbVar4.o = ul.M(12.0f) + zgbVar4.o;
        if (ohbVar.t1) {
        }
        z7 = z5;
        if (!ohbVar.P1) {
        }
        if (ohbVar.t1) {
        }
        if (ohbVar.B1) {
        }
        if (ohbVar.A1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.J);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        fhbVar = this.n;
        if (fhbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        w95 w95Var = this.E;
        if (w95Var == null) {
            return;
        }
        byte b = 0;
        if (ohb.H0(this.c, this.d).size() > 0) {
            w95Var.a(fg6.M0(2131743227, null), new chb(this, b));
            return;
        }
        if (z) {
            w95Var.setRightText(null);
            return;
        }
        gj gjVar = w95Var.b;
        gjVar.c(null, false, true);
        gjVar.setOnClickListener(null);
        gjVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        dhb dhbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet H0 = ohb.H0(this.c, this.d);
        int i = this.a;
        ohb ohbVar = this.a0;
        if (i == 3) {
            ohbVar.p1 = H0.size();
        } else if (i == 4) {
            ohbVar.l1 = H0.size();
        }
        qh7 s1 = qh7.s1(ohbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            dhbVar = this.y;
            ArrayList arrayList4 = dhbVar.e;
            arrayList = dhbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            ih5 ih5Var = (ih5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(ih5Var.getUid()))) {
                arrayList2.add(ih5Var);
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
                        ih5 ih5Var2 = new ih5(getContext(), X1, null, true, ohbVar.H0);
                        ih5Var2.setOnClickListener(this);
                        arrayList3.add(ih5Var2);
                    }
                } else if (((ih5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        daa daaVar = dhbVar.d;
        ArrayList arrayList5 = daaVar.e;
        ArrayList arrayList6 = daaVar.d;
        ArrayList arrayList7 = daaVar.f;
        lhb lhbVar = (lhb) daaVar.n;
        lhbVar.I = true;
        ArrayList arrayList8 = lhbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = daaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((ih5) arrayList2.get(i4)).setOnClickListener(null);
        }
        daaVar.c();
        if (z) {
            daaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            daaVar.b = animatorSet;
            animatorSet.addListener(new khb(daaVar, arrayList2, objArr == true ? 1 : 0));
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
                ih5 ih5Var3 = (ih5) arrayList2.get(i5);
                arrayList5.add(ih5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(ih5Var3, (Property<ih5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ih5Var3, (Property<ih5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ih5Var3, (Property<ih5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                ih5 ih5Var4 = (ih5) arrayList3.get(i6);
                arrayList6.add(ih5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(ih5Var4, (Property<ih5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ih5Var4, (Property<ih5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ih5Var4, (Property<ih5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                daaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            daaVar.b = null;
            daaVar.c = false;
            lhbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            daaVar.addView((View) arrayList3.get(i8));
        }
        daaVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        dhb dhbVar = this.y;
        if (z || this.V || getTranslationX() != 0.0f) {
            this.O = false;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            dhbVar.setTranslationY(c);
        } else if (!this.O || Math.abs(this.P - c) > 1.0f) {
            this.O = true;
            ValueAnimator valueAnimator2 = this.Q;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.Q = null;
            }
            float translationY = dhbVar.getTranslationY();
            this.P = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new dba(this, (byte) 26));
            this.Q.addListener(new tcb(this, (byte) 3));
            this.Q.setInterpolator(new LinearInterpolator());
            this.Q.setDuration(180L);
            this.Q.start();
        }
        boolean z3 = this.G;
        q58 q58Var = this.F;
        if (!z3) {
            q58Var.setVisibility(8);
            return;
        }
        q58Var.setVisibility(0);
        float f = -q58Var.getHeight();
        int i = 0;
        while (true) {
            ce9 ce9Var = this.f;
            if (i >= ce9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = ce9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.R != z2) {
            this.R = z2;
            ((je0) q58Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        q58Var.setTranslationY(Math.max(ul.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = ohb.T1;
        yt7.f(this.a0.a).b(this, yt7.V);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        dhb dhbVar = this.y;
        if (!dhbVar.e.contains(view)) {
            return;
        }
        ih5 ih5Var = (ih5) view;
        if (!ih5Var.E) {
            ih5 ih5Var2 = dhbVar.f;
            if (ih5Var2 != null) {
                ih5Var2.a();
                dhbVar.f = null;
            }
            dhbVar.f = ih5Var;
            ih5Var.b();
            return;
        }
        dhbVar.f = null;
        daa daaVar = dhbVar.d;
        lhb lhbVar = (lhb) daaVar.n;
        lhbVar.I = true;
        lhbVar.e.remove(ih5Var);
        ih5Var.setOnClickListener(null);
        daaVar.c();
        daaVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        daaVar.b = animatorSet;
        animatorSet.addListener(new li8((Object) daaVar, (Object) ih5Var, (byte) 19));
        ArrayList arrayList = daaVar.h;
        arrayList.clear();
        arrayList.add(ih5Var);
        ArrayList arrayList2 = daaVar.d;
        arrayList2.clear();
        daaVar.e.clear();
        arrayList2.add(ih5Var);
        ArrayList arrayList3 = daaVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(ih5Var, (Property<ih5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(ih5Var, (Property<ih5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(ih5Var, (Property<ih5, Float>) View.ALPHA, 1.0f, 0.0f));
        daaVar.requestLayout();
        long uid = ih5Var.getUid();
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
        int i = ohb.T1;
        yt7.f(this.a0.a).n(this, yt7.V);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = ohb.T1;
        ohb ohbVar = this.a0;
        int i4 = ohbVar.e;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, ul.m + (this.a == 0 ? 0 : ul.M(56.0f)), 0, 0);
        boolean z = this.W;
        boolean z2 = ohbVar.d;
        hhb hhbVar = this.r;
        ce9 ce9Var = this.f;
        if (z != z2) {
            float c = c();
            if (ohbVar.d && c + Math.min(ul.M(150.0f), this.y.L) > ce9Var.getPaddingTop()) {
                n96 n96Var = new n96(getContext(), 2, 0.7f);
                n96Var.a = 1;
                n96Var.p = -ul.M(56.0f);
                this.h.v0(n96Var);
            }
            int i5 = this.a;
            boolean z3 = ohbVar.d;
            View view = this.s;
            if (i5 == 0) {
                hhbVar.setTranslationY(z3 ? this.U : 0.0f);
                view.setTranslationY(ohbVar.d ? this.U : 0.0f);
            } else {
                int i6 = this.U;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = hhbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    hhbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                hhbVar.d = ofFloat;
                ofFloat.addUpdateListener(new ghb(hhbVar, (byte) 1));
                hhbVar.d.addListener(new tcb(hhbVar, (byte) 4));
                hhbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = hhbVar.d;
                n63 n63Var = jb.w;
                valueAnimator2.setInterpolator(n63Var);
                hhbVar.d.start();
                view.setTranslationY(ohbVar.d ? this.U : -r5);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(n63Var).withEndAction(new ahb(this, b)).start();
            }
            this.W = ohbVar.d;
        }
        ce9Var.setPadding(0, 0, 0, hhbVar.getMeasuredHeight());
    }
}
