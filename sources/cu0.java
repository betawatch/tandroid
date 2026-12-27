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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class cu0 extends FrameLayout implements ypd, m28 {
    public static LongSparseArray I;
    public static LongSparseArray J;
    public static final int[] K = {2, 3, 4, 5, 6};
    public int H;
    public final e a;
    public final int b;
    public final bqd c;
    public final long d;
    public final aob e;
    public final ArrayList f;
    public final ArrayList h;
    public final ot0 n;
    public final pne r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public cu0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = an.q.y;
        this.H = Utilities.j(pwa.q1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        bqd resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(fqd.s(fqd.u0(fqd.X5, resourceProvider), fqd.q1(0.04f, fqd.u0(fqd.A6, resourceProvider))));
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
        aob aobVar = (aob) longSparseArray2.get(j);
        if (aobVar == null) {
            aob aobVar2 = new aob(currentAccount, j, "", null);
            longSparseArray2.put(j, aobVar2);
            aobVar = aobVar2;
        }
        this.e = aobVar;
        uxa uxaVar = (uxa) this;
        ot0 ot0Var = new ot0(uxaVar, context);
        this.n = ot0Var;
        ot0Var.setAllowDisallowInterceptTouch(true);
        ot0Var.setAdapter(new wp0((byte) 1, context, uxaVar));
        addView(ot0Var, hyg.e(-1, -1, q28.D1));
        pne k = ot0Var.k(9, true);
        this.r = k;
        k.r = 12;
        k.setPreTabClick(new tg0(uxaVar, (byte) 12));
        addView(k, hyg.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        s42 s42Var = new s42(eVar.getParentActivity(), eVar, false, false, false, this.c);
        s42Var.X0(1, false);
        s42Var.f2 = true;
        s42Var.e2 = false;
        s42Var.y2.setText(oo6.M0(2131752044, null));
        s42Var.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        s42Var.g3 = new fa7((Object) this, (Object) s42Var, (Object) str, (byte) 10);
        s42Var.v0();
        s42Var.show();
    }

    public final void b(String str) {
        aob aobVar;
        TLRPC.MessageMedia messageMedia;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.e.G.remove(str);
        this.h.remove(str);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i >= arrayList.size()) {
                aobVar = null;
                break;
            }
            aobVar = (aob) arrayList.get(i);
            if (aobVar != null && TextUtils.equals(aobVar.E, str)) {
                break;
            } else {
                i++;
            }
        }
        if (aobVar != null) {
            ArrayList arrayList2 = aobVar.i;
            xvc xvcVar = new xvc();
            int i2 = this.b;
            xvcVar.bot = wp7.w1(i2).s1(this.d);
            xvcVar.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((hh7) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    xvcVar.media.add(wp7.u5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(xvcVar, null);
        }
        i(true);
        this.r.f(-1, 0);
    }

    public abstract boolean c(hh7 hh7Var);

    public final boolean d() {
        aob aobVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof yt0) || (aobVar = ((yt0) currentView).a) == null) {
            return true;
        }
        ArrayList arrayList = aobVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (!c((hh7) arrayList.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = q28.G5;
        ot0 ot0Var = this.n;
        int i4 = 0;
        if (i != i3) {
            if (i == q28.E5) {
                i(true);
                View[] viewPages = ot0Var.getViewPages();
                int length = viewPages.length;
                while (i4 < length) {
                    View view = viewPages[i4];
                    if (view instanceof yt0) {
                        ((yt0) view).n.f();
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        Object obj = objArr[0];
        aob aobVar = this.e;
        if (obj == aobVar) {
            i(true);
            View[] viewPages2 = ot0Var.getViewPages();
            int length2 = viewPages2.length;
            while (i4 < length2) {
                View view2 = viewPages2[i4];
                if (view2 instanceof yt0) {
                    yt0 yt0Var = (yt0) view2;
                    if (yt0Var.a == aobVar) {
                        yt0Var.n.f();
                    }
                }
                i4++;
            }
            return;
        }
        if (this.f.indexOf(obj) >= 0) {
            for (View view3 : ot0Var.getViewPages()) {
                if (view3 instanceof yt0) {
                    yt0 yt0Var2 = (yt0) view3;
                    if (yt0Var2.a == objArr[0]) {
                        yt0Var2.n.f();
                    }
                }
            }
        }
    }

    public abstract boolean e(hh7 hh7Var);

    public final void f() {
        aob aobVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof yt0) || (aobVar = ((yt0) currentView).a) == null) {
            return;
        }
        ArrayList arrayList = aobVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (!c((hh7) arrayList.get(i))) {
                e((hh7) arrayList.get(i));
            }
        }
    }

    public abstract boolean g(hh7 hh7Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof yt0) {
            aob aobVar = ((yt0) currentView).a;
            if (aobVar != null) {
                ArrayList arrayList = aobVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    hh7 hh7Var = (hh7) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = hh7Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (hh7.W4(messageMedia.document)) {
                            i2++;
                        } else if (hh7Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return oo6.M0(2131752960, null);
            }
            if (i > 0) {
                sb.append(oo6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(oo6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        aob aobVar;
        ot0 ot0Var = this.n;
        View[] viewPages = ot0Var.getViewPages();
        if (Math.abs(ot0Var.getCurrentPosition() - ot0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if (!(view instanceof yt0) || (aobVar = ((yt0) view).a) == null) {
            return null;
        }
        return aobVar.E;
    }

    public aob getCurrentList() {
        aob aobVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof yt0) || (aobVar = ((yt0) currentView).a) == null) {
            return null;
        }
        return aobVar;
    }

    public pn9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof yt0) {
            return ((yt0) currentView).c;
        }
        return null;
    }

    public int getItemsCount() {
        aob aobVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof yt0) || (aobVar = ((yt0) currentView).a) == null) {
            return 0;
        }
        return aobVar.i.size();
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        aob aobVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof yt0) || (aobVar = ((yt0) currentView).a) == null) {
            return;
        }
        ArrayList arrayList = aobVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (c((hh7) arrayList.get(i))) {
                g((hh7) arrayList.get(i));
            }
        }
    }

    public final void i(boolean z) {
        aob aobVar;
        vqb vqbVar;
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
        nob S1 = wp7.w1(this.b).S1();
        long j = this.d;
        ArrayList E = S1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                mob mobVar = (mob) obj2;
                if (mobVar != null && (vqbVar = mobVar.c) != null && vqbVar.J0 == j && !TextUtils.isEmpty(vqbVar.K0) && !arrayList.contains(vqbVar.K0)) {
                    arrayList.add(vqbVar.K0);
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
                    aobVar = null;
                    break;
                } else {
                    if (TextUtils.equals(((aob) arrayList4.get(i4)).E, str2)) {
                        aobVar = (aob) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                }
            }
            if (aobVar == null) {
                aob aobVar2 = new aob(this.b, this.d, str2, null);
                aobVar2.H(null);
                aobVar = aobVar2;
            }
            arrayList3.add(aobVar);
        }
        ot0 ot0Var = this.n;
        ot0Var.m(true);
        SpannableString spannableString = new SpannableString("+ ".concat(oo6.M0(2131746275, null)));
        gr2 gr2Var = new gr2(R.drawable.msg_filled_plus, 0);
        gr2Var.L = 0.9f;
        gr2Var.M = 0.9f;
        gr2Var.K = 0.85f;
        spannableString.setSpan(gr2Var, 0, 1, 33);
        pne pneVar = this.r;
        pneVar.a(-1, spannableString);
        pneVar.b();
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
                pneVar.setTranslationY(an.M(z2 ? 0.0f : -42.0f));
                ot0Var.setTranslationY(an.M(z2 ? 42.0f : 0.0f));
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z2 ? 1.0f : 0.0f);
            this.y = ofFloat;
            ofFloat.addUpdateListener(new f0(this, (byte) 19));
            this.y.addListener(new a8((byte) 6, (Object) this, z2));
            this.y.setDuration(320L);
            this.y.setInterpolator(c93.h);
            this.y.start();
        }
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof yt0) {
            yt0 yt0Var = (yt0) currentView;
            st0 st0Var = yt0Var.c;
            for (int i = 0; i < st0Var.getChildCount(); i++) {
                View childAt = st0Var.getChildAt(i);
                if (childAt instanceof w0b) {
                    w0b w0bVar = (w0b) childAt;
                    w0bVar.j(yt0Var.J.c(w0bVar.getMessageObject()), true);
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
        q28.f(i).b(this, q28.G5);
        q28.f(i).b(this, q28.E5);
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
        q28.f(i).n(this, q28.G5);
        q28.f(i).n(this, q28.E5);
    }

    public void setVisibleHeight(int i) {
        this.w = i;
        View[] viewPages = this.n.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view instanceof yt0) {
                    ((yt0) view).setVisibleHeight(i);
                }
            }
        }
    }

    @Override // ypd
    public final void updateColors() {
        bqd bqdVar = this.c;
        try {
            setBackgroundColor(fqd.s(fqd.u0(fqd.X5, bqdVar), fqd.q1(0.04f, fqd.u0(fqd.A6, bqdVar))));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
