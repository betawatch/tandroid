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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class km9 extends e implements qv7 {
    public static final ArrayList Q = new ArrayList();
    public float E;
    public rn4 F;
    public int G;
    public int H;
    public final ll9 I;
    public gk9 J;
    public int K;
    public final ArrayList L;
    public TL_stars.StarGiftAttribute M;
    public long N;
    public lp3 O;
    public boolean P;
    public final long a;
    public final long b;
    public final String c;
    public final am9 d;
    public boolean e;
    public cnc f;
    public za h;
    public View n;
    public FrameLayout r;
    public yi2 s;
    public m09 w;
    public boolean x;
    public l15 y;

    public km9(int i, long j, zl9 zl9Var) {
        super(null);
        this.I = new ll9(this);
        this.L = new ArrayList();
        setCurrentAccount(i);
        this.a = j;
        this.c = null;
        this.b = 0L;
        this.resourceProvider = null;
        am9 am9Var = new am9(this.currentAccount, 0L, new hl9(this, (byte) 2));
        this.d = am9Var;
        am9Var.b.clear();
        am9Var.q = zl9Var;
        am9Var.p();
        am9Var.q(false);
    }

    public static km9 f0(int i, boolean z) {
        int i2 = 0;
        g7b v = g7b.v(i, false);
        ArrayList arrayList = v.H;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && starGift.availability_resale > 0) {
                km9 km9Var = new km9(i, ilc.h(i).e(), z ? zl9.d : zl9.b);
                km9Var.e = true;
                return km9Var;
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
        boolean p = y18.p(tL_starGiftUnique);
        ArrayList arrayList = Q;
        ArrayList arrayList2 = new ArrayList(arrayList);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            WeakReference weakReference = (WeakReference) obj;
            am9 am9Var = (am9) weakReference.get();
            if (am9Var == null) {
                arrayList.remove(weakReference);
            } else {
                ArrayList arrayList3 = am9Var.e;
                if (am9Var.a == i && (am9Var.b.isEmpty() || am9Var.k(tL_starGiftUnique.gift_id))) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < arrayList3.size()) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList3.get(i3);
                            if (!tL_starGiftUnique.slug.equals(tL_starGiftUnique2.slug)) {
                                i3++;
                            } else if (y18.p(tL_starGiftUnique2)) {
                                if (p) {
                                    arrayList3.set(i3, tL_starGiftUnique);
                                    cnc cncVar = am9Var.d;
                                    if (cncVar != null) {
                                        cncVar.a(Boolean.FALSE);
                                    }
                                } else {
                                    am9Var.s(tL_starGiftUnique2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static Runnable s0(int i, boolean z, cnc cncVar) {
        km9 f0 = f0(i, z);
        if (f0 != null) {
            cncVar.a(f0);
            return new vc((byte) 10);
        }
        uv7 f = uv7.f(i);
        kl9 kl9Var = new kl9(f, i, z, cncVar);
        f.a(kl9Var, uv7.I3);
        return new gk9(f, kl9Var, (byte) 9);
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
        m09 m09Var = this.w;
        if (m09Var == null || this.x == z) {
            return;
        }
        this.x = z;
        m09Var.setVisibility(0);
        this.w.animate().alpha(z ? 1.0f : 0.0f).scaleX(z ? 1.0f : 0.95f).scaleY(z ? 1.0f : 0.95f).setInterpolator(f73.h).setDuration(320L).setListener(new gj4((byte) 27, this, z)).start();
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
        am9 am9Var;
        String str3;
        HashSet w0;
        String str4;
        l15 l15Var;
        boolean z;
        eva evaVar = this.simpleActionBar;
        am9 am9Var2 = this.d;
        if (evaVar != null) {
            int i = am9Var2.f;
            if (i <= 0) {
                evaVar.setSubtitle(am9Var2.y ? null : ki6.M0(2131749944, null));
            } else {
                ArrayList arrayList = am9Var2.b;
                ArrayList arrayList2 = g7b.v(this.currentAccount, false).H;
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
                this.simpleActionBar.setSubtitle(j > j2 ? ki6.a0(null, null, 2131749680, ki6.E(j2, ','), ki6.S(null, (int) Math.min(j, 2147483647L))) : ki6.a0(null, null, 2131749681, ki6.E(j2, ',')));
            }
        }
        yi2 yi2Var = this.s;
        if (yi2Var != null) {
            yi2Var.a(am9Var2.o(), true);
        }
        l15 l15Var2 = this.y;
        if (l15Var2 == null) {
            return;
        }
        zl9 zl9Var = am9Var2.q;
        int i3 = (zl9Var == zl9.b || zl9Var == zl9.c) ? R.drawable.mini_gift_sorting_price : zl9Var == zl9.e ? R.drawable.mini_gift_sorting_num : R.drawable.mini_gift_sorting_date;
        String M0 = ki6.M0(zl9Var.a, null);
        ((ImageView) l15Var2.r.b).setImageResource(i3);
        ((t15) l15Var2.r.c).setText(M0);
        ArrayList arrayList3 = am9Var2.b;
        String M02 = ki6.M0(2131749965, null);
        int size2 = arrayList3.size();
        if (arrayList3.size() == 1) {
            long longValue = ((Long) arrayList3.get(0)).longValue();
            ArrayList arrayList4 = g7b.v(this.currentAccount, false).H;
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
            String d = l15.d(M02, size2, str, "Gift2ResaleFilterCollections");
            v0 = v0();
            if (v0.size() != 1) {
                long longValue2 = ((Long) v0.iterator().next()).longValue();
                ArrayList arrayList5 = am9Var2.g;
                int size4 = arrayList5.size();
                int i5 = 0;
                str2 = null;
                while (i5 < size4) {
                    Object obj3 = arrayList5.get(i5);
                    i5++;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                    TLRPC.Document document = stargiftattributemodel.document;
                    am9 am9Var3 = am9Var2;
                    if (document != null && document.id == longValue2) {
                        str2 = stargiftattributemodel.name;
                    }
                    am9Var2 = am9Var3;
                }
            } else {
                str2 = null;
            }
            am9 am9Var4 = am9Var2;
            String d2 = l15.d(ki6.M0(2131749961, null), v0.size(), str2, "Gift2ResaleFilterModels");
            u0 = u0();
            if (u0.size() != 1) {
                long longValue3 = ((Long) u0.iterator().next()).longValue();
                am9Var = am9Var4;
                ArrayList arrayList6 = am9Var.h;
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
                am9Var = am9Var4;
                str3 = null;
            }
            String d3 = l15.d(ki6.M0(2131749969, null), u0.size(), str3, "Gift2ResaleFilterBackdrops");
            w0 = w0();
            if (w0.size() != 1) {
                long longValue4 = ((Long) w0.iterator().next()).longValue();
                ArrayList arrayList7 = am9Var.i;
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
            String d4 = l15.d(ki6.M0(2131749957, null), w0.size(), str4, "Gift2ResaleFilterSymbols");
            l15 l15Var3 = this.y;
            ((t15) l15Var3.s.c).setText(d);
            ((t15) l15Var3.t.c).setText(d2);
            ((t15) l15Var3.u.c).setText(d3);
            ((t15) l15Var3.v.c).setText(d4);
            l15Var = this.y;
            boolean m = am9Var.m();
            z = !m;
            h15 h15Var = l15Var.h;
            if (l15Var.E != z) {
                l15Var.E = z;
                ValueAnimator valueAnimator = l15Var.F;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                float f = l15Var.w.b;
                float f2 = !m ? 1.0f : 0.0f;
                if (h15Var.isLaidOut() && h15Var.isAttachedToWindow()) {
                    l15Var.w.setVisibility(0);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    l15Var.F = ofFloat;
                    ofFloat.addUpdateListener(new nz1(l15Var, f, f2, (byte) 4));
                    ofFloat.addListener(new sx4((Object) l15Var, (byte) 2));
                    ofFloat.setDuration(!m ? 300L : 180L);
                    ofFloat.setInterpolator(!m ? f73.h : f73.g);
                    ofFloat.start();
                } else {
                    l15Var.w.a(f2);
                    l15Var.w.setVisibility(!m ? 0 : 8);
                }
            }
            l15 l15Var4 = this.y;
            l15Var4.D = i0();
            l15Var4.l();
        }
        str = null;
        String d5 = l15.d(M02, size2, str, "Gift2ResaleFilterCollections");
        v0 = v0();
        if (v0.size() != 1) {
        }
        am9 am9Var42 = am9Var2;
        String d22 = l15.d(ki6.M0(2131749961, null), v0.size(), str2, "Gift2ResaleFilterModels");
        u0 = u0();
        if (u0.size() != 1) {
        }
        String d32 = l15.d(ki6.M0(2131749969, null), u0.size(), str3, "Gift2ResaleFilterBackdrops");
        w0 = w0();
        if (w0.size() != 1) {
        }
        String d42 = l15.d(ki6.M0(2131749957, null), w0.size(), str4, "Gift2ResaleFilterSymbols");
        l15 l15Var32 = this.y;
        ((t15) l15Var32.s.c).setText(d5);
        ((t15) l15Var32.t.c).setText(d22);
        ((t15) l15Var32.u.c).setText(d32);
        ((t15) l15Var32.v.c).setText(d42);
        l15Var = this.y;
        boolean m2 = am9Var.m();
        z = !m2;
        h15 h15Var2 = l15Var.h;
        if (l15Var.E != z) {
        }
        l15 l15Var42 = this.y;
        l15Var42.D = i0();
        l15Var42.l();
    }

    public final void a0(Uri uri) {
        am9 am9Var = this.d;
        am9Var.C = true;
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
            int f = oj7.s1(this.currentAccount).n4.w.f();
            while (arrayList.size() > f) {
                jo4.v(1, arrayList);
            }
            if (!arrayList.isEmpty()) {
                am9Var.t(arrayList);
            }
        }
        String queryParameter = uri.getQueryParameter("sort");
        if ("date".equals(queryParameter)) {
            am9Var.w(zl9.d);
        } else if ("price_asc".equals(queryParameter)) {
            am9Var.w(zl9.b);
        } else if ("price_desc".equals(queryParameter)) {
            am9Var.w(zl9.c);
        } else if ("number".equals(queryParameter)) {
            am9Var.w(zl9.e);
        }
        String queryParameter2 = uri.getQueryParameter("currency");
        if ("stars".equals(queryParameter2)) {
            am9Var.u(true, false, false);
        } else if ("all".equals(queryParameter2)) {
            am9Var.u(true, true, true);
        }
        HashSet n02 = n0(uri.getQueryParameter("model"));
        HashSet n03 = n0(uri.getQueryParameter("backdrop"));
        HashSet n04 = n0(uri.getQueryParameter("symbol"));
        lp3 lp3Var = new lp3((Object) n02, (Object) n03, (Object) n04, (byte) 29);
        if (!n02.isEmpty() || !n03.isEmpty() || !n04.isEmpty()) {
            this.O = lp3Var;
        }
        am9Var.C = false;
        if (am9Var.D) {
            am9Var.r();
        }
    }

    public final boolean b0(TL_stars.StarGiftAttribute starGiftAttribute) {
        boolean z;
        boolean z2;
        boolean z3 = starGiftAttribute instanceof TL_stars.starGiftAttributeModel;
        am9 am9Var = this.d;
        int i = 0;
        if (z3) {
            TLRPC.Document document = ((TL_stars.starGiftAttributeModel) starGiftAttribute).document;
            if (document != null) {
                ArrayList arrayList = am9Var.g;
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
            ArrayList arrayList2 = am9Var.g;
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                TLRPC.Document document3 = ((TL_stars.starGiftAttributeModel) obj2).document;
                if (document3 != null) {
                    long j = document3.id;
                    if (j != document.id) {
                        am9Var.k.add(Long.valueOf(j));
                    }
                }
            }
        } else if (starGiftAttribute instanceof TL_stars.starGiftAttributeBackdrop) {
            int i3 = ((TL_stars.starGiftAttributeBackdrop) starGiftAttribute).backdrop_id;
            ArrayList arrayList3 = am9Var.h;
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
            ArrayList arrayList4 = am9Var.h;
            int size4 = arrayList4.size();
            while (i < size4) {
                Object obj4 = arrayList4.get(i);
                i++;
                int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                if (i5 != i3) {
                    am9Var.l.add(Integer.valueOf(i5));
                }
            }
        } else {
            if (!(starGiftAttribute instanceof TL_stars.starGiftAttributePattern)) {
                return false;
            }
            TLRPC.Document document4 = ((TL_stars.starGiftAttributePattern) starGiftAttribute).document;
            if (document4 != null) {
                ArrayList arrayList5 = am9Var.i;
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
            ArrayList arrayList6 = am9Var.i;
            int size6 = arrayList6.size();
            while (i < size6) {
                Object obj6 = arrayList6.get(i);
                i++;
                TLRPC.Document document6 = ((TL_stars.starGiftAttributePattern) obj6).document;
                if (document6 != null) {
                    long j2 = document6.id;
                    if (j2 != document4.id) {
                        am9Var.m.add(Long.valueOf(j2));
                    }
                }
            }
        }
        am9Var.r();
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

    /* JADX WARN: Type inference failed for: r4v2, types: [jl9] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new rw8(this, (byte) 8));
        this.simpleActionBar.setTitle(ki6.M0(2131742595, null));
        final byte b = 0;
        g7b.v(this.currentAccount, false).U();
        FrameLayout frameLayout = new FrameLayout(context);
        izb.h(gyb.U6, getResourceProvider(), frameLayout);
        this.fragmentView = frameLayout;
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        za zaVar = new za((e) this, (e) this, (vmc) new ir8(this, (byte) 10), (anc) new gl9(this), (bnc) new ld8(this, (byte) 23), (byte) 4);
        this.h = zaVar;
        zaVar.h3.r = false;
        zaVar.setSpanCount(3);
        this.h.i(new js1((byte) 11));
        this.h.k(new cp7(this, (byte) 14));
        frameLayout.addView(this.h, l3f.e(-1, -1, uv7.D1));
        m09 m09Var = new m09(context, new View.OnClickListener(this) { // from class: jl9
            public final /* synthetic */ km9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b2 = b;
                km9 km9Var = this.b;
                switch (b2) {
                    case 0:
                        am9 am9Var = km9Var.d;
                        if (km9Var.i0() || !TextUtils.isEmpty(am9Var.c)) {
                            am9Var.j();
                        } else {
                            am9Var.s = am9Var.g();
                            am9Var.t = am9Var.h();
                            am9Var.u = true;
                        }
                        km9Var.d0();
                        break;
                    default:
                        am9 am9Var2 = km9Var.d;
                        if (am9Var2.o()) {
                            am9Var2.u(true, true, true);
                        } else {
                            am9Var2.u(true, false, false);
                        }
                        km9Var.B0();
                        break;
                }
            }
        }, this.resourceProvider);
        this.w = m09Var;
        this.x = false;
        m09Var.setAlpha(0.0f);
        this.w.setScaleX(0.95f);
        this.w.setScaleY(0.95f);
        this.w.setVisibility(8);
        frameLayout.addView(this.w, l3f.e(-1, -1, uv7.D1));
        am9 am9Var = this.d;
        final byte b2 = 1;
        if (am9Var.e.isEmpty() && !am9Var.y && am9Var.z) {
            A0(true);
        }
        View view = new View(context);
        this.n = view;
        frameLayout.addView(view, l3f.e(-1, 0, 48));
        baseSimpleGlass.j(frameLayout, this.h, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setButtonsGlass(baseSimpleGlass.d);
        View view2 = this.n;
        view2.setBackground(baseSimpleGlass.b(view2));
        this.simpleActionBar.setBackground(null);
        l15 l15Var = new l15(this, baseSimpleGlass, this.resourceProvider, this.I);
        this.y = l15Var;
        this.simpleActionBar.addView(l15Var.g, l3f.e(-2, 58, 53));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(bm.M(4.0f), 0, bm.M(15.0f), 0);
        linearLayout.setOrientation(0);
        yi2 yi2Var = new yi2(24, this.resourceProvider, context);
        this.s = yi2Var;
        yi2Var.b(gyb.b7, gyb.d7, gyb.e7);
        yi2Var.setDrawUnchecked(true);
        yi2Var.a(am9Var.o(), false);
        yi2Var.setDrawBackgroundAsArc(10);
        yi2Var.setTranslationX(bm.M(4.0f));
        yi2Var.setScaleX(0.8f);
        yi2Var.setScaleY(0.8f);
        linearLayout.addView(yi2Var, l3f.r(26, 26, 16));
        TextView textView = new TextView(context);
        izb.X(textView, gyb.A6, this.resourceProvider);
        zu2.p(14.0f, 1, 2131749366, textView, null);
        linearLayout.addView(textView, l3f.t(-2, -2, 16, 9, 0, 0, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        View view3 = this.r;
        rm0 c = baseSimpleGlass.c.c(view3, null, false);
        c.q(u4e.l(this.resourceProvider));
        c.r(bm.M(8.0f));
        c.s(bm.M(20.0f));
        view3.setBackground(c);
        this.r.setOnClickListener(new View.OnClickListener(this) { // from class: jl9
            public final /* synthetic */ km9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                byte b22 = b2;
                km9 km9Var = this.b;
                switch (b22) {
                    case 0:
                        am9 am9Var2 = km9Var.d;
                        if (km9Var.i0() || !TextUtils.isEmpty(am9Var2.c)) {
                            am9Var2.j();
                        } else {
                            am9Var2.s = am9Var2.g();
                            am9Var2.t = am9Var2.h();
                            am9Var2.u = true;
                        }
                        km9Var.d0();
                        break;
                    default:
                        am9 am9Var22 = km9Var.d;
                        if (am9Var22.o()) {
                            am9Var22.u(true, true, true);
                        } else {
                            am9Var22.u(true, false, false);
                        }
                        km9Var.B0();
                        break;
                }
            }
        });
        this.r.addView(linearLayout, l3f.c(-1.0f, -2));
        v9f.b(this.r, 0.04f, 1.5f);
        frameLayout.addView(this.r, l3f.e(-2, 56, 81));
        if (!am9Var.g() || (!am9Var.h() && !am9Var.f())) {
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
        rn4 rn4Var = new rn4(getParentActivity());
        this.F = rn4Var;
        frameLayout.addView(rn4Var, l3f.c(-1.0f, -1));
        onInsets(0, 0, 0, 0);
        B0();
        return frameLayout;
    }

    public final void d0() {
        this.M = null;
        this.O = null;
        l15 l15Var = this.y;
        if (l15Var != null) {
            l15Var.j();
        }
        am9 am9Var = this.d;
        am9Var.k.clear();
        am9Var.l.clear();
        am9Var.m.clear();
        HashSet hashSet = new HashSet(am9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        boolean equals = hashSet.equals(new HashSet(arrayList));
        boolean isEmpty = TextUtils.isEmpty(am9Var.c);
        am9Var.v(null);
        if (!equals) {
            ArrayList arrayList2 = new ArrayList();
            if (j != 0) {
                arrayList2.add(Long.valueOf(j));
            }
            am9Var.t(arrayList2);
        } else if (isEmpty) {
            am9Var.r();
        }
        B0();
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        l15 l15Var = this.y;
        if (l15Var != null) {
            if (i == uv7.B3) {
                l15Var.k();
            } else if (i == uv7.I3) {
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
            x05 x05Var = new x05();
            x05Var.a = starGift.id;
            x05Var.b = starGift.title;
            x05Var.d = starGift.getDocument();
            x05Var.c = (int) starGift.availability_resale;
            x05Var.h = y0(starGift.resell_min_stars);
            x05Var.j = starGift.is_new;
            arrayList.add(x05Var);
        }
        return arrayList;
    }

    public final int g0() {
        am9 am9Var = this.d;
        return am9Var.p.hashCode() + ((am9Var.o.hashCode() + ((am9Var.n.hashCode() + ((am9Var.i.size() + ((am9Var.h.size() + (am9Var.g.size() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final ArrayList h0() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        ArrayList arrayList2 = g7b.v(this.currentAccount, false).H;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
            if ((starGift instanceof TL_stars.TL_starGift) && (starGift.availability_resale > 0 || this.d.k(starGift.id))) {
                arrayList.add(starGift);
            }
        }
        Collections.sort(arrayList, new qs7((byte) 18));
        return arrayList;
    }

    public final boolean i0() {
        am9 am9Var = this.d;
        HashSet hashSet = new HashSet(am9Var.b);
        ArrayList arrayList = new ArrayList();
        long j = this.b;
        if (j != 0) {
            arrayList.add(Long.valueOf(j));
        }
        return (hashSet.equals(new HashSet(arrayList)) && am9Var.k.isEmpty() && am9Var.l.isEmpty() && am9Var.m.isEmpty()) ? false : true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return (getLastStoryViewer() == null || getLastStoryViewer().H0) && hp2.h(getThemedColor(gyb.U6)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0() {
        int M0;
        am9 am9Var = this.d;
        return (am9Var.y || am9Var.z || !(this.h.getLayoutManager() instanceof qb6) || (M0 = ((qb6) this.h.getLayoutManager()).M0()) == -1 || M0 < am9Var.e.size() - 1) ? false : true;
    }

    public final void k0(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, boolean z) {
        if (j == ilc.h(this.currentAccount).e()) {
            this.d.s(tL_starGiftUnique);
            m41 b0 = m41.b0(this);
            TLRPC.Document document = tL_starGiftUnique.getDocument();
            String M0 = ki6.M0(2131752862, null);
            StringBuilder sb = new StringBuilder();
            sb.append(tL_starGiftUnique.title);
            sb.append(" #");
            e41 O = b0.O(document, M0, ki6.a0(null, null, 2131752863, g37.m(tL_starGiftUnique.num, ',', sb)));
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
        ml9 ml9Var = new ml9(bundle, tL_starGiftUnique, j);
        ir5 ir5Var = this.parentLayout;
        if (ir5Var == null || !((ActionBarLayout) ir5Var).b) {
            presentFragment(ml9Var, true, z);
        } else {
            Dialog dialog = this.parentDialog;
            if ((dialog instanceof vy0) && z) {
                ((vy0) dialog).M0 = true;
            }
            finishFragment();
            e S = LaunchActivity.S();
            if (S != null) {
                S.presentFragment(ml9Var, false, z);
            }
        }
        cnc cncVar = this.f;
        if (cncVar != null) {
            cncVar.a(Boolean.valueOf(z));
        }
    }

    public final void l0(HashSet hashSet) {
        am9 am9Var = this.d;
        if (hashSet.equals(new HashSet(am9Var.b))) {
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
        int f = oj7.s1(this.currentAccount).n4.w.f();
        if (arrayList.size() > f) {
            while (arrayList.size() > f) {
                jo4.v(1, arrayList);
            }
            m41.b0(this).Q(R.raw.chats_infotip, 36, ki6.H(',', "Gift2ResaleCollectionsLimit", f)).j();
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            Long l = (Long) obj2;
            long longValue = l.longValue();
            if (!am9Var.b.contains(l)) {
                this.y.x.q(longValue);
            }
        }
        am9Var.t(arrayList);
        B0();
    }

    public final void o0(kic kicVar) {
        Object obj = kicVar.H;
        if (obj instanceof TL_stars.TL_starGiftUnique) {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
            v4b v4bVar = new v4b(getParentActivity(), this.currentAccount, this.a, this.resourceProvider, null);
            v4bVar.m2();
            v4bVar.d2 = this.e;
            v4bVar.M2 = new gl9(this);
            l15 l15Var = this.y;
            if (l15Var != null) {
                l15Var.i(l15Var.m.getText().toString().trim());
            }
            v4bVar.i2(tL_starGiftUnique.slug, tL_starGiftUnique, this.d);
            v4bVar.L2 = new gl9(this);
            showDialog(v4bVar);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        l15 l15Var = this.y;
        if (l15Var == null || !l15Var.m.hasFocus()) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        l15 l15Var2 = this.y;
        if (!l15Var2.m.hasFocus()) {
            return false;
        }
        bm.w1(l15Var2.m);
        l15Var2.g();
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().a(this, uv7.B3);
        getNotificationCenter().a(this, uv7.I3);
        g7b.v(this.currentAccount, false).m();
        g7b.v(this.currentAccount, true).m();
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
        getNotificationCenter().n(this, uv7.B3);
        getNotificationCenter().n(this, uv7.I3);
        l15 l15Var = this.y;
        if (l15Var != null) {
            bm.r(l15Var.J);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        eva evaVar = this.simpleActionBar;
        if (evaVar != null && evaVar.getOccupyStatusBar()) {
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
        b15 b15Var = new b15(getParentActivity(), i, ki6.M0(z ? 2131749398 : 2131749379, null), ki6.M0(z ? 2131749676 : 2131749673, null), z ? u0() : w0(), new va((byte) 6, this, z), this.resourceProvider);
        ky6 ky6Var = new ky6((Object) this, z, (Object) b15Var, (byte) 17);
        ky6Var.run();
        x0(b15Var, ky6Var);
    }

    public final void r0() {
        b15 b15Var = new b15(getParentActivity(), 0, ki6.M0(2131749683, null), ki6.M0(2131745476, null), new HashSet(this.d.b), new hl9(this, (byte) 1), this.resourceProvider);
        int f = oj7.s1(this.currentAccount).n4.w.f();
        String H = ki6.H(',', "Gift2ResaleCollectionsLimit", f);
        b15Var.n1 = Math.max(1, f);
        b15Var.o1 = H;
        b15Var.D0(e0());
        x0(b15Var, new gk9(this, b15Var, (byte) 5));
    }

    public final void t0() {
        am9 am9Var = this.d;
        if (am9Var.m()) {
            zu2.u(null, 2131749679, m41.b0(this), R.raw.info, 36);
            return;
        }
        long longValue = ((Long) am9Var.b.get(0)).longValue();
        b15 b15Var = new b15(getParentActivity(), 1, ki6.M0(2131749381, null), ki6.M0(2131749674, null), v0(), new hl9(this, (byte) 0), this.resourceProvider);
        HashMap hashMap = new HashMap();
        boolean[] zArr = new boolean[1];
        xa8 xa8Var = new xa8((Object) this, (Object) hashMap, (Object) b15Var, (byte) 27);
        TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
        getresalestargifts.gift_id = longValue;
        getresalestargifts.offset = "";
        getresalestargifts.limit = 100;
        getresalestargifts.sort_by_price = true;
        am9Var.x(getresalestargifts);
        this.L.add(Integer.valueOf(getConnectionsManager().sendRequest(getresalestargifts, new jv0((Object) hashMap, (Object) zArr, (Object) b15Var, (Object) xa8Var, (byte) 18))));
        b15Var.l1 = new xp1(this, zArr, b15Var, longValue, hashMap, (byte) 1);
        xa8Var.run();
        x0(b15Var, xa8Var);
    }

    public final HashSet u0() {
        HashSet hashSet = new HashSet();
        am9 am9Var = this.d;
        if (!am9Var.l.isEmpty()) {
            ArrayList arrayList = am9Var.h;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (!am9Var.l.contains(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id))) {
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
        am9 am9Var = this.d;
        if (!am9Var.k.isEmpty()) {
            ArrayList arrayList = am9Var.g;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj;
                TLRPC.Document document = stargiftattributemodel.document;
                if (document != null && !am9Var.k.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributemodel.document.id));
                }
            }
        }
        return hashSet;
    }

    public final HashSet w0() {
        HashSet hashSet = new HashSet();
        am9 am9Var = this.d;
        if (!am9Var.m.isEmpty()) {
            ArrayList arrayList = am9Var.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null && !am9Var.m.contains(Long.valueOf(document.id))) {
                    hashSet.add(Long.valueOf(stargiftattributepattern.document.id));
                }
            }
        }
        return hashSet;
    }

    public final void x0(b15 b15Var, Runnable runnable) {
        i15 i15Var;
        this.K = g0();
        gk9 gk9Var = new gk9(b15Var, runnable, (byte) 6);
        this.J = gk9Var;
        l15 l15Var = this.y;
        gk9 gk9Var2 = new gk9(this, gk9Var, (byte) 7);
        s9d s9dVar = l15Var.G;
        l15Var.G = null;
        final si4 si4Var = new si4(s9dVar, gk9Var2, (byte) 12);
        final byte b = 1;
        b15Var.Q0 = true;
        final byte b2 = 0;
        b15Var.G0 = new DialogInterface.OnDismissListener() { // from class: f15
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b3 = b2;
                si4 si4Var2 = si4Var;
                switch (b3) {
                    case 0:
                        si4Var2.run();
                        break;
                    default:
                        si4Var2.run();
                        break;
                }
            }
        };
        if (l15Var.b.showDialog(b15Var, new DialogInterface.OnDismissListener() { // from class: f15
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                byte b3 = b;
                si4 si4Var2 = si4Var;
                switch (b3) {
                    case 0:
                        si4Var2.run();
                        break;
                    default:
                        si4Var2.run();
                        break;
                }
            }
        }) == null) {
            if (this.J == gk9Var) {
                this.J = null;
            }
        } else {
            if (s9dVar == null || (i15Var = (i15) s9dVar.d) == null) {
                return;
            }
            i15Var.b(true);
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
        v15 v15Var;
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (this.h == null || this.y == null) {
            return;
        }
        int h = (oh0.h(this.G) - this.G) - ((a.getCurrentActionBarHeight() - bm.M(46.0f)) / 2);
        sg9 layoutManager = this.h.getLayoutManager();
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
            l15 l15Var = this.y;
            int M2 = bm.M(7.0f);
            v15Var = l15Var.i;
            if (v15Var.getVisibility() == 0) {
                float alpha = v15Var.getAlpha();
                float f3 = M2;
                float f4 = v15Var.s;
                if (f4 < 0.0f) {
                    f4 = v15Var.getHeight();
                }
                i2 = Math.round(((f3 + f4) - (l15Var.a << 1)) * alpha);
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
        l15 l15Var2 = this.y;
        int M22 = bm.M(7.0f);
        v15Var = l15Var2.i;
        if (v15Var.getVisibility() == 0) {
        }
        i = M3 + i2;
        layoutParams = this.n.getLayoutParams();
        if (layoutParams.height == i) {
        }
    }

    public km9(long j, String str, long j2, cyb cybVar) {
        super(null);
        this.I = new ll9(this);
        this.L = new ArrayList();
        this.a = j;
        this.c = str;
        this.b = j2;
        this.resourceProvider = cybVar;
        am9 am9Var = new am9(this.currentAccount, j2, new hl9(this, (byte) 2));
        this.d = am9Var;
        am9Var.q(false);
    }
}
