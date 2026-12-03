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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class uj4 extends FrameLayout implements ptb, as7, ta4 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public kk4 E;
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
    public final mj4 T;
    public final nj4 U;
    public final sj4 V;
    public final pj4 W;
    public final dn0 a;
    public final rj4 a0;
    public final su b;
    public final pj4 b0;
    public final t8b c;
    public final pj4 c0;
    public lc9 d;
    public final ArrayList d0;
    public cj4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final gw3 g0;
    public final SparseArray h;
    public final fj4 h0;
    public kj4 i0;
    public v2a j0;
    public final w86 k0;
    public final hj4 l0;
    public final co m0;
    public final ArrayList n;
    public final lj4 n0;
    public final yx3 o0;
    public tj4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public uj4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new dn0(0, this, k63.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new mj4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new gw3(this, (byte) 5);
        this.h0 = new fj4(this);
        this.m0 = new co((int[]) null);
        this.o0 = new yx3((Object) this, (byte) 25);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        uub.h(wtb.d6, null, this);
        su suVar = new su((byte) 19, (Context) parentActivity, (Object) this);
        this.b = suVar;
        suVar.setOnItemClickListener(new r2d(this, (byte) 1));
        suVar.setOnItemLongClickListener(new gj4((Object) this, (byte) 0));
        w86 w86Var = new w86();
        this.k0 = w86Var;
        suVar.setLayoutManager(w86Var);
        hj4 hj4Var = new hj4((byte) 0, parentActivity, this);
        this.l0 = hj4Var;
        addView(hj4Var);
        addView(suVar);
        suVar.setSectionsType(2);
        suVar.setSkipDrawSection(true);
        suVar.setOnScrollListener(new ij4(this));
        lj4 lj4Var = new lj4(parentActivity);
        this.n0 = lj4Var;
        String u = qf6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(lj4Var.c, u)) {
            lj4Var.c = u;
            lj4Var.a.t(u, true, true);
        }
        addView(lj4Var, sye.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new nj4(this);
        this.V = new sj4(this, getContext());
        this.W = new pj4(this, getContext(), 1);
        this.a0 = new rj4(this, getContext());
        this.b0 = new pj4(this, getContext(), 4);
        this.c0 = new pj4(this, getContext(), 2);
        t8b t8bVar = new t8b(parentActivity, hj4Var, 1, null);
        this.c = t8bVar;
        addView(t8bVar);
        suVar.setEmptyView(t8bVar);
        t8bVar.setVisibility(8);
        a();
    }

    public static CharSequence b(u87 u87Var, boolean z) {
        return c(u87Var, z, 0, null);
    }

    public static CharSequence c(u87 u87Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        TLRPC.User user;
        TLRPC.TL_forumTopic f;
        TLRPC.TL_forumTopic f2;
        int i2;
        if (u87Var == null || (message = u87Var.k) == null) {
            return "";
        }
        if (u87.b4(message)) {
            k69 c = l69.f(u87Var.K1).c(u87.J1(u87Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (u87Var.r4()) {
            return u87Var.b1 ? qf6.M0(2131744898, null) : u87Var.U0 ? qf6.M0(2131744899, null) : qf6.M0(2131744900, null);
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
            no2 no2Var = new no2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                no2Var.I = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(no2Var, 0, spannableStringBuilder.length(), 0);
        }
        TLRPC.Message message2 = u87Var.k;
        if (message2.saved_peer_id != null) {
            if (u87Var.Q1() >= 0) {
                user = ah7.s1(ygc.t0).X1(Long.valueOf(u87Var.Q1()));
                M0 = null;
            } else if (u87Var.Q1() < 0) {
                M0 = ah7.s1(ygc.t0).M0(Long.valueOf(-u87Var.Q1()));
                user = null;
                M02 = null;
            } else {
                user = null;
                M0 = null;
            }
            M02 = M0;
        } else {
            TLRPC.User X1 = message2.from_id.user_id != 0 ? ah7.s1(ygc.t0).X1(Long.valueOf(u87Var.k.from_id.user_id)) : null;
            M0 = u87Var.k.from_id.chat_id != 0 ? ah7.s1(ygc.t0).M0(Long.valueOf(u87Var.k.peer_id.chat_id)) : null;
            if (M0 == null) {
                M0 = u87Var.k.from_id.channel_id != 0 ? ah7.s1(ygc.t0).M0(Long.valueOf(u87Var.k.peer_id.channel_id)) : null;
            }
            M02 = u87Var.k.peer_id.channel_id != 0 ? ah7.s1(ygc.t0).M0(Long.valueOf(u87Var.k.peer_id.channel_id)) : null;
            if (M02 == null) {
                M02 = u87Var.k.peer_id.chat_id != 0 ? ah7.s1(ygc.t0).M0(Long.valueOf(u87Var.k.peer_id.chat_id)) : null;
            }
            if (!oe2.V(M02) && !z) {
                M02 = null;
            }
            user = X1;
        }
        if (user != null) {
            if (M02 != null) {
                CharSequence charSequence2 = M02.title;
                if (oe2.c0(M02) && (f2 = ah7.s1(ygc.t0).j4.f(M02.id, u87.c2(u87Var.K1, u87Var.k, true, false))) != null) {
                    charSequence2 = lr4.k(f2, null, null);
                }
                CharSequence m = tx3.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(tx3.m(mhc.k(user, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = tx3.m(mhc.r(user), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (M0 != null) {
            CharSequence charSequence3 = M0.title;
            if (oe2.c0(M0) && (f = ah7.s1(ygc.t0).j4.f(M0.id, u87.c2(u87Var.K1, u87Var.k, true, false))) != null) {
                charSequence3 = lr4.k(f, null, null);
            }
            charSequence = tx3.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        float f = this.a.e;
        lj4 lj4Var = this.n0;
        lj4Var.setTranslationY((1.0f - f) * (-pl.M(24.0f)));
        lj4Var.setAlpha(f);
        lj4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.e7));
        hashSet.add(Integer.valueOf(wtb.f7));
        hashSet.add(Integer.valueOf(wtb.k7));
        hashSet.add(Integer.valueOf(wtb.T8));
        hashSet.add(Integer.valueOf(wtb.c9));
        hashSet.add(Integer.valueOf(wtb.d9));
        hashSet.add(Integer.valueOf(wtb.C9));
        hashSet.add(Integer.valueOf(wtb.B9));
        hashSet.add(Integer.valueOf(wtb.z9));
        hashSet.add(Integer.valueOf(wtb.A9));
        hashSet.add(Integer.valueOf(wtb.y9));
        hashSet.add(Integer.valueOf(wtb.x9));
        hashSet.add(Integer.valueOf(wtb.w9));
        hashSet.add(Integer.valueOf(wtb.v9));
        hashSet.add(Integer.valueOf(wtb.u9));
        hashSet.add(Integer.valueOf(wtb.t9));
        hashSet.add(Integer.valueOf(wtb.s9));
        hashSet.add(Integer.valueOf(wtb.q9));
        hashSet.add(Integer.valueOf(wtb.p9));
        hashSet.add(Integer.valueOf(wtb.j9));
        hashSet.add(Integer.valueOf(wtb.m9));
        hashSet.add(Integer.valueOf(wtb.g9));
        hashSet.add(Integer.valueOf(wtb.i9));
        hashSet.add(Integer.valueOf(wtb.Z8));
        hashSet.add(Integer.valueOf(wtb.X8));
        hashSet.add(Integer.valueOf(wtb.b9));
        hashSet.add(Integer.valueOf(wtb.a9));
        hashSet.add(Integer.valueOf(wtb.W8));
        hashSet.add(Integer.valueOf(wtb.V8));
        hashSet.add(Integer.valueOf(wtb.U8));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.Ai));
        hashSet.add(Integer.valueOf(wtb.Bi));
        hashSet.add(Integer.valueOf(wtb.K6));
        hashSet.add(Integer.valueOf(wtb.J6));
        hashSet.add(Integer.valueOf(wtb.z6));
        hashSet.add(Integer.valueOf(wtb.sj));
        hashSet.add(Integer.valueOf(wtb.zi));
        hashSet.add(Integer.valueOf(wtb.A6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (oe2.S(ygc.t0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        lc9 lc9Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            u87 u87Var = (u87) arrayList2.get(i2);
            TLRPC.Message message = u87Var.k;
            String str = u87Var.Y;
            long B0 = u87.B0(message);
            if (B0 < 0) {
                i = (int) (-B0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (u87Var.f1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(u87Var.f1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(u87Var);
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
        if (!z || (lc9Var = this.d) == null) {
            return;
        }
        lc9Var.f();
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.l4) {
            su suVar = this.b;
            int childCount = suVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (suVar.getChildAt(i3) instanceof nh3) {
                    ((nh3) suVar.getChildAt(i3)).k0(0, true);
                }
                suVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, u87 u87Var, int i2) {
        String str;
        if (u87Var != null) {
            if (this.p0.x0()) {
                this.p0.s(u87Var, view, i2);
                return;
            }
            if (view instanceof nh3) {
                this.p0.i0(u87Var);
                return;
            }
            byte b = this.E.d;
            fj4 fj4Var = this.h0;
            ArrayList arrayList = this.f;
            e eVar = this.M;
            if (b == 0) {
                PhotoViewer.r0().T1(null, eVar, null);
                PhotoViewer.r0().n1(arrayList, i, 0L, 0L, 0L, fj4Var);
                this.S = PhotoViewer.r0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof kka) {
                    ((kka) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof oka) {
                    oka okaVar = (oka) view;
                    TLRPC.Document F0 = u87Var.F0();
                    if (!okaVar.H) {
                        if (okaVar.G) {
                            qe4.H(k5.a(ygc.t0).a).g(F0);
                            okaVar.f(true);
                            return;
                        } else {
                            u87 message = okaVar.getMessage();
                            message.P = true;
                            qe4.H(k5.a(ygc.t0).a).Z(F0, message, 0, 0);
                            okaVar.f(true);
                            return;
                        }
                    }
                    if (!u87Var.x()) {
                        pl.s2(u87Var, this.L, eVar);
                        return;
                    }
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = arrayList.indexOf(u87Var);
                    if (indexOf >= 0) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(arrayList, indexOf, 0L, 0L, 0L, fj4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    } else {
                        ArrayList t = en4.t(u87Var);
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(t, 0, 0L, 0L, 0L, fj4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = u87Var.k.media;
                    TLRPC.WebPage webPage = messageMedia != null ? messageMedia.webpage : null;
                    if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                        str = null;
                    } else {
                        if (webPage.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(u87Var) == null) {
                                eVar.createArticleViewer(false).L(u87Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = webPage.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            mx3.D0(this.M, u87Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                            return;
                        }
                        str = webPage.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((rka) view).F;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
        }
    }

    public final void f(u87 u87Var, View view, int i) {
        if (!this.p0.x0()) {
            this.p0.i();
        }
        if (this.p0.x0()) {
            this.p0.s(u87Var, view, i);
        }
    }

    public final void g(String str) {
        if (pl.F3(str)) {
            rj.n0(this.M, str, true, true);
        } else {
            l11.u(this.L, str);
        }
    }

    public ArrayList<wub> getThemeDescriptions() {
        ArrayList<wub> arrayList = new ArrayList<>();
        arrayList.add(new wub(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h5));
        arrayList.add(new wub(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.a7));
        int i = wtb.i7;
        su suVar = this.b;
        arrayList.add(new wub(suVar, TLObject.FLAG_13, new Class[]{oka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i));
        int i2 = wtb.k7;
        arrayList.add(new wub(suVar, TLObject.FLAG_14, new Class[]{oka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(suVar, 8, new Class[]{oka.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (vub) null, wtb.qj));
        arrayList.add(new wub(suVar, 0, new Class[]{ve6.class}, new String[]{"progressBar"}, (Drawable[]) null, (vub) null, wtb.h6));
        arrayList.add(new wub(suVar, TLObject.FLAG_13, new Class[]{kka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(suVar, TLObject.FLAG_14, new Class[]{kka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(suVar, TLObject.FLAG_13, new Class[]{rka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(suVar, TLObject.FLAG_14, new Class[]{rka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i2));
        t8b t8bVar = this.c;
        arrayList.add(new wub(t8bVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G6));
        arrayList.add(new wub(t8bVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.y6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [cj4, java.lang.Runnable] */
    public final void h(final long j, final long j2, final long j3, final long j4, final kk4 kk4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (kk4Var == null ? (byte) -1 : kk4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.E = kk4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        cj4 cj4Var = this.e;
        if (cj4Var != null) {
            pl.r(cj4Var);
        }
        gw3 gw3Var = this.g0;
        pl.r(gw3Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.e0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.d0;
        t8b t8bVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (kk4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.N = true;
            t8bVar.setVisibility(0);
            lc9 lc9Var = this.d;
            if (lc9Var != null) {
                lc9Var.f();
            }
            this.Q++;
            su suVar = this.b;
            if (suVar.getPinnedHeader() != null) {
                arrayList = arrayList4;
                suVar.getPinnedHeader().setAlpha(0.0f);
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
        lc9 lc9Var2 = this.d;
        if (lc9Var2 != null) {
            lc9Var2.f();
        }
        if (!z5) {
            gw3Var.run();
            t8bVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            kj4 kj4Var = this.i0;
            if (kj4Var != null) {
                ((xi3) kj4Var).i(false, null, null, false);
            }
        }
        final int i = this.Q + 1;
        this.Q = i;
        final int i2 = ygc.t0;
        ?? r0 = new Runnable() { // from class: cj4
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
                final uj4 uj4Var = uj4.this;
                ArrayList arrayList5 = uj4Var.f;
                final long j7 = j;
                long j8 = j2;
                String str5 = str2;
                final kk4 kk4Var2 = kk4Var;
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
                        pj7.a0(i7).N0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i5;
                    tL_messages_searchGlobal2.q = str5;
                    tL_messages_searchGlobal2.filter = kk4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : kk4Var2.e;
                    tL_messages_searchGlobal2.community = ah7.s1(i3).h1(j8);
                    if (j6 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j6 / 1000);
                    }
                    if (j5 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z6 && str5.equals(uj4Var.x) && !arrayList5.isEmpty()) {
                        u87 u87Var = (u87) a10.g(i6, arrayList5);
                        tL_messages_searchGlobal2.offset_id = u87Var.f1();
                        tL_messages_searchGlobal2.offset_rate = uj4Var.w;
                        tL_messages_searchGlobal2.offset_peer = ah7.s1(i3).j1(u87.C1(u87Var.k.peer_id));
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
                    tL_messages_search.filter = kk4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : kk4Var2.e;
                    tL_messages_search.peer = ah7.s1(k5.a(i7).a).j1(j7);
                    if (j9 > 0) {
                        tL_messages_search.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        tL_messages_search.max_date = (int) (j10 / 1000);
                    }
                    if (z6) {
                        str5 = str5;
                        if (str5.equals(uj4Var.x) && !arrayList5.isEmpty()) {
                            tL_messages_search.offset_id = ((u87) a10.g(1, arrayList5)).f1();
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
                uj4Var.x = str5;
                uj4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                mk4.I1(uj4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i8 = i;
                final String str6 = str5;
                final int i9 = i3;
                final long j11 = j6;
                connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new jic() { // from class: dj4
                    @Override // jic
                    public final void a(Object obj, Object obj2) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i10 = i9;
                        final String str7 = str6;
                        if (tL_error == null) {
                            int size = messages_messages.messages.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                u87 u87Var2 = new u87(i10, messages_messages.messages.get(i11), false, true);
                                u87Var2.L5(str7, true);
                                arrayList10.add(u87Var2);
                            }
                        }
                        final uj4 uj4Var2 = uj4.this;
                        final int i12 = i8;
                        final boolean z8 = z6;
                        final kk4 kk4Var3 = kk4Var2;
                        final long j12 = j7;
                        final long j13 = j11;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        pl.e3(new Runnable() { // from class: ej4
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
                                kj4 kj4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                uj4 uj4Var3 = uj4.this;
                                nj4 nj4Var = uj4Var3.U;
                                sj4 sj4Var = uj4Var3.V;
                                ArrayList arrayList15 = uj4Var3.n;
                                SparseArray sparseArray2 = uj4Var3.h;
                                ArrayList arrayList16 = uj4Var3.e0;
                                HashMap hashMap = uj4Var3.r;
                                ArrayList arrayList17 = uj4Var3.d0;
                                ArrayList arrayList18 = uj4Var3.f;
                                su suVar2 = uj4Var3.b;
                                t8b t8bVar2 = uj4Var3.c;
                                if (i12 != uj4Var3.Q) {
                                    return;
                                }
                                uj4Var3.N = false;
                                if (tL_error != null) {
                                    lva lvaVar = t8bVar2.d;
                                    oa6 oa6Var = t8bVar2.e;
                                    lvaVar.setText(qf6.M0(2131745512, null));
                                    oa6Var.setVisibility(0);
                                    oa6Var.setText(qf6.M0(2131745519, null));
                                    t8bVar2.e(false, true);
                                    return;
                                }
                                t8bVar2.e(false, true);
                                lva lvaVar2 = t8bVar2.d;
                                oa6 oa6Var2 = t8bVar2.e;
                                TLRPC.messages_Messages messages_messages2 = messages_messages;
                                uj4Var3.w = messages_messages2.next_rate;
                                int i14 = i10;
                                pj7.a0(i14).o1(messages_messages2.users, messages_messages2.chats, true, true);
                                ah7.s1(i14).k4(messages_messages2.users, false);
                                ah7.s1(i14).d4(messages_messages2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                uj4Var3.P = messages_messages2.count;
                                String str9 = str7;
                                uj4Var3.R = str9;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    boolean z10 = z9;
                                    u87 u87Var3 = (u87) arrayList19.get(i15);
                                    ArrayList arrayList20 = arrayList19;
                                    String str10 = u87Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str10);
                                    int i16 = i15;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str10, arrayList13);
                                        arrayList15.add(str10);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(u87Var3);
                                    arrayList18.add(u87Var3);
                                    sparseArray2.put(u87Var3.f1(), u87Var3);
                                    if (PhotoViewer.r0().V0()) {
                                        PhotoViewer r02 = PhotoViewer.r0();
                                        int i17 = uj4Var3.S;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = r02.X6;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = r02.Y6;
                                        if (i17 == r02.c) {
                                            if (sparseArrayArr[0].indexOfKey(u87Var3.f1()) < 0) {
                                                if (r02.P5) {
                                                    arrayList22.add(u87Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, u87Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(u87Var3.f1(), u87Var3);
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
                                if (arrayList18.size() > uj4Var3.P) {
                                    uj4Var3.P = arrayList18.size();
                                }
                                uj4Var3.O = arrayList18.size() >= uj4Var3.P;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                kk4 kk4Var4 = kk4Var3;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str8 = str9;
                                } else if (kk4Var4 != null) {
                                    if (TextUtils.isEmpty(uj4Var3.R)) {
                                        str8 = str9;
                                        if (j12 == 0 && j13 == 0) {
                                            lvaVar2.setText(qf6.M0(2131745513, null));
                                            byte b2 = kk4Var4.d;
                                            String M0 = b2 == 1 ? qf6.M0(2131745518, null) : b2 == 0 ? qf6.M0(2131745516, null) : b2 == 2 ? qf6.M0(2131745517, null) : b2 == 3 ? qf6.M0(2131745515, null) : qf6.M0(2131745514, null);
                                            oa6Var2.setVisibility(0);
                                            oa6Var2.setText(M0);
                                        }
                                    } else {
                                        str8 = str9;
                                    }
                                    lvaVar2.setText(qf6.M0(2131745512, null));
                                    oa6Var2.setVisibility(0);
                                    oa6Var2.setText(qf6.M0(2131745519, null));
                                } else {
                                    str8 = str9;
                                    lvaVar2.setText(qf6.M0(2131745512, null));
                                    oa6Var2.setVisibility(8);
                                }
                                if (kk4Var4 != null) {
                                    byte b3 = kk4Var4.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            uj4Var3.d = uj4Var3.W;
                                        } else if (b3 == 2) {
                                            uj4Var3.d = uj4Var3.a0;
                                        } else if (b3 == 3) {
                                            uj4Var3.d = uj4Var3.b0;
                                        } else if (b3 == 5) {
                                            uj4Var3.d = uj4Var3.c0;
                                        }
                                    } else if (TextUtils.isEmpty(uj4Var3.R)) {
                                        uj4Var3.d = sj4Var;
                                    } else {
                                        uj4Var3.d = nj4Var;
                                    }
                                } else {
                                    uj4Var3.d = nj4Var;
                                }
                                sc9 adapter = suVar2.getAdapter();
                                lc9 lc9Var3 = uj4Var3.d;
                                if (adapter != lc9Var3) {
                                    suVar2.setAdapter(lc9Var3);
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
                                    if (str8 != null && str8.length() >= 3 && (qf6.M0(2131745613, null).toLowerCase().startsWith(str8) || "saved messages".startsWith(str8))) {
                                        for (int i18 = 0; i18 < arrayList17.size(); i18++) {
                                            if (!(arrayList17.get(i18) instanceof TLRPC.User) || ygc.h(ygc.t0).f().id != ((TLRPC.User) arrayList17.get(i18)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, ygc.h(ygc.t0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        uj4Var3.f0 = r12;
                                        if (str8 != null || str8.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (qf6.M0(2131754135, null).toLowerCase().startsWith(str8) || "archive".startsWith(str8)) {
                                                uj4Var3.f0 = true;
                                            }
                                        }
                                        kj4Var2 = uj4Var3.i0;
                                        i13 = r12;
                                        if (kj4Var2 != null) {
                                            ((xi3) kj4Var2).i(TextUtils.isEmpty(uj4Var3.R), arrayList17, arrayList16, uj4Var3.f0);
                                            i13 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    uj4Var3.f0 = r12;
                                    if (str8 != null) {
                                    }
                                    view = null;
                                    kj4Var2 = uj4Var3.i0;
                                    i13 = r12;
                                    if (kj4Var2 != null) {
                                    }
                                }
                                int i19 = -1;
                                View view2 = view;
                                for (int i20 = i13; i20 < size2; i20++) {
                                    View childAt = suVar2.getChildAt(i20);
                                    if (childAt instanceof mn4) {
                                        i19 = RecyclerView.S(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    suVar2.removeView(view2);
                                }
                                if ((uj4Var3.l0.getVisibility() == 0 && suVar2.getChildCount() == 0) || (suVar2.getAdapter() != sj4Var && view2 != null)) {
                                    uj4Var3.getViewTreeObserver().addOnPreDrawListener(new a52(uj4Var3, (mn4) view2, i19, b));
                                }
                                uj4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        pl.f3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        hj4 hj4Var = this.l0;
        if (kk4Var == null) {
            hj4Var.setViewType(1);
            return;
        }
        byte b = kk4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.J)) {
                hj4Var.setViewType(2);
                return;
            } else {
                hj4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            hj4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            hj4Var.setViewType(4);
        } else if (b == 2) {
            hj4Var.setViewType(5);
        }
    }

    public final void i(kj4 kj4Var, boolean z) {
        this.i0 = kj4Var;
        if (!z || kj4Var == null) {
            return;
        }
        ArrayList arrayList = this.d0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((xi3) kj4Var).i(false, arrayList, this.e0, this.f0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        su suVar = this.b;
        if (z) {
            suVar.x1(0, i, 0, i2);
        } else {
            suVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) suVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.s0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = ygc.t0;
        this.r0 = i;
        es7.f(i).b(this, es7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.r0).n(this, es7.l4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        lc9 lc9Var;
        byte b = this.s;
        byte b2 = 3;
        if (pl.Q1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (lc9Var = this.d) == this.V) {
            this.s0 = true;
            lc9Var.f();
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

    public void setBlurredBackgroundDrawableFactory(jm0 jm0Var) {
        mm0 mm0Var = new mm0(null);
        mm0Var.e = new w00((byte) 17);
        mm0Var.f(385875968, 402653183);
        mm0Var.e(385875968, 402653183);
        mm0Var.d(0, 0);
        mm0Var.f = 1.0f;
        mm0Var.h = 1.0f;
        lj4 lj4Var = this.n0;
        hm0 c = jm0Var.c(lj4Var, mm0Var, false);
        lj4Var.b = c;
        c.s(pl.M(11.5f));
        lj4Var.b.r(pl.M(5.0f));
    }

    public void setChatPreviewDelegate(v2a v2aVar) {
        this.j0 = v2aVar;
    }

    public void setUiCallback(tj4 tj4Var) {
        this.p0 = tj4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override // ptb
    public final void updateColors() {
        try {
            lj4 lj4Var = this.n0;
            if (lj4Var != null) {
                lj4Var.updateColors();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
