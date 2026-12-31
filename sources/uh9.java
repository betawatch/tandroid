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
import java.util.Iterator;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class uh9 extends e implements ss7 {
    public static final ArrayList T = new ArrayList();
    public float H;
    public zl4 I;
    public int J;
    public int K;
    public final g88 L;
    public e49 M;
    public int N;
    public c27 O;
    public Uri P;
    public boolean Q;
    public boolean R;
    public aa6 S;
    public final long a;
    public final long b;
    public final String c;
    public final kh9 d;
    public boolean e;
    public yjf f;
    public za h;
    public View n;
    public FrameLayout r;
    public xg2 s;
    public bh9 w;
    public boolean x;
    public xz4 y;

    public uh9(int i, long j) {
        super(null);
        this.L = new g88(this, (byte) 14);
        setCurrentAccount(i);
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        kh9 kh9Var = new kh9(this.currentAccount, 0L, new pg9(this, (byte) 0));
        this.d = kh9Var;
        kh9Var.b.clear();
        kh9Var.q();
        kh9Var.r(false);
    }

    public static String q0(String str) {
        return str.replace('_', ' ').trim().toLowerCase(Locale.ROOT);
    }

    public static HashSet r0(String str) {
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                String q0 = q0(str2);
                if (!q0.isEmpty()) {
                    hashSet.add(q0);
                }
            }
        }
        return hashSet;
    }

    public static void t0(int i, nxc nxcVar) {
        if (TextUtils.isEmpty(nxcVar.slug)) {
            return;
        }
        boolean p = mz7.p(nxcVar);
        ArrayList arrayList = T;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            WeakReference weakReference = (WeakReference) obj;
            kh9 kh9Var = (kh9) weakReference.get();
            if (kh9Var == null) {
                arrayList.remove(weakReference);
            } else {
                ArrayList arrayList3 = kh9Var.b;
                ArrayList arrayList4 = kh9Var.e;
                if (kh9Var.a == i && (arrayList3.isEmpty() || arrayList3.contains(Long.valueOf(nxcVar.gift_id)))) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList4.size()) {
                            nxc nxcVar2 = (nxc) arrayList4.get(i3);
                            if (!nxcVar.slug.equals(nxcVar2.slug)) {
                                i3++;
                            } else if (mz7.p(nxcVar2)) {
                                if (p) {
                                    arrayList4.set(i3, nxcVar);
                                    yjf yjfVar = kh9Var.d;
                                    if (yjfVar != null) {
                                        yjfVar.a(Boolean.FALSE);
                                    }
                                } else {
                                    kh9Var.t(nxcVar2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final CharSequence A0(boolean z) {
        return TextUtils.concat(rf6.H(',', z ? "GiftUnlistedOnly" : "GiftUnlistedMore", this.d.g), " ", pm.I2(pm.m2(rf6.M0(2131749252, null), new nv8(this, (byte) 25)), true));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0() {
        float f;
        h05 h05Var;
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (this.h == null || this.y == null) {
            return;
        }
        int h = (xh0.h(this.J) - this.J) - ((a.getCurrentActionBarHeight() - pm.M(46.0f)) / 2);
        cc9 layoutManager = this.h.getLayoutManager();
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
            int round = Math.round(xh0.h(this.J) - max);
            this.y.h.setTranslationY(round - i3);
            int M = pm.M(83.0f) + round;
            this.y.i.setTranslationY((pm.M(7.0f) + M) - i3);
            xz4 xz4Var = this.y;
            int M2 = pm.M(7.0f);
            h05Var = xz4Var.i;
            if (h05Var.getVisibility() == 0) {
                float alpha = h05Var.getAlpha();
                float f3 = M2;
                float f4 = h05Var.s;
                if (f4 < 0.0f) {
                    f4 = h05Var.getHeight();
                }
                i2 = Math.round(((f3 + f4) - (xz4Var.a << 1)) * alpha);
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
        int round2 = Math.round(xh0.h(this.J) - max2);
        this.y.h.setTranslationY(round2 - i32);
        int M3 = pm.M(83.0f) + round2;
        this.y.i.setTranslationY((pm.M(7.0f) + M3) - i32);
        xz4 xz4Var2 = this.y;
        int M22 = pm.M(7.0f);
        h05Var = xz4Var2.i;
        if (h05Var.getVisibility() == 0) {
        }
        i = M3 + i2;
        layoutParams = this.n.getLayoutParams();
        if (layoutParams.height == i) {
        }
    }

    public final void C0(boolean z) {
        bh9 bh9Var = this.w;
        if (bh9Var == null || this.x == z) {
            return;
        }
        this.x = z;
        bh9Var.setVisibility(0);
        this.w.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.95f).scaleY(z ? 1.0f : 0.95f).setInterpolator(t43.h).setDuration(320L).setListener(new bt8((Object) this, (byte) 11)).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0240  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0() {
        String str;
        HashSet hashSet;
        String str2;
        HashSet y0;
        kh9 kh9Var;
        String str3;
        HashSet hashSet2;
        String str4;
        xz4 xz4Var;
        boolean z;
        poa poaVar = this.simpleActionBar;
        kh9 kh9Var2 = this.d;
        if (poaVar != null) {
            int i = kh9Var2.f;
            if (i <= 0) {
                poaVar.setSubtitle(kh9Var2.A ? null : rf6.M0(2131749873, null));
            } else {
                ArrayList arrayList = kh9Var2.b;
                ArrayList arrayList2 = l0b.v(this.currentAccount, false).H;
                int size = arrayList2.size();
                long j = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    fwc fwcVar = (fwc) obj;
                    if (arrayList.isEmpty() || arrayList.contains(Long.valueOf(fwcVar.id))) {
                        j += fwcVar.availability_resale;
                    }
                }
                long j2 = i;
                this.simpleActionBar.setSubtitle(j > j2 ? rf6.a0(null, null, 2131749609, rf6.E(j2, ','), rf6.S(null, (int) Math.min(j, 2147483647L))) : rf6.a0(null, null, 2131749610, rf6.E(j2, ',')));
            }
        }
        xg2 xg2Var = this.s;
        if (xg2Var != null) {
            xg2Var.a(kh9Var2.p(), true);
        }
        xz4 xz4Var2 = this.y;
        if (xz4Var2 == null) {
            return;
        }
        jh9 jh9Var = kh9Var2.s;
        int i3 = (jh9Var == jh9.b || jh9Var == jh9.c) ? R.drawable.mini_gift_sorting_price : jh9Var == jh9.e ? R.drawable.mini_gift_sorting_num : R.drawable.mini_gift_sorting_date;
        String M0 = rf6.M0(jh9Var.a, null);
        ((ImageView) xz4Var2.r.c).setImageResource(i3);
        ((f05) xz4Var2.r.d).setText(M0);
        ArrayList arrayList3 = kh9Var2.b;
        String M02 = rf6.M0(2131749894, null);
        int size2 = arrayList3.size();
        if (arrayList3.size() == 1) {
            long longValue = ((Long) arrayList3.get(0)).longValue();
            ArrayList arrayList4 = l0b.v(this.currentAccount, false).H;
            int size3 = arrayList4.size();
            int i4 = 0;
            while (true) {
                if (i4 < size3) {
                    Object obj2 = arrayList4.get(i4);
                    i4++;
                    fwc fwcVar2 = (fwc) obj2;
                    if (fwcVar2.id == longValue && !TextUtils.isEmpty(fwcVar2.title)) {
                        str = fwcVar2.title;
                        break;
                    }
                } else if (longValue == this.b) {
                    str = this.c;
                }
            }
            String d = xz4.d(M02, size2, str, "Gift2ResaleFilterCollections");
            hashSet = new HashSet(kh9Var2.m);
            if (hashSet.size() != 1) {
                long longValue2 = ((Long) hashSet.iterator().next()).longValue();
                ArrayList arrayList5 = kh9Var2.h;
                int size4 = arrayList5.size();
                int i5 = 0;
                str2 = null;
                while (i5 < size4) {
                    Object obj3 = arrayList5.get(i5);
                    i5++;
                    vwc vwcVar = (vwc) obj3;
                    TLRPC.Document document = vwcVar.document;
                    kh9 kh9Var3 = kh9Var2;
                    if (document != null && document.id == longValue2) {
                        str2 = vwcVar.name;
                    }
                    kh9Var2 = kh9Var3;
                }
            } else {
                str2 = null;
            }
            kh9 kh9Var4 = kh9Var2;
            String d2 = xz4.d(rf6.M0(2131749890, null), hashSet.size(), str2, "Gift2ResaleFilterModels");
            y0 = y0();
            if (y0.size() != 1) {
                long longValue3 = ((Long) y0.iterator().next()).longValue();
                kh9Var = kh9Var4;
                ArrayList arrayList6 = kh9Var.i;
                int size5 = arrayList6.size();
                int i6 = 0;
                str3 = null;
                while (i6 < size5) {
                    Object obj4 = arrayList6.get(i6);
                    i6++;
                    twc twcVar = (twc) obj4;
                    if (twcVar.backdrop_id == longValue3) {
                        str3 = twcVar.name;
                    }
                }
            } else {
                kh9Var = kh9Var4;
                str3 = null;
            }
            String d3 = xz4.d(rf6.M0(2131749898, null), y0.size(), str3, "Gift2ResaleFilterBackdrops");
            hashSet2 = new HashSet(kh9Var.o);
            if (hashSet2.size() != 1) {
                long longValue4 = ((Long) hashSet2.iterator().next()).longValue();
                ArrayList arrayList7 = kh9Var.j;
                int size6 = arrayList7.size();
                str4 = null;
                int i7 = 0;
                while (i7 < size6) {
                    Object obj5 = arrayList7.get(i7);
                    i7++;
                    zwc zwcVar = (zwc) obj5;
                    TLRPC.Document document2 = zwcVar.document;
                    if (document2 != null && document2.id == longValue4) {
                        str4 = zwcVar.name;
                    }
                }
            } else {
                str4 = null;
            }
            String d4 = xz4.d(rf6.M0(2131749886, null), hashSet2.size(), str4, "Gift2ResaleFilterSymbols");
            xz4 xz4Var3 = this.y;
            ((f05) xz4Var3.s.d).setText(d);
            ((f05) xz4Var3.t.d).setText(d2);
            ((f05) xz4Var3.u.d).setText(d3);
            ((f05) xz4Var3.v.d).setText(d4);
            xz4Var = this.y;
            boolean n = kh9Var.n();
            z = !n;
            tz4 tz4Var = xz4Var.h;
            if (xz4Var.E != z) {
                xz4Var.E = z;
                ValueAnimator valueAnimator = xz4Var.F;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f = xz4Var.w.b;
                float f2 = !n ? 1.0f : 0.0f;
                if (tz4Var.isLaidOut() && tz4Var.isAttachedToWindow()) {
                    xz4Var.w.setVisibility(0);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    xz4Var.F = ofFloat;
                    ofFloat.addUpdateListener(new hy1(xz4Var, f, f2, (byte) 4));
                    ofFloat.addListener(new qg4((Object) xz4Var, (byte) 6));
                    ofFloat.setDuration(!n ? 300L : 180L);
                    ofFloat.setInterpolator(!n ? t43.h : t43.g);
                    ofFloat.start();
                } else {
                    xz4Var.w.a(f2);
                    xz4Var.w.setVisibility(!n ? 0 : 8);
                }
            }
            xz4 xz4Var4 = this.y;
            xz4Var4.D = m0();
            xz4Var4.l();
        }
        str = null;
        String d5 = xz4.d(M02, size2, str, "Gift2ResaleFilterCollections");
        hashSet = new HashSet(kh9Var2.m);
        if (hashSet.size() != 1) {
        }
        kh9 kh9Var42 = kh9Var2;
        String d22 = xz4.d(rf6.M0(2131749890, null), hashSet.size(), str2, "Gift2ResaleFilterModels");
        y0 = y0();
        if (y0.size() != 1) {
        }
        String d32 = xz4.d(rf6.M0(2131749898, null), y0.size(), str3, "Gift2ResaleFilterBackdrops");
        hashSet2 = new HashSet(kh9Var.o);
        if (hashSet2.size() != 1) {
        }
        String d42 = xz4.d(rf6.M0(2131749886, null), hashSet2.size(), str4, "Gift2ResaleFilterSymbols");
        xz4 xz4Var32 = this.y;
        ((f05) xz4Var32.s.d).setText(d5);
        ((f05) xz4Var32.t.d).setText(d22);
        ((f05) xz4Var32.u.d).setText(d32);
        ((f05) xz4Var32.v.d).setText(d42);
        xz4Var = this.y;
        boolean n2 = kh9Var.n();
        z = !n2;
        tz4 tz4Var2 = xz4Var.h;
        if (xz4Var.E != z) {
        }
        xz4 xz4Var42 = this.y;
        xz4Var42.D = m0();
        xz4Var42.l();
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [tg9] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 13));
        this.simpleActionBar.setTitle(rf6.M0(2131742448, null));
        final byte b = 0;
        l0b.v(this.currentAccount, false).U();
        FrameLayout frameLayout = new FrameLayout(context);
        bwe.h(ave.U6, getResourceProvider(), frameLayout);
        this.fragmentView = frameLayout;
        xh0 baseSimpleGlass = getBaseSimpleGlass();
        za zaVar = new za((e) this, (e) this, (rjf) new un8(this, (byte) 10), (wjf) new sg9(this), (xjf) new h58(this, (byte) 27), (byte) 4);
        this.h = zaVar;
        zaVar.j3.r = false;
        zaVar.setSpanCount(3);
        this.h.i(new di3((byte) 11));
        this.h.l(new q87(this, (byte) 17));
        frameLayout.addView(this.h, g2i.e(-1, -1, ws7.D1));
        bh9 bh9Var = new bh9(context, new View.OnClickListener(this) { // from class: tg9
            public final /* synthetic */ uh9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                uh9 uh9Var = this.b;
                switch (b2) {
                    case 0:
                        kh9 kh9Var = uh9Var.d;
                        if (uh9Var.m0() || !TextUtils.isEmpty(kh9Var.c)) {
                            kh9Var.j();
                        } else {
                            kh9Var.u = kh9Var.g();
                            kh9Var.v = kh9Var.h();
                            kh9Var.w = true;
                        }
                        uh9Var.f0();
                        break;
                    default:
                        kh9 kh9Var2 = uh9Var.d;
                        if (kh9Var2.p()) {
                            kh9Var2.v(true, true, true);
                        } else {
                            kh9Var2.v(true, false, false);
                        }
                        uh9Var.D0();
                        break;
                }
            }
        }, this.resourceProvider);
        this.w = bh9Var;
        this.x = false;
        bh9Var.setAlpha(0.0f);
        this.w.setScaleX(0.95f);
        this.w.setScaleY(0.95f);
        this.w.setVisibility(8);
        frameLayout.addView(this.w, g2i.e(-1, -1, ws7.D1));
        kh9 kh9Var = this.d;
        final byte b2 = 1;
        if (kh9Var.e.isEmpty() && !kh9Var.A && kh9Var.B) {
            C0(true);
        }
        View view = new View(context);
        this.n = view;
        frameLayout.addView(view, g2i.e(-1, 0, 48));
        baseSimpleGlass.j(frameLayout, this.h, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        xz4 xz4Var = new xz4(this, baseSimpleGlass, this.resourceProvider, this.L);
        this.y = xz4Var;
        this.simpleActionBar.addView(xz4Var.g, g2i.e(-2, 58, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(pm.M(4.0f), 0, pm.M(15.0f), 0);
        linearLayout.setOrientation(0);
        xg2 xg2Var = new xg2(24, this.resourceProvider, context);
        this.s = xg2Var;
        xg2Var.b(ave.b7, ave.d7, ave.e7);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(kh9Var.p(), false);
        xg2Var.setDrawBackgroundAsArc(10);
        xg2Var.setTranslationX(pm.M(4.0f));
        xg2Var.setScaleX(0.8f);
        xg2Var.setScaleY(0.8f);
        linearLayout.addView(xg2Var, g2i.r(26, 26, 16));
        TextView textView = new TextView(context);
        bwe.X(textView, ave.A6, this.resourceProvider);
        os2.q(14.0f, 1, 2131749299, textView, null);
        linearLayout.addView(textView, g2i.t(-2, -2, 16, 9, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        View view3 = this.r;
        cn0 c = baseSimpleGlass.c.c(view3, null, false);
        c.q(u3h.m(this.resourceProvider));
        c.r(pm.M(8.0f));
        c.s(pm.M(20.0f));
        view3.setBackground(c);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: tg9
            public final /* synthetic */ uh9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b22 = b2;
                uh9 uh9Var = this.b;
                switch (b22) {
                    case 0:
                        kh9 kh9Var2 = uh9Var.d;
                        if (uh9Var.m0() || !TextUtils.isEmpty(kh9Var2.c)) {
                            kh9Var2.j();
                        } else {
                            kh9Var2.u = kh9Var2.g();
                            kh9Var2.v = kh9Var2.h();
                            kh9Var2.w = true;
                        }
                        uh9Var.f0();
                        break;
                    default:
                        kh9 kh9Var22 = uh9Var.d;
                        if (kh9Var22.p()) {
                            kh9Var22.v(true, true, true);
                        } else {
                            kh9Var22.v(true, false, false);
                        }
                        uh9Var.D0();
                        break;
                }
            }
        });
        this.r.addView(linearLayout, g2i.c(-1.0f, -2));
        u8i.b(this.r, 0.04f, 1.5f);
        frameLayout.addView(this.r, g2i.e(-2, 56, 81));
        if (!kh9Var.g() || (!kh9Var.h() && !kh9Var.f())) {
            this.r.setVisibility(8);
        }
        int i = this.y.a;
        int M = pm.M(7.0f) - i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pm.M(83.0f) + (i << 1), 48);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        frameLayout.addView(this.y.h, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 48);
        layoutParams2.rightMargin = M;
        layoutParams2.leftMargin = M;
        frameLayout.addView(this.y.i, layoutParams2);
        zl4 zl4Var = new zl4(getParentActivity());
        this.I = zl4Var;
        frameLayout.addView(zl4Var, g2i.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        D0();
        return frameLayout;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.L3;
        if (i == i3 && this.P != null && !l0b.v(this.currentAccount, false).H.isEmpty()) {
            Uri uri = this.P;
            this.P = null;
            e0(uri);
        }
        xz4 xz4Var = this.y;
        if (xz4Var != null) {
            if (i == ws7.E3) {
                xz4Var.k();
            } else if (i == i3) {
                D0();
            }
        }
    }

    public final void e0(Uri uri) {
        HashSet r0 = r0(uri.getQueryParameter("collection"));
        if (!r0.isEmpty() && l0b.v(this.currentAccount, false).H.isEmpty()) {
            this.P = uri;
            return;
        }
        kh9 kh9Var = this.d;
        kh9Var.E = true;
        if (!r0.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList l0 = l0();
            int size = l0.size();
            int i = 0;
            while (i < size) {
                Object obj = l0.get(i);
                i++;
                fwc fwcVar = (fwc) obj;
                String str = fwcVar.title;
                if (str != null && r0.contains(q0(str))) {
                    arrayList.add(Long.valueOf(fwcVar.id));
                }
            }
            int f = gg7.w1(this.currentAccount).r4.x.f();
            while (arrayList.size() > f) {
                of4.w(1, arrayList);
            }
            if (!arrayList.isEmpty()) {
                kh9Var.u(arrayList);
            }
        }
        String queryParameter = uri.getQueryParameter("sort");
        if ("date".equals(queryParameter)) {
            kh9Var.x(jh9.d);
        } else if ("price_asc".equals(queryParameter)) {
            kh9Var.x(jh9.b);
        } else if ("price_desc".equals(queryParameter)) {
            kh9Var.x(jh9.c);
        } else if ("number".equals(queryParameter)) {
            kh9Var.x(jh9.e);
        }
        String queryParameter2 = uri.getQueryParameter("currency");
        if ("stars".equals(queryParameter2)) {
            kh9Var.v(true, false, false);
        } else if ("all".equals(queryParameter2)) {
            kh9Var.v(true, true, true);
        }
        HashSet r02 = r0(uri.getQueryParameter("model"));
        HashSet r03 = r0(uri.getQueryParameter("backdrop"));
        HashSet r04 = r0(uri.getQueryParameter("symbol"));
        c27 c27Var = new c27(r02, r03, r04, false, (byte) 11);
        if (!r02.isEmpty() || !r03.isEmpty() || !r04.isEmpty()) {
            this.O = c27Var;
        }
        kh9Var.E = false;
        if (kh9Var.F) {
            kh9Var.s();
        }
    }

    public final void f0() {
        this.O = null;
        xz4 xz4Var = this.y;
        if (xz4Var != null) {
            xz4Var.j();
        }
        kh9 kh9Var = this.d;
        kh9Var.m.clear();
        kh9Var.n.clear();
        kh9Var.o.clear();
        HashSet hashSet = new HashSet(kh9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(kh9Var.c);
        kh9Var.w(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            kh9Var.u(arrayList2);
        } else if (isEmpty) {
            kh9Var.s();
        }
        D0();
    }

    public final ArrayList i0() {
        ArrayList arrayList = new ArrayList();
        ArrayList l0 = l0();
        int size = l0.size();
        int i = 0;
        while (i < size) {
            Object obj = l0.get(i);
            i++;
            fwc fwcVar = (fwc) obj;
            kz4 kz4Var = new kz4();
            kz4Var.a = fwcVar.id;
            kz4Var.b = fwcVar.title;
            kz4Var.d = fwcVar;
            kz4Var.e = roe.b(fwcVar);
            kz4Var.c = (int) fwcVar.availability_resale;
            long j = fwcVar.resell_min_stars;
            double d = -1.0d;
            if (j > 0) {
                double c = wk.h(j, xk.a).e(xk.b).c();
                if (c > 0.0d) {
                    d = c;
                }
            }
            kz4Var.i = d;
            kz4Var.k = fwcVar.is_new;
            arrayList.add(kz4Var);
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return (getLastStoryViewer() == null || getLastStoryViewer().K0) && en2.h(getThemedColor(ave.U6)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(ArrayList arrayList) {
        kh9 kh9Var = this.d;
        ArrayList arrayList2 = kh9Var.e;
        ArrayList arrayList3 = kh9Var.e;
        int size = arrayList2.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            arrayList.add(w15.i(0, (nxc) obj, false, false, false, true, false));
        }
        if (kh9Var.A || !kh9Var.B) {
            aff q = aff.q(-1, 34);
            q.v = 1;
            arrayList.add(q);
            aff q2 = aff.q(-2, 34);
            q2.v = 1;
            arrayList.add(q2);
            aff q3 = aff.q(-3, 34);
            q3.v = 1;
            arrayList.add(q3);
            if (arrayList3.isEmpty()) {
                aff q4 = aff.q(-4, 34);
                q4.v = 1;
                arrayList.add(q4);
                aff q5 = aff.q(-5, 34);
                q5.v = 1;
                arrayList.add(q5);
                aff q6 = aff.q(-6, 34);
                q6.v = 1;
                arrayList.add(q6);
                aff q7 = aff.q(-7, 34);
                q7.v = 1;
                arrayList.add(q7);
                aff q8 = aff.q(-8, 34);
                q8.v = 1;
                arrayList.add(q8);
                aff q9 = aff.q(-9, 34);
                q9.v = 1;
                arrayList.add(q9);
                aff q10 = aff.q(-10, 34);
                q10.v = 1;
                arrayList.add(q10);
                aff q11 = aff.q(-11, 34);
                q11.v = 1;
                arrayList.add(q11);
                aff q12 = aff.q(-12, 34);
                q12.v = 1;
                arrayList.add(q12);
                aff q13 = aff.q(-13, 34);
                q13.v = 1;
                arrayList.add(q13);
                aff q14 = aff.q(-14, 34);
                q14.v = 1;
                arrayList.add(q14);
                aff q15 = aff.q(-15, 34);
                q15.v = 1;
                arrayList.add(q15);
            }
        } else if (kh9Var.g > 0 && !arrayList3.isEmpty()) {
            if (this.S == null) {
                aa6 aa6Var = new aa6(getParentActivity(), null);
                this.S = aa6Var;
                bwe.X(aa6Var, ave.u6, this.resourceProvider);
                bwe.G(this.S, ave.Rc, this.resourceProvider);
                this.S.setTextSize(1, 14.0f);
                this.S.setGravity(17);
                this.S.setPadding(pm.M(48.0f), pm.M(20.0f), pm.M(48.0f), pm.M(20.0f));
            }
            this.S.setText(A0(false));
            arrayList.add(aff.j(-16, this.S));
        }
        bh9 bh9Var = this.w;
        if (bh9Var != null) {
            bh9Var.setUnlisted(kh9Var.g > 0 ? A0(true) : null);
        }
        if (arrayList.isEmpty() && !kh9Var.A) {
            z = true;
        }
        C0(z);
    }

    public final int k0() {
        kh9 kh9Var = this.d;
        return kh9Var.r.hashCode() + ((kh9Var.q.hashCode() + ((kh9Var.p.hashCode() + ((kh9Var.j.size() + ((kh9Var.i.size() + (kh9Var.h.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final ArrayList l0() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        ArrayList arrayList2 = l0b.v(this.currentAccount, false).H;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            fwc fwcVar = (fwc) obj;
            if (fwcVar instanceof mxc) {
                if (fwcVar.availability_resale <= 0) {
                    if (this.d.b.contains(Long.valueOf(fwcVar.id))) {
                    }
                }
                arrayList.add(fwcVar);
            }
        }
        Collections.sort(arrayList, new eh7((byte) 25));
        return arrayList;
    }

    public final boolean m0() {
        kh9 kh9Var = this.d;
        HashSet hashSet = new HashSet(kh9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        return (hashSet.equals(new HashSet(arrayList)) && kh9Var.m.isEmpty() && kh9Var.n.isEmpty() && kh9Var.o.isEmpty()) ? false : true;
    }

    public final boolean n0() {
        int M0;
        kh9 kh9Var = this.d;
        return (kh9Var.A || kh9Var.B || !(this.h.getLayoutManager() instanceof l86) || (M0 = ((l86) this.h.getLayoutManager()).M0()) == -1 || M0 < kh9Var.e.size() - 1) ? false : true;
    }

    public final void o0(nxc nxcVar, long j, boolean z) {
        if (j == zhf.h(this.currentAccount).e()) {
            this.d.t(nxcVar);
            j41 b0 = j41.b0(this);
            TLRPC.Document b = roe.b(nxcVar);
            String M0 = rf6.M0(2131752830, null);
            StringBuilder sb = new StringBuilder();
            sb.append(nxcVar.title);
            sb.append(" #");
            c41 O = b0.O(b, M0, rf6.a0(null, null, 2131752831, zo6.m(nxcVar.num, ',', sb)));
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
        ug9 ug9Var = new ug9(bundle, nxcVar, j);
        fo5 fo5Var = this.parentLayout;
        if (fo5Var == null || !((ActionBarLayout) fo5Var).b) {
            presentFragment(ug9Var, true, z);
        } else {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof sy0) && z) {
                ((sy0) dialog).P0 = true;
            }
            finishFragment();
            e T2 = LaunchActivity.T();
            if (T2 != null) {
                T2.presentFragment(ug9Var, false, z);
            }
        }
        yjf yjfVar = this.f;
        if (yjfVar != null) {
            yjfVar.a(Boolean.valueOf(z));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        xz4 xz4Var = this.y;
        if (xz4Var == null || !xz4Var.m.hasFocus()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        xz4 xz4Var2 = this.y;
        if (!xz4Var2.m.hasFocus()) {
            return false;
        }
        pm.x1(xz4Var2.m);
        xz4Var2.g();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, ws7.E3);
        getNotificationCenter().a(this, ws7.L3);
        l0b.v(this.currentAccount, false).m();
        l0b.v(this.currentAccount, true).m();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.d.i();
        this.M = null;
        this.O = null;
        this.Q = true;
        getNotificationCenter().n(this, ws7.E3);
        getNotificationCenter().n(this, ws7.L3);
        xz4 xz4Var = this.y;
        if (xz4Var != null) {
            pm.r(xz4Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        poa poaVar = this.simpleActionBar;
        if (poaVar != null && poaVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, pm.m);
        }
        this.J = i2;
        this.K = Math.max(i4, pm.n);
        if (this.h == null) {
            return;
        }
        int M = pm.M(83.0f) + xh0.h(this.J);
        int i5 = -xh0.g(this.J);
        int i6 = -xh0.g(this.K);
        pm.A3(this.h, pm.M(8.67f), i5, pm.M(8.67f), i6);
        this.h.setPadding(0, (pm.M(10.0f) + M) - i5, 0, (pm.M(56.0f) + this.K) - i6);
        FrameLayout frameLayout = this.r;
        pm.A3(this.w, 0, M, 0, this.K + (frameLayout != null && frameLayout.getVisibility() == 0 ? pm.M(48.0f) : 0));
        pm.A3(this.r, 0, 0, 0, this.K);
        B0();
    }

    public final void p0(HashSet hashSet) {
        kh9 kh9Var = this.d;
        if (hashSet.equals(new HashSet(kh9Var.b))) {
            return;
        }
        this.O = null;
        ArrayList l0 = l0();
        ArrayList arrayList = new ArrayList();
        int size = l0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = l0.get(i2);
            i2++;
            fwc fwcVar = (fwc) obj;
            if (hashSet.contains(Long.valueOf(fwcVar.id))) {
                arrayList.add(Long.valueOf(fwcVar.id));
            }
        }
        if (l0.size() > 1 && arrayList.size() == l0.size()) {
            arrayList.clear();
        }
        int f = gg7.w1(this.currentAccount).r4.x.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                of4.w(1, arrayList);
            }
            j41.b0(this).Q(R.raw.chats_infotip, 36, rf6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!kh9Var.b.contains(l)) {
                this.y.x.a(longValue);
            }
        }
        kh9Var.u(arrayList);
        D0();
    }

    public final void s0(aff affVar) {
        Object obj = affVar.H;
        if (obj instanceof nxc) {
            nxc nxcVar = (nxc) obj;
            zxa zxaVar = new zxa(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            zxaVar.r2();
            zxaVar.g2 = this.e;
            zxaVar.Q2 = new sg9(this);
            xz4 xz4Var = this.y;
            if (xz4Var != null) {
                xz4Var.i(xz4Var.m.getText().toString().trim());
            }
            zxaVar.p2(nxcVar.slug, nxcVar, this.d);
            zxaVar.O2 = new sg9(this);
            showDialog(zxaVar);
        }
    }

    public final void u0(int i) {
        boolean z = i == 2;
        nz4 nz4Var = new nz4(getParentActivity(), i, rf6.M0(z ? 2131749331 : 2131749312, null), rf6.M0(z ? 2131749605 : 2131749602, null), z ? y0() : new HashSet(this.d.o), new va(this, z, (byte) 6), this.resourceProvider);
        pv6 pv6Var = new pv6((Object) this, z, (Object) nz4Var, (byte) 18);
        pv6Var.run();
        z0(nz4Var, pv6Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        nz4 nz4Var = new nz4(getParentActivity(), 0, rf6.M0(2131749612, null), rf6.M0(2131745365, null), new HashSet(this.d.b), new pg9(this, (byte) 2), this.resourceProvider);
        int f = gg7.w1(this.currentAccount).r4.x.f();
        String H = rf6.H(',', "Gift2ResaleCollectionsLimit", f);
        nz4Var.o1 = Math.max(1, f);
        nz4Var.p1 = H;
        nz4Var.C0(i0());
        z0(nz4Var, new qg9(this, nz4Var, (byte) 1));
    }

    public final void w0() {
        kh9 kh9Var = this.d;
        if (kh9Var.n()) {
            os2.v(null, 2131749608, j41.b0(this), R.raw.info, 36);
            return;
        }
        ((Long) kh9Var.b.get(0)).getClass();
        nz4 nz4Var = new nz4(getParentActivity(), 1, rf6.M0(2131749314, null), rf6.M0(2131749603, null), new HashSet(kh9Var.m), new pg9(this, (byte) 1), this.resourceProvider);
        qg9 qg9Var = new qg9(this, nz4Var, (byte) 0);
        qg9Var.run();
        z0(nz4Var, qg9Var);
    }

    public final void x0() {
        if (getParentActivity() == null) {
            return;
        }
        xz4 xz4Var = this.y;
        if (xz4Var != null) {
            xz4Var.i(xz4Var.m.getText().toString().trim());
        }
        new ugf(getParentActivity(), this.currentAccount, this.a, this.d, this.resourceProvider).show();
    }

    public final HashSet y0() {
        HashSet hashSet = new HashSet();
        Iterator it = this.d.n.iterator();
        while (it.hasNext()) {
            hashSet.add(Long.valueOf(((Integer) it.next()).intValue()));
        }
        return hashSet;
    }

    public final void z0(nz4 nz4Var, Runnable runnable) {
        uz4 uz4Var;
        this.N = k0();
        e49 e49Var = new e49(nz4Var, runnable, (byte) 24);
        this.M = e49Var;
        xz4 xz4Var = this.y;
        e49 e49Var2 = new e49(this, e49Var, (byte) 25);
        sca scaVar = xz4Var.G;
        xz4Var.G = null;
        final hh4 hh4Var = new hh4(scaVar, e49Var2, (byte) 21);
        final byte b = 1;
        nz4Var.T0 = true;
        final byte b2 = 0;
        nz4Var.J0 = new DialogInterface.OnDismissListener() { // from class: rz4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b3 = b2;
                hh4 hh4Var2 = hh4Var;
                switch (b3) {
                    case 0:
                        hh4Var2.run();
                        break;
                    default:
                        hh4Var2.run();
                        break;
                }
            }
        };
        if (xz4Var.b.showDialog(nz4Var, new DialogInterface.OnDismissListener() { // from class: rz4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b3 = b;
                hh4 hh4Var2 = hh4Var;
                switch (b3) {
                    case 0:
                        hh4Var2.run();
                        break;
                    default:
                        hh4Var2.run();
                        break;
                }
            }
        }) == null) {
            if (this.M == e49Var) {
                this.M = null;
            }
        } else {
            if (scaVar == null || (uz4Var = (uz4) scaVar.e) == null) {
                return;
            }
            uz4Var.b(true);
        }
    }

    public uh9(long j, String str, long j2, wue wueVar) {
        super(null);
        this.L = new g88(this, (byte) 14);
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = wueVar;
        kh9 kh9Var = new kh9(this.currentAccount, j2, new pg9(this, (byte) 0));
        this.d = kh9Var;
        kh9Var.r(false);
    }
}
