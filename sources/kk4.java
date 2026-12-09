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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kk4 extends FrameLayout implements fwb, zu7, ab4 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public bl4 E;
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
    public final ck4 T;
    public final dk4 U;
    public final ik4 V;
    public final fk4 W;
    public final nn0 a;
    public final hk4 a0;
    public final cv b;
    public final fk4 b0;
    public final kbb c;
    public final fk4 c0;
    public gf9 d;
    public final ArrayList d0;
    public tj4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final qw3 g0;
    public final SparseArray h;
    public final wj4 h0;
    public ak4 i0;
    public g5a j0;
    public final ra6 k0;
    public final xj4 l0;
    public final po m0;
    public final ArrayList n;
    public final bk4 n0;
    public final ux3 o0;
    public jk4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public kk4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new nn0(0, this, t63.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new ck4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new qw3(this, (byte) 5);
        this.h0 = new wj4(this);
        this.m0 = new po((int[]) null);
        this.o0 = new ux3((Object) this, (byte) 28);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        lxb.h(nwb.d6, null, this);
        cv cvVar = new cv((byte) 19, (Context) parentActivity, (Object) this);
        this.b = cvVar;
        cvVar.setOnItemClickListener(new u(this, (byte) 29));
        cvVar.setOnItemLongClickListener(new a55(this, (byte) 27));
        ra6 ra6Var = new ra6();
        this.k0 = ra6Var;
        cvVar.setLayoutManager(ra6Var);
        xj4 xj4Var = new xj4((byte) 0, parentActivity, this);
        this.l0 = xj4Var;
        addView(xj4Var);
        addView(cvVar);
        cvVar.setSectionsType(2);
        cvVar.setSkipDrawSection(true);
        cvVar.setOnScrollListener(new yj4(this));
        bk4 bk4Var = new bk4(parentActivity);
        this.n0 = bk4Var;
        String u = kh6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(bk4Var.c, u)) {
            bk4Var.c = u;
            bk4Var.a.t(u, true, true);
        }
        addView(bk4Var, k1f.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new dk4(this);
        this.V = new ik4(this, getContext());
        this.W = new fk4(this, getContext(), 1);
        this.a0 = new hk4(this, getContext());
        this.b0 = new fk4(this, getContext(), 4);
        this.c0 = new fk4(this, getContext(), 2);
        kbb kbbVar = new kbb(parentActivity, xj4Var, 1, null);
        this.c = kbbVar;
        addView(kbbVar);
        cvVar.setEmptyView(kbbVar);
        kbbVar.setVisibility(8);
        a();
    }

    public static CharSequence b(pa7 pa7Var, boolean z) {
        return c(pa7Var, z, 0, null);
    }

    public static CharSequence c(pa7 pa7Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        TLRPC.User user;
        TLRPC.TL_forumTopic f;
        TLRPC.TL_forumTopic f2;
        int i2;
        if (pa7Var == null || (message = pa7Var.k) == null) {
            return "";
        }
        if (pa7.b4(message)) {
            h99 c = i99.f(pa7Var.K1).c(pa7.J1(pa7Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (pa7Var.r4()) {
            return pa7Var.b1 ? kh6.M0(2131744848, null) : pa7Var.U0 ? kh6.M0(2131744849, null) : kh6.M0(2131744850, null);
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
            wo2 wo2Var = new wo2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                wo2Var.I = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(wo2Var, 0, spannableStringBuilder.length(), 0);
        }
        TLRPC.Message message2 = pa7Var.k;
        if (message2.saved_peer_id != null) {
            if (pa7Var.Q1() >= 0) {
                user = xi7.s1(njc.t0).X1(Long.valueOf(pa7Var.Q1()));
                M0 = null;
            } else if (pa7Var.Q1() < 0) {
                M0 = xi7.s1(njc.t0).M0(Long.valueOf(-pa7Var.Q1()));
                user = null;
                M02 = null;
            } else {
                user = null;
                M0 = null;
            }
            M02 = M0;
        } else {
            TLRPC.User X1 = message2.from_id.user_id != 0 ? xi7.s1(njc.t0).X1(Long.valueOf(pa7Var.k.from_id.user_id)) : null;
            M0 = pa7Var.k.from_id.chat_id != 0 ? xi7.s1(njc.t0).M0(Long.valueOf(pa7Var.k.peer_id.chat_id)) : null;
            if (M0 == null) {
                M0 = pa7Var.k.from_id.channel_id != 0 ? xi7.s1(njc.t0).M0(Long.valueOf(pa7Var.k.peer_id.channel_id)) : null;
            }
            M02 = pa7Var.k.peer_id.channel_id != 0 ? xi7.s1(njc.t0).M0(Long.valueOf(pa7Var.k.peer_id.channel_id)) : null;
            if (M02 == null) {
                M02 = pa7Var.k.peer_id.chat_id != 0 ? xi7.s1(njc.t0).M0(Long.valueOf(pa7Var.k.peer_id.chat_id)) : null;
            }
            if (!we2.V(M02) && !z) {
                M02 = null;
            }
            user = X1;
        }
        if (user != null) {
            if (M02 != null) {
                CharSequence charSequence2 = M02.title;
                if (we2.c0(M02) && (f2 = xi7.s1(njc.t0).j4.f(M02.id, pa7.c2(pa7Var.K1, pa7Var.k, true, false))) != null) {
                    charSequence2 = bs4.k(f2, null, null);
                }
                CharSequence m = dy3.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(dy3.m(bkc.k(user, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = dy3.m(bkc.r(user), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (M0 != null) {
            CharSequence charSequence3 = M0.title;
            if (we2.c0(M0) && (f = xi7.s1(njc.t0).j4.f(M0.id, pa7.c2(pa7Var.K1, pa7Var.k, true, false))) != null) {
                charSequence3 = bs4.k(f, null, null);
            }
            charSequence = dy3.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    public final void a() {
        float f = this.a.e;
        bk4 bk4Var = this.n0;
        bk4Var.setTranslationY((1.0f - f) * (-bm.M(24.0f)));
        bk4Var.setAlpha(f);
        bk4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.e7));
        hashSet.add(Integer.valueOf(nwb.f7));
        hashSet.add(Integer.valueOf(nwb.k7));
        hashSet.add(Integer.valueOf(nwb.T8));
        hashSet.add(Integer.valueOf(nwb.c9));
        hashSet.add(Integer.valueOf(nwb.d9));
        hashSet.add(Integer.valueOf(nwb.C9));
        hashSet.add(Integer.valueOf(nwb.B9));
        hashSet.add(Integer.valueOf(nwb.z9));
        hashSet.add(Integer.valueOf(nwb.A9));
        hashSet.add(Integer.valueOf(nwb.y9));
        hashSet.add(Integer.valueOf(nwb.x9));
        hashSet.add(Integer.valueOf(nwb.w9));
        hashSet.add(Integer.valueOf(nwb.v9));
        hashSet.add(Integer.valueOf(nwb.u9));
        hashSet.add(Integer.valueOf(nwb.t9));
        hashSet.add(Integer.valueOf(nwb.s9));
        hashSet.add(Integer.valueOf(nwb.q9));
        hashSet.add(Integer.valueOf(nwb.p9));
        hashSet.add(Integer.valueOf(nwb.j9));
        hashSet.add(Integer.valueOf(nwb.m9));
        hashSet.add(Integer.valueOf(nwb.g9));
        hashSet.add(Integer.valueOf(nwb.i9));
        hashSet.add(Integer.valueOf(nwb.Z8));
        hashSet.add(Integer.valueOf(nwb.X8));
        hashSet.add(Integer.valueOf(nwb.b9));
        hashSet.add(Integer.valueOf(nwb.a9));
        hashSet.add(Integer.valueOf(nwb.W8));
        hashSet.add(Integer.valueOf(nwb.V8));
        hashSet.add(Integer.valueOf(nwb.U8));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.yi));
        hashSet.add(Integer.valueOf(nwb.zi));
        hashSet.add(Integer.valueOf(nwb.K6));
        hashSet.add(Integer.valueOf(nwb.J6));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.qj));
        hashSet.add(Integer.valueOf(nwb.xi));
        hashSet.add(Integer.valueOf(nwb.A6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (we2.S(njc.t0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        gf9 gf9Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            pa7 pa7Var = (pa7) arrayList2.get(i2);
            TLRPC.Message message = pa7Var.k;
            String str = pa7Var.Y;
            long B0 = pa7.B0(message);
            if (B0 < 0) {
                i = (int) (-B0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (pa7Var.f1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(pa7Var.f1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(pa7Var);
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
        if (!z || (gf9Var = this.d) == null) {
            return;
        }
        gf9Var.f();
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.n4) {
            cv cvVar = this.b;
            int childCount = cvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (cvVar.getChildAt(i3) instanceof yh3) {
                    ((yh3) cvVar.getChildAt(i3)).i0(0, true);
                }
                cvVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, pa7 pa7Var, int i2) {
        String str;
        if (pa7Var != null) {
            if (this.p0.x()) {
                this.p0.n(pa7Var, view, i2);
                return;
            }
            if (view instanceof yh3) {
                this.p0.r(pa7Var);
                return;
            }
            byte b = this.E.d;
            wj4 wj4Var = this.h0;
            ArrayList arrayList = this.f;
            e eVar = this.M;
            if (b == 0) {
                PhotoViewer.r0().T1(null, eVar, null);
                PhotoViewer.r0().n1(arrayList, i, 0L, 0L, 0L, wj4Var);
                this.S = PhotoViewer.r0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof yma) {
                    ((yma) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof dna) {
                    dna dnaVar = (dna) view;
                    TLRPC.Document F0 = pa7Var.F0();
                    if (!dnaVar.H) {
                        if (dnaVar.G) {
                            hf4.H(k5.a(njc.t0).a).g(F0);
                            dnaVar.f(true);
                            return;
                        } else {
                            pa7 message = dnaVar.getMessage();
                            message.P = true;
                            hf4.H(k5.a(njc.t0).a).Z(F0, message, 0, 0);
                            dnaVar.f(true);
                            return;
                        }
                    }
                    if (!pa7Var.x()) {
                        bm.t2(pa7Var, this.L, eVar);
                        return;
                    }
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = arrayList.indexOf(pa7Var);
                    if (indexOf >= 0) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(arrayList, indexOf, 0L, 0L, 0L, wj4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    } else {
                        ArrayList t = bh4.t(pa7Var);
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(t, 0, 0L, 0L, 0L, wj4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = pa7Var.k.media;
                    TLRPC.WebPage webPage = messageMedia != null ? messageMedia.webpage : null;
                    if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                        str = null;
                    } else {
                        if (webPage.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(pa7Var) == null) {
                                eVar.createArticleViewer(false).L(pa7Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = webPage.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            wx3.D0(this.M, pa7Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                            return;
                        }
                        str = webPage.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((gna) view).F;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            }
        }
    }

    public final void f(pa7 pa7Var, View view, int i) {
        if (!this.p0.x()) {
            this.p0.j();
        }
        if (this.p0.x()) {
            this.p0.n(pa7Var, view, i);
        }
    }

    public final void g(String str) {
        if (bm.G3(str)) {
            dk.n0(this.M, str, true, true);
        } else {
            v11.u(this.L, str);
        }
    }

    public ArrayList<nxb> getThemeDescriptions() {
        ArrayList<nxb> arrayList = new ArrayList<>();
        arrayList.add(new nxb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.h5));
        arrayList.add(new nxb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.a7));
        int i = nwb.i7;
        cv cvVar = this.b;
        arrayList.add(new nxb(cvVar, TLObject.FLAG_13, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i));
        int i2 = nwb.k7;
        arrayList.add(new nxb(cvVar, TLObject.FLAG_14, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(cvVar, 8, new Class[]{dna.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (mxb) null, nwb.oj));
        arrayList.add(new nxb(cvVar, 0, new Class[]{pg6.class}, new String[]{"progressBar"}, (Drawable[]) null, (mxb) null, nwb.h6));
        arrayList.add(new nxb(cvVar, TLObject.FLAG_13, new Class[]{yma.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(cvVar, TLObject.FLAG_14, new Class[]{yma.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(cvVar, TLObject.FLAG_13, new Class[]{gna.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(cvVar, TLObject.FLAG_14, new Class[]{gna.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i2));
        kbb kbbVar = this.c;
        arrayList.add(new nxb(kbbVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.G6));
        arrayList.add(new nxb(kbbVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.y6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Runnable, tj4] */
    public final void h(final long j, final long j2, final long j3, final long j4, final bl4 bl4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (bl4Var == null ? (byte) -1 : bl4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.E = bl4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        tj4 tj4Var = this.e;
        if (tj4Var != null) {
            bm.r(tj4Var);
        }
        qw3 qw3Var = this.g0;
        bm.r(qw3Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.e0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.d0;
        kbb kbbVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (bl4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.N = true;
            kbbVar.setVisibility(0);
            gf9 gf9Var = this.d;
            if (gf9Var != null) {
                gf9Var.f();
            }
            this.Q++;
            cv cvVar = this.b;
            if (cvVar.getPinnedHeader() != null) {
                arrayList = arrayList4;
                cvVar.getPinnedHeader().setAlpha(0.0f);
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
        gf9 gf9Var2 = this.d;
        if (gf9Var2 != null) {
            gf9Var2.f();
        }
        if (!z5) {
            qw3Var.run();
            kbbVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            ak4 ak4Var = this.i0;
            if (ak4Var != null) {
                ((hj3) ak4Var).i(false, null, null, false);
            }
        }
        final int i = this.Q + 1;
        this.Q = i;
        final int i2 = njc.t0;
        ?? r0 = new Runnable() { // from class: tj4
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
                final kk4 kk4Var = kk4.this;
                ArrayList arrayList5 = kk4Var.f;
                final long j7 = j;
                long j8 = j2;
                String str5 = str2;
                final bl4 bl4Var2 = bl4Var;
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
                        ml7.a0(i7).N0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i5;
                    tL_messages_searchGlobal2.q = str5;
                    tL_messages_searchGlobal2.filter = bl4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : bl4Var2.e;
                    tL_messages_searchGlobal2.community = xi7.s1(i3).h1(j8);
                    if (j6 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j6 / 1000);
                    }
                    if (j5 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z6 && str5.equals(kk4Var.x) && !arrayList5.isEmpty()) {
                        pa7 pa7Var = (pa7) k10.g(i6, arrayList5);
                        tL_messages_searchGlobal2.offset_id = pa7Var.f1();
                        tL_messages_searchGlobal2.offset_rate = kk4Var.w;
                        tL_messages_searchGlobal2.offset_peer = xi7.s1(i3).j1(pa7.C1(pa7Var.k.peer_id));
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
                    tL_messages_search.filter = bl4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : bl4Var2.e;
                    tL_messages_search.peer = xi7.s1(k5.a(i7).a).j1(j7);
                    if (j9 > 0) {
                        tL_messages_search.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        tL_messages_search.max_date = (int) (j10 / 1000);
                    }
                    if (z6) {
                        str5 = str5;
                        if (str5.equals(kk4Var.x) && !arrayList5.isEmpty()) {
                            tL_messages_search.offset_id = ((pa7) k10.g(1, arrayList5)).f1();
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
                kk4Var.x = str5;
                kk4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                dl4.I1(kk4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i8 = i;
                final String str6 = str5;
                final int i9 = i3;
                final long j11 = j6;
                connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new zkc() { // from class: uj4
                    @Override // zkc
                    public final void a(Object obj, Object obj2) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i10 = i9;
                        final String str7 = str6;
                        if (tL_error == null) {
                            int size = messages_messages.messages.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                pa7 pa7Var2 = new pa7(i10, messages_messages.messages.get(i11), false, true);
                                pa7Var2.L5(str7, true);
                                arrayList10.add(pa7Var2);
                            }
                        }
                        final kk4 kk4Var2 = kk4.this;
                        final int i12 = i8;
                        final boolean z8 = z6;
                        final bl4 bl4Var3 = bl4Var2;
                        final long j12 = j7;
                        final long j13 = j11;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        bm.f3(new Runnable() { // from class: vj4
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
                                ak4 ak4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                kk4 kk4Var3 = kk4.this;
                                dk4 dk4Var = kk4Var3.U;
                                ik4 ik4Var = kk4Var3.V;
                                ArrayList arrayList15 = kk4Var3.n;
                                SparseArray sparseArray2 = kk4Var3.h;
                                ArrayList arrayList16 = kk4Var3.e0;
                                HashMap hashMap = kk4Var3.r;
                                ArrayList arrayList17 = kk4Var3.d0;
                                ArrayList arrayList18 = kk4Var3.f;
                                cv cvVar2 = kk4Var3.b;
                                kbb kbbVar2 = kk4Var3.c;
                                if (i12 != kk4Var3.Q) {
                                    return;
                                }
                                kk4Var3.N = false;
                                if (tL_error != null) {
                                    dya dyaVar = kbbVar2.d;
                                    ic6 ic6Var = kbbVar2.e;
                                    dyaVar.setText(kh6.M0(2131745464, null));
                                    ic6Var.setVisibility(0);
                                    ic6Var.setText(kh6.M0(2131745471, null));
                                    kbbVar2.e(false, true);
                                    return;
                                }
                                kbbVar2.e(false, true);
                                dya dyaVar2 = kbbVar2.d;
                                ic6 ic6Var2 = kbbVar2.e;
                                TLRPC.messages_Messages messages_messages2 = messages_messages;
                                kk4Var3.w = messages_messages2.next_rate;
                                int i14 = i10;
                                ml7.a0(i14).o1(messages_messages2.users, messages_messages2.chats, true, true);
                                xi7.s1(i14).k4(messages_messages2.users, false);
                                xi7.s1(i14).d4(messages_messages2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                kk4Var3.P = messages_messages2.count;
                                String str9 = str7;
                                kk4Var3.R = str9;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    boolean z10 = z9;
                                    pa7 pa7Var3 = (pa7) arrayList19.get(i15);
                                    ArrayList arrayList20 = arrayList19;
                                    String str10 = pa7Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str10);
                                    int i16 = i15;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str10, arrayList13);
                                        arrayList15.add(str10);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(pa7Var3);
                                    arrayList18.add(pa7Var3);
                                    sparseArray2.put(pa7Var3.f1(), pa7Var3);
                                    if (PhotoViewer.r0().V0()) {
                                        PhotoViewer r02 = PhotoViewer.r0();
                                        int i17 = kk4Var3.S;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = r02.X6;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = r02.Y6;
                                        if (i17 == r02.c) {
                                            if (sparseArrayArr[0].indexOfKey(pa7Var3.f1()) < 0) {
                                                if (r02.P5) {
                                                    arrayList22.add(pa7Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, pa7Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(pa7Var3.f1(), pa7Var3);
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
                                if (arrayList18.size() > kk4Var3.P) {
                                    kk4Var3.P = arrayList18.size();
                                }
                                kk4Var3.O = arrayList18.size() >= kk4Var3.P;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                bl4 bl4Var4 = bl4Var3;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str8 = str9;
                                } else if (bl4Var4 != null) {
                                    if (TextUtils.isEmpty(kk4Var3.R)) {
                                        str8 = str9;
                                        if (j12 == 0 && j13 == 0) {
                                            dyaVar2.setText(kh6.M0(2131745465, null));
                                            byte b2 = bl4Var4.d;
                                            String M0 = b2 == 1 ? kh6.M0(2131745470, null) : b2 == 0 ? kh6.M0(2131745468, null) : b2 == 2 ? kh6.M0(2131745469, null) : b2 == 3 ? kh6.M0(2131745467, null) : kh6.M0(2131745466, null);
                                            ic6Var2.setVisibility(0);
                                            ic6Var2.setText(M0);
                                        }
                                    } else {
                                        str8 = str9;
                                    }
                                    dyaVar2.setText(kh6.M0(2131745464, null));
                                    ic6Var2.setVisibility(0);
                                    ic6Var2.setText(kh6.M0(2131745471, null));
                                } else {
                                    str8 = str9;
                                    dyaVar2.setText(kh6.M0(2131745464, null));
                                    ic6Var2.setVisibility(8);
                                }
                                if (bl4Var4 != null) {
                                    byte b3 = bl4Var4.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            kk4Var3.d = kk4Var3.W;
                                        } else if (b3 == 2) {
                                            kk4Var3.d = kk4Var3.a0;
                                        } else if (b3 == 3) {
                                            kk4Var3.d = kk4Var3.b0;
                                        } else if (b3 == 5) {
                                            kk4Var3.d = kk4Var3.c0;
                                        }
                                    } else if (TextUtils.isEmpty(kk4Var3.R)) {
                                        kk4Var3.d = ik4Var;
                                    } else {
                                        kk4Var3.d = dk4Var;
                                    }
                                } else {
                                    kk4Var3.d = dk4Var;
                                }
                                mf9 adapter = cvVar2.getAdapter();
                                gf9 gf9Var3 = kk4Var3.d;
                                if (adapter != gf9Var3) {
                                    cvVar2.setAdapter(gf9Var3);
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
                                    if (str8 != null && str8.length() >= 3 && (kh6.M0(2131745565, null).toLowerCase().startsWith(str8) || "saved messages".startsWith(str8))) {
                                        for (int i18 = 0; i18 < arrayList17.size(); i18++) {
                                            if (!(arrayList17.get(i18) instanceof TLRPC.User) || njc.h(njc.t0).f().id != ((TLRPC.User) arrayList17.get(i18)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, njc.h(njc.t0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        kk4Var3.f0 = r12;
                                        if (str8 != null || str8.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (kh6.M0(2131754135, null).toLowerCase().startsWith(str8) || "archive".startsWith(str8)) {
                                                kk4Var3.f0 = true;
                                            }
                                        }
                                        ak4Var2 = kk4Var3.i0;
                                        i13 = r12;
                                        if (ak4Var2 != null) {
                                            ((hj3) ak4Var2).i(TextUtils.isEmpty(kk4Var3.R), arrayList17, arrayList16, kk4Var3.f0);
                                            i13 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    kk4Var3.f0 = r12;
                                    if (str8 != null) {
                                    }
                                    view = null;
                                    ak4Var2 = kk4Var3.i0;
                                    i13 = r12;
                                    if (ak4Var2 != null) {
                                    }
                                }
                                int i19 = -1;
                                View view2 = view;
                                for (int i20 = i13; i20 < size2; i20++) {
                                    View childAt = cvVar2.getChildAt(i20);
                                    if (childAt instanceof bo4) {
                                        i19 = RecyclerView.S(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    cvVar2.removeView(view2);
                                }
                                if ((kk4Var3.l0.getVisibility() == 0 && cvVar2.getChildCount() == 0) || (cvVar2.getAdapter() != ik4Var && view2 != null)) {
                                    kk4Var3.getViewTreeObserver().addOnPreDrawListener(new i52(kk4Var3, (bo4) view2, i19, b));
                                }
                                kk4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        bm.g3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        xj4 xj4Var = this.l0;
        if (bl4Var == null) {
            xj4Var.setViewType(1);
            return;
        }
        byte b = bl4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.J)) {
                xj4Var.setViewType(2);
                return;
            } else {
                xj4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            xj4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            xj4Var.setViewType(4);
        } else if (b == 2) {
            xj4Var.setViewType(5);
        }
    }

    public final void i(ak4 ak4Var, boolean z) {
        this.i0 = ak4Var;
        if (!z || ak4Var == null) {
            return;
        }
        ArrayList arrayList = this.d0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((hj3) ak4Var).i(false, arrayList, this.e0, this.f0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        cv cvVar = this.b;
        if (z) {
            cvVar.x1(0, i, 0, i2);
        } else {
            cvVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cvVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.s0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = njc.t0;
        this.r0 = i;
        dv7.f(i).b(this, dv7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.r0).n(this, dv7.n4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        gf9 gf9Var;
        byte b = this.s;
        byte b2 = 3;
        if (bm.R1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (gf9Var = this.d) == this.V) {
            this.s0 = true;
            gf9Var.f();
            this.s0 = false;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.s0) {
            return;
        }
        super.requestLayout();
    }

    public void setBlurredBackgroundDrawableFactory(sm0 sm0Var) {
        wm0 wm0Var = new wm0(null);
        wm0Var.e = new g10((byte) 17);
        wm0Var.d(385875968, 402653183);
        wm0Var.c(385875968, 402653183);
        wm0Var.b(0, 0);
        wm0Var.f = 1.0f;
        wm0Var.h = 1.0f;
        bk4 bk4Var = this.n0;
        qm0 c = sm0Var.c(bk4Var, wm0Var, false);
        bk4Var.b = c;
        c.s(bm.M(11.5f));
        bk4Var.b.r(bm.M(5.0f));
    }

    public void setChatPreviewDelegate(g5a g5aVar) {
        this.j0 = g5aVar;
    }

    public void setUiCallback(jk4 jk4Var) {
        this.p0 = jk4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 0) {
            a();
        }
    }

    @Override // fwb
    public final void updateColors() {
        try {
            bk4 bk4Var = this.n0;
            if (bk4Var != null) {
                bk4Var.updateColors();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // ab4
    public final void D(float f, int i) {
    }
}
