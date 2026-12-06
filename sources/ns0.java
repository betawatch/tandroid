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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class ns0 extends FrameLayout implements kvb, ut7 {
    public static LongSparseArray F;
    public static LongSparseArray G;
    public int E;
    public final e a;
    public final int b;
    public final nvb c;
    public final long d;
    public final idb e;
    public final ArrayList f;
    public final ArrayList h;
    public final xr0 n;
    public final sqc r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public ns0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = ul.q.y;
        this.E = Utilities.j(fma.p1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        nvb resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(svb.v(svb.w0(svb.d6, resourceProvider), svb.r1(0.04f, svb.w0(svb.G6, resourceProvider))));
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
        idb idbVar = (idb) longSparseArray2.get(j);
        if (idbVar == null) {
            idb idbVar2 = new idb(currentAccount, j, "", null);
            longSparseArray2.put(j, idbVar2);
            idbVar = idbVar2;
        }
        this.e = idbVar;
        lna lnaVar = (lna) this;
        xr0 xr0Var = new xr0(lnaVar, context);
        this.n = xr0Var;
        xr0Var.setAllowDisallowInterceptTouch(true);
        xr0Var.setAdapter(new eo0((byte) 1, context, lnaVar));
        addView(xr0Var, n0f.e(-1, -1, yt7.D1));
        sqc k = xr0Var.k(9, true);
        this.r = k;
        k.r = 12;
        k.setPreTabClick(new wh0(lnaVar, (byte) 9));
        addView(k, n0f.e(-1, 42, 48));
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
        b32Var.v2.setText(fg6.M0(2131752079, null));
        b32Var.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        b32Var.d3 = new f27((Object) this, (Object) b32Var, (Object) str, (byte) 10);
        b32Var.v0();
        b32Var.show();
    }

    public final void b(String str) {
        idb idbVar;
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
                idbVar = null;
                break;
            }
            idbVar = (idb) arrayList.get(i);
            if (idbVar != null && TextUtils.equals(idbVar.E, str)) {
                break;
            } else {
                i++;
            }
        }
        if (idbVar != null) {
            ArrayList arrayList2 = idbVar.i;
            TL_bots.deletePreviewMedia deletepreviewmedia = new TL_bots.deletePreviewMedia();
            int i2 = this.b;
            deletepreviewmedia.bot = qh7.s1(i2).o1(this.d);
            deletepreviewmedia.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((k97) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    deletepreviewmedia.media.add(qh7.o5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(deletepreviewmedia, null);
        }
        i(true);
        this.r.e(-1, 0);
    }

    public abstract boolean c(k97 k97Var);

    public final boolean d() {
        idb idbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof js0) || (idbVar = ((js0) currentView).a) == null) {
            return true;
        }
        ArrayList arrayList = idbVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (!c((k97) arrayList.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.C5;
        xr0 xr0Var = this.n;
        int i4 = 0;
        if (i != i3) {
            if (i == yt7.A5) {
                i(true);
                View[] viewPages = xr0Var.getViewPages();
                int length = viewPages.length;
                while (i4 < length) {
                    View view = viewPages[i4];
                    if (view instanceof js0) {
                        ((js0) view).w.f();
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        Object obj = objArr[0];
        idb idbVar = this.e;
        if (obj == idbVar) {
            i(true);
            View[] viewPages2 = xr0Var.getViewPages();
            int length2 = viewPages2.length;
            while (i4 < length2) {
                View view2 = viewPages2[i4];
                if (view2 instanceof js0) {
                    js0 js0Var = (js0) view2;
                    if (js0Var.a == idbVar) {
                        js0Var.w.f();
                    }
                }
                i4++;
            }
            return;
        }
        if (this.f.indexOf(obj) >= 0) {
            for (View view3 : xr0Var.getViewPages()) {
                if (view3 instanceof js0) {
                    js0 js0Var2 = (js0) view3;
                    if (js0Var2.a == objArr[0]) {
                        js0Var2.w.f();
                    }
                }
            }
        }
    }

    public abstract boolean e(k97 k97Var);

    public final void f() {
        idb idbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof js0) || (idbVar = ((js0) currentView).a) == null) {
            return;
        }
        ArrayList arrayList = idbVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (!c((k97) arrayList.get(i))) {
                e((k97) arrayList.get(i));
            }
        }
    }

    public abstract boolean g(k97 k97Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof js0) {
            idb idbVar = ((js0) currentView).a;
            if (idbVar != null) {
                ArrayList arrayList = idbVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    k97 k97Var = (k97) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = k97Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (k97.K4(messageMedia.document)) {
                            i2++;
                        } else if (k97Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return fg6.M0(2131752991, null);
            }
            if (i > 0) {
                sb.append(fg6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(fg6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        idb idbVar;
        xr0 xr0Var = this.n;
        View[] viewPages = xr0Var.getViewPages();
        if (Math.abs(xr0Var.getCurrentPosition() - xr0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if (!(view instanceof js0) || (idbVar = ((js0) view).a) == null) {
            return null;
        }
        return idbVar.E;
    }

    public idb getCurrentList() {
        idb idbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof js0) || (idbVar = ((js0) currentView).a) == null) {
            return null;
        }
        return idbVar;
    }

    public ce9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof js0) {
            return ((js0) currentView).f;
        }
        return null;
    }

    public int getItemsCount() {
        idb idbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof js0) || (idbVar = ((js0) currentView).a) == null) {
            return 0;
        }
        return idbVar.i.size();
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        idb idbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof js0) || (idbVar = ((js0) currentView).a) == null) {
            return;
        }
        ArrayList arrayList = idbVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (c((k97) arrayList.get(i))) {
                g((k97) arrayList.get(i));
            }
        }
    }

    public final void i(boolean z) {
        idb idbVar;
        ufb ufbVar;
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
        vdb O1 = qh7.s1(this.b).O1();
        long j = this.d;
        ArrayList E = O1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                udb udbVar = (udb) obj2;
                if (udbVar != null && (ufbVar = udbVar.c) != null && ufbVar.J0 == j && !TextUtils.isEmpty(ufbVar.K0) && !arrayList.contains(ufbVar.K0)) {
                    arrayList.add(ufbVar.K0);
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
                    idbVar = null;
                    break;
                } else {
                    if (TextUtils.equals(((idb) arrayList4.get(i4)).E, str2)) {
                        idbVar = (idb) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                }
            }
            if (idbVar == null) {
                idb idbVar2 = new idb(this.b, this.d, str2, null);
                idbVar2.H(null);
                idbVar = idbVar2;
            }
            arrayList3.add(idbVar);
        }
        xr0 xr0Var = this.n;
        xr0Var.l(true);
        SpannableString spannableString = new SpannableString("+ ".concat(fg6.M0(2131746386, null)));
        ro2 ro2Var = new ro2(R.drawable.msg_filled_plus, 0);
        ro2Var.I = 0.9f;
        ro2Var.J = 0.9f;
        ro2Var.H = 0.85f;
        spannableString.setSpan(ro2Var, 0, 1, 33);
        sqc sqcVar = this.r;
        sqcVar.a(-1, spannableString);
        sqcVar.y.f();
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
                sqcVar.setTranslationY(ul.M(z2 ? 0.0f : -42.0f));
                xr0Var.setTranslationY(ul.M(z2 ? 42.0f : 0.0f));
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z2 ? 1.0f : 0.0f);
            this.y = ofFloat;
            ofFloat.addUpdateListener(new g0(this, (byte) 18));
            this.y.addListener(new a8((byte) 6, (Object) this, z2));
            this.y.setDuration(320L);
            this.y.setInterpolator(n63.h);
            this.y.start();
        }
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof js0) {
            js0 js0Var = (js0) currentView;
            bs0 bs0Var = js0Var.f;
            for (int i = 0; i < bs0Var.getChildCount(); i++) {
                View childAt = bs0Var.getChildAt(i);
                if (childAt instanceof sqa) {
                    sqa sqaVar = (sqa) childAt;
                    sqaVar.i(js0Var.a0.c(sqaVar.getMessageObject()), true);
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
        yt7.f(i).b(this, yt7.C5);
        yt7.f(i).b(this, yt7.A5);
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
        yt7.f(i).n(this, yt7.C5);
        yt7.f(i).n(this, yt7.A5);
    }

    public void setVisibleHeight(int i) {
        this.w = i;
        View[] viewPages = this.n.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view instanceof js0) {
                    ((js0) view).setVisibleHeight(i);
                }
            }
        }
    }

    @Override // kvb
    public final void updateColors() {
        nvb nvbVar = this.c;
        try {
            setBackgroundColor(svb.v(svb.w0(svb.d6, nvbVar), svb.r1(0.04f, svb.w0(svb.G6, nvbVar))));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}
