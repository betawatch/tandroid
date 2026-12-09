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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class ss0 extends FrameLayout implements fwb, zu7 {
    public static LongSparseArray F;
    public static LongSparseArray G;
    public int E;
    public final e a;
    public final int b;
    public final iwb c;
    public final long d;
    public final eeb e;
    public final ArrayList f;
    public final ArrayList h;
    public final cs0 n;
    public final lrc r;
    public Boolean s;
    public int w;
    public float x;
    public ValueAnimator y;

    public ss0(Context context, e eVar, long j) {
        super(context);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.s = null;
        this.w = bm.q.y;
        this.E = Utilities.j(bna.p1, 6, 2);
        this.a = eVar;
        int currentAccount = eVar.getCurrentAccount();
        this.b = currentAccount;
        iwb resourceProvider = eVar.getResourceProvider();
        this.c = resourceProvider;
        this.d = j;
        setBackgroundColor(nwb.v(nwb.w0(nwb.d6, resourceProvider), nwb.r1(0.04f, nwb.w0(nwb.G6, resourceProvider))));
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
        eeb eebVar = (eeb) longSparseArray2.get(j);
        if (eebVar == null) {
            eeb eebVar2 = new eeb(currentAccount, j, "", null);
            longSparseArray2.put(j, eebVar2);
            eebVar = eebVar2;
        }
        this.e = eebVar;
        foa foaVar = (foa) this;
        cs0 cs0Var = new cs0(foaVar, context);
        this.n = cs0Var;
        cs0Var.setAllowDisallowInterceptTouch(true);
        cs0Var.setAdapter(new jo0((byte) 1, context, foaVar));
        addView(cs0Var, k1f.e(-1, -1, dv7.D1));
        lrc k = cs0Var.k(9, true);
        this.r = k;
        k.r = 12;
        k.setPreTabClick(new lh0(foaVar, (byte) 10));
        addView(k, k1f.e(-1, 42, 48));
        i(false);
    }

    public final void a(String str) {
        e eVar = this.a;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        f32 f32Var = new f32(eVar.getParentActivity(), eVar, false, false, false, this.c);
        f32Var.X0(1, false);
        f32Var.c2 = true;
        f32Var.b2 = false;
        f32Var.v2.setText(kh6.M0(2131752079, null));
        f32Var.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        f32Var.d3 = new j37((Object) this, (Object) f32Var, (Object) str, (byte) 10);
        f32Var.v0();
        f32Var.show();
    }

    public final void b(String str) {
        eeb eebVar;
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
                eebVar = null;
                break;
            }
            eebVar = (eeb) arrayList.get(i);
            if (eebVar != null && TextUtils.equals(eebVar.E, str)) {
                break;
            } else {
                i++;
            }
        }
        if (eebVar != null) {
            ArrayList arrayList2 = eebVar.i;
            TL_bots.deletePreviewMedia deletepreviewmedia = new TL_bots.deletePreviewMedia();
            int i2 = this.b;
            deletepreviewmedia.bot = xi7.s1(i2).o1(this.d);
            deletepreviewmedia.lang_code = str;
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_stories.StoryItem storyItem = ((pa7) arrayList2.get(i3)).l;
                if (storyItem != null && (messageMedia = storyItem.media) != null) {
                    deletepreviewmedia.media.add(xi7.o5(messageMedia));
                }
            }
            ConnectionsManager.getInstance(i2).sendRequest(deletepreviewmedia, null);
        }
        i(true);
        this.r.e(-1, 0);
    }

    public abstract boolean c(pa7 pa7Var);

    public final boolean d() {
        eeb eebVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof os0) || (eebVar = ((os0) currentView).a) == null) {
            return true;
        }
        ArrayList arrayList = eebVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (!c((pa7) arrayList.get(i))) {
                return false;
            }
        }
        return true;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = dv7.C5;
        cs0 cs0Var = this.n;
        int i4 = 0;
        if (i != i3) {
            if (i == dv7.A5) {
                i(true);
                View[] viewPages = cs0Var.getViewPages();
                int length = viewPages.length;
                while (i4 < length) {
                    View view = viewPages[i4];
                    if (view instanceof os0) {
                        ((os0) view).w.f();
                    }
                    i4++;
                }
                return;
            }
            return;
        }
        Object obj = objArr[0];
        eeb eebVar = this.e;
        if (obj == eebVar) {
            i(true);
            View[] viewPages2 = cs0Var.getViewPages();
            int length2 = viewPages2.length;
            while (i4 < length2) {
                View view2 = viewPages2[i4];
                if (view2 instanceof os0) {
                    os0 os0Var = (os0) view2;
                    if (os0Var.a == eebVar) {
                        os0Var.w.f();
                    }
                }
                i4++;
            }
            return;
        }
        if (this.f.indexOf(obj) >= 0) {
            for (View view3 : cs0Var.getViewPages()) {
                if (view3 instanceof os0) {
                    os0 os0Var2 = (os0) view3;
                    if (os0Var2.a == objArr[0]) {
                        os0Var2.w.f();
                    }
                }
            }
        }
    }

    public abstract boolean e(pa7 pa7Var);

    public final void f() {
        eeb eebVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof os0) || (eebVar = ((os0) currentView).a) == null) {
            return;
        }
        ArrayList arrayList = eebVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (!c((pa7) arrayList.get(i))) {
                e((pa7) arrayList.get(i));
            }
        }
    }

    public abstract boolean g(pa7 pa7Var);

    public String getBotPreviewsSubtitle() {
        int i;
        int i2;
        TLRPC.MessageMedia messageMedia;
        StringBuilder sb = new StringBuilder();
        View currentView = this.n.getCurrentView();
        if (currentView instanceof os0) {
            eeb eebVar = ((os0) currentView).a;
            if (eebVar != null) {
                ArrayList arrayList = eebVar.i;
                i = 0;
                i2 = 0;
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    pa7 pa7Var = (pa7) arrayList.get(i3);
                    TL_stories.StoryItem storyItem = pa7Var.l;
                    if (storyItem != null && (messageMedia = storyItem.media) != null) {
                        if (pa7.K4(messageMedia.document)) {
                            i2++;
                        } else if (pa7Var.l.media.photo != null) {
                            i++;
                        }
                    }
                }
            } else {
                i = 0;
                i2 = 0;
            }
            if (i == 0 && i2 == 0) {
                return kh6.M0(2131752991, null);
            }
            if (i > 0) {
                sb.append(kh6.G(i, "Images", new Object[0]));
            }
            if (i2 > 0) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(kh6.G(i2, "Videos", new Object[0]));
            }
        }
        return sb.toString();
    }

    public String getCurrentLang() {
        View view;
        eeb eebVar;
        cs0 cs0Var = this.n;
        View[] viewPages = cs0Var.getViewPages();
        if (Math.abs(cs0Var.getCurrentPosition() - cs0Var.getPositionAnimated()) >= 0.5f || (view = viewPages[1]) == null) {
            view = viewPages[0];
        }
        if (!(view instanceof os0) || (eebVar = ((os0) view).a) == null) {
            return null;
        }
        return eebVar.E;
    }

    public eeb getCurrentList() {
        eeb eebVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof os0) || (eebVar = ((os0) currentView).a) == null) {
            return null;
        }
        return eebVar;
    }

    public hf9 getCurrentListView() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof os0) {
            return ((os0) currentView).f;
        }
        return null;
    }

    public int getItemsCount() {
        eeb eebVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof os0) || (eebVar = ((os0) currentView).a) == null) {
            return 0;
        }
        return eebVar.i.size();
    }

    public int getStartedTrackingX() {
        return 0;
    }

    public final void h() {
        eeb eebVar;
        View currentView = this.n.getCurrentView();
        if (!(currentView instanceof os0) || (eebVar = ((os0) currentView).a) == null) {
            return;
        }
        ArrayList arrayList = eebVar.i;
        for (int i = 0; i < arrayList.size(); i++) {
            if (c((pa7) arrayList.get(i))) {
                g((pa7) arrayList.get(i));
            }
        }
    }

    public final void i(boolean z) {
        eeb eebVar;
        pgb pgbVar;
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
        reb O1 = xi7.s1(this.b).O1();
        long j = this.d;
        ArrayList E = O1.E(j);
        if (E != null) {
            int size2 = E.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = E.get(i2);
                i2++;
                qeb qebVar = (qeb) obj2;
                if (qebVar != null && (pgbVar = qebVar.c) != null && pgbVar.J0 == j && !TextUtils.isEmpty(pgbVar.K0) && !arrayList.contains(pgbVar.K0)) {
                    arrayList.add(pgbVar.K0);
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
                    eebVar = null;
                    break;
                } else {
                    if (TextUtils.equals(((eeb) arrayList4.get(i4)).E, str2)) {
                        eebVar = (eeb) arrayList4.get(i4);
                        break;
                    }
                    i4++;
                }
            }
            if (eebVar == null) {
                eeb eebVar2 = new eeb(this.b, this.d, str2, null);
                eebVar2.H(null);
                eebVar = eebVar2;
            }
            arrayList3.add(eebVar);
        }
        cs0 cs0Var = this.n;
        cs0Var.l(true);
        SpannableString spannableString = new SpannableString("+ ".concat(kh6.M0(2131746377, null)));
        wo2 wo2Var = new wo2(R.drawable.msg_filled_plus, 0);
        wo2Var.I = 0.9f;
        wo2Var.J = 0.9f;
        wo2Var.H = 0.85f;
        spannableString.setSpan(wo2Var, 0, 1, 33);
        lrc lrcVar = this.r;
        lrcVar.a(-1, spannableString);
        lrcVar.y.f();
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
                lrcVar.setTranslationY(bm.M(z2 ? 0.0f : -42.0f));
                cs0Var.setTranslationY(bm.M(z2 ? 42.0f : 0.0f));
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, z2 ? 1.0f : 0.0f);
            this.y = ofFloat;
            ofFloat.addUpdateListener(new g0(this, (byte) 19));
            this.y.addListener(new a8((byte) 6, (Object) this, z2));
            this.y.setDuration(320L);
            this.y.setInterpolator(t63.h);
            this.y.start();
        }
    }

    public final void j() {
        View currentView = this.n.getCurrentView();
        if (currentView instanceof os0) {
            os0 os0Var = (os0) currentView;
            gs0 gs0Var = os0Var.f;
            for (int i = 0; i < gs0Var.getChildCount(); i++) {
                View childAt = gs0Var.getChildAt(i);
                if (childAt instanceof ora) {
                    ora oraVar = (ora) childAt;
                    oraVar.i(os0Var.a0.c(oraVar.getMessageObject()), true);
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
        dv7.f(i).b(this, dv7.C5);
        dv7.f(i).b(this, dv7.A5);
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
        dv7.f(i).n(this, dv7.C5);
        dv7.f(i).n(this, dv7.A5);
    }

    public void setVisibleHeight(int i) {
        this.w = i;
        View[] viewPages = this.n.getViewPages();
        if (viewPages != null) {
            for (View view : viewPages) {
                if (view instanceof os0) {
                    ((os0) view).setVisibleHeight(i);
                }
            }
        }
    }

    @Override // fwb
    public final void updateColors() {
        iwb iwbVar = this.c;
        try {
            setBackgroundColor(nwb.v(nwb.w0(nwb.d6, iwbVar), nwb.r1(0.04f, nwb.w0(nwb.G6, iwbVar))));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
