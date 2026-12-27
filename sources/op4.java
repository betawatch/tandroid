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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class op4 extends FrameLayout implements hrd, a38, ag4 {
    public static final SpannableStringBuilder[] w0 = new SpannableStringBuilder[3];
    public eq4 H;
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
    public final gp4 W;
    public final bp0 a;
    public final hp4 a0;
    public final cw b;
    public final mp4 b0;
    public final hmb c;
    public final jp4 c0;
    public no9 d;
    public final lp4 d0;
    public vo4 e;
    public final jp4 e0;
    public final ArrayList f;
    public final jp4 f0;
    public final ArrayList g0;
    public final SparseArray h;
    public final ArrayList h0;
    public boolean i0;
    public final u04 j0;
    public final yo4 k0;
    public ep4 l0;
    public gfa m0;
    public final ArrayList n;
    public final xh6 n0;
    public final ap4 o0;
    public final pp p0;
    public final fp4 q0;
    public final HashMap r;
    public final g24 r0;
    public byte s;
    public np4 s0;
    public boolean t0;
    public int u0;
    public boolean v0;
    public int w;
    public String x;
    public String y;

    public op4(e eVar) {
        super(eVar.getParentActivity());
        byte b = 0;
        this.a = new bp0(0, this, d93.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.W = new gp4(0, 0L);
        this.g0 = new ArrayList();
        this.h0 = new ArrayList();
        this.j0 = new u04(this, (byte) 5);
        this.k0 = new yo4(this);
        this.p0 = new pp((int[]) null);
        this.r0 = new g24((Object) this, (byte) 29);
        this.P = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.O = parentActivity;
        qsd.h(ord.X5, null, this);
        cw cwVar = new cw((byte) 19, (Context) parentActivity, (Object) this);
        this.b = cwVar;
        cwVar.setOnItemClickListener(new uo4(this, b));
        cwVar.setOnItemLongClickListener(new zo4(this, b));
        xh6 xh6Var = new xh6();
        this.n0 = xh6Var;
        cwVar.setLayoutManager(xh6Var);
        ap4 ap4Var = new ap4((byte) 0, parentActivity, this);
        this.o0 = ap4Var;
        addView(ap4Var);
        addView(cwVar);
        cwVar.setSectionsType(2);
        cwVar.setSkipDrawSection(true);
        cwVar.setOnScrollListener(new cp4(this));
        fp4 fp4Var = new fp4(parentActivity);
        this.q0 = fp4Var;
        String u = qo6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(fp4Var.c, u)) {
            fp4Var.c = u;
            fp4Var.a.t(u, true, true);
        }
        addView(fp4Var, tzg.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.a0 = new hp4(this);
        this.b0 = new mp4(this, getContext());
        this.c0 = new jp4(this, getContext(), 1);
        this.d0 = new lp4(this, getContext());
        this.e0 = new jp4(this, getContext(), 4);
        this.f0 = new jp4(this, getContext(), 2);
        hmb hmbVar = new hmb(parentActivity, ap4Var, 1, null);
        this.c = hmbVar;
        addView(hmbVar);
        cwVar.setEmptyView(hmbVar);
        hmbVar.setVisibility(8);
        a();
    }

    public static CharSequence b(vh7 vh7Var, boolean z) {
        return c(vh7Var, z, 0, null);
    }

    public static CharSequence c(vh7 vh7Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.Chat O0;
        TLRPC.Chat O02;
        TLRPC.User user;
        TLRPC.TL_forumTopic g;
        TLRPC.TL_forumTopic g2;
        int i2;
        if (vh7Var == null || (message = vh7Var.k) == null) {
            return "";
        }
        if (vh7.m4(message)) {
            oi9 c = pi9.f(vh7Var.K1).c(vh7.M1(vh7Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (vh7Var.C4()) {
            return vh7Var.b1 ? qo6.M0(2131744711, null) : vh7Var.U0 ? qo6.M0(2131744712, null) : qo6.M0(2131744713, null);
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
            hr2 hr2Var = new hr2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                hr2Var.L = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(hr2Var, 0, spannableStringBuilder.length(), 0);
        }
        TLRPC.Message message2 = vh7Var.k;
        if (message2.saved_peer_id != null) {
            if (vh7Var.W1() >= 0) {
                user = kq7.w1(mfe.w0).b2(Long.valueOf(vh7Var.W1()));
                O0 = null;
            } else if (vh7Var.W1() < 0) {
                O0 = kq7.w1(mfe.w0).O0(Long.valueOf(-vh7Var.W1()));
                user = null;
                O02 = null;
            } else {
                user = null;
                O0 = null;
            }
            O02 = O0;
        } else {
            TLRPC.User b2 = message2.from_id.user_id != 0 ? kq7.w1(mfe.w0).b2(Long.valueOf(vh7Var.k.from_id.user_id)) : null;
            O0 = vh7Var.k.from_id.chat_id != 0 ? kq7.w1(mfe.w0).O0(Long.valueOf(vh7Var.k.peer_id.chat_id)) : null;
            if (O0 == null) {
                O0 = vh7Var.k.from_id.channel_id != 0 ? kq7.w1(mfe.w0).O0(Long.valueOf(vh7Var.k.peer_id.channel_id)) : null;
            }
            O02 = vh7Var.k.peer_id.channel_id != 0 ? kq7.w1(mfe.w0).O0(Long.valueOf(vh7Var.k.peer_id.channel_id)) : null;
            if (O02 == null) {
                O02 = vh7Var.k.peer_id.chat_id != 0 ? kq7.w1(mfe.w0).O0(Long.valueOf(vh7Var.k.peer_id.chat_id)) : null;
            }
            if (!yg2.V(O02) && !z) {
                O02 = null;
            }
            user = b2;
        }
        if (user != null) {
            if (O02 != null) {
                CharSequence charSequence2 = O02.title;
                if (yg2.c0(O02) && (g2 = kq7.w1(mfe.w0).m4.g(O02.id, vh7.i2(vh7Var.K1, vh7Var.k, true, false))) != null) {
                    charSequence2 = jx4.j(g2, null, null);
                }
                CharSequence m = p24.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(p24.m(zfe.k(user, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = p24.m(zfe.r(user), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (O0 != null) {
            CharSequence charSequence3 = O0.title;
            if (yg2.c0(O0) && (g = kq7.w1(mfe.w0).m4.g(O0.id, vh7.i2(vh7Var.K1, vh7Var.k, true, false))) != null) {
                charSequence3 = jx4.j(g, null, null);
            }
            charSequence = p24.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        float f = this.a.e;
        fp4 fp4Var = this.q0;
        fp4Var.setTranslationY((1.0f - f) * (-an.M(24.0f)));
        fp4Var.setAlpha(f);
        fp4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.Y6));
        hashSet.add(Integer.valueOf(ord.Z6));
        hashSet.add(Integer.valueOf(ord.e7));
        hashSet.add(Integer.valueOf(ord.N8));
        hashSet.add(Integer.valueOf(ord.W8));
        hashSet.add(Integer.valueOf(ord.X8));
        hashSet.add(Integer.valueOf(ord.w9));
        hashSet.add(Integer.valueOf(ord.v9));
        hashSet.add(Integer.valueOf(ord.t9));
        hashSet.add(Integer.valueOf(ord.u9));
        hashSet.add(Integer.valueOf(ord.s9));
        hashSet.add(Integer.valueOf(ord.r9));
        hashSet.add(Integer.valueOf(ord.q9));
        hashSet.add(Integer.valueOf(ord.p9));
        hashSet.add(Integer.valueOf(ord.o9));
        hashSet.add(Integer.valueOf(ord.n9));
        hashSet.add(Integer.valueOf(ord.m9));
        hashSet.add(Integer.valueOf(ord.k9));
        hashSet.add(Integer.valueOf(ord.j9));
        hashSet.add(Integer.valueOf(ord.d9));
        hashSet.add(Integer.valueOf(ord.g9));
        hashSet.add(Integer.valueOf(ord.a9));
        hashSet.add(Integer.valueOf(ord.c9));
        hashSet.add(Integer.valueOf(ord.T8));
        hashSet.add(Integer.valueOf(ord.R8));
        hashSet.add(Integer.valueOf(ord.V8));
        hashSet.add(Integer.valueOf(ord.U8));
        hashSet.add(Integer.valueOf(ord.Q8));
        hashSet.add(Integer.valueOf(ord.P8));
        hashSet.add(Integer.valueOf(ord.O8));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.si));
        hashSet.add(Integer.valueOf(ord.ti));
        hashSet.add(Integer.valueOf(ord.E6));
        hashSet.add(Integer.valueOf(ord.D6));
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.kj));
        hashSet.add(Integer.valueOf(ord.ri));
        hashSet.add(Integer.valueOf(ord.u6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (yg2.S(mfe.w0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        no9 no9Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            vh7 vh7Var = (vh7) arrayList2.get(i2);
            TLRPC.Message message = vh7Var.k;
            String str = vh7Var.Y;
            long E0 = vh7.E0(message);
            if (E0 < 0) {
                i = (int) (-E0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (vh7Var.i1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(vh7Var.i1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(vh7Var);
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
        if (!z || (no9Var = this.d) == null) {
            return;
        }
        no9Var.f();
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.r4) {
            cw cwVar = this.b;
            int childCount = cwVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (cwVar.getChildAt(i3) instanceof vl3) {
                    ((vl3) cwVar.getChildAt(i3)).i0(0, true);
                }
                cwVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, vh7 vh7Var, int i2) {
        String str;
        if (vh7Var != null) {
            if (this.s0.z()) {
                this.s0.l(vh7Var, view, i2);
                return;
            }
            if (view instanceof vl3) {
                this.s0.p(vh7Var);
                return;
            }
            byte b = this.H.d;
            yo4 yo4Var = this.k0;
            ArrayList arrayList = this.f;
            e eVar = this.P;
            if (b == 0) {
                PhotoViewer.s0().U1(null, eVar, null);
                PhotoViewer.s0().o1(arrayList, i, 0L, 0L, 0L, yo4Var);
                this.V = PhotoViewer.s0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof nxa) {
                    ((nxa) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof rxa) {
                    rxa rxaVar = (rxa) view;
                    TLRPC.Document I0 = vh7Var.I0();
                    if (!rxaVar.K) {
                        if (rxaVar.J) {
                            hk4.I(k5.a(mfe.w0).a).g(I0);
                            rxaVar.f(true);
                            return;
                        } else {
                            vh7 message = rxaVar.getMessage();
                            message.P = true;
                            hk4.I(k5.a(mfe.w0).a).a0(I0, message, 0, 0);
                            rxaVar.f(true);
                            return;
                        }
                    }
                    if (!vh7Var.x()) {
                        an.u2(vh7Var, this.O, eVar);
                        return;
                    }
                    PhotoViewer.s0().U1(null, eVar, null);
                    int indexOf = arrayList.indexOf(vh7Var);
                    if (indexOf >= 0) {
                        PhotoViewer.s0().U1(null, eVar, null);
                        PhotoViewer.s0().o1(arrayList, indexOf, 0L, 0L, 0L, yo4Var);
                        this.V = PhotoViewer.s0().c;
                        return;
                    } else {
                        ArrayList s = qz6.s(vh7Var);
                        PhotoViewer.s0().U1(null, eVar, null);
                        PhotoViewer.s0().o1(s, 0, 0L, 0L, 0L, yo4Var);
                        this.V = PhotoViewer.s0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = vh7Var.k.media;
                    TLRPC.WebPage webPage = messageMedia != null ? messageMedia.webpage : null;
                    if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                        str = null;
                    } else {
                        if (webPage.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(vh7Var) == null) {
                                eVar.createArticleViewer(false).L(vh7Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = webPage.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            i24.E0(this.P, vh7Var, this.k0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                            return;
                        }
                        str = webPage.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((uxa) view).I;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
            }
        }
    }

    public final void f(vh7 vh7Var, View view, int i) {
        if (!this.s0.z()) {
            this.s0.c();
        }
        if (this.s0.z()) {
            this.s0.l(vh7Var, view, i);
        }
    }

    public final void g(String str) {
        if (an.I3(str)) {
            dl.n0(this.P, str, true, true);
        } else {
            g31.u(this.O, str);
        }
    }

    public ArrayList<ssd> getThemeDescriptions() {
        ArrayList<ssd> arrayList = new ArrayList<>();
        arrayList.add(new ssd(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.b5));
        arrayList.add(new ssd(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.U6));
        int i = ord.c7;
        cw cwVar = this.b;
        arrayList.add(new ssd(cwVar, TLObject.FLAG_13, new Class[]{rxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i));
        int i2 = ord.e7;
        arrayList.add(new ssd(cwVar, TLObject.FLAG_14, new Class[]{rxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(cwVar, 8, new Class[]{rxa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (rsd) null, ord.ij));
        arrayList.add(new ssd(cwVar, 0, new Class[]{vn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (rsd) null, ord.b6));
        arrayList.add(new ssd(cwVar, TLObject.FLAG_13, new Class[]{nxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(cwVar, TLObject.FLAG_14, new Class[]{nxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(cwVar, TLObject.FLAG_13, new Class[]{uxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(cwVar, TLObject.FLAG_14, new Class[]{uxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i2));
        hmb hmbVar = this.c;
        arrayList.add(new ssd(hmbVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.A6));
        arrayList.add(new ssd(hmbVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.s6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Runnable, vo4] */
    public final void h(final long j, final long j2, final long j3, final long j4, final eq4 eq4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (eq4Var == null ? (byte) -1 : eq4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.H = eq4Var;
        this.I = j;
        this.J = j2;
        this.L = j3;
        this.K = j4;
        this.M = str2;
        this.N = z;
        vo4 vo4Var = this.e;
        if (vo4Var != null) {
            an.r(vo4Var);
        }
        u04 u04Var = this.j0;
        an.r(u04Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.h0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.g0;
        hmb hmbVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (eq4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.Q = true;
            hmbVar.setVisibility(0);
            no9 no9Var = this.d;
            if (no9Var != null) {
                no9Var.f();
            }
            this.T++;
            cw cwVar = this.b;
            if (cwVar.getPinnedHeader() != null) {
                arrayList = arrayList4;
                cwVar.getPinnedHeader().setAlpha(0.0f);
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
        no9 no9Var2 = this.d;
        if (no9Var2 != null) {
            no9Var2.f();
        }
        if (!z5) {
            u04Var.run();
            hmbVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            ep4 ep4Var = this.l0;
            if (ep4Var != null) {
                ((fn3) ep4Var).i(false, null, null, false);
            }
        }
        final int i = this.T + 1;
        this.T = i;
        final int i2 = mfe.w0;
        ?? r0 = new Runnable() { // from class: vo4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                long j5;
                int i3;
                int i4;
                long j6;
                int i5;
                int i6;
                sad sadVar;
                final op4 op4Var = op4.this;
                ArrayList arrayList5 = op4Var.f;
                final long j7 = j;
                long j8 = j2;
                String str5 = str2;
                final eq4 eq4Var2 = eq4Var;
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
                        at7.b0(i7).Q0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    sad sadVar2 = new sad();
                    sadVar2.limit = i5;
                    sadVar2.q = str5;
                    sadVar2.filter = eq4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : eq4Var2.e;
                    sadVar2.community = kq7.w1(i3).j1(j8);
                    if (j6 > 0) {
                        sadVar2.min_date = (int) (j6 / 1000);
                    }
                    if (j5 > 0) {
                        sadVar2.max_date = (int) (j5 / 1000);
                    }
                    if (z6 && str5.equals(op4Var.x) && !arrayList5.isEmpty()) {
                        vh7 vh7Var = (vh7) w50.g(i6, arrayList5);
                        sadVar2.offset_id = vh7Var.i1();
                        sadVar2.offset_rate = op4Var.w;
                        sadVar2.offset_peer = kq7.w1(i3).n1(vh7.F1(vh7Var.k.peer_id));
                    } else {
                        sadVar2.offset_rate = 0;
                        sadVar2.offset_id = 0;
                        sadVar2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    }
                    sadVar2.flags |= i6;
                    sadVar2.folder_id = i4;
                    sadVar = sadVar2;
                } else {
                    pad padVar = new pad();
                    padVar.q = str5;
                    padVar.limit = 20;
                    padVar.filter = eq4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : eq4Var2.e;
                    padVar.peer = kq7.w1(k5.a(i7).a).n1(j7);
                    if (j9 > 0) {
                        padVar.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        padVar.max_date = (int) (j10 / 1000);
                    }
                    if (z6) {
                        str5 = str5;
                        if (str5.equals(op4Var.x) && !arrayList5.isEmpty()) {
                            padVar.offset_id = ((vh7) w50.g(1, arrayList5)).i1();
                            i3 = i7;
                            j6 = j9;
                            sadVar = padVar;
                        }
                    } else {
                        str5 = str5;
                    }
                    padVar.offset_id = 0;
                    i3 = i7;
                    j6 = j9;
                    sadVar = padVar;
                }
                final ArrayList arrayList8 = arrayList6;
                op4Var.x = str5;
                op4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                gq4.K1(op4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i8 = i;
                final String str6 = str5;
                final int i9 = i3;
                final long j11 = j6;
                connectionsManager.sendRequestTyped(sadVar, new jhe() { // from class: wo4
                    @Override // jhe
                    public final void a(Object obj, Object obj2) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i10 = i9;
                        final String str7 = str6;
                        if (tL_error == null) {
                            int size = messages_messages.messages.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                vh7 vh7Var2 = new vh7(i10, messages_messages.messages.get(i11), false, true);
                                vh7Var2.Y5(str7, true);
                                arrayList10.add(vh7Var2);
                            }
                        }
                        final op4 op4Var2 = op4.this;
                        final int i12 = i8;
                        final boolean z8 = z6;
                        final eq4 eq4Var3 = eq4Var2;
                        final long j12 = j7;
                        final long j13 = j11;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        an.h3(new Runnable() { // from class: xo4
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
                                ep4 ep4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                op4 op4Var3 = op4.this;
                                hp4 hp4Var = op4Var3.a0;
                                mp4 mp4Var = op4Var3.b0;
                                ArrayList arrayList15 = op4Var3.n;
                                SparseArray sparseArray2 = op4Var3.h;
                                ArrayList arrayList16 = op4Var3.h0;
                                HashMap hashMap = op4Var3.r;
                                ArrayList arrayList17 = op4Var3.g0;
                                ArrayList arrayList18 = op4Var3.f;
                                cw cwVar2 = op4Var3.b;
                                hmb hmbVar2 = op4Var3.c;
                                if (i12 != op4Var3.T) {
                                    return;
                                }
                                op4Var3.Q = false;
                                if (tL_error != null) {
                                    x8b x8bVar = hmbVar2.d;
                                    pj6 pj6Var = hmbVar2.e;
                                    x8bVar.setText(qo6.M0(2131745362, null));
                                    pj6Var.setVisibility(0);
                                    pj6Var.setText(qo6.M0(2131745369, null));
                                    hmbVar2.e(false, true);
                                    return;
                                }
                                hmbVar2.e(false, true);
                                x8b x8bVar2 = hmbVar2.d;
                                pj6 pj6Var2 = hmbVar2.e;
                                TLRPC.messages_Messages messages_messages2 = messages_messages;
                                op4Var3.w = messages_messages2.next_rate;
                                int i14 = i10;
                                at7.b0(i14).r1(messages_messages2.users, messages_messages2.chats, true, true);
                                kq7.w1(i14).q4(messages_messages2.users, false);
                                kq7.w1(i14).j4(messages_messages2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                op4Var3.S = messages_messages2.count;
                                String str9 = str7;
                                op4Var3.U = str9;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    boolean z10 = z9;
                                    vh7 vh7Var3 = (vh7) arrayList19.get(i15);
                                    ArrayList arrayList20 = arrayList19;
                                    String str10 = vh7Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str10);
                                    int i16 = i15;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str10, arrayList13);
                                        arrayList15.add(str10);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(vh7Var3);
                                    arrayList18.add(vh7Var3);
                                    sparseArray2.put(vh7Var3.i1(), vh7Var3);
                                    if (PhotoViewer.s0().W0()) {
                                        PhotoViewer s0 = PhotoViewer.s0();
                                        int i17 = op4Var3.V;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = s0.a7;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = s0.b7;
                                        if (i17 == s0.c) {
                                            if (sparseArrayArr[0].indexOfKey(vh7Var3.i1()) < 0) {
                                                if (s0.S5) {
                                                    arrayList22.add(vh7Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, vh7Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(vh7Var3.i1(), vh7Var3);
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
                                    i15 = i16 + 1;
                                    arrayList19 = arrayList20;
                                    z9 = z10;
                                    arrayList15 = arrayList14;
                                    sparseArray2 = sparseArray;
                                }
                                boolean z11 = z9;
                                if (arrayList18.size() > op4Var3.S) {
                                    op4Var3.S = arrayList18.size();
                                }
                                op4Var3.R = arrayList18.size() >= op4Var3.S;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                eq4 eq4Var4 = eq4Var3;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str8 = str9;
                                } else if (eq4Var4 != null) {
                                    if (TextUtils.isEmpty(op4Var3.U)) {
                                        str8 = str9;
                                        if (j12 == 0 && j13 == 0) {
                                            x8bVar2.setText(qo6.M0(2131745363, null));
                                            byte b2 = eq4Var4.d;
                                            String M0 = b2 == 1 ? qo6.M0(2131745368, null) : b2 == 0 ? qo6.M0(2131745366, null) : b2 == 2 ? qo6.M0(2131745367, null) : b2 == 3 ? qo6.M0(2131745365, null) : qo6.M0(2131745364, null);
                                            pj6Var2.setVisibility(0);
                                            pj6Var2.setText(M0);
                                        }
                                    } else {
                                        str8 = str9;
                                    }
                                    x8bVar2.setText(qo6.M0(2131745362, null));
                                    pj6Var2.setVisibility(0);
                                    pj6Var2.setText(qo6.M0(2131745369, null));
                                } else {
                                    str8 = str9;
                                    x8bVar2.setText(qo6.M0(2131745362, null));
                                    pj6Var2.setVisibility(8);
                                }
                                if (eq4Var4 != null) {
                                    byte b3 = eq4Var4.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            op4Var3.d = op4Var3.c0;
                                        } else if (b3 == 2) {
                                            op4Var3.d = op4Var3.d0;
                                        } else if (b3 == 3) {
                                            op4Var3.d = op4Var3.e0;
                                        } else if (b3 == 5) {
                                            op4Var3.d = op4Var3.f0;
                                        }
                                    } else if (TextUtils.isEmpty(op4Var3.U)) {
                                        op4Var3.d = mp4Var;
                                    } else {
                                        op4Var3.d = hp4Var;
                                    }
                                } else {
                                    op4Var3.d = hp4Var;
                                }
                                to9 adapter = cwVar2.getAdapter();
                                no9 no9Var3 = op4Var3.d;
                                if (adapter != no9Var3) {
                                    cwVar2.setAdapter(no9Var3);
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
                                    if (str8 != null && str8.length() >= 3 && (qo6.M0(2131745463, null).toLowerCase().startsWith(str8) || "saved messages".startsWith(str8))) {
                                        for (int i18 = 0; i18 < arrayList17.size(); i18++) {
                                            if (!(arrayList17.get(i18) instanceof TLRPC.User) || mfe.h(mfe.w0).f().id != ((TLRPC.User) arrayList17.get(i18)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, mfe.h(mfe.w0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        op4Var3.i0 = r12;
                                        if (str8 != null || str8.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (qo6.M0(2131754103, null).toLowerCase().startsWith(str8) || "archive".startsWith(str8)) {
                                                op4Var3.i0 = true;
                                            }
                                        }
                                        ep4Var2 = op4Var3.l0;
                                        i13 = r12;
                                        if (ep4Var2 != null) {
                                            ((fn3) ep4Var2).i(TextUtils.isEmpty(op4Var3.U), arrayList17, arrayList16, op4Var3.i0);
                                            i13 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    op4Var3.i0 = r12;
                                    if (str8 != null) {
                                    }
                                    view = null;
                                    ep4Var2 = op4Var3.l0;
                                    i13 = r12;
                                    if (ep4Var2 != null) {
                                    }
                                }
                                int i19 = -1;
                                View view2 = view;
                                for (int i20 = i13; i20 < size2; i20++) {
                                    View childAt = cwVar2.getChildAt(i20);
                                    if (childAt instanceof it4) {
                                        i19 = RecyclerView.U(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    cwVar2.removeView(view2);
                                }
                                if ((op4Var3.o0.getVisibility() == 0 && cwVar2.getChildCount() == 0) || (cwVar2.getAdapter() != mp4Var && view2 != null)) {
                                    op4Var3.getViewTreeObserver().addOnPreDrawListener(new w62(op4Var3, (it4) view2, i19, b));
                                }
                                op4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        an.i3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        ap4 ap4Var = this.o0;
        if (eq4Var == null) {
            ap4Var.setViewType(1);
            return;
        }
        byte b = eq4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.M)) {
                ap4Var.setViewType(2);
                return;
            } else {
                ap4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            ap4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            ap4Var.setViewType(4);
        } else if (b == 2) {
            ap4Var.setViewType(5);
        }
    }

    public final void i(ep4 ep4Var, boolean z) {
        this.l0 = ep4Var;
        if (!z || ep4Var == null) {
            return;
        }
        ArrayList arrayList = this.g0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((fn3) ep4Var).i(false, arrayList, this.h0, this.i0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.v0 = z;
        setPadding(0, i, 0, i2);
        cw cwVar = this.b;
        if (z) {
            cwVar.y1(0, i, 0, i2);
        } else {
            cwVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cwVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.v0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = mfe.w0;
        this.u0 = i;
        e38.f(i).b(this, e38.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e38.f(this.u0).n(this, e38.r4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        no9 no9Var;
        byte b = this.s;
        byte b2 = 3;
        if (an.S1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (no9Var = this.d) == this.b0) {
            this.v0 = true;
            no9Var.f();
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

    public void setBlurredBackgroundDrawableFactory(go0 go0Var) {
        jo0 jo0Var = new jo0(null);
        jo0Var.e = new yz((byte) 20);
        jo0Var.f(385875968, 402653183);
        jo0Var.e(385875968, 402653183);
        jo0Var.d(0, 0);
        jo0Var.f = 1.0f;
        jo0Var.h = 1.0f;
        fp4 fp4Var = this.q0;
        eo0 c = go0Var.c(fp4Var, jo0Var, false);
        fp4Var.b = c;
        c.s(an.M(11.5f));
        fp4Var.b.r(an.M(5.0f));
    }

    public void setChatPreviewDelegate(gfa gfaVar) {
        this.m0 = gfaVar;
    }

    public void setUiCallback(np4 np4Var) {
        this.s0 = np4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.t0 = z;
    }

    @Override // hrd
    public final void updateColors() {
        try {
            fp4 fp4Var = this.q0;
            if (fp4Var != null) {
                fp4Var.updateColors();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // ag4
    public final void e0(float f, int i) {
    }
}
