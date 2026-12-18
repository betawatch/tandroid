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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class prb extends FrameLayout implements View.OnClickListener, r18 {
    public final og5 H;
    public final he8 I;
    public boolean J;
    public ee K;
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
    public final cu6 b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public final HashMap d;
    public final /* synthetic */ urb d0;
    public final FrameLayout e;
    public final bn9 f;
    public final ug6 h;
    public final lrb n;
    public final nrb r;
    public final View s;
    public final f71 w;
    public final f71 x;
    public final jrb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public prb(urb urbVar, Context context) {
        super(context);
        this.d0 = urbVar;
        this.b = new cu6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new ArrayList();
        this.V = -1;
        int i = urb.W1;
        og5 og5Var = new og5(context, urbVar.K0);
        this.H = og5Var;
        jrb jrbVar = new jrb(this, context, urbVar.K0, new frb(this, (byte) 4));
        this.y = jrbVar;
        int i2 = j6c.b5;
        m7c.h(i2, urbVar.K0, jrbVar);
        jrbVar.setOnSearchTextChange(new hrb(this, (byte) 3));
        he8 he8Var = new he8(context, urbVar.K0);
        this.I = he8Var;
        he8Var.h = new frb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, cm.M(56.0f) + cm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, zdf.e(-1, -1, v18.D1));
        bn9 bn9Var = new bn9(context, urbVar.K0);
        this.f = bn9Var;
        bn9Var.setClipToPadding(false);
        bn9Var.setTranslateSelector(true);
        byte b = 2;
        lrb lrbVar = new lrb(this, context, urbVar.K0, jrbVar, new ll8(urbVar, b));
        this.n = lrbVar;
        bn9Var.setAdapter(lrbVar);
        lrbVar.h = bn9Var;
        ug6 ug6Var = new ug6();
        this.h = ug6Var;
        bn9Var.setLayoutManager(ug6Var);
        bn9Var.setOnScrollListener(new h82(this, b));
        bn9Var.setOnItemClickListener(new g8a((Object) this, (Object) context, (byte) 10));
        frameLayout.addView(bn9Var, zdf.c(-1.0f, -1));
        krb krbVar = new krb(this);
        krbVar.n(350L);
        krbVar.o(i83.h);
        krbVar.C = false;
        krbVar.m = false;
        bn9Var.setItemAnimator(krbVar);
        frameLayout.addView(jrbVar, zdf.e(-1, -2, 55));
        frameLayout.addView(og5Var, zdf.e(-1, 32, 55));
        addView(he8Var, zdf.e(-1, -2, 55));
        nrb nrbVar = new nrb(this, context);
        this.r = nrbVar;
        nrbVar.setClickable(true);
        nrbVar.setOrientation(1);
        nrbVar.setPadding(cm.M(10.0f) + urbVar.v0, cm.M(10.0f), cm.M(10.0f) + urbVar.v0, cm.M(10.0f));
        m7c.h(i2, urbVar.K0, nrbVar);
        f71 f71Var = new f71(urbVar.K0, context, true);
        this.w = f71Var;
        f71Var.setOnClickListener(new irb(this, (byte) 1));
        f71Var.f();
        nrbVar.addView(f71Var, zdf.r(-1, 48, 87));
        f71 f71Var2 = new f71(urbVar.K0, context, false);
        this.x = f71Var2;
        f71Var2.setOnClickListener(new irb(this, b));
        f71Var2.f();
        nrbVar.addView(f71Var2, zdf.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        m7c.h(i2, urbVar.K0, view);
        addView(view, zdf.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(nrbVar, zdf.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = cm.L3(muc.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || le9.t(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = cm.L3(muc.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || le9.t(" ", str, lowerCase2)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList = user.usernames;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.TL_username tL_username = arrayList.get(i);
                    if (tL_username.active && cm.L3(tL_username.username).toLowerCase().startsWith(str)) {
                        return true;
                    }
                }
            }
        } else if (tLObject instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            String lowerCase3 = cm.L3(chat.title).toLowerCase();
            if (lowerCase3.startsWith(str) || le9.t(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = cm.L3(dg2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || le9.t(" ", str, lowerCase4)) {
                return true;
            }
            ArrayList<TLRPC.TL_username> arrayList2 = chat.usernames;
            if (arrayList2 != null) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    TLRPC.TL_username tL_username2 = arrayList2.get(i2);
                    if (tL_username2.active && cm.L3(tL_username2.username).toLowerCase().startsWith(str)) {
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
            int i = urb.W1;
            arrayList.addAll(ep7.s1(this.d0.a).O1().L);
            int i2 = 0;
            while (true) {
                cu6 cu6Var = this.b;
                if (i2 >= cu6Var.m()) {
                    break;
                }
                long j = cu6Var.j(i2);
                if (!((Boolean) cu6Var.n(i2)).booleanValue()) {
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
        urb urbVar = this.d0;
        if (i == 4) {
            arrayList.addAll(urbVar.m1);
            hashMap.putAll(urbVar.n1);
        } else if (i == 5) {
            arrayList.addAll(urbVar.C1);
        } else if (i == 1) {
            int i2 = urb.W1;
            ArrayList C0 = urbVar.C0();
            for (int i3 = 0; i3 < C0.size(); i3 = mke.f(i3, 1, ((TLRPC.User) C0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(urbVar.p1);
        } else if (i == 3) {
            arrayList.addAll(urbVar.q1);
            hashMap.putAll(urbVar.r1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        jrb jrbVar = this.y;
        jrbVar.setText("");
        jrbVar.setVisibility(i == 0 ? 8 : 0);
        jrbVar.P = true;
        this.M = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        bn9 bn9Var = this.f;
        if (i4 != 0) {
            bn9Var.B0(0);
        }
        bn9Var.requestLayout();
        this.V = -1;
    }

    public final float c() {
        int i = 0;
        float f = -y40.d(150.0f, Math.min(cm.M(150.0f), this.y.O), 0);
        while (true) {
            bn9 bn9Var = this.f;
            if (i >= bn9Var.getChildCount()) {
                return f;
            }
            View childAt = bn9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        ee eeVar;
        if (i != v18.V || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (eeVar = this.K) == null || this.L != chatFull.id) {
            return;
        }
        eeVar.b(350L);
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
        urb urbVar = this.d0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = urb.W1;
                TLRPC.User X1 = ep7.s1(urbVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !muc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
            this.y.P = true;
            return;
        }
        if (arrayList.isEmpty()) {
            Context context = getContext();
            int i5 = urb.W1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, urbVar.K0, context);
            alertDialog$Builder.a.X = on6.M0(2131744059, null);
            wz8.z(null, 2131752564, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = urb.W1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, urbVar.K0, context2);
        alertDialog$Builder2.a.X = on6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(on6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new mu0((Object) this, j, (Object) arrayList, (byte) 10));
        wz8.z(null, 2131752564, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        urb urbVar = this.d0;
        f71 f71Var = this.x;
        int i2 = 0;
        f71 f71Var2 = this.w;
        if (i == 0) {
            f71Var2.setShowZero(false);
            f71Var2.setEnabled(true);
            f71Var2.c(0, z);
            if (urbVar.E1) {
                f71Var2.i(on6.M0(2131744075, null), z, true);
            } else if (urbVar.S1) {
                f71Var2.i(on6.M0(2131744075, null), z, true);
            } else {
                int i3 = urbVar.B1;
                if (i3 == 1) {
                    f71Var2.i(on6.M0(urbVar.D1 ? 2131744140 : 2131744079, null), z, true);
                } else {
                    f71Var2.i(on6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            f71Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            f71Var2.setShowZero(false);
            f71Var2.setEnabled(true);
            f71Var2.i(on6.M0(2131744074, null), z, true);
            f71Var2.c(arrayList.size(), z);
            f71Var.setVisibility(8);
            return;
        }
        nrb nrbVar = this.r;
        if (i == 3) {
            int size = urb.H0(arrayList, this.d).size();
            urbVar.s1 = size;
            f71Var2.i(on6.M0(2131744075, null), z, true);
            f71Var2.setShowZero(false);
            nrbVar.a(size <= 0, z);
            f71Var2.c(size, z);
            f71Var2.setEnabled(size > 0);
            f71Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            f71Var2.setShowZero(false);
            f71Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                f71Var2.i(on6.M0(2131744075, null), z, true);
                f71Var2.c(0, z);
            } else {
                f71Var2.i(on6.M0(2131744080, null), z, true);
                f71Var2.c(arrayList.size(), z);
            }
            f71Var.setVisibility(8);
            return;
        }
        if (i == 5) {
            f71Var2.setShowZero(true);
            f71Var2.setEnabled(!arrayList.isEmpty());
            f71Var2.c(arrayList.size(), z);
            f71Var.setVisibility(8);
            return;
        }
        if (i != 6) {
            if (i == 4) {
                int size2 = urb.H0(urbVar.m1, urbVar.n1).size();
                urbVar.o1 = size2;
                f71Var2.i(on6.M0(2131744075, null), z, true);
                f71Var2.setShowZero(false);
                nrbVar.a(false, z);
                f71Var2.c(size2, z);
                f71Var2.setEnabled(true);
                f71Var.setVisibility(8);
                return;
            }
            return;
        }
        f71Var2.setShowZero(false);
        f71Var2.setEnabled(true);
        f71Var2.i(on6.M0(2131744074, null), z, true);
        int i4 = urb.W1;
        vnb O1 = ep7.s1(urbVar.a).O1();
        if (!O1.O) {
            while (true) {
                cu6 cu6Var = this.b;
                if (i2 >= cu6Var.m()) {
                    break;
                }
                long j = cu6Var.j(i2);
                ((Boolean) cu6Var.n(i2)).getClass();
                O1.L.contains(Long.valueOf(j));
                i2++;
            }
        } else {
            f71Var2.c(arrayList.size(), z);
        }
        f71Var.setVisibility(8);
    }

    public final void g(boolean z) {
        ArrayList arrayList;
        int U;
        urb urbVar = this.d0;
        ArrayList arrayList2 = urbVar.C1;
        HashMap hashMap = urbVar.r1;
        ArrayList arrayList3 = urbVar.q1;
        ArrayList arrayList4 = urbVar.p1;
        HashMap hashMap2 = urbVar.n1;
        ArrayList arrayList5 = urbVar.m1;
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
        if (this.a == 3 && (urbVar.G1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.V;
                if (i2 != -1) {
                    urbVar.G1 = i2;
                }
            } else {
                this.V = urbVar.G1;
                urbVar.G1 = 3;
            }
        }
        HashSet H0 = urb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.P;
            if (i3 >= arrayList.size()) {
                break;
            }
            erb erbVar = (erb) arrayList.get(i3);
            if (erbVar != null) {
                byte b = erbVar.i;
                if (b > 0) {
                    erbVar.k = urbVar.G1 == b;
                    erbVar.l = false;
                } else {
                    TLRPC.User user = erbVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        erbVar.k = contains;
                        erbVar.l = !contains && H0.contains(Long.valueOf(erbVar.g.id));
                    } else {
                        TLRPC.Chat chat = erbVar.h;
                        if (chat != null) {
                            erbVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            erbVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            bn9 bn9Var = this.f;
            if (i4 >= bn9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = bn9Var.getChildAt(i4);
            if ((childAt instanceof trb) && (U = RecyclerView.U(childAt)) >= 0 && U < arrayList.size()) {
                erb erbVar2 = (erb) arrayList.get(U);
                trb trbVar = (trb) childAt;
                trbVar.c(erbVar2.k || erbVar2.l, z);
                TLRPC.Chat chat2 = erbVar2.h;
                if (chat2 != null) {
                    trbVar.b(z, urbVar.E0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (erbVar2.l && !erbVar2.k) {
                        r8 = 0.5f;
                    }
                    trbVar.b(z, r8);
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
        lrb lrbVar;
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
        ArrayList arrayList3 = this.O;
        arrayList3.clear();
        ArrayList arrayList4 = this.P;
        arrayList3.addAll(arrayList4);
        arrayList4.clear();
        int i3 = this.a;
        og5 og5Var = this.H;
        urb urbVar = this.d0;
        if (i3 != 0) {
            he8 he8Var = this.I;
            if (i3 == 1) {
                he8Var.e(on6.M0(2131744094, null));
                he8Var.d(true);
                ((af0) he8Var.e).c(false, 0.0f);
                arrayList4.add(erb.d());
                arrayList4.add(erb.c());
                arrayList4.size();
                arrayList4.add(erb.e());
                arrayList4.add(erb.f());
                M2 = cm.M(56.0f) + 0.0f + cm.M(150.0f) + cm.M(32.0f);
                og5Var.setText(on6.M0(2131744095, null));
                i(z);
                this.J = true;
            } else if (i3 == 2) {
                he8Var.e(on6.M0(2131744089, null));
                he8Var.d(true);
                ((af0) he8Var.e).c(false, 0.0f);
                arrayList4.add(erb.d());
                arrayList4.add(erb.c());
                arrayList4.size();
                arrayList4.add(erb.e());
                arrayList4.add(erb.f());
                M2 = cm.M(56.0f) + 0.0f + cm.M(150.0f) + cm.M(32.0f);
                og5Var.setText(on6.M0(2131744090, null));
                i(z);
                this.J = true;
            } else if (i3 == 3) {
                he8Var.e(on6.M0(2131744087, null));
                he8Var.d(true);
                ((af0) he8Var.e).c(false, 0.0f);
                arrayList4.add(erb.d());
                arrayList4.add(erb.c());
                arrayList4.size();
                arrayList4.add(erb.e());
                arrayList4.add(erb.f());
                M2 = cm.M(56.0f) + 0.0f + cm.M(150.0f) + cm.M(32.0f);
                og5Var.setText(on6.M0(2131744088, null));
                i(z);
                this.J = true;
            } else if (i3 == 5) {
                he8Var.e(on6.M0(2131744098, null));
                he8Var.d(urbVar.H1);
                ((af0) he8Var.e).c(false, 0.0f);
                arrayList4.add(erb.d());
                arrayList4.add(erb.c());
                arrayList4.size();
                arrayList4.add(erb.e());
                arrayList4.add(erb.f());
                M2 = cm.M(56.0f) + 0.0f + cm.M(150.0f) + cm.M(32.0f);
                og5Var.setText(on6.M0(2131744099, null));
                i(z);
                this.J = true;
            } else if (i3 == 6) {
                he8Var.e(on6.M0(2131744096, null));
                he8Var.d(true);
                ((af0) he8Var.e).c(false, 0.0f);
                arrayList4.add(erb.d());
                arrayList4.add(erb.c());
                arrayList4.size();
                arrayList4.add(erb.e());
                arrayList4.add(erb.f());
                M2 = cm.M(56.0f) + 0.0f + cm.M(150.0f) + cm.M(32.0f);
                og5Var.setText(on6.M0(2131744097, null));
                i(z);
                this.J = true;
            } else if (i3 == 4) {
                he8Var.e(on6.M0(2131744091, null));
                he8Var.d(true);
                ((af0) he8Var.e).c(false, 0.0f);
                arrayList4.add(erb.d());
                arrayList4.add(erb.c());
                arrayList4.size();
                arrayList4.add(erb.e());
                arrayList4.add(erb.f());
                M = cm.M(56.0f) + 0.0f + cm.M(150.0f) + cm.M(32.0f);
                og5Var.setText(on6.M0(2131744092, null));
                i(z);
                this.J = true;
                boolean isEmpty = TextUtils.isEmpty(this.M);
                if (this.a != 0) {
                    String lowerCase = cm.L3(this.M).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = urb.W1;
                        arrayList = new ArrayList();
                        ep7 s1 = ep7.s1(urbVar.a);
                        ArrayList arrayList5 = s1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (s1.x(dialog)) {
                                boolean D = gl3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User X12 = s1.X1(Long.valueOf(j));
                                    if (X12 != null && !X12.bot && X12.id != 777000 && !muc.D(X12)) {
                                        arrayList.add(X12);
                                    }
                                } else if (gl3.y(j) && (M02 = s1.M0(Long.valueOf(-dialog.id))) != null && !dg2.c0(M02)) {
                                    arrayList.add(M02);
                                }
                            }
                        }
                        z2 = isEmpty;
                        f = M;
                    } else {
                        boolean z9 = i4 == 1 || i4 == 2;
                        boolean z10 = urbVar.R1 && (i4 == 3 || i4 == 6);
                        ep7 s12 = ep7.s1(urbVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = s12.y;
                        ConcurrentHashMap concurrentHashMap = gz2.r(urbVar.a).j0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (urbVar.T1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                gz2.r(urbVar.a).A(0L, false);
                            }
                            urbVar.T1 = true;
                        } else {
                            z2 = isEmpty;
                            z3 = z10;
                            f = M;
                        }
                        int i7 = 0;
                        while (i7 < arrayList7.size()) {
                            TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList7.get(i7);
                            boolean z11 = z9;
                            if (gl3.D(dialog2.id)) {
                                TLRPC.User X13 = s12.X1(Long.valueOf(dialog2.id));
                                if (X13 != null && !X13.bot && X13.id != 777000 && !muc.D(X13) && !X13.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(X13.id)) != null))) {
                                    hashMap.put(Long.valueOf(X13.id), Boolean.TRUE);
                                    arrayList6.add(X13);
                                }
                            } else if (z3 && gl3.y(dialog2.id) && (M0 = s12.M0(Long.valueOf(-dialog2.id))) != null && !dg2.V(M0)) {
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
                                if (!hashMap.containsKey(l) && (X1 = s12.X1(l)) != null && !X1.bot && X1.id != 777000 && !muc.D(X1)) {
                                    arrayList6.add(X1);
                                    hashMap.put(Long.valueOf(X1.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet H0 = urb.H0(arrayList8, hashMap2);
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
                                erb i13 = erb.i(user, contains, !contains && H0.contains(Long.valueOf(user.id)));
                                int i14 = this.a;
                                i13.m = i14 == 2 || i14 == 4;
                                arrayList4.add(i13);
                                f += cm.M(56.0f);
                                i10 = i12 + 1;
                                i2 = i11;
                            } else {
                                int i15 = i9;
                                int i16 = i10;
                                if (tLObject2 instanceof TLRPC.Chat) {
                                    TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                                    boolean containsKey = hashMap2.containsKey(Long.valueOf(chat.id));
                                    i2 = i15;
                                    erb erbVar = new erb(3, true);
                                    erbVar.h = chat;
                                    erbVar.k = containsKey;
                                    int i17 = this.a;
                                    erbVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(erbVar);
                                    f += cm.M(56.0f);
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
                                erb i19 = erb.i(user2, contains2, !contains2 && H0.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += cm.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                erb erbVar2 = new erb(3, true);
                                erbVar2.h = chat2;
                                erbVar2.k = containsKey2;
                                int i21 = this.a;
                                erbVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(erbVar2);
                                f += cm.M(56.0f);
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
                            arrayList4.add(new erb(5, false));
                            f += cm.M(150.0f);
                        }
                        bn9 bn9Var = this.f;
                        float measuredHeight = (bn9Var != null ? ((bn9Var.getMeasuredHeight() - bn9Var.getPaddingTop()) - bn9Var.getPaddingBottom()) + (urbVar.d ? this.a0 : 0) : ((cm.q.y - cm.M(56.0f)) - cm.n) - cm.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            erb erbVar3 = new erb(-1, false);
                            erbVar3.p = (int) measuredHeight;
                            arrayList4.add(erbVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                lrbVar = this.n;
                if (lrbVar != null) {
                    if (!z || urbVar.G1 == 0) {
                        lrbVar.f();
                    } else {
                        lrbVar.E(arrayList3, arrayList4);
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
            lrbVar = this.n;
            if (lrbVar != null) {
            }
            this.e.invalidate();
        }
        this.J = false;
        og5Var.setVisibility(8);
        int i22 = urb.W1;
        int i23 = urbVar.a;
        ArrayList arrayList10 = urbVar.q1;
        ArrayList arrayList11 = urbVar.m1;
        HashSet hashSet = urbVar.t1;
        ArrayList arrayList12 = urbVar.p1;
        ArrayList arrayList13 = ep7.s1(i23).O1().T;
        erb erbVar4 = new erb(-1, false);
        erbVar4.o = 24;
        arrayList4.add(erbVar4);
        if (urbVar.E1) {
            String M03 = on6.M0(2131748471, null);
            erb erbVar5 = new erb(11, false);
            erbVar5.e = M03;
            arrayList4.add(erbVar5);
            erbVar4.o = cm.M(72.0f) + erbVar4.o;
        } else if (urbVar.y1 && (urbVar.S1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M04 = urbVar.S1 ? on6.M0(2131744093, null) : on6.M0(urbVar.D1 ? 2131744141 : 2131744082, null);
            if (urbVar.D1) {
                G = on6.M0(2131744142, null);
            } else {
                int i24 = urbVar.J1;
                G = i24 != Integer.MAX_VALUE ? on6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : on6.M0(2131744085, null);
            }
            erb erbVar6 = new erb(4, false);
            erbVar6.e = M04;
            erbVar6.f = G;
            arrayList4.add(erbVar6);
            erbVar4.o = cm.M(72.0f) + erbVar4.o;
        } else {
            String M05 = on6.M0(urbVar.D1 ? 2131744139 : 2131744039, null);
            erb erbVar7 = new erb(8, false);
            erbVar7.e = M05;
            arrayList4.add(erbVar7);
            erbVar4.o = cm.M(50.0f) + erbVar4.o;
            TLRPC.InputPeer inputPeer = urbVar.l1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                erb i25 = erb.i(ztc.h(urbVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                erbVar4.o = cm.M(62.0f) + erbVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                erb i26 = erb.i(ep7.s1(urbVar.a).X1(Long.valueOf(urbVar.l1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                erbVar4.o = cm.M(62.0f) + erbVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M06 = ep7.s1(urbVar.a).M0(Long.valueOf(urbVar.l1.channel_id));
                    erb erbVar8 = new erb(3, true);
                    erbVar8.h = M06;
                    erbVar8.k = false;
                    erbVar8.n = true;
                    arrayList4.add(erbVar8);
                    z5 = dg2.V(M06);
                    erbVar4.o = cm.M(104.0f) + erbVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M07 = ep7.s1(urbVar.a).M0(Long.valueOf(urbVar.l1.chat_id));
                    erb erbVar9 = new erb(3, true);
                    erbVar9.h = M07;
                    erbVar9.k = false;
                    erbVar9.n = true;
                    arrayList4.add(erbVar9);
                    erbVar4.o = cm.M(104.0f) + erbVar4.o;
                    z5 = false;
                    z4 = false;
                }
                erb g = erb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                erbVar4.o = cm.M(12.0f) + erbVar4.o;
                if (z4) {
                    String M08 = on6.M0(urbVar.D1 ? 2131744138 : 2131744034, null);
                    erb erbVar10 = new erb(8, false);
                    erbVar10.e = M08;
                    arrayList4.add(erbVar10);
                    erbVar4.o = cm.M(40.0f) + erbVar4.o;
                }
                if (z4 || urbVar.E1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    erb h = erb.h(4, urbVar.o1, urbVar.G1 == 4);
                    arrayList4.add(h);
                    erbVar4.o = cm.M(56.0f) + erbVar4.o;
                    if (urbVar.o1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = urbVar.n1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = ep7.s1(urbVar.a).X1((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = ep7.s1(urbVar.a).X1((Long) arrayList11.get(0));
                        }
                    }
                    erb h2 = erb.h(2, arrayList12.size(), urbVar.G1 == 2);
                    arrayList4.add(h2);
                    erbVar4.o = cm.M(56.0f) + erbVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = ep7.s1(urbVar.a).X1((Long) arrayList12.get(0));
                    }
                    ArrayList C0 = urbVar.C0();
                    erb h3 = erb.h(1, C0.size(), urbVar.G1 == 1);
                    arrayList4.add(h3);
                    erbVar4.o = cm.M(56.0f) + erbVar4.o;
                    if (C0.size() == 1 && (C0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) C0.get(0);
                    }
                    erb h4 = erb.h(3, urbVar.s1, urbVar.G1 == 3);
                    arrayList4.add(h4);
                    erbVar4.o = cm.M(56.0f) + erbVar4.o;
                    if (urbVar.s1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = urbVar.r1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = ep7.s1(urbVar.a).X1((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = ep7.s1(urbVar.a).X1((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = ep7.s1(urbVar.a).O1().N;
                    boolean z12 = urbVar.D1;
                    arrayList4.add(erb.g(cm.Q2(i27 <= 0 ? on6.M0(z12 ? 2131744149 : 2131744240, null) : on6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), j6c.Rc, 0, new frb(this, (byte) 3), urbVar.K0)));
                    erbVar4.o = cm.M(80.0f) + erbVar4.o;
                }
                if (!urbVar.S1) {
                    if (urbVar.D1 && !urbVar.E1) {
                        if (urbVar.z1) {
                            arrayList4.add(erb.b(on6.M0(2131748479, null), "", 5));
                            erbVar4.o = cm.M(50.0f) + erbVar4.o;
                            arrayList4.add(erb.b(on6.M0(2131748485, null), "", 6));
                            erbVar4.o = cm.M(50.0f) + erbVar4.o;
                            arrayList4.add(erb.g(null));
                            erbVar4.o = cm.M(12.0f) + erbVar4.o;
                        } else {
                            arrayList4.add(erb.b(on6.M0(2131748484, null), "", 5));
                            erbVar4.o = cm.M(50.0f) + erbVar4.o;
                            arrayList4.add(erb.g(on6.M0(2131748483, null)));
                            erbVar4.o = cm.M(30.0f) + erbVar4.o;
                        }
                    }
                    if (urbVar.D1) {
                        String M09 = on6.M0(2131744151, null);
                        boolean z13 = urbVar.u1;
                        erb erbVar11 = new erb(7, false);
                        erbVar11.c = (byte) 2;
                        erbVar11.e = M09;
                        erbVar11.k = z13;
                        arrayList4.add(erbVar11);
                        erbVar4.o = cm.M(50.0f) + erbVar4.o;
                    }
                    if (!urbVar.E1) {
                        String M010 = on6.M0(2131744253, null);
                        boolean z14 = urbVar.v1;
                        erb erbVar12 = new erb(7, false);
                        erbVar12.c = (byte) 0;
                        erbVar12.e = M010;
                        erbVar12.k = z14;
                        arrayList4.add(erbVar12);
                        erbVar4.o = cm.M(50.0f) + erbVar4.o;
                    }
                    if (!urbVar.D1 && !urbVar.E1) {
                        String M011 = on6.M0(z4 ? 2131744179 : z5 ? 2131744178 : 2131744173, null);
                        boolean z15 = urbVar.w1;
                        erb erbVar13 = new erb(7, false);
                        erbVar13.c = (byte) 1;
                        erbVar13.e = M011;
                        erbVar13.k = z15;
                        arrayList4.add(erbVar13);
                        erbVar4.o = cm.M(50.0f) + erbVar4.o;
                    }
                }
                z6 = urbVar.D1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || urbVar.E1) {
                    arrayList4.add(erb.g(null));
                    erbVar4.o = cm.M(12.0f) + erbVar4.o;
                } else if (!urbVar.S1 && urbVar.x1 && urbVar.V1 != null) {
                    if (z6) {
                        G3 = on6.M0(z4 ? 2131744144 : z5 ? 2131744146 : 2131744145, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = urbVar.J1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = on6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(erb.g(G3));
                    erbVar4.o = cm.M(f2) + erbVar4.o;
                }
                if (urbVar.w1 || urbVar.D1 || urbVar.E1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = urbVar.l1;
                    long m = inputPeer2 != null ? gl3.m(inputPeer2) : ztc.h(urbVar.a).e();
                    ep7.s1(urbVar.a).O1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(on6.M0(2131744310, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                pnb b = ep7.s1(urbVar.a).O1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(on6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(erb.b(on6.M0(2131744332, null), sb, 1));
                    erbVar4.o = cm.M(50.0f) + erbVar4.o;
                }
                if (!urbVar.S1 && ((!urbVar.x1 || urbVar.V1 == null) && !(z8 = urbVar.D1) && !urbVar.E1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = urbVar.J1;
                        G2 = on6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = on6.M0(z4 ? 2131744144 : z7 ? 2131744146 : 2131744145, null);
                    }
                    arrayList4.add(erb.g(G2));
                    erbVar4.o = cm.M(f2) + erbVar4.o;
                }
                if (urbVar.w1 && urbVar.x1 && urbVar.V1 != null) {
                    String M012 = on6.M0(2131744197, null);
                    BitmapDrawable bitmapDrawable = urbVar.U1;
                    erb erbVar14 = new erb(9, false);
                    erbVar14.e = M012;
                    erbVar14.d = bitmapDrawable;
                    erbVar14.q = (byte) 0;
                    arrayList4.add(erbVar14);
                    erbVar4.o = cm.M(50.0f) + erbVar4.o;
                    arrayList4.add(erb.g(on6.M0(2131744196, null)));
                    erbVar4.o = cm.M(72.0f) + erbVar4.o;
                }
                if (urbVar.E1) {
                    arrayList4.add(erb.b(on6.M0(2131748479, null), "", 5));
                    erbVar4.o = cm.M(50.0f) + erbVar4.o;
                    arrayList4.add(erb.g(null));
                    erbVar4.o = cm.M(52.0f) + erbVar4.o;
                }
                if (urbVar.D1 && urbVar.u1) {
                    String M013 = on6.M0(2131748488, null);
                    erb erbVar15 = new erb(8, false);
                    erbVar15.e = M013;
                    arrayList4.add(erbVar15);
                    erbVar4.o = cm.M(40.0f) + erbVar4.o;
                    erb erbVar16 = new erb(10, false);
                    erbVar16.q = (byte) 8;
                    arrayList4.add(erbVar16);
                    erbVar4.o = cm.M(75.0f) + erbVar4.o;
                    arrayList4.add(erb.g(on6.M0(2131748486, null)));
                    erbVar4.o = cm.M(50.0f) + erbVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            erb g2 = erb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            erbVar4.o = cm.M(12.0f) + erbVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!urbVar.S1) {
            }
            z6 = urbVar.D1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(erb.g(null));
            erbVar4.o = cm.M(12.0f) + erbVar4.o;
            if (urbVar.w1) {
            }
            z7 = z5;
            if (!urbVar.S1) {
                if (z8) {
                }
                arrayList4.add(erb.g(G2));
                erbVar4.o = cm.M(f2) + erbVar4.o;
            }
            if (urbVar.w1) {
                String M0122 = on6.M0(2131744197, null);
                BitmapDrawable bitmapDrawable2 = urbVar.U1;
                erb erbVar142 = new erb(9, false);
                erbVar142.e = M0122;
                erbVar142.d = bitmapDrawable2;
                erbVar142.q = (byte) 0;
                arrayList4.add(erbVar142);
                erbVar4.o = cm.M(50.0f) + erbVar4.o;
                arrayList4.add(erb.g(on6.M0(2131744196, null)));
                erbVar4.o = cm.M(72.0f) + erbVar4.o;
            }
            if (urbVar.E1) {
            }
            if (urbVar.D1) {
                String M0132 = on6.M0(2131748488, null);
                erb erbVar152 = new erb(8, false);
                erbVar152.e = M0132;
                arrayList4.add(erbVar152);
                erbVar4.o = cm.M(40.0f) + erbVar4.o;
                erb erbVar162 = new erb(10, false);
                erbVar162.q = (byte) 8;
                arrayList4.add(erbVar162);
                erbVar4.o = cm.M(75.0f) + erbVar4.o;
                arrayList4.add(erb.g(on6.M0(2131748486, null)));
                erbVar4.o = cm.M(50.0f) + erbVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!urbVar.S1) {
        }
        z6 = urbVar.D1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(erb.g(null));
        erbVar4.o = cm.M(12.0f) + erbVar4.o;
        if (urbVar.w1) {
        }
        z7 = z5;
        if (!urbVar.S1) {
        }
        if (urbVar.w1) {
        }
        if (urbVar.E1) {
        }
        if (urbVar.D1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.M);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        lrbVar = this.n;
        if (lrbVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        og5 og5Var = this.H;
        if (og5Var == null) {
            return;
        }
        byte b = 0;
        if (urb.H0(this.c, this.d).size() > 0) {
            og5Var.a(on6.M0(2131743152, null), new irb(this, b));
            return;
        }
        if (z) {
            og5Var.setRightText(null);
            return;
        }
        nj njVar = og5Var.b;
        njVar.c(null, false, true);
        njVar.setOnClickListener(null);
        njVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        jrb jrbVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet H0 = urb.H0(this.c, this.d);
        int i = this.a;
        urb urbVar = this.d0;
        if (i == 3) {
            urbVar.s1 = H0.size();
        } else if (i == 4) {
            urbVar.o1 = H0.size();
        }
        ep7 s1 = ep7.s1(urbVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            jrbVar = this.y;
            ArrayList arrayList4 = jrbVar.e;
            arrayList = jrbVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            eo5 eo5Var = (eo5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(eo5Var.getUid()))) {
                arrayList2.add(eo5Var);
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
                        eo5 eo5Var2 = new eo5(getContext(), X1, null, true, urbVar.K0);
                        eo5Var2.setOnClickListener(this);
                        arrayList3.add(eo5Var2);
                    }
                } else if (((eo5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        uja ujaVar = jrbVar.d;
        ArrayList arrayList5 = ujaVar.e;
        ArrayList arrayList6 = ujaVar.d;
        ArrayList arrayList7 = ujaVar.f;
        rrb rrbVar = (rrb) ujaVar.n;
        rrbVar.L = true;
        ArrayList arrayList8 = rrbVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = ujaVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((eo5) arrayList2.get(i4)).setOnClickListener(null);
        }
        ujaVar.c();
        if (z) {
            ujaVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            ujaVar.b = animatorSet;
            animatorSet.addListener(new qrb(ujaVar, arrayList2, objArr == true ? 1 : 0));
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
                eo5 eo5Var3 = (eo5) arrayList2.get(i5);
                arrayList5.add(eo5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(eo5Var3, (Property<eo5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(eo5Var3, (Property<eo5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(eo5Var3, (Property<eo5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                eo5 eo5Var4 = (eo5) arrayList3.get(i6);
                arrayList6.add(eo5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(eo5Var4, (Property<eo5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(eo5Var4, (Property<eo5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(eo5Var4, (Property<eo5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                ujaVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            ujaVar.b = null;
            ujaVar.c = false;
            rrbVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            ujaVar.addView((View) arrayList3.get(i8));
        }
        ujaVar.requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k() {
        float c = c();
        boolean z = this.Q;
        boolean z2 = false;
        Object[] objArr = 0;
        jrb jrbVar = this.y;
        if (z || this.b0 || getTranslationX() != 0.0f) {
            this.R = false;
            ValueAnimator valueAnimator = this.T;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.T = null;
            }
            jrbVar.setTranslationY(c);
        } else if (!this.R || Math.abs(this.S - c) > 1.0f) {
            this.R = true;
            ValueAnimator valueAnimator2 = this.T;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.T = null;
            }
            float translationY = jrbVar.getTranslationY();
            this.S = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.T = ofFloat;
            ofFloat.addUpdateListener(new grb(this, objArr == true ? 1 : 0));
            this.T.addListener(new ckb(this, (byte) 6));
            this.T.setInterpolator(new LinearInterpolator());
            this.T.setDuration(180L);
            this.T.start();
        }
        boolean z3 = this.J;
        he8 he8Var = this.I;
        if (!z3) {
            he8Var.setVisibility(8);
            return;
        }
        he8Var.setVisibility(0);
        float f = -he8Var.getHeight();
        int i = 0;
        while (true) {
            bn9 bn9Var = this.f;
            if (i >= bn9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = bn9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                f = this.e.getPaddingTop() + childAt.getY();
                break;
            }
            i++;
        }
        if (this.U != z2) {
            this.U = z2;
            ((af0) he8Var.e).c(true, (z2 || this.a != 0) ? 0.0f : 1.0f);
        }
        he8Var.setTranslationY(Math.max(cm.m, f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = urb.W1;
        v18.f(this.d0.a).b(this, v18.V);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jrb jrbVar = this.y;
        if (!jrbVar.e.contains(view)) {
            return;
        }
        eo5 eo5Var = (eo5) view;
        if (!eo5Var.H) {
            eo5 eo5Var2 = jrbVar.f;
            if (eo5Var2 != null) {
                eo5Var2.a();
                jrbVar.f = null;
            }
            jrbVar.f = eo5Var;
            eo5Var.b();
            return;
        }
        jrbVar.f = null;
        uja ujaVar = jrbVar.d;
        rrb rrbVar = (rrb) ujaVar.n;
        rrbVar.L = true;
        rrbVar.e.remove(eo5Var);
        eo5Var.setOnClickListener(null);
        ujaVar.c();
        ujaVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        ujaVar.b = animatorSet;
        animatorSet.addListener(new sf8((Object) ujaVar, (Object) eo5Var, (byte) 20));
        ArrayList arrayList = ujaVar.h;
        arrayList.clear();
        arrayList.add(eo5Var);
        ArrayList arrayList2 = ujaVar.d;
        arrayList2.clear();
        ujaVar.e.clear();
        arrayList2.add(eo5Var);
        ArrayList arrayList3 = ujaVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(eo5Var, (Property<eo5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(eo5Var, (Property<eo5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(eo5Var, (Property<eo5, Float>) View.ALPHA, 1.0f, 0.0f));
        ujaVar.requestLayout();
        long uid = eo5Var.getUid();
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
        int i = urb.W1;
        v18.f(this.d0.a).n(this, v18.V);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = urb.W1;
        urb urbVar = this.d0;
        int i4 = urbVar.e;
        if (i4 > 0) {
            this.a0 = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, cm.m + (this.a == 0 ? 0 : cm.M(56.0f)), 0, 0);
        boolean z = this.c0;
        boolean z2 = urbVar.d;
        nrb nrbVar = this.r;
        bn9 bn9Var = this.f;
        if (z != z2) {
            float c = c();
            if (urbVar.d && c + Math.min(cm.M(150.0f), this.y.O) > bn9Var.getPaddingTop()) {
                wg6 wg6Var = new wg6(getContext(), 2, 0.7f);
                wg6Var.a = 1;
                wg6Var.p = -cm.M(56.0f);
                this.h.v0(wg6Var);
            }
            int i5 = this.a;
            boolean z3 = urbVar.d;
            View view = this.s;
            if (i5 == 0) {
                nrbVar.setTranslationY(z3 ? this.a0 : 0.0f);
                view.setTranslationY(urbVar.d ? this.a0 : 0.0f);
            } else {
                int i6 = this.a0;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = nrbVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    nrbVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                nrbVar.d = ofFloat;
                ofFloat.addUpdateListener(new mrb(nrbVar, (byte) 1));
                nrbVar.d.addListener(new ckb(nrbVar, (byte) 7));
                nrbVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = nrbVar.d;
                i83 i83Var = kb.w;
                valueAnimator2.setInterpolator(i83Var);
                nrbVar.d.start();
                view.setTranslationY(urbVar.d ? this.a0 : -r5);
                this.b0 = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(i83Var).withEndAction(new frb(this, b)).start();
            }
            this.c0 = urbVar.d;
        }
        bn9Var.setPadding(0, 0, 0, nrbVar.getMeasuredHeight());
    }
}
