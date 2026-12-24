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
import org.telegram.tlgen.TLMethod_bots_deletePreviewMedia;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class hu0 extends FrameLayout implements e8c, f38 {
    public static LongSparseArray I;
    public static LongSparseArray J;
    public static final int[] K = {2, 3, 4, 5, 6};
    public int H;
    public final e a;
    public final int b;
    public final h8c c;
    public final long d;
    public final gpb e;
    public final ArrayList f;
    public final ArrayList h;
    public final tt0 n;
    public final y5d r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public hu0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = cn.q.y;
        this.H = Utilities.j(yxa.q1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        h8c resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(l8c.s(l8c.u0(l8c.X5, resourceProvider), l8c.q1(0.04f, l8c.u0(l8c.A6, resourceProvider))));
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
        gpb gpbVar = (gpb) longSparseArray2.get(j);
        if (gpbVar == null) {
            gpb gpbVar2 = new gpb(currentAccount, j, "", null);
            longSparseArray2.put(j, gpbVar2);
            gpbVar = gpbVar2;
        }
        this.e = gpbVar;
        cza czaVar = (cza) this;
        tt0 tt0Var = new tt0(czaVar, context);
        this.n = tt0Var;
        tt0Var.setAllowDisallowInterceptTouch(true);
        tt0Var.setAdapter(new aq0((byte) 1, context, czaVar));
        addView(tt0Var, mgf.e(-1, -1, j38.D1));
        y5d m = tt0Var.m(9, true);
        this.r = m;
        m.r = 12;
        m.setPreTabClick(new wg0(czaVar, (byte) 12));
        addView(m, mgf.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        a52 a52Var = new a52(eVar.getParentActivity(), eVar, false, false, false, this.c);
        a52Var.X0(1, false);
        a52Var.f2 = true;
        a52Var.e2 = false;
        a52Var.y2.setText(xo6.M0(2131752044, null));
        a52Var.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        a52Var.g3 = new bb7((Object) this, (Object) a52Var, (Object) str, (byte) 10);
        a52Var.u0();
        a52Var.show();
    }

    public final void b(String str) {
        gpb gpbVar;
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
                gpbVar = null;
                break;
            }
            gpbVar = (gpb) arrayList.get(i);
            if (gpbVar != null && TextUtils.equals(gpbVar.E, str)) {
                break;
            } else {
                i++;
            }
        }
        if (gpbVar != null) {
            ArrayList arrayList2 = gpbVar.i;
            TLMethod_bots_deletePreviewMedia tLMethod_bots_deletePreviewMedia = new TLMethod_bots_deletePreviewMedia();
            int i2 = this.b;
            tLMethod_bots_deletePreviewMedia.bot = pq7.v1(i2).r1(this.d);
            tLMethod_bots_deletePreviewMedia.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((fi7) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    tLMethod_bots_deletePreviewMedia.media.add(pq7.s5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(tLMethod_bots_deletePreviewMedia, null);
        }
        i(true);
        this.r.f(-1, 0);
    }

    public abstract boolean c(fi7 fi7Var);

    public final boolean d() {
        gpb gpbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof du0) || (gpbVar = ((du0) currentView).a) == null) {
            return true;
        }
        ArrayList arrayList = gpbVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (!c((fi7) arrayList.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.G5;
        tt0 tt0Var = this.n;
        int i4 = 0;
        if (i != i3) {
            if (i == j38.E5) {
                i(true);
                View[] viewPages = tt0Var.getViewPages();
                int length = viewPages.length;
                while (i4 < length) {
                    View view = viewPages[i4];
                    if (view instanceof du0) {
                        ((du0) view).n.f();
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        Object obj = objArr[0];
        gpb gpbVar = this.e;
        if (obj == gpbVar) {
            i(true);
            View[] viewPages2 = tt0Var.getViewPages();
            int length2 = viewPages2.length;
            while (i4 < length2) {
                View view2 = viewPages2[i4];
                if (view2 instanceof du0) {
                    du0 du0Var = (du0) view2;
                    if (du0Var.a == gpbVar) {
                        du0Var.n.f();
                    }
                }
                i4++;
            }
            return;
        }
        if (this.f.indexOf(obj) >= 0) {
            for (View view3 : tt0Var.getViewPages()) {
                if (view3 instanceof du0) {
                    du0 du0Var2 = (du0) view3;
                    if (du0Var2.a == objArr[0]) {
                        du0Var2.n.f();
                    }
                }
            }
        }
    }

    public abstract boolean e(fi7 fi7Var);

    public final void f() {
        gpb gpbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof du0) || (gpbVar = ((du0) currentView).a) == null) {
            return;
        }
        ArrayList arrayList = gpbVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (!c((fi7) arrayList.get(i))) {
                e((fi7) arrayList.get(i));
            }
        }
    }

    public abstract boolean g(fi7 fi7Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof du0) {
            gpb gpbVar = ((du0) currentView).a;
            if (gpbVar != null) {
                ArrayList arrayList = gpbVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    fi7 fi7Var = (fi7) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = fi7Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (fi7.W4(messageMedia.document)) {
                            i2++;
                        } else if (fi7Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return xo6.M0(2131752960, null);
            }
            if (i > 0) {
                sb.append(xo6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(xo6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        gpb gpbVar;
        tt0 tt0Var = this.n;
        View[] viewPages = tt0Var.getViewPages();
        if (Math.abs(tt0Var.getCurrentPosition() - tt0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if (!(view instanceof du0) || (gpbVar = ((du0) view).a) == null) {
            return null;
        }
        return gpbVar.E;
    }

    public gpb getCurrentList() {
        gpb gpbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof du0) || (gpbVar = ((du0) currentView).a) == null) {
            return null;
        }
        return gpbVar;
    }

    public uo9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof du0) {
            return ((du0) currentView).c;
        }
        return null;
    }

    public int getItemsCount() {
        gpb gpbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof du0) || (gpbVar = ((du0) currentView).a) == null) {
            return 0;
        }
        return gpbVar.i.size();
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        gpb gpbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof du0) || (gpbVar = ((du0) currentView).a) == null) {
            return;
        }
        ArrayList arrayList = gpbVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (c((fi7) arrayList.get(i))) {
                g((fi7) arrayList.get(i));
            }
        }
    }

    public final void i(boolean z) {
        gpb gpbVar;
        bsb bsbVar;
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
        upb R1 = pq7.v1(this.b).R1();
        long j = this.d;
        ArrayList E = R1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                tpb tpbVar = (tpb) obj2;
                if (tpbVar != null && (bsbVar = tpbVar.c) != null && bsbVar.J0 == j && !TextUtils.isEmpty(bsbVar.K0) && !arrayList.contains(bsbVar.K0)) {
                    arrayList.add(bsbVar.K0);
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
                    gpbVar = null;
                    break;
                } else {
                    if (TextUtils.equals(((gpb) arrayList4.get(i4)).E, str2)) {
                        gpbVar = (gpb) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                }
            }
            if (gpbVar == null) {
                gpb gpbVar2 = new gpb(this.b, this.d, str2, null);
                gpbVar2.H(null);
                gpbVar = gpbVar2;
            }
            arrayList3.add(gpbVar);
        }
        tt0 tt0Var = this.n;
        tt0Var.n(true);
        SpannableString spannableString = new SpannableString("+ ".concat(xo6.M0(2131746272, null)));
        pr2 pr2Var = new pr2(R.drawable.msg_filled_plus, 0);
        pr2Var.L = 0.9f;
        pr2Var.M = 0.9f;
        pr2Var.K = 0.85f;
        spannableString.setSpan(pr2Var, 0, 1, 33);
        y5d y5dVar = this.r;
        y5dVar.a(-1, spannableString);
        y5dVar.b();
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
                y5dVar.setTranslationY(cn.M(z2 ? 0.0f : -42.0f));
                tt0Var.setTranslationY(cn.M(z2 ? 42.0f : 0.0f));
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z2 ? 1.0f : 0.0f);
            this.y = ofFloat;
            ofFloat.addUpdateListener(new f0(this, (byte) 19));
            this.y.addListener(new a8((byte) 6, (Object) this, z2));
            this.y.setDuration(320L);
            this.y.setInterpolator(m93.h);
            this.y.start();
        }
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof du0) {
            du0 du0Var = (du0) currentView;
            xt0 xt0Var = du0Var.c;
            for (int i = 0; i < xt0Var.getChildCount(); i++) {
                View childAt = xt0Var.getChildAt(i);
                if (childAt instanceof d2b) {
                    d2b d2bVar = (d2b) childAt;
                    d2bVar.j(du0Var.J.c(d2bVar.getMessageObject()), true);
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
        j38.f(i).b(this, j38.G5);
        j38.f(i).b(this, j38.E5);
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
        j38.f(i).n(this, j38.G5);
        j38.f(i).n(this, j38.E5);
    }

    public void setVisibleHeight(int i) {
        this.w = i;
        View[] viewPages = this.n.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view instanceof du0) {
                    ((du0) view).setVisibleHeight(i);
                }
            }
        }
    }

    @Override // e8c
    public final void updateColors() {
        h8c h8cVar = this.c;
        try {
            setBackgroundColor(l8c.s(l8c.u0(l8c.X5, h8cVar), l8c.q1(0.04f, l8c.u0(l8c.A6, h8cVar))));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}
