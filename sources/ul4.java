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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ul4 extends FrameLayout implements tie, uv7, kc4 {
    public static final SpannableStringBuilder[] w0 = new SpannableStringBuilder[3];
    public km4 H;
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
    public final nl4 W;
    public final fo0 a;
    public final ol4 a0;
    public final ov b;
    public final sl4 b0;
    public final zab c;
    public final ql4 c0;
    public jf9 d;
    public final rl4 d0;
    public el4 e;
    public final ql4 e0;
    public final ArrayList f;
    public final ql4 f0;
    public final ArrayList g0;
    public final SparseArray h;
    public final ArrayList h0;
    public boolean i0;
    public final qu3 j0;
    public final hl4 k0;
    public ll4 l0;
    public l5a m0;
    public final ArrayList n;
    public final tb6 n0;
    public final il4 o0;
    public final cp p0;
    public final ml4 q0;
    public final HashMap r;
    public final zk4 r0;
    public byte s;
    public tl4 s0;
    public boolean t0;
    public int u0;
    public boolean v0;
    public int w;
    public String x;
    public String y;

    public ul4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new fo0(0, this, h63.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.W = new nl4(0, 0L);
        this.g0 = new ArrayList();
        this.h0 = new ArrayList();
        this.j0 = new qu3(this, (byte) 7);
        this.k0 = new hl4(this);
        this.p0 = new cp((int[]) null);
        this.r0 = new zk4(this, (byte) 1);
        this.P = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.O = parentActivity;
        cke.h(aje.X5, null, this);
        ov ovVar = new ov((byte) 19, (Context) parentActivity, (Object) this);
        this.b = ovVar;
        ovVar.setOnItemClickListener(new dl4(this, (byte) 0));
        ovVar.setOnItemLongClickListener(new yd3((Object) this, (byte) 6));
        tb6 tb6Var = new tb6();
        this.n0 = tb6Var;
        ovVar.setLayoutManager(tb6Var);
        il4 il4Var = new il4((byte) 0, parentActivity, this);
        this.o0 = il4Var;
        addView(il4Var);
        addView(ovVar);
        ovVar.setSectionsType(2);
        ovVar.setSkipDrawSection(true);
        ovVar.setOnScrollListener(new jl4(this));
        ml4 ml4Var = new ml4(parentActivity);
        this.q0 = ml4Var;
        String u = ki6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(ml4Var.c, u)) {
            ml4Var.c = u;
            ml4Var.a.t(u, true, true);
        }
        addView(ml4Var, nqh.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.a0 = new ol4(this);
        this.b0 = new sl4(this, getContext());
        this.c0 = new ql4(this, getContext(), 1);
        this.d0 = new rl4(this, getContext());
        this.e0 = new ql4(this, getContext(), 4);
        this.f0 = new ql4(this, getContext(), 2);
        zab zabVar = new zab(parentActivity, il4Var, 1, null);
        this.c = zabVar;
        addView(zabVar);
        ovVar.setEmptyView(zabVar);
        zabVar.setVisibility(8);
        a();
    }

    public static CharSequence b(xa7 xa7Var, boolean z) {
        return c(xa7Var, z, 0, null);
    }

    public static CharSequence c(xa7 xa7Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        tub O0;
        tub O02;
        qzc qzcVar;
        TLRPC.TL_forumTopic g;
        TLRPC.TL_forumTopic g2;
        int i2;
        if (xa7Var == null || (message = xa7Var.k) == null) {
            return "";
        }
        if (xa7.n4(message)) {
            p99 c = q99.f(xa7Var.K1).c(xa7.N1(xa7Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (xa7Var.D4()) {
            return xa7Var.b1 ? ki6.M0(2131744711, null) : xa7Var.U0 ? ki6.M0(2131744712, null) : ki6.M0(2131744713, null);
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
            so2 so2Var = new so2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                so2Var.L = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(so2Var, 0, spannableStringBuilder.length(), 0);
        }
        TLRPC.Message message2 = xa7Var.k;
        if (message2.saved_peer_id != null) {
            if (xa7Var.X1() >= 0) {
                qzcVar = gj7.w1(b6f.w0).b2(Long.valueOf(xa7Var.X1()));
                O0 = null;
            } else if (xa7Var.X1() < 0) {
                O0 = gj7.w1(b6f.w0).O0(Long.valueOf(-xa7Var.X1()));
                qzcVar = null;
                O02 = null;
            } else {
                qzcVar = null;
                O0 = null;
            }
            O02 = O0;
        } else {
            qzc b2 = message2.from_id.user_id != 0 ? gj7.w1(b6f.w0).b2(Long.valueOf(xa7Var.k.from_id.user_id)) : null;
            O0 = xa7Var.k.from_id.chat_id != 0 ? gj7.w1(b6f.w0).O0(Long.valueOf(xa7Var.k.peer_id.chat_id)) : null;
            if (O0 == null) {
                O0 = xa7Var.k.from_id.channel_id != 0 ? gj7.w1(b6f.w0).O0(Long.valueOf(xa7Var.k.peer_id.channel_id)) : null;
            }
            O02 = xa7Var.k.peer_id.channel_id != 0 ? gj7.w1(b6f.w0).O0(Long.valueOf(xa7Var.k.peer_id.channel_id)) : null;
            if (O02 == null) {
                O02 = xa7Var.k.peer_id.chat_id != 0 ? gj7.w1(b6f.w0).O0(Long.valueOf(xa7Var.k.peer_id.chat_id)) : null;
            }
            if (!pe2.V(O02) && !z) {
                O02 = null;
            }
            qzcVar = b2;
        }
        if (qzcVar != null) {
            if (O02 != null) {
                CharSequence charSequence2 = O02.title;
                if (pe2.c0(O02) && (g2 = gj7.w1(b6f.w0).m4.g(O02.id, xa7.j2(xa7Var.K1, xa7Var.k, true, false))) != null) {
                    charSequence2 = kt4.j(g2, null, null);
                }
                CharSequence m = nz3.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(nz3.m(n6f.k(qzcVar, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = nz3.m(n6f.r(qzcVar), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (O0 != null) {
            CharSequence charSequence3 = O0.title;
            if (pe2.c0(O0) && (g = gj7.w1(b6f.w0).m4.g(O0.id, xa7.j2(xa7Var.K1, xa7Var.k, true, false))) != null) {
                charSequence3 = kt4.j(g, null, null);
            }
            charSequence = nz3.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        float f = this.a.e;
        ml4 ml4Var = this.q0;
        ml4Var.setTranslationY((1.0f - f) * (-nm.M(24.0f)));
        ml4Var.setAlpha(f);
        ml4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.Y6));
        hashSet.add(Integer.valueOf(aje.Z6));
        hashSet.add(Integer.valueOf(aje.e7));
        hashSet.add(Integer.valueOf(aje.N8));
        hashSet.add(Integer.valueOf(aje.W8));
        hashSet.add(Integer.valueOf(aje.X8));
        hashSet.add(Integer.valueOf(aje.w9));
        hashSet.add(Integer.valueOf(aje.v9));
        hashSet.add(Integer.valueOf(aje.t9));
        hashSet.add(Integer.valueOf(aje.u9));
        hashSet.add(Integer.valueOf(aje.s9));
        hashSet.add(Integer.valueOf(aje.r9));
        hashSet.add(Integer.valueOf(aje.q9));
        hashSet.add(Integer.valueOf(aje.p9));
        hashSet.add(Integer.valueOf(aje.o9));
        hashSet.add(Integer.valueOf(aje.n9));
        hashSet.add(Integer.valueOf(aje.m9));
        hashSet.add(Integer.valueOf(aje.k9));
        hashSet.add(Integer.valueOf(aje.j9));
        hashSet.add(Integer.valueOf(aje.d9));
        hashSet.add(Integer.valueOf(aje.g9));
        hashSet.add(Integer.valueOf(aje.a9));
        hashSet.add(Integer.valueOf(aje.c9));
        hashSet.add(Integer.valueOf(aje.T8));
        hashSet.add(Integer.valueOf(aje.R8));
        hashSet.add(Integer.valueOf(aje.V8));
        hashSet.add(Integer.valueOf(aje.U8));
        hashSet.add(Integer.valueOf(aje.Q8));
        hashSet.add(Integer.valueOf(aje.P8));
        hashSet.add(Integer.valueOf(aje.O8));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.si));
        hashSet.add(Integer.valueOf(aje.ti));
        hashSet.add(Integer.valueOf(aje.E6));
        hashSet.add(Integer.valueOf(aje.D6));
        hashSet.add(Integer.valueOf(aje.t6));
        hashSet.add(Integer.valueOf(aje.kj));
        hashSet.add(Integer.valueOf(aje.ri));
        hashSet.add(Integer.valueOf(aje.u6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (pe2.S(b6f.w0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        jf9 jf9Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            xa7 xa7Var = (xa7) arrayList2.get(i2);
            TLRPC.Message message = xa7Var.k;
            String str = xa7Var.Y;
            long E0 = xa7.E0(message);
            if (E0 < 0) {
                i = (int) (-E0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (xa7Var.j1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(xa7Var.j1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(xa7Var);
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
        if (!z || (jf9Var = this.d) == null) {
            return;
        }
        jf9Var.f();
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.r4) {
            ov ovVar = this.b;
            int childCount = ovVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (ovVar.getChildAt(i3) instanceof xi3) {
                    ((xi3) ovVar.getChildAt(i3)).j0(0, true);
                }
                ovVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, xa7 xa7Var, int i2) {
        String str;
        if (xa7Var != null) {
            if (this.s0.q()) {
                this.s0.i(xa7Var, view, i2);
                return;
            }
            if (view instanceof xi3) {
                this.s0.m(xa7Var);
                return;
            }
            byte b = this.H.d;
            hl4 hl4Var = this.k0;
            ArrayList arrayList = this.f;
            e eVar = this.P;
            if (b == 0) {
                PhotoViewer.s0().U1(null, eVar, null);
                PhotoViewer.s0().o1(arrayList, i, 0L, 0L, 0L, hl4Var);
                this.V = PhotoViewer.s0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof dna) {
                    ((dna) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof hna) {
                    hna hnaVar = (hna) view;
                    TLRPC.Document I0 = xa7Var.I0();
                    if (!hnaVar.K) {
                        if (hnaVar.J) {
                            og4.I(j5.a(b6f.w0).a).g(I0);
                            hnaVar.f(true);
                            return;
                        } else {
                            xa7 message = hnaVar.getMessage();
                            message.P = true;
                            og4.I(j5.a(b6f.w0).a).a0(I0, message, 0, 0);
                            hnaVar.f(true);
                            return;
                        }
                    }
                    if (!xa7Var.x()) {
                        nm.u2(xa7Var, this.O, eVar);
                        return;
                    }
                    PhotoViewer.s0().U1(null, eVar, null);
                    int indexOf = arrayList.indexOf(xa7Var);
                    if (indexOf >= 0) {
                        PhotoViewer.s0().U1(null, eVar, null);
                        PhotoViewer.s0().o1(arrayList, indexOf, 0L, 0L, 0L, hl4Var);
                        this.V = PhotoViewer.s0().c;
                        return;
                    } else {
                        ArrayList t = ss6.t(xa7Var);
                        PhotoViewer.s0().U1(null, eVar, null);
                        PhotoViewer.s0().o1(t, 0, 0L, 0L, 0L, hl4Var);
                        this.V = PhotoViewer.s0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = xa7Var.k.media;
                    j2d j2dVar = messageMedia != null ? messageMedia.webpage : null;
                    if (j2dVar == null || (j2dVar instanceof l2d)) {
                        str = null;
                    } else {
                        if (j2dVar.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(xa7Var) == null) {
                                eVar.createArticleViewer(false).L(xa7Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = j2dVar.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            gz3.E0(this.P, xa7Var, this.k0, j2dVar.site_name, j2dVar.description, j2dVar.url, j2dVar.embed_url, j2dVar.embed_width, j2dVar.embed_height, -1, false);
                            return;
                        }
                        str = j2dVar.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((kna) view).I;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    tg4.g(e, true);
                }
            }
        }
    }

    public final void f(xa7 xa7Var, View view, int i) {
        if (!this.s0.q()) {
            this.s0.g();
        }
        if (this.s0.q()) {
            this.s0.i(xa7Var, view, i);
        }
    }

    public final void g(String str) {
        if (nm.I3(str)) {
            qk.n0(this.P, str, true, true);
        } else {
            e21.u(this.O, str);
        }
    }

    public ArrayList<eke> getThemeDescriptions() {
        ArrayList<eke> arrayList = new ArrayList<>();
        arrayList.add(new eke(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b5));
        arrayList.add(new eke(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.U6));
        int i = aje.c7;
        ov ovVar = this.b;
        arrayList.add(new eke(ovVar, TLObject.FLAG_13, new Class[]{hna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i));
        int i2 = aje.e7;
        arrayList.add(new eke(ovVar, TLObject.FLAG_14, new Class[]{hna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(ovVar, 8, new Class[]{hna.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (dke) null, aje.ij));
        arrayList.add(new eke(ovVar, 0, new Class[]{ph6.class}, new String[]{"progressBar"}, (Drawable[]) null, (dke) null, aje.b6));
        arrayList.add(new eke(ovVar, TLObject.FLAG_13, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(ovVar, TLObject.FLAG_14, new Class[]{dna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(ovVar, TLObject.FLAG_13, new Class[]{kna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(ovVar, TLObject.FLAG_14, new Class[]{kna.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i2));
        zab zabVar = this.c;
        arrayList.add(new eke(zabVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A6));
        arrayList.add(new eke(zabVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.s6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [el4, java.lang.Runnable] */
    public final void h(final long j, final long j2, final long j3, final long j4, final km4 km4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (km4Var == null ? (byte) -1 : km4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.H = km4Var;
        this.I = j;
        this.J = j2;
        this.L = j3;
        this.K = j4;
        this.M = str2;
        this.N = z;
        el4 el4Var = this.e;
        if (el4Var != null) {
            nm.r(el4Var);
        }
        qu3 qu3Var = this.j0;
        nm.r(qu3Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.h0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.g0;
        zab zabVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (km4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.Q = true;
            zabVar.setVisibility(0);
            jf9 jf9Var = this.d;
            if (jf9Var != null) {
                jf9Var.f();
            }
            this.T++;
            ov ovVar = this.b;
            if (ovVar.getPinnedHeader() != null) {
                arrayList = arrayList4;
                ovVar.getPinnedHeader().setAlpha(0.0f);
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
        jf9 jf9Var2 = this.d;
        if (jf9Var2 != null) {
            jf9Var2.f();
        }
        if (!z5) {
            qu3Var.run();
            zabVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            ll4 ll4Var = this.l0;
            if (ll4Var != null) {
                ((hk3) ll4Var).h(false, null, null, false);
            }
        }
        final int i = this.T + 1;
        this.T = i;
        final int i2 = b6f.w0;
        ?? r0 = new Runnable() { // from class: el4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                long j5;
                final km4 km4Var2;
                long j6;
                int i3;
                int i4;
                int i5;
                q2e q2eVar;
                final ul4 ul4Var = ul4.this;
                ArrayList arrayList5 = ul4Var.f;
                long j7 = j;
                long j8 = j2;
                final String str5 = str2;
                km4 km4Var3 = km4Var;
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
                        km4Var2 = km4Var3;
                        j6 = j9;
                        i3 = i6;
                        i4 = z7 ? 1 : 0;
                        i5 = 20;
                    } else {
                        ArrayList arrayList7 = new ArrayList();
                        j6 = j9;
                        km4Var2 = km4Var3;
                        i3 = i6;
                        i5 = 20;
                        xl7.b0(i6).Q0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    q2e q2eVar2 = new q2e();
                    q2eVar2.limit = i5;
                    q2eVar2.q = str5;
                    q2eVar2.filter = km4Var2 == null ? new bgc((byte) 2) : km4Var2.e;
                    q2eVar2.community = gj7.w1(i3).j1(j8);
                    if (j6 > 0) {
                        q2eVar2.min_date = (int) (j6 / 1000);
                    }
                    if (j10 > 0) {
                        q2eVar2.max_date = (int) (j10 / 1000);
                    }
                    if (z6 && str5.equals(ul4Var.x) && !arrayList5.isEmpty()) {
                        xa7 xa7Var = (xa7) h50.g(1, arrayList5);
                        q2eVar2.offset_id = xa7Var.j1();
                        q2eVar2.offset_rate = ul4Var.w;
                        q2eVar2.offset_peer = gj7.w1(i3).n1(xa7.G1(xa7Var.k.peer_id));
                    } else {
                        q2eVar2.offset_rate = 0;
                        q2eVar2.offset_id = 0;
                        q2eVar2.offset_peer = new x5c();
                    }
                    q2eVar2.flags |= 1;
                    q2eVar2.folder_id = i4;
                    q2eVar = q2eVar2;
                } else {
                    n2e n2eVar = new n2e();
                    n2eVar.q = str5;
                    n2eVar.limit = 20;
                    n2eVar.filter = km4Var3 == null ? new bgc((byte) 2) : km4Var3.e;
                    n2eVar.peer = gj7.w1(j5.a(i6).a).n1(j7);
                    j5 = j7;
                    if (j9 > 0) {
                        n2eVar.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        n2eVar.max_date = (int) (j10 / 1000);
                    }
                    if (z6 && str5.equals(ul4Var.x) && !arrayList5.isEmpty()) {
                        n2eVar.offset_id = ((xa7) h50.g(1, arrayList5)).j1();
                    } else {
                        n2eVar.offset_id = 0;
                    }
                    km4Var2 = km4Var3;
                    j6 = j9;
                    i3 = i6;
                    q2eVar = n2eVar;
                }
                final ArrayList arrayList8 = arrayList6;
                ul4Var.x = str5;
                ul4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                mm4.K1(ul4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i7 = i;
                final long j11 = j5;
                final long j12 = j6;
                final int i8 = i3;
                connectionsManager.sendRequestTyped(q2eVar, new w7f() { // from class: fl4
                    @Override // w7f
                    public final void a(Object obj, Object obj2) {
                        final pcd pcdVar = (pcd) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i9 = i8;
                        final String str6 = str5;
                        if (tL_error == null) {
                            int size = pcdVar.messages.size();
                            for (int i10 = 0; i10 < size; i10++) {
                                xa7 xa7Var2 = new xa7(i9, pcdVar.messages.get(i10), false, true);
                                xa7Var2.Z5(str6, true);
                                arrayList10.add(xa7Var2);
                            }
                        }
                        final ul4 ul4Var2 = ul4.this;
                        final int i11 = i7;
                        final boolean z8 = z6;
                        final km4 km4Var4 = km4Var2;
                        final long j13 = j11;
                        final long j14 = j12;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        nm.h3(new Runnable() { // from class: gl4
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
                                ll4 ll4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                ul4 ul4Var3 = ul4.this;
                                ol4 ol4Var = ul4Var3.a0;
                                sl4 sl4Var = ul4Var3.b0;
                                ArrayList arrayList15 = ul4Var3.n;
                                SparseArray sparseArray2 = ul4Var3.h;
                                ArrayList arrayList16 = ul4Var3.h0;
                                HashMap hashMap = ul4Var3.r;
                                ArrayList arrayList17 = ul4Var3.g0;
                                ArrayList arrayList18 = ul4Var3.f;
                                ov ovVar2 = ul4Var3.b;
                                zab zabVar2 = ul4Var3.c;
                                if (i11 != ul4Var3.T) {
                                    return;
                                }
                                ul4Var3.Q = false;
                                if (tL_error != null) {
                                    vxa vxaVar = zabVar2.d;
                                    kd6 kd6Var = zabVar2.e;
                                    vxaVar.setText(ki6.M0(2131745362, null));
                                    kd6Var.setVisibility(0);
                                    kd6Var.setText(ki6.M0(2131745369, null));
                                    zabVar2.e(false, true);
                                    return;
                                }
                                zabVar2.e(false, true);
                                vxa vxaVar2 = zabVar2.d;
                                kd6 kd6Var2 = zabVar2.e;
                                pcd pcdVar2 = pcdVar;
                                ul4Var3.w = pcdVar2.next_rate;
                                int i13 = i9;
                                xl7.b0(i13).r1(pcdVar2.users, pcdVar2.chats, true, true);
                                gj7.w1(i13).q4(pcdVar2.users, false);
                                gj7.w1(i13).j4(pcdVar2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                ul4Var3.S = pcdVar2.count;
                                String str8 = str6;
                                ul4Var3.U = str8;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    boolean z10 = z9;
                                    xa7 xa7Var3 = (xa7) arrayList19.get(i14);
                                    ArrayList arrayList20 = arrayList19;
                                    String str9 = xa7Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str9);
                                    int i15 = i14;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str9, arrayList13);
                                        arrayList15.add(str9);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(xa7Var3);
                                    arrayList18.add(xa7Var3);
                                    sparseArray2.put(xa7Var3.j1(), xa7Var3);
                                    if (PhotoViewer.s0().W0()) {
                                        PhotoViewer s0 = PhotoViewer.s0();
                                        int i16 = ul4Var3.V;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = s0.a7;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = s0.b7;
                                        if (i16 == s0.c) {
                                            if (sparseArrayArr[0].indexOfKey(xa7Var3.j1()) < 0) {
                                                if (s0.S5) {
                                                    arrayList22.add(xa7Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, xa7Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(xa7Var3.j1(), xa7Var3);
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
                                if (arrayList18.size() > ul4Var3.S) {
                                    ul4Var3.S = arrayList18.size();
                                }
                                ul4Var3.R = arrayList18.size() >= ul4Var3.S;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                km4 km4Var5 = km4Var4;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str7 = str8;
                                } else if (km4Var5 != null) {
                                    if (TextUtils.isEmpty(ul4Var3.U)) {
                                        str7 = str8;
                                        if (j13 == 0 && j14 == 0) {
                                            vxaVar2.setText(ki6.M0(2131745363, null));
                                            byte b2 = km4Var5.d;
                                            String M0 = b2 == 1 ? ki6.M0(2131745368, null) : b2 == 0 ? ki6.M0(2131745366, null) : b2 == 2 ? ki6.M0(2131745367, null) : b2 == 3 ? ki6.M0(2131745365, null) : ki6.M0(2131745364, null);
                                            kd6Var2.setVisibility(0);
                                            kd6Var2.setText(M0);
                                        }
                                    } else {
                                        str7 = str8;
                                    }
                                    vxaVar2.setText(ki6.M0(2131745362, null));
                                    kd6Var2.setVisibility(0);
                                    kd6Var2.setText(ki6.M0(2131745369, null));
                                } else {
                                    str7 = str8;
                                    vxaVar2.setText(ki6.M0(2131745362, null));
                                    kd6Var2.setVisibility(8);
                                }
                                if (km4Var5 != null) {
                                    byte b3 = km4Var5.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            ul4Var3.d = ul4Var3.c0;
                                        } else if (b3 == 2) {
                                            ul4Var3.d = ul4Var3.d0;
                                        } else if (b3 == 3) {
                                            ul4Var3.d = ul4Var3.e0;
                                        } else if (b3 == 5) {
                                            ul4Var3.d = ul4Var3.f0;
                                        }
                                    } else if (TextUtils.isEmpty(ul4Var3.U)) {
                                        ul4Var3.d = sl4Var;
                                    } else {
                                        ul4Var3.d = ol4Var;
                                    }
                                } else {
                                    ul4Var3.d = ol4Var;
                                }
                                of9 adapter = ovVar2.getAdapter();
                                jf9 jf9Var3 = ul4Var3.d;
                                if (adapter != jf9Var3) {
                                    ovVar2.setAdapter(jf9Var3);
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
                                    if (str7 != null && str7.length() >= 3 && (ki6.M0(2131745463, null).toLowerCase().startsWith(str7) || "saved messages".startsWith(str7))) {
                                        for (int i17 = 0; i17 < arrayList17.size(); i17++) {
                                            if (!(arrayList17.get(i17) instanceof qzc) || b6f.h(b6f.w0).f().id != ((qzc) arrayList17.get(i17)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, b6f.h(b6f.w0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        ul4Var3.i0 = r12;
                                        if (str7 != null || str7.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (ki6.M0(2131754103, null).toLowerCase().startsWith(str7) || "archive".startsWith(str7)) {
                                                ul4Var3.i0 = true;
                                            }
                                        }
                                        ll4Var2 = ul4Var3.l0;
                                        i12 = r12;
                                        if (ll4Var2 != null) {
                                            ((hk3) ll4Var2).h(TextUtils.isEmpty(ul4Var3.U), arrayList17, arrayList16, ul4Var3.i0);
                                            i12 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    ul4Var3.i0 = r12;
                                    if (str7 != null) {
                                    }
                                    view = null;
                                    ll4Var2 = ul4Var3.l0;
                                    i12 = r12;
                                    if (ll4Var2 != null) {
                                    }
                                }
                                int i18 = -1;
                                View view2 = view;
                                for (int i19 = i12; i19 < size2; i19++) {
                                    View childAt = ovVar2.getChildAt(i19);
                                    if (childAt instanceof kp4) {
                                        i18 = RecyclerView.U(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    ovVar2.removeView(view2);
                                }
                                if ((ul4Var3.o0.getVisibility() == 0 && ovVar2.getChildCount() == 0) || (ovVar2.getAdapter() != sl4Var && view2 != null)) {
                                    ul4Var3.getViewTreeObserver().addOnPreDrawListener(new y42(ul4Var3, (kp4) view2, i18, b));
                                }
                                ul4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        nm.i3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        il4 il4Var = this.o0;
        if (km4Var == null) {
            il4Var.setViewType(1);
            return;
        }
        byte b = km4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.M)) {
                il4Var.setViewType(2);
                return;
            } else {
                il4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            il4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            il4Var.setViewType(4);
        } else if (b == 2) {
            il4Var.setViewType(5);
        }
    }

    public final void i(ll4 ll4Var, boolean z) {
        this.l0 = ll4Var;
        if (!z || ll4Var == null) {
            return;
        }
        ArrayList arrayList = this.g0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((hk3) ll4Var).h(false, arrayList, this.h0, this.i0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.v0 = z;
        setPadding(0, i, 0, i2);
        ov ovVar = this.b;
        if (z) {
            ovVar.y1(0, i, 0, i2);
        } else {
            ovVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ovVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.v0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = b6f.w0;
        this.u0 = i;
        yv7.f(i).b(this, yv7.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.u0).n(this, yv7.r4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        jf9 jf9Var;
        byte b = this.s;
        byte b2 = 3;
        if (nm.S1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (jf9Var = this.d) == this.b0) {
            this.v0 = true;
            jf9Var.f();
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

    public void setBlurredBackgroundDrawableFactory(kn0 kn0Var) {
        nn0 nn0Var = new nn0(null);
        nn0Var.e = new jz((byte) 20);
        nn0Var.f(385875968, 402653183);
        nn0Var.e(385875968, 402653183);
        nn0Var.d(0, 0);
        nn0Var.f = 1.0f;
        nn0Var.h = 1.0f;
        ml4 ml4Var = this.q0;
        in0 c = kn0Var.c(ml4Var, nn0Var, false);
        ml4Var.b = c;
        c.s(nm.M(11.5f));
        ml4Var.b.r(nm.M(5.0f));
    }

    public void setChatPreviewDelegate(l5a l5aVar) {
        this.m0 = l5aVar;
    }

    public void setUiCallback(tl4 tl4Var) {
        this.s0 = tl4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.t0 = z;
    }

    @Override // tie
    public final void updateColors() {
        try {
            ml4 ml4Var = this.q0;
            if (ml4Var != null) {
                ml4Var.updateColors();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }
}
