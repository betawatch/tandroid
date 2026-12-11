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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class ts0 extends FrameLayout implements bwb, nu7 {
    public static LongSparseArray F;
    public static LongSparseArray G;
    public int E;
    public final e a;
    public final int b;
    public final ewb c;
    public final long d;
    public final zdb e;
    public final ArrayList f;
    public final ArrayList h;
    public final ds0 n;
    public final brc r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public ts0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = am.q.y;
        this.E = Utilities.j(uma.p1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        ewb resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(jwb.v(jwb.w0(jwb.d6, resourceProvider), jwb.r1(0.04f, jwb.w0(jwb.G6, resourceProvider))));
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
        zdb zdbVar = (zdb) longSparseArray2.get(j);
        if (zdbVar == null) {
            zdb zdbVar2 = new zdb(currentAccount, j, "", null);
            longSparseArray2.put(j, zdbVar2);
            zdbVar = zdbVar2;
        }
        this.e = zdbVar;
        zna znaVar = (zna) this;
        ds0 ds0Var = new ds0(znaVar, context);
        this.n = ds0Var;
        ds0Var.setAllowDisallowInterceptTouch(true);
        ds0Var.setAdapter(new ko0((byte) 1, context, znaVar));
        addView(ds0Var, b1f.e(-1, -1, ru7.D1));
        brc k = ds0Var.k(9, true);
        this.r = k;
        k.r = 12;
        k.setPreTabClick(new mh0(znaVar, (byte) 10));
        addView(k, b1f.e(-1, 42, 48));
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
        b32Var.v2.setText(jh6.M0(2131752080, null));
        b32Var.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        b32Var.d3 = new x27((Object) this, (Object) b32Var, (Object) str, (byte) 10);
        b32Var.v0();
        b32Var.show();
    }

    public final void b(String str) {
        zdb zdbVar;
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
                zdbVar = null;
                break;
            }
            zdbVar = (zdb) arrayList.get(i);
            if (zdbVar != null && TextUtils.equals(zdbVar.E, str)) {
                break;
            } else {
                i++;
            }
        }
        if (zdbVar != null) {
            ArrayList arrayList2 = zdbVar.i;
            TL_bots.deletePreviewMedia deletepreviewmedia = new TL_bots.deletePreviewMedia();
            int i2 = this.b;
            deletepreviewmedia.bot = li7.s1(i2).o1(this.d);
            deletepreviewmedia.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((ca7) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    deletepreviewmedia.media.add(li7.o5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(deletepreviewmedia, null);
        }
        i(true);
        this.r.f(-1, 0);
    }

    public abstract boolean c(ca7 ca7Var);

    public final boolean d() {
        zdb zdbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ps0) || (zdbVar = ((ps0) currentView).a) == null) {
            return true;
        }
        ArrayList arrayList = zdbVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (!c((ca7) arrayList.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.C5;
        ds0 ds0Var = this.n;
        int i4 = 0;
        if (i != i3) {
            if (i == ru7.A5) {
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
        zdb zdbVar = this.e;
        if (obj == zdbVar) {
            i(true);
            View[] viewPages2 = ds0Var.getViewPages();
            int length2 = viewPages2.length;
            while (i4 < length2) {
                View view2 = viewPages2[i4];
                if (view2 instanceof ps0) {
                    ps0 ps0Var = (ps0) view2;
                    if (ps0Var.a == zdbVar) {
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

    public abstract boolean e(ca7 ca7Var);

    public final void f() {
        zdb zdbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ps0) || (zdbVar = ((ps0) currentView).a) == null) {
            return;
        }
        ArrayList arrayList = zdbVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (!c((ca7) arrayList.get(i))) {
                e((ca7) arrayList.get(i));
            }
        }
    }

    public abstract boolean g(ca7 ca7Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ps0) {
            zdb zdbVar = ((ps0) currentView).a;
            if (zdbVar != null) {
                ArrayList arrayList = zdbVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    ca7 ca7Var = (ca7) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = ca7Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (ca7.K4(messageMedia.document)) {
                            i2++;
                        } else if (ca7Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return jh6.M0(2131752992, null);
            }
            if (i > 0) {
                sb.append(jh6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(jh6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        zdb zdbVar;
        ds0 ds0Var = this.n;
        View[] viewPages = ds0Var.getViewPages();
        if (Math.abs(ds0Var.getCurrentPosition() - ds0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if (!(view instanceof ps0) || (zdbVar = ((ps0) view).a) == null) {
            return null;
        }
        return zdbVar.E;
    }

    public zdb getCurrentList() {
        zdb zdbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ps0) || (zdbVar = ((ps0) currentView).a) == null) {
            return null;
        }
        return zdbVar;
    }

    public ye9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof ps0) {
            return ((ps0) currentView).f;
        }
        return null;
    }

    public int getItemsCount() {
        zdb zdbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ps0) || (zdbVar = ((ps0) currentView).a) == null) {
            return 0;
        }
        return zdbVar.i.size();
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        zdb zdbVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof ps0) || (zdbVar = ((ps0) currentView).a) == null) {
            return;
        }
        ArrayList arrayList = zdbVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (c((ca7) arrayList.get(i))) {
                g((ca7) arrayList.get(i));
            }
        }
    }

    public final void i(boolean z) {
        zdb zdbVar;
        kgb kgbVar;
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
        meb O1 = li7.s1(this.b).O1();
        long j = this.d;
        ArrayList E = O1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                leb lebVar = (leb) obj2;
                if (lebVar != null && (kgbVar = lebVar.c) != null && kgbVar.J0 == j && !TextUtils.isEmpty(kgbVar.K0) && !arrayList.contains(kgbVar.K0)) {
                    arrayList.add(kgbVar.K0);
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
                    zdbVar = null;
                    break;
                } else {
                    if (TextUtils.equals(((zdb) arrayList4.get(i4)).E, str2)) {
                        zdbVar = (zdb) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                }
            }
            if (zdbVar == null) {
                zdb zdbVar2 = new zdb(this.b, this.d, str2, null);
                zdbVar2.H(null);
                zdbVar = zdbVar2;
            }
            arrayList3.add(zdbVar);
        }
        ds0 ds0Var = this.n;
        ds0Var.l(true);
        SpannableString spannableString = new SpannableString("+ ".concat(jh6.M0(2131746369, null)));
        wo2 wo2Var = new wo2(R.drawable.msg_filled_plus, 0);
        wo2Var.I = 0.9f;
        wo2Var.J = 0.9f;
        wo2Var.H = 0.85f;
        spannableString.setSpan(wo2Var, 0, 1, 33);
        brc brcVar = this.r;
        brcVar.a(-1, spannableString);
        brcVar.b();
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
                brcVar.setTranslationY(am.M(z2 ? 0.0f : -42.0f));
                ds0Var.setTranslationY(am.M(z2 ? 42.0f : 0.0f));
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z2 ? 1.0f : 0.0f);
            this.y = ofFloat;
            ofFloat.addUpdateListener(new g0(this, (byte) 18));
            this.y.addListener(new a8((byte) 6, (Object) this, z2));
            this.y.setDuration(320L);
            this.y.setInterpolator(r63.h);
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
                if (childAt instanceof hra) {
                    hra hraVar = (hra) childAt;
                    hraVar.i(ps0Var.a0.c(hraVar.getMessageObject()), true);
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
        ru7.f(i).b(this, ru7.C5);
        ru7.f(i).b(this, ru7.A5);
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
        ru7.f(i).n(this, ru7.C5);
        ru7.f(i).n(this, ru7.A5);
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

    @Override // bwb
    public final void updateColors() {
        ewb ewbVar = this.c;
        try {
            setBackgroundColor(jwb.v(jwb.w0(jwb.d6, ewbVar), jwb.r1(0.04f, jwb.w0(jwb.G6, ewbVar))));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
