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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ci4 extends FrameLayout implements qrb, hq7, d94 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public ti4 E;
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
    public final th4 T;
    public final uh4 U;
    public final ai4 V;
    public final wh4 W;
    public final fm0 a;
    public final yh4 a0;
    public final fu b;
    public final wh4 b0;
    public final u6b c;
    public final wh4 c0;
    public qa9 d;
    public final ArrayList d0;
    public kh4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final l04 g0;
    public final SparseArray h;
    public final nh4 h0;
    public rh4 i0;
    public c1a j0;
    public final e76 k0;
    public final oh4 l0;
    public final pn m0;
    public final ArrayList n;
    public final sh4 n0;
    public final xw3 o0;
    public bi4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public ci4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new fm0(0, this, v43.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new th4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new l04(this, (byte) 3);
        this.h0 = new nh4(this);
        this.m0 = new pn((int[]) null);
        this.o0 = new xw3((Object) this, (byte) 23);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        vsb.h(xrb.d6, null, this);
        fu fuVar = new fu((byte) 19, (Context) parentActivity, (Object) this);
        this.b = fuVar;
        byte b = 1;
        fuVar.setOnItemClickListener(new o0d(this, b));
        fuVar.setOnItemLongClickListener(new h44(this, b));
        e76 e76Var = new e76();
        this.k0 = e76Var;
        fuVar.setLayoutManager(e76Var);
        oh4 oh4Var = new oh4((byte) 0, parentActivity, this);
        this.l0 = oh4Var;
        addView(oh4Var);
        addView(fuVar);
        fuVar.setSectionsType(2);
        fuVar.setSkipDrawSection(true);
        fuVar.setOnScrollListener(new ph4(this));
        sh4 sh4Var = new sh4(parentActivity);
        this.n0 = sh4Var;
        String u = xd6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(sh4Var.c, u)) {
            sh4Var.c = u;
            sh4Var.a.t(u, true, true);
        }
        addView(sh4Var, rwe.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new uh4(this);
        this.V = new ai4(this, getContext());
        this.W = new wh4(this, getContext(), 1);
        this.a0 = new yh4(this, getContext());
        this.b0 = new wh4(this, getContext(), 4);
        this.c0 = new wh4(this, getContext(), 2);
        u6b u6bVar = new u6b(parentActivity, oh4Var, 1, null);
        this.c = u6bVar;
        addView(u6bVar);
        fuVar.setEmptyView(u6bVar);
        u6bVar.setVisibility(8);
        a();
    }

    public static CharSequence b(a77 a77Var, boolean z) {
        return c(a77Var, z, 0, null);
    }

    public static CharSequence c(a77 a77Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        TLRPC.User user;
        TLRPC.TL_forumTopic f;
        TLRPC.TL_forumTopic f2;
        int i2;
        if (a77Var == null || (message = a77Var.k) == null) {
            return "";
        }
        if (a77.a4(message)) {
            o49 c = p49.f(a77Var.K1).c(a77.I1(a77Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (a77Var.q4()) {
            return a77Var.b1 ? xd6.M0(2131744907, null) : a77Var.U0 ? xd6.M0(2131744908, null) : xd6.M0(2131744909, null);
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
            gn2 gn2Var = new gn2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                gn2Var.I = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(gn2Var, 0, spannableStringBuilder.length(), 0);
        }
        TLRPC.Message message2 = a77Var.k;
        if (message2.saved_peer_id != null) {
            if (a77Var.P1() >= 0) {
                user = ef7.s1(wec.t0).X1(Long.valueOf(a77Var.P1()));
                M0 = null;
            } else if (a77Var.P1() < 0) {
                M0 = ef7.s1(wec.t0).M0(Long.valueOf(-a77Var.P1()));
                user = null;
                M02 = null;
            } else {
                user = null;
                M0 = null;
            }
            M02 = M0;
        } else {
            TLRPC.User X1 = message2.from_id.user_id != 0 ? ef7.s1(wec.t0).X1(Long.valueOf(a77Var.k.from_id.user_id)) : null;
            M0 = a77Var.k.from_id.chat_id != 0 ? ef7.s1(wec.t0).M0(Long.valueOf(a77Var.k.peer_id.chat_id)) : null;
            if (M0 == null) {
                M0 = a77Var.k.from_id.channel_id != 0 ? ef7.s1(wec.t0).M0(Long.valueOf(a77Var.k.peer_id.channel_id)) : null;
            }
            M02 = a77Var.k.peer_id.channel_id != 0 ? ef7.s1(wec.t0).M0(Long.valueOf(a77Var.k.peer_id.channel_id)) : null;
            if (M02 == null) {
                M02 = a77Var.k.peer_id.chat_id != 0 ? ef7.s1(wec.t0).M0(Long.valueOf(a77Var.k.peer_id.chat_id)) : null;
            }
            if (!gd2.V(M02) && !z) {
                M02 = null;
            }
            user = X1;
        }
        if (user != null) {
            if (M02 != null) {
                CharSequence charSequence2 = M02.title;
                if (gd2.c0(M02) && (f2 = ef7.s1(wec.t0).h4.f(M02.id, a77.b2(a77Var.K1, a77Var.k, true, false))) != null) {
                    charSequence2 = up4.k(f2, null, null);
                }
                CharSequence m = bw3.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(bw3.m(jfc.k(user, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = bw3.m(jfc.r(user), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (M0 != null) {
            CharSequence charSequence3 = M0.title;
            if (gd2.c0(M0) && (f = ef7.s1(wec.t0).h4.f(M0.id, a77.b2(a77Var.K1, a77Var.k, true, false))) != null) {
                charSequence3 = up4.k(f, null, null);
            }
            charSequence = bw3.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        float f = this.a.e;
        sh4 sh4Var = this.n0;
        sh4Var.setTranslationY((1.0f - f) * (-hl.M(24.0f)));
        sh4Var.setAlpha(f);
        sh4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.e7));
        hashSet.add(Integer.valueOf(xrb.f7));
        hashSet.add(Integer.valueOf(xrb.k7));
        hashSet.add(Integer.valueOf(xrb.T8));
        hashSet.add(Integer.valueOf(xrb.c9));
        hashSet.add(Integer.valueOf(xrb.d9));
        hashSet.add(Integer.valueOf(xrb.C9));
        hashSet.add(Integer.valueOf(xrb.B9));
        hashSet.add(Integer.valueOf(xrb.z9));
        hashSet.add(Integer.valueOf(xrb.A9));
        hashSet.add(Integer.valueOf(xrb.y9));
        hashSet.add(Integer.valueOf(xrb.x9));
        hashSet.add(Integer.valueOf(xrb.w9));
        hashSet.add(Integer.valueOf(xrb.v9));
        hashSet.add(Integer.valueOf(xrb.u9));
        hashSet.add(Integer.valueOf(xrb.t9));
        hashSet.add(Integer.valueOf(xrb.s9));
        hashSet.add(Integer.valueOf(xrb.q9));
        hashSet.add(Integer.valueOf(xrb.p9));
        hashSet.add(Integer.valueOf(xrb.j9));
        hashSet.add(Integer.valueOf(xrb.m9));
        hashSet.add(Integer.valueOf(xrb.g9));
        hashSet.add(Integer.valueOf(xrb.i9));
        hashSet.add(Integer.valueOf(xrb.Z8));
        hashSet.add(Integer.valueOf(xrb.X8));
        hashSet.add(Integer.valueOf(xrb.b9));
        hashSet.add(Integer.valueOf(xrb.a9));
        hashSet.add(Integer.valueOf(xrb.W8));
        hashSet.add(Integer.valueOf(xrb.V8));
        hashSet.add(Integer.valueOf(xrb.U8));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.Ai));
        hashSet.add(Integer.valueOf(xrb.Bi));
        hashSet.add(Integer.valueOf(xrb.K6));
        hashSet.add(Integer.valueOf(xrb.J6));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.sj));
        hashSet.add(Integer.valueOf(xrb.zi));
        hashSet.add(Integer.valueOf(xrb.A6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (gd2.S(wec.t0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        qa9 qa9Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            a77 a77Var = (a77) arrayList2.get(i2);
            TLRPC.Message message = a77Var.k;
            String str = a77Var.Y;
            long B0 = a77.B0(message);
            if (B0 < 0) {
                i = (int) (-B0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (a77Var.e1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(a77Var.e1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(a77Var);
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
        if (!z || (qa9Var = this.d) == null) {
            return;
        }
        qa9Var.f();
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.l4) {
            fu fuVar = this.b;
            int childCount = fuVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (fuVar.getChildAt(i3) instanceof ag3) {
                    ((ag3) fuVar.getChildAt(i3)).k0(0, true);
                }
                fuVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, a77 a77Var, int i2) {
        String str;
        if (a77Var != null) {
            if (this.p0.u()) {
                this.p0.h(a77Var, view, i2);
                return;
            }
            if (view instanceof ag3) {
                this.p0.r(a77Var);
                return;
            }
            byte b = this.E.d;
            nh4 nh4Var = this.h0;
            ArrayList arrayList = this.f;
            e eVar = this.M;
            if (b == 0) {
                PhotoViewer.r0().T1(null, eVar, null);
                PhotoViewer.r0().n1(arrayList, i, 0L, 0L, 0L, nh4Var);
                this.S = PhotoViewer.r0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof oia) {
                    ((oia) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof sia) {
                    sia siaVar = (sia) view;
                    TLRPC.Document F0 = a77Var.F0();
                    if (!siaVar.H) {
                        if (siaVar.G) {
                            zc4.H(k5.a(wec.t0).a).g(F0);
                            siaVar.f(true);
                            return;
                        } else {
                            a77 message = siaVar.getMessage();
                            message.P = true;
                            zc4.H(k5.a(wec.t0).a).Y(F0, message, 0, 0);
                            siaVar.f(true);
                            return;
                        }
                    }
                    if (!a77Var.x()) {
                        hl.r2(a77Var, this.L, eVar);
                        return;
                    }
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = arrayList.indexOf(a77Var);
                    if (indexOf >= 0) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(arrayList, indexOf, 0L, 0L, 0L, nh4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    } else {
                        ArrayList u = se4.u(a77Var);
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(u, 0, 0L, 0L, 0L, nh4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = a77Var.k.media;
                    TLRPC.WebPage webPage = messageMedia != null ? messageMedia.webpage : null;
                    if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                        str = null;
                    } else {
                        if (webPage.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(a77Var) == null) {
                                eVar.createArticleViewer(false).L(a77Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = webPage.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            uv3.J0(this.M, a77Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                            return;
                        }
                        str = webPage.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((via) view).F;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
        }
    }

    public final void f(a77 a77Var, View view, int i) {
        if (!this.p0.u()) {
            this.p0.e();
        }
        if (this.p0.u()) {
            this.p0.h(a77Var, view, i);
        }
    }

    public final void g(String str) {
        if (hl.E3(str)) {
            jj.n0(this.M, str, true, true);
        } else {
            n01.u(this.L, str);
        }
    }

    public ArrayList<xsb> getThemeDescriptions() {
        ArrayList<xsb> arrayList = new ArrayList<>();
        arrayList.add(new xsb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.h5));
        arrayList.add(new xsb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.a7));
        int i = xrb.i7;
        fu fuVar = this.b;
        arrayList.add(new xsb(fuVar, TLObject.FLAG_13, new Class[]{sia.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i));
        int i2 = xrb.k7;
        arrayList.add(new xsb(fuVar, TLObject.FLAG_14, new Class[]{sia.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(fuVar, 8, new Class[]{sia.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (wsb) null, xrb.qj));
        arrayList.add(new xsb(fuVar, 0, new Class[]{cd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (wsb) null, xrb.h6));
        arrayList.add(new xsb(fuVar, TLObject.FLAG_13, new Class[]{oia.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(fuVar, TLObject.FLAG_14, new Class[]{oia.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(fuVar, TLObject.FLAG_13, new Class[]{via.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(fuVar, TLObject.FLAG_14, new Class[]{via.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i2));
        u6b u6bVar = this.c;
        arrayList.add(new xsb(u6bVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.G6));
        arrayList.add(new xsb(u6bVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, xrb.y6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Runnable, kh4] */
    public final void h(final long j, final long j2, final long j3, final long j4, final ti4 ti4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (ti4Var == null ? (byte) -1 : ti4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.E = ti4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        kh4 kh4Var = this.e;
        if (kh4Var != null) {
            hl.r(kh4Var);
        }
        l04 l04Var = this.g0;
        hl.r(l04Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.e0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.d0;
        u6b u6bVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (ti4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.N = true;
            u6bVar.setVisibility(0);
            qa9 qa9Var = this.d;
            if (qa9Var != null) {
                qa9Var.f();
            }
            this.Q++;
            fu fuVar = this.b;
            if (fuVar.getPinnedHeader() != null) {
                arrayList = arrayList4;
                fuVar.getPinnedHeader().setAlpha(0.0f);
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
        qa9 qa9Var2 = this.d;
        if (qa9Var2 != null) {
            qa9Var2.f();
        }
        if (!z5) {
            l04Var.run();
            u6bVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            rh4 rh4Var = this.i0;
            if (rh4Var != null) {
                ((jh3) rh4Var).i(false, null, null, false);
            }
        }
        final int i = this.Q + 1;
        this.Q = i;
        final int i2 = wec.t0;
        ?? r0 = new Runnable() { // from class: kh4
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
                final ci4 ci4Var = ci4.this;
                ArrayList arrayList5 = ci4Var.f;
                final long j7 = j;
                long j8 = j2;
                String str5 = str2;
                final ti4 ti4Var2 = ti4Var;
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
                        uh7.a0(i7).M0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i5;
                    tL_messages_searchGlobal2.q = str5;
                    tL_messages_searchGlobal2.filter = ti4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : ti4Var2.e;
                    tL_messages_searchGlobal2.community = ef7.s1(i3).h1(j8);
                    if (j6 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j6 / 1000);
                    }
                    if (j5 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z6 && str5.equals(ci4Var.x) && !arrayList5.isEmpty()) {
                        a77 a77Var = (a77) b00.g(i6, arrayList5);
                        tL_messages_searchGlobal2.offset_id = a77Var.e1();
                        tL_messages_searchGlobal2.offset_rate = ci4Var.w;
                        tL_messages_searchGlobal2.offset_peer = ef7.s1(i3).j1(a77.B1(a77Var.k.peer_id));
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
                    tL_messages_search.filter = ti4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : ti4Var2.e;
                    tL_messages_search.peer = ef7.s1(k5.a(i7).a).j1(j7);
                    if (j9 > 0) {
                        tL_messages_search.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        tL_messages_search.max_date = (int) (j10 / 1000);
                    }
                    if (z6) {
                        str5 = str5;
                        if (str5.equals(ci4Var.x) && !arrayList5.isEmpty()) {
                            tL_messages_search.offset_id = ((a77) b00.g(1, arrayList5)).e1();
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
                ci4Var.x = str5;
                ci4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                vi4.E1(ci4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i8 = i;
                final String str6 = str5;
                final int i9 = i3;
                final long j11 = j6;
                connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new ggc() { // from class: lh4
                    @Override // ggc
                    public final void a(Object obj, Object obj2) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i10 = i9;
                        final String str7 = str6;
                        if (tL_error == null) {
                            int size = messages_messages.messages.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                a77 a77Var2 = new a77(i10, messages_messages.messages.get(i11), false, true);
                                a77Var2.J5(str7, true);
                                arrayList10.add(a77Var2);
                            }
                        }
                        final ci4 ci4Var2 = ci4.this;
                        final int i12 = i8;
                        final boolean z8 = z6;
                        final ti4 ti4Var3 = ti4Var2;
                        final long j12 = j7;
                        final long j13 = j11;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        hl.d3(new Runnable() { // from class: mh4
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
                                rh4 rh4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                ci4 ci4Var3 = ci4.this;
                                uh4 uh4Var = ci4Var3.U;
                                ai4 ai4Var = ci4Var3.V;
                                ArrayList arrayList15 = ci4Var3.n;
                                SparseArray sparseArray2 = ci4Var3.h;
                                ArrayList arrayList16 = ci4Var3.e0;
                                HashMap hashMap = ci4Var3.r;
                                ArrayList arrayList17 = ci4Var3.d0;
                                ArrayList arrayList18 = ci4Var3.f;
                                fu fuVar2 = ci4Var3.b;
                                u6b u6bVar2 = ci4Var3.c;
                                if (i12 != ci4Var3.Q) {
                                    return;
                                }
                                ci4Var3.N = false;
                                if (tL_error != null) {
                                    nta ntaVar = u6bVar2.d;
                                    v86 v86Var = u6bVar2.e;
                                    ntaVar.setText(xd6.M0(2131745520, null));
                                    v86Var.setVisibility(0);
                                    v86Var.setText(xd6.M0(2131745527, null));
                                    u6bVar2.e(false, true);
                                    return;
                                }
                                u6bVar2.e(false, true);
                                nta ntaVar2 = u6bVar2.d;
                                v86 v86Var2 = u6bVar2.e;
                                TLRPC.messages_Messages messages_messages2 = messages_messages;
                                ci4Var3.w = messages_messages2.next_rate;
                                int i14 = i10;
                                uh7.a0(i14).n1(messages_messages2.users, messages_messages2.chats, true, true);
                                ef7.s1(i14).j4(messages_messages2.users, false);
                                ef7.s1(i14).c4(messages_messages2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                ci4Var3.P = messages_messages2.count;
                                String str9 = str7;
                                ci4Var3.R = str9;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    boolean z10 = z9;
                                    a77 a77Var3 = (a77) arrayList19.get(i15);
                                    ArrayList arrayList20 = arrayList19;
                                    String str10 = a77Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str10);
                                    int i16 = i15;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str10, arrayList13);
                                        arrayList15.add(str10);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(a77Var3);
                                    arrayList18.add(a77Var3);
                                    sparseArray2.put(a77Var3.e1(), a77Var3);
                                    if (PhotoViewer.r0().V0()) {
                                        PhotoViewer r02 = PhotoViewer.r0();
                                        int i17 = ci4Var3.S;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = r02.X6;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = r02.Y6;
                                        if (i17 == r02.c) {
                                            if (sparseArrayArr[0].indexOfKey(a77Var3.e1()) < 0) {
                                                if (r02.P5) {
                                                    arrayList22.add(a77Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, a77Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(a77Var3.e1(), a77Var3);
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
                                if (arrayList18.size() > ci4Var3.P) {
                                    ci4Var3.P = arrayList18.size();
                                }
                                ci4Var3.O = arrayList18.size() >= ci4Var3.P;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                ti4 ti4Var4 = ti4Var3;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str8 = str9;
                                } else if (ti4Var4 != null) {
                                    if (TextUtils.isEmpty(ci4Var3.R)) {
                                        str8 = str9;
                                        if (j12 == 0 && j13 == 0) {
                                            ntaVar2.setText(xd6.M0(2131745521, null));
                                            byte b2 = ti4Var4.d;
                                            String M0 = b2 == 1 ? xd6.M0(2131745526, null) : b2 == 0 ? xd6.M0(2131745524, null) : b2 == 2 ? xd6.M0(2131745525, null) : b2 == 3 ? xd6.M0(2131745523, null) : xd6.M0(2131745522, null);
                                            v86Var2.setVisibility(0);
                                            v86Var2.setText(M0);
                                        }
                                    } else {
                                        str8 = str9;
                                    }
                                    ntaVar2.setText(xd6.M0(2131745520, null));
                                    v86Var2.setVisibility(0);
                                    v86Var2.setText(xd6.M0(2131745527, null));
                                } else {
                                    str8 = str9;
                                    ntaVar2.setText(xd6.M0(2131745520, null));
                                    v86Var2.setVisibility(8);
                                }
                                if (ti4Var4 != null) {
                                    byte b3 = ti4Var4.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            ci4Var3.d = ci4Var3.W;
                                        } else if (b3 == 2) {
                                            ci4Var3.d = ci4Var3.a0;
                                        } else if (b3 == 3) {
                                            ci4Var3.d = ci4Var3.b0;
                                        } else if (b3 == 5) {
                                            ci4Var3.d = ci4Var3.c0;
                                        }
                                    } else if (TextUtils.isEmpty(ci4Var3.R)) {
                                        ci4Var3.d = ai4Var;
                                    } else {
                                        ci4Var3.d = uh4Var;
                                    }
                                } else {
                                    ci4Var3.d = uh4Var;
                                }
                                xa9 adapter = fuVar2.getAdapter();
                                qa9 qa9Var3 = ci4Var3.d;
                                if (adapter != qa9Var3) {
                                    fuVar2.setAdapter(qa9Var3);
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
                                    if (str8 != null && str8.length() >= 3 && (xd6.M0(2131745621, null).toLowerCase().startsWith(str8) || "saved messages".startsWith(str8))) {
                                        for (int i18 = 0; i18 < arrayList17.size(); i18++) {
                                            if (!(arrayList17.get(i18) instanceof TLRPC.User) || wec.h(wec.t0).f().id != ((TLRPC.User) arrayList17.get(i18)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, wec.h(wec.t0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        ci4Var3.f0 = r12;
                                        if (str8 != null || str8.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (xd6.M0(2131754135, null).toLowerCase().startsWith(str8) || "archive".startsWith(str8)) {
                                                ci4Var3.f0 = true;
                                            }
                                        }
                                        rh4Var2 = ci4Var3.i0;
                                        i13 = r12;
                                        if (rh4Var2 != null) {
                                            ((jh3) rh4Var2).i(TextUtils.isEmpty(ci4Var3.R), arrayList17, arrayList16, ci4Var3.f0);
                                            i13 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    ci4Var3.f0 = r12;
                                    if (str8 != null) {
                                    }
                                    view = null;
                                    rh4Var2 = ci4Var3.i0;
                                    i13 = r12;
                                    if (rh4Var2 != null) {
                                    }
                                }
                                int i19 = -1;
                                View view2 = view;
                                for (int i20 = i13; i20 < size2; i20++) {
                                    View childAt = fuVar2.getChildAt(i20);
                                    if (childAt instanceof ul4) {
                                        i19 = RecyclerView.S(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    fuVar2.removeView(view2);
                                }
                                if ((ci4Var3.l0.getVisibility() == 0 && fuVar2.getChildCount() == 0) || (fuVar2.getAdapter() != ai4Var && view2 != null)) {
                                    ci4Var3.getViewTreeObserver().addOnPreDrawListener(new w32(ci4Var3, (ul4) view2, i19, b));
                                }
                                ci4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        hl.e3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        oh4 oh4Var = this.l0;
        if (ti4Var == null) {
            oh4Var.setViewType(1);
            return;
        }
        byte b = ti4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.J)) {
                oh4Var.setViewType(2);
                return;
            } else {
                oh4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            oh4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            oh4Var.setViewType(4);
        } else if (b == 2) {
            oh4Var.setViewType(5);
        }
    }

    public final void i(rh4 rh4Var, boolean z) {
        this.i0 = rh4Var;
        if (!z || rh4Var == null) {
            return;
        }
        ArrayList arrayList = this.d0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((jh3) rh4Var).i(false, arrayList, this.e0, this.f0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        fu fuVar = this.b;
        if (z) {
            fuVar.t1(0, i, 0, i2);
        } else {
            fuVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fuVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.s0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = wec.t0;
        this.r0 = i;
        lq7.f(i).b(this, lq7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.r0).n(this, lq7.l4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qa9 qa9Var;
        byte b = this.s;
        byte b2 = 3;
        if (hl.P1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (qa9Var = this.d) == this.V) {
            this.s0 = true;
            qa9Var.f();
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

    public void setBlurredBackgroundDrawableFactory(ll0 ll0Var) {
        ol0 ol0Var = new ol0(null);
        ol0Var.e = new wz((byte) 17);
        ol0Var.f(385875968, 402653183);
        ol0Var.e(385875968, 402653183);
        ol0Var.d(0, 0);
        ol0Var.f = 1.0f;
        ol0Var.h = 1.0f;
        sh4 sh4Var = this.n0;
        jl0 c = ll0Var.c(sh4Var, ol0Var, false);
        sh4Var.b = c;
        c.s(hl.M(11.5f));
        sh4Var.b.r(hl.M(5.0f));
    }

    public void setChatPreviewDelegate(c1a c1aVar) {
        this.j0 = c1aVar;
    }

    public void setUiCallback(bi4 bi4Var) {
        this.p0 = bi4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override // qrb
    public final void updateColors() {
        try {
            sh4 sh4Var = this.n0;
            if (sh4Var != null) {
                sh4Var.updateColors();
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // d94
    public final void X(float f, int i) {
    }
}
