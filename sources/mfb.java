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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class mfb extends FrameLayout implements View.OnClickListener, zr7 {
    public final g95 E;
    public final y38 F;
    public boolean G;
    public pd H;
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
    public final /* synthetic */ rfb a0;
    public final zl6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final lc9 f;
    public final u86 h;
    public final hfb n;
    public final kfb r;
    public final View s;
    public final a61 w;
    public final a61 x;
    public final ffb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mfb(rfb rfbVar, Context context) {
        super(context);
        this.a0 = rfbVar;
        this.b = new zl6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = rfb.T1;
        g95 g95Var = new g95(context, rfbVar.H0);
        this.E = g95Var;
        ffb ffbVar = new ffb(this, context, rfbVar.H0, new cfb(this, (byte) 4));
        this.y = ffbVar;
        int i2 = wtb.h5;
        uub.h(i2, rfbVar.H0, ffbVar);
        ffbVar.setOnSearchTextChange(new dfb(this, (byte) 3));
        y38 y38Var = new y38(context, rfbVar.H0);
        this.F = y38Var;
        y38Var.h = new cfb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, ol.M(56.0f) + ol.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, sye.e(-1, -1, ds7.D1));
        lc9 lc9Var = new lc9(context, rfbVar.H0);
        this.f = lc9Var;
        lc9Var.setClipToPadding(false);
        lc9Var.setTranslateSelector(true);
        byte b = 2;
        hfb hfbVar = new hfb(this, context, rfbVar.H0, ffbVar, new za8(rfbVar, b));
        this.n = hfbVar;
        lc9Var.setAdapter(hfbVar);
        hfbVar.h = lc9Var;
        u86 u86Var = new u86();
        this.h = u86Var;
        lc9Var.setLayoutManager(u86Var);
        lc9Var.setOnScrollListener(new y62(this, b));
        lc9Var.setOnItemClickListener(new j2a(this, context, (byte) 7));
        frameLayout.addView(lc9Var, sye.c(-1.0f, -1));
        gfb gfbVar = new gfb(this);
        gfbVar.n(350L);
        gfbVar.o(j63.h);
        gfbVar.C = false;
        gfbVar.m = false;
        lc9Var.setItemAnimator(gfbVar);
        frameLayout.addView(ffbVar, sye.e(-1, -2, 55));
        frameLayout.addView(g95Var, sye.e(-1, 32, 55));
        addView(y38Var, sye.e(-1, -2, 55));
        kfb kfbVar = new kfb(this, context);
        this.r = kfbVar;
        kfbVar.setClickable(true);
        kfbVar.setOrientation(1);
        kfbVar.setPadding(ol.M(10.0f) + rfbVar.s0, ol.M(10.0f), ol.M(10.0f) + rfbVar.s0, ol.M(10.0f));
        uub.h(i2, rfbVar.H0, kfbVar);
        a61 a61Var = new a61(rfbVar.H0, context, true);
        this.w = a61Var;
        a61Var.setOnClickListener(new efb(this, (byte) 1));
        a61Var.f();
        kfbVar.addView(a61Var, sye.r(-1, 48, 87));
        a61 a61Var2 = new a61(rfbVar.H0, context, false);
        this.x = a61Var2;
        a61Var2.setOnClickListener(new efb(this, b));
        a61Var2.f();
        kfbVar.addView(a61Var2, sye.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        uub.h(i2, rfbVar.H0, view);
        addView(view, sye.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(kfbVar, sye.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = ol.J3(lhc.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || cn9.t(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = ol.J3(lhc.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || cn9.t(" ", str, lowerCase2)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList = user.usernames;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.TL_username tL_username = arrayList.get(i);
                    if (tL_username.active && ol.J3(tL_username.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String lowerCase3 = ol.J3(chat.title).toLowerCase();
            if (lowerCase3.startsWith(str) || cn9.t(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = ol.J3(ne2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || cn9.t(" ", str, lowerCase4)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
            if (arrayList2 != null) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                    if (tL_username2.active && ol.J3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = rfb.T1;
            arrayList.addAll(yg7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                zl6 zl6Var = this.b;
                if (i2 >= zl6Var.m()) {
                    break;
                }
                long j = zl6Var.j(i2);
                if (!((Boolean) zl6Var.n(i2)).booleanValue()) {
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
        rfb rfbVar = this.a0;
        if (i == 4) {
            arrayList.addAll(rfbVar.j1);
            hashMap.putAll(rfbVar.k1);
        } else if (i == 5) {
            arrayList.addAll(rfbVar.z1);
        } else if (i == 1) {
            int i2 = rfb.T1;
            ArrayList C0 = rfbVar.C0();
            for (int i3 = 0; i3 < C0.size(); i3 = t5f.c(i3, 1, ((TLRPC.User) C0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(rfbVar.m1);
        } else if (i == 3) {
            arrayList.addAll(rfbVar.n1);
            hashMap.putAll(rfbVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        ffb ffbVar = this.y;
        ffbVar.setText("");
        ffbVar.setVisibility(i == 0 ? 8 : 0);
        ffbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        lc9 lc9Var = this.f;
        if (i4 != 0) {
            lc9Var.z0(0);
        }
        lc9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -z00.d(150.0f, Math.min(ol.M(150.0f), this.y.L), 0);
        while (true) {
            lc9 lc9Var = this.f;
            if (i >= lc9Var.getChildCount()) {
                return f;
            }
            View childAt = lc9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        pd pdVar;
        if (i != ds7.T || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (pdVar = this.H) == null || this.I != chatFull.id) {
            return;
        }
        pdVar.b(350L);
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
        rfb rfbVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = rfb.T1;
                TLRPC.User X1 = yg7.s1(rfbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !lhc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
            int i5 = rfb.T1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rfbVar.H0, context);
            alertDialog$Builder.a.U = of6.M0(2131744178, null);
            np8.y(null, 2131752562, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = rfb.T1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, rfbVar.H0, context2);
        alertDialog$Builder2.a.U = of6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(of6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new nt0((Object) this, j, (Object) arrayList, (byte) 10));
        np8.y(null, 2131752562, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        rfb rfbVar = this.a0;
        a61 a61Var = this.x;
        int i2 = 0;
        a61 a61Var2 = this.w;
        if (i == 0) {
            a61Var2.setShowZero(false);
            a61Var2.setEnabled(true);
            a61Var2.c(0, z);
            if (rfbVar.B1) {
                a61Var2.i(of6.M0(2131744194, null), z, true);
            } else if (rfbVar.P1) {
                a61Var2.i(of6.M0(2131744194, null), z, true);
            } else {
                int i3 = rfbVar.y1;
                if (i3 == 1) {
                    a61Var2.i(of6.M0(rfbVar.A1 ? 2131744259 : 2131744198, null), z, true);
                } else {
                    a61Var2.i(of6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            a61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            a61Var2.setShowZero(false);
            a61Var2.setEnabled(true);
            a61Var2.i(of6.M0(2131744193, null), z, true);
            a61Var2.c(arrayList.size(), z);
            a61Var.setVisibility(8);
            return;
        }
        kfb kfbVar = this.r;
        if (i == 3) {
            int size = rfb.H0(arrayList, this.d).size();
            rfbVar.p1 = size;
            a61Var2.i(of6.M0(2131744194, null), z, true);
            a61Var2.setShowZero(false);
            kfbVar.a(size <= 0, z);
            a61Var2.c(size, z);
            a61Var2.setEnabled(size > 0);
            a61Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            a61Var2.setShowZero(false);
            a61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                a61Var2.i(of6.M0(2131744194, null), z, true);
                a61Var2.c(0, z);
            } else {
                a61Var2.i(of6.M0(2131744199, null), z, true);
                a61Var2.c(arrayList.size(), z);
            }
            a61Var.setVisibility(8);
            return;
        }
        if (i == 5) {
            a61Var2.setShowZero(true);
            a61Var2.setEnabled(!arrayList.isEmpty());
            a61Var2.c(arrayList.size(), z);
            a61Var.setVisibility(8);
            return;
        }
        if (i != 6) {
            if (i == 4) {
                int size2 = rfb.H0(rfbVar.j1, rfbVar.k1).size();
                rfbVar.l1 = size2;
                a61Var2.i(of6.M0(2131744194, null), z, true);
                a61Var2.setShowZero(false);
                kfbVar.a(false, z);
                a61Var2.c(size2, z);
                a61Var2.setEnabled(true);
                a61Var.setVisibility(8);
                return;
            }
            return;
        }
        a61Var2.setShowZero(false);
        a61Var2.setEnabled(true);
        a61Var2.i(of6.M0(2131744193, null), z, true);
        int i4 = rfb.T1;
        wbb O1 = yg7.s1(rfbVar.a).O1();
        if (!O1.O) {
            while (true) {
                zl6 zl6Var = this.b;
                if (i2 >= zl6Var.m()) {
                    break;
                }
                long j = zl6Var.j(i2);
                ((Boolean) zl6Var.n(i2)).getClass();
                O1.L.contains(Long.valueOf(j));
                i2++;
            }
        } else {
            a61Var2.c(arrayList.size(), z);
        }
        a61Var.setVisibility(8);
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int S;
        rfb rfbVar = this.a0;
        ArrayList arrayList2 = rfbVar.z1;
        HashMap hashMap = rfbVar.o1;
        ArrayList arrayList3 = rfbVar.n1;
        ArrayList arrayList4 = rfbVar.m1;
        HashMap hashMap2 = rfbVar.k1;
        ArrayList arrayList5 = rfbVar.j1;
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
        if (this.a == 3 && (rfbVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    rfbVar.D1 = i2;
                }
            } else {
                this.S = rfbVar.D1;
                rfbVar.D1 = 3;
            }
        }
        HashSet H0 = rfb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            if (i3 >= arrayList.size()) {
                break;
            }
            bfb bfbVar = (bfb) arrayList.get(i3);
            if (bfbVar != null) {
                byte b = bfbVar.i;
                if (b > 0) {
                    bfbVar.k = rfbVar.D1 == b;
                    bfbVar.l = false;
                } else {
                    TLRPC.User user = bfbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        bfbVar.k = contains;
                        bfbVar.l = !contains && H0.contains(Long.valueOf(bfbVar.g.id));
                    } else {
                        TLRPC.Chat chat = bfbVar.h;
                        if (chat != null) {
                            bfbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            bfbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            lc9 lc9Var = this.f;
            if (i4 >= lc9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = lc9Var.getChildAt(i4);
            if ((childAt instanceof qfb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                bfb bfbVar2 = (bfb) arrayList.get(S);
                qfb qfbVar = (qfb) childAt;
                qfbVar.c(bfbVar2.k || bfbVar2.l, z);
                TLRPC.Chat chat2 = bfbVar2.h;
                if (chat2 != null) {
                    qfbVar.b(z, rfbVar.E0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (bfbVar2.l && !bfbVar2.k) {
                        r8 = 0.5f;
                    }
                    qfbVar.b(z, r8);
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
        hfb hfbVar;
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
        g95 g95Var = this.E;
        rfb rfbVar = this.a0;
        if (i3 != 0) {
            y38 y38Var = this.F;
            if (i3 == 1) {
                y38Var.e(of6.M0(2131744213, null));
                y38Var.d(true);
                ((de0) y38Var.e).c(false, 0.0f);
                arrayList4.add(bfb.d());
                arrayList4.add(bfb.c());
                arrayList4.size();
                arrayList4.add(bfb.e());
                arrayList4.add(bfb.f());
                M2 = ol.M(56.0f) + 0.0f + ol.M(150.0f) + ol.M(32.0f);
                g95Var.setText(of6.M0(2131744214, null));
                i(z);
                this.G = true;
            } else if (i3 == 2) {
                y38Var.e(of6.M0(2131744208, null));
                y38Var.d(true);
                ((de0) y38Var.e).c(false, 0.0f);
                arrayList4.add(bfb.d());
                arrayList4.add(bfb.c());
                arrayList4.size();
                arrayList4.add(bfb.e());
                arrayList4.add(bfb.f());
                M2 = ol.M(56.0f) + 0.0f + ol.M(150.0f) + ol.M(32.0f);
                g95Var.setText(of6.M0(2131744209, null));
                i(z);
                this.G = true;
            } else if (i3 == 3) {
                y38Var.e(of6.M0(2131744206, null));
                y38Var.d(true);
                ((de0) y38Var.e).c(false, 0.0f);
                arrayList4.add(bfb.d());
                arrayList4.add(bfb.c());
                arrayList4.size();
                arrayList4.add(bfb.e());
                arrayList4.add(bfb.f());
                M2 = ol.M(56.0f) + 0.0f + ol.M(150.0f) + ol.M(32.0f);
                g95Var.setText(of6.M0(2131744207, null));
                i(z);
                this.G = true;
            } else if (i3 == 5) {
                y38Var.e(of6.M0(2131744217, null));
                y38Var.d(rfbVar.E1);
                ((de0) y38Var.e).c(false, 0.0f);
                arrayList4.add(bfb.d());
                arrayList4.add(bfb.c());
                arrayList4.size();
                arrayList4.add(bfb.e());
                arrayList4.add(bfb.f());
                M2 = ol.M(56.0f) + 0.0f + ol.M(150.0f) + ol.M(32.0f);
                g95Var.setText(of6.M0(2131744218, null));
                i(z);
                this.G = true;
            } else if (i3 == 6) {
                y38Var.e(of6.M0(2131744215, null));
                y38Var.d(true);
                ((de0) y38Var.e).c(false, 0.0f);
                arrayList4.add(bfb.d());
                arrayList4.add(bfb.c());
                arrayList4.size();
                arrayList4.add(bfb.e());
                arrayList4.add(bfb.f());
                M2 = ol.M(56.0f) + 0.0f + ol.M(150.0f) + ol.M(32.0f);
                g95Var.setText(of6.M0(2131744216, null));
                i(z);
                this.G = true;
            } else if (i3 == 4) {
                y38Var.e(of6.M0(2131744210, null));
                y38Var.d(true);
                ((de0) y38Var.e).c(false, 0.0f);
                arrayList4.add(bfb.d());
                arrayList4.add(bfb.c());
                arrayList4.size();
                arrayList4.add(bfb.e());
                arrayList4.add(bfb.f());
                M = ol.M(56.0f) + 0.0f + ol.M(150.0f) + ol.M(32.0f);
                g95Var.setText(of6.M0(2131744211, null));
                i(z);
                this.G = true;
                boolean isEmpty = TextUtils.isEmpty(this.J);
                if (this.a != 0) {
                    String lowerCase = ol.J3(this.J).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = rfb.T1;
                        arrayList = new ArrayList();
                        yg7 s1 = yg7.s1(rfbVar.a);
                        ArrayList arrayList5 = s1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (s1.x(dialog)) {
                                boolean D = uh3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User X12 = s1.X1(Long.valueOf(j));
                                    if (X12 != null && !X12.bot && X12.id != 777000 && !lhc.D(X12)) {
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
                        boolean z10 = rfbVar.O1 && (i4 == 3 || i4 == 6);
                        yg7 s12 = yg7.s1(rfbVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = s12.y;
                        ConcurrentHashMap concurrentHashMap = ix2.r(rfbVar.a).g0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (rfbVar.Q1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                ix2.r(rfbVar.a).A(0L, false);
                            }
                            rfbVar.Q1 = true;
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
                                if (X13 != null && !X13.bot && X13.id != 777000 && !lhc.D(X13) && !X13.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(X13.id)) != null))) {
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
                                if (!hashMap.containsKey(l) && (X1 = s12.X1(l)) != null && !X1.bot && X1.id != 777000 && !lhc.D(X1)) {
                                    arrayList6.add(X1);
                                    hashMap.put(Long.valueOf(X1.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet H0 = rfb.H0(arrayList8, hashMap2);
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
                                bfb i13 = bfb.i(user, contains, !contains && H0.contains(Long.valueOf(user.id)));
                                int i14 = this.a;
                                i13.m = i14 == 2 || i14 == 4;
                                arrayList4.add(i13);
                                f += ol.M(56.0f);
                                i10 = i12 + 1;
                                i2 = i11;
                            } else {
                                int i15 = i9;
                                int i16 = i10;
                                if (tLObject2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                                    boolean containsKey = hashMap2.containsKey(Long.valueOf(chat.id));
                                    i2 = i15;
                                    bfb bfbVar = new bfb(3, true);
                                    bfbVar.h = chat;
                                    bfbVar.k = containsKey;
                                    int i17 = this.a;
                                    bfbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(bfbVar);
                                    f += ol.M(56.0f);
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
                                bfb i19 = bfb.i(user2, contains2, !contains2 && H0.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += ol.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                bfb bfbVar2 = new bfb(3, true);
                                bfbVar2.h = chat2;
                                bfbVar2.k = containsKey2;
                                int i21 = this.a;
                                bfbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(bfbVar2);
                                f += ol.M(56.0f);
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
                            arrayList4.add(new bfb(5, false));
                            f += ol.M(150.0f);
                        }
                        lc9 lc9Var = this.f;
                        float measuredHeight = (lc9Var != null ? ((lc9Var.getMeasuredHeight() - lc9Var.getPaddingTop()) - lc9Var.getPaddingBottom()) + (rfbVar.d ? this.U : 0) : ((ol.q.y - ol.M(56.0f)) - ol.n) - ol.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            bfb bfbVar3 = new bfb(-1, false);
                            bfbVar3.p = (int) measuredHeight;
                            arrayList4.add(bfbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                hfbVar = this.n;
                if (hfbVar != null) {
                    if (!z || rfbVar.D1 == 0) {
                        hfbVar.f();
                    } else {
                        hfbVar.E(arrayList3, arrayList4);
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
            hfbVar = this.n;
            if (hfbVar != null) {
            }
            this.e.invalidate();
        }
        this.G = false;
        g95Var.setVisibility(8);
        int i22 = rfb.T1;
        int i23 = rfbVar.a;
        ArrayList arrayList10 = rfbVar.n1;
        ArrayList arrayList11 = rfbVar.j1;
        HashSet hashSet = rfbVar.q1;
        ArrayList arrayList12 = rfbVar.m1;
        ArrayList arrayList13 = yg7.s1(i23).O1().T;
        bfb bfbVar4 = new bfb(-1, false);
        bfbVar4.o = 24;
        arrayList4.add(bfbVar4);
        if (rfbVar.B1) {
            String M03 = of6.M0(2131748532, null);
            bfb bfbVar5 = new bfb(11, false);
            bfbVar5.e = M03;
            arrayList4.add(bfbVar5);
            bfbVar4.o = ol.M(72.0f) + bfbVar4.o;
        } else if (rfbVar.v1 && (rfbVar.P1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M04 = rfbVar.P1 ? of6.M0(2131744212, null) : of6.M0(rfbVar.A1 ? 2131744260 : 2131744201, null);
            if (rfbVar.A1) {
                G = of6.M0(2131744261, null);
            } else {
                int i24 = rfbVar.G1;
                G = i24 != Integer.MAX_VALUE ? of6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : of6.M0(2131744204, null);
            }
            bfb bfbVar6 = new bfb(4, false);
            bfbVar6.e = M04;
            bfbVar6.f = G;
            arrayList4.add(bfbVar6);
            bfbVar4.o = ol.M(72.0f) + bfbVar4.o;
        } else {
            String M05 = of6.M0(rfbVar.A1 ? 2131744258 : 2131744158, null);
            bfb bfbVar7 = new bfb(8, false);
            bfbVar7.e = M05;
            arrayList4.add(bfbVar7);
            bfbVar4.o = ol.M(50.0f) + bfbVar4.o;
            TLRPC.InputPeer inputPeer = rfbVar.i1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                bfb i25 = bfb.i(xgc.h(rfbVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                bfbVar4.o = ol.M(62.0f) + bfbVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                bfb i26 = bfb.i(yg7.s1(rfbVar.a).X1(Long.valueOf(rfbVar.i1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                bfbVar4.o = ol.M(62.0f) + bfbVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M06 = yg7.s1(rfbVar.a).M0(Long.valueOf(rfbVar.i1.channel_id));
                    bfb bfbVar8 = new bfb(3, true);
                    bfbVar8.h = M06;
                    bfbVar8.k = false;
                    bfbVar8.n = true;
                    arrayList4.add(bfbVar8);
                    z5 = ne2.V(M06);
                    bfbVar4.o = ol.M(104.0f) + bfbVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M07 = yg7.s1(rfbVar.a).M0(Long.valueOf(rfbVar.i1.chat_id));
                    bfb bfbVar9 = new bfb(3, true);
                    bfbVar9.h = M07;
                    bfbVar9.k = false;
                    bfbVar9.n = true;
                    arrayList4.add(bfbVar9);
                    bfbVar4.o = ol.M(104.0f) + bfbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                bfb g = bfb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                bfbVar4.o = ol.M(12.0f) + bfbVar4.o;
                if (z4) {
                    String M08 = of6.M0(rfbVar.A1 ? 2131744257 : 2131744153, null);
                    bfb bfbVar10 = new bfb(8, false);
                    bfbVar10.e = M08;
                    arrayList4.add(bfbVar10);
                    bfbVar4.o = ol.M(40.0f) + bfbVar4.o;
                }
                if (z4 || rfbVar.B1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    bfb h = bfb.h(4, rfbVar.l1, rfbVar.D1 == 4);
                    arrayList4.add(h);
                    bfbVar4.o = ol.M(56.0f) + bfbVar4.o;
                    if (rfbVar.l1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = rfbVar.k1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = yg7.s1(rfbVar.a).X1((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = yg7.s1(rfbVar.a).X1((Long) arrayList11.get(0));
                        }
                    }
                    bfb h2 = bfb.h(2, arrayList12.size(), rfbVar.D1 == 2);
                    arrayList4.add(h2);
                    bfbVar4.o = ol.M(56.0f) + bfbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = yg7.s1(rfbVar.a).X1((Long) arrayList12.get(0));
                    }
                    ArrayList C0 = rfbVar.C0();
                    bfb h3 = bfb.h(1, C0.size(), rfbVar.D1 == 1);
                    arrayList4.add(h3);
                    bfbVar4.o = ol.M(56.0f) + bfbVar4.o;
                    if (C0.size() == 1 && (C0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) C0.get(0);
                    }
                    bfb h4 = bfb.h(3, rfbVar.p1, rfbVar.D1 == 3);
                    arrayList4.add(h4);
                    bfbVar4.o = ol.M(56.0f) + bfbVar4.o;
                    if (rfbVar.p1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = rfbVar.o1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = yg7.s1(rfbVar.a).X1((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = yg7.s1(rfbVar.a).X1((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = yg7.s1(rfbVar.a).O1().N;
                    boolean z12 = rfbVar.A1;
                    arrayList4.add(bfb.g(ol.O2(i27 <= 0 ? of6.M0(z12 ? 2131744268 : 2131744359, null) : of6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), wtb.Xc, 0, new cfb(this, (byte) 3), rfbVar.H0)));
                    bfbVar4.o = ol.M(80.0f) + bfbVar4.o;
                }
                if (!rfbVar.P1) {
                    if (rfbVar.A1 && !rfbVar.B1) {
                        if (rfbVar.w1) {
                            arrayList4.add(bfb.b(of6.M0(2131748540, null), "", 5));
                            bfbVar4.o = ol.M(50.0f) + bfbVar4.o;
                            arrayList4.add(bfb.b(of6.M0(2131748546, null), "", 6));
                            bfbVar4.o = ol.M(50.0f) + bfbVar4.o;
                            arrayList4.add(bfb.g(null));
                            bfbVar4.o = ol.M(12.0f) + bfbVar4.o;
                        } else {
                            arrayList4.add(bfb.b(of6.M0(2131748545, null), "", 5));
                            bfbVar4.o = ol.M(50.0f) + bfbVar4.o;
                            arrayList4.add(bfb.g(of6.M0(2131748544, null)));
                            bfbVar4.o = ol.M(30.0f) + bfbVar4.o;
                        }
                    }
                    if (rfbVar.A1) {
                        String M09 = of6.M0(2131744270, null);
                        boolean z13 = rfbVar.r1;
                        bfb bfbVar11 = new bfb(7, false);
                        bfbVar11.c = (byte) 2;
                        bfbVar11.e = M09;
                        bfbVar11.k = z13;
                        arrayList4.add(bfbVar11);
                        bfbVar4.o = ol.M(50.0f) + bfbVar4.o;
                    }
                    if (!rfbVar.B1) {
                        String M010 = of6.M0(2131744372, null);
                        boolean z14 = rfbVar.s1;
                        bfb bfbVar12 = new bfb(7, false);
                        bfbVar12.c = (byte) 0;
                        bfbVar12.e = M010;
                        bfbVar12.k = z14;
                        arrayList4.add(bfbVar12);
                        bfbVar4.o = ol.M(50.0f) + bfbVar4.o;
                    }
                    if (!rfbVar.A1 && !rfbVar.B1) {
                        String M011 = of6.M0(z4 ? 2131744298 : z5 ? 2131744297 : 2131744292, null);
                        boolean z15 = rfbVar.t1;
                        bfb bfbVar13 = new bfb(7, false);
                        bfbVar13.c = (byte) 1;
                        bfbVar13.e = M011;
                        bfbVar13.k = z15;
                        arrayList4.add(bfbVar13);
                        bfbVar4.o = ol.M(50.0f) + bfbVar4.o;
                    }
                }
                z6 = rfbVar.A1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || rfbVar.B1) {
                    arrayList4.add(bfb.g(null));
                    bfbVar4.o = ol.M(12.0f) + bfbVar4.o;
                } else if (!rfbVar.P1 && rfbVar.u1 && rfbVar.S1 != null) {
                    if (z6) {
                        G3 = of6.M0(z4 ? 2131744263 : z5 ? 2131744265 : 2131744264, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = rfbVar.G1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = of6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(bfb.g(G3));
                    bfbVar4.o = ol.M(f2) + bfbVar4.o;
                }
                if (rfbVar.t1 || rfbVar.A1 || rfbVar.B1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = rfbVar.i1;
                    long m = inputPeer2 != null ? uh3.m(inputPeer2) : xgc.h(rfbVar.a).e();
                    yg7.s1(rfbVar.a).O1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(of6.M0(2131744429, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                qbb b = yg7.s1(rfbVar.a).O1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(of6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(bfb.b(of6.M0(2131744451, null), sb, 1));
                    bfbVar4.o = ol.M(50.0f) + bfbVar4.o;
                }
                if (!rfbVar.P1 && ((!rfbVar.u1 || rfbVar.S1 == null) && !(z8 = rfbVar.A1) && !rfbVar.B1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = rfbVar.G1;
                        G2 = of6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = of6.M0(z4 ? 2131744263 : z7 ? 2131744265 : 2131744264, null);
                    }
                    arrayList4.add(bfb.g(G2));
                    bfbVar4.o = ol.M(f2) + bfbVar4.o;
                }
                if (rfbVar.t1 && rfbVar.u1 && rfbVar.S1 != null) {
                    String M012 = of6.M0(2131744316, null);
                    BitmapDrawable bitmapDrawable = rfbVar.R1;
                    bfb bfbVar14 = new bfb(9, false);
                    bfbVar14.e = M012;
                    bfbVar14.d = bitmapDrawable;
                    bfbVar14.q = (byte) 0;
                    arrayList4.add(bfbVar14);
                    bfbVar4.o = ol.M(50.0f) + bfbVar4.o;
                    arrayList4.add(bfb.g(of6.M0(2131744315, null)));
                    bfbVar4.o = ol.M(72.0f) + bfbVar4.o;
                }
                if (rfbVar.B1) {
                    arrayList4.add(bfb.b(of6.M0(2131748540, null), "", 5));
                    bfbVar4.o = ol.M(50.0f) + bfbVar4.o;
                    arrayList4.add(bfb.g(null));
                    bfbVar4.o = ol.M(52.0f) + bfbVar4.o;
                }
                if (rfbVar.A1 && rfbVar.r1) {
                    String M013 = of6.M0(2131748549, null);
                    bfb bfbVar15 = new bfb(8, false);
                    bfbVar15.e = M013;
                    arrayList4.add(bfbVar15);
                    bfbVar4.o = ol.M(40.0f) + bfbVar4.o;
                    bfb bfbVar16 = new bfb(10, false);
                    bfbVar16.q = (byte) 8;
                    arrayList4.add(bfbVar16);
                    bfbVar4.o = ol.M(75.0f) + bfbVar4.o;
                    arrayList4.add(bfb.g(of6.M0(2131748547, null)));
                    bfbVar4.o = ol.M(50.0f) + bfbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            bfb g2 = bfb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            bfbVar4.o = ol.M(12.0f) + bfbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!rfbVar.P1) {
            }
            z6 = rfbVar.A1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(bfb.g(null));
            bfbVar4.o = ol.M(12.0f) + bfbVar4.o;
            if (rfbVar.t1) {
            }
            z7 = z5;
            if (!rfbVar.P1) {
                if (z8) {
                }
                arrayList4.add(bfb.g(G2));
                bfbVar4.o = ol.M(f2) + bfbVar4.o;
            }
            if (rfbVar.t1) {
                String M0122 = of6.M0(2131744316, null);
                BitmapDrawable bitmapDrawable2 = rfbVar.R1;
                bfb bfbVar142 = new bfb(9, false);
                bfbVar142.e = M0122;
                bfbVar142.d = bitmapDrawable2;
                bfbVar142.q = (byte) 0;
                arrayList4.add(bfbVar142);
                bfbVar4.o = ol.M(50.0f) + bfbVar4.o;
                arrayList4.add(bfb.g(of6.M0(2131744315, null)));
                bfbVar4.o = ol.M(72.0f) + bfbVar4.o;
            }
            if (rfbVar.B1) {
            }
            if (rfbVar.A1) {
                String M0132 = of6.M0(2131748549, null);
                bfb bfbVar152 = new bfb(8, false);
                bfbVar152.e = M0132;
                arrayList4.add(bfbVar152);
                bfbVar4.o = ol.M(40.0f) + bfbVar4.o;
                bfb bfbVar162 = new bfb(10, false);
                bfbVar162.q = (byte) 8;
                arrayList4.add(bfbVar162);
                bfbVar4.o = ol.M(75.0f) + bfbVar4.o;
                arrayList4.add(bfb.g(of6.M0(2131748547, null)));
                bfbVar4.o = ol.M(50.0f) + bfbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!rfbVar.P1) {
        }
        z6 = rfbVar.A1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(bfb.g(null));
        bfbVar4.o = ol.M(12.0f) + bfbVar4.o;
        if (rfbVar.t1) {
        }
        z7 = z5;
        if (!rfbVar.P1) {
        }
        if (rfbVar.t1) {
        }
        if (rfbVar.B1) {
        }
        if (rfbVar.A1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.J);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        hfbVar = this.n;
        if (hfbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        g95 g95Var = this.E;
        if (g95Var == null) {
            return;
        }
        byte b = 0;
        if (rfb.H0(this.c, this.d).size() > 0) {
            g95Var.a(of6.M0(2131743271, null), new efb(this, b));
            return;
        }
        if (z) {
            g95Var.setRightText(null);
            return;
        }
        zi ziVar = g95Var.b;
        ziVar.c(null, false, true);
        ziVar.setOnClickListener(null);
        ziVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        ffb ffbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet H0 = rfb.H0(this.c, this.d);
        int i = this.a;
        rfb rfbVar = this.a0;
        if (i == 3) {
            rfbVar.p1 = H0.size();
        } else if (i == 4) {
            rfbVar.l1 = H0.size();
        }
        yg7 s1 = yg7.s1(rfbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            ffbVar = this.y;
            ArrayList arrayList4 = ffbVar.e;
            arrayList = ffbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            tg5 tg5Var = (tg5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(tg5Var.getUid()))) {
                arrayList2.add(tg5Var);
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
                        tg5 tg5Var2 = new tg5(getContext(), X1, null, true, rfbVar.H0);
                        tg5Var2.setOnClickListener(this);
                        arrayList3.add(tg5Var2);
                    }
                } else if (((tg5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        k8a k8aVar = ffbVar.d;
        ArrayList arrayList5 = k8aVar.e;
        ArrayList arrayList6 = k8aVar.d;
        ArrayList arrayList7 = k8aVar.f;
        ofb ofbVar = (ofb) k8aVar.n;
        ofbVar.I = true;
        ArrayList arrayList8 = ofbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = k8aVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((tg5) arrayList2.get(i4)).setOnClickListener(null);
        }
        k8aVar.c();
        if (z) {
            k8aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            k8aVar.b = animatorSet;
            animatorSet.addListener(new nfb(k8aVar, arrayList2, objArr == true ? 1 : 0));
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
                tg5 tg5Var3 = (tg5) arrayList2.get(i5);
                arrayList5.add(tg5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(tg5Var3, (Property<tg5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(tg5Var3, (Property<tg5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(tg5Var3, (Property<tg5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                tg5 tg5Var4 = (tg5) arrayList3.get(i6);
                arrayList6.add(tg5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(tg5Var4, (Property<tg5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(tg5Var4, (Property<tg5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(tg5Var4, (Property<tg5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                k8aVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            k8aVar.b = null;
            k8aVar.c = false;
            ofbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            k8aVar.addView((View) arrayList3.get(i8));
        }
        k8aVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        ffb ffbVar = this.y;
        if (z || this.V || getTranslationX() != 0.0f) {
            this.O = false;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            ffbVar.setTranslationY(c);
        } else if (!this.O || Math.abs(this.P - c) > 1.0f) {
            this.O = true;
            ValueAnimator valueAnimator2 = this.Q;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.Q = null;
            }
            float translationY = ffbVar.getTranslationY();
            this.P = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new cja(this, (byte) 22));
            this.Q.addListener(new qb9((Object) this, (byte) 29));
            this.Q.setInterpolator(new LinearInterpolator());
            this.Q.setDuration(180L);
            this.Q.start();
        }
        boolean z3 = this.G;
        y38 y38Var = this.F;
        if (!z3) {
            y38Var.setVisibility(8);
            return;
        }
        y38Var.setVisibility(0);
        float f = -y38Var.getHeight();
        int i = 0;
        while (true) {
            lc9 lc9Var = this.f;
            if (i >= lc9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = lc9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.R != z2) {
            this.R = z2;
            ((de0) y38Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        y38Var.setTranslationY(Math.max(ol.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = rfb.T1;
        ds7.f(this.a0.a).b(this, ds7.T);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ffb ffbVar = this.y;
        if (!ffbVar.e.contains(view)) {
            return;
        }
        tg5 tg5Var = (tg5) view;
        if (!tg5Var.E) {
            tg5 tg5Var2 = ffbVar.f;
            if (tg5Var2 != null) {
                tg5Var2.a();
                ffbVar.f = null;
            }
            ffbVar.f = tg5Var;
            tg5Var.b();
            return;
        }
        ffbVar.f = null;
        k8a k8aVar = ffbVar.d;
        ofb ofbVar = (ofb) k8aVar.n;
        ofbVar.I = true;
        ofbVar.e.remove(tg5Var);
        tg5Var.setOnClickListener(null);
        k8aVar.c();
        k8aVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        k8aVar.b = animatorSet;
        animatorSet.addListener(new zi8((Object) k8aVar, (Object) tg5Var, (byte) 18));
        ArrayList arrayList = k8aVar.h;
        arrayList.clear();
        arrayList.add(tg5Var);
        ArrayList arrayList2 = k8aVar.d;
        arrayList2.clear();
        k8aVar.e.clear();
        arrayList2.add(tg5Var);
        ArrayList arrayList3 = k8aVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(tg5Var, (Property<tg5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(tg5Var, (Property<tg5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(tg5Var, (Property<tg5, Float>) View.ALPHA, 1.0f, 0.0f));
        k8aVar.requestLayout();
        long uid = tg5Var.getUid();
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
        int i = rfb.T1;
        ds7.f(this.a0.a).n(this, ds7.T);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = rfb.T1;
        rfb rfbVar = this.a0;
        int i4 = rfbVar.e;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, ol.m + (this.a == 0 ? 0 : ol.M(56.0f)), 0, 0);
        boolean z = this.W;
        boolean z2 = rfbVar.d;
        kfb kfbVar = this.r;
        lc9 lc9Var = this.f;
        if (z != z2) {
            float c = c();
            if (rfbVar.d && c + Math.min(ol.M(150.0f), this.y.L) > lc9Var.getPaddingTop()) {
                w86 w86Var = new w86(getContext(), 2, 0.7f);
                w86Var.a = 1;
                w86Var.p = -ol.M(56.0f);
                this.h.v0(w86Var);
            }
            int i5 = this.a;
            boolean z3 = rfbVar.d;
            View view = this.s;
            if (i5 == 0) {
                kfbVar.setTranslationY(z3 ? this.U : 0.0f);
                view.setTranslationY(rfbVar.d ? this.U : 0.0f);
            } else {
                int i6 = this.U;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = kfbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    kfbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                kfbVar.d = ofFloat;
                ofFloat.addUpdateListener(new ifb(kfbVar, (byte) 1));
                kfbVar.d.addListener(new jfb(kfbVar, b));
                kfbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = kfbVar.d;
                j63 j63Var = hb.w;
                valueAnimator2.setInterpolator(j63Var);
                kfbVar.d.start();
                view.setTranslationY(rfbVar.d ? this.U : -r5);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(j63Var).withEndAction(new cfb(this, b)).start();
            }
            this.W = rfbVar.d;
        }
        lc9Var.setPadding(0, 0, 0, kfbVar.getMeasuredHeight());
    }
}
