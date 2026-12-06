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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gk4 extends FrameLayout implements kvb, ut7, wa4 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public xk4 E;
    public long F;
    public long G;
    public long H;
    public long I;
    public String J;
    public boolean K;
    public final Activity L;
    public final e M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public int S;
    public final yj4 T;
    public final zj4 U;
    public final ek4 V;
    public final bk4 W;
    public final in0 a;
    public final dk4 a0;
    public final xu b;
    public final bk4 b0;
    public final pab c;
    public final bk4 c0;
    public be9 d;
    public final ArrayList d0;
    public pj4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final lw3 g0;
    public final SparseArray h;
    public final sj4 h0;
    public wj4 i0;
    public m4a j0;
    public final l96 k0;
    public final tj4 l0;
    public final io m0;
    public final ArrayList n;
    public final xj4 n0;
    public final dy3 o0;
    public fk4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public gk4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new in0(0, this, n63.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new yj4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new lw3(this, (byte) 5);
        this.h0 = new sj4(this);
        this.m0 = new io((int[]) null);
        this.o0 = new dy3((Object) this, (byte) 26);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        qwb.h(svb.d6, null, this);
        xu xuVar = new xu((byte) 19, (Context) parentActivity, (Object) this);
        this.b = xuVar;
        xuVar.setOnItemClickListener(new n4d(this, (byte) 1));
        xuVar.setOnItemLongClickListener(new v35(this, (byte) 27));
        l96 l96Var = new l96();
        this.k0 = l96Var;
        xuVar.setLayoutManager(l96Var);
        tj4 tj4Var = new tj4((byte) 0, parentActivity, this);
        this.l0 = tj4Var;
        addView(tj4Var);
        addView(xuVar);
        xuVar.setSectionsType(2);
        xuVar.setSkipDrawSection(true);
        xuVar.setOnScrollListener(new uj4(this));
        xj4 xj4Var = new xj4(parentActivity);
        this.n0 = xj4Var;
        String u = fg6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(xj4Var.c, u)) {
            xj4Var.c = u;
            xj4Var.a.t(u, true, true);
        }
        addView(xj4Var, n0f.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new zj4(this);
        this.V = new ek4(this, getContext());
        this.W = new bk4(this, getContext(), 1);
        this.a0 = new dk4(this, getContext());
        this.b0 = new bk4(this, getContext(), 4);
        this.c0 = new bk4(this, getContext(), 2);
        pab pabVar = new pab(parentActivity, tj4Var, 1, null);
        this.c = pabVar;
        addView(pabVar);
        xuVar.setEmptyView(pabVar);
        pabVar.setVisibility(8);
        a();
    }

    public static CharSequence b(k97 k97Var, boolean z) {
        return c(k97Var, z, 0, null);
    }

    public static CharSequence c(k97 k97Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        TLRPC.User user;
        TLRPC.TL_forumTopic f;
        TLRPC.TL_forumTopic f2;
        int i2;
        if (k97Var == null || (message = k97Var.k) == null) {
            return "";
        }
        if (k97.b4(message)) {
            c89 c = d89.f(k97Var.K1).c(k97.J1(k97Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (k97Var.r4()) {
            return k97Var.b1 ? fg6.M0(2131744857, null) : k97Var.U0 ? fg6.M0(2131744858, null) : fg6.M0(2131744859, null);
        }
        SpannableStringBuilder[] spannableStringBuilderArr = t0;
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
            ro2 ro2Var = new ro2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                ro2Var.I = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(ro2Var, 0, spannableStringBuilder.length(), 0);
        }
        TLRPC.Message message2 = k97Var.k;
        if (message2.saved_peer_id != null) {
            if (k97Var.Q1() >= 0) {
                user = qh7.s1(uic.t0).X1(Long.valueOf(k97Var.Q1()));
                M0 = null;
            } else if (k97Var.Q1() < 0) {
                M0 = qh7.s1(uic.t0).M0(Long.valueOf(-k97Var.Q1()));
                user = null;
                M02 = null;
            } else {
                user = null;
                M0 = null;
            }
            M02 = M0;
        } else {
            TLRPC.User X1 = message2.from_id.user_id != 0 ? qh7.s1(uic.t0).X1(Long.valueOf(k97Var.k.from_id.user_id)) : null;
            M0 = k97Var.k.from_id.chat_id != 0 ? qh7.s1(uic.t0).M0(Long.valueOf(k97Var.k.peer_id.chat_id)) : null;
            if (M0 == null) {
                M0 = k97Var.k.from_id.channel_id != 0 ? qh7.s1(uic.t0).M0(Long.valueOf(k97Var.k.peer_id.channel_id)) : null;
            }
            M02 = k97Var.k.peer_id.channel_id != 0 ? qh7.s1(uic.t0).M0(Long.valueOf(k97Var.k.peer_id.channel_id)) : null;
            if (M02 == null) {
                M02 = k97Var.k.peer_id.chat_id != 0 ? qh7.s1(uic.t0).M0(Long.valueOf(k97Var.k.peer_id.chat_id)) : null;
            }
            if (!se2.V(M02) && !z) {
                M02 = null;
            }
            user = X1;
        }
        if (user != null) {
            if (M02 != null) {
                CharSequence charSequence2 = M02.title;
                if (se2.c0(M02) && (f2 = qh7.s1(uic.t0).j4.f(M02.id, k97.c2(k97Var.K1, k97Var.k, true, false))) != null) {
                    charSequence2 = vr4.k(f2, null, null);
                }
                CharSequence m = yx3.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(yx3.m(ijc.k(user, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = yx3.m(ijc.r(user), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (M0 != null) {
            CharSequence charSequence3 = M0.title;
            if (se2.c0(M0) && (f = qh7.s1(uic.t0).j4.f(M0.id, k97.c2(k97Var.K1, k97Var.k, true, false))) != null) {
                charSequence3 = vr4.k(f, null, null);
            }
            charSequence = yx3.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    public final void a() {
        float f = this.a.e;
        xj4 xj4Var = this.n0;
        xj4Var.setTranslationY((1.0f - f) * (-ul.M(24.0f)));
        xj4Var.setAlpha(f);
        xj4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.e7));
        hashSet.add(Integer.valueOf(svb.f7));
        hashSet.add(Integer.valueOf(svb.k7));
        hashSet.add(Integer.valueOf(svb.T8));
        hashSet.add(Integer.valueOf(svb.c9));
        hashSet.add(Integer.valueOf(svb.d9));
        hashSet.add(Integer.valueOf(svb.C9));
        hashSet.add(Integer.valueOf(svb.B9));
        hashSet.add(Integer.valueOf(svb.z9));
        hashSet.add(Integer.valueOf(svb.A9));
        hashSet.add(Integer.valueOf(svb.y9));
        hashSet.add(Integer.valueOf(svb.x9));
        hashSet.add(Integer.valueOf(svb.w9));
        hashSet.add(Integer.valueOf(svb.v9));
        hashSet.add(Integer.valueOf(svb.u9));
        hashSet.add(Integer.valueOf(svb.t9));
        hashSet.add(Integer.valueOf(svb.s9));
        hashSet.add(Integer.valueOf(svb.q9));
        hashSet.add(Integer.valueOf(svb.p9));
        hashSet.add(Integer.valueOf(svb.j9));
        hashSet.add(Integer.valueOf(svb.m9));
        hashSet.add(Integer.valueOf(svb.g9));
        hashSet.add(Integer.valueOf(svb.i9));
        hashSet.add(Integer.valueOf(svb.Z8));
        hashSet.add(Integer.valueOf(svb.X8));
        hashSet.add(Integer.valueOf(svb.b9));
        hashSet.add(Integer.valueOf(svb.a9));
        hashSet.add(Integer.valueOf(svb.W8));
        hashSet.add(Integer.valueOf(svb.V8));
        hashSet.add(Integer.valueOf(svb.U8));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.yi));
        hashSet.add(Integer.valueOf(svb.zi));
        hashSet.add(Integer.valueOf(svb.K6));
        hashSet.add(Integer.valueOf(svb.J6));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.qj));
        hashSet.add(Integer.valueOf(svb.xi));
        hashSet.add(Integer.valueOf(svb.A6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (se2.S(uic.t0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        be9 be9Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            k97 k97Var = (k97) arrayList2.get(i2);
            TLRPC.Message message = k97Var.k;
            String str = k97Var.Y;
            long B0 = k97.B0(message);
            if (B0 < 0) {
                i = (int) (-B0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (k97Var.f1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(k97Var.f1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(k97Var);
                        if (arrayList3.size() == 0) {
                            this.n.remove(str);
                            hashMap.remove(str);
                        }
                        i2--;
                        this.P--;
                        z = true;
                    }
                }
            }
            i2++;
        }
        if (!z || (be9Var = this.d) == null) {
            return;
        }
        be9Var.f();
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.n4) {
            xu xuVar = this.b;
            int childCount = xuVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (xuVar.getChildAt(i3) instanceof sh3) {
                    ((sh3) xuVar.getChildAt(i3)).j0(0, true);
                }
                xuVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, k97 k97Var, int i2) {
        String str;
        if (k97Var != null) {
            if (this.p0.v()) {
                this.p0.o(k97Var, view, i2);
                return;
            }
            if (view instanceof sh3) {
                this.p0.p(k97Var);
                return;
            }
            byte b = this.E.d;
            sj4 sj4Var = this.h0;
            ArrayList arrayList = this.f;
            e eVar = this.M;
            if (b == 0) {
                PhotoViewer.r0().T1(null, eVar, null);
                PhotoViewer.r0().n1(arrayList, i, 0L, 0L, 0L, sj4Var);
                this.S = PhotoViewer.r0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof cma) {
                    ((cma) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof hma) {
                    hma hmaVar = (hma) view;
                    TLRPC.Document F0 = k97Var.F0();
                    if (!hmaVar.H) {
                        if (hmaVar.G) {
                            df4.H(k5.a(uic.t0).a).g(F0);
                            hmaVar.f(true);
                            return;
                        } else {
                            k97 message = hmaVar.getMessage();
                            message.P = true;
                            df4.H(k5.a(uic.t0).a).Z(F0, message, 0, 0);
                            hmaVar.f(true);
                            return;
                        }
                    }
                    if (!k97Var.x()) {
                        ul.s2(k97Var, this.L, eVar);
                        return;
                    }
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = arrayList.indexOf(k97Var);
                    if (indexOf >= 0) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(arrayList, indexOf, 0L, 0L, 0L, sj4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    } else {
                        ArrayList t = xg4.t(k97Var);
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(t, 0, 0L, 0L, 0L, sj4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = k97Var.k.media;
                    TLRPC.WebPage webPage = messageMedia != null ? messageMedia.webpage : null;
                    if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                        str = null;
                    } else {
                        if (webPage.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(k97Var) == null) {
                                eVar.createArticleViewer(false).L(k97Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = webPage.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            rx3.D0(this.M, k97Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                            return;
                        }
                        str = webPage.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((kma) view).F;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                }
            }
        }
    }

    public final void f(k97 k97Var, View view, int i) {
        if (!this.p0.v()) {
            this.p0.i();
        }
        if (this.p0.v()) {
            this.p0.o(k97Var, view, i);
        }
    }

    public final void g(String str) {
        if (ul.F3(str)) {
            xj.n0(this.M, str, true, true);
        } else {
            q11.u(this.L, str);
        }
    }

    public ArrayList<swb> getThemeDescriptions() {
        ArrayList<swb> arrayList = new ArrayList<>();
        arrayList.add(new swb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.h5));
        arrayList.add(new swb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.a7));
        int i = svb.i7;
        xu xuVar = this.b;
        arrayList.add(new swb(xuVar, TLObject.FLAG_13, new Class[]{hma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i));
        int i2 = svb.k7;
        arrayList.add(new swb(xuVar, TLObject.FLAG_14, new Class[]{hma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(xuVar, 8, new Class[]{hma.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (rwb) null, svb.oj));
        arrayList.add(new swb(xuVar, 0, new Class[]{kf6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rwb) null, svb.h6));
        arrayList.add(new swb(xuVar, TLObject.FLAG_13, new Class[]{cma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(xuVar, TLObject.FLAG_14, new Class[]{cma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(xuVar, TLObject.FLAG_13, new Class[]{kma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(xuVar, TLObject.FLAG_14, new Class[]{kma.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i2));
        pab pabVar = this.c;
        arrayList.add(new swb(pabVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.G6));
        arrayList.add(new swb(pabVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.y6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Runnable, pj4] */
    public final void h(final long j, final long j2, final long j3, final long j4, final xk4 xk4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (xk4Var == null ? (byte) -1 : xk4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.E = xk4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        pj4 pj4Var = this.e;
        if (pj4Var != null) {
            ul.r(pj4Var);
        }
        lw3 lw3Var = this.g0;
        ul.r(lw3Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.e0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.d0;
        pab pabVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (xk4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.N = true;
            pabVar.setVisibility(0);
            be9 be9Var = this.d;
            if (be9Var != null) {
                be9Var.f();
            }
            this.Q++;
            xu xuVar = this.b;
            if (xuVar.getPinnedHeader() != null) {
                arrayList = arrayList4;
                xuVar.getPinnedHeader().setAlpha(0.0f);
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
        this.N = true;
        be9 be9Var2 = this.d;
        if (be9Var2 != null) {
            be9Var2.f();
        }
        if (!z5) {
            lw3Var.run();
            pabVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            wj4 wj4Var = this.i0;
            if (wj4Var != null) {
                ((cj3) wj4Var).h(false, null, null, false);
            }
        }
        final int i = this.Q + 1;
        this.Q = i;
        final int i2 = uic.t0;
        ?? r0 = new Runnable() { // from class: pj4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                long j5;
                int i3;
                int i4;
                long j6;
                int i5;
                int i6;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal;
                final gk4 gk4Var = gk4.this;
                ArrayList arrayList5 = gk4Var.f;
                final long j7 = j;
                long j8 = j2;
                String str5 = str2;
                final xk4 xk4Var2 = xk4Var;
                int i7 = i2;
                long j9 = j3;
                long j10 = j4;
                final boolean z6 = z5;
                ArrayList arrayList6 = null;
                if (j7 == 0 || j8 != 0) {
                    boolean isEmpty = TextUtils.isEmpty(str5);
                    boolean z7 = z;
                    if (isEmpty) {
                        j5 = j10;
                        i3 = i7;
                        i4 = z7 ? 1 : 0;
                        j6 = j9;
                        i5 = 20;
                        i6 = 1;
                    } else {
                        ArrayList arrayList7 = new ArrayList();
                        j6 = j9;
                        i5 = 20;
                        j5 = j10;
                        i3 = i7;
                        i6 = 1;
                        gk7.a0(i7).N0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i5;
                    tL_messages_searchGlobal2.q = str5;
                    tL_messages_searchGlobal2.filter = xk4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : xk4Var2.e;
                    tL_messages_searchGlobal2.community = qh7.s1(i3).h1(j8);
                    if (j6 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j6 / 1000);
                    }
                    if (j5 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z6 && str5.equals(gk4Var.x) && !arrayList5.isEmpty()) {
                        k97 k97Var = (k97) f10.g(i6, arrayList5);
                        tL_messages_searchGlobal2.offset_id = k97Var.f1();
                        tL_messages_searchGlobal2.offset_rate = gk4Var.w;
                        tL_messages_searchGlobal2.offset_peer = qh7.s1(i3).j1(k97.C1(k97Var.k.peer_id));
                    } else {
                        tL_messages_searchGlobal2.offset_rate = 0;
                        tL_messages_searchGlobal2.offset_id = 0;
                        tL_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    }
                    tL_messages_searchGlobal2.flags |= i6;
                    tL_messages_searchGlobal2.folder_id = i4;
                    tL_messages_searchGlobal = tL_messages_searchGlobal2;
                } else {
                    TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                    tL_messages_search.q = str5;
                    tL_messages_search.limit = 20;
                    tL_messages_search.filter = xk4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : xk4Var2.e;
                    tL_messages_search.peer = qh7.s1(k5.a(i7).a).j1(j7);
                    if (j9 > 0) {
                        tL_messages_search.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        tL_messages_search.max_date = (int) (j10 / 1000);
                    }
                    if (z6) {
                        str5 = str5;
                        if (str5.equals(gk4Var.x) && !arrayList5.isEmpty()) {
                            tL_messages_search.offset_id = ((k97) f10.g(1, arrayList5)).f1();
                            i3 = i7;
                            j6 = j9;
                            tL_messages_searchGlobal = tL_messages_search;
                        }
                    } else {
                        str5 = str5;
                    }
                    tL_messages_search.offset_id = 0;
                    i3 = i7;
                    j6 = j9;
                    tL_messages_searchGlobal = tL_messages_search;
                }
                final ArrayList arrayList8 = arrayList6;
                gk4Var.x = str5;
                gk4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                zk4.I1(gk4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i8 = i;
                final String str6 = str5;
                final int i9 = i3;
                final long j11 = j6;
                connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new fkc() { // from class: qj4
                    @Override // fkc
                    public final void a(Object obj, Object obj2) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i10 = i9;
                        final String str7 = str6;
                        if (tL_error == null) {
                            int size = messages_messages.messages.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                k97 k97Var2 = new k97(i10, messages_messages.messages.get(i11), false, true);
                                k97Var2.L5(str7, true);
                                arrayList10.add(k97Var2);
                            }
                        }
                        final gk4 gk4Var2 = gk4.this;
                        final int i12 = i8;
                        final boolean z8 = z6;
                        final xk4 xk4Var3 = xk4Var2;
                        final long j12 = j7;
                        final long j13 = j11;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        ul.e3(new Runnable() { // from class: rj4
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
                                String str8;
                                View view;
                                int i13;
                                ?? r12;
                                wj4 wj4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                gk4 gk4Var3 = gk4.this;
                                zj4 zj4Var = gk4Var3.U;
                                ek4 ek4Var = gk4Var3.V;
                                ArrayList arrayList15 = gk4Var3.n;
                                SparseArray sparseArray2 = gk4Var3.h;
                                ArrayList arrayList16 = gk4Var3.e0;
                                HashMap hashMap = gk4Var3.r;
                                ArrayList arrayList17 = gk4Var3.d0;
                                ArrayList arrayList18 = gk4Var3.f;
                                xu xuVar2 = gk4Var3.b;
                                pab pabVar2 = gk4Var3.c;
                                if (i12 != gk4Var3.Q) {
                                    return;
                                }
                                gk4Var3.N = false;
                                if (tL_error != null) {
                                    hxa hxaVar = pabVar2.d;
                                    db6 db6Var = pabVar2.e;
                                    hxaVar.setText(fg6.M0(2131745473, null));
                                    db6Var.setVisibility(0);
                                    db6Var.setText(fg6.M0(2131745480, null));
                                    pabVar2.e(false, true);
                                    return;
                                }
                                pabVar2.e(false, true);
                                hxa hxaVar2 = pabVar2.d;
                                db6 db6Var2 = pabVar2.e;
                                TLRPC.messages_Messages messages_messages2 = messages_messages;
                                gk4Var3.w = messages_messages2.next_rate;
                                int i14 = i10;
                                gk7.a0(i14).o1(messages_messages2.users, messages_messages2.chats, true, true);
                                qh7.s1(i14).k4(messages_messages2.users, false);
                                qh7.s1(i14).d4(messages_messages2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                gk4Var3.P = messages_messages2.count;
                                String str9 = str7;
                                gk4Var3.R = str9;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    boolean z10 = z9;
                                    k97 k97Var3 = (k97) arrayList19.get(i15);
                                    ArrayList arrayList20 = arrayList19;
                                    String str10 = k97Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str10);
                                    int i16 = i15;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str10, arrayList13);
                                        arrayList15.add(str10);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(k97Var3);
                                    arrayList18.add(k97Var3);
                                    sparseArray2.put(k97Var3.f1(), k97Var3);
                                    if (PhotoViewer.r0().V0()) {
                                        PhotoViewer r02 = PhotoViewer.r0();
                                        int i17 = gk4Var3.S;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = r02.X6;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = r02.Y6;
                                        if (i17 == r02.c) {
                                            if (sparseArrayArr[0].indexOfKey(k97Var3.f1()) < 0) {
                                                if (r02.P5) {
                                                    arrayList22.add(k97Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, k97Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(k97Var3.f1(), k97Var3);
                                            } else {
                                                r16 = 0;
                                            }
                                            r02.O5[r16] = arrayList22.size() == r02.I5 ? true : r16;
                                            r02.M1();
                                        }
                                    } else {
                                        arrayList14 = arrayList15;
                                        sparseArray = sparseArray2;
                                    }
                                    i15 = i16 + 1;
                                    arrayList19 = arrayList20;
                                    z9 = z10;
                                    arrayList15 = arrayList14;
                                    sparseArray2 = sparseArray;
                                }
                                boolean z11 = z9;
                                if (arrayList18.size() > gk4Var3.P) {
                                    gk4Var3.P = arrayList18.size();
                                }
                                gk4Var3.O = arrayList18.size() >= gk4Var3.P;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                xk4 xk4Var4 = xk4Var3;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str8 = str9;
                                } else if (xk4Var4 != null) {
                                    if (TextUtils.isEmpty(gk4Var3.R)) {
                                        str8 = str9;
                                        if (j12 == 0 && j13 == 0) {
                                            hxaVar2.setText(fg6.M0(2131745474, null));
                                            byte b2 = xk4Var4.d;
                                            String M0 = b2 == 1 ? fg6.M0(2131745479, null) : b2 == 0 ? fg6.M0(2131745477, null) : b2 == 2 ? fg6.M0(2131745478, null) : b2 == 3 ? fg6.M0(2131745476, null) : fg6.M0(2131745475, null);
                                            db6Var2.setVisibility(0);
                                            db6Var2.setText(M0);
                                        }
                                    } else {
                                        str8 = str9;
                                    }
                                    hxaVar2.setText(fg6.M0(2131745473, null));
                                    db6Var2.setVisibility(0);
                                    db6Var2.setText(fg6.M0(2131745480, null));
                                } else {
                                    str8 = str9;
                                    hxaVar2.setText(fg6.M0(2131745473, null));
                                    db6Var2.setVisibility(8);
                                }
                                if (xk4Var4 != null) {
                                    byte b3 = xk4Var4.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            gk4Var3.d = gk4Var3.W;
                                        } else if (b3 == 2) {
                                            gk4Var3.d = gk4Var3.a0;
                                        } else if (b3 == 3) {
                                            gk4Var3.d = gk4Var3.b0;
                                        } else if (b3 == 5) {
                                            gk4Var3.d = gk4Var3.c0;
                                        }
                                    } else if (TextUtils.isEmpty(gk4Var3.R)) {
                                        gk4Var3.d = ek4Var;
                                    } else {
                                        gk4Var3.d = zj4Var;
                                    }
                                } else {
                                    gk4Var3.d = zj4Var;
                                }
                                ie9 adapter = xuVar2.getAdapter();
                                be9 be9Var3 = gk4Var3.d;
                                if (adapter != be9Var3) {
                                    xuVar2.setAdapter(be9Var3);
                                }
                                if (z11) {
                                    view = null;
                                    i13 = 0;
                                } else {
                                    arrayList17.clear();
                                    ArrayList arrayList23 = arrayList11;
                                    if (arrayList23 != null) {
                                        arrayList17.addAll(arrayList23);
                                    }
                                    if (str8 != null && str8.length() >= 3 && (fg6.M0(2131745574, null).toLowerCase().startsWith(str8) || "saved messages".startsWith(str8))) {
                                        for (int i18 = 0; i18 < arrayList17.size(); i18++) {
                                            if (!(arrayList17.get(i18) instanceof TLRPC.User) || uic.h(uic.t0).f().id != ((TLRPC.User) arrayList17.get(i18)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, uic.h(uic.t0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        gk4Var3.f0 = r12;
                                        if (str8 != null || str8.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (fg6.M0(2131754135, null).toLowerCase().startsWith(str8) || "archive".startsWith(str8)) {
                                                gk4Var3.f0 = true;
                                            }
                                        }
                                        wj4Var2 = gk4Var3.i0;
                                        i13 = r12;
                                        if (wj4Var2 != null) {
                                            ((cj3) wj4Var2).h(TextUtils.isEmpty(gk4Var3.R), arrayList17, arrayList16, gk4Var3.f0);
                                            i13 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    gk4Var3.f0 = r12;
                                    if (str8 != null) {
                                    }
                                    view = null;
                                    wj4Var2 = gk4Var3.i0;
                                    i13 = r12;
                                    if (wj4Var2 != null) {
                                    }
                                }
                                int i19 = -1;
                                View view2 = view;
                                for (int i20 = i13; i20 < size2; i20++) {
                                    View childAt = xuVar2.getChildAt(i20);
                                    if (childAt instanceof wn4) {
                                        i19 = RecyclerView.S(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    xuVar2.removeView(view2);
                                }
                                if ((gk4Var3.l0.getVisibility() == 0 && xuVar2.getChildCount() == 0) || (xuVar2.getAdapter() != ek4Var && view2 != null)) {
                                    gk4Var3.getViewTreeObserver().addOnPreDrawListener(new e52(gk4Var3, (wn4) view2, i19, b));
                                }
                                gk4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        ul.f3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        tj4 tj4Var = this.l0;
        if (xk4Var == null) {
            tj4Var.setViewType(1);
            return;
        }
        byte b = xk4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.J)) {
                tj4Var.setViewType(2);
                return;
            } else {
                tj4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            tj4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            tj4Var.setViewType(4);
        } else if (b == 2) {
            tj4Var.setViewType(5);
        }
    }

    public final void i(wj4 wj4Var, boolean z) {
        this.i0 = wj4Var;
        if (!z || wj4Var == null) {
            return;
        }
        ArrayList arrayList = this.d0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((cj3) wj4Var).h(false, arrayList, this.e0, this.f0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        xu xuVar = this.b;
        if (z) {
            xuVar.x1(0, i, 0, i2);
        } else {
            xuVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xuVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.s0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = uic.t0;
        this.r0 = i;
        yt7.f(i).b(this, yt7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.r0).n(this, yt7.n4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        be9 be9Var;
        byte b = this.s;
        byte b2 = 3;
        if (ul.Q1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (be9Var = this.d) == this.V) {
            this.s0 = true;
            be9Var.f();
            this.s0 = false;
        }
        super.onMeasure(i, i2);
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 0) {
            a();
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.s0) {
            return;
        }
        super.requestLayout();
    }

    public void setBlurredBackgroundDrawableFactory(nm0 nm0Var) {
        rm0 rm0Var = new rm0(null);
        rm0Var.e = new b10((byte) 17);
        rm0Var.d(385875968, 402653183);
        rm0Var.c(385875968, 402653183);
        rm0Var.b(0, 0);
        rm0Var.f = 1.0f;
        rm0Var.h = 1.0f;
        xj4 xj4Var = this.n0;
        lm0 c = nm0Var.c(xj4Var, rm0Var, false);
        xj4Var.b = c;
        c.s(ul.M(11.5f));
        xj4Var.b.r(ul.M(5.0f));
    }

    public void setChatPreviewDelegate(m4a m4aVar) {
        this.j0 = m4aVar;
    }

    public void setUiCallback(fk4 fk4Var) {
        this.p0 = fk4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override // kvb
    public final void updateColors() {
        try {
            xj4 xj4Var = this.n0;
            if (xj4Var != null) {
                xj4Var.updateColors();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
