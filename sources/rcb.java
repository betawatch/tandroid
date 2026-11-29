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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class rcb extends FrameLayout implements View.OnClickListener, kp7 {
    public final h75 E;
    public final j18 F;
    public boolean G;
    public ie H;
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
    public final /* synthetic */ wcb a0;
    public final zj6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final u99 f;
    public final v66 h;
    public final mcb n;
    public final pcb r;
    public final View s;
    public final c61 w;
    public final c61 x;
    public final kcb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rcb(wcb wcbVar, Context context) {
        super(context);
        this.a0 = wcbVar;
        this.b = new zj6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = wcb.X1;
        h75 h75Var = new h75(context, wcbVar.J0);
        this.E = h75Var;
        kcb kcbVar = new kcb(this, context, wcbVar.J0, new hcb(this, (byte) 4));
        this.y = kcbVar;
        int i2 = brb.h5;
        asb.h(i2, wcbVar.J0, kcbVar);
        kcbVar.setOnSearchTextChange(new icb(this, (byte) 3));
        j18 j18Var = new j18(context, wcbVar.J0);
        this.F = j18Var;
        j18Var.h = new hcb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, hm.L(56.0f) + hm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, dve.e(-1, -1, op7.D1));
        u99 u99Var = new u99(context, wcbVar.J0);
        this.f = u99Var;
        u99Var.setClipToPadding(false);
        u99Var.setTranslateSelector(true);
        byte b = 2;
        mcb mcbVar = new mcb(this, context, wcbVar.J0, kcbVar, new k88(wcbVar, b));
        this.n = mcbVar;
        u99Var.setAdapter(mcbVar);
        mcbVar.h = u99Var;
        v66 v66Var = new v66();
        this.h = v66Var;
        u99Var.setLayoutManager(v66Var);
        u99Var.setOnScrollListener(new p62(this, b));
        u99Var.setOnItemClickListener(new sz9(this, context, (byte) 7));
        frameLayout.addView(u99Var, dve.c(-1.0f, -1));
        lcb lcbVar = new lcb(this);
        lcbVar.n(350L);
        lcbVar.o(r53.h);
        lcbVar.C = false;
        lcbVar.m = false;
        u99Var.setItemAnimator(lcbVar);
        frameLayout.addView(kcbVar, dve.e(-1, -2, 55));
        frameLayout.addView(h75Var, dve.e(-1, 32, 55));
        addView(j18Var, dve.e(-1, -2, 55));
        pcb pcbVar = new pcb(this, context);
        this.r = pcbVar;
        pcbVar.setClickable(true);
        pcbVar.setOrientation(1);
        pcbVar.setPadding(hm.L(10.0f) + wcbVar.u0, hm.L(10.0f), hm.L(10.0f) + wcbVar.u0, hm.L(10.0f));
        asb.h(i2, wcbVar.J0, pcbVar);
        c61 c61Var = new c61(wcbVar.J0, context, true);
        this.w = c61Var;
        c61Var.setOnClickListener(new jcb(this, (byte) 1));
        c61Var.f();
        pcbVar.addView(c61Var, dve.r(-1, 48, 87));
        c61 c61Var2 = new c61(wcbVar.J0, context, false);
        this.x = c61Var2;
        c61Var2.setOnClickListener(new jcb(this, b));
        c61Var2.f();
        pcbVar.addView(c61Var2, dve.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        asb.h(i2, wcbVar.J0, view);
        addView(view, dve.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(pcbVar, dve.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = hm.I3(nec.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || mk9.t(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = hm.I3(nec.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || mk9.t(" ", str, lowerCase2)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList = user.usernames;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.TL_username tL_username = arrayList.get(i);
                    if (tL_username.active && hm.I3(tL_username.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String lowerCase3 = hm.I3(chat.title).toLowerCase();
            if (lowerCase3.startsWith(str) || mk9.t(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = hm.I3(de2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || mk9.t(" ", str, lowerCase4)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
            if (arrayList2 != null) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                    if (tL_username2.active && hm.I3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = wcb.X1;
            arrayList.addAll(ye7.t1(this.a0.a).P1().L);
            int i2 = 0;
            while (true) {
                zj6 zj6Var = this.b;
                if (i2 >= zj6Var.m()) {
                    break;
                }
                long j = zj6Var.j(i2);
                if (!((Boolean) zj6Var.n(i2)).booleanValue()) {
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
        wcb wcbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(wcbVar.n1);
            hashMap.putAll(wcbVar.o1);
        } else if (i == 5) {
            arrayList.addAll(wcbVar.D1);
        } else if (i == 1) {
            int i2 = wcb.X1;
            ArrayList I0 = wcbVar.I0();
            for (int i3 = 0; i3 < I0.size(); i3 = m2f.c(i3, 1, ((TLRPC.User) I0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(wcbVar.q1);
        } else if (i == 3) {
            arrayList.addAll(wcbVar.r1);
            hashMap.putAll(wcbVar.s1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        kcb kcbVar = this.y;
        kcbVar.setText("");
        kcbVar.setVisibility(i == 0 ? 8 : 0);
        kcbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        u99 u99Var = this.f;
        if (i4 != 0) {
            u99Var.x0(0);
        }
        u99Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -b10.d(150.0f, Math.min(hm.L(150.0f), this.y.L), 0);
        while (true) {
            u99 u99Var = this.f;
            if (i >= u99Var.getChildCount()) {
                return f;
            }
            View childAt = u99Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        ie ieVar;
        if (i != op7.T || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (ieVar = this.H) == null || this.I != chatFull.id) {
            return;
        }
        ieVar.b(350L);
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
        wcb wcbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = wcb.X1;
                TLRPC.User Y1 = ye7.t1(wcbVar.a).Y1(Long.valueOf(j2));
                if (Y1 != null && !nec.D(Y1) && !Y1.bot && Y1.id != 777000 && j2 != 0) {
                    if (!z || Y1.contact) {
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
            int i5 = wcb.X1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wcbVar.J0, context);
            alertDialog$Builder.a.U = nd6.M0(2131744160, null);
            um8.y(null, 2131752538, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = wcb.X1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wcbVar.J0, context2);
        alertDialog$Builder2.a.U = nd6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(nd6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new qt0((Object) this, j, (Object) arrayList, (byte) 10));
        um8.y(null, 2131752538, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        wcb wcbVar = this.a0;
        c61 c61Var = this.x;
        int i2 = 0;
        c61 c61Var2 = this.w;
        if (i == 0) {
            c61Var2.setShowZero(false);
            c61Var2.setEnabled(true);
            c61Var2.c(0, z);
            if (wcbVar.F1) {
                c61Var2.i(nd6.M0(2131744176, null), z, true);
            } else if (wcbVar.T1) {
                c61Var2.i(nd6.M0(2131744176, null), z, true);
            } else {
                int i3 = wcbVar.C1;
                if (i3 == 1) {
                    c61Var2.i(nd6.M0(wcbVar.E1 ? 2131744241 : 2131744180, null), z, true);
                } else {
                    c61Var2.i(nd6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            c61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            c61Var2.setShowZero(false);
            c61Var2.setEnabled(true);
            c61Var2.i(nd6.M0(2131744175, null), z, true);
            c61Var2.c(arrayList.size(), z);
            c61Var.setVisibility(8);
            return;
        }
        pcb pcbVar = this.r;
        if (i == 3) {
            int size = wcb.N0(arrayList, this.d).size();
            wcbVar.t1 = size;
            c61Var2.i(nd6.M0(2131744176, null), z, true);
            c61Var2.setShowZero(false);
            pcbVar.a(size <= 0, z);
            c61Var2.c(size, z);
            c61Var2.setEnabled(size > 0);
            c61Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            c61Var2.setShowZero(false);
            c61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                c61Var2.i(nd6.M0(2131744176, null), z, true);
                c61Var2.c(0, z);
            } else {
                c61Var2.i(nd6.M0(2131744181, null), z, true);
                c61Var2.c(arrayList.size(), z);
            }
            c61Var.setVisibility(8);
            return;
        }
        if (i == 5) {
            c61Var2.setShowZero(true);
            c61Var2.setEnabled(!arrayList.isEmpty());
            c61Var2.c(arrayList.size(), z);
            c61Var.setVisibility(8);
            return;
        }
        if (i != 6) {
            if (i == 4) {
                int size2 = wcb.N0(wcbVar.n1, wcbVar.o1).size();
                wcbVar.p1 = size2;
                c61Var2.i(nd6.M0(2131744176, null), z, true);
                c61Var2.setShowZero(false);
                pcbVar.a(false, z);
                c61Var2.c(size2, z);
                c61Var2.setEnabled(true);
                c61Var.setVisibility(8);
                return;
            }
            return;
        }
        c61Var2.setShowZero(false);
        c61Var2.setEnabled(true);
        c61Var2.i(nd6.M0(2131744175, null), z, true);
        int i4 = wcb.X1;
        z8b P1 = ye7.t1(wcbVar.a).P1();
        if (!P1.O) {
            while (true) {
                zj6 zj6Var = this.b;
                if (i2 >= zj6Var.m()) {
                    break;
                }
                long j = zj6Var.j(i2);
                ((Boolean) zj6Var.n(i2)).getClass();
                P1.L.contains(Long.valueOf(j));
                i2++;
            }
        } else {
            c61Var2.c(arrayList.size(), z);
        }
        c61Var.setVisibility(8);
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int S;
        wcb wcbVar = this.a0;
        ArrayList arrayList2 = wcbVar.D1;
        HashMap hashMap = wcbVar.s1;
        ArrayList arrayList3 = wcbVar.r1;
        ArrayList arrayList4 = wcbVar.q1;
        HashMap hashMap2 = wcbVar.o1;
        ArrayList arrayList5 = wcbVar.n1;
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
        if (this.a == 3 && (wcbVar.H1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    wcbVar.H1 = i2;
                }
            } else {
                this.S = wcbVar.H1;
                wcbVar.H1 = 3;
            }
        }
        HashSet N0 = wcb.N0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            if (i3 >= arrayList.size()) {
                break;
            }
            gcb gcbVar = (gcb) arrayList.get(i3);
            if (gcbVar != null) {
                byte b = gcbVar.i;
                if (b > 0) {
                    gcbVar.k = wcbVar.H1 == b;
                    gcbVar.l = false;
                } else {
                    TLRPC.User user = gcbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        gcbVar.k = contains;
                        gcbVar.l = !contains && N0.contains(Long.valueOf(gcbVar.g.id));
                    } else {
                        TLRPC.Chat chat = gcbVar.h;
                        if (chat != null) {
                            gcbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            gcbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            u99 u99Var = this.f;
            if (i4 >= u99Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = u99Var.getChildAt(i4);
            if ((childAt instanceof vcb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                gcb gcbVar2 = (gcb) arrayList.get(S);
                vcb vcbVar = (vcb) childAt;
                vcbVar.c(gcbVar2.k || gcbVar2.l, z);
                TLRPC.Chat chat2 = gcbVar2.h;
                if (chat2 != null) {
                    vcbVar.b(z, wcbVar.K0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (gcbVar2.l && !gcbVar2.k) {
                        r8 = 0.5f;
                    }
                    vcbVar.b(z, r8);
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
        float L;
        float L2;
        mcb mcbVar;
        boolean z2;
        boolean z3;
        float f;
        ArrayList arrayList;
        TLRPC.User Y1;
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
        ArrayList arrayList3 = this.L;
        arrayList3.clear();
        ArrayList arrayList4 = this.M;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        int i3 = this.a;
        h75 h75Var = this.E;
        wcb wcbVar = this.a0;
        if (i3 != 0) {
            j18 j18Var = this.F;
            if (i3 == 1) {
                j18Var.e(nd6.M0(2131744195, null));
                j18Var.d(true);
                ((ge0) j18Var.e).c(false, 0.0f);
                arrayList4.add(gcb.d());
                arrayList4.add(gcb.c());
                arrayList4.size();
                arrayList4.add(gcb.e());
                arrayList4.add(gcb.f());
                L2 = hm.L(56.0f) + 0.0f + hm.L(150.0f) + hm.L(32.0f);
                h75Var.setText(nd6.M0(2131744196, null));
                i(z);
                this.G = true;
            } else if (i3 == 2) {
                j18Var.e(nd6.M0(2131744190, null));
                j18Var.d(true);
                ((ge0) j18Var.e).c(false, 0.0f);
                arrayList4.add(gcb.d());
                arrayList4.add(gcb.c());
                arrayList4.size();
                arrayList4.add(gcb.e());
                arrayList4.add(gcb.f());
                L2 = hm.L(56.0f) + 0.0f + hm.L(150.0f) + hm.L(32.0f);
                h75Var.setText(nd6.M0(2131744191, null));
                i(z);
                this.G = true;
            } else if (i3 == 3) {
                j18Var.e(nd6.M0(2131744188, null));
                j18Var.d(true);
                ((ge0) j18Var.e).c(false, 0.0f);
                arrayList4.add(gcb.d());
                arrayList4.add(gcb.c());
                arrayList4.size();
                arrayList4.add(gcb.e());
                arrayList4.add(gcb.f());
                L2 = hm.L(56.0f) + 0.0f + hm.L(150.0f) + hm.L(32.0f);
                h75Var.setText(nd6.M0(2131744189, null));
                i(z);
                this.G = true;
            } else if (i3 == 5) {
                j18Var.e(nd6.M0(2131744199, null));
                j18Var.d(wcbVar.I1);
                ((ge0) j18Var.e).c(false, 0.0f);
                arrayList4.add(gcb.d());
                arrayList4.add(gcb.c());
                arrayList4.size();
                arrayList4.add(gcb.e());
                arrayList4.add(gcb.f());
                L2 = hm.L(56.0f) + 0.0f + hm.L(150.0f) + hm.L(32.0f);
                h75Var.setText(nd6.M0(2131744200, null));
                i(z);
                this.G = true;
            } else if (i3 == 6) {
                j18Var.e(nd6.M0(2131744197, null));
                j18Var.d(true);
                ((ge0) j18Var.e).c(false, 0.0f);
                arrayList4.add(gcb.d());
                arrayList4.add(gcb.c());
                arrayList4.size();
                arrayList4.add(gcb.e());
                arrayList4.add(gcb.f());
                L2 = hm.L(56.0f) + 0.0f + hm.L(150.0f) + hm.L(32.0f);
                h75Var.setText(nd6.M0(2131744198, null));
                i(z);
                this.G = true;
            } else if (i3 == 4) {
                j18Var.e(nd6.M0(2131744192, null));
                j18Var.d(true);
                ((ge0) j18Var.e).c(false, 0.0f);
                arrayList4.add(gcb.d());
                arrayList4.add(gcb.c());
                arrayList4.size();
                arrayList4.add(gcb.e());
                arrayList4.add(gcb.f());
                L = hm.L(56.0f) + 0.0f + hm.L(150.0f) + hm.L(32.0f);
                h75Var.setText(nd6.M0(2131744193, null));
                i(z);
                this.G = true;
                boolean isEmpty = TextUtils.isEmpty(this.J);
                if (this.a != 0) {
                    String lowerCase = hm.I3(this.J).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = wcb.X1;
                        arrayList = new ArrayList();
                        ye7 t1 = ye7.t1(wcbVar.a);
                        ArrayList arrayList5 = t1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (t1.x(dialog)) {
                                boolean D = fh3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User Y12 = t1.Y1(Long.valueOf(j));
                                    if (Y12 != null && !Y12.bot && Y12.id != 777000 && !nec.D(Y12)) {
                                        arrayList.add(Y12);
                                    }
                                } else if (fh3.y(j) && (N02 = t1.N0(Long.valueOf(-dialog.id))) != null && !de2.c0(N02)) {
                                    arrayList.add(N02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = L;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = wcbVar.S1 && (i4 == 3 || i4 == 6);
                        ye7 t12 = ye7.t1(wcbVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = t12.y;
                        ConcurrentHashMap concurrentHashMap = rw2.r(wcbVar.a).g0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (wcbVar.U1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = L;
                            } else {
                                z3 = z10;
                                f = L;
                                z2 = isEmpty;
                                rw2.r(wcbVar.a).A(0L, false);
                            }
                            wcbVar.U1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = L;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (fh3.D(dialog2.id)) {
                                TLRPC.User Y13 = t12.Y1(Long.valueOf(dialog2.id));
                                if (Y13 != null && !Y13.bot && Y13.id != 777000 && !nec.D(Y13) && !Y13.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(Y13.id)) != null))) {
                                    hashMap.put(Long.valueOf(Y13.id), Boolean.TRUE);
                                    arrayList6.add(Y13);
                                }
                            } else if (z3 && fh3.y(dialog2.id) && (N0 = t12.N0(Long.valueOf(-dialog2.id))) != null && !de2.V(N0)) {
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
                                if (!hashMap.containsKey(l) && (Y1 = t12.Y1(l)) != null && !Y1.bot && Y1.id != 777000 && !nec.D(Y1)) {
                                    arrayList6.add(Y1);
                                    hashMap.put(Long.valueOf(Y1.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet N03 = wcb.N0(arrayList8, hashMap2);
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
                                gcb i13 = gcb.i(user, contains, !contains && N03.contains(Long.valueOf(user.id)));
                                int i14 = this.a;
                                i13.m = i14 == 2 || i14 == 4;
                                arrayList4.add(i13);
                                f += hm.L(56.0f);
                                i10 = i12 + 1;
                                i2 = i11;
                            } else {
                                int i15 = i9;
                                int i16 = i10;
                                if (tLObject2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                                    boolean containsKey = hashMap2.containsKey(Long.valueOf(chat.id));
                                    i2 = i15;
                                    gcb gcbVar = new gcb(3, true);
                                    gcbVar.h = chat;
                                    gcbVar.k = containsKey;
                                    int i17 = this.a;
                                    gcbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(gcbVar);
                                    f += hm.L(56.0f);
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
                                gcb i19 = gcb.i(user2, contains2, !contains2 && N03.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += hm.L(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                gcb gcbVar2 = new gcb(3, true);
                                gcbVar2.h = chat2;
                                gcbVar2.k = containsKey2;
                                int i21 = this.a;
                                gcbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(gcbVar2);
                                f += hm.L(56.0f);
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
                            arrayList4.add(new gcb(5, false));
                            f += hm.L(150.0f);
                        }
                        u99 u99Var = this.f;
                        float measuredHeight = (u99Var != null ? ((u99Var.getMeasuredHeight() - u99Var.getPaddingTop()) - u99Var.getPaddingBottom()) + (wcbVar.d ? this.U : 0) : ((hm.q.y - hm.L(56.0f)) - hm.n) - hm.L(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            gcb gcbVar3 = new gcb(-1, false);
                            gcbVar3.p = (int) measuredHeight;
                            arrayList4.add(gcbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                mcbVar = this.n;
                if (mcbVar != null) {
                    if (!z || wcbVar.H1 == 0) {
                        mcbVar.f();
                    } else {
                        mcbVar.E(arrayList3, arrayList4);
                    }
                }
                this.e.invalidate();
            }
            L = L2;
            boolean isEmpty2 = TextUtils.isEmpty(this.J);
            if (this.a != 0) {
            }
            if (this.h.t) {
            }
            mcbVar = this.n;
            if (mcbVar != null) {
            }
            this.e.invalidate();
        }
        this.G = false;
        h75Var.setVisibility(8);
        int i22 = wcb.X1;
        int i23 = wcbVar.a;
        ArrayList arrayList10 = wcbVar.r1;
        ArrayList arrayList11 = wcbVar.n1;
        HashSet hashSet = wcbVar.u1;
        ArrayList arrayList12 = wcbVar.q1;
        ArrayList arrayList13 = ye7.t1(i23).P1().T;
        gcb gcbVar4 = new gcb(-1, false);
        gcbVar4.o = 24;
        arrayList4.add(gcbVar4);
        if (wcbVar.F1) {
            String M0 = nd6.M0(2131748511, null);
            gcb gcbVar5 = new gcb(11, false);
            gcbVar5.e = M0;
            arrayList4.add(gcbVar5);
            gcbVar4.o = hm.L(72.0f) + gcbVar4.o;
        } else if (wcbVar.z1 && (wcbVar.T1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M02 = wcbVar.T1 ? nd6.M0(2131744194, null) : nd6.M0(wcbVar.E1 ? 2131744242 : 2131744183, null);
            if (wcbVar.E1) {
                G = nd6.M0(2131744243, null);
            } else {
                int i24 = wcbVar.K1;
                G = i24 != Integer.MAX_VALUE ? nd6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : nd6.M0(2131744186, null);
            }
            gcb gcbVar6 = new gcb(4, false);
            gcbVar6.e = M02;
            gcbVar6.f = G;
            arrayList4.add(gcbVar6);
            gcbVar4.o = hm.L(72.0f) + gcbVar4.o;
        } else {
            String M03 = nd6.M0(wcbVar.E1 ? 2131744240 : 2131744140, null);
            gcb gcbVar7 = new gcb(8, false);
            gcbVar7.e = M03;
            arrayList4.add(gcbVar7);
            gcbVar4.o = hm.L(50.0f) + gcbVar4.o;
            TLRPC.InputPeer inputPeer = wcbVar.m1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                gcb i25 = gcb.i(aec.h(wcbVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                gcbVar4.o = hm.L(62.0f) + gcbVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                gcb i26 = gcb.i(ye7.t1(wcbVar.a).Y1(Long.valueOf(wcbVar.m1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                gcbVar4.o = hm.L(62.0f) + gcbVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat N04 = ye7.t1(wcbVar.a).N0(Long.valueOf(wcbVar.m1.channel_id));
                    gcb gcbVar8 = new gcb(3, true);
                    gcbVar8.h = N04;
                    gcbVar8.k = false;
                    gcbVar8.n = true;
                    arrayList4.add(gcbVar8);
                    z5 = de2.V(N04);
                    gcbVar4.o = hm.L(104.0f) + gcbVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat N05 = ye7.t1(wcbVar.a).N0(Long.valueOf(wcbVar.m1.chat_id));
                    gcb gcbVar9 = new gcb(3, true);
                    gcbVar9.h = N05;
                    gcbVar9.k = false;
                    gcbVar9.n = true;
                    arrayList4.add(gcbVar9);
                    gcbVar4.o = hm.L(104.0f) + gcbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                gcb g = gcb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                gcbVar4.o = hm.L(12.0f) + gcbVar4.o;
                if (z4) {
                    String M04 = nd6.M0(wcbVar.E1 ? 2131744239 : 2131744135, null);
                    gcb gcbVar10 = new gcb(8, false);
                    gcbVar10.e = M04;
                    arrayList4.add(gcbVar10);
                    gcbVar4.o = hm.L(40.0f) + gcbVar4.o;
                }
                if (z4 || wcbVar.F1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    gcb h = gcb.h(4, wcbVar.p1, wcbVar.H1 == 4);
                    arrayList4.add(h);
                    gcbVar4.o = hm.L(56.0f) + gcbVar4.o;
                    if (wcbVar.p1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = wcbVar.o1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = ye7.t1(wcbVar.a).Y1((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = ye7.t1(wcbVar.a).Y1((Long) arrayList11.get(0));
                        }
                    }
                    gcb h2 = gcb.h(2, arrayList12.size(), wcbVar.H1 == 2);
                    arrayList4.add(h2);
                    gcbVar4.o = hm.L(56.0f) + gcbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = ye7.t1(wcbVar.a).Y1((Long) arrayList12.get(0));
                    }
                    ArrayList I0 = wcbVar.I0();
                    gcb h3 = gcb.h(1, I0.size(), wcbVar.H1 == 1);
                    arrayList4.add(h3);
                    gcbVar4.o = hm.L(56.0f) + gcbVar4.o;
                    if (I0.size() == 1 && (I0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) I0.get(0);
                    }
                    gcb h4 = gcb.h(3, wcbVar.t1, wcbVar.H1 == 3);
                    arrayList4.add(h4);
                    gcbVar4.o = hm.L(56.0f) + gcbVar4.o;
                    if (wcbVar.t1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = wcbVar.s1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = ye7.t1(wcbVar.a).Y1((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = ye7.t1(wcbVar.a).Y1((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = ye7.t1(wcbVar.a).P1().N;
                    boolean z12 = wcbVar.E1;
                    arrayList4.add(gcb.g(hm.N2(i27 <= 0 ? nd6.M0(z12 ? 2131744250 : 2131744341, null) : nd6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), brb.Xc, 0, new hcb(this, (byte) 3), wcbVar.J0)));
                    gcbVar4.o = hm.L(80.0f) + gcbVar4.o;
                }
                if (!wcbVar.T1) {
                    if (wcbVar.E1 && !wcbVar.F1) {
                        if (wcbVar.A1) {
                            arrayList4.add(gcb.b(nd6.M0(2131748519, null), "", 5));
                            gcbVar4.o = hm.L(50.0f) + gcbVar4.o;
                            arrayList4.add(gcb.b(nd6.M0(2131748525, null), "", 6));
                            gcbVar4.o = hm.L(50.0f) + gcbVar4.o;
                            arrayList4.add(gcb.g(null));
                            gcbVar4.o = hm.L(12.0f) + gcbVar4.o;
                        } else {
                            arrayList4.add(gcb.b(nd6.M0(2131748524, null), "", 5));
                            gcbVar4.o = hm.L(50.0f) + gcbVar4.o;
                            arrayList4.add(gcb.g(nd6.M0(2131748523, null)));
                            gcbVar4.o = hm.L(30.0f) + gcbVar4.o;
                        }
                    }
                    if (wcbVar.E1) {
                        String M05 = nd6.M0(2131744252, null);
                        boolean z13 = wcbVar.v1;
                        gcb gcbVar11 = new gcb(7, false);
                        gcbVar11.c = (byte) 2;
                        gcbVar11.e = M05;
                        gcbVar11.k = z13;
                        arrayList4.add(gcbVar11);
                        gcbVar4.o = hm.L(50.0f) + gcbVar4.o;
                    }
                    if (!wcbVar.F1) {
                        String M06 = nd6.M0(2131744354, null);
                        boolean z14 = wcbVar.w1;
                        gcb gcbVar12 = new gcb(7, false);
                        gcbVar12.c = (byte) 0;
                        gcbVar12.e = M06;
                        gcbVar12.k = z14;
                        arrayList4.add(gcbVar12);
                        gcbVar4.o = hm.L(50.0f) + gcbVar4.o;
                    }
                    if (!wcbVar.E1 && !wcbVar.F1) {
                        String M07 = nd6.M0(z4 ? 2131744280 : z5 ? 2131744279 : 2131744274, null);
                        boolean z15 = wcbVar.x1;
                        gcb gcbVar13 = new gcb(7, false);
                        gcbVar13.c = (byte) 1;
                        gcbVar13.e = M07;
                        gcbVar13.k = z15;
                        arrayList4.add(gcbVar13);
                        gcbVar4.o = hm.L(50.0f) + gcbVar4.o;
                    }
                }
                z6 = wcbVar.E1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || wcbVar.F1) {
                    arrayList4.add(gcb.g(null));
                    gcbVar4.o = hm.L(12.0f) + gcbVar4.o;
                } else if (!wcbVar.T1 && wcbVar.y1 && wcbVar.W1 != null) {
                    if (z6) {
                        G3 = nd6.M0(z4 ? 2131744245 : z5 ? 2131744247 : 2131744246, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = wcbVar.K1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = nd6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(gcb.g(G3));
                    gcbVar4.o = hm.L(f2) + gcbVar4.o;
                }
                if (wcbVar.x1 || wcbVar.E1 || wcbVar.F1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = wcbVar.m1;
                    long m = inputPeer2 != null ? fh3.m(inputPeer2) : aec.h(wcbVar.a).e();
                    ye7.t1(wcbVar.a).P1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(nd6.M0(2131744411, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                t8b b = ye7.t1(wcbVar.a).P1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(nd6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(gcb.b(nd6.M0(2131744433, null), sb, 1));
                    gcbVar4.o = hm.L(50.0f) + gcbVar4.o;
                }
                if (!wcbVar.T1 && ((!wcbVar.y1 || wcbVar.W1 == null) && !(z8 = wcbVar.E1) && !wcbVar.F1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = wcbVar.K1;
                        G2 = nd6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = nd6.M0(z4 ? 2131744245 : z7 ? 2131744247 : 2131744246, null);
                    }
                    arrayList4.add(gcb.g(G2));
                    gcbVar4.o = hm.L(f2) + gcbVar4.o;
                }
                if (wcbVar.x1 && wcbVar.y1 && wcbVar.W1 != null) {
                    String M08 = nd6.M0(2131744298, null);
                    BitmapDrawable bitmapDrawable = wcbVar.V1;
                    gcb gcbVar14 = new gcb(9, false);
                    gcbVar14.e = M08;
                    gcbVar14.d = bitmapDrawable;
                    gcbVar14.q = (byte) 0;
                    arrayList4.add(gcbVar14);
                    gcbVar4.o = hm.L(50.0f) + gcbVar4.o;
                    arrayList4.add(gcb.g(nd6.M0(2131744297, null)));
                    gcbVar4.o = hm.L(72.0f) + gcbVar4.o;
                }
                if (wcbVar.F1) {
                    arrayList4.add(gcb.b(nd6.M0(2131748519, null), "", 5));
                    gcbVar4.o = hm.L(50.0f) + gcbVar4.o;
                    arrayList4.add(gcb.g(null));
                    gcbVar4.o = hm.L(52.0f) + gcbVar4.o;
                }
                if (wcbVar.E1 && wcbVar.v1) {
                    String M09 = nd6.M0(2131748528, null);
                    gcb gcbVar15 = new gcb(8, false);
                    gcbVar15.e = M09;
                    arrayList4.add(gcbVar15);
                    gcbVar4.o = hm.L(40.0f) + gcbVar4.o;
                    gcb gcbVar16 = new gcb(10, false);
                    gcbVar16.q = (byte) 8;
                    arrayList4.add(gcbVar16);
                    gcbVar4.o = hm.L(75.0f) + gcbVar4.o;
                    arrayList4.add(gcb.g(nd6.M0(2131748526, null)));
                    gcbVar4.o = hm.L(50.0f) + gcbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            gcb g2 = gcb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            gcbVar4.o = hm.L(12.0f) + gcbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!wcbVar.T1) {
            }
            z6 = wcbVar.E1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(gcb.g(null));
            gcbVar4.o = hm.L(12.0f) + gcbVar4.o;
            if (wcbVar.x1) {
            }
            z7 = z5;
            if (!wcbVar.T1) {
                if (z8) {
                }
                arrayList4.add(gcb.g(G2));
                gcbVar4.o = hm.L(f2) + gcbVar4.o;
            }
            if (wcbVar.x1) {
                String M082 = nd6.M0(2131744298, null);
                BitmapDrawable bitmapDrawable2 = wcbVar.V1;
                gcb gcbVar142 = new gcb(9, false);
                gcbVar142.e = M082;
                gcbVar142.d = bitmapDrawable2;
                gcbVar142.q = (byte) 0;
                arrayList4.add(gcbVar142);
                gcbVar4.o = hm.L(50.0f) + gcbVar4.o;
                arrayList4.add(gcb.g(nd6.M0(2131744297, null)));
                gcbVar4.o = hm.L(72.0f) + gcbVar4.o;
            }
            if (wcbVar.F1) {
            }
            if (wcbVar.E1) {
                String M092 = nd6.M0(2131748528, null);
                gcb gcbVar152 = new gcb(8, false);
                gcbVar152.e = M092;
                arrayList4.add(gcbVar152);
                gcbVar4.o = hm.L(40.0f) + gcbVar4.o;
                gcb gcbVar162 = new gcb(10, false);
                gcbVar162.q = (byte) 8;
                arrayList4.add(gcbVar162);
                gcbVar4.o = hm.L(75.0f) + gcbVar4.o;
                arrayList4.add(gcb.g(nd6.M0(2131748526, null)));
                gcbVar4.o = hm.L(50.0f) + gcbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!wcbVar.T1) {
        }
        z6 = wcbVar.E1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(gcb.g(null));
        gcbVar4.o = hm.L(12.0f) + gcbVar4.o;
        if (wcbVar.x1) {
        }
        z7 = z5;
        if (!wcbVar.T1) {
        }
        if (wcbVar.x1) {
        }
        if (wcbVar.F1) {
        }
        if (wcbVar.E1) {
        }
        L = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.J);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        mcbVar = this.n;
        if (mcbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        h75 h75Var = this.E;
        if (h75Var == null) {
            return;
        }
        byte b = 0;
        if (wcb.N0(this.c, this.d).size() > 0) {
            h75Var.a(nd6.M0(2131743253, null), new jcb(this, b));
            return;
        }
        if (z) {
            h75Var.setRightText(null);
            return;
        }
        sj sjVar = h75Var.b;
        sjVar.c(null, false, true);
        sjVar.setOnClickListener(null);
        sjVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        kcb kcbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet N0 = wcb.N0(this.c, this.d);
        int i = this.a;
        wcb wcbVar = this.a0;
        if (i == 3) {
            wcbVar.t1 = N0.size();
        } else if (i == 4) {
            wcbVar.p1 = N0.size();
        }
        ye7 t1 = ye7.t1(wcbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            kcbVar = this.y;
            ArrayList arrayList4 = kcbVar.e;
            arrayList = kcbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            te5 te5Var = (te5) arrayList.get(i2);
            if (!N0.contains(Long.valueOf(te5Var.getUid()))) {
                arrayList2.add(te5Var);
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
                    Object Y1 = longValue >= 0 ? t1.Y1(l) : t1.N0(l);
                    if (Y1 != null) {
                        te5 te5Var2 = new te5(getContext(), Y1, null, true, wcbVar.J0);
                        te5Var2.setOnClickListener(this);
                        arrayList3.add(te5Var2);
                    }
                } else if (((te5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        s5a s5aVar = kcbVar.d;
        ArrayList arrayList5 = s5aVar.e;
        ArrayList arrayList6 = s5aVar.d;
        ArrayList arrayList7 = s5aVar.f;
        tcb tcbVar = (tcb) s5aVar.n;
        tcbVar.I = true;
        ArrayList arrayList8 = tcbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = s5aVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((te5) arrayList2.get(i4)).setOnClickListener(null);
        }
        s5aVar.c();
        if (z) {
            s5aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            s5aVar.b = animatorSet;
            animatorSet.addListener(new scb(s5aVar, arrayList2, objArr == true ? 1 : 0));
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
                te5 te5Var3 = (te5) arrayList2.get(i5);
                arrayList5.add(te5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(te5Var3, (Property<te5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(te5Var3, (Property<te5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(te5Var3, (Property<te5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                te5 te5Var4 = (te5) arrayList3.get(i6);
                arrayList6.add(te5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(te5Var4, (Property<te5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(te5Var4, (Property<te5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(te5Var4, (Property<te5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                s5aVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            s5aVar.b = null;
            s5aVar.c = false;
            tcbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            s5aVar.addView((View) arrayList3.get(i8));
        }
        s5aVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        kcb kcbVar = this.y;
        if (z || this.V || getTranslationX() != 0.0f) {
            this.O = false;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            kcbVar.setTranslationY(c);
        } else if (!this.O || Math.abs(this.P - c) > 1.0f) {
            this.O = true;
            ValueAnimator valueAnimator2 = this.Q;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.Q = null;
            }
            float translationY = kcbVar.getTranslationY();
            this.P = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new pia(this, (byte) 20));
            this.Q.addListener(new z89((Object) this, (byte) 29));
            this.Q.setInterpolator(new LinearInterpolator());
            this.Q.setDuration(180L);
            this.Q.start();
        }
        boolean z3 = this.G;
        j18 j18Var = this.F;
        if (!z3) {
            j18Var.setVisibility(8);
            return;
        }
        j18Var.setVisibility(0);
        float f = -j18Var.getHeight();
        int i = 0;
        while (true) {
            u99 u99Var = this.f;
            if (i >= u99Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = u99Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.R != z2) {
            this.R = z2;
            ((ge0) j18Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        j18Var.setTranslationY(Math.max(hm.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = wcb.X1;
        op7.f(this.a0.a).b(this, op7.T);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        kcb kcbVar = this.y;
        if (!kcbVar.e.contains(view)) {
            return;
        }
        te5 te5Var = (te5) view;
        if (!te5Var.E) {
            te5 te5Var2 = kcbVar.f;
            if (te5Var2 != null) {
                te5Var2.a();
                kcbVar.f = null;
            }
            kcbVar.f = te5Var;
            te5Var.b();
            return;
        }
        kcbVar.f = null;
        s5a s5aVar = kcbVar.d;
        tcb tcbVar = (tcb) s5aVar.n;
        tcbVar.I = true;
        tcbVar.e.remove(te5Var);
        te5Var.setOnClickListener(null);
        s5aVar.c();
        s5aVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        s5aVar.b = animatorSet;
        animatorSet.addListener(new gg8((Object) s5aVar, (Object) te5Var, (byte) 18));
        ArrayList arrayList = s5aVar.h;
        arrayList.clear();
        arrayList.add(te5Var);
        ArrayList arrayList2 = s5aVar.d;
        arrayList2.clear();
        s5aVar.e.clear();
        arrayList2.add(te5Var);
        ArrayList arrayList3 = s5aVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(te5Var, (Property<te5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(te5Var, (Property<te5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(te5Var, (Property<te5, Float>) View.ALPHA, 1.0f, 0.0f));
        s5aVar.requestLayout();
        long uid = te5Var.getUid();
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
        int i = wcb.X1;
        op7.f(this.a0.a).n(this, op7.T);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = wcb.X1;
        wcb wcbVar = this.a0;
        int i4 = wcbVar.f;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, hm.m + (this.a == 0 ? 0 : hm.L(56.0f)), 0, 0);
        boolean z = this.W;
        boolean z2 = wcbVar.d;
        pcb pcbVar = this.r;
        u99 u99Var = this.f;
        if (z != z2) {
            float c = c();
            if (wcbVar.d && c + Math.min(hm.L(150.0f), this.y.L) > u99Var.getPaddingTop()) {
                x66 x66Var = new x66(getContext(), 2, 0.7f);
                x66Var.a = 1;
                x66Var.p = -hm.L(56.0f);
                this.h.v0(x66Var);
            }
            int i5 = this.a;
            boolean z3 = wcbVar.d;
            View view = this.s;
            if (i5 == 0) {
                pcbVar.setTranslationY(z3 ? this.U : 0.0f);
                view.setTranslationY(wcbVar.d ? this.U : 0.0f);
            } else {
                int i6 = this.U;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = pcbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    pcbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                pcbVar.d = ofFloat;
                ofFloat.addUpdateListener(new ncb(pcbVar, (byte) 1));
                pcbVar.d.addListener(new ocb(pcbVar, b));
                pcbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = pcbVar.d;
                r53 r53Var = hb.w;
                valueAnimator2.setInterpolator(r53Var);
                pcbVar.d.start();
                view.setTranslationY(wcbVar.d ? this.U : -r5);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(r53Var).withEndAction(new hcb(this, b)).start();
            }
            this.W = wcbVar.d;
        }
        u99Var.setPadding(0, 0, 0, pcbVar.getMeasuredHeight());
    }
}
