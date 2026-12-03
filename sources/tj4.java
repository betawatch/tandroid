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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class tj4 extends FrameLayout implements otb, zr7, sa4 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public jk4 E;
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
    public final lj4 T;
    public final mj4 U;
    public final rj4 V;
    public final oj4 W;
    public final cn0 a;
    public final qj4 a0;
    public final ru b;
    public final oj4 b0;
    public final s8b c;
    public final oj4 c0;
    public kc9 d;
    public final ArrayList d0;
    public bj4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final fw3 g0;
    public final SparseArray h;
    public final ej4 h0;
    public jj4 i0;
    public u2a j0;
    public final u86 k0;
    public final gj4 l0;
    public final bo m0;
    public final ArrayList n;
    public final kj4 n0;
    public final xx3 o0;
    public sj4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public tj4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new cn0(0, this, j63.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new lj4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new fw3(this, (byte) 5);
        this.h0 = new ej4(this);
        this.m0 = new bo((int[]) null);
        this.o0 = new xx3((Object) this, (byte) 25);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        uub.h(wtb.d6, null, this);
        ru ruVar = new ru((byte) 19, (Context) parentActivity, (Object) this);
        this.b = ruVar;
        ruVar.setOnItemClickListener(new q2d(this, (byte) 1));
        ruVar.setOnItemLongClickListener(new fj4((Object) this, (byte) 0));
        u86 u86Var = new u86();
        this.k0 = u86Var;
        ruVar.setLayoutManager(u86Var);
        gj4 gj4Var = new gj4((byte) 0, parentActivity, this);
        this.l0 = gj4Var;
        addView(gj4Var);
        addView(ruVar);
        ruVar.setSectionsType(2);
        ruVar.setSkipDrawSection(true);
        ruVar.setOnScrollListener(new hj4(this));
        kj4 kj4Var = new kj4(parentActivity);
        this.n0 = kj4Var;
        String u = of6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(kj4Var.c, u)) {
            kj4Var.c = u;
            kj4Var.a.t(u, true, true);
        }
        addView(kj4Var, sye.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new mj4(this);
        this.V = new rj4(this, getContext());
        this.W = new oj4(this, getContext(), 1);
        this.a0 = new qj4(this, getContext());
        this.b0 = new oj4(this, getContext(), 4);
        this.c0 = new oj4(this, getContext(), 2);
        s8b s8bVar = new s8b(parentActivity, gj4Var, 1, null);
        this.c = s8bVar;
        addView(s8bVar);
        ruVar.setEmptyView(s8bVar);
        s8bVar.setVisibility(8);
        a();
    }

    public static CharSequence b(s87 s87Var, boolean z) {
        return c(s87Var, z, 0, null);
    }

    public static CharSequence c(s87 s87Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        TLRPC.User user;
        TLRPC.TL_forumTopic f;
        TLRPC.TL_forumTopic f2;
        int i2;
        if (s87Var == null || (message = s87Var.k) == null) {
            return "";
        }
        if (s87.a4(message)) {
            j69 c = k69.f(s87Var.K1).c(s87.I1(s87Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (s87Var.q4()) {
            return s87Var.b1 ? of6.M0(2131744901, null) : s87Var.U0 ? of6.M0(2131744902, null) : of6.M0(2131744903, null);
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
            mo2 mo2Var = new mo2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                mo2Var.I = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(mo2Var, 0, spannableStringBuilder.length(), 0);
        }
        TLRPC.Message message2 = s87Var.k;
        if (message2.saved_peer_id != null) {
            if (s87Var.P1() >= 0) {
                user = yg7.s1(xgc.t0).X1(Long.valueOf(s87Var.P1()));
                M0 = null;
            } else if (s87Var.P1() < 0) {
                M0 = yg7.s1(xgc.t0).M0(Long.valueOf(-s87Var.P1()));
                user = null;
                M02 = null;
            } else {
                user = null;
                M0 = null;
            }
            M02 = M0;
        } else {
            TLRPC.User X1 = message2.from_id.user_id != 0 ? yg7.s1(xgc.t0).X1(Long.valueOf(s87Var.k.from_id.user_id)) : null;
            M0 = s87Var.k.from_id.chat_id != 0 ? yg7.s1(xgc.t0).M0(Long.valueOf(s87Var.k.peer_id.chat_id)) : null;
            if (M0 == null) {
                M0 = s87Var.k.from_id.channel_id != 0 ? yg7.s1(xgc.t0).M0(Long.valueOf(s87Var.k.peer_id.channel_id)) : null;
            }
            M02 = s87Var.k.peer_id.channel_id != 0 ? yg7.s1(xgc.t0).M0(Long.valueOf(s87Var.k.peer_id.channel_id)) : null;
            if (M02 == null) {
                M02 = s87Var.k.peer_id.chat_id != 0 ? yg7.s1(xgc.t0).M0(Long.valueOf(s87Var.k.peer_id.chat_id)) : null;
            }
            if (!ne2.V(M02) && !z) {
                M02 = null;
            }
            user = X1;
        }
        if (user != null) {
            if (M02 != null) {
                CharSequence charSequence2 = M02.title;
                if (ne2.c0(M02) && (f2 = yg7.s1(xgc.t0).h4.f(M02.id, s87.b2(s87Var.K1, s87Var.k, true, false))) != null) {
                    charSequence2 = jr4.k(f2, null, null);
                }
                CharSequence m = sx3.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(sx3.m(lhc.k(user, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = sx3.m(lhc.r(user), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (M0 != null) {
            CharSequence charSequence3 = M0.title;
            if (ne2.c0(M0) && (f = yg7.s1(xgc.t0).h4.f(M0.id, s87.b2(s87Var.K1, s87Var.k, true, false))) != null) {
                charSequence3 = jr4.k(f, null, null);
            }
            charSequence = sx3.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        float f = this.a.e;
        kj4 kj4Var = this.n0;
        kj4Var.setTranslationY((1.0f - f) * (-ol.M(24.0f)));
        kj4Var.setAlpha(f);
        kj4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // otb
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
    
        if (ne2.S(xgc.t0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        kc9 kc9Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            s87 s87Var = (s87) arrayList2.get(i2);
            TLRPC.Message message = s87Var.k;
            String str = s87Var.Y;
            long B0 = s87.B0(message);
            if (B0 < 0) {
                i = (int) (-B0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (s87Var.e1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(s87Var.e1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(s87Var);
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
        if (!z || (kc9Var = this.d) == null) {
            return;
        }
        kc9Var.f();
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.l4) {
            ru ruVar = this.b;
            int childCount = ruVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (ruVar.getChildAt(i3) instanceof mh3) {
                    ((mh3) ruVar.getChildAt(i3)).k0(0, true);
                }
                ruVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, s87 s87Var, int i2) {
        String str;
        if (s87Var != null) {
            if (this.p0.x0()) {
                this.p0.s(s87Var, view, i2);
                return;
            }
            if (view instanceof mh3) {
                this.p0.i0(s87Var);
                return;
            }
            byte b = this.E.d;
            ej4 ej4Var = this.h0;
            ArrayList arrayList = this.f;
            e eVar = this.M;
            if (b == 0) {
                PhotoViewer.r0().T1(null, eVar, null);
                PhotoViewer.r0().n1(arrayList, i, 0L, 0L, 0L, ej4Var);
                this.S = PhotoViewer.r0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof jka) {
                    ((jka) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof nka) {
                    nka nkaVar = (nka) view;
                    TLRPC.Document F0 = s87Var.F0();
                    if (!nkaVar.H) {
                        if (nkaVar.G) {
                            pe4.H(k5.a(xgc.t0).a).g(F0);
                            nkaVar.f(true);
                            return;
                        } else {
                            s87 message = nkaVar.getMessage();
                            message.P = true;
                            pe4.H(k5.a(xgc.t0).a).Z(F0, message, 0, 0);
                            nkaVar.f(true);
                            return;
                        }
                    }
                    if (!s87Var.x()) {
                        ol.r2(s87Var, this.L, eVar);
                        return;
                    }
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = arrayList.indexOf(s87Var);
                    if (indexOf >= 0) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(arrayList, indexOf, 0L, 0L, 0L, ej4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    } else {
                        ArrayList t = ig4.t(s87Var);
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(t, 0, 0L, 0L, 0L, ej4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = s87Var.k.media;
                    TLRPC.WebPage webPage = messageMedia != null ? messageMedia.webpage : null;
                    if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                        str = null;
                    } else {
                        if (webPage.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(s87Var) == null) {
                                eVar.createArticleViewer(false).L(s87Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = webPage.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            lx3.D0(this.M, s87Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                            return;
                        }
                        str = webPage.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((qka) view).F;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
                }
            }
        }
    }

    public final void f(s87 s87Var, View view, int i) {
        if (!this.p0.x0()) {
            this.p0.i();
        }
        if (this.p0.x0()) {
            this.p0.s(s87Var, view, i);
        }
    }

    public final void g(String str) {
        if (ol.E3(str)) {
            qj.n0(this.M, str, true, true);
        } else {
            k11.u(this.L, str);
        }
    }

    public ArrayList<wub> getThemeDescriptions() {
        ArrayList<wub> arrayList = new ArrayList<>();
        arrayList.add(new wub(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.h5));
        arrayList.add(new wub(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.a7));
        int i = wtb.i7;
        ru ruVar = this.b;
        arrayList.add(new wub(ruVar, TLObject.FLAG_13, new Class[]{nka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i));
        int i2 = wtb.k7;
        arrayList.add(new wub(ruVar, TLObject.FLAG_14, new Class[]{nka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(ruVar, 8, new Class[]{nka.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (vub) null, wtb.qj));
        arrayList.add(new wub(ruVar, 0, new Class[]{te6.class}, new String[]{"progressBar"}, (Drawable[]) null, (vub) null, wtb.h6));
        arrayList.add(new wub(ruVar, TLObject.FLAG_13, new Class[]{jka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(ruVar, TLObject.FLAG_14, new Class[]{jka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(ruVar, TLObject.FLAG_13, new Class[]{qka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(ruVar, TLObject.FLAG_14, new Class[]{qka.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i2));
        s8b s8bVar = this.c;
        arrayList.add(new wub(s8bVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.G6));
        arrayList.add(new wub(s8bVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.y6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [bj4, java.lang.Runnable] */
    public final void h(final long j, final long j2, final long j3, final long j4, final jk4 jk4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (jk4Var == null ? (byte) -1 : jk4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.E = jk4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        bj4 bj4Var = this.e;
        if (bj4Var != null) {
            ol.r(bj4Var);
        }
        fw3 fw3Var = this.g0;
        ol.r(fw3Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.e0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.d0;
        s8b s8bVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (jk4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.N = true;
            s8bVar.setVisibility(0);
            kc9 kc9Var = this.d;
            if (kc9Var != null) {
                kc9Var.f();
            }
            this.Q++;
            ru ruVar = this.b;
            if (ruVar.getPinnedHeader() != null) {
                arrayList = arrayList4;
                ruVar.getPinnedHeader().setAlpha(0.0f);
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
        kc9 kc9Var2 = this.d;
        if (kc9Var2 != null) {
            kc9Var2.f();
        }
        if (!z5) {
            fw3Var.run();
            s8bVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            jj4 jj4Var = this.i0;
            if (jj4Var != null) {
                ((wi3) jj4Var).i(false, null, null, false);
            }
        }
        final int i = this.Q + 1;
        this.Q = i;
        final int i2 = xgc.t0;
        ?? r0 = new Runnable() { // from class: bj4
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
                final tj4 tj4Var = tj4.this;
                ArrayList arrayList5 = tj4Var.f;
                final long j7 = j;
                long j8 = j2;
                String str5 = str2;
                final jk4 jk4Var2 = jk4Var;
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
                        oj7.a0(i7).M0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i5;
                    tL_messages_searchGlobal2.q = str5;
                    tL_messages_searchGlobal2.filter = jk4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : jk4Var2.e;
                    tL_messages_searchGlobal2.community = yg7.s1(i3).h1(j8);
                    if (j6 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j6 / 1000);
                    }
                    if (j5 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z6 && str5.equals(tj4Var.x) && !arrayList5.isEmpty()) {
                        s87 s87Var = (s87) z00.g(i6, arrayList5);
                        tL_messages_searchGlobal2.offset_id = s87Var.e1();
                        tL_messages_searchGlobal2.offset_rate = tj4Var.w;
                        tL_messages_searchGlobal2.offset_peer = yg7.s1(i3).j1(s87.B1(s87Var.k.peer_id));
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
                    tL_messages_search.filter = jk4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : jk4Var2.e;
                    tL_messages_search.peer = yg7.s1(k5.a(i7).a).j1(j7);
                    if (j9 > 0) {
                        tL_messages_search.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        tL_messages_search.max_date = (int) (j10 / 1000);
                    }
                    if (z6) {
                        str5 = str5;
                        if (str5.equals(tj4Var.x) && !arrayList5.isEmpty()) {
                            tL_messages_search.offset_id = ((s87) z00.g(1, arrayList5)).e1();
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
                tj4Var.x = str5;
                tj4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                lk4.I1(tj4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i8 = i;
                final String str6 = str5;
                final int i9 = i3;
                final long j11 = j6;
                connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new iic() { // from class: cj4
                    @Override // iic
                    public final void a(Object obj, Object obj2) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i10 = i9;
                        final String str7 = str6;
                        if (tL_error == null) {
                            int size = messages_messages.messages.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                s87 s87Var2 = new s87(i10, messages_messages.messages.get(i11), false, true);
                                s87Var2.K5(str7, true);
                                arrayList10.add(s87Var2);
                            }
                        }
                        final tj4 tj4Var2 = tj4.this;
                        final int i12 = i8;
                        final boolean z8 = z6;
                        final jk4 jk4Var3 = jk4Var2;
                        final long j12 = j7;
                        final long j13 = j11;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        ol.d3(new Runnable() { // from class: dj4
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
                                jj4 jj4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                tj4 tj4Var3 = tj4.this;
                                mj4 mj4Var = tj4Var3.U;
                                rj4 rj4Var = tj4Var3.V;
                                ArrayList arrayList15 = tj4Var3.n;
                                SparseArray sparseArray2 = tj4Var3.h;
                                ArrayList arrayList16 = tj4Var3.e0;
                                HashMap hashMap = tj4Var3.r;
                                ArrayList arrayList17 = tj4Var3.d0;
                                ArrayList arrayList18 = tj4Var3.f;
                                ru ruVar2 = tj4Var3.b;
                                s8b s8bVar2 = tj4Var3.c;
                                if (i12 != tj4Var3.Q) {
                                    return;
                                }
                                tj4Var3.N = false;
                                if (tL_error != null) {
                                    kva kvaVar = s8bVar2.d;
                                    ma6 ma6Var = s8bVar2.e;
                                    kvaVar.setText(of6.M0(2131745515, null));
                                    ma6Var.setVisibility(0);
                                    ma6Var.setText(of6.M0(2131745522, null));
                                    s8bVar2.e(false, true);
                                    return;
                                }
                                s8bVar2.e(false, true);
                                kva kvaVar2 = s8bVar2.d;
                                ma6 ma6Var2 = s8bVar2.e;
                                TLRPC.messages_Messages messages_messages2 = messages_messages;
                                tj4Var3.w = messages_messages2.next_rate;
                                int i14 = i10;
                                oj7.a0(i14).n1(messages_messages2.users, messages_messages2.chats, true, true);
                                yg7.s1(i14).i4(messages_messages2.users, false);
                                yg7.s1(i14).b4(messages_messages2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                tj4Var3.P = messages_messages2.count;
                                String str9 = str7;
                                tj4Var3.R = str9;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    boolean z10 = z9;
                                    s87 s87Var3 = (s87) arrayList19.get(i15);
                                    ArrayList arrayList20 = arrayList19;
                                    String str10 = s87Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str10);
                                    int i16 = i15;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str10, arrayList13);
                                        arrayList15.add(str10);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(s87Var3);
                                    arrayList18.add(s87Var3);
                                    sparseArray2.put(s87Var3.e1(), s87Var3);
                                    if (PhotoViewer.r0().V0()) {
                                        PhotoViewer r02 = PhotoViewer.r0();
                                        int i17 = tj4Var3.S;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = r02.X6;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = r02.Y6;
                                        if (i17 == r02.c) {
                                            if (sparseArrayArr[0].indexOfKey(s87Var3.e1()) < 0) {
                                                if (r02.P5) {
                                                    arrayList22.add(s87Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, s87Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(s87Var3.e1(), s87Var3);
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
                                if (arrayList18.size() > tj4Var3.P) {
                                    tj4Var3.P = arrayList18.size();
                                }
                                tj4Var3.O = arrayList18.size() >= tj4Var3.P;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                jk4 jk4Var4 = jk4Var3;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str8 = str9;
                                } else if (jk4Var4 != null) {
                                    if (TextUtils.isEmpty(tj4Var3.R)) {
                                        str8 = str9;
                                        if (j12 == 0 && j13 == 0) {
                                            kvaVar2.setText(of6.M0(2131745516, null));
                                            byte b2 = jk4Var4.d;
                                            String M0 = b2 == 1 ? of6.M0(2131745521, null) : b2 == 0 ? of6.M0(2131745519, null) : b2 == 2 ? of6.M0(2131745520, null) : b2 == 3 ? of6.M0(2131745518, null) : of6.M0(2131745517, null);
                                            ma6Var2.setVisibility(0);
                                            ma6Var2.setText(M0);
                                        }
                                    } else {
                                        str8 = str9;
                                    }
                                    kvaVar2.setText(of6.M0(2131745515, null));
                                    ma6Var2.setVisibility(0);
                                    ma6Var2.setText(of6.M0(2131745522, null));
                                } else {
                                    str8 = str9;
                                    kvaVar2.setText(of6.M0(2131745515, null));
                                    ma6Var2.setVisibility(8);
                                }
                                if (jk4Var4 != null) {
                                    byte b3 = jk4Var4.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            tj4Var3.d = tj4Var3.W;
                                        } else if (b3 == 2) {
                                            tj4Var3.d = tj4Var3.a0;
                                        } else if (b3 == 3) {
                                            tj4Var3.d = tj4Var3.b0;
                                        } else if (b3 == 5) {
                                            tj4Var3.d = tj4Var3.c0;
                                        }
                                    } else if (TextUtils.isEmpty(tj4Var3.R)) {
                                        tj4Var3.d = rj4Var;
                                    } else {
                                        tj4Var3.d = mj4Var;
                                    }
                                } else {
                                    tj4Var3.d = mj4Var;
                                }
                                rc9 adapter = ruVar2.getAdapter();
                                kc9 kc9Var3 = tj4Var3.d;
                                if (adapter != kc9Var3) {
                                    ruVar2.setAdapter(kc9Var3);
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
                                    if (str8 != null && str8.length() >= 3 && (of6.M0(2131745616, null).toLowerCase().startsWith(str8) || "saved messages".startsWith(str8))) {
                                        for (int i18 = 0; i18 < arrayList17.size(); i18++) {
                                            if (!(arrayList17.get(i18) instanceof TLRPC.User) || xgc.h(xgc.t0).f().id != ((TLRPC.User) arrayList17.get(i18)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, xgc.h(xgc.t0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        tj4Var3.f0 = r12;
                                        if (str8 != null || str8.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (of6.M0(2131754135, null).toLowerCase().startsWith(str8) || "archive".startsWith(str8)) {
                                                tj4Var3.f0 = true;
                                            }
                                        }
                                        jj4Var2 = tj4Var3.i0;
                                        i13 = r12;
                                        if (jj4Var2 != null) {
                                            ((wi3) jj4Var2).i(TextUtils.isEmpty(tj4Var3.R), arrayList17, arrayList16, tj4Var3.f0);
                                            i13 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    tj4Var3.f0 = r12;
                                    if (str8 != null) {
                                    }
                                    view = null;
                                    jj4Var2 = tj4Var3.i0;
                                    i13 = r12;
                                    if (jj4Var2 != null) {
                                    }
                                }
                                int i19 = -1;
                                View view2 = view;
                                for (int i20 = i13; i20 < size2; i20++) {
                                    View childAt = ruVar2.getChildAt(i20);
                                    if (childAt instanceof kn4) {
                                        i19 = RecyclerView.S(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    ruVar2.removeView(view2);
                                }
                                if ((tj4Var3.l0.getVisibility() == 0 && ruVar2.getChildCount() == 0) || (ruVar2.getAdapter() != rj4Var && view2 != null)) {
                                    tj4Var3.getViewTreeObserver().addOnPreDrawListener(new z42(tj4Var3, (kn4) view2, i19, b));
                                }
                                tj4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        ol.e3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        gj4 gj4Var = this.l0;
        if (jk4Var == null) {
            gj4Var.setViewType(1);
            return;
        }
        byte b = jk4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.J)) {
                gj4Var.setViewType(2);
                return;
            } else {
                gj4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            gj4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            gj4Var.setViewType(4);
        } else if (b == 2) {
            gj4Var.setViewType(5);
        }
    }

    public final void i(jj4 jj4Var, boolean z) {
        this.i0 = jj4Var;
        if (!z || jj4Var == null) {
            return;
        }
        ArrayList arrayList = this.d0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((wi3) jj4Var).i(false, arrayList, this.e0, this.f0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        ru ruVar = this.b;
        if (z) {
            ruVar.x1(0, i, 0, i2);
        } else {
            ruVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ruVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.s0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = xgc.t0;
        this.r0 = i;
        ds7.f(i).b(this, ds7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ds7.f(this.r0).n(this, ds7.l4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        kc9 kc9Var;
        byte b = this.s;
        byte b2 = 3;
        if (ol.P1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (kc9Var = this.d) == this.V) {
            this.s0 = true;
            kc9Var.f();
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

    public void setBlurredBackgroundDrawableFactory(im0 im0Var) {
        lm0 lm0Var = new lm0(null);
        lm0Var.e = new v00((byte) 17);
        lm0Var.f(385875968, 402653183);
        lm0Var.e(385875968, 402653183);
        lm0Var.d(0, 0);
        lm0Var.f = 1.0f;
        lm0Var.h = 1.0f;
        kj4 kj4Var = this.n0;
        gm0 c = im0Var.c(kj4Var, lm0Var, false);
        kj4Var.b = c;
        c.s(ol.M(11.5f));
        kj4Var.b.r(ol.M(5.0f));
    }

    public void setChatPreviewDelegate(u2a u2aVar) {
        this.j0 = u2aVar;
    }

    public void setUiCallback(sj4 sj4Var) {
        this.p0 = sj4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override // otb
    public final void updateColors() {
        try {
            kj4 kj4Var = this.n0;
            if (kj4Var != null) {
                kj4Var.updateColors();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // sa4
    public final void G(float f, int i) {
    }
}
