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
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class uu9 extends e implements a38 {
    public static final ArrayList V = new ArrayList();
    public float H;
    public hs4 I;
    public int J;
    public int K;
    public final st9 L;
    public wg9 M;
    public int N;
    public TL_stars.StarGiftAttribute O;
    public long P;
    public sh8 Q;
    public Uri R;
    public boolean S;
    public boolean T;
    public pj6 U;
    public final long a;
    public final long b;
    public final String c;
    public final ju9 d;
    public boolean e;
    public qhe f;
    public za h;
    public View n;
    public FrameLayout r;
    public wk2 s;
    public au9 w;
    public boolean x;
    public n65 y;

    public uu9(int i, long j) {
        super(null);
        this.L = new st9(this);
        setCurrentAccount(i);
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        ju9 ju9Var = new ju9(this.currentAccount, 0L, new nt9(this, (byte) 0));
        this.d = ju9Var;
        ju9Var.b.clear();
        ju9Var.p();
        ju9Var.q(false);
    }

    public static String s0(String str) {
        return str.replace('_', ' ').trim().toLowerCase(Locale.ROOT);
    }

    public static HashSet t0(String str) {
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                String s0 = s0(str2);
                if (!s0.isEmpty()) {
                    hashSet.add(s0);
                }
            }
        }
        return hashSet;
    }

    public static void v0(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        boolean p = u98.p(tL_starGiftUnique);
        ArrayList arrayList = V;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            WeakReference weakReference = (WeakReference) obj;
            ju9 ju9Var = (ju9) weakReference.get();
            if (ju9Var == null) {
                arrayList.remove(weakReference);
            } else {
                ArrayList arrayList3 = ju9Var.e;
                if (ju9Var.a == i && (ju9Var.b.isEmpty() || ju9Var.k(tL_starGiftUnique.gift_id))) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList3.size()) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList3.get(i3);
                            if (!tL_starGiftUnique.slug.equals(tL_starGiftUnique2.slug)) {
                                i3++;
                            } else if (u98.p(tL_starGiftUnique2)) {
                                if (p) {
                                    arrayList3.set(i3, tL_starGiftUnique);
                                    qhe qheVar = ju9Var.d;
                                    if (qheVar != null) {
                                        qheVar.a(Boolean.FALSE);
                                    }
                                } else {
                                    ju9Var.s(tL_starGiftUnique2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final HashSet A0() {
        HashSet hashSet = new HashSet();
        ju9 ju9Var = this.d;
        if (!ju9Var.m.isEmpty()) {
            ArrayList arrayList = ju9Var.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!ju9Var.m.contains(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id))) {
                    hashSet.add(Long.valueOf(r4.backdrop_id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet B0() {
        HashSet hashSet = new HashSet();
        ju9 ju9Var = this.d;
        if (!ju9Var.l.isEmpty()) {
            ArrayList arrayList = ju9Var.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                TLRPC.Document document = stargiftattributemodel.document;
                if (document != null && !ju9Var.l.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributemodel.document.id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet C0() {
        HashSet hashSet = new HashSet();
        ju9 ju9Var = this.d;
        if (!ju9Var.n.isEmpty()) {
            ArrayList arrayList = ju9Var.j;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null && !ju9Var.n.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributepattern.document.id));
                }
            }
        }
        return hashSet;
    }

    public final void D0(d65 d65Var, Runnable runnable) {
        k65 k65Var;
        this.N = m0();
        wg9 wg9Var = new wg9(d65Var, runnable, (byte) 22);
        this.M = wg9Var;
        n65 n65Var = this.y;
        wg9 wg9Var2 = new wg9(this, wg9Var, (byte) 23);
        t5f t5fVar = n65Var.G;
        n65Var.G = null;
        final en4 en4Var = new en4(t5fVar, wg9Var2, (byte) 21);
        final byte b = 1;
        d65Var.T0 = true;
        final byte b2 = 0;
        d65Var.J0 = new DialogInterface.OnDismissListener() { // from class: h65
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b3 = b2;
                en4 en4Var2 = en4Var;
                switch (b3) {
                    case 0:
                        en4Var2.run();
                        break;
                    default:
                        en4Var2.run();
                        break;
                }
            }
        };
        if (n65Var.b.showDialog(d65Var, new DialogInterface.OnDismissListener() { // from class: h65
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b3 = b;
                en4 en4Var2 = en4Var;
                switch (b3) {
                    case 0:
                        en4Var2.run();
                        break;
                    default:
                        en4Var2.run();
                        break;
                }
            }
        }) == null) {
            if (this.M == wg9Var) {
                this.M = null;
            }
        } else {
            if (t5fVar == null || (k65Var = (k65) t5fVar.e) == null) {
                return;
            }
            k65Var.b(true);
        }
    }

    public final CharSequence E0(boolean z) {
        return TextUtils.concat(qo6.H(',', z ? "GiftUnlistedOnly" : "GiftUnlistedMore", this.d.g), " ", an.I2(an.m2(qo6.M0(2131749252, null), new d99(this, (byte) 23)), true));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void F0() {
        float f;
        x65 x65Var;
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (this.h == null || this.y == null) {
            return;
        }
        int h = (wi0.h(this.J) - this.J) - ((a.getCurrentActionBarHeight() - an.M(46.0f)) / 2);
        ap9 layoutManager = this.h.getLayoutManager();
        int i2 = 0;
        View m = layoutManager == null ? null : layoutManager.m(0);
        if (this.h.j3.H.size() != 0) {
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
            int round = Math.round(wi0.h(this.J) - max);
            this.y.h.setTranslationY(round - i3);
            int M = an.M(83.0f) + round;
            this.y.i.setTranslationY((an.M(7.0f) + M) - i3);
            n65 n65Var = this.y;
            int M2 = an.M(7.0f);
            x65Var = n65Var.i;
            if (x65Var.getVisibility() == 0) {
                float alpha = x65Var.getAlpha();
                float f3 = M2;
                float f4 = x65Var.s;
                if (f4 < 0.0f) {
                    f4 = x65Var.getHeight();
                }
                i2 = Math.round(((f3 + f4) - (n65Var.a << 1)) * alpha);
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
        int round2 = Math.round(wi0.h(this.J) - max2);
        this.y.h.setTranslationY(round2 - i32);
        int M3 = an.M(83.0f) + round2;
        this.y.i.setTranslationY((an.M(7.0f) + M3) - i32);
        n65 n65Var2 = this.y;
        int M22 = an.M(7.0f);
        x65Var = n65Var2.i;
        if (x65Var.getVisibility() == 0) {
        }
        i = M3 + i2;
        layoutParams = this.n.getLayoutParams();
        if (layoutParams.height == i) {
        }
    }

    public final void G0(boolean z) {
        au9 au9Var = this.w;
        if (au9Var == null || this.x == z) {
            return;
        }
        this.x = z;
        au9Var.setVisibility(0);
        this.w.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.95f).scaleY(z ? 1.0f : 0.95f).setInterpolator(d93.h).setDuration(320L).setListener(new e59((Object) this, (byte) 10)).start();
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
    public final void H0() {
        String str;
        HashSet B0;
        String str2;
        HashSet A0;
        ju9 ju9Var;
        String str3;
        HashSet C0;
        String str4;
        n65 n65Var;
        boolean z;
        n4b n4bVar = this.simpleActionBar;
        ju9 ju9Var2 = this.d;
        if (n4bVar != null) {
            int i = ju9Var2.f;
            if (i <= 0) {
                n4bVar.setSubtitle(ju9Var2.z ? null : qo6.M0(2131749873, null));
            } else {
                ArrayList arrayList = ju9Var2.b;
                ArrayList arrayList2 = sgb.v(this.currentAccount, false).H;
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
                this.simpleActionBar.setSubtitle(j > j2 ? qo6.a0(null, null, 2131749609, qo6.E(j2, ','), qo6.S(null, (int) Math.min(j, 2147483647L))) : qo6.a0(null, null, 2131749610, qo6.E(j2, ',')));
            }
        }
        wk2 wk2Var = this.s;
        if (wk2Var != null) {
            wk2Var.a(ju9Var2.o(), true);
        }
        n65 n65Var2 = this.y;
        if (n65Var2 == null) {
            return;
        }
        iu9 iu9Var = ju9Var2.r;
        int i3 = (iu9Var == iu9.b || iu9Var == iu9.c) ? R.drawable.mini_gift_sorting_price : iu9Var == iu9.e ? R.drawable.mini_gift_sorting_num : R.drawable.mini_gift_sorting_date;
        String M0 = qo6.M0(iu9Var.a, null);
        ((ImageView) n65Var2.r.c).setImageResource(i3);
        ((v65) n65Var2.r.d).setText(M0);
        ArrayList arrayList3 = ju9Var2.b;
        String M02 = qo6.M0(2131749894, null);
        int size2 = arrayList3.size();
        if (arrayList3.size() == 1) {
            long longValue = ((Long) arrayList3.get(0)).longValue();
            ArrayList arrayList4 = sgb.v(this.currentAccount, false).H;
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
            String d = n65.d(M02, size2, str, "Gift2ResaleFilterCollections");
            B0 = B0();
            if (B0.size() != 1) {
                long longValue2 = ((Long) B0.iterator().next()).longValue();
                ArrayList arrayList5 = ju9Var2.h;
                int size4 = arrayList5.size();
                int i5 = 0;
                str2 = null;
                while (i5 < size4) {
                    Object obj3 = arrayList5.get(i5);
                    i5++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                    TLRPC.Document document = stargiftattributemodel.document;
                    ju9 ju9Var3 = ju9Var2;
                    if (document != null && document.id == longValue2) {
                        str2 = stargiftattributemodel.name;
                    }
                    ju9Var2 = ju9Var3;
                }
            } else {
                str2 = null;
            }
            ju9 ju9Var4 = ju9Var2;
            String d2 = n65.d(qo6.M0(2131749890, null), B0.size(), str2, "Gift2ResaleFilterModels");
            A0 = A0();
            if (A0.size() != 1) {
                long longValue3 = ((Long) A0.iterator().next()).longValue();
                ju9Var = ju9Var4;
                ArrayList arrayList6 = ju9Var.i;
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
                ju9Var = ju9Var4;
                str3 = null;
            }
            String d3 = n65.d(qo6.M0(2131749898, null), A0.size(), str3, "Gift2ResaleFilterBackdrops");
            C0 = C0();
            if (C0.size() != 1) {
                long longValue4 = ((Long) C0.iterator().next()).longValue();
                ArrayList arrayList7 = ju9Var.j;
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
            String d4 = n65.d(qo6.M0(2131749886, null), C0.size(), str4, "Gift2ResaleFilterSymbols");
            n65 n65Var3 = this.y;
            ((v65) n65Var3.s.d).setText(d);
            ((v65) n65Var3.t.d).setText(d2);
            ((v65) n65Var3.u.d).setText(d3);
            ((v65) n65Var3.v.d).setText(d4);
            n65Var = this.y;
            boolean m = ju9Var.m();
            z = !m;
            j65 j65Var = n65Var.h;
            if (n65Var.E != z) {
                n65Var.E = z;
                ValueAnimator valueAnimator = n65Var.F;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f = n65Var.w.b;
                float f2 = !m ? 1.0f : 0.0f;
                if (j65Var.isLaidOut() && j65Var.isAttachedToWindow()) {
                    n65Var.w.setVisibility(0);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    n65Var.F = ofFloat;
                    ofFloat.addUpdateListener(new d12(n65Var, f, f2, (byte) 4));
                    ofFloat.addListener(new jo4((Object) n65Var, (byte) 5));
                    ofFloat.setDuration(!m ? 300L : 180L);
                    ofFloat.setInterpolator(!m ? d93.h : d93.g);
                    ofFloat.start();
                } else {
                    n65Var.w.a(f2);
                    n65Var.w.setVisibility(!m ? 0 : 8);
                }
            }
            n65 n65Var4 = this.y;
            n65Var4.D = o0();
            n65Var4.l();
        }
        str = null;
        String d5 = n65.d(M02, size2, str, "Gift2ResaleFilterCollections");
        B0 = B0();
        if (B0.size() != 1) {
        }
        ju9 ju9Var42 = ju9Var2;
        String d22 = n65.d(qo6.M0(2131749890, null), B0.size(), str2, "Gift2ResaleFilterModels");
        A0 = A0();
        if (A0.size() != 1) {
        }
        String d32 = n65.d(qo6.M0(2131749898, null), A0.size(), str3, "Gift2ResaleFilterBackdrops");
        C0 = C0();
        if (C0.size() != 1) {
        }
        String d42 = n65.d(qo6.M0(2131749886, null), C0.size(), str4, "Gift2ResaleFilterSymbols");
        n65 n65Var32 = this.y;
        ((v65) n65Var32.s.d).setText(d5);
        ((v65) n65Var32.t.d).setText(d22);
        ((v65) n65Var32.u.d).setText(d32);
        ((v65) n65Var32.v.d).setText(d42);
        n65Var = this.y;
        boolean m2 = ju9Var.m();
        z = !m2;
        j65 j65Var2 = n65Var.h;
        if (n65Var.E != z) {
        }
        n65 n65Var42 = this.y;
        n65Var42.D = o0();
        n65Var42.l();
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [rt9] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 9));
        this.simpleActionBar.setTitle(qo6.M0(2131742485, null));
        final byte b = 0;
        sgb.v(this.currentAccount, false).U();
        FrameLayout frameLayout = new FrameLayout(context);
        qsd.h(ord.U6, getResourceProvider(), frameLayout);
        this.fragmentView = frameLayout;
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        byte b2 = 10;
        za zaVar = new za((e) this, (e) this, (jhe) new hz8(this, b2), (ohe) new qt9(this), (phe) new lf8(this, (byte) 28), (byte) 4);
        this.h = zaVar;
        zaVar.j3.r = false;
        zaVar.setSpanCount(3);
        this.h.i(new rm3(b2));
        this.h.l(new bk7(this, (byte) 15));
        frameLayout.addView(this.h, tzg.e(-1, -1, e38.D1));
        au9 au9Var = new au9(context, new View.OnClickListener(this) { // from class: rt9
            public final /* synthetic */ uu9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                uu9 uu9Var = this.b;
                switch (b3) {
                    case 0:
                        ju9 ju9Var = uu9Var.d;
                        if (uu9Var.o0() || !TextUtils.isEmpty(ju9Var.c)) {
                            ju9Var.j();
                        } else {
                            ju9Var.t = ju9Var.g();
                            ju9Var.u = ju9Var.h();
                            ju9Var.v = true;
                        }
                        uu9Var.j0();
                        break;
                    default:
                        ju9 ju9Var2 = uu9Var.d;
                        if (ju9Var2.o()) {
                            ju9Var2.u(true, true, true);
                        } else {
                            ju9Var2.u(true, false, false);
                        }
                        uu9Var.H0();
                        break;
                }
            }
        }, this.resourceProvider);
        this.w = au9Var;
        this.x = false;
        au9Var.setAlpha(0.0f);
        this.w.setScaleX(0.95f);
        this.w.setScaleY(0.95f);
        this.w.setVisibility(8);
        frameLayout.addView(this.w, tzg.e(-1, -1, e38.D1));
        ju9 ju9Var = this.d;
        final byte b3 = 1;
        if (ju9Var.e.isEmpty() && !ju9Var.z && ju9Var.A) {
            G0(true);
        }
        View view = new View(context);
        this.n = view;
        frameLayout.addView(view, tzg.e(-1, 0, 48));
        baseSimpleGlass.j(frameLayout, this.h, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        n65 n65Var = new n65(this, baseSimpleGlass, this.resourceProvider, this.L);
        this.y = n65Var;
        this.simpleActionBar.addView(n65Var.g, tzg.e(-2, 58, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(an.M(4.0f), 0, an.M(15.0f), 0);
        linearLayout.setOrientation(0);
        wk2 wk2Var = new wk2(24, this.resourceProvider, context);
        this.s = wk2Var;
        wk2Var.b(ord.b7, ord.d7, ord.e7);
        wk2Var.setDrawUnchecked(true);
        wk2Var.a(ju9Var.o(), false);
        wk2Var.setDrawBackgroundAsArc(10);
        wk2Var.setTranslationX(an.M(4.0f));
        wk2Var.setScaleX(0.8f);
        wk2Var.setScaleY(0.8f);
        linearLayout.addView(wk2Var, tzg.r(26, 26, 16));
        TextView textView = new TextView(context);
        qsd.X(textView, ord.A6, this.resourceProvider);
        sw2.q(14.0f, 1, 2131749299, textView, null);
        linearLayout.addView(textView, tzg.t(-2, -2, 16, 9, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        View view3 = this.r;
        eo0 c = baseSimpleGlass.c.c(view3, null, false);
        c.q(r1g.m(this.resourceProvider));
        c.r(an.M(8.0f));
        c.s(an.M(20.0f));
        view3.setBackground(c);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: rt9
            public final /* synthetic */ uu9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b32 = b3;
                uu9 uu9Var = this.b;
                switch (b32) {
                    case 0:
                        ju9 ju9Var2 = uu9Var.d;
                        if (uu9Var.o0() || !TextUtils.isEmpty(ju9Var2.c)) {
                            ju9Var2.j();
                        } else {
                            ju9Var2.t = ju9Var2.g();
                            ju9Var2.u = ju9Var2.h();
                            ju9Var2.v = true;
                        }
                        uu9Var.j0();
                        break;
                    default:
                        ju9 ju9Var22 = uu9Var.d;
                        if (ju9Var22.o()) {
                            ju9Var22.u(true, true, true);
                        } else {
                            ju9Var22.u(true, false, false);
                        }
                        uu9Var.H0();
                        break;
                }
            }
        });
        this.r.addView(linearLayout, tzg.c(-1.0f, -2));
        m6h.b(this.r, 0.04f, 1.5f);
        frameLayout.addView(this.r, tzg.e(-2, 56, 81));
        if (!ju9Var.g() || (!ju9Var.h() && !ju9Var.f())) {
            this.r.setVisibility(8);
        }
        int i = this.y.a;
        int M = an.M(7.0f) - i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, an.M(83.0f) + (i << 1), 48);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        frameLayout.addView(this.y.h, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 48);
        layoutParams2.rightMargin = M;
        layoutParams2.leftMargin = M;
        frameLayout.addView(this.y.i, layoutParams2);
        hs4 hs4Var = new hs4(getParentActivity());
        this.I = hs4Var;
        frameLayout.addView(hs4Var, tzg.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        H0();
        return frameLayout;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.L3;
        if (i == i3 && this.R != null && !sgb.v(this.currentAccount, false).H.isEmpty()) {
            Uri uri = this.R;
            this.R = null;
            h0(uri);
        }
        n65 n65Var = this.y;
        if (n65Var != null) {
            if (i == e38.E3) {
                n65Var.k();
            } else if (i == i3) {
                H0();
            }
        }
    }

    public final void h0(Uri uri) {
        HashSet t0 = t0(uri.getQueryParameter("collection"));
        if (!t0.isEmpty() && sgb.v(this.currentAccount, false).H.isEmpty()) {
            this.R = uri;
            return;
        }
        ju9 ju9Var = this.d;
        ju9Var.D = true;
        if (!t0.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList n0 = n0();
            int size = n0.size();
            int i = 0;
            while (i < size) {
                Object obj = n0.get(i);
                i++;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                String str = starGift.title;
                if (str != null && t0.contains(s0(str))) {
                    arrayList.add(Long.valueOf(starGift.id));
                }
            }
            int f = kq7.w1(this.currentAccount).r4.x.f();
            while (arrayList.size() > f) {
                kl4.v(1, arrayList);
            }
            if (!arrayList.isEmpty()) {
                ju9Var.t(arrayList);
            }
        }
        String queryParameter = uri.getQueryParameter("sort");
        if ("date".equals(queryParameter)) {
            ju9Var.w(iu9.d);
        } else if ("price_asc".equals(queryParameter)) {
            ju9Var.w(iu9.b);
        } else if ("price_desc".equals(queryParameter)) {
            ju9Var.w(iu9.c);
        } else if ("number".equals(queryParameter)) {
            ju9Var.w(iu9.e);
        }
        String queryParameter2 = uri.getQueryParameter("currency");
        if ("stars".equals(queryParameter2)) {
            ju9Var.u(true, false, false);
        } else if ("all".equals(queryParameter2)) {
            ju9Var.u(true, true, true);
        }
        HashSet t02 = t0(uri.getQueryParameter("model"));
        HashSet t03 = t0(uri.getQueryParameter("backdrop"));
        HashSet t04 = t0(uri.getQueryParameter("symbol"));
        sh8 sh8Var = new sh8(t02, t03, t04, false, (byte) 4);
        if (!t02.isEmpty() || !t03.isEmpty() || !t04.isEmpty()) {
            this.Q = sh8Var;
        }
        ju9Var.D = false;
        if (ju9Var.E) {
            ju9Var.r();
        }
    }

    public final boolean i0(TL_stars.StarGiftAttribute starGiftAttribute) {
        boolean z;
        boolean z2;
        boolean z3 = starGiftAttribute instanceof TL_stars.starGiftAttributeModel;
        ju9 ju9Var = this.d;
        int i = 0;
        if (z3) {
            TLRPC.Document document = ((TL_stars.starGiftAttributeModel) starGiftAttribute).document;
            if (document != null) {
                ArrayList arrayList = ju9Var.h;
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
            ArrayList arrayList2 = ju9Var.h;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                TLRPC.Document document3 = ((TL_stars.starGiftAttributeModel) obj2).document;
                if (document3 != null) {
                    long j = document3.id;
                    if (j != document.id) {
                        ju9Var.l.add(Long.valueOf(j));
                    }
                }
            }
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            int i3 = ((TL_stars.starGiftAttributeBackdrop) starGiftAttribute).backdrop_id;
            ArrayList arrayList3 = ju9Var.i;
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
            ArrayList arrayList4 = ju9Var.i;
            int size4 = arrayList4.size();
            while (i < size4) {
                Object obj4 = arrayList4.get(i);
                i++;
                int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                if (i5 != i3) {
                    ju9Var.m.add(Integer.valueOf(i5));
                }
            }
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributePattern)) {
                return false;
            }
            TLRPC.Document document4 = ((TL_stars.starGiftAttributePattern) starGiftAttribute).document;
            if (document4 != null) {
                ArrayList arrayList5 = ju9Var.j;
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
            ArrayList arrayList6 = ju9Var.j;
            int size6 = arrayList6.size();
            while (i < size6) {
                Object obj6 = arrayList6.get(i);
                i++;
                TLRPC.Document document6 = ((TL_stars.starGiftAttributePattern) obj6).document;
                if (document6 != null) {
                    long j2 = document6.id;
                    if (j2 != document4.id) {
                        ju9Var.n.add(Long.valueOf(j2));
                    }
                }
            }
        }
        ju9Var.r();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return (getLastStoryViewer() == null || getLastStoryViewer().K0) && gr2.h(getThemedColor(ord.U6)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        this.O = null;
        this.Q = null;
        n65 n65Var = this.y;
        if (n65Var != null) {
            n65Var.j();
        }
        ju9 ju9Var = this.d;
        ju9Var.l.clear();
        ju9Var.m.clear();
        ju9Var.n.clear();
        HashSet hashSet = new HashSet(ju9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(ju9Var.c);
        ju9Var.v(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            ju9Var.t(arrayList2);
        } else if (isEmpty) {
            ju9Var.r();
        }
        H0();
    }

    public final ArrayList k0() {
        ArrayList arrayList = new ArrayList();
        ArrayList n0 = n0();
        int size = n0.size();
        int i = 0;
        while (i < size) {
            Object obj = n0.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            z55 z55Var = new z55();
            z55Var.a = starGift.id;
            z55Var.b = starGift.title;
            z55Var.d = starGift;
            z55Var.e = starGift.getDocument();
            z55Var.c = (int) starGift.availability_resale;
            long j = starGift.resell_min_stars;
            double d = -1.0d;
            if (j > 0) {
                double c = hl.h(j, il.a).e(il.b).c();
                if (c > 0.0d) {
                    d = c;
                }
            }
            z55Var.i = d;
            z55Var.k = starGift.is_new;
            arrayList.add(z55Var);
        }
        return arrayList;
    }

    public final void l0(ArrayList arrayList) {
        ju9 ju9Var = this.d;
        ArrayList arrayList2 = ju9Var.e;
        ArrayList arrayList3 = ju9Var.e;
        int size = arrayList2.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(q85.i(0, (TL_stars.TL_starGiftUnique) obj, false, false, false, true, false));
        }
        if (ju9Var.z || !ju9Var.A) {
            lce q = lce.q(-1, 34);
            q.v = 1;
            arrayList.add(q);
            lce q2 = lce.q(-2, 34);
            q2.v = 1;
            arrayList.add(q2);
            lce q3 = lce.q(-3, 34);
            q3.v = 1;
            arrayList.add(q3);
            if (arrayList3.isEmpty()) {
                lce q4 = lce.q(-4, 34);
                q4.v = 1;
                arrayList.add(q4);
                lce q5 = lce.q(-5, 34);
                q5.v = 1;
                arrayList.add(q5);
                lce q6 = lce.q(-6, 34);
                q6.v = 1;
                arrayList.add(q6);
                lce q7 = lce.q(-7, 34);
                q7.v = 1;
                arrayList.add(q7);
                lce q8 = lce.q(-8, 34);
                q8.v = 1;
                arrayList.add(q8);
                lce q9 = lce.q(-9, 34);
                q9.v = 1;
                arrayList.add(q9);
                lce q10 = lce.q(-10, 34);
                q10.v = 1;
                arrayList.add(q10);
                lce q11 = lce.q(-11, 34);
                q11.v = 1;
                arrayList.add(q11);
                lce q12 = lce.q(-12, 34);
                q12.v = 1;
                arrayList.add(q12);
                lce q13 = lce.q(-13, 34);
                q13.v = 1;
                arrayList.add(q13);
                lce q14 = lce.q(-14, 34);
                q14.v = 1;
                arrayList.add(q14);
                lce q15 = lce.q(-15, 34);
                q15.v = 1;
                arrayList.add(q15);
            }
        } else if (ju9Var.g > 0 && !arrayList3.isEmpty()) {
            if (this.U == null) {
                pj6 pj6Var = new pj6(getParentActivity(), null);
                this.U = pj6Var;
                qsd.X(pj6Var, ord.u6, this.resourceProvider);
                qsd.G(this.U, ord.Rc, this.resourceProvider);
                this.U.setTextSize(1, 14.0f);
                this.U.setGravity(17);
                this.U.setPadding(an.M(48.0f), an.M(20.0f), an.M(48.0f), an.M(20.0f));
            }
            this.U.setText(E0(false));
            arrayList.add(lce.j(-16, this.U));
        }
        au9 au9Var = this.w;
        if (au9Var != null) {
            au9Var.setUnlisted(ju9Var.g > 0 ? E0(true) : null);
        }
        if (arrayList.isEmpty() && !ju9Var.z) {
            z = true;
        }
        G0(z);
    }

    public final int m0() {
        ju9 ju9Var = this.d;
        return ju9Var.q.hashCode() + ((ju9Var.p.hashCode() + ((ju9Var.o.hashCode() + ((ju9Var.j.size() + ((ju9Var.i.size() + (ju9Var.h.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final ArrayList n0() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        ArrayList arrayList2 = sgb.v(this.currentAccount, false).H;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && (starGift.availability_resale > 0 || this.d.k(starGift.id))) {
                arrayList.add(starGift);
            }
        }
        Collections.sort(arrayList, new sv7((byte) 21));
        return arrayList;
    }

    public final boolean o0() {
        ju9 ju9Var = this.d;
        HashSet hashSet = new HashSet(ju9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        return (hashSet.equals(new HashSet(arrayList)) && ju9Var.l.isEmpty() && ju9Var.m.isEmpty() && ju9Var.n.isEmpty()) ? false : true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        n65 n65Var = this.y;
        if (n65Var == null || !n65Var.m.hasFocus()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        n65 n65Var2 = this.y;
        if (!n65Var2.m.hasFocus()) {
            return false;
        }
        an.x1(n65Var2.m);
        n65Var2.g();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, e38.E3);
        getNotificationCenter().a(this, e38.L3);
        sgb.v(this.currentAccount, false).m();
        sgb.v(this.currentAccount, true).m();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.d.i();
        this.M = null;
        this.O = null;
        this.Q = null;
        this.S = true;
        getNotificationCenter().n(this, e38.E3);
        getNotificationCenter().n(this, e38.L3);
        n65 n65Var = this.y;
        if (n65Var != null) {
            an.r(n65Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar != null && n4bVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, an.m);
        }
        this.J = i2;
        this.K = Math.max(i4, an.n);
        if (this.h == null) {
            return;
        }
        int M = an.M(83.0f) + wi0.h(this.J);
        int i5 = -wi0.g(this.J);
        int i6 = -wi0.g(this.K);
        an.A3(this.h, an.M(8.67f), i5, an.M(8.67f), i6);
        this.h.setPadding(0, (an.M(10.0f) + M) - i5, 0, (an.M(56.0f) + this.K) - i6);
        FrameLayout frameLayout = this.r;
        an.A3(this.w, 0, M, 0, this.K + (frameLayout != null && frameLayout.getVisibility() == 0 ? an.M(48.0f) : 0));
        an.A3(this.r, 0, 0, 0, this.K);
        F0();
    }

    public final boolean p0() {
        int M0;
        ju9 ju9Var = this.d;
        return (ju9Var.z || ju9Var.A || !(this.h.getLayoutManager() instanceof xh6) || (M0 = ((xh6) this.h.getLayoutManager()).M0()) == -1 || M0 < ju9Var.e.size() - 1) ? false : true;
    }

    public final void q0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == mfe.h(this.currentAccount).e()) {
            this.d.s(tL_starGiftUnique);
            x51 b0 = x51.b0(this);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = qo6.M0(2131752830, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            q51 O = b0.O(document, M0, qo6.a0(null, null, 2131752831, qz6.l(tL_starGiftUnique.num, ',', sb)));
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
        tt9 tt9Var = new tt9(bundle, tL_starGiftUnique, j);
        yw5 yw5Var = this.parentLayout;
        if (yw5Var == null || !((ActionBarLayout) yw5Var).b) {
            presentFragment(tt9Var, true, z);
        } else {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof d01) && z) {
                ((d01) dialog).P0 = true;
            }
            finishFragment();
            e T = LaunchActivity.T();
            if (T != null) {
                T.presentFragment(tt9Var, false, z);
            }
        }
        qhe qheVar = this.f;
        if (qheVar != null) {
            qheVar.a(Boolean.valueOf(z));
        }
    }

    public final void r0(HashSet hashSet) {
        ju9 ju9Var = this.d;
        if (hashSet.equals(new HashSet(ju9Var.b))) {
            return;
        }
        this.O = null;
        this.Q = null;
        ArrayList n0 = n0();
        ArrayList arrayList = new ArrayList();
        int size = n0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = n0.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if (hashSet.contains(Long.valueOf(starGift.id))) {
                arrayList.add(Long.valueOf(starGift.id));
            }
        }
        if (n0.size() > 1 && arrayList.size() == n0.size()) {
            arrayList.clear();
        }
        int f = kq7.w1(this.currentAccount).r4.x.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                kl4.v(1, arrayList);
            }
            x51.b0(this).Q(R.raw.chats_infotip, 36, qo6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!ju9Var.b.contains(l)) {
                this.y.x.a(longValue);
            }
        }
        ju9Var.t(arrayList);
        H0();
    }

    public final void u0(lce lceVar) {
        Object obj = lceVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            geb gebVar = new geb(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            gebVar.q2();
            gebVar.g2 = this.e;
            gebVar.Q2 = new qt9(this);
            n65 n65Var = this.y;
            if (n65Var != null) {
                n65Var.i(n65Var.m.getText().toString().trim());
            }
            gebVar.m2(tL_starGiftUnique.slug, tL_starGiftUnique, this.d);
            gebVar.O2 = new qt9(this);
            showDialog(gebVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0(int i) {
        boolean z = i == 2;
        d65 d65Var = new d65(getParentActivity(), i, qo6.M0(z ? 2131749331 : 2131749312, null), qo6.M0(z ? 2131749605 : 2131749602, null), z ? A0() : C0(), new va((byte) 6, this, z), this.resourceProvider);
        y47 y47Var = new y47((Object) this, z, (Object) d65Var, (byte) 18);
        y47Var.run();
        D0(d65Var, y47Var);
    }

    public final void x0() {
        d65 d65Var = new d65(getParentActivity(), 0, qo6.M0(2131749612, null), qo6.M0(2131745398, null), new HashSet(this.d.b), new nt9(this, (byte) 2), this.resourceProvider);
        int f = kq7.w1(this.currentAccount).r4.x.f();
        String H = qo6.H(',', "Gift2ResaleCollectionsLimit", f);
        d65Var.o1 = Math.max(1, f);
        d65Var.p1 = H;
        d65Var.D0(k0());
        D0(d65Var, new ot9(this, d65Var, (byte) 1));
    }

    public final void y0() {
        ju9 ju9Var = this.d;
        if (ju9Var.m()) {
            sw2.v(null, 2131749608, x51.b0(this), R.raw.info, 36);
            return;
        }
        ((Long) ju9Var.b.get(0)).getClass();
        d65 d65Var = new d65(getParentActivity(), 1, qo6.M0(2131749314, null), qo6.M0(2131749603, null), B0(), new nt9(this, (byte) 1), this.resourceProvider);
        ot9 ot9Var = new ot9(this, d65Var, (byte) 0);
        ot9Var.run();
        D0(d65Var, ot9Var);
    }

    public final void z0() {
        if (getParentActivity() == null) {
            return;
        }
        n65 n65Var = this.y;
        if (n65Var != null) {
            n65Var.i(n65Var.m.getText().toString().trim());
        }
        new iee(getParentActivity(), this.currentAccount, this.a, this.d, this.resourceProvider).show();
    }

    public uu9(long j, String str, long j2, krd krdVar) {
        super(null);
        this.L = new st9(this);
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = krdVar;
        ju9 ju9Var = new ju9(this.currentAccount, j2, new nt9(this, (byte) 0));
        this.d = ju9Var;
        ju9Var.q(false);
    }
}
