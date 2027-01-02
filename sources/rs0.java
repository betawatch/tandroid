// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class rs0 extends FrameLayout implements xue, fq7 {
    public static LongSparseArray I;
    public static LongSparseArray J;
    public static final int[] K = {2, 3, 4, 5, 6};
    public int H;
    public final e a;
    public final int b;
    public final ave c;
    public final long d;
    public final a3b e;
    public final ArrayList f;
    public final ArrayList h;
    public final es0 n;
    public final rrf r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public rs0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = pm.q.y;
        this.H = Utilities.j(yda.q1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        ave resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(eve.s(eve.u0(eve.X5, resourceProvider), eve.q1(0.04f, eve.u0(eve.A6, resourceProvider))));
        LongSparseArray longSparseArray = J;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            J = longSparseArray;
        }
        long j2 = currentAccount;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j2);
        if (longSparseArray2 == null) {
            LongSparseArray longSparseArray3 = J;
            LongSparseArray longSparseArray4 = new LongSparseArray();
            longSparseArray3.put(j2, longSparseArray4);
            longSparseArray2 = longSparseArray4;
        }
        a3b a3bVar = (a3b) longSparseArray2.get(j);
        if (a3bVar == null) {
            a3b a3bVar2 = new a3b(currentAccount, j, "", null);
            longSparseArray2.put(j, a3bVar2);
            a3bVar = a3bVar2;
        }
        this.e = a3bVar;
        bfa bfaVar = (bfa) this;
        es0 es0Var = new es0(bfaVar, context);
        this.n = es0Var;
        es0Var.setAllowDisallowInterceptTouch(true);
        es0Var.setAdapter(new qo0((byte) 1, context, bfaVar));
        addView(es0Var, f2i.e(-1, -1, jq7.D1));
        rrf m = es0Var.m(9, true);
        this.r = m;
        m.r = 12;
        m.setPreTabClick(new tf0(bfaVar, (byte) 12));
        addView(m, f2i.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        f12 f12Var = new f12(eVar.getParentActivity(), eVar, false, false, false, this.c);
        f12Var.X0(1, false);
        f12Var.f2 = true;
        f12Var.e2 = false;
        f12Var.y2.setText(md6.M0(2131752044, null));
        f12Var.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        f12Var.g3 = new yy6((Object) this, (Object) f12Var, (Object) str, (byte) 12);
        f12Var.v0();
        f12Var.show();
    }

    public final void b(String str) {
        a3b a3bVar;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.e.G.remove(str);
        this.h.remove(str);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i >= arrayList.size()) {
                a3bVar = null;
                break;
            }
            a3bVar = (a3b) arrayList.get(i);
            if (a3bVar != null && TextUtils.equals(a3bVar.E, str)) {
                break;
            } else {
                i++;
            }
        }
        if (a3bVar != null) {
            ArrayList arrayList2 = a3bVar.i;
            k1e k1eVar = new k1e();
            int i2 = this.b;
            k1eVar.bot = rd7.w1(i2).s1(this.d);
            k1eVar.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                n57 n57Var = (n57) arrayList2.get(i3);
                i0d i0dVar = n57Var.l;
                if (i0dVar != null && kdi.a(i0dVar) != null) {
                    k1eVar.media.add(rd7.s5(kdi.a(n57Var.l)));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(k1eVar, null);
        }
        i(true);
        this.r.f(-1, 0);
    }

    public abstract boolean c(n57 n57Var);

    public final boolean d() {
        a3b a3bVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ns0) || (a3bVar = ((ns0) currentView).a) == null) {
            return true;
        }
        ArrayList arrayList = a3bVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (!c((n57) arrayList.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = jq7.G5;
        es0 es0Var = this.n;
        int i4 = 0;
        if (i != i3) {
            if (i == jq7.E5) {
                i(true);
                View[] viewPages = es0Var.getViewPages();
                int length = viewPages.length;
                while (i4 < length) {
                    View view = viewPages[i4];
                    if (view instanceof ns0) {
                        ((ns0) view).n.f();
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        Object obj = objArr[0];
        a3b a3bVar = this.e;
        if (obj == a3bVar) {
            i(true);
            View[] viewPages2 = es0Var.getViewPages();
            int length2 = viewPages2.length;
            while (i4 < length2) {
                View view2 = viewPages2[i4];
                if (view2 instanceof ns0) {
                    ns0 ns0Var = (ns0) view2;
                    if (ns0Var.a == a3bVar) {
                        ns0Var.n.f();
                    }
                }
                i4++;
            }
            return;
        }
        if (this.f.indexOf(obj) >= 0) {
            for (View view3 : es0Var.getViewPages()) {
                if (view3 instanceof ns0) {
                    ns0 ns0Var2 = (ns0) view3;
                    if (ns0Var2.a == objArr[0]) {
                        ns0Var2.n.f();
                    }
                }
            }
        }
    }

    public abstract boolean e(n57 n57Var);

    public final void f() {
        a3b a3bVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ns0) || (a3bVar = ((ns0) currentView).a) == null) {
            return;
        }
        ArrayList arrayList = a3bVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (!c((n57) arrayList.get(i))) {
                e((n57) arrayList.get(i));
            }
        }
    }

    public abstract boolean g(n57 n57Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ns0) {
            a3b a3bVar = ((ns0) currentView).a;
            if (a3bVar != null) {
                ArrayList arrayList = a3bVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    i0d i0dVar = ((n57) arrayList.get(i3)).l;
                    if (i0dVar != null && kdi.a(i0dVar) != null) {
                        if (n57.Y4(kdi.a(i0dVar).document)) {
                            i2++;
                        } else if (kdi.a(i0dVar).photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return md6.M0(2131752960, null);
            }
            if (i > 0) {
                sb.append(md6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(md6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        a3b a3bVar;
        es0 es0Var = this.n;
        View[] viewPages = es0Var.getViewPages();
        if (Math.abs(es0Var.getCurrentPosition() - es0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if (!(view instanceof ns0) || (a3bVar = ((ns0) view).a) == null) {
            return null;
        }
        return a3bVar.E;
    }

    public a3b getCurrentList() {
        a3b a3bVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ns0) || (a3bVar = ((ns0) currentView).a) == null) {
            return null;
        }
        return a3bVar;
    }

    public a89 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ns0) {
            return ((ns0) currentView).c;
        }
        return null;
    }

    public int getItemsCount() {
        a3b a3bVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ns0) || (a3bVar = ((ns0) currentView).a) == null) {
            return 0;
        }
        return a3bVar.i.size();
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        a3b a3bVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ns0) || (a3bVar = ((ns0) currentView).a) == null) {
            return;
        }
        ArrayList arrayList = a3bVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (c((n57) arrayList.get(i))) {
                g((n57) arrayList.get(i));
            }
        }
    }

    public final void i(boolean z) {
        a3b a3bVar;
        s5b s5bVar;
        ArrayList arrayList = new ArrayList(this.e.G);
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            String str = (String) obj;
            if (!arrayList.contains(str)) {
                arrayList.add(str);
            }
        }
        o3b S1 = rd7.w1(this.b).S1();
        long j = this.d;
        ArrayList E = S1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                n3b n3bVar = (n3b) obj2;
                if (n3bVar != null && (s5bVar = n3bVar.c) != null && s5bVar.J0 == j && !TextUtils.isEmpty(s5bVar.K0) && !arrayList.contains(s5bVar.K0)) {
                    arrayList.add(s5bVar.K0);
                }
            }
        }
        ArrayList arrayList3 = this.f;
        ArrayList arrayList4 = new ArrayList(arrayList3);
        arrayList3.clear();
        int size3 = arrayList.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList.get(i3);
            i3++;
            String str2 = (String) obj3;
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList4.size()) {
                    a3bVar = null;
                    break;
                } else {
                    if (TextUtils.equals(((a3b) arrayList4.get(i4)).E, str2)) {
                        a3bVar = (a3b) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                }
            }
            if (a3bVar == null) {
                a3b a3bVar2 = new a3b(this.b, this.d, str2, null);
                a3bVar2.H(null);
                a3bVar = a3bVar2;
            }
            arrayList3.add(a3bVar);
        }
        es0 es0Var = this.n;
        es0Var.n(true);
        SpannableString spannableString = new SpannableString("+ ".concat(md6.M0(2131746242, null)));
        jm2 jm2Var = new jm2(R.drawable.msg_filled_plus, 0);
        jm2Var.L = 0.9f;
        jm2Var.M = 0.9f;
        jm2Var.K = 0.85f;
        spannableString.setSpan(jm2Var, 0, 1, 33);
        rrf rrfVar = this.r;
        rrfVar.a(-1, spannableString);
        rrfVar.b();
        boolean z2 = arrayList3.size() + 1 > 1;
        Boolean bool = this.s;
        if (bool == null || bool.booleanValue() != z2) {
            ValueAnimator valueAnimator = this.y;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.s = Boolean.valueOf(z2);
            if (!z) {
                this.x = z2 ? 1.0f : 0.0f;
                rrfVar.setTranslationY(pm.M(z2 ? 0.0f : -42.0f));
                es0Var.setTranslationY(pm.M(z2 ? 42.0f : 0.0f));
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z2 ? 1.0f : 0.0f);
            this.y = ofFloat;
            ofFloat.addUpdateListener(new f0(this, (byte) 19));
            this.y.addListener(new a8((Object) this, z2, (byte) 6));
            this.y.setDuration(320L);
            this.y.setInterpolator(q33.h);
            this.y.start();
        }
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ns0) {
            ns0 ns0Var = (ns0) currentView;
            hs0 hs0Var = ns0Var.c;
            for (int i = 0; i < hs0Var.getChildCount(); i++) {
                View childAt = hs0Var.getChildAt(i);
                if (childAt instanceof bha) {
                    bha bhaVar = (bha) childAt;
                    bhaVar.j(ns0Var.J.c(bhaVar.getMessageObject()), true);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LongSparseArray longSparseArray = I;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            I = longSparseArray;
        }
        int i = this.b;
        long j = i;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j);
        if (longSparseArray2 == null) {
            LongSparseArray longSparseArray3 = I;
            LongSparseArray longSparseArray4 = new LongSparseArray();
            longSparseArray3.put(j, longSparseArray4);
            longSparseArray2 = longSparseArray4;
        }
        longSparseArray2.put(this.d, this);
        jq7.f(i).b(this, jq7.G5);
        jq7.f(i).b(this, jq7.E5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LongSparseArray longSparseArray = I;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            I = longSparseArray;
        }
        int i = this.b;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(i);
        if (longSparseArray2 != null) {
            longSparseArray2.remove(this.d);
        }
        jq7.f(i).n(this, jq7.G5);
        jq7.f(i).n(this, jq7.E5);
    }

    public void setVisibleHeight(int i) {
        this.w = i;
        View[] viewPages = this.n.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view instanceof ns0) {
                    ((ns0) view).setVisibleHeight(i);
                }
            }
        }
    }

    @Override // xue
    public final void updateColors() {
        ave aveVar = this.c;
        try {
            setBackgroundColor(eve.s(eve.u0(eve.X5, aveVar), eve.q1(0.04f, eve.u0(eve.A6, aveVar))));
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
