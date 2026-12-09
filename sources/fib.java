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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class fib extends FrameLayout implements View.OnClickListener, zu7 {
    public final bb5 E;
    public final w68 F;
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
    public final /* synthetic */ kib a0;
    public final wn6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final hf9 f;
    public final ra6 h;
    public final bib n;
    public final dib r;
    public final View s;
    public final l61 w;
    public final l61 x;
    public final zhb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fib(kib kibVar, Context context) {
        super(context);
        this.a0 = kibVar;
        this.b = new wn6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = kib.T1;
        bb5 bb5Var = new bb5(context, kibVar.H0);
        this.E = bb5Var;
        zhb zhbVar = new zhb(this, context, kibVar.H0, new vhb(this, (byte) 4));
        this.y = zhbVar;
        int i2 = nwb.h5;
        lxb.h(i2, kibVar.H0, zhbVar);
        zhbVar.setOnSearchTextChange(new xhb(this, (byte) 3));
        w68 w68Var = new w68(context, kibVar.H0);
        this.F = w68Var;
        w68Var.h = new vhb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, bm.M(56.0f) + bm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, k1f.e(-1, -1, dv7.D1));
        hf9 hf9Var = new hf9(context, kibVar.H0);
        this.f = hf9Var;
        hf9Var.setClipToPadding(false);
        hf9Var.setTranslateSelector(true);
        byte b = 2;
        bib bibVar = new bib(this, context, kibVar.H0, zhbVar, new vd8(kibVar, b));
        this.n = bibVar;
        hf9Var.setAdapter(bibVar);
        bibVar.h = hf9Var;
        ra6 ra6Var = new ra6();
        this.h = ra6Var;
        hf9Var.setLayoutManager(ra6Var);
        hf9Var.setOnScrollListener(new h72(this, b));
        hf9Var.setOnItemClickListener(new v7a(this, context, (byte) 7));
        frameLayout.addView(hf9Var, k1f.c(-1.0f, -1));
        aib aibVar = new aib(this);
        aibVar.n(350L);
        aibVar.o(t63.h);
        aibVar.C = false;
        aibVar.m = false;
        hf9Var.setItemAnimator(aibVar);
        frameLayout.addView(zhbVar, k1f.e(-1, -2, 55));
        frameLayout.addView(bb5Var, k1f.e(-1, 32, 55));
        addView(w68Var, k1f.e(-1, -2, 55));
        dib dibVar = new dib(this, context);
        this.r = dibVar;
        dibVar.setClickable(true);
        dibVar.setOrientation(1);
        dibVar.setPadding(bm.M(10.0f) + kibVar.s0, bm.M(10.0f), bm.M(10.0f) + kibVar.s0, bm.M(10.0f));
        lxb.h(i2, kibVar.H0, dibVar);
        l61 l61Var = new l61(kibVar.H0, context, true);
        this.w = l61Var;
        l61Var.setOnClickListener(new yhb(this, (byte) 1));
        l61Var.f();
        dibVar.addView(l61Var, k1f.r(-1, 48, 87));
        l61 l61Var2 = new l61(kibVar.H0, context, false);
        this.x = l61Var2;
        l61Var2.setOnClickListener(new yhb(this, b));
        l61Var2.f();
        dibVar.addView(l61Var2, k1f.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        lxb.h(i2, kibVar.H0, view);
        addView(view, k1f.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(dibVar, k1f.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = bm.L3(bkc.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || op9.t(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = bm.L3(bkc.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || op9.t(" ", str, lowerCase2)) {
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
            if (lowerCase3.startsWith(str) || op9.t(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = bm.L3(we2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || op9.t(" ", str, lowerCase4)) {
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
            int i = kib.T1;
            arrayList.addAll(xi7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                wn6 wn6Var = this.b;
                if (i2 >= wn6Var.m()) {
                    break;
                }
                long j = wn6Var.j(i2);
                if (!((Boolean) wn6Var.n(i2)).booleanValue()) {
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
        kib kibVar = this.a0;
        if (i == 4) {
            arrayList.addAll(kibVar.j1);
            hashMap.putAll(kibVar.k1);
        } else if (i == 5) {
            arrayList.addAll(kibVar.z1);
        } else if (i == 1) {
            int i2 = kib.T1;
            ArrayList C0 = kibVar.C0();
            for (int i3 = 0; i3 < C0.size(); i3 = i8f.c(i3, 1, ((TLRPC.User) C0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(kibVar.m1);
        } else if (i == 3) {
            arrayList.addAll(kibVar.n1);
            hashMap.putAll(kibVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        zhb zhbVar = this.y;
        zhbVar.setText("");
        zhbVar.setVisibility(i == 0 ? 8 : 0);
        zhbVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        hf9 hf9Var = this.f;
        if (i4 != 0) {
            hf9Var.z0(0);
        }
        hf9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -k10.d(150.0f, Math.min(bm.M(150.0f), this.y.L), 0);
        while (true) {
            hf9 hf9Var = this.f;
            if (i >= hf9Var.getChildCount()) {
                return f;
            }
            View childAt = hf9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        de deVar;
        if (i != dv7.V || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (deVar = this.H) == null || this.I != chatFull.id) {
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
        kib kibVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = kib.T1;
                TLRPC.User X1 = xi7.s1(kibVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !bkc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
            int i5 = kib.T1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kibVar.H0, context);
            alertDialog$Builder.a.U = kh6.M0(2131744125, null);
            js8.y(null, 2131752563, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = kib.T1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, kibVar.H0, context2);
        alertDialog$Builder2.a.U = kh6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(kh6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new yt0((Object) this, j, (Object) arrayList, (byte) 10));
        js8.y(null, 2131752563, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        kib kibVar = this.a0;
        l61 l61Var = this.x;
        int i2 = 0;
        l61 l61Var2 = this.w;
        if (i == 0) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            l61Var2.c(0, z);
            if (kibVar.B1) {
                l61Var2.i(kh6.M0(2131744141, null), z, true);
            } else if (kibVar.P1) {
                l61Var2.i(kh6.M0(2131744141, null), z, true);
            } else {
                int i3 = kibVar.y1;
                if (i3 == 1) {
                    l61Var2.i(kh6.M0(kibVar.A1 ? 2131744206 : 2131744145, null), z, true);
                } else {
                    l61Var2.i(kh6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            l61Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            l61Var2.i(kh6.M0(2131744140, null), z, true);
            l61Var2.c(arrayList.size(), z);
            l61Var.setVisibility(8);
            return;
        }
        dib dibVar = this.r;
        if (i == 3) {
            int size = kib.H0(arrayList, this.d).size();
            kibVar.p1 = size;
            l61Var2.i(kh6.M0(2131744141, null), z, true);
            l61Var2.setShowZero(false);
            dibVar.a(size <= 0, z);
            l61Var2.c(size, z);
            l61Var2.setEnabled(size > 0);
            l61Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            l61Var2.setShowZero(false);
            l61Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                l61Var2.i(kh6.M0(2131744141, null), z, true);
                l61Var2.c(0, z);
            } else {
                l61Var2.i(kh6.M0(2131744146, null), z, true);
                l61Var2.c(arrayList.size(), z);
            }
            l61Var.setVisibility(8);
            return;
        }
        if (i == 5) {
            l61Var2.setShowZero(true);
            l61Var2.setEnabled(!arrayList.isEmpty());
            l61Var2.c(arrayList.size(), z);
            l61Var.setVisibility(8);
            return;
        }
        if (i != 6) {
            if (i == 4) {
                int size2 = kib.H0(kibVar.j1, kibVar.k1).size();
                kibVar.l1 = size2;
                l61Var2.i(kh6.M0(2131744141, null), z, true);
                l61Var2.setShowZero(false);
                dibVar.a(false, z);
                l61Var2.c(size2, z);
                l61Var2.setEnabled(true);
                l61Var.setVisibility(8);
                return;
            }
            return;
        }
        l61Var2.setShowZero(false);
        l61Var2.setEnabled(true);
        l61Var2.i(kh6.M0(2131744140, null), z, true);
        int i4 = kib.T1;
        reb O1 = xi7.s1(kibVar.a).O1();
        if (!O1.O) {
            while (true) {
                wn6 wn6Var = this.b;
                if (i2 >= wn6Var.m()) {
                    break;
                }
                long j = wn6Var.j(i2);
                ((Boolean) wn6Var.n(i2)).getClass();
                O1.L.contains(Long.valueOf(j));
                i2++;
            }
        } else {
            l61Var2.c(arrayList.size(), z);
        }
        l61Var.setVisibility(8);
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int S;
        kib kibVar = this.a0;
        ArrayList arrayList2 = kibVar.z1;
        HashMap hashMap = kibVar.o1;
        ArrayList arrayList3 = kibVar.n1;
        ArrayList arrayList4 = kibVar.m1;
        HashMap hashMap2 = kibVar.k1;
        ArrayList arrayList5 = kibVar.j1;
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
        if (this.a == 3 && (kibVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    kibVar.D1 = i2;
                }
            } else {
                this.S = kibVar.D1;
                kibVar.D1 = 3;
            }
        }
        HashSet H0 = kib.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            if (i3 >= arrayList.size()) {
                break;
            }
            uhb uhbVar = (uhb) arrayList.get(i3);
            if (uhbVar != null) {
                byte b = uhbVar.i;
                if (b > 0) {
                    uhbVar.k = kibVar.D1 == b;
                    uhbVar.l = false;
                } else {
                    TLRPC.User user = uhbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        uhbVar.k = contains;
                        uhbVar.l = !contains && H0.contains(Long.valueOf(uhbVar.g.id));
                    } else {
                        TLRPC.Chat chat = uhbVar.h;
                        if (chat != null) {
                            uhbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            uhbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            hf9 hf9Var = this.f;
            if (i4 >= hf9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = hf9Var.getChildAt(i4);
            if ((childAt instanceof jib) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                uhb uhbVar2 = (uhb) arrayList.get(S);
                jib jibVar = (jib) childAt;
                jibVar.c(uhbVar2.k || uhbVar2.l, z);
                TLRPC.Chat chat2 = uhbVar2.h;
                if (chat2 != null) {
                    jibVar.b(z, kibVar.E0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (uhbVar2.l && !uhbVar2.k) {
                        r8 = 0.5f;
                    }
                    jibVar.b(z, r8);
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
        bib bibVar;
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
        bb5 bb5Var = this.E;
        kib kibVar = this.a0;
        if (i3 != 0) {
            w68 w68Var = this.F;
            if (i3 == 1) {
                w68Var.e(kh6.M0(2131744160, null));
                w68Var.d(true);
                ((oe0) w68Var.e).c(false, 0.0f);
                arrayList4.add(uhb.d());
                arrayList4.add(uhb.c());
                arrayList4.size();
                arrayList4.add(uhb.e());
                arrayList4.add(uhb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                bb5Var.setText(kh6.M0(2131744161, null));
                i(z);
                this.G = true;
            } else if (i3 == 2) {
                w68Var.e(kh6.M0(2131744155, null));
                w68Var.d(true);
                ((oe0) w68Var.e).c(false, 0.0f);
                arrayList4.add(uhb.d());
                arrayList4.add(uhb.c());
                arrayList4.size();
                arrayList4.add(uhb.e());
                arrayList4.add(uhb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                bb5Var.setText(kh6.M0(2131744156, null));
                i(z);
                this.G = true;
            } else if (i3 == 3) {
                w68Var.e(kh6.M0(2131744153, null));
                w68Var.d(true);
                ((oe0) w68Var.e).c(false, 0.0f);
                arrayList4.add(uhb.d());
                arrayList4.add(uhb.c());
                arrayList4.size();
                arrayList4.add(uhb.e());
                arrayList4.add(uhb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                bb5Var.setText(kh6.M0(2131744154, null));
                i(z);
                this.G = true;
            } else if (i3 == 5) {
                w68Var.e(kh6.M0(2131744164, null));
                w68Var.d(kibVar.E1);
                ((oe0) w68Var.e).c(false, 0.0f);
                arrayList4.add(uhb.d());
                arrayList4.add(uhb.c());
                arrayList4.size();
                arrayList4.add(uhb.e());
                arrayList4.add(uhb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                bb5Var.setText(kh6.M0(2131744165, null));
                i(z);
                this.G = true;
            } else if (i3 == 6) {
                w68Var.e(kh6.M0(2131744162, null));
                w68Var.d(true);
                ((oe0) w68Var.e).c(false, 0.0f);
                arrayList4.add(uhb.d());
                arrayList4.add(uhb.c());
                arrayList4.size();
                arrayList4.add(uhb.e());
                arrayList4.add(uhb.f());
                M2 = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                bb5Var.setText(kh6.M0(2131744163, null));
                i(z);
                this.G = true;
            } else if (i3 == 4) {
                w68Var.e(kh6.M0(2131744157, null));
                w68Var.d(true);
                ((oe0) w68Var.e).c(false, 0.0f);
                arrayList4.add(uhb.d());
                arrayList4.add(uhb.c());
                arrayList4.size();
                arrayList4.add(uhb.e());
                arrayList4.add(uhb.f());
                M = bm.M(56.0f) + 0.0f + bm.M(150.0f) + bm.M(32.0f);
                bb5Var.setText(kh6.M0(2131744158, null));
                i(z);
                this.G = true;
                boolean isEmpty = TextUtils.isEmpty(this.J);
                if (this.a != 0) {
                    String lowerCase = bm.L3(this.J).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = kib.T1;
                        arrayList = new ArrayList();
                        xi7 s1 = xi7.s1(kibVar.a);
                        ArrayList arrayList5 = s1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (s1.x(dialog)) {
                                boolean D = gi3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User X12 = s1.X1(Long.valueOf(j));
                                    if (X12 != null && !X12.bot && X12.id != 777000 && !bkc.D(X12)) {
                                        arrayList.add(X12);
                                    }
                                } else if (gi3.y(j) && (M02 = s1.M0(Long.valueOf(-dialog.id))) != null && !we2.c0(M02)) {
                                    arrayList.add(M02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = kibVar.O1 && (i4 == 3 || i4 == 6);
                        xi7 s12 = xi7.s1(kibVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = s12.y;
                        ConcurrentHashMap concurrentHashMap = sx2.r(kibVar.a).g0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (kibVar.Q1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                sx2.r(kibVar.a).A(0L, false);
                            }
                            kibVar.Q1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (gi3.D(dialog2.id)) {
                                TLRPC.User X13 = s12.X1(Long.valueOf(dialog2.id));
                                if (X13 != null && !X13.bot && X13.id != 777000 && !bkc.D(X13) && !X13.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(X13.id)) != null))) {
                                    hashMap.put(Long.valueOf(X13.id), Boolean.TRUE);
                                    arrayList6.add(X13);
                                }
                            } else if (z3 && gi3.y(dialog2.id) && (M0 = s12.M0(Long.valueOf(-dialog2.id))) != null && !we2.V(M0)) {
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
                                if (!hashMap.containsKey(l) && (X1 = s12.X1(l)) != null && !X1.bot && X1.id != 777000 && !bkc.D(X1)) {
                                    arrayList6.add(X1);
                                    hashMap.put(Long.valueOf(X1.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet H0 = kib.H0(arrayList8, hashMap2);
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
                                uhb i13 = uhb.i(user, contains, !contains && H0.contains(Long.valueOf(user.id)));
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
                                    uhb uhbVar = new uhb(3, true);
                                    uhbVar.h = chat;
                                    uhbVar.k = containsKey;
                                    int i17 = this.a;
                                    uhbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(uhbVar);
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
                                uhb i19 = uhb.i(user2, contains2, !contains2 && H0.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += bm.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                uhb uhbVar2 = new uhb(3, true);
                                uhbVar2.h = chat2;
                                uhbVar2.k = containsKey2;
                                int i21 = this.a;
                                uhbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(uhbVar2);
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
                            arrayList4.add(new uhb(5, false));
                            f += bm.M(150.0f);
                        }
                        hf9 hf9Var = this.f;
                        float measuredHeight = (hf9Var != null ? ((hf9Var.getMeasuredHeight() - hf9Var.getPaddingTop()) - hf9Var.getPaddingBottom()) + (kibVar.d ? this.U : 0) : ((bm.q.y - bm.M(56.0f)) - bm.n) - bm.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            uhb uhbVar3 = new uhb(-1, false);
                            uhbVar3.p = (int) measuredHeight;
                            arrayList4.add(uhbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                bibVar = this.n;
                if (bibVar != null) {
                    if (!z || kibVar.D1 == 0) {
                        bibVar.f();
                    } else {
                        bibVar.E(arrayList3, arrayList4);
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
            bibVar = this.n;
            if (bibVar != null) {
            }
            this.e.invalidate();
        }
        this.G = false;
        bb5Var.setVisibility(8);
        int i22 = kib.T1;
        int i23 = kibVar.a;
        ArrayList arrayList10 = kibVar.n1;
        ArrayList arrayList11 = kibVar.j1;
        HashSet hashSet = kibVar.q1;
        ArrayList arrayList12 = kibVar.m1;
        ArrayList arrayList13 = xi7.s1(i23).O1().T;
        uhb uhbVar4 = new uhb(-1, false);
        uhbVar4.o = 24;
        arrayList4.add(uhbVar4);
        if (kibVar.B1) {
            String M03 = kh6.M0(2131748524, null);
            uhb uhbVar5 = new uhb(11, false);
            uhbVar5.e = M03;
            arrayList4.add(uhbVar5);
            uhbVar4.o = bm.M(72.0f) + uhbVar4.o;
        } else if (kibVar.v1 && (kibVar.P1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M04 = kibVar.P1 ? kh6.M0(2131744159, null) : kh6.M0(kibVar.A1 ? 2131744207 : 2131744148, null);
            if (kibVar.A1) {
                G = kh6.M0(2131744208, null);
            } else {
                int i24 = kibVar.G1;
                G = i24 != Integer.MAX_VALUE ? kh6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : kh6.M0(2131744151, null);
            }
            uhb uhbVar6 = new uhb(4, false);
            uhbVar6.e = M04;
            uhbVar6.f = G;
            arrayList4.add(uhbVar6);
            uhbVar4.o = bm.M(72.0f) + uhbVar4.o;
        } else {
            String M05 = kh6.M0(kibVar.A1 ? 2131744205 : 2131744105, null);
            uhb uhbVar7 = new uhb(8, false);
            uhbVar7.e = M05;
            arrayList4.add(uhbVar7);
            uhbVar4.o = bm.M(50.0f) + uhbVar4.o;
            TLRPC.InputPeer inputPeer = kibVar.i1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                uhb i25 = uhb.i(njc.h(kibVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                uhbVar4.o = bm.M(62.0f) + uhbVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                uhb i26 = uhb.i(xi7.s1(kibVar.a).X1(Long.valueOf(kibVar.i1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                uhbVar4.o = bm.M(62.0f) + uhbVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M06 = xi7.s1(kibVar.a).M0(Long.valueOf(kibVar.i1.channel_id));
                    uhb uhbVar8 = new uhb(3, true);
                    uhbVar8.h = M06;
                    uhbVar8.k = false;
                    uhbVar8.n = true;
                    arrayList4.add(uhbVar8);
                    z5 = we2.V(M06);
                    uhbVar4.o = bm.M(104.0f) + uhbVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M07 = xi7.s1(kibVar.a).M0(Long.valueOf(kibVar.i1.chat_id));
                    uhb uhbVar9 = new uhb(3, true);
                    uhbVar9.h = M07;
                    uhbVar9.k = false;
                    uhbVar9.n = true;
                    arrayList4.add(uhbVar9);
                    uhbVar4.o = bm.M(104.0f) + uhbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                uhb g = uhb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                uhbVar4.o = bm.M(12.0f) + uhbVar4.o;
                if (z4) {
                    String M08 = kh6.M0(kibVar.A1 ? 2131744204 : 2131744100, null);
                    uhb uhbVar10 = new uhb(8, false);
                    uhbVar10.e = M08;
                    arrayList4.add(uhbVar10);
                    uhbVar4.o = bm.M(40.0f) + uhbVar4.o;
                }
                if (z4 || kibVar.B1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    uhb h = uhb.h(4, kibVar.l1, kibVar.D1 == 4);
                    arrayList4.add(h);
                    uhbVar4.o = bm.M(56.0f) + uhbVar4.o;
                    if (kibVar.l1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = kibVar.k1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = xi7.s1(kibVar.a).X1((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = xi7.s1(kibVar.a).X1((Long) arrayList11.get(0));
                        }
                    }
                    uhb h2 = uhb.h(2, arrayList12.size(), kibVar.D1 == 2);
                    arrayList4.add(h2);
                    uhbVar4.o = bm.M(56.0f) + uhbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = xi7.s1(kibVar.a).X1((Long) arrayList12.get(0));
                    }
                    ArrayList C0 = kibVar.C0();
                    uhb h3 = uhb.h(1, C0.size(), kibVar.D1 == 1);
                    arrayList4.add(h3);
                    uhbVar4.o = bm.M(56.0f) + uhbVar4.o;
                    if (C0.size() == 1 && (C0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) C0.get(0);
                    }
                    uhb h4 = uhb.h(3, kibVar.p1, kibVar.D1 == 3);
                    arrayList4.add(h4);
                    uhbVar4.o = bm.M(56.0f) + uhbVar4.o;
                    if (kibVar.p1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = kibVar.o1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = xi7.s1(kibVar.a).X1((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = xi7.s1(kibVar.a).X1((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = xi7.s1(kibVar.a).O1().N;
                    boolean z12 = kibVar.A1;
                    arrayList4.add(uhb.g(bm.Q2(i27 <= 0 ? kh6.M0(z12 ? 2131744215 : 2131744306, null) : kh6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), nwb.Xc, 0, new vhb(this, (byte) 3), kibVar.H0)));
                    uhbVar4.o = bm.M(80.0f) + uhbVar4.o;
                }
                if (!kibVar.P1) {
                    if (kibVar.A1 && !kibVar.B1) {
                        if (kibVar.w1) {
                            arrayList4.add(uhb.b(kh6.M0(2131748532, null), "", 5));
                            uhbVar4.o = bm.M(50.0f) + uhbVar4.o;
                            arrayList4.add(uhb.b(kh6.M0(2131748538, null), "", 6));
                            uhbVar4.o = bm.M(50.0f) + uhbVar4.o;
                            arrayList4.add(uhb.g(null));
                            uhbVar4.o = bm.M(12.0f) + uhbVar4.o;
                        } else {
                            arrayList4.add(uhb.b(kh6.M0(2131748537, null), "", 5));
                            uhbVar4.o = bm.M(50.0f) + uhbVar4.o;
                            arrayList4.add(uhb.g(kh6.M0(2131748536, null)));
                            uhbVar4.o = bm.M(30.0f) + uhbVar4.o;
                        }
                    }
                    if (kibVar.A1) {
                        String M09 = kh6.M0(2131744217, null);
                        boolean z13 = kibVar.r1;
                        uhb uhbVar11 = new uhb(7, false);
                        uhbVar11.c = (byte) 2;
                        uhbVar11.e = M09;
                        uhbVar11.k = z13;
                        arrayList4.add(uhbVar11);
                        uhbVar4.o = bm.M(50.0f) + uhbVar4.o;
                    }
                    if (!kibVar.B1) {
                        String M010 = kh6.M0(2131744319, null);
                        boolean z14 = kibVar.s1;
                        uhb uhbVar12 = new uhb(7, false);
                        uhbVar12.c = (byte) 0;
                        uhbVar12.e = M010;
                        uhbVar12.k = z14;
                        arrayList4.add(uhbVar12);
                        uhbVar4.o = bm.M(50.0f) + uhbVar4.o;
                    }
                    if (!kibVar.A1 && !kibVar.B1) {
                        String M011 = kh6.M0(z4 ? 2131744245 : z5 ? 2131744244 : 2131744239, null);
                        boolean z15 = kibVar.t1;
                        uhb uhbVar13 = new uhb(7, false);
                        uhbVar13.c = (byte) 1;
                        uhbVar13.e = M011;
                        uhbVar13.k = z15;
                        arrayList4.add(uhbVar13);
                        uhbVar4.o = bm.M(50.0f) + uhbVar4.o;
                    }
                }
                z6 = kibVar.A1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || kibVar.B1) {
                    arrayList4.add(uhb.g(null));
                    uhbVar4.o = bm.M(12.0f) + uhbVar4.o;
                } else if (!kibVar.P1 && kibVar.u1 && kibVar.S1 != null) {
                    if (z6) {
                        G3 = kh6.M0(z4 ? 2131744210 : z5 ? 2131744212 : 2131744211, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = kibVar.G1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = kh6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(uhb.g(G3));
                    uhbVar4.o = bm.M(f2) + uhbVar4.o;
                }
                if (kibVar.t1 || kibVar.A1 || kibVar.B1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = kibVar.i1;
                    long m = inputPeer2 != null ? gi3.m(inputPeer2) : njc.h(kibVar.a).e();
                    xi7.s1(kibVar.a).O1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(kh6.M0(2131744376, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                leb b = xi7.s1(kibVar.a).O1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(kh6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(uhb.b(kh6.M0(2131744398, null), sb, 1));
                    uhbVar4.o = bm.M(50.0f) + uhbVar4.o;
                }
                if (!kibVar.P1 && ((!kibVar.u1 || kibVar.S1 == null) && !(z8 = kibVar.A1) && !kibVar.B1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = kibVar.G1;
                        G2 = kh6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = kh6.M0(z4 ? 2131744210 : z7 ? 2131744212 : 2131744211, null);
                    }
                    arrayList4.add(uhb.g(G2));
                    uhbVar4.o = bm.M(f2) + uhbVar4.o;
                }
                if (kibVar.t1 && kibVar.u1 && kibVar.S1 != null) {
                    String M012 = kh6.M0(2131744263, null);
                    BitmapDrawable bitmapDrawable = kibVar.R1;
                    uhb uhbVar14 = new uhb(9, false);
                    uhbVar14.e = M012;
                    uhbVar14.d = bitmapDrawable;
                    uhbVar14.q = (byte) 0;
                    arrayList4.add(uhbVar14);
                    uhbVar4.o = bm.M(50.0f) + uhbVar4.o;
                    arrayList4.add(uhb.g(kh6.M0(2131744262, null)));
                    uhbVar4.o = bm.M(72.0f) + uhbVar4.o;
                }
                if (kibVar.B1) {
                    arrayList4.add(uhb.b(kh6.M0(2131748532, null), "", 5));
                    uhbVar4.o = bm.M(50.0f) + uhbVar4.o;
                    arrayList4.add(uhb.g(null));
                    uhbVar4.o = bm.M(52.0f) + uhbVar4.o;
                }
                if (kibVar.A1 && kibVar.r1) {
                    String M013 = kh6.M0(2131748541, null);
                    uhb uhbVar15 = new uhb(8, false);
                    uhbVar15.e = M013;
                    arrayList4.add(uhbVar15);
                    uhbVar4.o = bm.M(40.0f) + uhbVar4.o;
                    uhb uhbVar16 = new uhb(10, false);
                    uhbVar16.q = (byte) 8;
                    arrayList4.add(uhbVar16);
                    uhbVar4.o = bm.M(75.0f) + uhbVar4.o;
                    arrayList4.add(uhb.g(kh6.M0(2131748539, null)));
                    uhbVar4.o = bm.M(50.0f) + uhbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            uhb g2 = uhb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            uhbVar4.o = bm.M(12.0f) + uhbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!kibVar.P1) {
            }
            z6 = kibVar.A1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(uhb.g(null));
            uhbVar4.o = bm.M(12.0f) + uhbVar4.o;
            if (kibVar.t1) {
            }
            z7 = z5;
            if (!kibVar.P1) {
                if (z8) {
                }
                arrayList4.add(uhb.g(G2));
                uhbVar4.o = bm.M(f2) + uhbVar4.o;
            }
            if (kibVar.t1) {
                String M0122 = kh6.M0(2131744263, null);
                BitmapDrawable bitmapDrawable2 = kibVar.R1;
                uhb uhbVar142 = new uhb(9, false);
                uhbVar142.e = M0122;
                uhbVar142.d = bitmapDrawable2;
                uhbVar142.q = (byte) 0;
                arrayList4.add(uhbVar142);
                uhbVar4.o = bm.M(50.0f) + uhbVar4.o;
                arrayList4.add(uhb.g(kh6.M0(2131744262, null)));
                uhbVar4.o = bm.M(72.0f) + uhbVar4.o;
            }
            if (kibVar.B1) {
            }
            if (kibVar.A1) {
                String M0132 = kh6.M0(2131748541, null);
                uhb uhbVar152 = new uhb(8, false);
                uhbVar152.e = M0132;
                arrayList4.add(uhbVar152);
                uhbVar4.o = bm.M(40.0f) + uhbVar4.o;
                uhb uhbVar162 = new uhb(10, false);
                uhbVar162.q = (byte) 8;
                arrayList4.add(uhbVar162);
                uhbVar4.o = bm.M(75.0f) + uhbVar4.o;
                arrayList4.add(uhb.g(kh6.M0(2131748539, null)));
                uhbVar4.o = bm.M(50.0f) + uhbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!kibVar.P1) {
        }
        z6 = kibVar.A1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(uhb.g(null));
        uhbVar4.o = bm.M(12.0f) + uhbVar4.o;
        if (kibVar.t1) {
        }
        z7 = z5;
        if (!kibVar.P1) {
        }
        if (kibVar.t1) {
        }
        if (kibVar.B1) {
        }
        if (kibVar.A1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.J);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        bibVar = this.n;
        if (bibVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        bb5 bb5Var = this.E;
        if (bb5Var == null) {
            return;
        }
        byte b = 0;
        if (kib.H0(this.c, this.d).size() > 0) {
            bb5Var.a(kh6.M0(2131743218, null), new yhb(this, b));
            return;
        }
        if (z) {
            bb5Var.setRightText(null);
            return;
        }
        mj mjVar = bb5Var.b;
        mjVar.c(null, false, true);
        mjVar.setOnClickListener(null);
        mjVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        zhb zhbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet H0 = kib.H0(this.c, this.d);
        int i = this.a;
        kib kibVar = this.a0;
        if (i == 3) {
            kibVar.p1 = H0.size();
        } else if (i == 4) {
            kibVar.l1 = H0.size();
        }
        xi7 s1 = xi7.s1(kibVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            zhbVar = this.y;
            ArrayList arrayList4 = zhbVar.e;
            arrayList = zhbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            mi5 mi5Var = (mi5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(mi5Var.getUid()))) {
                arrayList2.add(mi5Var);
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
                        mi5 mi5Var2 = new mi5(getContext(), X1, null, true, kibVar.H0);
                        mi5Var2.setOnClickListener(this);
                        arrayList3.add(mi5Var2);
                    }
                } else if (((mi5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        yaa yaaVar = zhbVar.d;
        ArrayList arrayList5 = yaaVar.e;
        ArrayList arrayList6 = yaaVar.d;
        ArrayList arrayList7 = yaaVar.f;
        hib hibVar = (hib) yaaVar.n;
        hibVar.I = true;
        ArrayList arrayList8 = hibVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = yaaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((mi5) arrayList2.get(i4)).setOnClickListener(null);
        }
        yaaVar.c();
        if (z) {
            yaaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            yaaVar.b = animatorSet;
            animatorSet.addListener(new gib(yaaVar, arrayList2, objArr == true ? 1 : 0));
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
                mi5 mi5Var3 = (mi5) arrayList2.get(i5);
                arrayList5.add(mi5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(mi5Var3, (Property<mi5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(mi5Var3, (Property<mi5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(mi5Var3, (Property<mi5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                mi5 mi5Var4 = (mi5) arrayList3.get(i6);
                arrayList6.add(mi5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(mi5Var4, (Property<mi5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(mi5Var4, (Property<mi5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(mi5Var4, (Property<mi5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                yaaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            yaaVar.b = null;
            yaaVar.c = false;
            hibVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            yaaVar.addView((View) arrayList3.get(i8));
        }
        yaaVar.requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        Object[] objArr = 0;
        zhb zhbVar = this.y;
        if (z || this.V || getTranslationX() != 0.0f) {
            this.O = false;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            zhbVar.setTranslationY(c);
        } else if (!this.O || Math.abs(this.P - c) > 1.0f) {
            this.O = true;
            ValueAnimator valueAnimator2 = this.Q;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.Q = null;
            }
            float translationY = zhbVar.getTranslationY();
            this.P = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new whb(this, objArr == true ? 1 : 0));
            this.Q.addListener(new tcb(this, (byte) 5));
            this.Q.setInterpolator(new LinearInterpolator());
            this.Q.setDuration(180L);
            this.Q.start();
        }
        boolean z3 = this.G;
        w68 w68Var = this.F;
        if (!z3) {
            w68Var.setVisibility(8);
            return;
        }
        w68Var.setVisibility(0);
        float f = -w68Var.getHeight();
        int i = 0;
        while (true) {
            hf9 hf9Var = this.f;
            if (i >= hf9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = hf9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.R != z2) {
            this.R = z2;
            ((oe0) w68Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        w68Var.setTranslationY(Math.max(bm.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = kib.T1;
        dv7.f(this.a0.a).b(this, dv7.V);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        zhb zhbVar = this.y;
        if (!zhbVar.e.contains(view)) {
            return;
        }
        mi5 mi5Var = (mi5) view;
        if (!mi5Var.E) {
            mi5 mi5Var2 = zhbVar.f;
            if (mi5Var2 != null) {
                mi5Var2.a();
                zhbVar.f = null;
            }
            zhbVar.f = mi5Var;
            mi5Var.b();
            return;
        }
        zhbVar.f = null;
        yaa yaaVar = zhbVar.d;
        hib hibVar = (hib) yaaVar.n;
        hibVar.I = true;
        hibVar.e.remove(mi5Var);
        mi5Var.setOnClickListener(null);
        yaaVar.c();
        yaaVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        yaaVar.b = animatorSet;
        animatorSet.addListener(new qj8((Object) yaaVar, (Object) mi5Var, (byte) 19));
        ArrayList arrayList = yaaVar.h;
        arrayList.clear();
        arrayList.add(mi5Var);
        ArrayList arrayList2 = yaaVar.d;
        arrayList2.clear();
        yaaVar.e.clear();
        arrayList2.add(mi5Var);
        ArrayList arrayList3 = yaaVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(mi5Var, (Property<mi5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(mi5Var, (Property<mi5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(mi5Var, (Property<mi5, Float>) View.ALPHA, 1.0f, 0.0f));
        yaaVar.requestLayout();
        long uid = mi5Var.getUid();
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
        int i = kib.T1;
        dv7.f(this.a0.a).n(this, dv7.V);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = kib.T1;
        kib kibVar = this.a0;
        int i4 = kibVar.e;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, bm.m + (this.a == 0 ? 0 : bm.M(56.0f)), 0, 0);
        boolean z = this.W;
        boolean z2 = kibVar.d;
        dib dibVar = this.r;
        hf9 hf9Var = this.f;
        if (z != z2) {
            float c = c();
            if (kibVar.d && c + Math.min(bm.M(150.0f), this.y.L) > hf9Var.getPaddingTop()) {
                ta6 ta6Var = new ta6(getContext(), 2, 0.7f);
                ta6Var.a = 1;
                ta6Var.p = -bm.M(56.0f);
                this.h.v0(ta6Var);
            }
            int i5 = this.a;
            boolean z3 = kibVar.d;
            View view = this.s;
            if (i5 == 0) {
                dibVar.setTranslationY(z3 ? this.U : 0.0f);
                view.setTranslationY(kibVar.d ? this.U : 0.0f);
            } else {
                int i6 = this.U;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = dibVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    dibVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                dibVar.d = ofFloat;
                ofFloat.addUpdateListener(new cib(dibVar, (byte) 1));
                dibVar.d.addListener(new tcb(dibVar, (byte) 6));
                dibVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = dibVar.d;
                t63 t63Var = kb.w;
                valueAnimator2.setInterpolator(t63Var);
                dibVar.d.start();
                view.setTranslationY(kibVar.d ? this.U : -r5);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(t63Var).withEndAction(new vhb(this, b)).start();
            }
            this.W = kibVar.d;
        }
        hf9Var.setPadding(0, 0, 0, dibVar.getMeasuredHeight());
    }
}
