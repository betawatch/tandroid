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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class teb extends FrameLayout implements View.OnClickListener, jr7 {
    public final n85 E;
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
    public final /* synthetic */ yeb a0;
    public final gl6 b;
    public final ArrayList c;
    public final HashMap d;
    public final FrameLayout e;
    public final tb9 f;
    public final b86 h;
    public final oeb n;
    public final reb r;
    public final View s;
    public final o51 w;
    public final o51 x;
    public final meb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public teb(yeb yebVar, Context context) {
        super(context);
        this.a0 = yebVar;
        this.b = new gl6();
        this.c = new ArrayList();
        this.d = new HashMap();
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.S = -1;
        int i = yeb.T1;
        n85 n85Var = new n85(context, yebVar.H0);
        this.E = n85Var;
        meb mebVar = new meb(this, context, yebVar.H0, new jeb(this, (byte) 4));
        this.y = mebVar;
        int i2 = ctb.h5;
        aub.h(i2, yebVar.H0, mebVar);
        mebVar.setOnSearchTextChange(new keb(this, (byte) 3));
        j38 j38Var = new j38(context, yebVar.H0);
        this.F = j38Var;
        j38Var.h = new jeb(this, (byte) 5);
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, gl.M(56.0f) + gl.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, uxe.e(-1, -1, nr7.D1));
        tb9 tb9Var = new tb9(context, yebVar.H0);
        this.f = tb9Var;
        tb9Var.setClipToPadding(false);
        tb9Var.setTranslateSelector(true);
        byte b = 2;
        oeb oebVar = new oeb(this, context, yebVar.H0, mebVar, new ja8(yebVar, b));
        this.n = oebVar;
        tb9Var.setAdapter(oebVar);
        oebVar.h = tb9Var;
        b86 b86Var = new b86();
        this.h = b86Var;
        tb9Var.setLayoutManager(b86Var);
        tb9Var.setOnScrollListener(new l62(this, b));
        tb9Var.setOnItemClickListener(new t1a(this, context, (byte) 7));
        frameLayout.addView(tb9Var, uxe.c(-1.0f, -1));
        neb nebVar = new neb(this);
        nebVar.n(350L);
        nebVar.o(q53.h);
        nebVar.C = false;
        nebVar.m = false;
        tb9Var.setItemAnimator(nebVar);
        frameLayout.addView(mebVar, uxe.e(-1, -2, 55));
        frameLayout.addView(n85Var, uxe.e(-1, 32, 55));
        addView(j38Var, uxe.e(-1, -2, 55));
        reb rebVar = new reb(this, context);
        this.r = rebVar;
        rebVar.setClickable(true);
        rebVar.setOrientation(1);
        rebVar.setPadding(gl.M(10.0f) + yebVar.s0, gl.M(10.0f), gl.M(10.0f) + yebVar.s0, gl.M(10.0f));
        aub.h(i2, yebVar.H0, rebVar);
        o51 o51Var = new o51(yebVar.H0, context, true);
        this.w = o51Var;
        o51Var.setOnClickListener(new leb(this, (byte) 1));
        o51Var.f();
        rebVar.addView(o51Var, uxe.r(-1, 48, 87));
        o51 o51Var2 = new o51(yebVar.H0, context, false);
        this.x = o51Var2;
        o51Var2.setOnClickListener(new leb(this, b));
        o51Var2.f();
        rebVar.addView(o51Var2, uxe.t(-1, 48, 87, 0, 8, 0, 0));
        View view = new View(context);
        this.s = view;
        aub.h(i2, yebVar.H0, view);
        addView(view, uxe.d(-1, 500.0f, 87, 0.0f, 0.0f, 0.0f, -500.0f));
        addView(rebVar, uxe.e(-1, -2, 87));
    }

    public static boolean d(String str, TLObject tLObject) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            String lowerCase = gl.J3(ogc.r(user)).toLowerCase();
            if (lowerCase.startsWith(str) || mm9.s(" ", str, lowerCase)) {
                return true;
            }
            String lowerCase2 = gl.J3(ogc.p(user)).toLowerCase();
            if (lowerCase2.startsWith(str) || mm9.s(" ", str, lowerCase2)) {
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
            if (lowerCase3.startsWith(str) || mm9.s(" ", str, lowerCase3)) {
                return true;
            }
            String lowerCase4 = gl.J3(ae2.K(chat, false)).toLowerCase();
            if (lowerCase4.startsWith(str) || mm9.s(" ", str, lowerCase4)) {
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
            int i = yeb.T1;
            arrayList.addAll(fg7.s1(this.a0.a).O1().L);
            int i2 = 0;
            while (true) {
                gl6 gl6Var = this.b;
                if (i2 >= gl6Var.m()) {
                    break;
                }
                long j = gl6Var.j(i2);
                if (!((Boolean) gl6Var.n(i2)).booleanValue()) {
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
        yeb yebVar = this.a0;
        if (i == 4) {
            arrayList.addAll(yebVar.j1);
            hashMap.putAll(yebVar.k1);
        } else if (i == 5) {
            arrayList.addAll(yebVar.z1);
        } else if (i == 1) {
            int i2 = yeb.T1;
            ArrayList C0 = yebVar.C0();
            for (int i3 = 0; i3 < C0.size(); i3 = tte.c(i3, 1, ((TLRPC.User) C0.get(i3)).id, arrayList)) {
            }
        } else if (i == 2) {
            arrayList.addAll(yebVar.m1);
        } else if (i == 3) {
            arrayList.addAll(yebVar.n1);
            hashMap.putAll(yebVar.o1);
        } else if (i == 6) {
            a(false);
        }
        this.n.getClass();
        this.h.j1(false);
        j(false);
        meb mebVar = this.y;
        mebVar.setText("");
        mebVar.setVisibility(i == 0 ? 8 : 0);
        mebVar.M = true;
        this.J = null;
        h(false);
        f(false);
        g(false);
        int i4 = this.a;
        tb9 tb9Var = this.f;
        if (i4 != 0) {
            tb9Var.z0(0);
        }
        tb9Var.requestLayout();
        this.S = -1;
    }

    public final float c() {
        int i = 0;
        float f = -m00.d(150.0f, Math.min(gl.M(150.0f), this.y.L), 0);
        while (true) {
            tb9 tb9Var = this.f;
            if (i >= tb9Var.getChildCount()) {
                return f;
            }
            View childAt = tb9Var.getChildAt(i);
            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 34) {
                return Math.max(f, childAt.getY());
            }
            i++;
        }
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        hd hdVar;
        if (i != nr7.T || (chatFull = (TLRPC.ChatFull) objArr[0]) == null || (hdVar = this.H) == null || this.I != chatFull.id) {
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
        yeb yebVar = this.a0;
        if (chatParticipants != null && chatParticipants.participants != null) {
            for (int i3 = 0; i3 < chatParticipants.participants.size(); i3++) {
                long j2 = chatParticipants.participants.get(i3).user_id;
                int i4 = yeb.T1;
                TLRPC.User X1 = fg7.s1(yebVar.a).X1(Long.valueOf(j2));
                if (X1 != null && !ogc.D(X1) && !X1.bot && X1.id != 777000 && j2 != 0) {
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
            int i5 = yeb.T1;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yebVar.H0, context);
            alertDialog$Builder.a.U = ve6.M0(2131744184, null);
            yo8.y(null, 2131752562, alertDialog$Builder, null);
            return;
        }
        Context context2 = getContext();
        int i6 = yeb.T1;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, yebVar.H0, context2);
        alertDialog$Builder2.a.U = ve6.G(arrayList2.size(), "StoryPrivacyGroupNonContacts", new Object[0]);
        alertDialog$Builder2.j(ve6.G(arrayList.size(), "StoryPrivacyGroupAddContacts", new Object[0]), new bt0((Object) this, j, (Object) arrayList, (byte) 10));
        yo8.y(null, 2131752562, alertDialog$Builder2, null);
    }

    public final void f(boolean z) {
        int i = this.a;
        yeb yebVar = this.a0;
        o51 o51Var = this.x;
        int i2 = 0;
        o51 o51Var2 = this.w;
        if (i == 0) {
            o51Var2.setShowZero(false);
            o51Var2.setEnabled(true);
            o51Var2.c(0, z);
            if (yebVar.B1) {
                o51Var2.i(ve6.M0(2131744200, null), z, true);
            } else if (yebVar.P1) {
                o51Var2.i(ve6.M0(2131744200, null), z, true);
            } else {
                int i3 = yebVar.y1;
                if (i3 == 1) {
                    o51Var2.i(ve6.M0(yebVar.A1 ? 2131744265 : 2131744204, null), z, true);
                } else {
                    o51Var2.i(ve6.H(',', "StoryPrivacyButtonPostMultiple", i3), z, true);
                }
            }
            o51Var.setVisibility(8);
            return;
        }
        ArrayList arrayList = this.c;
        if (i == 1) {
            o51Var2.setShowZero(false);
            o51Var2.setEnabled(true);
            o51Var2.i(ve6.M0(2131744199, null), z, true);
            o51Var2.c(arrayList.size(), z);
            o51Var.setVisibility(8);
            return;
        }
        reb rebVar = this.r;
        if (i == 3) {
            int size = yeb.H0(arrayList, this.d).size();
            yebVar.p1 = size;
            o51Var2.i(ve6.M0(2131744200, null), z, true);
            o51Var2.setShowZero(false);
            rebVar.a(size <= 0, z);
            o51Var2.c(size, z);
            o51Var2.setEnabled(size > 0);
            o51Var.setVisibility(8);
            return;
        }
        if (i == 2) {
            o51Var2.setShowZero(false);
            o51Var2.setEnabled(true);
            if (arrayList.isEmpty()) {
                o51Var2.i(ve6.M0(2131744200, null), z, true);
                o51Var2.c(0, z);
            } else {
                o51Var2.i(ve6.M0(2131744205, null), z, true);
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
                int size2 = yeb.H0(yebVar.j1, yebVar.k1).size();
                yebVar.l1 = size2;
                o51Var2.i(ve6.M0(2131744200, null), z, true);
                o51Var2.setShowZero(false);
                rebVar.a(false, z);
                o51Var2.c(size2, z);
                o51Var2.setEnabled(true);
                o51Var.setVisibility(8);
                return;
            }
            return;
        }
        o51Var2.setShowZero(false);
        o51Var2.setEnabled(true);
        o51Var2.i(ve6.M0(2131744199, null), z, true);
        int i4 = yeb.T1;
        dbb O1 = fg7.s1(yebVar.a).O1();
        if (!O1.O) {
            while (true) {
                gl6 gl6Var = this.b;
                if (i2 >= gl6Var.m()) {
                    break;
                }
                long j = gl6Var.j(i2);
                ((Boolean) gl6Var.n(i2)).getClass();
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
        yeb yebVar = this.a0;
        ArrayList arrayList2 = yebVar.z1;
        HashMap hashMap = yebVar.o1;
        ArrayList arrayList3 = yebVar.n1;
        ArrayList arrayList4 = yebVar.m1;
        HashMap hashMap2 = yebVar.k1;
        ArrayList arrayList5 = yebVar.j1;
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
        if (this.a == 3 && (yebVar.D1 != 3 || (arrayList6.isEmpty() && hashMap3.isEmpty()))) {
            if (arrayList6.isEmpty() && hashMap3.isEmpty()) {
                int i2 = this.S;
                if (i2 != -1) {
                    yebVar.D1 = i2;
                }
            } else {
                this.S = yebVar.D1;
                yebVar.D1 = 3;
            }
        }
        HashSet H0 = yeb.H0(arrayList6, hashMap3);
        int i3 = 0;
        while (true) {
            arrayList = this.M;
            if (i3 >= arrayList.size()) {
                break;
            }
            ieb iebVar = (ieb) arrayList.get(i3);
            if (iebVar != null) {
                byte b = iebVar.i;
                if (b > 0) {
                    iebVar.k = yebVar.D1 == b;
                    iebVar.l = false;
                } else {
                    TLRPC.User user = iebVar.g;
                    if (user != null) {
                        boolean contains = arrayList6.contains(Long.valueOf(user.id));
                        iebVar.k = contains;
                        iebVar.l = !contains && H0.contains(Long.valueOf(iebVar.g.id));
                    } else {
                        TLRPC.Chat chat = iebVar.h;
                        if (chat != null) {
                            iebVar.k = hashMap3.containsKey(Long.valueOf(chat.id));
                            iebVar.l = false;
                        }
                    }
                }
            }
            i3++;
        }
        int i4 = 0;
        while (true) {
            tb9 tb9Var = this.f;
            if (i4 >= tb9Var.getChildCount()) {
                i(z);
                return;
            }
            View childAt = tb9Var.getChildAt(i4);
            if ((childAt instanceof xeb) && (S = RecyclerView.S(childAt)) >= 0 && S < arrayList.size()) {
                ieb iebVar2 = (ieb) arrayList.get(S);
                xeb xebVar = (xeb) childAt;
                xebVar.c(iebVar2.k || iebVar2.l, z);
                TLRPC.Chat chat2 = iebVar2.h;
                if (chat2 != null) {
                    xebVar.b(z, yebVar.E0(chat2) > 200 ? 0.3f : 1.0f);
                } else {
                    if (iebVar2.l && !iebVar2.k) {
                        r8 = 0.5f;
                    }
                    xebVar.b(z, r8);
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
        oeb oebVar;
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
        n85 n85Var = this.E;
        yeb yebVar = this.a0;
        if (i3 != 0) {
            j38 j38Var = this.F;
            if (i3 == 1) {
                j38Var.e(ve6.M0(2131744219, null));
                j38Var.d(true);
                ((qd0) j38Var.e).c(false, 0.0f);
                arrayList4.add(ieb.d());
                arrayList4.add(ieb.c());
                arrayList4.size();
                arrayList4.add(ieb.e());
                arrayList4.add(ieb.f());
                M2 = gl.M(56.0f) + 0.0f + gl.M(150.0f) + gl.M(32.0f);
                n85Var.setText(ve6.M0(2131744220, null));
                i(z);
                this.G = true;
            } else if (i3 == 2) {
                j38Var.e(ve6.M0(2131744214, null));
                j38Var.d(true);
                ((qd0) j38Var.e).c(false, 0.0f);
                arrayList4.add(ieb.d());
                arrayList4.add(ieb.c());
                arrayList4.size();
                arrayList4.add(ieb.e());
                arrayList4.add(ieb.f());
                M2 = gl.M(56.0f) + 0.0f + gl.M(150.0f) + gl.M(32.0f);
                n85Var.setText(ve6.M0(2131744215, null));
                i(z);
                this.G = true;
            } else if (i3 == 3) {
                j38Var.e(ve6.M0(2131744212, null));
                j38Var.d(true);
                ((qd0) j38Var.e).c(false, 0.0f);
                arrayList4.add(ieb.d());
                arrayList4.add(ieb.c());
                arrayList4.size();
                arrayList4.add(ieb.e());
                arrayList4.add(ieb.f());
                M2 = gl.M(56.0f) + 0.0f + gl.M(150.0f) + gl.M(32.0f);
                n85Var.setText(ve6.M0(2131744213, null));
                i(z);
                this.G = true;
            } else if (i3 == 5) {
                j38Var.e(ve6.M0(2131744223, null));
                j38Var.d(yebVar.E1);
                ((qd0) j38Var.e).c(false, 0.0f);
                arrayList4.add(ieb.d());
                arrayList4.add(ieb.c());
                arrayList4.size();
                arrayList4.add(ieb.e());
                arrayList4.add(ieb.f());
                M2 = gl.M(56.0f) + 0.0f + gl.M(150.0f) + gl.M(32.0f);
                n85Var.setText(ve6.M0(2131744224, null));
                i(z);
                this.G = true;
            } else if (i3 == 6) {
                j38Var.e(ve6.M0(2131744221, null));
                j38Var.d(true);
                ((qd0) j38Var.e).c(false, 0.0f);
                arrayList4.add(ieb.d());
                arrayList4.add(ieb.c());
                arrayList4.size();
                arrayList4.add(ieb.e());
                arrayList4.add(ieb.f());
                M2 = gl.M(56.0f) + 0.0f + gl.M(150.0f) + gl.M(32.0f);
                n85Var.setText(ve6.M0(2131744222, null));
                i(z);
                this.G = true;
            } else if (i3 == 4) {
                j38Var.e(ve6.M0(2131744216, null));
                j38Var.d(true);
                ((qd0) j38Var.e).c(false, 0.0f);
                arrayList4.add(ieb.d());
                arrayList4.add(ieb.c());
                arrayList4.size();
                arrayList4.add(ieb.e());
                arrayList4.add(ieb.f());
                M = gl.M(56.0f) + 0.0f + gl.M(150.0f) + gl.M(32.0f);
                n85Var.setText(ve6.M0(2131744217, null));
                i(z);
                this.G = true;
                boolean isEmpty = TextUtils.isEmpty(this.J);
                if (this.a != 0) {
                    String lowerCase = gl.J3(this.J).toLowerCase();
                    int i4 = this.a;
                    if (i4 == 5) {
                        int i5 = yeb.T1;
                        arrayList = new ArrayList();
                        fg7 s1 = fg7.s1(yebVar.a);
                        ArrayList arrayList5 = s1.y;
                        for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList5.get(i6);
                            if (s1.x(dialog)) {
                                boolean D = bh3.D(dialog.id);
                                long j = dialog.id;
                                if (D) {
                                    TLRPC.User X12 = s1.X1(Long.valueOf(j));
                                    if (X12 != null && !X12.bot && X12.id != 777000 && !ogc.D(X12)) {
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
                        boolean z10 = yebVar.O1 && (i4 == 3 || i4 == 6);
                        fg7 s12 = fg7.s1(yebVar.a);
                        HashMap hashMap = new HashMap();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = s12.y;
                        ConcurrentHashMap concurrentHashMap = pw2.r(yebVar.a).g0;
                        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
                            if (yebVar.Q1) {
                                z2 = isEmpty;
                                z3 = z10;
                                f = M;
                            } else {
                                z3 = z10;
                                f = M;
                                z2 = isEmpty;
                                pw2.r(yebVar.a).A(0L, false);
                            }
                            yebVar.Q1 = true;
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
                                if (X13 != null && !X13.bot && X13.id != 777000 && !ogc.D(X13) && !X13.deleted && (!z11 || (concurrentHashMap != null && concurrentHashMap.get(Long.valueOf(X13.id)) != null))) {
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
                                if (!hashMap.containsKey(l) && (X1 = s12.X1(l)) != null && !X1.bot && X1.id != 777000 && !ogc.D(X1)) {
                                    arrayList6.add(X1);
                                    hashMap.put(Long.valueOf(X1.id), Boolean.TRUE);
                                }
                            }
                        }
                        arrayList = arrayList6;
                    }
                    ArrayList arrayList8 = this.c;
                    HashMap hashMap2 = this.d;
                    HashSet H0 = yeb.H0(arrayList8, hashMap2);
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
                                ieb i13 = ieb.i(user, contains, !contains && H0.contains(Long.valueOf(user.id)));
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
                                    ieb iebVar = new ieb(3, true);
                                    iebVar.h = chat;
                                    iebVar.k = containsKey;
                                    int i17 = this.a;
                                    iebVar.m = i17 == 2 || i17 == 4;
                                    arrayList4.add(iebVar);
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
                                ieb i19 = ieb.i(user2, contains2, !contains2 && H0.contains(Long.valueOf(user2.id)));
                                int i20 = this.a;
                                i19.m = i20 == 2 || i20 == 4;
                                arrayList4.add(i19);
                                f += gl.M(56.0f);
                                i++;
                            } else if (tLObject3 instanceof TLRPC.Chat) {
                                TLRPC.Chat chat2 = (TLRPC.Chat) tLObject3;
                                boolean containsKey2 = hashMap2.containsKey(Long.valueOf(chat2.id));
                                arrayList2 = arrayList8;
                                ieb iebVar2 = new ieb(3, true);
                                iebVar2.h = chat2;
                                iebVar2.k = containsKey2;
                                int i21 = this.a;
                                iebVar2.m = i21 == 2 || i21 == 4;
                                arrayList4.add(iebVar2);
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
                            arrayList4.add(new ieb(5, false));
                            f += gl.M(150.0f);
                        }
                        tb9 tb9Var = this.f;
                        float measuredHeight = (tb9Var != null ? ((tb9Var.getMeasuredHeight() - tb9Var.getPaddingTop()) - tb9Var.getPaddingBottom()) + (yebVar.d ? this.U : 0) : ((gl.q.y - gl.M(56.0f)) - gl.n) - gl.M(42.0f)) - f;
                        if (measuredHeight > 0.0f) {
                            ieb iebVar3 = new ieb(-1, false);
                            iebVar3.p = (int) measuredHeight;
                            arrayList4.add(iebVar3);
                        }
                    }
                }
                if (this.h.t) {
                    Collections.reverse(arrayList4);
                }
                oebVar = this.n;
                if (oebVar != null) {
                    if (!z || yebVar.D1 == 0) {
                        oebVar.f();
                    } else {
                        oebVar.E(arrayList3, arrayList4);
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
            oebVar = this.n;
            if (oebVar != null) {
            }
            this.e.invalidate();
        }
        this.G = false;
        n85Var.setVisibility(8);
        int i22 = yeb.T1;
        int i23 = yebVar.a;
        ArrayList arrayList10 = yebVar.n1;
        ArrayList arrayList11 = yebVar.j1;
        HashSet hashSet = yebVar.q1;
        ArrayList arrayList12 = yebVar.m1;
        ArrayList arrayList13 = fg7.s1(i23).O1().T;
        ieb iebVar4 = new ieb(-1, false);
        iebVar4.o = 24;
        arrayList4.add(iebVar4);
        if (yebVar.B1) {
            String M03 = ve6.M0(2131748535, null);
            ieb iebVar5 = new ieb(11, false);
            iebVar5.e = M03;
            arrayList4.add(iebVar5);
            iebVar4.o = gl.M(72.0f) + iebVar4.o;
        } else if (yebVar.v1 && (yebVar.P1 || arrayList13 == null || arrayList13.size() <= 1)) {
            String M04 = yebVar.P1 ? ve6.M0(2131744218, null) : ve6.M0(yebVar.A1 ? 2131744266 : 2131744207, null);
            if (yebVar.A1) {
                G = ve6.M0(2131744267, null);
            } else {
                int i24 = yebVar.G1;
                G = i24 != Integer.MAX_VALUE ? ve6.G(i24 / 3600, "StoryPrivacyAlertSubtitle", new Object[0]) : ve6.M0(2131744210, null);
            }
            ieb iebVar6 = new ieb(4, false);
            iebVar6.e = M04;
            iebVar6.f = G;
            arrayList4.add(iebVar6);
            iebVar4.o = gl.M(72.0f) + iebVar4.o;
        } else {
            String M05 = ve6.M0(yebVar.A1 ? 2131744264 : 2131744164, null);
            ieb iebVar7 = new ieb(8, false);
            iebVar7.e = M05;
            arrayList4.add(iebVar7);
            iebVar4.o = gl.M(50.0f) + iebVar4.o;
            TLRPC.InputPeer inputPeer = yebVar.i1;
            if (inputPeer == null || (inputPeer instanceof TLRPC.TL_inputPeerSelf)) {
                ieb i25 = ieb.i(bgc.h(yebVar.a).f(), false, false);
                i25.n = true;
                arrayList4.add(i25);
                iebVar4.o = gl.M(62.0f) + iebVar4.o;
            } else if (inputPeer instanceof TLRPC.TL_inputPeerUser) {
                ieb i26 = ieb.i(fg7.s1(yebVar.a).X1(Long.valueOf(yebVar.i1.user_id)), false, false);
                i26.n = true;
                arrayList4.add(i26);
                iebVar4.o = gl.M(62.0f) + iebVar4.o;
            } else {
                if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M06 = fg7.s1(yebVar.a).M0(Long.valueOf(yebVar.i1.channel_id));
                    ieb iebVar8 = new ieb(3, true);
                    iebVar8.h = M06;
                    iebVar8.k = false;
                    iebVar8.n = true;
                    arrayList4.add(iebVar8);
                    z5 = ae2.V(M06);
                    iebVar4.o = gl.M(104.0f) + iebVar4.o;
                    z4 = false;
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M07 = fg7.s1(yebVar.a).M0(Long.valueOf(yebVar.i1.chat_id));
                    ieb iebVar9 = new ieb(3, true);
                    iebVar9.h = M07;
                    iebVar9.k = false;
                    iebVar9.n = true;
                    arrayList4.add(iebVar9);
                    iebVar4.o = gl.M(104.0f) + iebVar4.o;
                    z5 = false;
                    z4 = false;
                }
                ieb g = ieb.g(null);
                g.c = !z4 ? (byte) 1 : (byte) 2;
                arrayList4.add(g);
                iebVar4.o = gl.M(12.0f) + iebVar4.o;
                if (z4) {
                    String M08 = ve6.M0(yebVar.A1 ? 2131744263 : 2131744159, null);
                    ieb iebVar10 = new ieb(8, false);
                    iebVar10.e = M08;
                    arrayList4.add(iebVar10);
                    iebVar4.o = gl.M(40.0f) + iebVar4.o;
                }
                if (z4 || yebVar.B1) {
                    f2 = 80.0f;
                } else {
                    f2 = 80.0f;
                    ieb h = ieb.h(4, yebVar.l1, yebVar.D1 == 4);
                    arrayList4.add(h);
                    iebVar4.o = gl.M(56.0f) + iebVar4.o;
                    if (yebVar.l1 == 1) {
                        if (arrayList11.size() != 1) {
                            Iterator it2 = yebVar.k1.values().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList14 = (ArrayList) it2.next();
                                if (arrayList14.size() >= 1) {
                                    h.g = fg7.s1(yebVar.a).X1((Long) arrayList14.get(0));
                                    break;
                                }
                            }
                        } else {
                            h.g = fg7.s1(yebVar.a).X1((Long) arrayList11.get(0));
                        }
                    }
                    ieb h2 = ieb.h(2, arrayList12.size(), yebVar.D1 == 2);
                    arrayList4.add(h2);
                    iebVar4.o = gl.M(56.0f) + iebVar4.o;
                    if (arrayList12.size() == 1) {
                        h2.g = fg7.s1(yebVar.a).X1((Long) arrayList12.get(0));
                    }
                    ArrayList C0 = yebVar.C0();
                    ieb h3 = ieb.h(1, C0.size(), yebVar.D1 == 1);
                    arrayList4.add(h3);
                    iebVar4.o = gl.M(56.0f) + iebVar4.o;
                    if (C0.size() == 1 && (C0.get(0) instanceof TLRPC.User)) {
                        h3.g = (TLRPC.User) C0.get(0);
                    }
                    ieb h4 = ieb.h(3, yebVar.p1, yebVar.D1 == 3);
                    arrayList4.add(h4);
                    iebVar4.o = gl.M(56.0f) + iebVar4.o;
                    if (yebVar.p1 == 1) {
                        if (arrayList10.size() != 1) {
                            Iterator it3 = yebVar.o1.values().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                ArrayList arrayList15 = (ArrayList) it3.next();
                                if (arrayList15.size() >= 1) {
                                    h4.g = fg7.s1(yebVar.a).X1((Long) arrayList15.get(0));
                                    break;
                                }
                            }
                        } else {
                            h4.g = fg7.s1(yebVar.a).X1((Long) arrayList10.get(0));
                        }
                    }
                    int i27 = fg7.s1(yebVar.a).O1().N;
                    boolean z12 = yebVar.A1;
                    arrayList4.add(ieb.g(gl.O2(i27 <= 0 ? ve6.M0(z12 ? 2131744274 : 2131744365, null) : ve6.G(i27, z12 ? "StoryLiveBlockList" : "StoryBlockList", new Object[0]), ctb.Xc, 0, new jeb(this, (byte) 3), yebVar.H0)));
                    iebVar4.o = gl.M(80.0f) + iebVar4.o;
                }
                if (!yebVar.P1) {
                    if (yebVar.A1 && !yebVar.B1) {
                        if (yebVar.w1) {
                            arrayList4.add(ieb.b(ve6.M0(2131748543, null), "", 5));
                            iebVar4.o = gl.M(50.0f) + iebVar4.o;
                            arrayList4.add(ieb.b(ve6.M0(2131748549, null), "", 6));
                            iebVar4.o = gl.M(50.0f) + iebVar4.o;
                            arrayList4.add(ieb.g(null));
                            iebVar4.o = gl.M(12.0f) + iebVar4.o;
                        } else {
                            arrayList4.add(ieb.b(ve6.M0(2131748548, null), "", 5));
                            iebVar4.o = gl.M(50.0f) + iebVar4.o;
                            arrayList4.add(ieb.g(ve6.M0(2131748547, null)));
                            iebVar4.o = gl.M(30.0f) + iebVar4.o;
                        }
                    }
                    if (yebVar.A1) {
                        String M09 = ve6.M0(2131744276, null);
                        boolean z13 = yebVar.r1;
                        ieb iebVar11 = new ieb(7, false);
                        iebVar11.c = (byte) 2;
                        iebVar11.e = M09;
                        iebVar11.k = z13;
                        arrayList4.add(iebVar11);
                        iebVar4.o = gl.M(50.0f) + iebVar4.o;
                    }
                    if (!yebVar.B1) {
                        String M010 = ve6.M0(2131744378, null);
                        boolean z14 = yebVar.s1;
                        ieb iebVar12 = new ieb(7, false);
                        iebVar12.c = (byte) 0;
                        iebVar12.e = M010;
                        iebVar12.k = z14;
                        arrayList4.add(iebVar12);
                        iebVar4.o = gl.M(50.0f) + iebVar4.o;
                    }
                    if (!yebVar.A1 && !yebVar.B1) {
                        String M011 = ve6.M0(z4 ? 2131744304 : z5 ? 2131744303 : 2131744298, null);
                        boolean z15 = yebVar.t1;
                        ieb iebVar13 = new ieb(7, false);
                        iebVar13.c = (byte) 1;
                        iebVar13.e = M011;
                        iebVar13.k = z15;
                        arrayList4.add(iebVar13);
                        iebVar4.o = gl.M(50.0f) + iebVar4.o;
                    }
                }
                z6 = yebVar.A1;
                String str = "StoryKeepGroupInfo";
                if (!z6 || yebVar.B1) {
                    arrayList4.add(ieb.g(null));
                    iebVar4.o = gl.M(12.0f) + iebVar4.o;
                } else if (!yebVar.P1 && yebVar.u1 && yebVar.S1 != null) {
                    if (z6) {
                        G3 = ve6.M0(z4 ? 2131744269 : z5 ? 2131744271 : 2131744270, null);
                    } else {
                        String str2 = z4 ? "StoryKeepInfo" : z5 ? "StoryKeepChannelInfo" : "StoryKeepGroupInfo";
                        int i28 = yebVar.G1;
                        if (i28 == Integer.MAX_VALUE) {
                            i28 = 86400;
                        }
                        G3 = ve6.G(i28 / 3600, str2, new Object[0]);
                    }
                    arrayList4.add(ieb.g(G3));
                    iebVar4.o = gl.M(f2) + iebVar4.o;
                }
                if (yebVar.t1 || yebVar.A1 || yebVar.B1) {
                    z7 = z5;
                } else {
                    TLRPC.InputPeer inputPeer2 = yebVar.i1;
                    long m = inputPeer2 != null ? bh3.m(inputPeer2) : bgc.h(yebVar.a).e();
                    fg7.s1(yebVar.a).O1().A(m, true);
                    StringBuilder sb = new StringBuilder();
                    if (hashSet.isEmpty()) {
                        sb.append(ve6.M0(2131744435, null));
                        z7 = z5;
                    } else {
                        z7 = z5;
                        if (hashSet.size() < 3) {
                            Iterator it4 = hashSet.iterator();
                            while (it4.hasNext()) {
                                Iterator it5 = it4;
                                xab b = fg7.s1(yebVar.a).O1().A(m, true).b(((Integer) it4.next()).intValue());
                                if (b != null) {
                                    if (sb.length() != 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(b.b);
                                }
                                it4 = it5;
                            }
                        } else {
                            sb.append(ve6.G(hashSet.size(), "StoriesAlbumCount", new Object[0]));
                        }
                    }
                    arrayList4.add(ieb.b(ve6.M0(2131744457, null), sb, 1));
                    iebVar4.o = gl.M(50.0f) + iebVar4.o;
                }
                if (!yebVar.P1 && ((!yebVar.u1 || yebVar.S1 == null) && !(z8 = yebVar.A1) && !yebVar.B1)) {
                    if (z8) {
                        if (z4) {
                            str = "StoryKeepInfo";
                        } else if (z7) {
                            str = "StoryKeepChannelInfo";
                        }
                        int i29 = yebVar.G1;
                        G2 = ve6.G((i29 == Integer.MAX_VALUE ? 86400 : i29) / 3600, str, new Object[0]);
                    } else {
                        G2 = ve6.M0(z4 ? 2131744269 : z7 ? 2131744271 : 2131744270, null);
                    }
                    arrayList4.add(ieb.g(G2));
                    iebVar4.o = gl.M(f2) + iebVar4.o;
                }
                if (yebVar.t1 && yebVar.u1 && yebVar.S1 != null) {
                    String M012 = ve6.M0(2131744322, null);
                    BitmapDrawable bitmapDrawable = yebVar.R1;
                    ieb iebVar14 = new ieb(9, false);
                    iebVar14.e = M012;
                    iebVar14.d = bitmapDrawable;
                    iebVar14.q = (byte) 0;
                    arrayList4.add(iebVar14);
                    iebVar4.o = gl.M(50.0f) + iebVar4.o;
                    arrayList4.add(ieb.g(ve6.M0(2131744321, null)));
                    iebVar4.o = gl.M(72.0f) + iebVar4.o;
                }
                if (yebVar.B1) {
                    arrayList4.add(ieb.b(ve6.M0(2131748543, null), "", 5));
                    iebVar4.o = gl.M(50.0f) + iebVar4.o;
                    arrayList4.add(ieb.g(null));
                    iebVar4.o = gl.M(52.0f) + iebVar4.o;
                }
                if (yebVar.A1 && yebVar.r1) {
                    String M013 = ve6.M0(2131748552, null);
                    ieb iebVar15 = new ieb(8, false);
                    iebVar15.e = M013;
                    arrayList4.add(iebVar15);
                    iebVar4.o = gl.M(40.0f) + iebVar4.o;
                    ieb iebVar16 = new ieb(10, false);
                    iebVar16.q = (byte) 8;
                    arrayList4.add(iebVar16);
                    iebVar4.o = gl.M(75.0f) + iebVar4.o;
                    arrayList4.add(ieb.g(ve6.M0(2131748550, null)));
                    iebVar4.o = gl.M(50.0f) + iebVar4.o;
                }
            }
            z4 = true;
            z5 = false;
            ieb g2 = ieb.g(null);
            g2.c = !z4 ? (byte) 1 : (byte) 2;
            arrayList4.add(g2);
            iebVar4.o = gl.M(12.0f) + iebVar4.o;
            if (z4) {
            }
            if (z4) {
            }
            f2 = 80.0f;
            if (!yebVar.P1) {
            }
            z6 = yebVar.A1;
            String str3 = "StoryKeepGroupInfo";
            if (z6) {
            }
            arrayList4.add(ieb.g(null));
            iebVar4.o = gl.M(12.0f) + iebVar4.o;
            if (yebVar.t1) {
            }
            z7 = z5;
            if (!yebVar.P1) {
                if (z8) {
                }
                arrayList4.add(ieb.g(G2));
                iebVar4.o = gl.M(f2) + iebVar4.o;
            }
            if (yebVar.t1) {
                String M0122 = ve6.M0(2131744322, null);
                BitmapDrawable bitmapDrawable2 = yebVar.R1;
                ieb iebVar142 = new ieb(9, false);
                iebVar142.e = M0122;
                iebVar142.d = bitmapDrawable2;
                iebVar142.q = (byte) 0;
                arrayList4.add(iebVar142);
                iebVar4.o = gl.M(50.0f) + iebVar4.o;
                arrayList4.add(ieb.g(ve6.M0(2131744321, null)));
                iebVar4.o = gl.M(72.0f) + iebVar4.o;
            }
            if (yebVar.B1) {
            }
            if (yebVar.A1) {
                String M0132 = ve6.M0(2131748552, null);
                ieb iebVar152 = new ieb(8, false);
                iebVar152.e = M0132;
                arrayList4.add(iebVar152);
                iebVar4.o = gl.M(40.0f) + iebVar4.o;
                ieb iebVar162 = new ieb(10, false);
                iebVar162.q = (byte) 8;
                arrayList4.add(iebVar162);
                iebVar4.o = gl.M(75.0f) + iebVar4.o;
                arrayList4.add(ieb.g(ve6.M0(2131748550, null)));
                iebVar4.o = gl.M(50.0f) + iebVar4.o;
            }
        }
        z4 = true;
        z5 = false;
        if (z4) {
        }
        f2 = 80.0f;
        if (!yebVar.P1) {
        }
        z6 = yebVar.A1;
        String str32 = "StoryKeepGroupInfo";
        if (z6) {
        }
        arrayList4.add(ieb.g(null));
        iebVar4.o = gl.M(12.0f) + iebVar4.o;
        if (yebVar.t1) {
        }
        z7 = z5;
        if (!yebVar.P1) {
        }
        if (yebVar.t1) {
        }
        if (yebVar.B1) {
        }
        if (yebVar.A1) {
        }
        M = 0.0f;
        boolean isEmpty22 = TextUtils.isEmpty(this.J);
        if (this.a != 0) {
        }
        if (this.h.t) {
        }
        oebVar = this.n;
        if (oebVar != null) {
        }
        this.e.invalidate();
    }

    public final void i(boolean z) {
        n85 n85Var = this.E;
        if (n85Var == null) {
            return;
        }
        byte b = 0;
        if (yeb.H0(this.c, this.d).size() > 0) {
            n85Var.a(ve6.M0(2131743277, null), new leb(this, b));
            return;
        }
        if (z) {
            n85Var.setRightText(null);
            return;
        }
        ri riVar = n85Var.b;
        riVar.c(null, false, true);
        riVar.setOnClickListener(null);
        riVar.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(boolean z) {
        meb mebVar;
        ArrayList arrayList;
        Property property;
        Property property2;
        Property property3;
        HashSet H0 = yeb.H0(this.c, this.d);
        int i = this.a;
        yeb yebVar = this.a0;
        if (i == 3) {
            yebVar.p1 = H0.size();
        } else if (i == 4) {
            yebVar.l1 = H0.size();
        }
        fg7 s1 = fg7.s1(yebVar.a);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Object[] objArr = 0;
        int i2 = 0;
        while (true) {
            mebVar = this.y;
            ArrayList arrayList4 = mebVar.e;
            arrayList = mebVar.e;
            if (i2 >= arrayList4.size()) {
                break;
            }
            ag5 ag5Var = (ag5) arrayList.get(i2);
            if (!H0.contains(Long.valueOf(ag5Var.getUid()))) {
                arrayList2.add(ag5Var);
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
                        ag5 ag5Var2 = new ag5(getContext(), X1, null, true, yebVar.H0);
                        ag5Var2.setOnClickListener(this);
                        arrayList3.add(ag5Var2);
                    }
                } else if (((ag5) arrayList.get(i3)).getUid() != longValue) {
                    i3++;
                }
            }
        }
        if (arrayList2.isEmpty() && arrayList3.isEmpty()) {
            return;
        }
        v7a v7aVar = mebVar.d;
        ArrayList arrayList5 = v7aVar.e;
        ArrayList arrayList6 = v7aVar.d;
        ArrayList arrayList7 = v7aVar.f;
        veb vebVar = (veb) v7aVar.n;
        vebVar.I = true;
        ArrayList arrayList8 = vebVar.e;
        arrayList8.removeAll(arrayList2);
        arrayList8.addAll(arrayList3);
        ArrayList arrayList9 = v7aVar.h;
        arrayList9.clear();
        arrayList9.addAll(arrayList2);
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            ((ag5) arrayList2.get(i4)).setOnClickListener(null);
        }
        v7aVar.c();
        if (z) {
            v7aVar.c = false;
            AnimatorSet animatorSet = new AnimatorSet();
            v7aVar.b = animatorSet;
            animatorSet.addListener(new ueb(v7aVar, arrayList2, objArr == true ? 1 : 0));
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
                ag5 ag5Var3 = (ag5) arrayList2.get(i5);
                arrayList5.add(ag5Var3);
                arrayList7.add(ObjectAnimator.ofFloat(ag5Var3, (Property<ag5, Float>) property3, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ag5Var3, (Property<ag5, Float>) property2, 1.0f, 0.01f));
                arrayList7.add(ObjectAnimator.ofFloat(ag5Var3, (Property<ag5, Float>) property, 1.0f, 0.0f));
                i5++;
            }
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                ag5 ag5Var4 = (ag5) arrayList3.get(i6);
                arrayList6.add(ag5Var4);
                arrayList7.add(ObjectAnimator.ofFloat(ag5Var4, (Property<ag5, Float>) property3, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ag5Var4, (Property<ag5, Float>) property2, 0.01f, 1.0f));
                arrayList7.add(ObjectAnimator.ofFloat(ag5Var4, (Property<ag5, Float>) property, 0.0f, 1.0f));
            }
        } else {
            for (int i7 = 0; i7 < arrayList2.size(); i7++) {
                v7aVar.removeView((View) arrayList2.get(i7));
            }
            arrayList9.clear();
            v7aVar.b = null;
            v7aVar.c = false;
            vebVar.b.setAllowDrawCursor(true);
        }
        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
            v7aVar.addView((View) arrayList3.get(i8));
        }
        v7aVar.requestLayout();
    }

    public final void k() {
        float c = c();
        boolean z = this.N;
        boolean z2 = false;
        meb mebVar = this.y;
        if (z || this.V || getTranslationX() != 0.0f) {
            this.O = false;
            ValueAnimator valueAnimator = this.Q;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.Q = null;
            }
            mebVar.setTranslationY(c);
        } else if (!this.O || Math.abs(this.P - c) > 1.0f) {
            this.O = true;
            ValueAnimator valueAnimator2 = this.Q;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                this.Q = null;
            }
            float translationY = mebVar.getTranslationY();
            this.P = c;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(translationY, c);
            this.Q = ofFloat;
            ofFloat.addUpdateListener(new mia(this, (byte) 22));
            this.Q.addListener(new ya9((Object) this, (byte) 29));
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
            tb9 tb9Var = this.f;
            if (i >= tb9Var.getChildCount()) {
                z2 = true;
                break;
            }
            View childAt = tb9Var.getChildAt(i);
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
        int i = yeb.T1;
        nr7.f(this.a0.a).b(this, nr7.T);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        meb mebVar = this.y;
        if (!mebVar.e.contains(view)) {
            return;
        }
        ag5 ag5Var = (ag5) view;
        if (!ag5Var.E) {
            ag5 ag5Var2 = mebVar.f;
            if (ag5Var2 != null) {
                ag5Var2.a();
                mebVar.f = null;
            }
            mebVar.f = ag5Var;
            ag5Var.b();
            return;
        }
        mebVar.f = null;
        v7a v7aVar = mebVar.d;
        veb vebVar = (veb) v7aVar.n;
        vebVar.I = true;
        vebVar.e.remove(ag5Var);
        ag5Var.setOnClickListener(null);
        v7aVar.c();
        v7aVar.c = false;
        AnimatorSet animatorSet = new AnimatorSet();
        v7aVar.b = animatorSet;
        animatorSet.addListener(new ji8((Object) v7aVar, (Object) ag5Var, (byte) 18));
        ArrayList arrayList = v7aVar.h;
        arrayList.clear();
        arrayList.add(ag5Var);
        ArrayList arrayList2 = v7aVar.d;
        arrayList2.clear();
        v7aVar.e.clear();
        arrayList2.add(ag5Var);
        ArrayList arrayList3 = v7aVar.f;
        arrayList3.clear();
        arrayList3.add(ObjectAnimator.ofFloat(ag5Var, (Property<ag5, Float>) View.SCALE_X, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(ag5Var, (Property<ag5, Float>) View.SCALE_Y, 1.0f, 0.01f));
        arrayList3.add(ObjectAnimator.ofFloat(ag5Var, (Property<ag5, Float>) View.ALPHA, 1.0f, 0.0f));
        v7aVar.requestLayout();
        long uid = ag5Var.getUid();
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
        int i = yeb.T1;
        nr7.f(this.a0.a).n(this, nr7.T);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = yeb.T1;
        yeb yebVar = this.a0;
        int i4 = yebVar.e;
        if (i4 > 0) {
            this.U = i4;
        }
        super.onMeasure(i, i2);
        byte b = 0;
        this.e.setPadding(0, gl.m + (this.a == 0 ? 0 : gl.M(56.0f)), 0, 0);
        boolean z = this.W;
        boolean z2 = yebVar.d;
        reb rebVar = this.r;
        tb9 tb9Var = this.f;
        if (z != z2) {
            float c = c();
            if (yebVar.d && c + Math.min(gl.M(150.0f), this.y.L) > tb9Var.getPaddingTop()) {
                d86 d86Var = new d86(getContext(), 2, 0.7f);
                d86Var.a = 1;
                d86Var.p = -gl.M(56.0f);
                this.h.v0(d86Var);
            }
            int i5 = this.a;
            boolean z3 = yebVar.d;
            View view = this.s;
            if (i5 == 0) {
                rebVar.setTranslationY(z3 ? this.U : 0.0f);
                view.setTranslationY(yebVar.d ? this.U : 0.0f);
            } else {
                int i6 = this.U;
                if (!z3) {
                    i6 = -i6;
                }
                float f = i6;
                ValueAnimator valueAnimator = rebVar.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    rebVar.d = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                rebVar.d = ofFloat;
                ofFloat.addUpdateListener(new peb(rebVar, (byte) 1));
                rebVar.d.addListener(new qeb(rebVar, b));
                rebVar.d.setDuration(250L);
                ValueAnimator valueAnimator2 = rebVar.d;
                q53 q53Var = gb.w;
                valueAnimator2.setInterpolator(q53Var);
                rebVar.d.start();
                view.setTranslationY(yebVar.d ? this.U : -r5);
                this.V = true;
                view.animate().translationY(0.0f).setDuration(250L).setInterpolator(q53Var).withEndAction(new jeb(this, b)).start();
            }
            this.W = yebVar.d;
        }
        tb9Var.setPadding(0, 0, 0, rebVar.getMeasuredHeight());
    }
}
