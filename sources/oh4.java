// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class oh4 extends FrameLayout implements xue, fq7, s84 {
    public static final SpannableStringBuilder[] w0 = new SpannableStringBuilder[3];
    public ei4 H;
    public long I;
    public long J;
    public long K;
    public long L;
    public String M;
    public boolean N;
    public final Activity O;
    public final e P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public int V;
    public final jh4 W;
    public final wn0 a;
    public final xc a0;
    public final pv b;
    public final st b0;
    public final r0b c;
    public final lh4 c0;
    public z79 d;
    public final mh4 d0;
    public bh4 e;
    public final lh4 e0;
    public final ArrayList f;
    public final lh4 f0;
    public final ArrayList g0;
    public final SparseArray h;
    public final ArrayList h0;
    public boolean i0;
    public final zq3 j0;
    public final eh4 k0;
    public hh4 l0;
    public xw9 m0;
    public final ArrayList n;
    public final h66 n0;
    public final fh4 o0;
    public final ep p0;
    public final ih4 q0;
    public final HashMap r;
    public final mw3 r0;
    public byte s;
    public nh4 s0;
    public boolean t0;
    public int u0;
    public boolean v0;
    public int w;
    public String x;
    public String y;

    public oh4(e eVar) {
        super(eVar.getParentActivity());
        byte b = 0;
        this.a = new wn0(0, this, q33.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.W = new jh4(0, 0L);
        this.g0 = new ArrayList();
        this.h0 = new ArrayList();
        this.j0 = new zq3(this, (byte) 9);
        this.k0 = new eh4(this);
        this.p0 = new ep((int[]) null);
        this.r0 = new mw3((Object) this, (byte) 28);
        this.P = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.O = parentActivity;
        fwe.h(eve.X5, null, this);
        pv pvVar = new pv((byte) 19, (Context) parentActivity, (Object) this);
        this.b = pvVar;
        pvVar.setOnItemClickListener(new ah4(this, b));
        pvVar.setOnItemLongClickListener(new o53((Object) this, (byte) 8));
        h66 h66Var = new h66();
        this.n0 = h66Var;
        pvVar.setLayoutManager(h66Var);
        fh4 fh4Var = new fh4(b, parentActivity, this);
        this.o0 = fh4Var;
        addView(fh4Var);
        addView(pvVar);
        pvVar.setSectionsType(2);
        pvVar.setSkipDrawSection(true);
        pvVar.setOnScrollListener(new un2(this, (byte) 14));
        ih4 ih4Var = new ih4(parentActivity);
        this.q0 = ih4Var;
        String u = md6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(ih4Var.c, u)) {
            ih4Var.c = u;
            ih4Var.a.t(u, true, true);
        }
        addView(ih4Var, f2i.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.a0 = new xc(this, (byte) 10);
        this.b0 = new st((byte) 7, getContext(), (Object) this);
        this.c0 = new lh4(this, getContext(), 1);
        this.d0 = new mh4(this, getContext());
        this.e0 = new lh4(this, getContext(), 4);
        this.f0 = new lh4(this, getContext(), 2);
        r0b r0bVar = new r0b(parentActivity, fh4Var, 1, null);
        this.c = r0bVar;
        addView(r0bVar);
        pvVar.setEmptyView(r0bVar);
        r0bVar.setVisibility(8);
        a();
    }

    public static CharSequence b(n57 n57Var, boolean z) {
        return c(n57Var, z, 0, null);
    }

    public static CharSequence c(n57 n57Var, boolean z, int i, TextPaint textPaint) {
        a9c a9cVar;
        jlb O0;
        jlb O02;
        w8d w8dVar;
        xvb g;
        xvb g2;
        int i2;
        if (n57Var == null || (a9cVar = n57Var.k) == null) {
            return "";
        }
        if (n57.o4(a9cVar)) {
            o29 c = p29.f(n57Var.K1).c(n57.N1(n57Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (n57Var.E4()) {
            return n57Var.b1 ? md6.M0(2131744675, null) : n57Var.U0 ? md6.M0(2131744676, null) : md6.M0(2131744677, null);
        }
        SpannableStringBuilder[] spannableStringBuilderArr = w0;
        if (spannableStringBuilderArr[i] == null) {
            spannableStringBuilderArr[i] = new SpannableStringBuilder(">");
            if (i == 0) {
                i2 = R.drawable.attach_arrow_right;
            } else if (i == 1) {
                i2 = R.drawable.msg_mini_arrow_mediathin;
            } else {
                if (i != 2) {
                    return "";
                }
                i2 = R.drawable.msg_mini_arrow_mediabold;
            }
            jm2 jm2Var = new jm2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                jm2Var.L = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(jm2Var, 0, spannableStringBuilder.length(), 0);
        }
        a9c a9cVar2 = n57Var.k;
        if (a9cVar2.saved_peer_id != null) {
            if (n57Var.X1() >= 0) {
                w8dVar = rd7.w1(yhf.w0).b2(Long.valueOf(n57Var.X1()));
                O0 = null;
            } else if (n57Var.X1() < 0) {
                O0 = rd7.w1(yhf.w0).O0(Long.valueOf(-n57Var.X1()));
                w8dVar = null;
                O02 = null;
            } else {
                w8dVar = null;
                O0 = null;
            }
            O02 = O0;
        } else {
            w8d b2 = a9cVar2.from_id.user_id != 0 ? rd7.w1(yhf.w0).b2(Long.valueOf(n57Var.k.from_id.user_id)) : null;
            O0 = n57Var.k.from_id.chat_id != 0 ? rd7.w1(yhf.w0).O0(Long.valueOf(n57Var.k.peer_id.chat_id)) : null;
            if (O0 == null) {
                O0 = n57Var.k.from_id.channel_id != 0 ? rd7.w1(yhf.w0).O0(Long.valueOf(n57Var.k.peer_id.channel_id)) : null;
            }
            O02 = n57Var.k.peer_id.channel_id != 0 ? rd7.w1(yhf.w0).O0(Long.valueOf(n57Var.k.peer_id.channel_id)) : null;
            if (O02 == null) {
                O02 = n57Var.k.peer_id.chat_id != 0 ? rd7.w1(yhf.w0).O0(Long.valueOf(n57Var.k.peer_id.chat_id)) : null;
            }
            if (!lc2.V(O02) && !z) {
                O02 = null;
            }
            w8dVar = b2;
        }
        if (w8dVar != null) {
            if (O02 != null) {
                CharSequence charSequence2 = O02.title;
                if (lc2.c0(O02) && (g2 = rd7.w1(yhf.w0).m4.g(O02.id, n57.j2(n57Var.K1, n57Var.k, true, false))) != null) {
                    charSequence2 = dp4.j(g2, null, null);
                }
                CharSequence m = lw3.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(lw3.m(hif.k(w8dVar, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = lw3.m(hif.r(w8dVar), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (O0 != null) {
            CharSequence charSequence3 = O0.title;
            if (lc2.c0(O0) && (g = rd7.w1(yhf.w0).m4.g(O0.id, n57.j2(n57Var.K1, n57Var.k, true, false))) != null) {
                charSequence3 = dp4.j(g, null, null);
            }
            charSequence = lw3.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        float f = this.a.e;
        ih4 ih4Var = this.q0;
        ih4Var.setTranslationY((1.0f - f) * (-pm.M(24.0f)));
        ih4Var.setAlpha(f);
        ih4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.Y6));
        hashSet.add(Integer.valueOf(eve.Z6));
        hashSet.add(Integer.valueOf(eve.e7));
        hashSet.add(Integer.valueOf(eve.N8));
        hashSet.add(Integer.valueOf(eve.W8));
        hashSet.add(Integer.valueOf(eve.X8));
        hashSet.add(Integer.valueOf(eve.w9));
        hashSet.add(Integer.valueOf(eve.v9));
        hashSet.add(Integer.valueOf(eve.t9));
        hashSet.add(Integer.valueOf(eve.u9));
        hashSet.add(Integer.valueOf(eve.s9));
        hashSet.add(Integer.valueOf(eve.r9));
        hashSet.add(Integer.valueOf(eve.q9));
        hashSet.add(Integer.valueOf(eve.p9));
        hashSet.add(Integer.valueOf(eve.o9));
        hashSet.add(Integer.valueOf(eve.n9));
        hashSet.add(Integer.valueOf(eve.m9));
        hashSet.add(Integer.valueOf(eve.k9));
        hashSet.add(Integer.valueOf(eve.j9));
        hashSet.add(Integer.valueOf(eve.d9));
        hashSet.add(Integer.valueOf(eve.g9));
        hashSet.add(Integer.valueOf(eve.a9));
        hashSet.add(Integer.valueOf(eve.c9));
        hashSet.add(Integer.valueOf(eve.T8));
        hashSet.add(Integer.valueOf(eve.R8));
        hashSet.add(Integer.valueOf(eve.V8));
        hashSet.add(Integer.valueOf(eve.U8));
        hashSet.add(Integer.valueOf(eve.Q8));
        hashSet.add(Integer.valueOf(eve.P8));
        hashSet.add(Integer.valueOf(eve.O8));
        hashSet.add(Integer.valueOf(eve.D7));
        hashSet.add(Integer.valueOf(eve.A6));
        hashSet.add(Integer.valueOf(eve.si));
        hashSet.add(Integer.valueOf(eve.ti));
        hashSet.add(Integer.valueOf(eve.E6));
        hashSet.add(Integer.valueOf(eve.D6));
        hashSet.add(Integer.valueOf(eve.t6));
        hashSet.add(Integer.valueOf(eve.kj));
        hashSet.add(Integer.valueOf(eve.ri));
        hashSet.add(Integer.valueOf(eve.u6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (lc2.S(yhf.w0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        z79 z79Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            n57 n57Var = (n57) arrayList2.get(i2);
            a9c a9cVar = n57Var.k;
            String str = n57Var.Y;
            long E0 = n57.E0(a9cVar);
            if (E0 < 0) {
                i = (int) (-E0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (n57Var.j1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(n57Var.j1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(n57Var);
                        if (arrayList3.size() == 0) {
                            this.n.remove(str);
                            hashMap.remove(str);
                        }
                        i2--;
                        this.S--;
                        z = true;
                    }
                }
            }
            i2++;
        }
        if (!z || (z79Var = this.d) == null) {
            return;
        }
        z79Var.f();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.r4) {
            pv pvVar = this.b;
            int childCount = pvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (pvVar.getChildAt(i3) instanceof fg3) {
                    ((fg3) pvVar.getChildAt(i3)).h0(0, true);
                }
                pvVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, n57 n57Var, int i2) {
        String str;
        if (n57Var != null) {
            if (this.s0.r()) {
                this.s0.h(n57Var, view, i2);
                return;
            }
            if (view instanceof fg3) {
                this.s0.l(n57Var);
                return;
            }
            byte b = this.H.d;
            eh4 eh4Var = this.k0;
            ArrayList arrayList = this.f;
            e eVar = this.P;
            if (b == 0) {
                PhotoViewer.s0().U1(null, eVar, null);
                PhotoViewer.s0().o1(arrayList, i, 0L, 0L, 0L, eh4Var);
                this.V = PhotoViewer.s0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof wda) {
                    ((wda) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof aea) {
                    aea aeaVar = (aea) view;
                    dsb I0 = n57Var.I0();
                    if (!aeaVar.K) {
                        if (aeaVar.J) {
                            sc4.I(l5.a(yhf.w0).a).g(I0);
                            aeaVar.g(true);
                            return;
                        } else {
                            n57 message = aeaVar.getMessage();
                            message.P = true;
                            sc4.I(l5.a(yhf.w0).a).a0(I0, message, 0, 0);
                            aeaVar.g(true);
                            return;
                        }
                    }
                    if (!n57Var.x()) {
                        pm.u2(n57Var, this.O, eVar);
                        return;
                    }
                    PhotoViewer.s0().U1(null, eVar, null);
                    int indexOf = arrayList.indexOf(n57Var);
                    if (indexOf >= 0) {
                        PhotoViewer.s0().U1(null, eVar, null);
                        PhotoViewer.s0().o1(arrayList, indexOf, 0L, 0L, 0L, eh4Var);
                        this.V = PhotoViewer.s0().c;
                        return;
                    } else {
                        ArrayList u = tm6.u(n57Var);
                        PhotoViewer.s0().U1(null, eVar, null);
                        PhotoViewer.s0().o1(u, 0, 0L, 0L, 0L, eh4Var);
                        this.V = PhotoViewer.s0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    fec fecVar = n57Var.k.media;
                    xcd xcdVar = fecVar != null ? fecVar.webpage : null;
                    if (xcdVar == null || (xcdVar instanceof idd)) {
                        str = null;
                    } else {
                        if (xcdVar.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(n57Var) == null) {
                                eVar.createArticleViewer(false).L(n57Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = xcdVar.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            ew3.E0(this.P, n57Var, this.k0, xcdVar.site_name, xcdVar.description, xcdVar.url, xcdVar.embed_url, xcdVar.embed_width, xcdVar.embed_height, -1, false);
                            return;
                        }
                        str = xcdVar.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((dea) view).I;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            }
        }
    }

    public final void f(n57 n57Var, View view, int i) {
        if (!this.s0.r()) {
            this.s0.f();
        }
        if (this.s0.r()) {
            this.s0.h(n57Var, view, i);
        }
    }

    public final void g(String str) {
        if (pm.I3(str)) {
            sk.n0(this.P, str, true, true);
        } else {
            i4h.u(this.O, str);
        }
    }

    public ArrayList<hwe> getThemeDescriptions() {
        ArrayList<hwe> arrayList = new ArrayList<>();
        arrayList.add(new hwe(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.b5));
        arrayList.add(new hwe(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.U6));
        int i = eve.c7;
        pv pvVar = this.b;
        arrayList.add(new hwe(pvVar, TLObject.FLAG_13, new Class[]{aea.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i));
        int i2 = eve.e7;
        arrayList.add(new hwe(pvVar, TLObject.FLAG_14, new Class[]{aea.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(pvVar, 8, new Class[]{aea.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (gwe) null, eve.ij));
        arrayList.add(new hwe(pvVar, 0, new Class[]{dc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (gwe) null, eve.b6));
        arrayList.add(new hwe(pvVar, TLObject.FLAG_13, new Class[]{wda.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(pvVar, TLObject.FLAG_14, new Class[]{wda.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i2));
        arrayList.add(new hwe(pvVar, TLObject.FLAG_13, new Class[]{dea.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i));
        arrayList.add(new hwe(pvVar, TLObject.FLAG_14, new Class[]{dea.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, i2));
        r0b r0bVar = this.c;
        arrayList.add(new hwe(r0bVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.A6));
        arrayList.add(new hwe(r0bVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.s6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [bh4, java.lang.Runnable] */
    public final void h(final long j, final long j2, final long j3, final long j4, final ei4 ei4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (ei4Var == null ? (byte) -1 : ei4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.H = ei4Var;
        this.I = j;
        this.J = j2;
        this.L = j3;
        this.K = j4;
        this.M = str2;
        this.N = z;
        bh4 bh4Var = this.e;
        if (bh4Var != null) {
            pm.r(bh4Var);
        }
        zq3 zq3Var = this.j0;
        pm.r(zq3Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.h0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.g0;
        r0b r0bVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (ei4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.Q = true;
            r0bVar.setVisibility(0);
            z79 z79Var = this.d;
            if (z79Var != null) {
                z79Var.f();
            }
            this.T++;
            pv pvVar = this.b;
            if (pvVar.getPinnedHeader() != null) {
                arrayList = arrayList4;
                pvVar.getPinnedHeader().setAlpha(0.0f);
            } else {
                arrayList = arrayList4;
            }
            arrayList3.clear();
            arrayList2.clear();
            if (!z4) {
                return;
            }
        } else if (z2 && !arrayList4.isEmpty()) {
            return;
        } else {
            arrayList = arrayList4;
        }
        this.Q = true;
        z79 z79Var2 = this.d;
        if (z79Var2 != null) {
            z79Var2.f();
        }
        if (!z5) {
            zq3Var.run();
            r0bVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            hh4 hh4Var = this.l0;
            if (hh4Var != null) {
                ((oh3) hh4Var).h(false, null, null, false);
            }
        }
        final int i = this.T + 1;
        this.T = i;
        final int i2 = yhf.w0;
        ?? r0 = new Runnable() { // from class: bh4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                long j5;
                final ei4 ei4Var2;
                long j6;
                int i3;
                int i4;
                int i5;
                uee ueeVar;
                final oh4 oh4Var = oh4.this;
                ArrayList arrayList5 = oh4Var.f;
                long j7 = j;
                long j8 = j2;
                final String str5 = str2;
                ei4 ei4Var3 = ei4Var;
                int i6 = i2;
                long j9 = j3;
                long j10 = j4;
                final boolean z6 = z5;
                ArrayList arrayList6 = null;
                if (j7 == 0 || j8 != 0) {
                    j5 = j7;
                    boolean isEmpty = TextUtils.isEmpty(str5);
                    boolean z7 = z;
                    if (isEmpty) {
                        ei4Var2 = ei4Var3;
                        j6 = j9;
                        i3 = i6;
                        i4 = z7 ? 1 : 0;
                        i5 = 20;
                    } else {
                        ArrayList arrayList7 = new ArrayList();
                        j6 = j9;
                        ei4Var2 = ei4Var3;
                        i3 = i6;
                        i5 = 20;
                        hg7.c0(i6).R0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    uee ueeVar2 = new uee();
                    ueeVar2.limit = i5;
                    ueeVar2.q = str5;
                    ueeVar2.filter = ei4Var2 == null ? new jhc((byte) 2) : ei4Var2.e;
                    ueeVar2.community = rd7.w1(i3).j1(j8);
                    if (j6 > 0) {
                        ueeVar2.min_date = (int) (j6 / 1000);
                    }
                    if (j10 > 0) {
                        ueeVar2.max_date = (int) (j10 / 1000);
                    }
                    if (z6 && str5.equals(oh4Var.x) && !arrayList5.isEmpty()) {
                        n57 n57Var = (n57) b50.g(1, arrayList5);
                        ueeVar2.offset_id = n57Var.j1();
                        ueeVar2.offset_rate = oh4Var.w;
                        ueeVar2.offset_peer = rd7.w1(i3).n1(n57.G1(n57Var.k.peer_id));
                    } else {
                        ueeVar2.offset_rate = 0;
                        ueeVar2.offset_id = 0;
                        ueeVar2.offset_peer = new z2c();
                    }
                    ueeVar2.flags |= 1;
                    ueeVar2.folder_id = i4;
                    ueeVar = ueeVar2;
                } else {
                    ree reeVar = new ree();
                    reeVar.q = str5;
                    reeVar.limit = 20;
                    reeVar.filter = ei4Var3 == null ? new jhc((byte) 2) : ei4Var3.e;
                    reeVar.peer = rd7.w1(l5.a(i6).a).n1(j7);
                    j5 = j7;
                    if (j9 > 0) {
                        reeVar.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        reeVar.max_date = (int) (j10 / 1000);
                    }
                    if (z6 && str5.equals(oh4Var.x) && !arrayList5.isEmpty()) {
                        reeVar.offset_id = ((n57) b50.g(1, arrayList5)).j1();
                    } else {
                        reeVar.offset_id = 0;
                    }
                    ei4Var2 = ei4Var3;
                    j6 = j9;
                    i3 = i6;
                    ueeVar = reeVar;
                }
                final ArrayList arrayList8 = arrayList6;
                oh4Var.x = str5;
                oh4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                gi4.K1(oh4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i7 = i;
                final long j11 = j5;
                final long j12 = j6;
                final int i8 = i3;
                connectionsManager.sendRequestTyped(ueeVar, new qjf() { // from class: ch4
                    @Override // qjf
                    public final void a(Object obj, Object obj2) {
                        final und undVar = (und) obj;
                        final bvb bvbVar = (bvb) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i9 = i8;
                        final String str6 = str5;
                        if (bvbVar == null) {
                            int size = undVar.messages.size();
                            for (int i10 = 0; i10 < size; i10++) {
                                n57 n57Var2 = new n57(i9, undVar.messages.get(i10), false, true);
                                n57Var2.a6(str6, true);
                                arrayList10.add(n57Var2);
                            }
                        }
                        final oh4 oh4Var2 = oh4.this;
                        final int i11 = i7;
                        final boolean z8 = z6;
                        final ei4 ei4Var4 = ei4Var2;
                        final long j13 = j11;
                        final long j14 = j12;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        pm.h3(new Runnable() { // from class: dh4
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:109:0x02d3  */
                            /* JADX WARN: Type inference failed for: r12v12 */
                            /* JADX WARN: Type inference failed for: r12v13, types: [boolean] */
                            /* JADX WARN: Type inference failed for: r12v16 */
                            /* JADX WARN: Type inference failed for: r16v0 */
                            /* JADX WARN: Type inference failed for: r16v1 */
                            /* JADX WARN: Type inference failed for: r16v2 */
                            @Override // java.lang.Runnable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void run() {
                                String str7;
                                View view;
                                int i12;
                                ?? r12;
                                hh4 hh4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                oh4 oh4Var3 = oh4.this;
                                xc xcVar = oh4Var3.a0;
                                st stVar = oh4Var3.b0;
                                ArrayList arrayList15 = oh4Var3.n;
                                SparseArray sparseArray2 = oh4Var3.h;
                                ArrayList arrayList16 = oh4Var3.h0;
                                HashMap hashMap = oh4Var3.r;
                                ArrayList arrayList17 = oh4Var3.g0;
                                ArrayList arrayList18 = oh4Var3.f;
                                pv pvVar2 = oh4Var3.b;
                                r0b r0bVar2 = oh4Var3.c;
                                if (i11 != oh4Var3.T) {
                                    return;
                                }
                                oh4Var3.Q = false;
                                if (bvbVar != null) {
                                    coa coaVar = r0bVar2.d;
                                    x76 x76Var = r0bVar2.e;
                                    coaVar.setText(md6.M0(2131745329, null));
                                    x76Var.setVisibility(0);
                                    x76Var.setText(md6.M0(2131745336, null));
                                    r0bVar2.e(false, true);
                                    return;
                                }
                                r0bVar2.e(false, true);
                                coa coaVar2 = r0bVar2.d;
                                x76 x76Var2 = r0bVar2.e;
                                und undVar2 = undVar;
                                oh4Var3.w = undVar2.next_rate;
                                int i13 = i9;
                                hg7.c0(i13).s1(undVar2.users, undVar2.chats, true, true);
                                rd7.w1(i13).o4(undVar2.users, false);
                                rd7.w1(i13).h4(undVar2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                oh4Var3.S = undVar2.count;
                                String str8 = str6;
                                oh4Var3.U = str8;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    boolean z10 = z9;
                                    n57 n57Var3 = (n57) arrayList19.get(i14);
                                    ArrayList arrayList20 = arrayList19;
                                    String str9 = n57Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str9);
                                    int i15 = i14;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str9, arrayList13);
                                        arrayList15.add(str9);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(n57Var3);
                                    arrayList18.add(n57Var3);
                                    sparseArray2.put(n57Var3.j1(), n57Var3);
                                    if (PhotoViewer.s0().W0()) {
                                        PhotoViewer s0 = PhotoViewer.s0();
                                        int i16 = oh4Var3.V;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = s0.a7;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = s0.b7;
                                        if (i16 == s0.c) {
                                            if (sparseArrayArr[0].indexOfKey(n57Var3.j1()) < 0) {
                                                if (s0.S5) {
                                                    arrayList22.add(n57Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, n57Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(n57Var3.j1(), n57Var3);
                                            } else {
                                                r16 = 0;
                                            }
                                            s0.R5[r16] = arrayList22.size() == s0.L5 ? true : r16;
                                            s0.N1();
                                        }
                                    } else {
                                        arrayList14 = arrayList15;
                                        sparseArray = sparseArray2;
                                    }
                                    i14 = i15 + 1;
                                    arrayList19 = arrayList20;
                                    z9 = z10;
                                    arrayList15 = arrayList14;
                                    sparseArray2 = sparseArray;
                                }
                                boolean z11 = z9;
                                if (arrayList18.size() > oh4Var3.S) {
                                    oh4Var3.S = arrayList18.size();
                                }
                                oh4Var3.R = arrayList18.size() >= oh4Var3.S;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                ei4 ei4Var5 = ei4Var4;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str7 = str8;
                                } else if (ei4Var5 != null) {
                                    if (TextUtils.isEmpty(oh4Var3.U)) {
                                        str7 = str8;
                                        if (j13 == 0 && j14 == 0) {
                                            coaVar2.setText(md6.M0(2131745330, null));
                                            byte b2 = ei4Var5.d;
                                            String M0 = b2 == 1 ? md6.M0(2131745335, null) : b2 == 0 ? md6.M0(2131745333, null) : b2 == 2 ? md6.M0(2131745334, null) : b2 == 3 ? md6.M0(2131745332, null) : md6.M0(2131745331, null);
                                            x76Var2.setVisibility(0);
                                            x76Var2.setText(M0);
                                        }
                                    } else {
                                        str7 = str8;
                                    }
                                    coaVar2.setText(md6.M0(2131745329, null));
                                    x76Var2.setVisibility(0);
                                    x76Var2.setText(md6.M0(2131745336, null));
                                } else {
                                    str7 = str8;
                                    coaVar2.setText(md6.M0(2131745329, null));
                                    x76Var2.setVisibility(8);
                                }
                                if (ei4Var5 != null) {
                                    byte b3 = ei4Var5.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            oh4Var3.d = oh4Var3.c0;
                                        } else if (b3 == 2) {
                                            oh4Var3.d = oh4Var3.d0;
                                        } else if (b3 == 3) {
                                            oh4Var3.d = oh4Var3.e0;
                                        } else if (b3 == 5) {
                                            oh4Var3.d = oh4Var3.f0;
                                        }
                                    } else if (TextUtils.isEmpty(oh4Var3.U)) {
                                        oh4Var3.d = stVar;
                                    } else {
                                        oh4Var3.d = xcVar;
                                    }
                                } else {
                                    oh4Var3.d = xcVar;
                                }
                                d89 adapter = pvVar2.getAdapter();
                                z79 z79Var3 = oh4Var3.d;
                                if (adapter != z79Var3) {
                                    pvVar2.setAdapter(z79Var3);
                                }
                                if (z11) {
                                    view = null;
                                    i12 = 0;
                                } else {
                                    arrayList17.clear();
                                    ArrayList arrayList23 = arrayList11;
                                    if (arrayList23 != null) {
                                        arrayList17.addAll(arrayList23);
                                    }
                                    if (str7 != null && str7.length() >= 3 && (md6.M0(2131745430, null).toLowerCase().startsWith(str7) || "saved messages".startsWith(str7))) {
                                        for (int i17 = 0; i17 < arrayList17.size(); i17++) {
                                            if (!(arrayList17.get(i17) instanceof w8d) || yhf.h(yhf.w0).f().id != ((w8d) arrayList17.get(i17)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, yhf.h(yhf.w0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        oh4Var3.i0 = r12;
                                        if (str7 != null || str7.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (md6.M0(2131754103, null).toLowerCase().startsWith(str7) || "archive".startsWith(str7)) {
                                                oh4Var3.i0 = true;
                                            }
                                        }
                                        hh4Var2 = oh4Var3.l0;
                                        i12 = r12;
                                        if (hh4Var2 != null) {
                                            ((oh3) hh4Var2).h(TextUtils.isEmpty(oh4Var3.U), arrayList17, arrayList16, oh4Var3.i0);
                                            i12 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    oh4Var3.i0 = r12;
                                    if (str7 != null) {
                                    }
                                    view = null;
                                    hh4Var2 = oh4Var3.l0;
                                    i12 = r12;
                                    if (hh4Var2 != null) {
                                    }
                                }
                                int i18 = -1;
                                View view2 = view;
                                for (int i19 = i12; i19 < size2; i19++) {
                                    View childAt = pvVar2.getChildAt(i19);
                                    if (childAt instanceof fl4) {
                                        i18 = RecyclerView.U(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    pvVar2.removeView(view2);
                                }
                                if ((oh4Var3.o0.getVisibility() == 0 && pvVar2.getChildCount() == 0) || (pvVar2.getAdapter() != stVar && view2 != null)) {
                                    oh4Var3.getViewTreeObserver().addOnPreDrawListener(new i32(oh4Var3, (fl4) view2, i18, b));
                                }
                                oh4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        pm.i3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        fh4 fh4Var = this.o0;
        if (ei4Var == null) {
            fh4Var.setViewType(1);
            return;
        }
        byte b = ei4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.M)) {
                fh4Var.setViewType(2);
                return;
            } else {
                fh4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            fh4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            fh4Var.setViewType(4);
        } else if (b == 2) {
            fh4Var.setViewType(5);
        }
    }

    public final void i(hh4 hh4Var, boolean z) {
        this.l0 = hh4Var;
        if (!z || hh4Var == null) {
            return;
        }
        ArrayList arrayList = this.g0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((oh3) hh4Var).h(false, arrayList, this.h0, this.i0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.v0 = z;
        setPadding(0, i, 0, i2);
        pv pvVar = this.b;
        if (z) {
            pvVar.y1(0, i, 0, i2);
        } else {
            pvVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pvVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.v0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = yhf.w0;
        this.u0 = i;
        jq7.f(i).b(this, jq7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.u0).n(this, jq7.r4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        z79 z79Var;
        byte b = this.s;
        byte b2 = 3;
        if (pm.S1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (z79Var = this.d) == this.b0) {
            this.v0 = true;
            z79Var.f();
            this.v0 = false;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.v0) {
            return;
        }
        super.requestLayout();
    }

    public void setBlurredBackgroundDrawableFactory(bn0 bn0Var) {
        en0 en0Var = new en0(null);
        en0Var.e = new ez((byte) 20);
        en0Var.f(385875968, 402653183);
        en0Var.e(385875968, 402653183);
        en0Var.d(0, 0);
        en0Var.f = 1.0f;
        en0Var.h = 1.0f;
        ih4 ih4Var = this.q0;
        zm0 c = bn0Var.c(ih4Var, en0Var, false);
        ih4Var.b = c;
        c.s(pm.M(11.5f));
        ih4Var.b.r(pm.M(5.0f));
    }

    public void setChatPreviewDelegate(xw9 xw9Var) {
        this.m0 = xw9Var;
    }

    public void setUiCallback(nh4 nh4Var) {
        this.s0 = nh4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.t0 = z;
    }

    @Override // xue
    public final void updateColors() {
        try {
            ih4 ih4Var = this.q0;
            if (ih4Var != null) {
                ih4Var.updateColors();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
