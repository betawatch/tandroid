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
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public abstract class hs0 extends FrameLayout implements ptb, as7 {
    public static LongSparseArray F;
    public static LongSparseArray G;
    public int E;
    public final e a;
    public final int b;
    public final stb c;
    public final long d;
    public final kbb e;
    public final ArrayList f;
    public final ArrayList h;
    public final rr0 n;
    public final voc r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public hs0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = ol.q.y;
        this.E = Utilities.j(mka.p1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        stb resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(xtb.v(xtb.v0(xtb.d6, resourceProvider), xtb.p1(0.04f, xtb.v0(xtb.G6, resourceProvider))));
        LongSparseArray longSparseArray = G;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            G = longSparseArray;
        }
        long j2 = currentAccount;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j2);
        if (longSparseArray2 == null) {
            LongSparseArray longSparseArray3 = G;
            LongSparseArray longSparseArray4 = new LongSparseArray();
            longSparseArray3.put(j2, longSparseArray4);
            longSparseArray2 = longSparseArray4;
        }
        kbb kbbVar = (kbb) longSparseArray2.get(j);
        if (kbbVar == null) {
            kbb kbbVar2 = new kbb(currentAccount, j, "", null);
            longSparseArray2.put(j, kbbVar2);
            kbbVar = kbbVar2;
        }
        this.e = kbbVar;
        qla qlaVar = (qla) this;
        rr0 rr0Var = new rr0(qlaVar, context);
        this.n = rr0Var;
        rr0Var.setAllowDisallowInterceptTouch(true);
        rr0Var.setAdapter(new yn0((byte) 1, context, qlaVar));
        addView(rr0Var, tye.e(-1, -1, es7.D1));
        voc k = rr0Var.k(9, true);
        this.r = k;
        k.r = 12;
        k.setPreTabClick(new ah0(qlaVar, (byte) 10));
        addView(k, tye.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        w22 w22Var = new w22(eVar.getParentActivity(), eVar, false, false, false, this.c);
        w22Var.X0(1, false);
        w22Var.c2 = true;
        w22Var.b2 = false;
        w22Var.v2.setText(pf6.M0(2131752078, null));
        w22Var.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        w22Var.d3 = new o17((Object) this, (Object) w22Var, (Object) str, (byte) 10);
        w22Var.v0();
        w22Var.show();
    }

    public final void b(String str) {
        kbb kbbVar;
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
                kbbVar = null;
                break;
            }
            kbbVar = (kbb) arrayList.get(i);
            if (kbbVar != null && TextUtils.equals(kbbVar.E, str)) {
                break;
            } else {
                i++;
            }
        }
        if (kbbVar != null) {
            ArrayList arrayList2 = kbbVar.i;
            TL_bots.deletePreviewMedia deletepreviewmedia = new TL_bots.deletePreviewMedia();
            int i2 = this.b;
            deletepreviewmedia.bot = zg7.s1(i2).o1(this.d);
            deletepreviewmedia.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((t87) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    deletepreviewmedia.media.add(zg7.m5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(deletepreviewmedia, null);
        }
        i(true);
        this.r.e(-1, 0);
    }

    public abstract boolean c(t87 t87Var);

    public final boolean d() {
        kbb kbbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ds0) || (kbbVar = ((ds0) currentView).a) == null) {
            return true;
        }
        ArrayList arrayList = kbbVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (!c((t87) arrayList.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.A5;
        rr0 rr0Var = this.n;
        int i4 = 0;
        if (i != i3) {
            if (i == es7.y5) {
                i(true);
                View[] viewPages = rr0Var.getViewPages();
                int length = viewPages.length;
                while (i4 < length) {
                    View view = viewPages[i4];
                    if (view instanceof ds0) {
                        ((ds0) view).w.f();
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        Object obj = objArr[0];
        kbb kbbVar = this.e;
        if (obj == kbbVar) {
            i(true);
            View[] viewPages2 = rr0Var.getViewPages();
            int length2 = viewPages2.length;
            while (i4 < length2) {
                View view2 = viewPages2[i4];
                if (view2 instanceof ds0) {
                    ds0 ds0Var = (ds0) view2;
                    if (ds0Var.a == kbbVar) {
                        ds0Var.w.f();
                    }
                }
                i4++;
            }
            return;
        }
        if (this.f.indexOf(obj) >= 0) {
            for (View view3 : rr0Var.getViewPages()) {
                if (view3 instanceof ds0) {
                    ds0 ds0Var2 = (ds0) view3;
                    if (ds0Var2.a == objArr[0]) {
                        ds0Var2.w.f();
                    }
                }
            }
        }
    }

    public abstract boolean e(t87 t87Var);

    public final void f() {
        kbb kbbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ds0) || (kbbVar = ((ds0) currentView).a) == null) {
            return;
        }
        ArrayList arrayList = kbbVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (!c((t87) arrayList.get(i))) {
                e((t87) arrayList.get(i));
            }
        }
    }

    public abstract boolean g(t87 t87Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ds0) {
            kbb kbbVar = ((ds0) currentView).a;
            if (kbbVar != null) {
                ArrayList arrayList = kbbVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    t87 t87Var = (t87) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = t87Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (t87.J4(messageMedia.document)) {
                            i2++;
                        } else if (t87Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return pf6.M0(2131752990, null);
            }
            if (i > 0) {
                sb.append(pf6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(pf6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        kbb kbbVar;
        rr0 rr0Var = this.n;
        View[] viewPages = rr0Var.getViewPages();
        if (Math.abs(rr0Var.getCurrentPosition() - rr0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if (!(view instanceof ds0) || (kbbVar = ((ds0) view).a) == null) {
            return null;
        }
        return kbbVar.E;
    }

    public kbb getCurrentList() {
        kbb kbbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ds0) || (kbbVar = ((ds0) currentView).a) == null) {
            return null;
        }
        return kbbVar;
    }

    public mc9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ds0) {
            return ((ds0) currentView).f;
        }
        return null;
    }

    public int getItemsCount() {
        kbb kbbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ds0) || (kbbVar = ((ds0) currentView).a) == null) {
            return 0;
        }
        return kbbVar.i.size();
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        kbb kbbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ds0) || (kbbVar = ((ds0) currentView).a) == null) {
            return;
        }
        ArrayList arrayList = kbbVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (c((t87) arrayList.get(i))) {
                g((t87) arrayList.get(i));
            }
        }
    }

    public final void i(boolean z) {
        kbb kbbVar;
        wdb wdbVar;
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
        xbb O1 = zg7.s1(this.b).O1();
        long j = this.d;
        ArrayList E = O1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                wbb wbbVar = (wbb) obj2;
                if (wbbVar != null && (wdbVar = wbbVar.c) != null && wdbVar.J0 == j && !TextUtils.isEmpty(wdbVar.K0) && !arrayList.contains(wdbVar.K0)) {
                    arrayList.add(wdbVar.K0);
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
                    kbbVar = null;
                    break;
                } else {
                    if (TextUtils.equals(((kbb) arrayList4.get(i4)).E, str2)) {
                        kbbVar = (kbb) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                }
            }
            if (kbbVar == null) {
                kbb kbbVar2 = new kbb(this.b, this.d, str2, null);
                kbbVar2.H(null);
                kbbVar = kbbVar2;
            }
            arrayList3.add(kbbVar);
        }
        rr0 rr0Var = this.n;
        rr0Var.l(true);
        SpannableString spannableString = new SpannableString("+ ".concat(pf6.M0(2131746425, null)));
        mo2 mo2Var = new mo2(R.drawable.msg_filled_plus, 0);
        mo2Var.I = 0.9f;
        mo2Var.J = 0.9f;
        mo2Var.H = 0.85f;
        spannableString.setSpan(mo2Var, 0, 1, 33);
        voc vocVar = this.r;
        vocVar.a(-1, spannableString);
        vocVar.y.f();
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
                vocVar.setTranslationY(ol.M(z2 ? 0.0f : -42.0f));
                rr0Var.setTranslationY(ol.M(z2 ? 42.0f : 0.0f));
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z2 ? 1.0f : 0.0f);
            this.y = ofFloat;
            ofFloat.addUpdateListener(new g0(this, (byte) 18));
            this.y.addListener(new y7((byte) 6, (Object) this, z2));
            this.y.setDuration(320L);
            this.y.setInterpolator(j63.h);
            this.y.start();
        }
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ds0) {
            ds0 ds0Var = (ds0) currentView;
            vr0 vr0Var = ds0Var.f;
            for (int i = 0; i < vr0Var.getChildCount(); i++) {
                View childAt = vr0Var.getChildAt(i);
                if (childAt instanceof yoa) {
                    yoa yoaVar = (yoa) childAt;
                    yoaVar.i(ds0Var.a0.c(yoaVar.getMessageObject()), true);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LongSparseArray longSparseArray = F;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            F = longSparseArray;
        }
        int i = this.b;
        long j = i;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j);
        if (longSparseArray2 == null) {
            LongSparseArray longSparseArray3 = F;
            LongSparseArray longSparseArray4 = new LongSparseArray();
            longSparseArray3.put(j, longSparseArray4);
            longSparseArray2 = longSparseArray4;
        }
        longSparseArray2.put(this.d, this);
        es7.f(i).b(this, es7.A5);
        es7.f(i).b(this, es7.y5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LongSparseArray longSparseArray = F;
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray();
            F = longSparseArray;
        }
        int i = this.b;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(i);
        if (longSparseArray2 != null) {
            longSparseArray2.remove(this.d);
        }
        es7.f(i).n(this, es7.A5);
        es7.f(i).n(this, es7.y5);
    }

    public void setVisibleHeight(int i) {
        this.w = i;
        View[] viewPages = this.n.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view instanceof ds0) {
                    ((ds0) view).setVisibleHeight(i);
                }
            }
        }
    }

    @Override // ptb
    public final void updateColors() {
        stb stbVar = this.c;
        try {
            setBackgroundColor(xtb.v(xtb.v0(xtb.d6, stbVar), xtb.p1(0.04f, xtb.v0(xtb.G6, stbVar))));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
