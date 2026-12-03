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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class nfb extends FrameLayout implements View.OnClickListener, as7 {
    public final i95 E;
    public final z38 F;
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
    public final /* synthetic */ sfb a0;
    public final bm6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final mc9 f;
    public final w86 h;
    public final ifb n;
    public final lfb r;
    public final View s;
    public final b61 w;
    public final b61 x;
    public final gfb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nfb(sfb sfbVar, Context context) {
        super(context);
        this.a0 = sfbVar;
        this.b = new bm6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = sfb.T1;
        i95 i95Var = new i95(context, sfbVar.H0);
        this.E = i95Var;
        gfb gfbVar = new gfb(this, context, sfbVar.H0, new dfb(this, (byte) 4));
        this.y = gfbVar;
        int i2 = wtb.h5;
        uub.h(i2, sfbVar.H0, gfbVar);
        gfbVar.setOnSearchTextChange(new efb(this, (byte) 3));
        z38 z38Var = new z38(context, sfbVar.H0);
        this.F = z38Var;
        z38Var.h = new dfb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, pl.M(56.0f) + pl.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, sye.e(-1, -1, es7.D1));
        mc9 mc9Var = new mc9(context, sfbVar.H0);
        this.f = mc9Var;
        mc9Var.setClipToPadding(false);
        mc9Var.setTranslateSelector(true);
        byte b = 2;
        ifb ifbVar = new ifb(this, context, sfbVar.H0, gfbVar, new ab8(sfbVar, b));
        this.n = ifbVar;
        mc9Var.setAdapter(ifbVar);
        ifbVar.h = mc9Var;
        w86 w86Var = new w86();
        this.h = w86Var;
        mc9Var.setLayoutManager(w86Var);
        mc9Var.setOnScrollListener(new z62(this, b));
        mc9Var.setOnItemClickListener(new k2a(this, context, (byte) 7));
        frameLayout.addView(mc9Var, sye.c(-1.0f, -1));
        hfb hfbVar = new hfb(this);
        hfbVar.n(350L);
        hfbVar.o(k63.h);
        hfbVar.C = false;
        hfbVar.m = false;
        mc9Var.setItemAnimator(hfbVar);
        frameLayout.addView(gfbVar, sye.e(-1, -2, 55));
        frameLayout.addView(i95Var, sye.e(-1, 32, 55));
        addView(z38Var, sye.e(-1, -2, 55));
        lfb lfbVar = new lfb(this, context);
        this.r = lfbVar;
        lfbVar.setClickable(true);
        lfbVar.setOrientation(1);
        lfbVar.setPadding(pl.M(10.0f) + sfbVar.s0, pl.M(10.0f), pl.M(10.0f) + sfbVar.s0, pl.M(10.0f));
        uub.h(i2, sfbVar.H0, lfbVar);
        b61 b61Var = new b61(sfbVar.H0, context, true);
        this.w = b61Var;
        b61Var.setOnClickListener(new ffb(this, (byte) 1));
        b61Var.f();
        lfbVar.addView(b61Var, sye.r(-1, 48, 87));
        b61 b61Var2 = new b61(sfbVar.H0, context, false);
        this.x = b61Var2;
        b61Var2.setOnClickListener(new ffb(this, b));
        b61Var2.f();
        lfbVar.addView(b61Var2, sye.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        uub.h(i2, sfbVar.H0, view);
        addView(view, sye.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(lfbVar, sye.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = pl.K3(mhc.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || ep9.s(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = pl.K3(mhc.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || ep9.s(" ", str, lowerCase2)) {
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
            if (lowerCase3.startsWith(str) || ep9.s(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = pl.K3(oe2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || ep9.s(" ", str, lowerCase4)) {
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
            int i = sfb.T1;
            arrayList.addAll(ah7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                bm6 bm6Var = this.b;
                if (i2 >= bm6Var.m()) {
                    break;
                }
                long j = bm6Var.j(i2);
                if (!((Boolean) bm6Var.n(i2)).booleanValue()) {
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
        sfb sfbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(sfbVar.j1);
            hashMap.putAll(sfbVar.k1);
        } else if (i == 5) {
            arrayList.addAll(sfbVar.z1);
        } else if (i == 1) {
            int i2 = sfb.T1;
            ArrayList C0 = sfbVar.C0();
            for (int i3 = 0; i3 < C0.size(); i3 = t5f.c(i3, 1, ((TLRPC.User) C0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(sfbVar.m1);
        } else if (i == 3) {
            arrayList.addAll(sfbVar.n1);
            hashMap.putAll(sfbVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        gfb gfbVar = this.y;
        gfbVar.setText("");
        gfbVar.setVisibility(i == 0 ? 8 : 0);
        gfbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        mc9 mc9Var = this.f;
        if (i4 != 0) {
            mc9Var.z0(0);
        }
        mc9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -a10.d(150.0f, Math.min(pl.M(150.0f), this.y.L), 0);
        while (true) {
            mc9 mc9Var = this.f;
            if (i >= mc9Var.getChildCount()) {
                return f;
            }
            View childAt = mc9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        qd qdVar;
        if (i != es7.T || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (qdVar = this.H) == null || this.I != chatFull.id) {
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
        sfb sfbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = sfb.T1;
                TLRPC.User X1 = ah7.s1(sfbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !mhc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
            int i5 = sfb.T1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sfbVar.H0, context);
            alertDialog$Builder.a.U = qf6.M0(2131744176, null);
            op8.y(null, 2131752562, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = sfb.T1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, sfbVar.H0, context2);
        alertDialog$Builder2.a.U = qf6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(qf6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new ot0((Object) this, j, (Object) arrayList, (byte) 10));
        op8.y(null, 2131752562, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        sfb sfbVar = this.a0;
        b61 b61Var = this.x;
        int i2 = 0;
        b61 b61Var2 = this.w;
        if (i == 0) {
            b61Var2.setShowZero(false);
            b61Var2.setEnabled(true);
            b61Var2.c(0, z);
            if (sfbVar.B1) {
                b61Var2.i(qf6.M0(2131744192, null), z, true);
            } else if (sfbVar.P1) {
                b61Var2.i(qf6.M0(2131744192, null), z, true);
            } else {
                int i3 = sfbVar.y1;
                if (i3 == 1) {
                    b61Var2.i(qf6.M0(sfbVar.A1 ? 2131744257 : 2131744196, null), z, true);
                } else {
                    b61Var2.i(qf6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            b61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            b61Var2.setShowZero(false);
            b61Var2.setEnabled(true);
            b61Var2.i(qf6.M0(2131744191, null), z, true);
            b61Var2.c(arrayList.size(), z);
            b61Var.setVisibility(8);
            return;
        }
        lfb lfbVar = this.r;
        if (i == 3) {
            int size = sfb.H0(arrayList, this.d).size();
            sfbVar.p1 = size;
            b61Var2.i(qf6.M0(2131744192, null), z, true);
            b61Var2.setShowZero(false);
            lfbVar.a(size <= 0, z);
            b61Var2.c(size, z);
            b61Var2.setEnabled(size > 0);
            b61Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            b61Var2.setShowZero(false);
            b61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                b61Var2.i(qf6.M0(2131744192, null), z, true);
                b61Var2.c(0, z);
            } else {
                b61Var2.i(qf6.M0(2131744197, null), z, true);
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
                int size2 = sfb.H0(sfbVar.j1, sfbVar.k1).size();
                sfbVar.l1 = size2;
                b61Var2.i(qf6.M0(2131744192, null), z, true);
                b61Var2.setShowZero(false);
                lfbVar.a(false, z);
                b61Var2.c(size2, z);
                b61Var2.setEnabled(true);
                b61Var.setVisibility(8);
                return;
            }
            return;
        }
        b61Var2.setShowZero(false);
        b61Var2.setEnabled(true);
        b61Var2.i(qf6.M0(2131744191, null), z, true);
        int i4 = sfb.T1;
        xbb O1 = ah7.s1(sfbVar.a).O1();
        if (!O1.O) {
            while (true) {
                bm6 bm6Var = this.b;
                if (i2 >= bm6Var.m()) {
                    break;
                }
                long j = bm6Var.j(i2);
                ((Boolean) bm6Var.n(i2)).getClass();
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
        sfb sfbVar = this.a0;
        ArrayList arrayList2 = sfbVar.z1;
        HashMap hashMap = sfbVar.o1;
        ArrayList arrayList3 = sfbVar.n1;
        ArrayList arrayList4 = sfbVar.m1;
        HashMap hashMap2 = sfbVar.k1;
        ArrayList arrayList5 = sfbVar.j1;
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
        if (this.a == 3 && (sfbVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    sfbVar.D1 = i2;
                }
            } else {
                this.S = sfbVar.D1;
                sfbVar.D1 = 3;
            }
        }
        HashSet H0 = sfb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            if (i3 >= arrayList.size()) {
                break;
            }
            cfb cfbVar = (cfb) arrayList.get(i3);
            if (cfbVar != null) {
                byte b = cfbVar.i;
                if (b > 0) {
                    cfbVar.k = sfbVar.D1 == b;
                    cfbVar.l = false;
                } else {
                    TLRPC.User user = cfbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        cfbVar.k = contains;
                        cfbVar.l = !contains && H0.contains(Long.valueOf(cfbVar.g.id));
                    } else {
                        TLRPC.Chat chat = cfbVar.h;
                        if (chat != null) {
                            cfbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            cfbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            mc9 mc9Var = this.f;
            if (i4 >= mc9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = mc9Var.getChildAt(i4);
            if ((childAt instanceof rfb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                cfb cfbVar2 = (cfb) arrayList.get(S);
                rfb rfbVar = (rfb) childAt;
                rfbVar.c(cfbVar2.k || cfbVar2.l, z);
                TLRPC.Chat chat2 = cfbVar2.h;
                if (chat2 != null) {
                    rfbVar.b(z, sfbVar.E0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (cfbVar2.l && !cfbVar2.k) {
                        r8 = 0.5f;
                    }
                    rfbVar.b(z, r8);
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
        ifb ifbVar;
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
        i95 i95Var = this.E;
        sfb sfbVar = this.a0;
        if (i3 != 0) {
            z38 z38Var = this.F;
            if (i3 == 1) {
                z38Var.e(qf6.M0(2131744211, null));
                z38Var.d(true);
                ((ee0) z38Var.e).c(false, 0.0f);
                arrayList4.add(cfb.d());
                arrayList4.add(cfb.c());
                arrayList4.size();
                arrayList4.add(cfb.e());
                arrayList4.add(cfb.f());
                M2 = pl.M(56.0f) + 0.0f + pl.M(150.0f) + pl.M(32.0f);
                i95Var.setText(qf6.M0(2131744212, null));
                i(z);
                this.G = true;
            } else if (i3 == 2) {
                z38Var.e(qf6.M0(2131744206, null));
                z38Var.d(true);
                ((ee0) z38Var.e).c(false, 0.0f);
                arrayList4.add(cfb.d());
                arrayList4.add(cfb.c());
                arrayList4.size();
                arrayList4.add(cfb.e());
                arrayList4.add(cfb.f());
                M2 = pl.M(56.0f) + 0.0f + pl.M(150.0f) + pl.M(32.0f);
                i95Var.setText(qf6.M0(2131744207, null));
                i(z);
                this.G = true;
            } else if (i3 == 3) {
                z38Var.e(qf6.M0(2131744204, null));
                z38Var.d(true);
                ((ee0) z38Var.e).c(false, 0.0f);
                arrayList4.add(cfb.d());
                arrayList4.add(cfb.c());
                arrayList4.size();
                arrayList4.add(cfb.e());
                arrayList4.add(cfb.f());
                M2 = pl.M(56.0f) + 0.0f + pl.M(150.0f) + pl.M(32.0f);
                i95Var.setText(qf6.M0(2131744205, null));
                i(z);
                this.G = true;
            } else if (i3 == 5) {
                z38Var.e(qf6.M0(2131744215, null));
                z38Var.d(sfbVar.E1);
                ((ee0) z38Var.e).c(false, 0.0f);
                arrayList4.add(cfb.d());
                arrayList4.add(cfb.c());
                arrayList4.size();
                arrayList4.add(cfb.e());
                arrayList4.add(cfb.f());
                M2 = pl.M(56.0f) + 0.0f + pl.M(150.0f) + pl.M(32.0f);
                i95Var.setText(qf6.M0(2131744216, null));
                i(z);
                this.G = true;
            } else if (i3 == 6) {
                z38Var.e(qf6.M0(2131744213, null));
                z38Var.d(true);
                ((ee0) z38Var.e).c(false, 0.0f);
                arrayList4.add(cfb.d());
                arrayList4.add(cfb.c());
                arrayList4.size();
                arrayList4.add(cfb.e());
                arrayList4.add(cfb.f());
                M2 = pl.M(56.0f) + 0.0f + pl.M(150.0f) + pl.M(32.0f);
                i95Var.setText(qf6.M0(2131744214, null));
                i(z);
                this.G = true;
            } else if (i3 == 4) {
                z38Var.e(qf6.M0(2131744208, null));
                z38Var.d(true);
                ((ee0) z38Var.e).c(false, 0.0f);
                arrayList4.add(cfb.d());
                arrayList4.add(cfb.c());
                arrayList4.size();
                arrayList4.add(cfb.e());
                arrayList4.add(cfb.f());
                M = pl.M(56.0f) + 0.0f + pl.M(150.0f) + pl.M(32.0f);
                i95Var.setText(qf6.M0(2131744209, null));
                i(z);
                this.G = true;
                boolean isEmpty = TextUtils.isEmpty(this.J);
                if (this.a != 0) {
                    String lowerCase = pl.K3(this.J).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = sfb.T1;
                        arrayList = new ArrayList();
                        ah7 s1 = ah7.s1(sfbVar.a);
                        ArrayList arrayList5 = s1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (s1.x(dialog)) {
                                boolean D = vh3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User X12 = s1.X1(Long.valueOf(j));
                                    if (X12 != null && !X12.bot && X12.id != 777000 && !mhc.D(X12)) {
                                        arrayList.add(X12);
                                    }
                                } else if (vh3.y(j) && (M02 = s1.M0(Long.valueOf(-dialog.id))) != null && !oe2.c0(M02)) {
                                    arrayList.add(M02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = sfbVar.O1 && (i4 == 3 || i4 == 6);
                        ah7 s12 = ah7.s1(sfbVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = s12.y;
                        ConcurrentHashMap concurrentHashMap = jx2.r(sfbVar.a).g0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (sfbVar.Q1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                jx2.r(sfbVar.a).A(0L, false);
                            }
                            sfbVar.Q1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (vh3.D(dialog2.id)) {
                                TLRPC.User X13 = s12.X1(Long.valueOf(dialog2.id));
                                if (X13 != null && !X13.bot && X13.id != 777000 && !mhc.D(X13) && !X13.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(X13.id)) != null))) {
                                    hashMap.put(Long.valueOf(X13.id), Boolean.TRUE);
                                    arrayList6.add(X13);
                                }
                            } else if (z3 && vh3.y(dialog2.id) && (M0 = s12.M0(Long.valueOf(-dialog2.id))) != null && !oe2.V(M0)) {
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
                                if (!hashMap.containsKey(l) && (X1 = s12.X1(l)) != null && !X1.bot && X1.id != 777000 && !mhc.D(X1)) {
                                    arrayList6.add(X1);
                                    hashMap.put(Long.valueOf(X1.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet H0 = sfb.H0(arrayList8, hashMap2);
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
                                cfb i13 = cfb.i(user, contains, !contains && H0.contains(Long.valueOf(user.id)));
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
                                    cfb cfbVar = new cfb(3, true);
                                    cfbVar.h = chat;
                                    cfbVar.k = containsKey;
                                    int i17 = this.a;
                                    cfbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(cfbVar);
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
                                cfb i19 = cfb.i(user2, contains2, !contains2 && H0.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += pl.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                cfb cfbVar2 = new cfb(3, true);
                                cfbVar2.h = chat2;
                                cfbVar2.k = containsKey2;
                                int i21 = this.a;
                                cfbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(cfbVar2);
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
                            arrayList4.add(new cfb(5, false));
                            f += pl.M(150.0f);
                        }
                        mc9 mc9Var = this.f;
                        float measuredHeight = (mc9Var != null ? ((mc9Var.getMeasuredHeight() - mc9Var.getPaddingTop()) - mc9Var.getPaddingBottom()) + (sfbVar.d ? this.U : 0) : ((pl.q.y - pl.M(56.0f)) - pl.n) - pl.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            cfb cfbVar3 = new cfb(-1, false);
                            cfbVar3.p = (int) measuredHeight;
                            arrayList4.add(cfbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                ifbVar = this.n;
                if (ifbVar != null) {
                    if (!z || sfbVar.D1 == 0) {
                        ifbVar.f();
                    } else {
                        ifbVar.E(arrayList3, arrayList4);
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
            ifbVar = this.n;
            if (ifbVar != null) {
            }
            this.e.invalidate();
        }
        this.G = false;
        i95Var.setVisibility(8);
        int i22 = sfb.T1;
        int i23 = sfbVar.a;
        ArrayList arrayList10 = sfbVar.n1;
        ArrayList arrayList11 = sfbVar.j1;
        HashSet hashSet = sfbVar.q1;
        ArrayList arrayList12 = sfbVar.m1;
        ArrayList arrayList13 = ah7.s1(i23).O1().T;
        cfb cfbVar4 = new cfb(-1, false);
        cfbVar4.o = 24;
        arrayList4.add(cfbVar4);
        if (sfbVar.B1) {
            String M03 = qf6.M0(2131748532, null);
            cfb cfbVar5 = new cfb(11, false);
            cfbVar5.e = M03;
            arrayList4.add(cfbVar5);
            cfbVar4.o = pl.M(72.0f) + cfbVar4.o;
        } else if (sfbVar.v1 && (sfbVar.P1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M04 = sfbVar.P1 ? qf6.M0(2131744210, null) : qf6.M0(sfbVar.A1 ? 2131744258 : 2131744199, null);
            if (sfbVar.A1) {
                G = qf6.M0(2131744259, null);
            } else {
                int i24 = sfbVar.G1;
                G = i24 != Integer.MAX_VALUE ? qf6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : qf6.M0(2131744202, null);
            }
            cfb cfbVar6 = new cfb(4, false);
            cfbVar6.e = M04;
            cfbVar6.f = G;
            arrayList4.add(cfbVar6);
            cfbVar4.o = pl.M(72.0f) + cfbVar4.o;
        } else {
            String M05 = qf6.M0(sfbVar.A1 ? 2131744256 : 2131744156, null);
            cfb cfbVar7 = new cfb(8, false);
            cfbVar7.e = M05;
            arrayList4.add(cfbVar7);
            cfbVar4.o = pl.M(50.0f) + cfbVar4.o;
            TLRPC.InputPeer inputPeer = sfbVar.i1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                cfb i25 = cfb.i(ygc.h(sfbVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                cfbVar4.o = pl.M(62.0f) + cfbVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                cfb i26 = cfb.i(ah7.s1(sfbVar.a).X1(Long.valueOf(sfbVar.i1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                cfbVar4.o = pl.M(62.0f) + cfbVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M06 = ah7.s1(sfbVar.a).M0(Long.valueOf(sfbVar.i1.channel_id));
                    cfb cfbVar8 = new cfb(3, true);
                    cfbVar8.h = M06;
                    cfbVar8.k = false;
                    cfbVar8.n = true;
                    arrayList4.add(cfbVar8);
                    z5 = oe2.V(M06);
                    cfbVar4.o = pl.M(104.0f) + cfbVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M07 = ah7.s1(sfbVar.a).M0(Long.valueOf(sfbVar.i1.chat_id));
                    cfb cfbVar9 = new cfb(3, true);
                    cfbVar9.h = M07;
                    cfbVar9.k = false;
                    cfbVar9.n = true;
                    arrayList4.add(cfbVar9);
                    cfbVar4.o = pl.M(104.0f) + cfbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                cfb g = cfb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                cfbVar4.o = pl.M(12.0f) + cfbVar4.o;
                if (z4) {
                    String M08 = qf6.M0(sfbVar.A1 ? 2131744255 : 2131744151, null);
                    cfb cfbVar10 = new cfb(8, false);
                    cfbVar10.e = M08;
                    arrayList4.add(cfbVar10);
                    cfbVar4.o = pl.M(40.0f) + cfbVar4.o;
                }
                if (z4 || sfbVar.B1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    cfb h = cfb.h(4, sfbVar.l1, sfbVar.D1 == 4);
                    arrayList4.add(h);
                    cfbVar4.o = pl.M(56.0f) + cfbVar4.o;
                    if (sfbVar.l1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = sfbVar.k1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = ah7.s1(sfbVar.a).X1((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = ah7.s1(sfbVar.a).X1((Long) arrayList11.get(0));
                        }
                    }
                    cfb h2 = cfb.h(2, arrayList12.size(), sfbVar.D1 == 2);
                    arrayList4.add(h2);
                    cfbVar4.o = pl.M(56.0f) + cfbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = ah7.s1(sfbVar.a).X1((Long) arrayList12.get(0));
                    }
                    ArrayList C0 = sfbVar.C0();
                    cfb h3 = cfb.h(1, C0.size(), sfbVar.D1 == 1);
                    arrayList4.add(h3);
                    cfbVar4.o = pl.M(56.0f) + cfbVar4.o;
                    if (C0.size() == 1 && (C0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) C0.get(0);
                    }
                    cfb h4 = cfb.h(3, sfbVar.p1, sfbVar.D1 == 3);
                    arrayList4.add(h4);
                    cfbVar4.o = pl.M(56.0f) + cfbVar4.o;
                    if (sfbVar.p1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = sfbVar.o1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = ah7.s1(sfbVar.a).X1((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = ah7.s1(sfbVar.a).X1((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = ah7.s1(sfbVar.a).O1().N;
                    boolean z12 = sfbVar.A1;
                    arrayList4.add(cfb.g(pl.P2(i27 <= 0 ? qf6.M0(z12 ? 2131744266 : 2131744357, null) : qf6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), wtb.Xc, 0, new dfb(this, (byte) 3), sfbVar.H0)));
                    cfbVar4.o = pl.M(80.0f) + cfbVar4.o;
                }
                if (!sfbVar.P1) {
                    if (sfbVar.A1 && !sfbVar.B1) {
                        if (sfbVar.w1) {
                            arrayList4.add(cfb.b(qf6.M0(2131748540, null), "", 5));
                            cfbVar4.o = pl.M(50.0f) + cfbVar4.o;
                            arrayList4.add(cfb.b(qf6.M0(2131748546, null), "", 6));
                            cfbVar4.o = pl.M(50.0f) + cfbVar4.o;
                            arrayList4.add(cfb.g(null));
                            cfbVar4.o = pl.M(12.0f) + cfbVar4.o;
                        } else {
                            arrayList4.add(cfb.b(qf6.M0(2131748545, null), "", 5));
                            cfbVar4.o = pl.M(50.0f) + cfbVar4.o;
                            arrayList4.add(cfb.g(qf6.M0(2131748544, null)));
                            cfbVar4.o = pl.M(30.0f) + cfbVar4.o;
                        }
                    }
                    if (sfbVar.A1) {
                        String M09 = qf6.M0(2131744268, null);
                        boolean z13 = sfbVar.r1;
                        cfb cfbVar11 = new cfb(7, false);
                        cfbVar11.c = (byte) 2;
                        cfbVar11.e = M09;
                        cfbVar11.k = z13;
                        arrayList4.add(cfbVar11);
                        cfbVar4.o = pl.M(50.0f) + cfbVar4.o;
                    }
                    if (!sfbVar.B1) {
                        String M010 = qf6.M0(2131744370, null);
                        boolean z14 = sfbVar.s1;
                        cfb cfbVar12 = new cfb(7, false);
                        cfbVar12.c = (byte) 0;
                        cfbVar12.e = M010;
                        cfbVar12.k = z14;
                        arrayList4.add(cfbVar12);
                        cfbVar4.o = pl.M(50.0f) + cfbVar4.o;
                    }
                    if (!sfbVar.A1 && !sfbVar.B1) {
                        String M011 = qf6.M0(z4 ? 2131744296 : z5 ? 2131744295 : 2131744290, null);
                        boolean z15 = sfbVar.t1;
                        cfb cfbVar13 = new cfb(7, false);
                        cfbVar13.c = (byte) 1;
                        cfbVar13.e = M011;
                        cfbVar13.k = z15;
                        arrayList4.add(cfbVar13);
                        cfbVar4.o = pl.M(50.0f) + cfbVar4.o;
                    }
                }
                z6 = sfbVar.A1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || sfbVar.B1) {
                    arrayList4.add(cfb.g(null));
                    cfbVar4.o = pl.M(12.0f) + cfbVar4.o;
                } else if (!sfbVar.P1 && sfbVar.u1 && sfbVar.S1 != null) {
                    if (z6) {
                        G3 = qf6.M0(z4 ? 2131744261 : z5 ? 2131744263 : 2131744262, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = sfbVar.G1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = qf6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(cfb.g(G3));
                    cfbVar4.o = pl.M(f2) + cfbVar4.o;
                }
                if (sfbVar.t1 || sfbVar.A1 || sfbVar.B1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = sfbVar.i1;
                    long m = inputPeer2 != null ? vh3.m(inputPeer2) : ygc.h(sfbVar.a).e();
                    ah7.s1(sfbVar.a).O1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(qf6.M0(2131744427, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                rbb b = ah7.s1(sfbVar.a).O1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(qf6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(cfb.b(qf6.M0(2131744449, null), sb, 1));
                    cfbVar4.o = pl.M(50.0f) + cfbVar4.o;
                }
                if (!sfbVar.P1 && ((!sfbVar.u1 || sfbVar.S1 == null) && !(z8 = sfbVar.A1) && !sfbVar.B1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = sfbVar.G1;
                        G2 = qf6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = qf6.M0(z4 ? 2131744261 : z7 ? 2131744263 : 2131744262, null);
                    }
                    arrayList4.add(cfb.g(G2));
                    cfbVar4.o = pl.M(f2) + cfbVar4.o;
                }
                if (sfbVar.t1 && sfbVar.u1 && sfbVar.S1 != null) {
                    String M012 = qf6.M0(2131744314, null);
                    BitmapDrawable bitmapDrawable = sfbVar.R1;
                    cfb cfbVar14 = new cfb(9, false);
                    cfbVar14.e = M012;
                    cfbVar14.d = bitmapDrawable;
                    cfbVar14.q = (byte) 0;
                    arrayList4.add(cfbVar14);
                    cfbVar4.o = pl.M(50.0f) + cfbVar4.o;
                    arrayList4.add(cfb.g(qf6.M0(2131744313, null)));
                    cfbVar4.o = pl.M(72.0f) + cfbVar4.o;
                }
                if (sfbVar.B1) {
                    arrayList4.add(cfb.b(qf6.M0(2131748540, null), "", 5));
                    cfbVar4.o = pl.M(50.0f) + cfbVar4.o;
                    arrayList4.add(cfb.g(null));
                    cfbVar4.o = pl.M(52.0f) + cfbVar4.o;
                }
                if (sfbVar.A1 && sfbVar.r1) {
                    String M013 = qf6.M0(2131748549, null);
                    cfb cfbVar15 = new cfb(8, false);
                    cfbVar15.e = M013;
                    arrayList4.add(cfbVar15);
                    cfbVar4.o = pl.M(40.0f) + cfbVar4.o;
                    cfb cfbVar16 = new cfb(10, false);
                    cfbVar16.q = (byte) 8;
                    arrayList4.add(cfbVar16);
                    cfbVar4.o = pl.M(75.0f) + cfbVar4.o;
                    arrayList4.add(cfb.g(qf6.M0(2131748547, null)));
                    cfbVar4.o = pl.M(50.0f) + cfbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            cfb g2 = cfb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            cfbVar4.o = pl.M(12.0f) + cfbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!sfbVar.P1) {
            }
            z6 = sfbVar.A1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(cfb.g(null));
            cfbVar4.o = pl.M(12.0f) + cfbVar4.o;
            if (sfbVar.t1) {
            }
            z7 = z5;
            if (!sfbVar.P1) {
                if (z8) {
                }
                arrayList4.add(cfb.g(G2));
                cfbVar4.o = pl.M(f2) + cfbVar4.o;
            }
            if (sfbVar.t1) {
                String M0122 = qf6.M0(2131744314, null);
                BitmapDrawable bitmapDrawable2 = sfbVar.R1;
                cfb cfbVar142 = new cfb(9, false);
                cfbVar142.e = M0122;
                cfbVar142.d = bitmapDrawable2;
                cfbVar142.q = (byte) 0;
                arrayList4.add(cfbVar142);
                cfbVar4.o = pl.M(50.0f) + cfbVar4.o;
                arrayList4.add(cfb.g(qf6.M0(2131744313, null)));
                cfbVar4.o = pl.M(72.0f) + cfbVar4.o;
            }
            if (sfbVar.B1) {
            }
            if (sfbVar.A1) {
                String M0132 = qf6.M0(2131748549, null);
                cfb cfbVar152 = new cfb(8, false);
                cfbVar152.e = M0132;
                arrayList4.add(cfbVar152);
                cfbVar4.o = pl.M(40.0f) + cfbVar4.o;
                cfb cfbVar162 = new cfb(10, false);
                cfbVar162.q = (byte) 8;
                arrayList4.add(cfbVar162);
                cfbVar4.o = pl.M(75.0f) + cfbVar4.o;
                arrayList4.add(cfb.g(qf6.M0(2131748547, null)));
                cfbVar4.o = pl.M(50.0f) + cfbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!sfbVar.P1) {
        }
        z6 = sfbVar.A1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(cfb.g(null));
        cfbVar4.o = pl.M(12.0f) + cfbVar4.o;
        if (sfbVar.t1) {
        }
        z7 = z5;
        if (!sfbVar.P1) {
        }
        if (sfbVar.t1) {
        }
        if (sfbVar.B1) {
        }
        if (sfbVar.A1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.J);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        ifbVar = this.n;
        if (ifbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        i95 i95Var = this.E;
        if (i95Var == null) {
            return;
        }
        byte b = 0;
        if (sfb.H0(this.c, this.d).size() > 0) {
            i95Var.a(qf6.M0(2131743269, null), new ffb(this, b));
            return;
        }
        if (z) {
            i95Var.setRightText(null);
            return;
        }
        aj ajVar = i95Var.b;
        ajVar.c(null, false, true);
        ajVar.setOnClickListener(null);
        ajVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        gfb gfbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet H0 = sfb.H0(this.c, this.d);
        int i = this.a;
        sfb sfbVar = this.a0;
        if (i == 3) {
            sfbVar.p1 = H0.size();
        } else if (i == 4) {
            sfbVar.l1 = H0.size();
        }
        ah7 s1 = ah7.s1(sfbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            gfbVar = this.y;
            ArrayList arrayList4 = gfbVar.e;
            arrayList = gfbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            vg5 vg5Var = (vg5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(vg5Var.getUid()))) {
                arrayList2.add(vg5Var);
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
                        vg5 vg5Var2 = new vg5(getContext(), X1, null, true, sfbVar.H0);
                        vg5Var2.setOnClickListener(this);
                        arrayList3.add(vg5Var2);
                    }
                } else if (((vg5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        l8a l8aVar = gfbVar.d;
        ArrayList arrayList5 = l8aVar.e;
        ArrayList arrayList6 = l8aVar.d;
        ArrayList arrayList7 = l8aVar.f;
        pfb pfbVar = (pfb) l8aVar.n;
        pfbVar.I = true;
        ArrayList arrayList8 = pfbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = l8aVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((vg5) arrayList2.get(i4)).setOnClickListener(null);
        }
        l8aVar.c();
        if (z) {
            l8aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            l8aVar.b = animatorSet;
            animatorSet.addListener(new ofb(l8aVar, arrayList2, objArr == true ? 1 : 0));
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
                vg5 vg5Var3 = (vg5) arrayList2.get(i5);
                arrayList5.add(vg5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(vg5Var3, (Property<vg5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(vg5Var3, (Property<vg5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(vg5Var3, (Property<vg5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                vg5 vg5Var4 = (vg5) arrayList3.get(i6);
                arrayList6.add(vg5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(vg5Var4, (Property<vg5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(vg5Var4, (Property<vg5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(vg5Var4, (Property<vg5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                l8aVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            l8aVar.b = null;
            l8aVar.c = false;
            pfbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            l8aVar.addView((View) arrayList3.get(i8));
        }
        l8aVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        gfb gfbVar = this.y;
        if (z || this.V || getTranslationX() != 0.0f) {
            this.O = false;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            gfbVar.setTranslationY(c);
        } else if (!this.O || Math.abs(this.P - c) > 1.0f) {
            this.O = true;
            ValueAnimator valueAnimator2 = this.Q;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.Q = null;
            }
            float translationY = gfbVar.getTranslationY();
            this.P = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new dja(this, (byte) 22));
            this.Q.addListener(new rb9((Object) this, (byte) 29));
            this.Q.setInterpolator(new LinearInterpolator());
            this.Q.setDuration(180L);
            this.Q.start();
        }
        boolean z3 = this.G;
        z38 z38Var = this.F;
        if (!z3) {
            z38Var.setVisibility(8);
            return;
        }
        z38Var.setVisibility(0);
        float f = -z38Var.getHeight();
        int i = 0;
        while (true) {
            mc9 mc9Var = this.f;
            if (i >= mc9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = mc9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.R != z2) {
            this.R = z2;
            ((ee0) z38Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        z38Var.setTranslationY(Math.max(pl.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = sfb.T1;
        es7.f(this.a0.a).b(this, es7.T);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        gfb gfbVar = this.y;
        if (!gfbVar.e.contains(view)) {
            return;
        }
        vg5 vg5Var = (vg5) view;
        if (!vg5Var.E) {
            vg5 vg5Var2 = gfbVar.f;
            if (vg5Var2 != null) {
                vg5Var2.a();
                gfbVar.f = null;
            }
            gfbVar.f = vg5Var;
            vg5Var.b();
            return;
        }
        gfbVar.f = null;
        l8a l8aVar = gfbVar.d;
        pfb pfbVar = (pfb) l8aVar.n;
        pfbVar.I = true;
        pfbVar.e.remove(vg5Var);
        vg5Var.setOnClickListener(null);
        l8aVar.c();
        l8aVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        l8aVar.b = animatorSet;
        animatorSet.addListener(new aj8((Object) l8aVar, (Object) vg5Var, (byte) 18));
        ArrayList arrayList = l8aVar.h;
        arrayList.clear();
        arrayList.add(vg5Var);
        ArrayList arrayList2 = l8aVar.d;
        arrayList2.clear();
        l8aVar.e.clear();
        arrayList2.add(vg5Var);
        ArrayList arrayList3 = l8aVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(vg5Var, (Property<vg5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(vg5Var, (Property<vg5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(vg5Var, (Property<vg5, Float>) View.ALPHA, 1.0f, 0.0f));
        l8aVar.requestLayout();
        long uid = vg5Var.getUid();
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
        int i = sfb.T1;
        es7.f(this.a0.a).n(this, es7.T);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = sfb.T1;
        sfb sfbVar = this.a0;
        int i4 = sfbVar.e;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, pl.m + (this.a == 0 ? 0 : pl.M(56.0f)), 0, 0);
        boolean z = this.W;
        boolean z2 = sfbVar.d;
        lfb lfbVar = this.r;
        mc9 mc9Var = this.f;
        if (z != z2) {
            float c = c();
            if (sfbVar.d && c + Math.min(pl.M(150.0f), this.y.L) > mc9Var.getPaddingTop()) {
                y86 y86Var = new y86(getContext(), 2, 0.7f);
                y86Var.a = 1;
                y86Var.p = -pl.M(56.0f);
                this.h.v0(y86Var);
            }
            int i5 = this.a;
            boolean z3 = sfbVar.d;
            View view = this.s;
            if (i5 == 0) {
                lfbVar.setTranslationY(z3 ? this.U : 0.0f);
                view.setTranslationY(sfbVar.d ? this.U : 0.0f);
            } else {
                int i6 = this.U;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = lfbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    lfbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                lfbVar.d = ofFloat;
                ofFloat.addUpdateListener(new jfb(lfbVar, (byte) 1));
                lfbVar.d.addListener(new kfb(lfbVar, b));
                lfbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = lfbVar.d;
                k63 k63Var = hb.w;
                valueAnimator2.setInterpolator(k63Var);
                lfbVar.d.start();
                view.setTranslationY(sfbVar.d ? this.U : -r5);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(k63Var).withEndAction(new dfb(this, b)).start();
            }
            this.W = sfbVar.d;
        }
        mc9Var.setPadding(0, 0, 0, lfbVar.getMeasuredHeight());
    }
}
