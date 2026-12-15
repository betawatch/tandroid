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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class ts0 extends FrameLayout implements xxb, ov7 {
    public static LongSparseArray F;
    public static LongSparseArray G;
    public int E;
    public final e a;
    public final int b;
    public final ayb c;
    public final long d;
    public final pfb e;
    public final ArrayList f;
    public final ArrayList h;
    public final ds0 n;
    public final etc r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public ts0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = bm.q.y;
        this.E = Utilities.j(hoa.q1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        ayb resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(eyb.s(eyb.u0(eyb.X5, resourceProvider), eyb.p1(0.04f, eyb.u0(eyb.A6, resourceProvider))));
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
        pfb pfbVar = (pfb) longSparseArray2.get(j);
        if (pfbVar == null) {
            pfb pfbVar2 = new pfb(currentAccount, j, "", null);
            longSparseArray2.put(j, pfbVar2);
            pfbVar = pfbVar2;
        }
        this.e = pfbVar;
        lpa lpaVar = (lpa) this;
        ds0 ds0Var = new ds0(lpaVar, context);
        this.n = ds0Var;
        ds0Var.setAllowDisallowInterceptTouch(true);
        ds0Var.setAdapter(new ko0((byte) 1, context, lpaVar));
        addView(ds0Var, j3f.e(-1, -1, sv7.D1));
        etc l = ds0Var.l(9, true);
        this.r = l;
        l.r = 12;
        l.setPreTabClick(new mh0(lpaVar, (byte) 10));
        addView(l, j3f.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        b32 b32Var = new b32(eVar.getParentActivity(), eVar, false, false, false, this.c);
        b32Var.X0(1, false);
        b32Var.c2 = true;
        b32Var.b2 = false;
        b32Var.v2.setText(ii6.M0(2131752080, null));
        b32Var.p1.getClass();
        ChatAttachAlertPhotoLayout.E0();
        b32Var.d3 = new w37((Object) this, (Object) b32Var, (Object) str, (byte) 10);
        b32Var.v0();
        b32Var.show();
    }

    public final void b(String str) {
        pfb pfbVar;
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
                pfbVar = null;
                break;
            }
            pfbVar = (pfb) arrayList.get(i);
            if (pfbVar != null && TextUtils.equals(pfbVar.E, str)) {
                break;
            } else {
                i++;
            }
        }
        if (pfbVar != null) {
            ArrayList arrayList2 = pfbVar.i;
            TL_bots.deletePreviewMedia deletepreviewmedia = new TL_bots.deletePreviewMedia();
            int i2 = this.b;
            deletepreviewmedia.bot = mj7.s1(i2).o1(this.d);
            deletepreviewmedia.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((bb7) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    deletepreviewmedia.media.add(mj7.o5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(deletepreviewmedia, null);
        }
        i(true);
        this.r.f(-1, 0);
    }

    public abstract boolean c(bb7 bb7Var);

    public final boolean d() {
        pfb pfbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ps0) || (pfbVar = ((ps0) currentView).a) == null) {
            return true;
        }
        ArrayList arrayList = pfbVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (!c((bb7) arrayList.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = sv7.C5;
        ds0 ds0Var = this.n;
        int i4 = 0;
        if (i != i3) {
            if (i == sv7.A5) {
                i(true);
                View[] viewPages = ds0Var.getViewPages();
                int length = viewPages.length;
                while (i4 < length) {
                    View view = viewPages[i4];
                    if (view instanceof ps0) {
                        ((ps0) view).w.f();
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        Object obj = objArr[0];
        pfb pfbVar = this.e;
        if (obj == pfbVar) {
            i(true);
            View[] viewPages2 = ds0Var.getViewPages();
            int length2 = viewPages2.length;
            while (i4 < length2) {
                View view2 = viewPages2[i4];
                if (view2 instanceof ps0) {
                    ps0 ps0Var = (ps0) view2;
                    if (ps0Var.a == pfbVar) {
                        ps0Var.w.f();
                    }
                }
                i4++;
            }
            return;
        }
        if (this.f.indexOf(obj) >= 0) {
            for (View view3 : ds0Var.getViewPages()) {
                if (view3 instanceof ps0) {
                    ps0 ps0Var2 = (ps0) view3;
                    if (ps0Var2.a == objArr[0]) {
                        ps0Var2.w.f();
                    }
                }
            }
        }
    }

    public abstract boolean e(bb7 bb7Var);

    public final void f() {
        pfb pfbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ps0) || (pfbVar = ((ps0) currentView).a) == null) {
            return;
        }
        ArrayList arrayList = pfbVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (!c((bb7) arrayList.get(i))) {
                e((bb7) arrayList.get(i));
            }
        }
    }

    public abstract boolean g(bb7 bb7Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ps0) {
            pfb pfbVar = ((ps0) currentView).a;
            if (pfbVar != null) {
                ArrayList arrayList = pfbVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    bb7 bb7Var = (bb7) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = bb7Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (bb7.M4(messageMedia.document)) {
                            i2++;
                        } else if (bb7Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return ii6.M0(2131752992, null);
            }
            if (i > 0) {
                sb.append(ii6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(ii6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        pfb pfbVar;
        ds0 ds0Var = this.n;
        View[] viewPages = ds0Var.getViewPages();
        if (Math.abs(ds0Var.getCurrentPosition() - ds0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if (!(view instanceof ps0) || (pfbVar = ((ps0) view).a) == null) {
            return null;
        }
        return pfbVar.E;
    }

    public pfb getCurrentList() {
        pfb pfbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ps0) || (pfbVar = ((ps0) currentView).a) == null) {
            return null;
        }
        return pfbVar;
    }

    public eg9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ps0) {
            return ((ps0) currentView).f;
        }
        return null;
    }

    public int getItemsCount() {
        pfb pfbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ps0) || (pfbVar = ((ps0) currentView).a) == null) {
            return 0;
        }
        return pfbVar.i.size();
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        pfb pfbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ps0) || (pfbVar = ((ps0) currentView).a) == null) {
            return;
        }
        ArrayList arrayList = pfbVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (c((bb7) arrayList.get(i))) {
                g((bb7) arrayList.get(i));
            }
        }
    }

    public final void i(boolean z) {
        pfb pfbVar;
        gib gibVar;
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
        cgb O1 = mj7.s1(this.b).O1();
        long j = this.d;
        ArrayList E = O1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                bgb bgbVar = (bgb) obj2;
                if (bgbVar != null && (gibVar = bgbVar.c) != null && gibVar.J0 == j && !TextUtils.isEmpty(gibVar.K0) && !arrayList.contains(gibVar.K0)) {
                    arrayList.add(gibVar.K0);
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
                    pfbVar = null;
                    break;
                } else {
                    if (TextUtils.equals(((pfb) arrayList4.get(i4)).E, str2)) {
                        pfbVar = (pfb) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                }
            }
            if (pfbVar == null) {
                pfb pfbVar2 = new pfb(this.b, this.d, str2, null);
                pfbVar2.H(null);
                pfbVar = pfbVar2;
            }
            arrayList3.add(pfbVar);
        }
        ds0 ds0Var = this.n;
        ds0Var.m(true);
        SpannableString spannableString = new SpannableString("+ ".concat(ii6.M0(2131746353, null)));
        ip2 ip2Var = new ip2(R.drawable.msg_filled_plus, 0);
        ip2Var.I = 0.9f;
        ip2Var.J = 0.9f;
        ip2Var.H = 0.85f;
        spannableString.setSpan(ip2Var, 0, 1, 33);
        etc etcVar = this.r;
        etcVar.a(-1, spannableString);
        etcVar.b();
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
                etcVar.setTranslationY(bm.M(z2 ? 0.0f : -42.0f));
                ds0Var.setTranslationY(bm.M(z2 ? 42.0f : 0.0f));
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z2 ? 1.0f : 0.0f);
            this.y = ofFloat;
            ofFloat.addUpdateListener(new g0(this, (byte) 18));
            this.y.addListener(new a8((byte) 6, (Object) this, z2));
            this.y.setDuration(320L);
            this.y.setInterpolator(f73.h);
            this.y.start();
        }
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ps0) {
            ps0 ps0Var = (ps0) currentView;
            hs0 hs0Var = ps0Var.f;
            for (int i = 0; i < hs0Var.getChildCount(); i++) {
                View childAt = hs0Var.getChildAt(i);
                if (childAt instanceof usa) {
                    usa usaVar = (usa) childAt;
                    usaVar.i(ps0Var.a0.c(usaVar.getMessageObject()), true);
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
        sv7.f(i).b(this, sv7.C5);
        sv7.f(i).b(this, sv7.A5);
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
        sv7.f(i).n(this, sv7.C5);
        sv7.f(i).n(this, sv7.A5);
    }

    public void setVisibleHeight(int i) {
        this.w = i;
        View[] viewPages = this.n.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view instanceof ps0) {
                    ((ps0) view).setVisibleHeight(i);
                }
            }
        }
    }

    @Override // xxb
    public final void updateColors() {
        ayb aybVar = this.c;
        try {
            setBackgroundColor(eyb.s(eyb.u0(eyb.X5, aybVar), eyb.p1(0.04f, eyb.u0(eyb.A6, aybVar))));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
