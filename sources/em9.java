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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class em9 extends e implements kv7 {
    public static final ArrayList Q = new ArrayList();
    public float E;
    public on4 F;
    public int G;
    public int H;
    public final fl9 I;
    public ak9 J;
    public int K;
    public final ArrayList L;
    public TL_stars.StarGiftAttribute M;
    public long N;
    public jp3 O;
    public boolean P;
    public final long a;
    public final long b;
    public final String c;
    public final ul9 d;
    public boolean e;
    public qmc f;
    public za h;
    public View n;
    public FrameLayout r;
    public yi2 s;
    public e09 w;
    public boolean x;
    public g15 y;

    public em9(int i, long j, tl9 tl9Var) {
        super(null);
        this.I = new fl9(this);
        this.L = new ArrayList();
        setCurrentAccount(i);
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        ul9 ul9Var = new ul9(this.currentAccount, 0L, new bl9(this, (byte) 2));
        this.d = ul9Var;
        ul9Var.b.clear();
        ul9Var.q = tl9Var;
        ul9Var.p();
        ul9Var.q(false);
    }

    public static em9 f0(int i, boolean z) {
        int i2 = 0;
        a7b v = a7b.v(i, false);
        ArrayList arrayList = v.H;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && starGift.availability_resale > 0) {
                em9 em9Var = new em9(i, wkc.h(i).e(), z ? tl9.d : tl9.b);
                em9Var.e = true;
                return em9Var;
            }
        }
        v.U();
        return null;
    }

    public static String m0(String str) {
        return str.replace('_', ' ').trim().toLowerCase(Locale.ROOT);
    }

    public static HashSet n0(String str) {
        HashSet hashSet = new HashSet();
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : str.split(",")) {
                String m0 = m0(str2);
                if (!m0.isEmpty()) {
                    hashSet.add(m0);
                }
            }
        }
        return hashSet;
    }

    public static void p0(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        boolean p = s18.p(tL_starGiftUnique);
        ArrayList arrayList = Q;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            WeakReference weakReference = (WeakReference) obj;
            ul9 ul9Var = (ul9) weakReference.get();
            if (ul9Var == null) {
                arrayList.remove(weakReference);
            } else {
                ArrayList arrayList3 = ul9Var.e;
                if (ul9Var.a == i && (ul9Var.b.isEmpty() || ul9Var.k(tL_starGiftUnique.gift_id))) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList3.size()) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList3.get(i3);
                            if (!tL_starGiftUnique.slug.equals(tL_starGiftUnique2.slug)) {
                                i3++;
                            } else if (s18.p(tL_starGiftUnique2)) {
                                if (p) {
                                    arrayList3.set(i3, tL_starGiftUnique);
                                    qmc qmcVar = ul9Var.d;
                                    if (qmcVar != null) {
                                        qmcVar.a(Boolean.FALSE);
                                    }
                                } else {
                                    ul9Var.s(tL_starGiftUnique2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static Runnable s0(int i, boolean z, qmc qmcVar) {
        em9 f0 = f0(i, z);
        if (f0 != null) {
            qmcVar.a(f0);
            return new vc((byte) 10);
        }
        ov7 f = ov7.f(i);
        el9 el9Var = new el9(f, i, z, qmcVar);
        f.a(el9Var, ov7.I3);
        return new ak9(f, el9Var, (byte) 8);
    }

    public static double y0(long j) {
        if (j <= 0) {
            return -1.0d;
        }
        double c = ik.h(j, jk.a).e(jk.b).c();
        if (c > 0.0d) {
            return c;
        }
        return -1.0d;
    }

    public final void A0(boolean z) {
        e09 e09Var = this.w;
        if (e09Var == null || this.x == z) {
            return;
        }
        this.x = z;
        e09Var.setVisibility(0);
        this.w.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.95f).scaleY(z ? 1.0f : 0.95f).setInterpolator(f73.h).setDuration(320L).setListener(new dj4((byte) 27, this, z)).start();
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
    public final void B0() {
        String str;
        HashSet v0;
        String str2;
        HashSet u0;
        ul9 ul9Var;
        String str3;
        HashSet w0;
        String str4;
        g15 g15Var;
        boolean z;
        yua yuaVar = this.simpleActionBar;
        ul9 ul9Var2 = this.d;
        if (yuaVar != null) {
            int i = ul9Var2.f;
            if (i <= 0) {
                yuaVar.setSubtitle(ul9Var2.y ? null : fi6.M0(2131749944, null));
            } else {
                ArrayList arrayList = ul9Var2.b;
                ArrayList arrayList2 = a7b.v(this.currentAccount, false).H;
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
                this.simpleActionBar.setSubtitle(j > j2 ? fi6.a0(null, null, 2131749680, fi6.E(j2, ','), fi6.S(null, (int) Math.min(j, 2147483647L))) : fi6.a0(null, null, 2131749681, fi6.E(j2, ',')));
            }
        }
        yi2 yi2Var = this.s;
        if (yi2Var != null) {
            yi2Var.a(ul9Var2.o(), true);
        }
        g15 g15Var2 = this.y;
        if (g15Var2 == null) {
            return;
        }
        tl9 tl9Var = ul9Var2.q;
        int i3 = (tl9Var == tl9.b || tl9Var == tl9.c) ? R.drawable.mini_gift_sorting_price : tl9Var == tl9.e ? R.drawable.mini_gift_sorting_num : R.drawable.mini_gift_sorting_date;
        String M0 = fi6.M0(tl9Var.a, null);
        ((ImageView) g15Var2.r.b).setImageResource(i3);
        ((o15) g15Var2.r.c).setText(M0);
        ArrayList arrayList3 = ul9Var2.b;
        String M02 = fi6.M0(2131749965, null);
        int size2 = arrayList3.size();
        if (arrayList3.size() == 1) {
            long longValue = ((Long) arrayList3.get(0)).longValue();
            ArrayList arrayList4 = a7b.v(this.currentAccount, false).H;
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
            String d = g15.d(M02, size2, str, "Gift2ResaleFilterCollections");
            v0 = v0();
            if (v0.size() != 1) {
                long longValue2 = ((Long) v0.iterator().next()).longValue();
                ArrayList arrayList5 = ul9Var2.g;
                int size4 = arrayList5.size();
                int i5 = 0;
                str2 = null;
                while (i5 < size4) {
                    Object obj3 = arrayList5.get(i5);
                    i5++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                    TLRPC.Document document = stargiftattributemodel.document;
                    ul9 ul9Var3 = ul9Var2;
                    if (document != null && document.id == longValue2) {
                        str2 = stargiftattributemodel.name;
                    }
                    ul9Var2 = ul9Var3;
                }
            } else {
                str2 = null;
            }
            ul9 ul9Var4 = ul9Var2;
            String d2 = g15.d(fi6.M0(2131749961, null), v0.size(), str2, "Gift2ResaleFilterModels");
            u0 = u0();
            if (u0.size() != 1) {
                long longValue3 = ((Long) u0.iterator().next()).longValue();
                ul9Var = ul9Var4;
                ArrayList arrayList6 = ul9Var.h;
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
                ul9Var = ul9Var4;
                str3 = null;
            }
            String d3 = g15.d(fi6.M0(2131749969, null), u0.size(), str3, "Gift2ResaleFilterBackdrops");
            w0 = w0();
            if (w0.size() != 1) {
                long longValue4 = ((Long) w0.iterator().next()).longValue();
                ArrayList arrayList7 = ul9Var.i;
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
            String d4 = g15.d(fi6.M0(2131749957, null), w0.size(), str4, "Gift2ResaleFilterSymbols");
            g15 g15Var3 = this.y;
            ((o15) g15Var3.s.c).setText(d);
            ((o15) g15Var3.t.c).setText(d2);
            ((o15) g15Var3.u.c).setText(d3);
            ((o15) g15Var3.v.c).setText(d4);
            g15Var = this.y;
            boolean m = ul9Var.m();
            z = !m;
            c15 c15Var = g15Var.h;
            if (g15Var.E != z) {
                g15Var.E = z;
                ValueAnimator valueAnimator = g15Var.F;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f = g15Var.w.b;
                float f2 = !m ? 1.0f : 0.0f;
                if (c15Var.isLaidOut() && c15Var.isAttachedToWindow()) {
                    g15Var.w.setVisibility(0);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    g15Var.F = ofFloat;
                    ofFloat.addUpdateListener(new nz1(g15Var, f, f2, (byte) 4));
                    ofFloat.addListener(new nx4((Object) g15Var, (byte) 2));
                    ofFloat.setDuration(!m ? 300L : 180L);
                    ofFloat.setInterpolator(!m ? f73.h : f73.g);
                    ofFloat.start();
                } else {
                    g15Var.w.a(f2);
                    g15Var.w.setVisibility(!m ? 0 : 8);
                }
            }
            g15 g15Var4 = this.y;
            g15Var4.D = i0();
            g15Var4.l();
        }
        str = null;
        String d5 = g15.d(M02, size2, str, "Gift2ResaleFilterCollections");
        v0 = v0();
        if (v0.size() != 1) {
        }
        ul9 ul9Var42 = ul9Var2;
        String d22 = g15.d(fi6.M0(2131749961, null), v0.size(), str2, "Gift2ResaleFilterModels");
        u0 = u0();
        if (u0.size() != 1) {
        }
        String d32 = g15.d(fi6.M0(2131749969, null), u0.size(), str3, "Gift2ResaleFilterBackdrops");
        w0 = w0();
        if (w0.size() != 1) {
        }
        String d42 = g15.d(fi6.M0(2131749957, null), w0.size(), str4, "Gift2ResaleFilterSymbols");
        g15 g15Var32 = this.y;
        ((o15) g15Var32.s.c).setText(d5);
        ((o15) g15Var32.t.c).setText(d22);
        ((o15) g15Var32.u.c).setText(d32);
        ((o15) g15Var32.v.c).setText(d42);
        g15Var = this.y;
        boolean m2 = ul9Var.m();
        z = !m2;
        c15 c15Var2 = g15Var.h;
        if (g15Var.E != z) {
        }
        g15 g15Var42 = this.y;
        g15Var42.D = i0();
        g15Var42.l();
    }

    public final void a0(Uri uri) {
        ul9 ul9Var = this.d;
        ul9Var.C = true;
        HashSet n0 = n0(uri.getQueryParameter("collection"));
        if (!n0.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList h0 = h0();
            int size = h0.size();
            int i = 0;
            while (i < size) {
                Object obj = h0.get(i);
                i++;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                String str = starGift.title;
                if (str != null && n0.contains(m0(str))) {
                    arrayList.add(Long.valueOf(starGift.id));
                }
            }
            int f = ij7.s1(this.currentAccount).n4.w.f();
            while (arrayList.size() > f) {
                go4.v(1, arrayList);
            }
            if (!arrayList.isEmpty()) {
                ul9Var.t(arrayList);
            }
        }
        String queryParameter = uri.getQueryParameter("sort");
        if ("date".equals(queryParameter)) {
            ul9Var.w(tl9.d);
        } else if ("price_asc".equals(queryParameter)) {
            ul9Var.w(tl9.b);
        } else if ("price_desc".equals(queryParameter)) {
            ul9Var.w(tl9.c);
        } else if ("number".equals(queryParameter)) {
            ul9Var.w(tl9.e);
        }
        String queryParameter2 = uri.getQueryParameter("currency");
        if ("stars".equals(queryParameter2)) {
            ul9Var.u(true, false, false);
        } else if ("all".equals(queryParameter2)) {
            ul9Var.u(true, true, true);
        }
        HashSet n02 = n0(uri.getQueryParameter("model"));
        HashSet n03 = n0(uri.getQueryParameter("backdrop"));
        HashSet n04 = n0(uri.getQueryParameter("symbol"));
        jp3 jp3Var = new jp3((Object) n02, (Object) n03, (Object) n04, (byte) 29);
        if (!n02.isEmpty() || !n03.isEmpty() || !n04.isEmpty()) {
            this.O = jp3Var;
        }
        ul9Var.C = false;
        if (ul9Var.D) {
            ul9Var.r();
        }
    }

    public final boolean b0(TL_stars.StarGiftAttribute starGiftAttribute) {
        boolean z;
        boolean z2;
        boolean z3 = starGiftAttribute instanceof TL_stars.starGiftAttributeModel;
        ul9 ul9Var = this.d;
        int i = 0;
        if (z3) {
            TLRPC.Document document = ((TL_stars.starGiftAttributeModel) starGiftAttribute).document;
            if (document != null) {
                ArrayList arrayList = ul9Var.g;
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
            ArrayList arrayList2 = ul9Var.g;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                TLRPC.Document document3 = ((TL_stars.starGiftAttributeModel) obj2).document;
                if (document3 != null) {
                    long j = document3.id;
                    if (j != document.id) {
                        ul9Var.k.add(Long.valueOf(j));
                    }
                }
            }
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            int i3 = ((TL_stars.starGiftAttributeBackdrop) starGiftAttribute).backdrop_id;
            ArrayList arrayList3 = ul9Var.h;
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
            ArrayList arrayList4 = ul9Var.h;
            int size4 = arrayList4.size();
            while (i < size4) {
                Object obj4 = arrayList4.get(i);
                i++;
                int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                if (i5 != i3) {
                    ul9Var.l.add(Integer.valueOf(i5));
                }
            }
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributePattern)) {
                return false;
            }
            TLRPC.Document document4 = ((TL_stars.starGiftAttributePattern) starGiftAttribute).document;
            if (document4 != null) {
                ArrayList arrayList5 = ul9Var.i;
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
            ArrayList arrayList6 = ul9Var.i;
            int size6 = arrayList6.size();
            while (i < size6) {
                Object obj6 = arrayList6.get(i);
                i++;
                TLRPC.Document document6 = ((TL_stars.starGiftAttributePattern) obj6).document;
                if (document6 != null) {
                    long j2 = document6.id;
                    if (j2 != document4.id) {
                        ul9Var.m.add(Long.valueOf(j2));
                    }
                }
            }
        }
        ul9Var.r();
        return true;
    }

    public final void c0() {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            getConnectionsManager().cancelRequest(((Integer) obj).intValue(), true);
        }
        arrayList.clear();
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [dl9] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new lw8(this, (byte) 8));
        this.simpleActionBar.setTitle(fi6.M0(2131742595, null));
        final byte b = 0;
        a7b.v(this.currentAccount, false).U();
        FrameLayout frameLayout = new FrameLayout(context);
        xyb.h(vxb.U6, getResourceProvider(), frameLayout);
        this.fragmentView = frameLayout;
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        za zaVar = new za((e) this, (e) this, (jmc) new cr8(this, (byte) 10), (omc) new al9(this), (pmc) new fd8(this, (byte) 23), (byte) 4);
        this.h = zaVar;
        zaVar.h3.r = false;
        zaVar.setSpanCount(3);
        this.h.i(new js1((byte) 11));
        this.h.k(new wo7(this, (byte) 14));
        frameLayout.addView(this.h, x2f.e(-1, -1, ov7.D1));
        e09 e09Var = new e09(context, new View.OnClickListener(this) { // from class: dl9
            public final /* synthetic */ em9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                em9 em9Var = this.b;
                switch (b2) {
                    case 0:
                        ul9 ul9Var = em9Var.d;
                        if (em9Var.i0() || !TextUtils.isEmpty(ul9Var.c)) {
                            ul9Var.j();
                        } else {
                            ul9Var.s = ul9Var.g();
                            ul9Var.t = ul9Var.h();
                            ul9Var.u = true;
                        }
                        em9Var.d0();
                        break;
                    default:
                        ul9 ul9Var2 = em9Var.d;
                        if (ul9Var2.o()) {
                            ul9Var2.u(true, true, true);
                        } else {
                            ul9Var2.u(true, false, false);
                        }
                        em9Var.B0();
                        break;
                }
            }
        }, this.resourceProvider);
        this.w = e09Var;
        this.x = false;
        e09Var.setAlpha(0.0f);
        this.w.setScaleX(0.95f);
        this.w.setScaleY(0.95f);
        this.w.setVisibility(8);
        frameLayout.addView(this.w, x2f.e(-1, -1, ov7.D1));
        ul9 ul9Var = this.d;
        final byte b2 = 1;
        if (ul9Var.e.isEmpty() && !ul9Var.y && ul9Var.z) {
            A0(true);
        }
        View view = new View(context);
        this.n = view;
        frameLayout.addView(view, x2f.e(-1, 0, 48));
        baseSimpleGlass.j(frameLayout, this.h, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        g15 g15Var = new g15(this, baseSimpleGlass, this.resourceProvider, this.I);
        this.y = g15Var;
        this.simpleActionBar.addView(g15Var.g, x2f.e(-2, 58, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(bm.M(4.0f), 0, bm.M(15.0f), 0);
        linearLayout.setOrientation(0);
        yi2 yi2Var = new yi2(24, this.resourceProvider, context);
        this.s = yi2Var;
        yi2Var.b(vxb.b7, vxb.d7, vxb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(ul9Var.o(), false);
        yi2Var.setDrawBackgroundAsArc(10);
        yi2Var.setTranslationX(bm.M(4.0f));
        yi2Var.setScaleX(0.8f);
        yi2Var.setScaleY(0.8f);
        linearLayout.addView(yi2Var, x2f.r(26, 26, 16));
        TextView textView = new TextView(context);
        xyb.X(textView, vxb.A6, this.resourceProvider);
        zu2.p(14.0f, 1, 2131749366, textView, null);
        linearLayout.addView(textView, x2f.t(-2, -2, 16, 9, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        View view3 = this.r;
        rm0 c = baseSimpleGlass.c.c(view3, null, false);
        c.q(g4e.l(this.resourceProvider));
        c.r(bm.M(8.0f));
        c.s(bm.M(20.0f));
        view3.setBackground(c);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: dl9
            public final /* synthetic */ em9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b22 = b2;
                em9 em9Var = this.b;
                switch (b22) {
                    case 0:
                        ul9 ul9Var2 = em9Var.d;
                        if (em9Var.i0() || !TextUtils.isEmpty(ul9Var2.c)) {
                            ul9Var2.j();
                        } else {
                            ul9Var2.s = ul9Var2.g();
                            ul9Var2.t = ul9Var2.h();
                            ul9Var2.u = true;
                        }
                        em9Var.d0();
                        break;
                    default:
                        ul9 ul9Var22 = em9Var.d;
                        if (ul9Var22.o()) {
                            ul9Var22.u(true, true, true);
                        } else {
                            ul9Var22.u(true, false, false);
                        }
                        em9Var.B0();
                        break;
                }
            }
        });
        this.r.addView(linearLayout, x2f.c(-1.0f, -2));
        h9f.b(this.r, 0.04f, 1.5f);
        frameLayout.addView(this.r, x2f.e(-2, 56, 81));
        if (!ul9Var.g() || (!ul9Var.h() && !ul9Var.f())) {
            this.r.setVisibility(8);
        }
        int i = this.y.a;
        int M = bm.M(7.0f) - i;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.M(83.0f) + (i << 1), 48);
        layoutParams.rightMargin = M;
        layoutParams.leftMargin = M;
        frameLayout.addView(this.y.h, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2, 48);
        layoutParams2.rightMargin = M;
        layoutParams2.leftMargin = M;
        frameLayout.addView(this.y.i, layoutParams2);
        on4 on4Var = new on4(getParentActivity());
        this.F = on4Var;
        frameLayout.addView(on4Var, x2f.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        B0();
        return frameLayout;
    }

    public final void d0() {
        this.M = null;
        this.O = null;
        g15 g15Var = this.y;
        if (g15Var != null) {
            g15Var.j();
        }
        ul9 ul9Var = this.d;
        ul9Var.k.clear();
        ul9Var.l.clear();
        ul9Var.m.clear();
        HashSet hashSet = new HashSet(ul9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(ul9Var.c);
        ul9Var.v(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            ul9Var.t(arrayList2);
        } else if (isEmpty) {
            ul9Var.r();
        }
        B0();
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        g15 g15Var = this.y;
        if (g15Var != null) {
            if (i == ov7.B3) {
                g15Var.k();
            } else if (i == ov7.I3) {
                B0();
            }
        }
    }

    public final ArrayList e0() {
        ArrayList arrayList = new ArrayList();
        ArrayList h0 = h0();
        int size = h0.size();
        int i = 0;
        while (i < size) {
            Object obj = h0.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            s05 s05Var = new s05();
            s05Var.a = starGift.id;
            s05Var.b = starGift.title;
            s05Var.d = starGift.getDocument();
            s05Var.c = (int) starGift.availability_resale;
            s05Var.h = y0(starGift.resell_min_stars);
            s05Var.j = starGift.is_new;
            arrayList.add(s05Var);
        }
        return arrayList;
    }

    public final int g0() {
        ul9 ul9Var = this.d;
        return ul9Var.p.hashCode() + ((ul9Var.o.hashCode() + ((ul9Var.n.hashCode() + ((ul9Var.i.size() + ((ul9Var.h.size() + (ul9Var.g.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final ArrayList h0() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        ArrayList arrayList2 = a7b.v(this.currentAccount, false).H;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && (starGift.availability_resale > 0 || this.d.k(starGift.id))) {
                arrayList.add(starGift);
            }
        }
        Collections.sort(arrayList, new ks7((byte) 18));
        return arrayList;
    }

    public final boolean i0() {
        ul9 ul9Var = this.d;
        HashSet hashSet = new HashSet(ul9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        return (hashSet.equals(new HashSet(arrayList)) && ul9Var.k.isEmpty() && ul9Var.l.isEmpty() && ul9Var.m.isEmpty()) ? false : true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return (getLastStoryViewer() == null || getLastStoryViewer().H0) && hp2.h(getThemedColor(vxb.U6)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0() {
        int M0;
        ul9 ul9Var = this.d;
        return (ul9Var.y || ul9Var.z || !(this.h.getLayoutManager() instanceof lb6) || (M0 = ((lb6) this.h.getLayoutManager()).M0()) == -1 || M0 < ul9Var.e.size() - 1) ? false : true;
    }

    public final void k0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == wkc.h(this.currentAccount).e()) {
            this.d.s(tL_starGiftUnique);
            m41 b0 = m41.b0(this);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = fi6.M0(2131752862, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            e41 O = b0.O(document, M0, fi6.a0(null, null, 2131752863, a37.m(tL_starGiftUnique.num, ',', sb)));
            O.s = false;
            O.j();
            this.F.c(true);
            return;
        }
        Bundle bundle = new Bundle();
        if (j >= 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        gl9 gl9Var = new gl9(bundle, tL_starGiftUnique, j);
        dr5 dr5Var = this.parentLayout;
        if (dr5Var == null || !((ActionBarLayout) dr5Var).b) {
            presentFragment(gl9Var, true, z);
        } else {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof vy0) && z) {
                ((vy0) dialog).M0 = true;
            }
            finishFragment();
            e S = LaunchActivity.S();
            if (S != null) {
                S.presentFragment(gl9Var, false, z);
            }
        }
        qmc qmcVar = this.f;
        if (qmcVar != null) {
            qmcVar.a(Boolean.valueOf(z));
        }
    }

    public final void l0(HashSet hashSet) {
        ul9 ul9Var = this.d;
        if (hashSet.equals(new HashSet(ul9Var.b))) {
            return;
        }
        this.M = null;
        this.O = null;
        ArrayList h0 = h0();
        ArrayList arrayList = new ArrayList();
        int size = h0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = h0.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if (hashSet.contains(Long.valueOf(starGift.id))) {
                arrayList.add(Long.valueOf(starGift.id));
            }
        }
        if (h0.size() > 1 && arrayList.size() == h0.size()) {
            arrayList.clear();
        }
        int f = ij7.s1(this.currentAccount).n4.w.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                go4.v(1, arrayList);
            }
            m41.b0(this).Q(R.raw.chats_infotip, 36, fi6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!ul9Var.b.contains(l)) {
                this.y.x.q(longValue);
            }
        }
        ul9Var.t(arrayList);
        B0();
    }

    public final void o0(zhc zhcVar) {
        Object obj = zhcVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            p4b p4bVar = new p4b(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            p4bVar.m2();
            p4bVar.d2 = this.e;
            p4bVar.M2 = new al9(this);
            g15 g15Var = this.y;
            if (g15Var != null) {
                g15Var.i(g15Var.m.getText().toString().trim());
            }
            p4bVar.i2(tL_starGiftUnique.slug, tL_starGiftUnique, this.d);
            p4bVar.L2 = new al9(this);
            showDialog(p4bVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        g15 g15Var = this.y;
        if (g15Var == null || !g15Var.m.hasFocus()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        g15 g15Var2 = this.y;
        if (!g15Var2.m.hasFocus()) {
            return false;
        }
        bm.w1(g15Var2.m);
        g15Var2.g();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, ov7.B3);
        getNotificationCenter().a(this, ov7.I3);
        a7b.v(this.currentAccount, false).m();
        a7b.v(this.currentAccount, true).m();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.d.i();
        c0();
        this.J = null;
        this.M = null;
        this.O = null;
        this.P = true;
        getNotificationCenter().n(this, ov7.B3);
        getNotificationCenter().n(this, ov7.I3);
        g15 g15Var = this.y;
        if (g15Var != null) {
            bm.r(g15Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        yua yuaVar = this.simpleActionBar;
        if (yuaVar != null && yuaVar.getOccupyStatusBar()) {
            i2 = Math.max(i2, bm.m);
        }
        this.G = i2;
        this.H = Math.max(i4, bm.n);
        if (this.h == null) {
            return;
        }
        int M = bm.M(83.0f) + oh0.h(this.G);
        int i5 = -oh0.g(this.G);
        int i6 = -oh0.g(this.H);
        bm.y3(this.h, bm.M(8.67f), i5, bm.M(8.67f), i6);
        this.h.setPadding(0, (bm.M(10.0f) + M) - i5, 0, (bm.M(56.0f) + this.H) - i6);
        bm.y3(this.w, 0, M, 0, 0);
        bm.y3(this.r, 0, 0, 0, this.H);
        z0();
    }

    public final void q0(int i) {
        boolean z = i == 2;
        w05 w05Var = new w05(getParentActivity(), i, fi6.M0(z ? 2131749398 : 2131749379, null), fi6.M0(z ? 2131749676 : 2131749673, null), z ? u0() : w0(), new va((byte) 6, this, z), this.resourceProvider);
        ey6 ey6Var = new ey6((Object) this, z, (Object) w05Var, (byte) 17);
        ey6Var.run();
        x0(w05Var, ey6Var);
    }

    public final void r0() {
        w05 w05Var = new w05(getParentActivity(), 0, fi6.M0(2131749683, null), fi6.M0(2131745476, null), new HashSet(this.d.b), new bl9(this, (byte) 1), this.resourceProvider);
        int f = ij7.s1(this.currentAccount).n4.w.f();
        String H = fi6.H(',', "Gift2ResaleCollectionsLimit", f);
        w05Var.n1 = Math.max(1, f);
        w05Var.o1 = H;
        w05Var.D0(e0());
        x0(w05Var, new ak9(this, w05Var, (byte) 4));
    }

    public final void t0() {
        ul9 ul9Var = this.d;
        if (ul9Var.m()) {
            zu2.u(null, 2131749679, m41.b0(this), R.raw.info, 36);
            return;
        }
        long longValue = ((Long) ul9Var.b.get(0)).longValue();
        w05 w05Var = new w05(getParentActivity(), 1, fi6.M0(2131749381, null), fi6.M0(2131749674, null), v0(), new bl9(this, (byte) 0), this.resourceProvider);
        HashMap hashMap = new HashMap();
        boolean[] zArr = new boolean[1];
        ra8 ra8Var = new ra8((Object) this, (Object) hashMap, (Object) w05Var, (byte) 27);
        TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
        getresalestargifts.gift_id = longValue;
        getresalestargifts.offset = "";
        getresalestargifts.limit = 100;
        getresalestargifts.sort_by_price = true;
        ul9Var.x(getresalestargifts);
        this.L.add(Integer.valueOf(getConnectionsManager().sendRequest(getresalestargifts, new jv0((Object) hashMap, (Object) zArr, (Object) w05Var, (Object) ra8Var, (byte) 18))));
        w05Var.l1 = new xp1(this, zArr, w05Var, longValue, hashMap, (byte) 1);
        ra8Var.run();
        x0(w05Var, ra8Var);
    }

    public final HashSet u0() {
        HashSet hashSet = new HashSet();
        ul9 ul9Var = this.d;
        if (!ul9Var.l.isEmpty()) {
            ArrayList arrayList = ul9Var.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!ul9Var.l.contains(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id))) {
                    hashSet.add(Long.valueOf(r4.backdrop_id));
                }
            }
        }
        return hashSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final HashSet v0() {
        HashSet hashSet = new HashSet();
        ul9 ul9Var = this.d;
        if (!ul9Var.k.isEmpty()) {
            ArrayList arrayList = ul9Var.g;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                TLRPC.Document document = stargiftattributemodel.document;
                if (document != null && !ul9Var.k.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributemodel.document.id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet w0() {
        HashSet hashSet = new HashSet();
        ul9 ul9Var = this.d;
        if (!ul9Var.m.isEmpty()) {
            ArrayList arrayList = ul9Var.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null && !ul9Var.m.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributepattern.document.id));
                }
            }
        }
        return hashSet;
    }

    public final void x0(w05 w05Var, Runnable runnable) {
        d15 d15Var;
        this.K = g0();
        ak9 ak9Var = new ak9(w05Var, runnable, (byte) 5);
        this.J = ak9Var;
        g15 g15Var = this.y;
        ak9 ak9Var2 = new ak9(this, ak9Var, (byte) 6);
        f9d f9dVar = g15Var.G;
        g15Var.G = null;
        final pi4 pi4Var = new pi4(f9dVar, ak9Var2, (byte) 12);
        final byte b = 1;
        w05Var.Q0 = true;
        final byte b2 = 0;
        w05Var.G0 = new DialogInterface.OnDismissListener() { // from class: a15
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b3 = b2;
                pi4 pi4Var2 = pi4Var;
                switch (b3) {
                    case 0:
                        pi4Var2.run();
                        break;
                    default:
                        pi4Var2.run();
                        break;
                }
            }
        };
        if (g15Var.b.showDialog(w05Var, new DialogInterface.OnDismissListener() { // from class: a15
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b3 = b;
                pi4 pi4Var2 = pi4Var;
                switch (b3) {
                    case 0:
                        pi4Var2.run();
                        break;
                    default:
                        pi4Var2.run();
                        break;
                }
            }
        }) == null) {
            if (this.J == ak9Var) {
                this.J = null;
            }
        } else {
            if (f9dVar == null || (d15Var = (d15) f9dVar.d) == null) {
                return;
            }
            d15Var.b(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0() {
        float f;
        q15 q15Var;
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (this.h == null || this.y == null) {
            return;
        }
        int h = (oh0.h(this.G) - this.G) - ((a.getCurrentActionBarHeight() - bm.M(46.0f)) / 2);
        mg9 layoutManager = this.h.getLayoutManager();
        int i2 = 0;
        View m = layoutManager == null ? null : layoutManager.m(0);
        if (this.h.h3.E.size() != 0) {
            za zaVar = this.h;
            if (m != null) {
                f = zaVar.getPaddingTop() - m.getTop();
            } else if (zaVar.getChildCount() > 0) {
                f = h;
            }
            float f2 = h;
            float max = Math.max(0.0f, Math.min(f2, f));
            this.E = max;
            this.simpleActionBar.setTranslationY(-max);
            float min = 1.0f - Math.min(1.0f, max / (f2 * 0.7f));
            this.simpleActionBar.setAlpha(min);
            this.simpleActionBar.setVisibility(min > 0.0f ? 4 : 0);
            int i3 = this.y.a;
            int round = Math.round(oh0.h(this.G) - max);
            this.y.h.setTranslationY(round - i3);
            int M = bm.M(83.0f) + round;
            this.y.i.setTranslationY((bm.M(7.0f) + M) - i3);
            g15 g15Var = this.y;
            int M2 = bm.M(7.0f);
            q15Var = g15Var.i;
            if (q15Var.getVisibility() == 0) {
                float alpha = q15Var.getAlpha();
                float f3 = M2;
                float f4 = q15Var.s;
                if (f4 < 0.0f) {
                    f4 = q15Var.getHeight();
                }
                i2 = Math.round(((f3 + f4) - (g15Var.a << 1)) * alpha);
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
        this.E = max2;
        this.simpleActionBar.setTranslationY(-max2);
        float min2 = 1.0f - Math.min(1.0f, max2 / (f22 * 0.7f));
        this.simpleActionBar.setAlpha(min2);
        this.simpleActionBar.setVisibility(min2 > 0.0f ? 4 : 0);
        int i32 = this.y.a;
        int round2 = Math.round(oh0.h(this.G) - max2);
        this.y.h.setTranslationY(round2 - i32);
        int M3 = bm.M(83.0f) + round2;
        this.y.i.setTranslationY((bm.M(7.0f) + M3) - i32);
        g15 g15Var2 = this.y;
        int M22 = bm.M(7.0f);
        q15Var = g15Var2.i;
        if (q15Var.getVisibility() == 0) {
        }
        i = M3 + i2;
        layoutParams = this.n.getLayoutParams();
        if (layoutParams.height == i) {
        }
    }

    public em9(long j, String str, long j2, rxb rxbVar) {
        super(null);
        this.I = new fl9(this);
        this.L = new ArrayList();
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = rxbVar;
        ul9 ul9Var = new ul9(this.currentAccount, j2, new bl9(this, (byte) 2));
        this.d = ul9Var;
        ul9Var.q(false);
    }
}
