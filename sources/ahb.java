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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ahb extends FrameLayout implements View.OnClickListener, nt7 {
    public final q95 E;
    public final i58 F;
    public boolean G;
    public qd H;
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
    public final /* synthetic */ fhb a0;
    public final lm6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final td9 f;
    public final g96 h;
    public final wgb n;
    public final ygb r;
    public final View s;
    public final b61 w;
    public final b61 x;
    public final ugb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahb(fhb fhbVar, Context context) {
        super(context);
        this.a0 = fhbVar;
        this.b = new lm6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = fhb.T1;
        q95 q95Var = new q95(context, fhbVar.H0);
        this.E = q95Var;
        ugb ugbVar = new ugb(this, context, fhbVar.H0, new rgb(this, (byte) 4));
        this.y = ugbVar;
        int i2 = lvb.h5;
        jwb.h(i2, fhbVar.H0, ugbVar);
        ugbVar.setOnSearchTextChange(new sgb(this, (byte) 3));
        i58 i58Var = new i58(context, fhbVar.H0);
        this.F = i58Var;
        i58Var.h = new rgb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, pl.M(56.0f) + pl.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, j0f.e(-1, -1, rt7.D1));
        td9 td9Var = new td9(context, fhbVar.H0);
        this.f = td9Var;
        td9Var.setClipToPadding(false);
        td9Var.setTranslateSelector(true);
        byte b = 2;
        wgb wgbVar = new wgb(this, context, fhbVar.H0, ugbVar, new kc8(fhbVar, b));
        this.n = wgbVar;
        td9Var.setAdapter(wgbVar);
        wgbVar.h = td9Var;
        g96 g96Var = new g96();
        this.h = g96Var;
        td9Var.setLayoutManager(g96Var);
        td9Var.setOnScrollListener(new y62(this, b));
        td9Var.setOnItemClickListener(new q3a(this, context, (byte) 7));
        frameLayout.addView(td9Var, j0f.c(-1.0f, -1));
        vgb vgbVar = new vgb(this);
        vgbVar.n(350L);
        vgbVar.o(j63.h);
        vgbVar.C = false;
        vgbVar.m = false;
        td9Var.setItemAnimator(vgbVar);
        frameLayout.addView(ugbVar, j0f.e(-1, -2, 55));
        frameLayout.addView(q95Var, j0f.e(-1, 32, 55));
        addView(i58Var, j0f.e(-1, -2, 55));
        ygb ygbVar = new ygb(this, context);
        this.r = ygbVar;
        ygbVar.setClickable(true);
        ygbVar.setOrientation(1);
        ygbVar.setPadding(pl.M(10.0f) + fhbVar.s0, pl.M(10.0f), pl.M(10.0f) + fhbVar.s0, pl.M(10.0f));
        jwb.h(i2, fhbVar.H0, ygbVar);
        b61 b61Var = new b61(fhbVar.H0, context, true);
        this.w = b61Var;
        b61Var.setOnClickListener(new tgb(this, (byte) 1));
        b61Var.f();
        ygbVar.addView(b61Var, j0f.r(-1, 48, 87));
        b61 b61Var2 = new b61(fhbVar.H0, context, false);
        this.x = b61Var2;
        b61Var2.setOnClickListener(new tgb(this, b));
        b61Var2.f();
        ygbVar.addView(b61Var2, j0f.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        jwb.h(i2, fhbVar.H0, view);
        addView(view, j0f.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(ygbVar, j0f.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = pl.K3(bjc.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || io9.s(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = pl.K3(bjc.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || io9.s(" ", str, lowerCase2)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList = user.usernames;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.TL_username tL_username = arrayList.get(i);
                    if (tL_username.active && pl.K3(tL_username.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String lowerCase3 = pl.K3(chat.title).toLowerCase();
            if (lowerCase3.startsWith(str) || io9.s(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = pl.K3(ne2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || io9.s(" ", str, lowerCase4)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
            if (arrayList2 != null) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                    if (tL_username2.active && pl.K3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = fhb.T1;
            arrayList.addAll(kh7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                lm6 lm6Var = this.b;
                if (i2 >= lm6Var.m()) {
                    break;
                }
                long j = lm6Var.j(i2);
                if (!((Boolean) lm6Var.n(i2)).booleanValue()) {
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
        fhb fhbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(fhbVar.j1);
            hashMap.putAll(fhbVar.k1);
        } else if (i == 5) {
            arrayList.addAll(fhbVar.z1);
        } else if (i == 1) {
            int i2 = fhb.T1;
            ArrayList C0 = fhbVar.C0();
            for (int i3 = 0; i3 < C0.size(); i3 = iwe.c(i3, 1, ((TLRPC.User) C0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(fhbVar.m1);
        } else if (i == 3) {
            arrayList.addAll(fhbVar.n1);
            hashMap.putAll(fhbVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        ugb ugbVar = this.y;
        ugbVar.setText("");
        ugbVar.setVisibility(i == 0 ? 8 : 0);
        ugbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        td9 td9Var = this.f;
        if (i4 != 0) {
            td9Var.z0(0);
        }
        td9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -a10.d(150.0f, Math.min(pl.M(150.0f), this.y.L), 0);
        while (true) {
            td9 td9Var = this.f;
            if (i >= td9Var.getChildCount()) {
                return f;
            }
            View childAt = td9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        qd qdVar;
        if (i != rt7.V || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (qdVar = this.H) == null || this.I != chatFull.id) {
            return;
        }
        qdVar.b(350L);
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
        fhb fhbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = fhb.T1;
                TLRPC.User X1 = kh7.s1(fhbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !bjc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
            int i5 = fhb.T1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, fhbVar.H0, context);
            alertDialog$Builder.a.U = ag6.M0(2131744133, null);
            xq8.y(null, 2131752562, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = fhb.T1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, fhbVar.H0, context2);
        alertDialog$Builder2.a.U = ag6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(ag6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new ot0((Object) this, j, (Object) arrayList, (byte) 10));
        xq8.y(null, 2131752562, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        fhb fhbVar = this.a0;
        b61 b61Var = this.x;
        int i2 = 0;
        b61 b61Var2 = this.w;
        if (i == 0) {
            b61Var2.setShowZero(false);
            b61Var2.setEnabled(true);
            b61Var2.c(0, z);
            if (fhbVar.B1) {
                b61Var2.i(ag6.M0(2131744149, null), z, true);
            } else if (fhbVar.P1) {
                b61Var2.i(ag6.M0(2131744149, null), z, true);
            } else {
                int i3 = fhbVar.y1;
                if (i3 == 1) {
                    b61Var2.i(ag6.M0(fhbVar.A1 ? 2131744214 : 2131744153, null), z, true);
                } else {
                    b61Var2.i(ag6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            b61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            b61Var2.setShowZero(false);
            b61Var2.setEnabled(true);
            b61Var2.i(ag6.M0(2131744148, null), z, true);
            b61Var2.c(arrayList.size(), z);
            b61Var.setVisibility(8);
            return;
        }
        ygb ygbVar = this.r;
        if (i == 3) {
            int size = fhb.H0(arrayList, this.d).size();
            fhbVar.p1 = size;
            b61Var2.i(ag6.M0(2131744149, null), z, true);
            b61Var2.setShowZero(false);
            ygbVar.a(size <= 0, z);
            b61Var2.c(size, z);
            b61Var2.setEnabled(size > 0);
            b61Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            b61Var2.setShowZero(false);
            b61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                b61Var2.i(ag6.M0(2131744149, null), z, true);
                b61Var2.c(0, z);
            } else {
                b61Var2.i(ag6.M0(2131744154, null), z, true);
                b61Var2.c(arrayList.size(), z);
            }
            b61Var.setVisibility(8);
            return;
        }
        if (i == 5) {
            b61Var2.setShowZero(true);
            b61Var2.setEnabled(!arrayList.isEmpty());
            b61Var2.c(arrayList.size(), z);
            b61Var.setVisibility(8);
            return;
        }
        if (i != 6) {
            if (i == 4) {
                int size2 = fhb.H0(fhbVar.j1, fhbVar.k1).size();
                fhbVar.l1 = size2;
                b61Var2.i(ag6.M0(2131744149, null), z, true);
                b61Var2.setShowZero(false);
                ygbVar.a(false, z);
                b61Var2.c(size2, z);
                b61Var2.setEnabled(true);
                b61Var.setVisibility(8);
                return;
            }
            return;
        }
        b61Var2.setShowZero(false);
        b61Var2.setEnabled(true);
        b61Var2.i(ag6.M0(2131744148, null), z, true);
        int i4 = fhb.T1;
        mdb O1 = kh7.s1(fhbVar.a).O1();
        if (!O1.O) {
            while (true) {
                lm6 lm6Var = this.b;
                if (i2 >= lm6Var.m()) {
                    break;
                }
                long j = lm6Var.j(i2);
                ((Boolean) lm6Var.n(i2)).getClass();
                O1.L.contains(Long.valueOf(j));
                i2++;
            }
        } else {
            b61Var2.c(arrayList.size(), z);
        }
        b61Var.setVisibility(8);
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int S;
        fhb fhbVar = this.a0;
        ArrayList arrayList2 = fhbVar.z1;
        HashMap hashMap = fhbVar.o1;
        ArrayList arrayList3 = fhbVar.n1;
        ArrayList arrayList4 = fhbVar.m1;
        HashMap hashMap2 = fhbVar.k1;
        ArrayList arrayList5 = fhbVar.j1;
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
        if (this.a == 3 && (fhbVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    fhbVar.D1 = i2;
                }
            } else {
                this.S = fhbVar.D1;
                fhbVar.D1 = 3;
            }
        }
        HashSet H0 = fhb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            if (i3 >= arrayList.size()) {
                break;
            }
            qgb qgbVar = (qgb) arrayList.get(i3);
            if (qgbVar != null) {
                byte b = qgbVar.i;
                if (b > 0) {
                    qgbVar.k = fhbVar.D1 == b;
                    qgbVar.l = false;
                } else {
                    TLRPC.User user = qgbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        qgbVar.k = contains;
                        qgbVar.l = !contains && H0.contains(Long.valueOf(qgbVar.g.id));
                    } else {
                        TLRPC.Chat chat = qgbVar.h;
                        if (chat != null) {
                            qgbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            qgbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            td9 td9Var = this.f;
            if (i4 >= td9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = td9Var.getChildAt(i4);
            if ((childAt instanceof ehb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                qgb qgbVar2 = (qgb) arrayList.get(S);
                ehb ehbVar = (ehb) childAt;
                ehbVar.c(qgbVar2.k || qgbVar2.l, z);
                TLRPC.Chat chat2 = qgbVar2.h;
                if (chat2 != null) {
                    ehbVar.b(z, fhbVar.E0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (qgbVar2.l && !qgbVar2.k) {
                        r8 = 0.5f;
                    }
                    ehbVar.b(z, r8);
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
        wgb wgbVar;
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
        q95 q95Var = this.E;
        fhb fhbVar = this.a0;
        if (i3 != 0) {
            i58 i58Var = this.F;
            if (i3 == 1) {
                i58Var.e(ag6.M0(2131744168, null));
                i58Var.d(true);
                ((ee0) i58Var.e).c(false, 0.0f);
                arrayList4.add(qgb.d());
                arrayList4.add(qgb.c());
                arrayList4.size();
                arrayList4.add(qgb.e());
                arrayList4.add(qgb.f());
                M2 = pl.M(56.0f) + 0.0f + pl.M(150.0f) + pl.M(32.0f);
                q95Var.setText(ag6.M0(2131744169, null));
                i(z);
                this.G = true;
            } else if (i3 == 2) {
                i58Var.e(ag6.M0(2131744163, null));
                i58Var.d(true);
                ((ee0) i58Var.e).c(false, 0.0f);
                arrayList4.add(qgb.d());
                arrayList4.add(qgb.c());
                arrayList4.size();
                arrayList4.add(qgb.e());
                arrayList4.add(qgb.f());
                M2 = pl.M(56.0f) + 0.0f + pl.M(150.0f) + pl.M(32.0f);
                q95Var.setText(ag6.M0(2131744164, null));
                i(z);
                this.G = true;
            } else if (i3 == 3) {
                i58Var.e(ag6.M0(2131744161, null));
                i58Var.d(true);
                ((ee0) i58Var.e).c(false, 0.0f);
                arrayList4.add(qgb.d());
                arrayList4.add(qgb.c());
                arrayList4.size();
                arrayList4.add(qgb.e());
                arrayList4.add(qgb.f());
                M2 = pl.M(56.0f) + 0.0f + pl.M(150.0f) + pl.M(32.0f);
                q95Var.setText(ag6.M0(2131744162, null));
                i(z);
                this.G = true;
            } else if (i3 == 5) {
                i58Var.e(ag6.M0(2131744172, null));
                i58Var.d(fhbVar.E1);
                ((ee0) i58Var.e).c(false, 0.0f);
                arrayList4.add(qgb.d());
                arrayList4.add(qgb.c());
                arrayList4.size();
                arrayList4.add(qgb.e());
                arrayList4.add(qgb.f());
                M2 = pl.M(56.0f) + 0.0f + pl.M(150.0f) + pl.M(32.0f);
                q95Var.setText(ag6.M0(2131744173, null));
                i(z);
                this.G = true;
            } else if (i3 == 6) {
                i58Var.e(ag6.M0(2131744170, null));
                i58Var.d(true);
                ((ee0) i58Var.e).c(false, 0.0f);
                arrayList4.add(qgb.d());
                arrayList4.add(qgb.c());
                arrayList4.size();
                arrayList4.add(qgb.e());
                arrayList4.add(qgb.f());
                M2 = pl.M(56.0f) + 0.0f + pl.M(150.0f) + pl.M(32.0f);
                q95Var.setText(ag6.M0(2131744171, null));
                i(z);
                this.G = true;
            } else if (i3 == 4) {
                i58Var.e(ag6.M0(2131744165, null));
                i58Var.d(true);
                ((ee0) i58Var.e).c(false, 0.0f);
                arrayList4.add(qgb.d());
                arrayList4.add(qgb.c());
                arrayList4.size();
                arrayList4.add(qgb.e());
                arrayList4.add(qgb.f());
                M = pl.M(56.0f) + 0.0f + pl.M(150.0f) + pl.M(32.0f);
                q95Var.setText(ag6.M0(2131744166, null));
                i(z);
                this.G = true;
                boolean isEmpty = TextUtils.isEmpty(this.J);
                if (this.a != 0) {
                    String lowerCase = pl.K3(this.J).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = fhb.T1;
                        arrayList = new ArrayList();
                        kh7 s1 = kh7.s1(fhbVar.a);
                        ArrayList arrayList5 = s1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (s1.x(dialog)) {
                                boolean D = uh3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User X12 = s1.X1(Long.valueOf(j));
                                    if (X12 != null && !X12.bot && X12.id != 777000 && !bjc.D(X12)) {
                                        arrayList.add(X12);
                                    }
                                } else if (uh3.y(j) && (M02 = s1.M0(Long.valueOf(-dialog.id))) != null && !ne2.c0(M02)) {
                                    arrayList.add(M02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = fhbVar.O1 && (i4 == 3 || i4 == 6);
                        kh7 s12 = kh7.s1(fhbVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = s12.y;
                        ConcurrentHashMap concurrentHashMap = ix2.r(fhbVar.a).g0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (fhbVar.Q1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                ix2.r(fhbVar.a).A(0L, false);
                            }
                            fhbVar.Q1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (uh3.D(dialog2.id)) {
                                TLRPC.User X13 = s12.X1(Long.valueOf(dialog2.id));
                                if (X13 != null && !X13.bot && X13.id != 777000 && !bjc.D(X13) && !X13.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(X13.id)) != null))) {
                                    hashMap.put(Long.valueOf(X13.id), Boolean.TRUE);
                                    arrayList6.add(X13);
                                }
                            } else if (z3 && uh3.y(dialog2.id) && (M0 = s12.M0(Long.valueOf(-dialog2.id))) != null && !ne2.V(M0)) {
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
                                if (!hashMap.containsKey(l) && (X1 = s12.X1(l)) != null && !X1.bot && X1.id != 777000 && !bjc.D(X1)) {
                                    arrayList6.add(X1);
                                    hashMap.put(Long.valueOf(X1.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet H0 = fhb.H0(arrayList8, hashMap2);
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
                                qgb i13 = qgb.i(user, contains, !contains && H0.contains(Long.valueOf(user.id)));
                                int i14 = this.a;
                                i13.m = i14 == 2 || i14 == 4;
                                arrayList4.add(i13);
                                f += pl.M(56.0f);
                                i10 = i12 + 1;
                                i2 = i11;
                            } else {
                                int i15 = i9;
                                int i16 = i10;
                                if (tLObject2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                                    boolean containsKey = hashMap2.containsKey(Long.valueOf(chat.id));
                                    i2 = i15;
                                    qgb qgbVar = new qgb(3, true);
                                    qgbVar.h = chat;
                                    qgbVar.k = containsKey;
                                    int i17 = this.a;
                                    qgbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(qgbVar);
                                    f += pl.M(56.0f);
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
                                qgb i19 = qgb.i(user2, contains2, !contains2 && H0.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += pl.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                qgb qgbVar2 = new qgb(3, true);
                                qgbVar2.h = chat2;
                                qgbVar2.k = containsKey2;
                                int i21 = this.a;
                                qgbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(qgbVar2);
                                f += pl.M(56.0f);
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
                            arrayList4.add(new qgb(5, false));
                            f += pl.M(150.0f);
                        }
                        td9 td9Var = this.f;
                        float measuredHeight = (td9Var != null ? ((td9Var.getMeasuredHeight() - td9Var.getPaddingTop()) - td9Var.getPaddingBottom()) + (fhbVar.d ? this.U : 0) : ((pl.q.y - pl.M(56.0f)) - pl.n) - pl.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            qgb qgbVar3 = new qgb(-1, false);
                            qgbVar3.p = (int) measuredHeight;
                            arrayList4.add(qgbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                wgbVar = this.n;
                if (wgbVar != null) {
                    if (!z || fhbVar.D1 == 0) {
                        wgbVar.f();
                    } else {
                        wgbVar.E(arrayList3, arrayList4);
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
            wgbVar = this.n;
            if (wgbVar != null) {
            }
            this.e.invalidate();
        }
        this.G = false;
        q95Var.setVisibility(8);
        int i22 = fhb.T1;
        int i23 = fhbVar.a;
        ArrayList arrayList10 = fhbVar.n1;
        ArrayList arrayList11 = fhbVar.j1;
        HashSet hashSet = fhbVar.q1;
        ArrayList arrayList12 = fhbVar.m1;
        ArrayList arrayList13 = kh7.s1(i23).O1().T;
        qgb qgbVar4 = new qgb(-1, false);
        qgbVar4.o = 24;
        arrayList4.add(qgbVar4);
        if (fhbVar.B1) {
            String M03 = ag6.M0(2131748532, null);
            qgb qgbVar5 = new qgb(11, false);
            qgbVar5.e = M03;
            arrayList4.add(qgbVar5);
            qgbVar4.o = pl.M(72.0f) + qgbVar4.o;
        } else if (fhbVar.v1 && (fhbVar.P1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M04 = fhbVar.P1 ? ag6.M0(2131744167, null) : ag6.M0(fhbVar.A1 ? 2131744215 : 2131744156, null);
            if (fhbVar.A1) {
                G = ag6.M0(2131744216, null);
            } else {
                int i24 = fhbVar.G1;
                G = i24 != Integer.MAX_VALUE ? ag6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : ag6.M0(2131744159, null);
            }
            qgb qgbVar6 = new qgb(4, false);
            qgbVar6.e = M04;
            qgbVar6.f = G;
            arrayList4.add(qgbVar6);
            qgbVar4.o = pl.M(72.0f) + qgbVar4.o;
        } else {
            String M05 = ag6.M0(fhbVar.A1 ? 2131744213 : 2131744113, null);
            qgb qgbVar7 = new qgb(8, false);
            qgbVar7.e = M05;
            arrayList4.add(qgbVar7);
            qgbVar4.o = pl.M(50.0f) + qgbVar4.o;
            TLRPC.InputPeer inputPeer = fhbVar.i1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                qgb i25 = qgb.i(nic.h(fhbVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                qgbVar4.o = pl.M(62.0f) + qgbVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                qgb i26 = qgb.i(kh7.s1(fhbVar.a).X1(Long.valueOf(fhbVar.i1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                qgbVar4.o = pl.M(62.0f) + qgbVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M06 = kh7.s1(fhbVar.a).M0(Long.valueOf(fhbVar.i1.channel_id));
                    qgb qgbVar8 = new qgb(3, true);
                    qgbVar8.h = M06;
                    qgbVar8.k = false;
                    qgbVar8.n = true;
                    arrayList4.add(qgbVar8);
                    z5 = ne2.V(M06);
                    qgbVar4.o = pl.M(104.0f) + qgbVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M07 = kh7.s1(fhbVar.a).M0(Long.valueOf(fhbVar.i1.chat_id));
                    qgb qgbVar9 = new qgb(3, true);
                    qgbVar9.h = M07;
                    qgbVar9.k = false;
                    qgbVar9.n = true;
                    arrayList4.add(qgbVar9);
                    qgbVar4.o = pl.M(104.0f) + qgbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                qgb g = qgb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                qgbVar4.o = pl.M(12.0f) + qgbVar4.o;
                if (z4) {
                    String M08 = ag6.M0(fhbVar.A1 ? 2131744212 : 2131744108, null);
                    qgb qgbVar10 = new qgb(8, false);
                    qgbVar10.e = M08;
                    arrayList4.add(qgbVar10);
                    qgbVar4.o = pl.M(40.0f) + qgbVar4.o;
                }
                if (z4 || fhbVar.B1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    qgb h = qgb.h(4, fhbVar.l1, fhbVar.D1 == 4);
                    arrayList4.add(h);
                    qgbVar4.o = pl.M(56.0f) + qgbVar4.o;
                    if (fhbVar.l1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = fhbVar.k1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = kh7.s1(fhbVar.a).X1((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = kh7.s1(fhbVar.a).X1((Long) arrayList11.get(0));
                        }
                    }
                    qgb h2 = qgb.h(2, arrayList12.size(), fhbVar.D1 == 2);
                    arrayList4.add(h2);
                    qgbVar4.o = pl.M(56.0f) + qgbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = kh7.s1(fhbVar.a).X1((Long) arrayList12.get(0));
                    }
                    ArrayList C0 = fhbVar.C0();
                    qgb h3 = qgb.h(1, C0.size(), fhbVar.D1 == 1);
                    arrayList4.add(h3);
                    qgbVar4.o = pl.M(56.0f) + qgbVar4.o;
                    if (C0.size() == 1 && (C0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) C0.get(0);
                    }
                    qgb h4 = qgb.h(3, fhbVar.p1, fhbVar.D1 == 3);
                    arrayList4.add(h4);
                    qgbVar4.o = pl.M(56.0f) + qgbVar4.o;
                    if (fhbVar.p1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = fhbVar.o1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = kh7.s1(fhbVar.a).X1((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = kh7.s1(fhbVar.a).X1((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = kh7.s1(fhbVar.a).O1().N;
                    boolean z12 = fhbVar.A1;
                    arrayList4.add(qgb.g(pl.P2(i27 <= 0 ? ag6.M0(z12 ? 2131744223 : 2131744314, null) : ag6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), lvb.Xc, 0, new rgb(this, (byte) 3), fhbVar.H0)));
                    qgbVar4.o = pl.M(80.0f) + qgbVar4.o;
                }
                if (!fhbVar.P1) {
                    if (fhbVar.A1 && !fhbVar.B1) {
                        if (fhbVar.w1) {
                            arrayList4.add(qgb.b(ag6.M0(2131748540, null), "", 5));
                            qgbVar4.o = pl.M(50.0f) + qgbVar4.o;
                            arrayList4.add(qgb.b(ag6.M0(2131748546, null), "", 6));
                            qgbVar4.o = pl.M(50.0f) + qgbVar4.o;
                            arrayList4.add(qgb.g(null));
                            qgbVar4.o = pl.M(12.0f) + qgbVar4.o;
                        } else {
                            arrayList4.add(qgb.b(ag6.M0(2131748545, null), "", 5));
                            qgbVar4.o = pl.M(50.0f) + qgbVar4.o;
                            arrayList4.add(qgb.g(ag6.M0(2131748544, null)));
                            qgbVar4.o = pl.M(30.0f) + qgbVar4.o;
                        }
                    }
                    if (fhbVar.A1) {
                        String M09 = ag6.M0(2131744225, null);
                        boolean z13 = fhbVar.r1;
                        qgb qgbVar11 = new qgb(7, false);
                        qgbVar11.c = (byte) 2;
                        qgbVar11.e = M09;
                        qgbVar11.k = z13;
                        arrayList4.add(qgbVar11);
                        qgbVar4.o = pl.M(50.0f) + qgbVar4.o;
                    }
                    if (!fhbVar.B1) {
                        String M010 = ag6.M0(2131744327, null);
                        boolean z14 = fhbVar.s1;
                        qgb qgbVar12 = new qgb(7, false);
                        qgbVar12.c = (byte) 0;
                        qgbVar12.e = M010;
                        qgbVar12.k = z14;
                        arrayList4.add(qgbVar12);
                        qgbVar4.o = pl.M(50.0f) + qgbVar4.o;
                    }
                    if (!fhbVar.A1 && !fhbVar.B1) {
                        String M011 = ag6.M0(z4 ? 2131744253 : z5 ? 2131744252 : 2131744247, null);
                        boolean z15 = fhbVar.t1;
                        qgb qgbVar13 = new qgb(7, false);
                        qgbVar13.c = (byte) 1;
                        qgbVar13.e = M011;
                        qgbVar13.k = z15;
                        arrayList4.add(qgbVar13);
                        qgbVar4.o = pl.M(50.0f) + qgbVar4.o;
                    }
                }
                z6 = fhbVar.A1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || fhbVar.B1) {
                    arrayList4.add(qgb.g(null));
                    qgbVar4.o = pl.M(12.0f) + qgbVar4.o;
                } else if (!fhbVar.P1 && fhbVar.u1 && fhbVar.S1 != null) {
                    if (z6) {
                        G3 = ag6.M0(z4 ? 2131744218 : z5 ? 2131744220 : 2131744219, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = fhbVar.G1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = ag6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(qgb.g(G3));
                    qgbVar4.o = pl.M(f2) + qgbVar4.o;
                }
                if (fhbVar.t1 || fhbVar.A1 || fhbVar.B1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = fhbVar.i1;
                    long m = inputPeer2 != null ? uh3.m(inputPeer2) : nic.h(fhbVar.a).e();
                    kh7.s1(fhbVar.a).O1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(ag6.M0(2131744384, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                gdb b = kh7.s1(fhbVar.a).O1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(ag6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(qgb.b(ag6.M0(2131744406, null), sb, 1));
                    qgbVar4.o = pl.M(50.0f) + qgbVar4.o;
                }
                if (!fhbVar.P1 && ((!fhbVar.u1 || fhbVar.S1 == null) && !(z8 = fhbVar.A1) && !fhbVar.B1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = fhbVar.G1;
                        G2 = ag6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = ag6.M0(z4 ? 2131744218 : z7 ? 2131744220 : 2131744219, null);
                    }
                    arrayList4.add(qgb.g(G2));
                    qgbVar4.o = pl.M(f2) + qgbVar4.o;
                }
                if (fhbVar.t1 && fhbVar.u1 && fhbVar.S1 != null) {
                    String M012 = ag6.M0(2131744271, null);
                    BitmapDrawable bitmapDrawable = fhbVar.R1;
                    qgb qgbVar14 = new qgb(9, false);
                    qgbVar14.e = M012;
                    qgbVar14.d = bitmapDrawable;
                    qgbVar14.q = (byte) 0;
                    arrayList4.add(qgbVar14);
                    qgbVar4.o = pl.M(50.0f) + qgbVar4.o;
                    arrayList4.add(qgb.g(ag6.M0(2131744270, null)));
                    qgbVar4.o = pl.M(72.0f) + qgbVar4.o;
                }
                if (fhbVar.B1) {
                    arrayList4.add(qgb.b(ag6.M0(2131748540, null), "", 5));
                    qgbVar4.o = pl.M(50.0f) + qgbVar4.o;
                    arrayList4.add(qgb.g(null));
                    qgbVar4.o = pl.M(52.0f) + qgbVar4.o;
                }
                if (fhbVar.A1 && fhbVar.r1) {
                    String M013 = ag6.M0(2131748549, null);
                    qgb qgbVar15 = new qgb(8, false);
                    qgbVar15.e = M013;
                    arrayList4.add(qgbVar15);
                    qgbVar4.o = pl.M(40.0f) + qgbVar4.o;
                    qgb qgbVar16 = new qgb(10, false);
                    qgbVar16.q = (byte) 8;
                    arrayList4.add(qgbVar16);
                    qgbVar4.o = pl.M(75.0f) + qgbVar4.o;
                    arrayList4.add(qgb.g(ag6.M0(2131748547, null)));
                    qgbVar4.o = pl.M(50.0f) + qgbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            qgb g2 = qgb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            qgbVar4.o = pl.M(12.0f) + qgbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!fhbVar.P1) {
            }
            z6 = fhbVar.A1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(qgb.g(null));
            qgbVar4.o = pl.M(12.0f) + qgbVar4.o;
            if (fhbVar.t1) {
            }
            z7 = z5;
            if (!fhbVar.P1) {
                if (z8) {
                }
                arrayList4.add(qgb.g(G2));
                qgbVar4.o = pl.M(f2) + qgbVar4.o;
            }
            if (fhbVar.t1) {
                String M0122 = ag6.M0(2131744271, null);
                BitmapDrawable bitmapDrawable2 = fhbVar.R1;
                qgb qgbVar142 = new qgb(9, false);
                qgbVar142.e = M0122;
                qgbVar142.d = bitmapDrawable2;
                qgbVar142.q = (byte) 0;
                arrayList4.add(qgbVar142);
                qgbVar4.o = pl.M(50.0f) + qgbVar4.o;
                arrayList4.add(qgb.g(ag6.M0(2131744270, null)));
                qgbVar4.o = pl.M(72.0f) + qgbVar4.o;
            }
            if (fhbVar.B1) {
            }
            if (fhbVar.A1) {
                String M0132 = ag6.M0(2131748549, null);
                qgb qgbVar152 = new qgb(8, false);
                qgbVar152.e = M0132;
                arrayList4.add(qgbVar152);
                qgbVar4.o = pl.M(40.0f) + qgbVar4.o;
                qgb qgbVar162 = new qgb(10, false);
                qgbVar162.q = (byte) 8;
                arrayList4.add(qgbVar162);
                qgbVar4.o = pl.M(75.0f) + qgbVar4.o;
                arrayList4.add(qgb.g(ag6.M0(2131748547, null)));
                qgbVar4.o = pl.M(50.0f) + qgbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!fhbVar.P1) {
        }
        z6 = fhbVar.A1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(qgb.g(null));
        qgbVar4.o = pl.M(12.0f) + qgbVar4.o;
        if (fhbVar.t1) {
        }
        z7 = z5;
        if (!fhbVar.P1) {
        }
        if (fhbVar.t1) {
        }
        if (fhbVar.B1) {
        }
        if (fhbVar.A1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.J);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        wgbVar = this.n;
        if (wgbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        q95 q95Var = this.E;
        if (q95Var == null) {
            return;
        }
        byte b = 0;
        if (fhb.H0(this.c, this.d).size() > 0) {
            q95Var.a(ag6.M0(2131743226, null), new tgb(this, b));
            return;
        }
        if (z) {
            q95Var.setRightText(null);
            return;
        }
        aj ajVar = q95Var.b;
        ajVar.c(null, false, true);
        ajVar.setOnClickListener(null);
        ajVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        ugb ugbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet H0 = fhb.H0(this.c, this.d);
        int i = this.a;
        fhb fhbVar = this.a0;
        if (i == 3) {
            fhbVar.p1 = H0.size();
        } else if (i == 4) {
            fhbVar.l1 = H0.size();
        }
        kh7 s1 = kh7.s1(fhbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            ugbVar = this.y;
            ArrayList arrayList4 = ugbVar.e;
            arrayList = ugbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            ch5 ch5Var = (ch5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(ch5Var.getUid()))) {
                arrayList2.add(ch5Var);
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
                        ch5 ch5Var2 = new ch5(getContext(), X1, null, true, fhbVar.H0);
                        ch5Var2.setOnClickListener(this);
                        arrayList3.add(ch5Var2);
                    }
                } else if (((ch5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        s9a s9aVar = ugbVar.d;
        ArrayList arrayList5 = s9aVar.e;
        ArrayList arrayList6 = s9aVar.d;
        ArrayList arrayList7 = s9aVar.f;
        chb chbVar = (chb) s9aVar.n;
        chbVar.I = true;
        ArrayList arrayList8 = chbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = s9aVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((ch5) arrayList2.get(i4)).setOnClickListener(null);
        }
        s9aVar.c();
        if (z) {
            s9aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            s9aVar.b = animatorSet;
            animatorSet.addListener(new bhb(s9aVar, arrayList2, objArr == true ? 1 : 0));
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
                ch5 ch5Var3 = (ch5) arrayList2.get(i5);
                arrayList5.add(ch5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(ch5Var3, (Property<ch5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ch5Var3, (Property<ch5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ch5Var3, (Property<ch5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                ch5 ch5Var4 = (ch5) arrayList3.get(i6);
                arrayList6.add(ch5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(ch5Var4, (Property<ch5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ch5Var4, (Property<ch5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ch5Var4, (Property<ch5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                s9aVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            s9aVar.b = null;
            s9aVar.c = false;
            chbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            s9aVar.addView((View) arrayList3.get(i8));
        }
        s9aVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        ugb ugbVar = this.y;
        if (z || this.V || getTranslationX() != 0.0f) {
            this.O = false;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            ugbVar.setTranslationY(c);
        } else if (!this.O || Math.abs(this.P - c) > 1.0f) {
            this.O = true;
            ValueAnimator valueAnimator2 = this.Q;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.Q = null;
            }
            float translationY = ugbVar.getTranslationY();
            this.P = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new saa(this, (byte) 26));
            this.Q.addListener(new kcb(this, (byte) 3));
            this.Q.setInterpolator(new LinearInterpolator());
            this.Q.setDuration(180L);
            this.Q.start();
        }
        boolean z3 = this.G;
        i58 i58Var = this.F;
        if (!z3) {
            i58Var.setVisibility(8);
            return;
        }
        i58Var.setVisibility(0);
        float f = -i58Var.getHeight();
        int i = 0;
        while (true) {
            td9 td9Var = this.f;
            if (i >= td9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = td9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.R != z2) {
            this.R = z2;
            ((ee0) i58Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        i58Var.setTranslationY(Math.max(pl.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = fhb.T1;
        rt7.f(this.a0.a).b(this, rt7.V);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ugb ugbVar = this.y;
        if (!ugbVar.e.contains(view)) {
            return;
        }
        ch5 ch5Var = (ch5) view;
        if (!ch5Var.E) {
            ch5 ch5Var2 = ugbVar.f;
            if (ch5Var2 != null) {
                ch5Var2.a();
                ugbVar.f = null;
            }
            ugbVar.f = ch5Var;
            ch5Var.b();
            return;
        }
        ugbVar.f = null;
        s9a s9aVar = ugbVar.d;
        chb chbVar = (chb) s9aVar.n;
        chbVar.I = true;
        chbVar.e.remove(ch5Var);
        ch5Var.setOnClickListener(null);
        s9aVar.c();
        s9aVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        s9aVar.b = animatorSet;
        animatorSet.addListener(new ik8((Object) s9aVar, (Object) ch5Var, (byte) 18));
        ArrayList arrayList = s9aVar.h;
        arrayList.clear();
        arrayList.add(ch5Var);
        ArrayList arrayList2 = s9aVar.d;
        arrayList2.clear();
        s9aVar.e.clear();
        arrayList2.add(ch5Var);
        ArrayList arrayList3 = s9aVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(ch5Var, (Property<ch5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(ch5Var, (Property<ch5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(ch5Var, (Property<ch5, Float>) View.ALPHA, 1.0f, 0.0f));
        s9aVar.requestLayout();
        long uid = ch5Var.getUid();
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
        int i = fhb.T1;
        rt7.f(this.a0.a).n(this, rt7.V);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = fhb.T1;
        fhb fhbVar = this.a0;
        int i4 = fhbVar.e;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, pl.m + (this.a == 0 ? 0 : pl.M(56.0f)), 0, 0);
        boolean z = this.W;
        boolean z2 = fhbVar.d;
        ygb ygbVar = this.r;
        td9 td9Var = this.f;
        if (z != z2) {
            float c = c();
            if (fhbVar.d && c + Math.min(pl.M(150.0f), this.y.L) > td9Var.getPaddingTop()) {
                i96 i96Var = new i96(getContext(), 2, 0.7f);
                i96Var.a = 1;
                i96Var.p = -pl.M(56.0f);
                this.h.v0(i96Var);
            }
            int i5 = this.a;
            boolean z3 = fhbVar.d;
            View view = this.s;
            if (i5 == 0) {
                ygbVar.setTranslationY(z3 ? this.U : 0.0f);
                view.setTranslationY(fhbVar.d ? this.U : 0.0f);
            } else {
                int i6 = this.U;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = ygbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    ygbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                ygbVar.d = ofFloat;
                ofFloat.addUpdateListener(new xgb(ygbVar, (byte) 1));
                ygbVar.d.addListener(new kcb(ygbVar, (byte) 4));
                ygbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = ygbVar.d;
                j63 j63Var = hb.w;
                valueAnimator2.setInterpolator(j63Var);
                ygbVar.d.start();
                view.setTranslationY(fhbVar.d ? this.U : -r5);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(j63Var).withEndAction(new rgb(this, b)).start();
            }
            this.W = fhbVar.d;
        }
        td9Var.setPadding(0, 0, 0, ygbVar.getMeasuredHeight());
    }
}
