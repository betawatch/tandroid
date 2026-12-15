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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public abstract class ts0 extends FrameLayout implements vxb, nv7 {
    public static LongSparseArray F;
    public static LongSparseArray G;
    public int E;
    public final e a;
    public final int b;
    public final yxb c;
    public final long d;
    public final ofb e;
    public final ArrayList f;
    public final ArrayList h;
    public final ds0 n;
    public final ctc r;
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
        this.E = Utilities.j(goa.q1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        yxb resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(cyb.s(cyb.u0(cyb.X5, resourceProvider), cyb.p1(0.04f, cyb.u0(cyb.A6, resourceProvider))));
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
        ofb ofbVar = (ofb) longSparseArray2.get(j);
        if (ofbVar == null) {
            ofb ofbVar2 = new ofb(currentAccount, j, "", null);
            longSparseArray2.put(j, ofbVar2);
            ofbVar = ofbVar2;
        }
        this.e = ofbVar;
        kpa kpaVar = (kpa) this;
        ds0 ds0Var = new ds0(kpaVar, context);
        this.n = ds0Var;
        ds0Var.setAllowDisallowInterceptTouch(true);
        ds0Var.setAdapter(new ko0((byte) 1, context, kpaVar));
        addView(ds0Var, h3f.e(-1, -1, rv7.D1));
        ctc l = ds0Var.l(9, true);
        this.r = l;
        l.r = 12;
        l.setPreTabClick(new mh0(kpaVar, (byte) 10));
        addView(l, h3f.e(-1, 42, 48));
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
        b32Var.v2.setText(hi6.M0(2131752080, null));
        b32Var.p1.getClass();
        ChatAttachAlertPhotoLayout.E0();
        b32Var.d3 = new v37((Object) this, (Object) b32Var, (Object) str, (byte) 10);
        b32Var.v0();
        b32Var.show();
    }

    public final void b(String str) {
        ofb ofbVar;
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
                ofbVar = null;
                break;
            }
            ofbVar = (ofb) arrayList.get(i);
            if (ofbVar != null && TextUtils.equals(ofbVar.E, str)) {
                break;
            } else {
                i++;
            }
        }
        if (ofbVar != null) {
            ArrayList arrayList2 = ofbVar.i;
            TL_bots.deletePreviewMedia deletepreviewmedia = new TL_bots.deletePreviewMedia();
            int i2 = this.b;
            deletepreviewmedia.bot = lj7.s1(i2).o1(this.d);
            deletepreviewmedia.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((ab7) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    deletepreviewmedia.media.add(lj7.o5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(deletepreviewmedia, null);
        }
        i(true);
        this.r.f(-1, 0);
    }

    public abstract boolean c(ab7 ab7Var);

    public final boolean d() {
        ofb ofbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ps0) || (ofbVar = ((ps0) currentView).a) == null) {
            return true;
        }
        ArrayList arrayList = ofbVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (!c((ab7) arrayList.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.C5;
        ds0 ds0Var = this.n;
        int i4 = 0;
        if (i != i3) {
            if (i == rv7.A5) {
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
        ofb ofbVar = this.e;
        if (obj == ofbVar) {
            i(true);
            View[] viewPages2 = ds0Var.getViewPages();
            int length2 = viewPages2.length;
            while (i4 < length2) {
                View view2 = viewPages2[i4];
                if (view2 instanceof ps0) {
                    ps0 ps0Var = (ps0) view2;
                    if (ps0Var.a == ofbVar) {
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

    public abstract boolean e(ab7 ab7Var);

    public final void f() {
        ofb ofbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ps0) || (ofbVar = ((ps0) currentView).a) == null) {
            return;
        }
        ArrayList arrayList = ofbVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (!c((ab7) arrayList.get(i))) {
                e((ab7) arrayList.get(i));
            }
        }
    }

    public abstract boolean g(ab7 ab7Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ps0) {
            ofb ofbVar = ((ps0) currentView).a;
            if (ofbVar != null) {
                ArrayList arrayList = ofbVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ab7 ab7Var = (ab7) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = ab7Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (ab7.M4(messageMedia.document)) {
                            i2++;
                        } else if (ab7Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return hi6.M0(2131752992, null);
            }
            if (i > 0) {
                sb.append(hi6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(hi6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        ofb ofbVar;
        ds0 ds0Var = this.n;
        View[] viewPages = ds0Var.getViewPages();
        if (Math.abs(ds0Var.getCurrentPosition() - ds0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if (!(view instanceof ps0) || (ofbVar = ((ps0) view).a) == null) {
            return null;
        }
        return ofbVar.E;
    }

    public ofb getCurrentList() {
        ofb ofbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ps0) || (ofbVar = ((ps0) currentView).a) == null) {
            return null;
        }
        return ofbVar;
    }

    public dg9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ps0) {
            return ((ps0) currentView).f;
        }
        return null;
    }

    public int getItemsCount() {
        ofb ofbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ps0) || (ofbVar = ((ps0) currentView).a) == null) {
            return 0;
        }
        return ofbVar.i.size();
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        ofb ofbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ps0) || (ofbVar = ((ps0) currentView).a) == null) {
            return;
        }
        ArrayList arrayList = ofbVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (c((ab7) arrayList.get(i))) {
                g((ab7) arrayList.get(i));
            }
        }
    }

    public final void i(boolean z) {
        ofb ofbVar;
        dib dibVar;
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
        bgb O1 = lj7.s1(this.b).O1();
        long j = this.d;
        ArrayList E = O1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                agb agbVar = (agb) obj2;
                if (agbVar != null && (dibVar = agbVar.c) != null && dibVar.J0 == j && !TextUtils.isEmpty(dibVar.K0) && !arrayList.contains(dibVar.K0)) {
                    arrayList.add(dibVar.K0);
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
                    ofbVar = null;
                    break;
                } else {
                    if (TextUtils.equals(((ofb) arrayList4.get(i4)).E, str2)) {
                        ofbVar = (ofb) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                }
            }
            if (ofbVar == null) {
                ofb ofbVar2 = new ofb(this.b, this.d, str2, null);
                ofbVar2.H(null);
                ofbVar = ofbVar2;
            }
            arrayList3.add(ofbVar);
        }
        ds0 ds0Var = this.n;
        ds0Var.m(true);
        SpannableString spannableString = new SpannableString("+ ".concat(hi6.M0(2131746353, null)));
        ip2 ip2Var = new ip2(R.drawable.msg_filled_plus, 0);
        ip2Var.I = 0.9f;
        ip2Var.J = 0.9f;
        ip2Var.H = 0.85f;
        spannableString.setSpan(ip2Var, 0, 1, 33);
        ctc ctcVar = this.r;
        ctcVar.a(-1, spannableString);
        ctcVar.b();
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
                ctcVar.setTranslationY(bm.M(z2 ? 0.0f : -42.0f));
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
                if (childAt instanceof tsa) {
                    tsa tsaVar = (tsa) childAt;
                    tsaVar.i(ps0Var.a0.c(tsaVar.getMessageObject()), true);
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
        rv7.f(i).b(this, rv7.C5);
        rv7.f(i).b(this, rv7.A5);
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
        rv7.f(i).n(this, rv7.C5);
        rv7.f(i).n(this, rv7.A5);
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

    @Override // vxb
    public final void updateColors() {
        yxb yxbVar = this.c;
        try {
            setBackgroundColor(cyb.s(cyb.u0(cyb.X5, yxbVar), cyb.p1(0.04f, cyb.u0(cyb.A6, yxbVar))));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
