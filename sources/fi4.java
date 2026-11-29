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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fi4 extends FrameLayout implements tqb, kp7, v94 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public vi4 E;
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
    public final wh4 T;
    public final xh4 U;
    public final di4 V;
    public final zh4 W;
    public final fn0 a;
    public final bi4 a0;
    public final fv b;
    public final zh4 b0;
    public final v5b c;
    public final zh4 c0;
    public t99 d;
    public final ArrayList d0;
    public nh4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final e14 g0;
    public final SparseArray h;
    public final qh4 h0;
    public uh4 i0;
    public d0a j0;
    public final v66 k0;
    public final rh4 l0;
    public final qo m0;
    public final ArrayList n;
    public final vh4 n0;
    public final zw3 o0;
    public ei4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public fi4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new fn0(0, this, r53.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new wh4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new e14(this, (byte) 3);
        this.h0 = new qh4(this);
        this.m0 = new qo((int[]) null);
        this.o0 = new zw3((Object) this, (byte) 26);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        asb.h(brb.d6, null, this);
        fv fvVar = new fv((byte) 19, (Context) parentActivity, (Object) this);
        this.b = fvVar;
        fvVar.setOnItemClickListener(new mh4(this, (byte) 0));
        fvVar.setOnItemLongClickListener(new a54((Object) this, (byte) 1));
        v66 v66Var = new v66();
        this.k0 = v66Var;
        fvVar.setLayoutManager(v66Var);
        rh4 rh4Var = new rh4((byte) 0, parentActivity, this);
        this.l0 = rh4Var;
        addView(rh4Var);
        addView(fvVar);
        fvVar.setSectionsType(2);
        fvVar.setSkipDrawSection(true);
        fvVar.setOnScrollListener(new sh4(this));
        vh4 vh4Var = new vh4(parentActivity);
        this.n0 = vh4Var;
        String u = nd6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(vh4Var.c, u)) {
            vh4Var.c = u;
            vh4Var.a.t(u, true, true);
        }
        addView(vh4Var, dve.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new xh4(this);
        this.V = new di4(this, getContext());
        this.W = new zh4(this, getContext(), 1);
        this.a0 = new bi4(this, getContext());
        this.b0 = new zh4(this, getContext(), 4);
        this.c0 = new zh4(this, getContext(), 2);
        v5b v5bVar = new v5b(parentActivity, rh4Var, 1, null);
        this.c = v5bVar;
        addView(v5bVar);
        fvVar.setEmptyView(v5bVar);
        v5bVar.setVisibility(8);
        a();
    }

    public static CharSequence b(s67 s67Var, boolean z) {
        return c(s67Var, z, 0, null);
    }

    public static CharSequence c(s67 s67Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.Chat N0;
        TLRPC.Chat N02;
        TLRPC.User user;
        TLRPC.TL_forumTopic f;
        TLRPC.TL_forumTopic f2;
        int i2;
        if (s67Var == null || (message = s67Var.k) == null) {
            return "";
        }
        if (s67.a4(message)) {
            p39 c = q39.f(s67Var.K1).c(s67.I1(s67Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (s67Var.q4()) {
            return s67Var.b1 ? nd6.M0(2131744883, null) : s67Var.U0 ? nd6.M0(2131744884, null) : nd6.M0(2131744885, null);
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
            do2 do2Var = new do2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                do2Var.I = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(do2Var, 0, spannableStringBuilder.length(), 0);
        }
        TLRPC.Message message2 = s67Var.k;
        if (message2.saved_peer_id != null) {
            if (s67Var.P1() >= 0) {
                user = ye7.t1(aec.t0).Y1(Long.valueOf(s67Var.P1()));
                N0 = null;
            } else if (s67Var.P1() < 0) {
                N0 = ye7.t1(aec.t0).N0(Long.valueOf(-s67Var.P1()));
                user = null;
                N02 = null;
            } else {
                user = null;
                N0 = null;
            }
            N02 = N0;
        } else {
            TLRPC.User Y1 = message2.from_id.user_id != 0 ? ye7.t1(aec.t0).Y1(Long.valueOf(s67Var.k.from_id.user_id)) : null;
            N0 = s67Var.k.from_id.chat_id != 0 ? ye7.t1(aec.t0).N0(Long.valueOf(s67Var.k.peer_id.chat_id)) : null;
            if (N0 == null) {
                N0 = s67Var.k.from_id.channel_id != 0 ? ye7.t1(aec.t0).N0(Long.valueOf(s67Var.k.peer_id.channel_id)) : null;
            }
            N02 = s67Var.k.peer_id.channel_id != 0 ? ye7.t1(aec.t0).N0(Long.valueOf(s67Var.k.peer_id.channel_id)) : null;
            if (N02 == null) {
                N02 = s67Var.k.peer_id.chat_id != 0 ? ye7.t1(aec.t0).N0(Long.valueOf(s67Var.k.peer_id.chat_id)) : null;
            }
            if (!de2.V(N02) && !z) {
                N02 = null;
            }
            user = Y1;
        }
        if (user != null) {
            if (N02 != null) {
                CharSequence charSequence2 = N02.title;
                if (de2.c0(N02) && (f2 = ye7.t1(aec.t0).h4.f(N02.id, s67.b2(s67Var.K1, s67Var.k, true, false))) != null) {
                    charSequence2 = up4.k(f2, null, null);
                }
                CharSequence m = uw3.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(uw3.m(nec.k(user, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = uw3.m(nec.r(user), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (N0 != null) {
            CharSequence charSequence3 = N0.title;
            if (de2.c0(N0) && (f = ye7.t1(aec.t0).h4.f(N0.id, s67.b2(s67Var.K1, s67Var.k, true, false))) != null) {
                charSequence3 = up4.k(f, null, null);
            }
            charSequence = uw3.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        float f = this.a.e;
        vh4 vh4Var = this.n0;
        vh4Var.setTranslationY((1.0f - f) * (-hm.L(24.0f)));
        vh4Var.setAlpha(f);
        vh4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.e7));
        hashSet.add(Integer.valueOf(brb.f7));
        hashSet.add(Integer.valueOf(brb.k7));
        hashSet.add(Integer.valueOf(brb.T8));
        hashSet.add(Integer.valueOf(brb.c9));
        hashSet.add(Integer.valueOf(brb.d9));
        hashSet.add(Integer.valueOf(brb.C9));
        hashSet.add(Integer.valueOf(brb.B9));
        hashSet.add(Integer.valueOf(brb.z9));
        hashSet.add(Integer.valueOf(brb.A9));
        hashSet.add(Integer.valueOf(brb.y9));
        hashSet.add(Integer.valueOf(brb.x9));
        hashSet.add(Integer.valueOf(brb.w9));
        hashSet.add(Integer.valueOf(brb.v9));
        hashSet.add(Integer.valueOf(brb.u9));
        hashSet.add(Integer.valueOf(brb.t9));
        hashSet.add(Integer.valueOf(brb.s9));
        hashSet.add(Integer.valueOf(brb.q9));
        hashSet.add(Integer.valueOf(brb.p9));
        hashSet.add(Integer.valueOf(brb.j9));
        hashSet.add(Integer.valueOf(brb.m9));
        hashSet.add(Integer.valueOf(brb.g9));
        hashSet.add(Integer.valueOf(brb.i9));
        hashSet.add(Integer.valueOf(brb.Z8));
        hashSet.add(Integer.valueOf(brb.X8));
        hashSet.add(Integer.valueOf(brb.b9));
        hashSet.add(Integer.valueOf(brb.a9));
        hashSet.add(Integer.valueOf(brb.W8));
        hashSet.add(Integer.valueOf(brb.V8));
        hashSet.add(Integer.valueOf(brb.U8));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.Ai));
        hashSet.add(Integer.valueOf(brb.Bi));
        hashSet.add(Integer.valueOf(brb.K6));
        hashSet.add(Integer.valueOf(brb.J6));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.sj));
        hashSet.add(Integer.valueOf(brb.zi));
        hashSet.add(Integer.valueOf(brb.A6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (de2.S(aec.t0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        t99 t99Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            s67 s67Var = (s67) arrayList2.get(i2);
            TLRPC.Message message = s67Var.k;
            String str = s67Var.Y;
            long B0 = s67.B0(message);
            if (B0 < 0) {
                i = (int) (-B0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (s67Var.e1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(s67Var.e1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(s67Var);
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
        if (!z || (t99Var = this.d) == null) {
            return;
        }
        t99Var.f();
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.l4) {
            fv fvVar = this.b;
            int childCount = fvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (fvVar.getChildAt(i3) instanceof xg3) {
                    ((xg3) fvVar.getChildAt(i3)).k0(0, true);
                }
                fvVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, s67 s67Var, int i2) {
        String str;
        if (s67Var != null) {
            if (this.p0.u()) {
                this.p0.h(s67Var, view, i2);
                return;
            }
            if (view instanceof xg3) {
                this.p0.r(s67Var);
                return;
            }
            byte b = this.E.d;
            qh4 qh4Var = this.h0;
            ArrayList arrayList = this.f;
            e eVar = this.M;
            if (b == 0) {
                PhotoViewer.r0().T1(null, eVar, null);
                PhotoViewer.r0().n1(arrayList, i, 0L, 0L, 0L, qh4Var);
                this.S = PhotoViewer.r0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof pha) {
                    ((pha) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof tha) {
                    tha thaVar = (tha) view;
                    TLRPC.Document F0 = s67Var.F0();
                    if (!thaVar.H) {
                        if (thaVar.G) {
                            ad4.G(k5.a(aec.t0).a).f(F0);
                            thaVar.f(true);
                            return;
                        } else {
                            s67 message = thaVar.getMessage();
                            message.P = true;
                            ad4.G(k5.a(aec.t0).a).X(F0, message, 0, 0);
                            thaVar.f(true);
                            return;
                        }
                    }
                    if (!s67Var.x()) {
                        hm.q2(s67Var, this.L, eVar);
                        return;
                    }
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = arrayList.indexOf(s67Var);
                    if (indexOf >= 0) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(arrayList, indexOf, 0L, 0L, 0L, qh4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    } else {
                        ArrayList t = te4.t(s67Var);
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(t, 0, 0L, 0L, 0L, qh4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = s67Var.k.media;
                    TLRPC.WebPage webPage = messageMedia != null ? messageMedia.webpage : null;
                    if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                        str = null;
                    } else {
                        if (webPage.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(s67Var) == null) {
                                eVar.createArticleViewer(false).L(s67Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = webPage.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            nw3.J0(this.M, s67Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                            return;
                        }
                        str = webPage.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((wha) view).F;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
        }
    }

    public final void f(s67 s67Var, View view, int i) {
        if (!this.p0.u()) {
            this.p0.e();
        }
        if (this.p0.u()) {
            this.p0.h(s67Var, view, i);
        }
    }

    public final void g(String str) {
        if (hm.D3(str)) {
            jk.n0(this.M, str, true, true);
        } else {
            m11.u(this.L, str);
        }
    }

    public ArrayList<csb> getThemeDescriptions() {
        ArrayList<csb> arrayList = new ArrayList<>();
        arrayList.add(new csb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.h5));
        arrayList.add(new csb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.a7));
        int i = brb.i7;
        fv fvVar = this.b;
        arrayList.add(new csb(fvVar, TLObject.FLAG_13, new Class[]{tha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i));
        int i2 = brb.k7;
        arrayList.add(new csb(fvVar, TLObject.FLAG_14, new Class[]{tha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(fvVar, 8, new Class[]{tha.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (bsb) null, brb.qj));
        arrayList.add(new csb(fvVar, 0, new Class[]{tc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bsb) null, brb.h6));
        arrayList.add(new csb(fvVar, TLObject.FLAG_13, new Class[]{pha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(fvVar, TLObject.FLAG_14, new Class[]{pha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(fvVar, TLObject.FLAG_13, new Class[]{wha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(fvVar, TLObject.FLAG_14, new Class[]{wha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i2));
        v5b v5bVar = this.c;
        arrayList.add(new csb(v5bVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.G6));
        arrayList.add(new csb(v5bVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.y6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Runnable, nh4] */
    public final void h(final long j, final long j2, final long j3, final long j4, final vi4 vi4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (vi4Var == null ? (byte) -1 : vi4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.E = vi4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        nh4 nh4Var = this.e;
        if (nh4Var != null) {
            hm.r(nh4Var);
        }
        e14 e14Var = this.g0;
        hm.r(e14Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.e0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.d0;
        v5b v5bVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (vi4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.N = true;
            v5bVar.setVisibility(0);
            t99 t99Var = this.d;
            if (t99Var != null) {
                t99Var.f();
            }
            this.Q++;
            fv fvVar = this.b;
            if (fvVar.getPinnedHeader() != null) {
                arrayList = arrayList4;
                fvVar.getPinnedHeader().setAlpha(0.0f);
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
        t99 t99Var2 = this.d;
        if (t99Var2 != null) {
            t99Var2.f();
        }
        if (!z5) {
            e14Var.run();
            v5bVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            uh4 uh4Var = this.i0;
            if (uh4Var != null) {
                ((gi3) uh4Var).g(false, null, null, false);
            }
        }
        final int i = this.Q + 1;
        this.Q = i;
        final int i2 = aec.t0;
        ?? r0 = new Runnable() { // from class: nh4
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
                final fi4 fi4Var = fi4.this;
                ArrayList arrayList5 = fi4Var.f;
                final long j7 = j;
                long j8 = j2;
                String str5 = str2;
                final vi4 vi4Var2 = vi4Var;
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
                        nh7.a0(i7).M0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i5;
                    tL_messages_searchGlobal2.q = str5;
                    tL_messages_searchGlobal2.filter = vi4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : vi4Var2.e;
                    tL_messages_searchGlobal2.community = ye7.t1(i3).i1(j8);
                    if (j6 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j6 / 1000);
                    }
                    if (j5 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z6 && str5.equals(fi4Var.x) && !arrayList5.isEmpty()) {
                        s67 s67Var = (s67) b10.g(i6, arrayList5);
                        tL_messages_searchGlobal2.offset_id = s67Var.e1();
                        tL_messages_searchGlobal2.offset_rate = fi4Var.w;
                        tL_messages_searchGlobal2.offset_peer = ye7.t1(i3).k1(s67.B1(s67Var.k.peer_id));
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
                    tL_messages_search.filter = vi4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : vi4Var2.e;
                    tL_messages_search.peer = ye7.t1(k5.a(i7).a).k1(j7);
                    if (j9 > 0) {
                        tL_messages_search.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        tL_messages_search.max_date = (int) (j10 / 1000);
                    }
                    if (z6) {
                        str5 = str5;
                        if (str5.equals(fi4Var.x) && !arrayList5.isEmpty()) {
                            tL_messages_search.offset_id = ((s67) b10.g(1, arrayList5)).e1();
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
                fi4Var.x = str5;
                fi4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                xi4.D1(fi4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i8 = i;
                final String str6 = str5;
                final int i9 = i3;
                final long j11 = j6;
                connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new kfc() { // from class: oh4
                    @Override // kfc
                    public final void a(Object obj, Object obj2) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i10 = i9;
                        final String str7 = str6;
                        if (tL_error == null) {
                            int size = messages_messages.messages.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                s67 s67Var2 = new s67(i10, messages_messages.messages.get(i11), false, true);
                                s67Var2.J5(str7, true);
                                arrayList10.add(s67Var2);
                            }
                        }
                        final fi4 fi4Var2 = fi4.this;
                        final int i12 = i8;
                        final boolean z8 = z6;
                        final vi4 vi4Var3 = vi4Var2;
                        final long j12 = j7;
                        final long j13 = j11;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        hm.c3(new Runnable() { // from class: ph4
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
                                uh4 uh4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                fi4 fi4Var3 = fi4.this;
                                xh4 xh4Var = fi4Var3.U;
                                di4 di4Var = fi4Var3.V;
                                ArrayList arrayList15 = fi4Var3.n;
                                SparseArray sparseArray2 = fi4Var3.h;
                                ArrayList arrayList16 = fi4Var3.e0;
                                HashMap hashMap = fi4Var3.r;
                                ArrayList arrayList17 = fi4Var3.d0;
                                ArrayList arrayList18 = fi4Var3.f;
                                fv fvVar2 = fi4Var3.b;
                                v5b v5bVar2 = fi4Var3.c;
                                if (i12 != fi4Var3.Q) {
                                    return;
                                }
                                fi4Var3.N = false;
                                if (tL_error != null) {
                                    osa osaVar = v5bVar2.d;
                                    n86 n86Var = v5bVar2.e;
                                    osaVar.setText(nd6.M0(2131745496, null));
                                    n86Var.setVisibility(0);
                                    n86Var.setText(nd6.M0(2131745503, null));
                                    v5bVar2.e(false, true);
                                    return;
                                }
                                v5bVar2.e(false, true);
                                osa osaVar2 = v5bVar2.d;
                                n86 n86Var2 = v5bVar2.e;
                                TLRPC.messages_Messages messages_messages2 = messages_messages;
                                fi4Var3.w = messages_messages2.next_rate;
                                int i14 = i10;
                                nh7.a0(i14).n1(messages_messages2.users, messages_messages2.chats, true, true);
                                ye7.t1(i14).k4(messages_messages2.users, false);
                                ye7.t1(i14).d4(messages_messages2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                fi4Var3.P = messages_messages2.count;
                                String str9 = str7;
                                fi4Var3.R = str9;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    boolean z10 = z9;
                                    s67 s67Var3 = (s67) arrayList19.get(i15);
                                    ArrayList arrayList20 = arrayList19;
                                    String str10 = s67Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str10);
                                    int i16 = i15;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str10, arrayList13);
                                        arrayList15.add(str10);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(s67Var3);
                                    arrayList18.add(s67Var3);
                                    sparseArray2.put(s67Var3.e1(), s67Var3);
                                    if (PhotoViewer.r0().V0()) {
                                        PhotoViewer r02 = PhotoViewer.r0();
                                        int i17 = fi4Var3.S;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = r02.X6;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = r02.Y6;
                                        if (i17 == r02.c) {
                                            if (sparseArrayArr[0].indexOfKey(s67Var3.e1()) < 0) {
                                                if (r02.P5) {
                                                    arrayList22.add(s67Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, s67Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(s67Var3.e1(), s67Var3);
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
                                if (arrayList18.size() > fi4Var3.P) {
                                    fi4Var3.P = arrayList18.size();
                                }
                                fi4Var3.O = arrayList18.size() >= fi4Var3.P;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                vi4 vi4Var4 = vi4Var3;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str8 = str9;
                                } else if (vi4Var4 != null) {
                                    if (TextUtils.isEmpty(fi4Var3.R)) {
                                        str8 = str9;
                                        if (j12 == 0 && j13 == 0) {
                                            osaVar2.setText(nd6.M0(2131745497, null));
                                            byte b2 = vi4Var4.d;
                                            String M0 = b2 == 1 ? nd6.M0(2131745502, null) : b2 == 0 ? nd6.M0(2131745500, null) : b2 == 2 ? nd6.M0(2131745501, null) : b2 == 3 ? nd6.M0(2131745499, null) : nd6.M0(2131745498, null);
                                            n86Var2.setVisibility(0);
                                            n86Var2.setText(M0);
                                        }
                                    } else {
                                        str8 = str9;
                                    }
                                    osaVar2.setText(nd6.M0(2131745496, null));
                                    n86Var2.setVisibility(0);
                                    n86Var2.setText(nd6.M0(2131745503, null));
                                } else {
                                    str8 = str9;
                                    osaVar2.setText(nd6.M0(2131745496, null));
                                    n86Var2.setVisibility(8);
                                }
                                if (vi4Var4 != null) {
                                    byte b3 = vi4Var4.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            fi4Var3.d = fi4Var3.W;
                                        } else if (b3 == 2) {
                                            fi4Var3.d = fi4Var3.a0;
                                        } else if (b3 == 3) {
                                            fi4Var3.d = fi4Var3.b0;
                                        } else if (b3 == 5) {
                                            fi4Var3.d = fi4Var3.c0;
                                        }
                                    } else if (TextUtils.isEmpty(fi4Var3.R)) {
                                        fi4Var3.d = di4Var;
                                    } else {
                                        fi4Var3.d = xh4Var;
                                    }
                                } else {
                                    fi4Var3.d = xh4Var;
                                }
                                aa9 adapter = fvVar2.getAdapter();
                                t99 t99Var3 = fi4Var3.d;
                                if (adapter != t99Var3) {
                                    fvVar2.setAdapter(t99Var3);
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
                                    if (str8 != null && str8.length() >= 3 && (nd6.M0(2131745597, null).toLowerCase().startsWith(str8) || "saved messages".startsWith(str8))) {
                                        for (int i18 = 0; i18 < arrayList17.size(); i18++) {
                                            if (!(arrayList17.get(i18) instanceof TLRPC.User) || aec.h(aec.t0).f().id != ((TLRPC.User) arrayList17.get(i18)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, aec.h(aec.t0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        fi4Var3.f0 = r12;
                                        if (str8 != null || str8.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (nd6.M0(2131754111, null).toLowerCase().startsWith(str8) || "archive".startsWith(str8)) {
                                                fi4Var3.f0 = true;
                                            }
                                        }
                                        uh4Var2 = fi4Var3.i0;
                                        i13 = r12;
                                        if (uh4Var2 != null) {
                                            ((gi3) uh4Var2).g(TextUtils.isEmpty(fi4Var3.R), arrayList17, arrayList16, fi4Var3.f0);
                                            i13 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    fi4Var3.f0 = r12;
                                    if (str8 != null) {
                                    }
                                    view = null;
                                    uh4Var2 = fi4Var3.i0;
                                    i13 = r12;
                                    if (uh4Var2 != null) {
                                    }
                                }
                                int i19 = -1;
                                View view2 = view;
                                for (int i20 = i13; i20 < size2; i20++) {
                                    View childAt = fvVar2.getChildAt(i20);
                                    if (childAt instanceof xl4) {
                                        i19 = RecyclerView.S(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    fvVar2.removeView(view2);
                                }
                                if ((fi4Var3.l0.getVisibility() == 0 && fvVar2.getChildCount() == 0) || (fvVar2.getAdapter() != di4Var && view2 != null)) {
                                    fi4Var3.getViewTreeObserver().addOnPreDrawListener(new s42(fi4Var3, (xl4) view2, i19, b));
                                }
                                fi4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        hm.d3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        rh4 rh4Var = this.l0;
        if (vi4Var == null) {
            rh4Var.setViewType(1);
            return;
        }
        byte b = vi4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.J)) {
                rh4Var.setViewType(2);
                return;
            } else {
                rh4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            rh4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            rh4Var.setViewType(4);
        } else if (b == 2) {
            rh4Var.setViewType(5);
        }
    }

    public final void i(uh4 uh4Var, boolean z) {
        this.i0 = uh4Var;
        if (!z || uh4Var == null) {
            return;
        }
        ArrayList arrayList = this.d0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((gi3) uh4Var).g(false, arrayList, this.e0, this.f0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        fv fvVar = this.b;
        if (z) {
            fvVar.s1(0, i, 0, i2);
        } else {
            fvVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fvVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.s0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = aec.t0;
        this.r0 = i;
        op7.f(i).b(this, op7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.r0).n(this, op7.l4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        t99 t99Var;
        byte b = this.s;
        byte b2 = 3;
        if (hm.O1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (t99Var = this.d) == this.V) {
            this.s0 = true;
            t99Var.f();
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

    public void setBlurredBackgroundDrawableFactory(lm0 lm0Var) {
        om0 om0Var = new om0(null);
        om0Var.e = new w00((byte) 17);
        om0Var.f(385875968, 402653183);
        om0Var.e(385875968, 402653183);
        om0Var.d(0, 0);
        om0Var.f = 1.0f;
        om0Var.h = 1.0f;
        vh4 vh4Var = this.n0;
        jm0 c = lm0Var.c(vh4Var, om0Var, false);
        vh4Var.b = c;
        c.s(hm.L(11.5f));
        vh4Var.b.r(hm.L(5.0f));
    }

    public void setChatPreviewDelegate(d0a d0aVar) {
        this.j0 = d0aVar;
    }

    public void setUiCallback(ei4 ei4Var) {
        this.p0 = ei4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override // tqb
    public final void updateColors() {
        try {
            vh4 vh4Var = this.n0;
            if (vh4Var != null) {
                vh4Var.updateColors();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
