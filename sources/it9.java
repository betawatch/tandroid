// default package

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class it9 extends e implements r18 {
    public static final ArrayList U = new ArrayList();
    public float H;
    public jr4 I;
    public int J;
    public int K;
    public final is9 L;
    public of9 M;
    public int N;
    public final ArrayList O;
    public TL_stars.StarGiftAttribute P;
    public long Q;
    public e29 R;
    public boolean S;
    public mi6 T;
    public final long a;
    public final long b;
    public final String c;
    public final ys9 d;
    public boolean e;
    public yvc f;
    public za h;
    public View n;
    public FrameLayout r;
    public ck2 s;
    public qs9 w;
    public boolean x;
    public m55 y;

    public it9(int i, long j, xs9 xs9Var) {
        super(null);
        this.L = new is9(this);
        this.O = new ArrayList();
        setCurrentAccount(i);
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        ys9 ys9Var = new ys9(this.currentAccount, 0L, new ds9(this, (byte) 2));
        this.d = ys9Var;
        ys9Var.b.clear();
        ys9Var.r = xs9Var;
        ys9Var.p();
        ys9Var.q(false);
    }

    public static Runnable A0(int i, boolean z, yvc yvcVar) {
        it9 l0 = l0(i, z);
        if (l0 != null) {
            yvcVar.a(l0);
            return new vc((byte) 10);
        }
        v18 f = v18.f(i);
        hs9 hs9Var = new hs9(f, i, z, yvcVar);
        f.a(hs9Var, v18.I3);
        return new of9(f, hs9Var, (byte) 22);
    }

    public static double H0(long j) {
        if (j <= 0) {
            return -1.0d;
        }
        double c = jk.h(j, kk.a).e(kk.b).c();
        if (c > 0.0d) {
            return c;
        }
        return -1.0d;
    }

    public static it9 l0(int i, boolean z) {
        int i2 = 0;
        afb v = afb.v(i, false);
        ArrayList arrayList = v.H;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && starGift.availability_resale > 0) {
                it9 it9Var = new it9(i, ztc.h(i).e(), z ? xs9.d : xs9.b);
                it9Var.e = true;
                return it9Var;
            }
        }
        v.U();
        return null;
    }

    public static String t0(String str) {
        return str.replace('_', ' ').trim().toLowerCase(Locale.ROOT);
    }

    public static HashSet u0(String str) {
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                String t0 = t0(str2);
                if (!t0.isEmpty()) {
                    hashSet.add(t0);
                }
            }
        }
        return hashSet;
    }

    public static void w0(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        boolean p = j88.p(tL_starGiftUnique);
        ArrayList arrayList = U;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            WeakReference weakReference = (WeakReference) obj;
            ys9 ys9Var = (ys9) weakReference.get();
            if (ys9Var == null) {
                arrayList.remove(weakReference);
            } else {
                ArrayList arrayList3 = ys9Var.e;
                if (ys9Var.a == i && (ys9Var.b.isEmpty() || ys9Var.k(tL_starGiftUnique.gift_id))) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList3.size()) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList3.get(i3);
                            if (!tL_starGiftUnique.slug.equals(tL_starGiftUnique2.slug)) {
                                i3++;
                            } else if (j88.p(tL_starGiftUnique2)) {
                                if (p) {
                                    arrayList3.set(i3, tL_starGiftUnique);
                                    yvc yvcVar = ys9Var.d;
                                    if (yvcVar != null) {
                                        yvcVar.a(Boolean.FALSE);
                                    }
                                } else {
                                    ys9Var.s(tL_starGiftUnique2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final void B0() {
        ys9 ys9Var = this.d;
        if (ys9Var.m()) {
            xv2.v(null, 2131749655, d51.b0(this), R.raw.info, 36);
            return;
        }
        byte b = 0;
        long longValue = ((Long) ys9Var.b.get(0)).longValue();
        c55 c55Var = new c55(getParentActivity(), 1, on6.M0(2131749357, null), on6.M0(2131749650, null), E0(), new ds9(this, b), this.resourceProvider);
        HashMap hashMap = new HashMap();
        boolean[] zArr = new boolean[1];
        es9 es9Var = new es9(this, hashMap, c55Var, b);
        TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
        getresalestargifts.gift_id = longValue;
        getresalestargifts.offset = "";
        getresalestargifts.limit = 100;
        getresalestargifts.sort_by_price = true;
        ys9Var.x(getresalestargifts);
        this.O.add(Integer.valueOf(getConnectionsManager().sendRequest(getresalestargifts, new xv0((Object) hashMap, (Object) zArr, (Object) c55Var, (Object) es9Var, (byte) 18))));
        c55Var.o1 = new tq1(this, zArr, c55Var, longValue, hashMap, (byte) 1);
        es9Var.run();
        G0(c55Var, es9Var);
    }

    public final void C0() {
        if (getParentActivity() == null) {
            return;
        }
        m55 m55Var = this.y;
        if (m55Var != null) {
            m55Var.i(m55Var.m.getText().toString().trim());
        }
        new wsc(getParentActivity(), this.currentAccount, this.a, this.d, this.resourceProvider).show();
    }

    public final HashSet D0() {
        HashSet hashSet = new HashSet();
        ys9 ys9Var = this.d;
        if (!ys9Var.m.isEmpty()) {
            ArrayList arrayList = ys9Var.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!ys9Var.m.contains(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id))) {
                    hashSet.add(Long.valueOf(r4.backdrop_id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet E0() {
        HashSet hashSet = new HashSet();
        ys9 ys9Var = this.d;
        if (!ys9Var.l.isEmpty()) {
            ArrayList arrayList = ys9Var.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                TLRPC.Document document = stargiftattributemodel.document;
                if (document != null && !ys9Var.l.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributemodel.document.id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet F0() {
        HashSet hashSet = new HashSet();
        ys9 ys9Var = this.d;
        if (!ys9Var.n.isEmpty()) {
            ArrayList arrayList = ys9Var.j;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null && !ys9Var.n.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributepattern.document.id));
                }
            }
        }
        return hashSet;
    }

    public final void G0(c55 c55Var, Runnable runnable) {
        j55 j55Var;
        this.N = n0();
        byte b = 19;
        of9 of9Var = new of9(c55Var, runnable, b);
        this.M = of9Var;
        m55 m55Var = this.y;
        of9 of9Var2 = new of9(this, of9Var, (byte) 20);
        zjd zjdVar = m55Var.G;
        m55Var.G = null;
        final hm4 hm4Var = new hm4(zjdVar, of9Var2, b);
        final byte b2 = 1;
        c55Var.T0 = true;
        final byte b3 = 0;
        c55Var.J0 = new DialogInterface.OnDismissListener() { // from class: g55
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b4 = b3;
                hm4 hm4Var2 = hm4Var;
                switch (b4) {
                    case 0:
                        hm4Var2.run();
                        break;
                    default:
                        hm4Var2.run();
                        break;
                }
            }
        };
        if (m55Var.b.showDialog(c55Var, new DialogInterface.OnDismissListener() { // from class: g55
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b4 = b2;
                hm4 hm4Var2 = hm4Var;
                switch (b4) {
                    case 0:
                        hm4Var2.run();
                        break;
                    default:
                        hm4Var2.run();
                        break;
                }
            }
        }) == null) {
            if (this.M == of9Var) {
                this.M = null;
            }
        } else {
            if (zjdVar == null || (j55Var = (j55) zjdVar.e) == null) {
                return;
            }
            j55Var.b(true);
        }
    }

    public final CharSequence I0(boolean z) {
        return TextUtils.concat(on6.H(',', z ? "GiftUnlistedOnly" : "GiftUnlistedMore", this.d.g), " ", cm.G2(cm.l2(on6.M0(2131749295, null), new bb9(this, (byte) 18)), true));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J0() {
        float f;
        w55 w55Var;
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (this.h == null || this.y == null) {
            return;
        }
        int h = (zh0.h(this.J) - this.J) - ((a.getCurrentActionBarHeight() - cm.M(46.0f)) / 2);
        nn9 layoutManager = this.h.getLayoutManager();
        int i2 = 0;
        View m = layoutManager == null ? null : layoutManager.m(0);
        if (this.h.k3.H.size() != 0) {
            za zaVar = this.h;
            if (m != null) {
                f = zaVar.getPaddingTop() - m.getTop();
            } else if (zaVar.getChildCount() > 0) {
                f = h;
            }
            float f2 = h;
            float max = Math.max(0.0f, Math.min(f2, f));
            this.H = max;
            this.simpleActionBar.setTranslationY(-max);
            float min = 1.0f - Math.min(1.0f, max / (f2 * 0.7f));
            this.simpleActionBar.setAlpha(min);
            this.simpleActionBar.setVisibility(min > 0.0f ? 4 : 0);
            int i3 = this.y.a;
            int round = Math.round(zh0.h(this.J) - max);
            this.y.h.setTranslationY(round - i3);
            int M = cm.M(83.0f) + round;
            this.y.i.setTranslationY((cm.M(7.0f) + M) - i3);
            m55 m55Var = this.y;
            int M2 = cm.M(7.0f);
            w55Var = m55Var.i;
            if (w55Var.getVisibility() == 0) {
                float alpha = w55Var.getAlpha();
                float f3 = M2;
                float f4 = w55Var.s;
                if (f4 < 0.0f) {
                    f4 = w55Var.getHeight();
                }
                i2 = Math.round(((f3 + f4) - (m55Var.a << 1)) * alpha);
            }
            i = M + i2;
            layoutParams = this.n.getLayoutParams();
            if (layoutParams.height == i) {
                layoutParams.height = i;
                View view = this.n;
                view.setBottom(view.getTop() + i);
                this.n.requestLayout();
                return;
            }
            return;
        }
        f = 0.0f;
        float f22 = h;
        float max2 = Math.max(0.0f, Math.min(f22, f));
        this.H = max2;
        this.simpleActionBar.setTranslationY(-max2);
        float min2 = 1.0f - Math.min(1.0f, max2 / (f22 * 0.7f));
        this.simpleActionBar.setAlpha(min2);
        this.simpleActionBar.setVisibility(min2 > 0.0f ? 4 : 0);
        int i32 = this.y.a;
        int round2 = Math.round(zh0.h(this.J) - max2);
        this.y.h.setTranslationY(round2 - i32);
        int M3 = cm.M(83.0f) + round2;
        this.y.i.setTranslationY((cm.M(7.0f) + M3) - i32);
        m55 m55Var2 = this.y;
        int M22 = cm.M(7.0f);
        w55Var = m55Var2.i;
        if (w55Var.getVisibility() == 0) {
        }
        i = M3 + i2;
        layoutParams = this.n.getLayoutParams();
        if (layoutParams.height == i) {
        }
    }

    public final void K0(boolean z) {
        qs9 qs9Var = this.w;
        if (qs9Var == null || this.x == z) {
            return;
        }
        this.x = z;
        qs9Var.setVisibility(0);
        this.w.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.95f).scaleY(z ? 1.0f : 0.95f).setInterpolator(i83.h).setDuration(320L).setListener(new ro4((byte) 26, this, z)).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x023a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0() {
        String str;
        HashSet E0;
        String str2;
        HashSet D0;
        ys9 ys9Var;
        String str3;
        HashSet F0;
        String str4;
        m55 m55Var;
        boolean z;
        z2b z2bVar = this.simpleActionBar;
        ys9 ys9Var2 = this.d;
        if (z2bVar != null) {
            int i = ys9Var2.f;
            if (i <= 0) {
                z2bVar.setSubtitle(ys9Var2.z ? null : on6.M0(2131749920, null));
            } else {
                ArrayList arrayList = ys9Var2.b;
                ArrayList arrayList2 = afb.v(this.currentAccount, false).H;
                int size = arrayList2.size();
                long j = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                    if (arrayList.isEmpty() || arrayList.contains(Long.valueOf(starGift.id))) {
                        j += starGift.availability_resale;
                    }
                }
                long j2 = i;
                this.simpleActionBar.setSubtitle(j > j2 ? on6.a0(null, null, 2131749656, on6.E(j2, ','), on6.S(null, (int) Math.min(j, 2147483647L))) : on6.a0(null, null, 2131749657, on6.E(j2, ',')));
            }
        }
        ck2 ck2Var = this.s;
        if (ck2Var != null) {
            ck2Var.a(ys9Var2.o(), true);
        }
        m55 m55Var2 = this.y;
        if (m55Var2 == null) {
            return;
        }
        xs9 xs9Var = ys9Var2.r;
        int i3 = (xs9Var == xs9.b || xs9Var == xs9.c) ? R.drawable.mini_gift_sorting_price : xs9Var == xs9.e ? R.drawable.mini_gift_sorting_num : R.drawable.mini_gift_sorting_date;
        String M0 = on6.M0(xs9Var.a, null);
        ((ImageView) m55Var2.r.c).setImageResource(i3);
        ((u55) m55Var2.r.d).setText(M0);
        ArrayList arrayList3 = ys9Var2.b;
        String M02 = on6.M0(2131749941, null);
        int size2 = arrayList3.size();
        if (arrayList3.size() == 1) {
            long longValue = ((Long) arrayList3.get(0)).longValue();
            ArrayList arrayList4 = afb.v(this.currentAccount, false).H;
            int size3 = arrayList4.size();
            int i4 = 0;
            while (true) {
                if (i4 < size3) {
                    Object obj2 = arrayList4.get(i4);
                    i4++;
                    TL_stars.StarGift starGift2 = (TL_stars.StarGift) obj2;
                    if (starGift2.id == longValue && !TextUtils.isEmpty(starGift2.title)) {
                        str = starGift2.title;
                        break;
                    }
                } else if (longValue == this.b) {
                    str = this.c;
                }
            }
            String d = m55.d(M02, size2, str, "Gift2ResaleFilterCollections");
            E0 = E0();
            if (E0.size() != 1) {
                long longValue2 = ((Long) E0.iterator().next()).longValue();
                ArrayList arrayList5 = ys9Var2.h;
                int size4 = arrayList5.size();
                int i5 = 0;
                str2 = null;
                while (i5 < size4) {
                    Object obj3 = arrayList5.get(i5);
                    i5++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                    TLRPC.Document document = stargiftattributemodel.document;
                    ys9 ys9Var3 = ys9Var2;
                    if (document != null && document.id == longValue2) {
                        str2 = stargiftattributemodel.name;
                    }
                    ys9Var2 = ys9Var3;
                }
            } else {
                str2 = null;
            }
            ys9 ys9Var4 = ys9Var2;
            String d2 = m55.d(on6.M0(2131749937, null), E0.size(), str2, "Gift2ResaleFilterModels");
            D0 = D0();
            if (D0.size() != 1) {
                long longValue3 = ((Long) D0.iterator().next()).longValue();
                ys9Var = ys9Var4;
                ArrayList arrayList6 = ys9Var.i;
                int size5 = arrayList6.size();
                int i6 = 0;
                str3 = null;
                while (i6 < size5) {
                    Object obj4 = arrayList6.get(i6);
                    i6++;
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                    if (stargiftattributebackdrop.backdrop_id == longValue3) {
                        str3 = stargiftattributebackdrop.name;
                    }
                }
            } else {
                ys9Var = ys9Var4;
                str3 = null;
            }
            String d3 = m55.d(on6.M0(2131749945, null), D0.size(), str3, "Gift2ResaleFilterBackdrops");
            F0 = F0();
            if (F0.size() != 1) {
                long longValue4 = ((Long) F0.iterator().next()).longValue();
                ArrayList arrayList7 = ys9Var.j;
                int size6 = arrayList7.size();
                str4 = null;
                int i7 = 0;
                while (i7 < size6) {
                    Object obj5 = arrayList7.get(i7);
                    i7++;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                    TLRPC.Document document2 = stargiftattributepattern.document;
                    if (document2 != null && document2.id == longValue4) {
                        str4 = stargiftattributepattern.name;
                    }
                }
            } else {
                str4 = null;
            }
            String d4 = m55.d(on6.M0(2131749933, null), F0.size(), str4, "Gift2ResaleFilterSymbols");
            m55 m55Var3 = this.y;
            ((u55) m55Var3.s.d).setText(d);
            ((u55) m55Var3.t.d).setText(d2);
            ((u55) m55Var3.u.d).setText(d3);
            ((u55) m55Var3.v.d).setText(d4);
            m55Var = this.y;
            boolean m = ys9Var.m();
            z = !m;
            i55 i55Var = m55Var.h;
            if (m55Var.E != z) {
                m55Var.E = z;
                ValueAnimator valueAnimator = m55Var.F;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f = m55Var.w.b;
                float f2 = !m ? 1.0f : 0.0f;
                if (i55Var.isLaidOut() && i55Var.isAttachedToWindow()) {
                    m55Var.w.setVisibility(0);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    m55Var.F = ofFloat;
                    ofFloat.addUpdateListener(new m02(m55Var, f, f2, (byte) 4));
                    ofFloat.addListener(new g15((Object) m55Var, (byte) 3));
                    ofFloat.setDuration(!m ? 300L : 180L);
                    ofFloat.setInterpolator(!m ? i83.h : i83.g);
                    ofFloat.start();
                } else {
                    m55Var.w.a(f2);
                    m55Var.w.setVisibility(!m ? 0 : 8);
                }
            }
            m55 m55Var4 = this.y;
            m55Var4.D = p0();
            m55Var4.l();
        }
        str = null;
        String d5 = m55.d(M02, size2, str, "Gift2ResaleFilterCollections");
        E0 = E0();
        if (E0.size() != 1) {
        }
        ys9 ys9Var42 = ys9Var2;
        String d22 = m55.d(on6.M0(2131749937, null), E0.size(), str2, "Gift2ResaleFilterModels");
        D0 = D0();
        if (D0.size() != 1) {
        }
        String d32 = m55.d(on6.M0(2131749945, null), D0.size(), str3, "Gift2ResaleFilterBackdrops");
        F0 = F0();
        if (F0.size() != 1) {
        }
        String d42 = m55.d(on6.M0(2131749933, null), F0.size(), str4, "Gift2ResaleFilterSymbols");
        m55 m55Var32 = this.y;
        ((u55) m55Var32.s.d).setText(d5);
        ((u55) m55Var32.t.d).setText(d22);
        ((u55) m55Var32.u.d).setText(d32);
        ((u55) m55Var32.v.d).setText(d42);
        m55Var = this.y;
        boolean m2 = ys9Var.m();
        z = !m2;
        i55 i55Var2 = m55Var.h;
        if (m55Var.E != z) {
        }
        m55 m55Var42 = this.y;
        m55Var42.D = p0();
        m55Var42.l();
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [gs9] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 9));
        this.simpleActionBar.setTitle(on6.M0(2131742558, null));
        final byte b = 0;
        afb.v(this.currentAccount, false).U();
        FrameLayout frameLayout = new FrameLayout(context);
        m7c.h(j6c.U6, getResourceProvider(), frameLayout);
        this.fragmentView = frameLayout;
        zh0 baseSimpleGlass = getBaseSimpleGlass();
        za zaVar = new za((e) this, (e) this, (rvc) new zx8(this, (byte) 10), (wvc) new cs9(this), (xvc) new ce8(this, (byte) 28), (byte) 4);
        this.h = zaVar;
        zaVar.k3.r = false;
        zaVar.setSpanCount(3);
        this.h.i(new bt1((byte) 11));
        this.h.l(new xu7(this, (byte) 14));
        frameLayout.addView(this.h, zdf.e(-1, -1, v18.D1));
        qs9 qs9Var = new qs9(context, new View.OnClickListener(this) { // from class: gs9
            public final /* synthetic */ it9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                it9 it9Var = this.b;
                switch (b2) {
                    case 0:
                        ys9 ys9Var = it9Var.d;
                        if (it9Var.p0() || !TextUtils.isEmpty(ys9Var.c)) {
                            ys9Var.j();
                        } else {
                            ys9Var.t = ys9Var.g();
                            ys9Var.u = ys9Var.h();
                            ys9Var.v = true;
                        }
                        it9Var.j0();
                        break;
                    default:
                        ys9 ys9Var2 = it9Var.d;
                        if (ys9Var2.o()) {
                            ys9Var2.u(true, true, true);
                        } else {
                            ys9Var2.u(true, false, false);
                        }
                        it9Var.L0();
                        break;
                }
            }
        }, this.resourceProvider);
        this.w = qs9Var;
        this.x = false;
        qs9Var.setAlpha(0.0f);
        this.w.setScaleX(0.95f);
        this.w.setScaleY(0.95f);
        this.w.setVisibility(8);
        frameLayout.addView(this.w, zdf.e(-1, -1, v18.D1));
        ys9 ys9Var = this.d;
        final byte b2 = 1;
        if (ys9Var.e.isEmpty() && !ys9Var.z && ys9Var.A) {
            K0(true);
        }
        View view = new View(context);
        this.n = view;
        frameLayout.addView(view, zdf.e(-1, 0, 48));
        baseSimpleGlass.j(frameLayout, this.h, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        m55 m55Var = new m55(this, baseSimpleGlass, this.resourceProvider, this.L);
        this.y = m55Var;
        this.simpleActionBar.addView(m55Var.g, zdf.e(-2, 58, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(cm.M(4.0f), 0, cm.M(15.0f), 0);
        linearLayout.setOrientation(0);
        ck2 ck2Var = new ck2(24, this.resourceProvider, context);
        this.s = ck2Var;
        ck2Var.b(j6c.b7, j6c.d7, j6c.e7);
        ck2Var.setDrawUnchecked(true);
        ck2Var.a(ys9Var.o(), false);
        ck2Var.setDrawBackgroundAsArc(10);
        ck2Var.setTranslationX(cm.M(4.0f));
        ck2Var.setScaleX(0.8f);
        ck2Var.setScaleY(0.8f);
        linearLayout.addView(ck2Var, zdf.r(26, 26, 16));
        TextView textView = new TextView(context);
        m7c.X(textView, j6c.A6, this.resourceProvider);
        xv2.q(14.0f, 1, 2131749342, textView, null);
        linearLayout.addView(textView, zdf.t(-2, -2, 16, 9, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        View view3 = this.r;
        hn0 c = baseSimpleGlass.c.c(view3, null, false);
        c.q(pfe.l(this.resourceProvider));
        c.r(cm.M(8.0f));
        c.s(cm.M(20.0f));
        view3.setBackground(c);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: gs9
            public final /* synthetic */ it9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b22 = b2;
                it9 it9Var = this.b;
                switch (b22) {
                    case 0:
                        ys9 ys9Var2 = it9Var.d;
                        if (it9Var.p0() || !TextUtils.isEmpty(ys9Var2.c)) {
                            ys9Var2.j();
                        } else {
                            ys9Var2.t = ys9Var2.g();
                            ys9Var2.u = ys9Var2.h();
                            ys9Var2.v = true;
                        }
                        it9Var.j0();
                        break;
                    default:
                        ys9 ys9Var22 = it9Var.d;
                        if (ys9Var22.o()) {
                            ys9Var22.u(true, true, true);
                        } else {
                            ys9Var22.u(true, false, false);
                        }
                        it9Var.L0();
                        break;
                }
            }
        });
        this.r.addView(linearLayout, zdf.c(-1.0f, -2));
        nkf.b(this.r, 0.04f, 1.5f);
        frameLayout.addView(this.r, zdf.e(-2, 56, 81));
        if (!ys9Var.g() || (!ys9Var.h() && !ys9Var.f())) {
            this.r.setVisibility(8);
        }
        int i = this.y.a;
        int M = cm.M(7.0f) - i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cm.M(83.0f) + (i << 1), 48);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        frameLayout.addView(this.y.h, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 48);
        layoutParams2.rightMargin = M;
        layoutParams2.leftMargin = M;
        frameLayout.addView(this.y.i, layoutParams2);
        jr4 jr4Var = new jr4(getParentActivity());
        this.I = jr4Var;
        frameLayout.addView(jr4Var, zdf.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        L0();
        return frameLayout;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        m55 m55Var = this.y;
        if (m55Var != null) {
            if (i == v18.B3) {
                m55Var.k();
            } else if (i == v18.I3) {
                L0();
            }
        }
    }

    public final void g0(Uri uri) {
        ys9 ys9Var = this.d;
        ys9Var.D = true;
        HashSet u0 = u0(uri.getQueryParameter("collection"));
        if (!u0.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList o0 = o0();
            int size = o0.size();
            int i = 0;
            while (i < size) {
                Object obj = o0.get(i);
                i++;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                String str = starGift.title;
                if (str != null && u0.contains(t0(str))) {
                    arrayList.add(Long.valueOf(starGift.id));
                }
            }
            int f = ep7.s1(this.currentAccount).q4.w.f();
            while (arrayList.size() > f) {
                nk4.v(1, arrayList);
            }
            if (!arrayList.isEmpty()) {
                ys9Var.t(arrayList);
            }
        }
        String queryParameter = uri.getQueryParameter("sort");
        if ("date".equals(queryParameter)) {
            ys9Var.w(xs9.d);
        } else if ("price_asc".equals(queryParameter)) {
            ys9Var.w(xs9.b);
        } else if ("price_desc".equals(queryParameter)) {
            ys9Var.w(xs9.c);
        } else if ("number".equals(queryParameter)) {
            ys9Var.w(xs9.e);
        }
        String queryParameter2 = uri.getQueryParameter("currency");
        if ("stars".equals(queryParameter2)) {
            ys9Var.u(true, false, false);
        } else if ("all".equals(queryParameter2)) {
            ys9Var.u(true, true, true);
        }
        HashSet u02 = u0(uri.getQueryParameter("model"));
        HashSet u03 = u0(uri.getQueryParameter("backdrop"));
        HashSet u04 = u0(uri.getQueryParameter("symbol"));
        e29 e29Var = new e29(u02, u03, u04, false, (byte) 3);
        if (!u02.isEmpty() || !u03.isEmpty() || !u04.isEmpty()) {
            this.R = e29Var;
        }
        ys9Var.D = false;
        if (ys9Var.E) {
            ys9Var.r();
        }
    }

    public final boolean h0(TL_stars.StarGiftAttribute starGiftAttribute) {
        boolean z;
        boolean z2;
        boolean z3 = starGiftAttribute instanceof TL_stars.starGiftAttributeModel;
        ys9 ys9Var = this.d;
        int i = 0;
        if (z3) {
            TLRPC.Document document = ((TL_stars.starGiftAttributeModel) starGiftAttribute).document;
            if (document != null) {
                ArrayList arrayList = ys9Var.h;
                int size = arrayList.size();
                z2 = false;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    TLRPC.Document document2 = ((TL_stars.starGiftAttributeModel) obj).document;
                    z2 |= document2 != null && document2.id == document.id;
                }
            } else {
                z2 = false;
            }
            if (!z2) {
                return false;
            }
            ArrayList arrayList2 = ys9Var.h;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                TLRPC.Document document3 = ((TL_stars.starGiftAttributeModel) obj2).document;
                if (document3 != null) {
                    long j = document3.id;
                    if (j != document.id) {
                        ys9Var.l.add(Long.valueOf(j));
                    }
                }
            }
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            int i3 = ((TL_stars.starGiftAttributeBackdrop) starGiftAttribute).backdrop_id;
            ArrayList arrayList3 = ys9Var.i;
            int size3 = arrayList3.size();
            boolean z4 = false;
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                z4 |= ((TL_stars.starGiftAttributeBackdrop) obj3).backdrop_id == i3;
            }
            if (!z4) {
                return false;
            }
            ArrayList arrayList4 = ys9Var.i;
            int size4 = arrayList4.size();
            while (i < size4) {
                Object obj4 = arrayList4.get(i);
                i++;
                int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                if (i5 != i3) {
                    ys9Var.m.add(Integer.valueOf(i5));
                }
            }
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributePattern)) {
                return false;
            }
            TLRPC.Document document4 = ((TL_stars.starGiftAttributePattern) starGiftAttribute).document;
            if (document4 != null) {
                ArrayList arrayList5 = ys9Var.j;
                int size5 = arrayList5.size();
                z = false;
                int i6 = 0;
                while (i6 < size5) {
                    Object obj5 = arrayList5.get(i6);
                    i6++;
                    TLRPC.Document document5 = ((TL_stars.starGiftAttributePattern) obj5).document;
                    z |= document5 != null && document5.id == document4.id;
                }
            } else {
                z = false;
            }
            if (!z) {
                return false;
            }
            ArrayList arrayList6 = ys9Var.j;
            int size6 = arrayList6.size();
            while (i < size6) {
                Object obj6 = arrayList6.get(i);
                i++;
                TLRPC.Document document6 = ((TL_stars.starGiftAttributePattern) obj6).document;
                if (document6 != null) {
                    long j2 = document6.id;
                    if (j2 != document4.id) {
                        ys9Var.n.add(Long.valueOf(j2));
                    }
                }
            }
        }
        ys9Var.r();
        return true;
    }

    public final void i0() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            getConnectionsManager().cancelRequest(((Integer) obj).intValue(), true);
        }
        arrayList.clear();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return (getLastStoryViewer() == null || getLastStoryViewer().K0) && lq2.h(getThemedColor(j6c.U6)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.P = null;
        this.R = null;
        m55 m55Var = this.y;
        if (m55Var != null) {
            m55Var.j();
        }
        ys9 ys9Var = this.d;
        ys9Var.l.clear();
        ys9Var.m.clear();
        ys9Var.n.clear();
        HashSet hashSet = new HashSet(ys9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(ys9Var.c);
        ys9Var.v(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            ys9Var.t(arrayList2);
        } else if (isEmpty) {
            ys9Var.r();
        }
        L0();
    }

    public final ArrayList k0() {
        ArrayList arrayList = new ArrayList();
        ArrayList o0 = o0();
        int size = o0.size();
        int i = 0;
        while (i < size) {
            Object obj = o0.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            y45 y45Var = new y45();
            y45Var.a = starGift.id;
            y45Var.b = starGift.title;
            y45Var.d = starGift.getDocument();
            y45Var.c = (int) starGift.availability_resale;
            y45Var.h = H0(starGift.resell_min_stars);
            y45Var.j = starGift.is_new;
            arrayList.add(y45Var);
        }
        return arrayList;
    }

    public final void m0(ArrayList arrayList) {
        ys9 ys9Var = this.d;
        ArrayList arrayList2 = ys9Var.e;
        ArrayList arrayList3 = ys9Var.e;
        int size = arrayList2.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(n75.i(0, (TL_stars.TL_starGiftUnique) obj, false, false, false, true, false));
        }
        if (ys9Var.z || !ys9Var.A) {
            zqc q = zqc.q(-1, 34);
            q.v = 1;
            arrayList.add(q);
            zqc q2 = zqc.q(-2, 34);
            q2.v = 1;
            arrayList.add(q2);
            zqc q3 = zqc.q(-3, 34);
            q3.v = 1;
            arrayList.add(q3);
            if (arrayList3.isEmpty()) {
                zqc q4 = zqc.q(-4, 34);
                q4.v = 1;
                arrayList.add(q4);
                zqc q5 = zqc.q(-5, 34);
                q5.v = 1;
                arrayList.add(q5);
                zqc q6 = zqc.q(-6, 34);
                q6.v = 1;
                arrayList.add(q6);
                zqc q7 = zqc.q(-7, 34);
                q7.v = 1;
                arrayList.add(q7);
                zqc q8 = zqc.q(-8, 34);
                q8.v = 1;
                arrayList.add(q8);
                zqc q9 = zqc.q(-9, 34);
                q9.v = 1;
                arrayList.add(q9);
                zqc q10 = zqc.q(-10, 34);
                q10.v = 1;
                arrayList.add(q10);
                zqc q11 = zqc.q(-11, 34);
                q11.v = 1;
                arrayList.add(q11);
                zqc q12 = zqc.q(-12, 34);
                q12.v = 1;
                arrayList.add(q12);
                zqc q13 = zqc.q(-13, 34);
                q13.v = 1;
                arrayList.add(q13);
                zqc q14 = zqc.q(-14, 34);
                q14.v = 1;
                arrayList.add(q14);
                zqc q15 = zqc.q(-15, 34);
                q15.v = 1;
                arrayList.add(q15);
            }
        } else if (ys9Var.g > 0 && !arrayList3.isEmpty()) {
            if (this.T == null) {
                mi6 mi6Var = new mi6(getParentActivity(), null);
                this.T = mi6Var;
                m7c.X(mi6Var, j6c.u6, this.resourceProvider);
                m7c.G(this.T, j6c.Rc, this.resourceProvider);
                this.T.setTextSize(1, 14.0f);
                this.T.setGravity(17);
                this.T.setPadding(cm.M(48.0f), cm.M(20.0f), cm.M(48.0f), cm.M(20.0f));
            }
            this.T.setText(I0(false));
            arrayList.add(zqc.j(-16, this.T));
        }
        qs9 qs9Var = this.w;
        if (qs9Var != null) {
            qs9Var.setUnlisted(ys9Var.g > 0 ? I0(true) : null);
        }
        if (arrayList.isEmpty() && !ys9Var.z) {
            z = true;
        }
        K0(z);
    }

    public final int n0() {
        ys9 ys9Var = this.d;
        return ys9Var.q.hashCode() + ((ys9Var.p.hashCode() + ((ys9Var.o.hashCode() + ((ys9Var.j.size() + ((ys9Var.i.size() + (ys9Var.h.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final ArrayList o0() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        ArrayList arrayList2 = afb.v(this.currentAccount, false).H;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && (starGift.availability_resale > 0 || this.d.k(starGift.id))) {
                arrayList.add(starGift);
            }
        }
        Collections.sort(arrayList, new ku7((byte) 19));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        m55 m55Var = this.y;
        if (m55Var == null || !m55Var.m.hasFocus()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        m55 m55Var2 = this.y;
        if (!m55Var2.m.hasFocus()) {
            return false;
        }
        cm.w1(m55Var2.m);
        m55Var2.g();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, v18.B3);
        getNotificationCenter().a(this, v18.I3);
        afb.v(this.currentAccount, false).m();
        afb.v(this.currentAccount, true).m();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.d.i();
        i0();
        this.M = null;
        this.P = null;
        this.R = null;
        this.S = true;
        getNotificationCenter().n(this, v18.B3);
        getNotificationCenter().n(this, v18.I3);
        m55 m55Var = this.y;
        if (m55Var != null) {
            cm.r(m55Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar != null && z2bVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, cm.m);
        }
        this.J = i2;
        this.K = Math.max(i4, cm.n);
        if (this.h == null) {
            return;
        }
        int M = cm.M(83.0f) + zh0.h(this.J);
        int i5 = -zh0.g(this.J);
        int i6 = -zh0.g(this.K);
        cm.y3(this.h, cm.M(8.67f), i5, cm.M(8.67f), i6);
        this.h.setPadding(0, (cm.M(10.0f) + M) - i5, 0, (cm.M(56.0f) + this.K) - i6);
        cm.y3(this.w, 0, M, 0, 0);
        cm.y3(this.r, 0, 0, 0, this.K);
        J0();
    }

    public final boolean p0() {
        ys9 ys9Var = this.d;
        HashSet hashSet = new HashSet(ys9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        return (hashSet.equals(new HashSet(arrayList)) && ys9Var.l.isEmpty() && ys9Var.m.isEmpty() && ys9Var.n.isEmpty()) ? false : true;
    }

    public final boolean q0() {
        int M0;
        ys9 ys9Var = this.d;
        return (ys9Var.z || ys9Var.A || !(this.h.getLayoutManager() instanceof ug6) || (M0 = ((ug6) this.h.getLayoutManager()).M0()) == -1 || M0 < ys9Var.e.size() - 1) ? false : true;
    }

    public final void r0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == ztc.h(this.currentAccount).e()) {
            this.d.s(tL_starGiftUnique);
            d51 b0 = d51.b0(this);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = on6.M0(2131752862, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            w41 O = b0.O(document, M0, on6.a0(null, null, 2131752863, ny6.k(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
            this.I.c(true);
            return;
        }
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        js9 js9Var = new js9(bundle, tL_starGiftUnique, j);
        aw5 aw5Var = this.parentLayout;
        if (aw5Var == null || !((ActionBarLayout) aw5Var).b) {
            presentFragment(js9Var, true, z);
        } else {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof jz0) && z) {
                ((jz0) dialog).P0 = true;
            }
            finishFragment();
            e S = LaunchActivity.S();
            if (S != null) {
                S.presentFragment(js9Var, false, z);
            }
        }
        yvc yvcVar = this.f;
        if (yvcVar != null) {
            yvcVar.a(Boolean.valueOf(z));
        }
    }

    public final void s0(HashSet hashSet) {
        ys9 ys9Var = this.d;
        if (hashSet.equals(new HashSet(ys9Var.b))) {
            return;
        }
        this.P = null;
        this.R = null;
        ArrayList o0 = o0();
        ArrayList arrayList = new ArrayList();
        int size = o0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = o0.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if (hashSet.contains(Long.valueOf(starGift.id))) {
                arrayList.add(Long.valueOf(starGift.id));
            }
        }
        if (o0.size() > 1 && arrayList.size() == o0.size()) {
            arrayList.clear();
        }
        int f = ep7.s1(this.currentAccount).q4.w.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                nk4.v(1, arrayList);
            }
            d51.b0(this).Q(R.raw.chats_infotip, 36, on6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!ys9Var.b.contains(l)) {
                this.y.x.H0(longValue);
            }
        }
        ys9Var.t(arrayList);
        L0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(zqc zqcVar) {
        Object obj = zqcVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            pcb pcbVar = new pcb(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            pcbVar.n2();
            pcbVar.g2 = this.e;
            pcbVar.Q2 = new cs9(this);
            m55 m55Var = this.y;
            if (m55Var != null) {
                m55Var.i(m55Var.m.getText().toString().trim());
            }
            pcbVar.j2(tL_starGiftUnique.slug, tL_starGiftUnique, this.d);
            pcbVar.O2 = new cs9(this);
            showDialog(pcbVar);
        }
    }

    public final void x0(int i) {
        boolean z = i == 2;
        c55 c55Var = new c55(getParentActivity(), i, on6.M0(z ? 2131749374 : 2131749355, null), on6.M0(z ? 2131749652 : 2131749649, null), z ? D0() : F0(), new va((byte) 6, this, z), this.resourceProvider);
        w37 w37Var = new w37((Object) this, z, (Object) c55Var, (byte) 18);
        w37Var.run();
        G0(c55Var, w37Var);
    }

    public final void y0() {
        c55 c55Var = new c55(getParentActivity(), 0, on6.M0(2131749659, null), on6.M0(2131745440, null), new HashSet(this.d.b), new ds9(this, (byte) 1), this.resourceProvider);
        int f = ep7.s1(this.currentAccount).q4.w.f();
        String H = on6.H(',', "Gift2ResaleCollectionsLimit", f);
        c55Var.q1 = Math.max(1, f);
        c55Var.r1 = H;
        c55Var.D0(k0());
        G0(c55Var, new of9(this, c55Var, (byte) 18));
    }

    public it9(long j, String str, long j2, f6c f6cVar) {
        super(null);
        this.L = new is9(this);
        this.O = new ArrayList();
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = f6cVar;
        ys9 ys9Var = new ys9(this.currentAccount, j2, new ds9(this, (byte) 2));
        this.d = ys9Var;
        ys9Var.q(false);
    }
}
