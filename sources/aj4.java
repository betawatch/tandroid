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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class aj4 extends FrameLayout implements vsb, jr7, z94 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public qj4 E;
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
    public final si4 T;
    public final ti4 U;
    public final yi4 V;
    public final vi4 W;
    public final qm0 a;
    public final xi4 a0;
    public final eu b;
    public final vi4 b0;
    public final z7b c;
    public final vi4 c0;
    public sb9 d;
    public final ArrayList d0;
    public ii4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final mv3 g0;
    public final SparseArray h;
    public final li4 h0;
    public qi4 i0;
    public e2a j0;
    public final b86 k0;
    public final ni4 l0;
    public final on m0;
    public final ArrayList n;
    public final ri4 n0;
    public final px3 o0;
    public zi4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public aj4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new qm0(0, this, q53.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new si4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new mv3(this, (byte) 5);
        this.h0 = new li4(this);
        this.m0 = new on((int[]) null);
        this.o0 = new px3((Object) this, (byte) 24);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        aub.h(ctb.d6, null, this);
        eu euVar = new eu((byte) 19, (Context) parentActivity, (Object) this);
        this.b = euVar;
        euVar.setOnItemClickListener(new r1d(this, (byte) 1));
        euVar.setOnItemLongClickListener(new mi4((Object) this, (byte) 0));
        b86 b86Var = new b86();
        this.k0 = b86Var;
        euVar.setLayoutManager(b86Var);
        ni4 ni4Var = new ni4((byte) 0, parentActivity, this);
        this.l0 = ni4Var;
        addView(ni4Var);
        addView(euVar);
        euVar.setSectionsType(2);
        euVar.setSkipDrawSection(true);
        euVar.setOnScrollListener(new oi4(this));
        ri4 ri4Var = new ri4(parentActivity);
        this.n0 = ri4Var;
        String u = ve6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(ri4Var.c, u)) {
            ri4Var.c = u;
            ri4Var.a.t(u, true, true);
        }
        addView(ri4Var, uxe.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new ti4(this);
        this.V = new yi4(this, getContext());
        this.W = new vi4(this, getContext(), 1);
        this.a0 = new xi4(this, getContext());
        this.b0 = new vi4(this, getContext(), 4);
        this.c0 = new vi4(this, getContext(), 2);
        z7b z7bVar = new z7b(parentActivity, ni4Var, 1, null);
        this.c = z7bVar;
        addView(z7bVar);
        euVar.setEmptyView(z7bVar);
        z7bVar.setVisibility(8);
        a();
    }

    public static CharSequence b(a87 a87Var, boolean z) {
        return c(a87Var, z, 0, null);
    }

    public static CharSequence c(a87 a87Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        TLRPC.User user;
        TLRPC.TL_forumTopic f;
        TLRPC.TL_forumTopic f2;
        int i2;
        if (a87Var == null || (message = a87Var.k) == null) {
            return "";
        }
        if (a87.a4(message)) {
            q59 c = r59.f(a87Var.K1).c(a87.I1(a87Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (a87Var.q4()) {
            return a87Var.b1 ? ve6.M0(2131744907, null) : a87Var.U0 ? ve6.M0(2131744908, null) : ve6.M0(2131744909, null);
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
            zn2 zn2Var = new zn2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                zn2Var.I = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(zn2Var, 0, spannableStringBuilder.length(), 0);
        }
        TLRPC.Message message2 = a87Var.k;
        if (message2.saved_peer_id != null) {
            if (a87Var.P1() >= 0) {
                user = fg7.s1(bgc.t0).X1(Long.valueOf(a87Var.P1()));
                M0 = null;
            } else if (a87Var.P1() < 0) {
                M0 = fg7.s1(bgc.t0).M0(Long.valueOf(-a87Var.P1()));
                user = null;
                M02 = null;
            } else {
                user = null;
                M0 = null;
            }
            M02 = M0;
        } else {
            TLRPC.User X1 = message2.from_id.user_id != 0 ? fg7.s1(bgc.t0).X1(Long.valueOf(a87Var.k.from_id.user_id)) : null;
            M0 = a87Var.k.from_id.chat_id != 0 ? fg7.s1(bgc.t0).M0(Long.valueOf(a87Var.k.peer_id.chat_id)) : null;
            if (M0 == null) {
                M0 = a87Var.k.from_id.channel_id != 0 ? fg7.s1(bgc.t0).M0(Long.valueOf(a87Var.k.peer_id.channel_id)) : null;
            }
            M02 = a87Var.k.peer_id.channel_id != 0 ? fg7.s1(bgc.t0).M0(Long.valueOf(a87Var.k.peer_id.channel_id)) : null;
            if (M02 == null) {
                M02 = a87Var.k.peer_id.chat_id != 0 ? fg7.s1(bgc.t0).M0(Long.valueOf(a87Var.k.peer_id.chat_id)) : null;
            }
            if (!ae2.V(M02) && !z) {
                M02 = null;
            }
            user = X1;
        }
        if (user != null) {
            if (M02 != null) {
                CharSequence charSequence2 = M02.title;
                if (ae2.c0(M02) && (f2 = fg7.s1(bgc.t0).h4.f(M02.id, a87.b2(a87Var.K1, a87Var.k, true, false))) != null) {
                    charSequence2 = rq4.k(f2, null, null);
                }
                CharSequence m = zw3.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(zw3.m(ogc.k(user, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = zw3.m(ogc.r(user), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (M0 != null) {
            CharSequence charSequence3 = M0.title;
            if (ae2.c0(M0) && (f = fg7.s1(bgc.t0).h4.f(M0.id, a87.b2(a87Var.K1, a87Var.k, true, false))) != null) {
                charSequence3 = rq4.k(f, null, null);
            }
            charSequence = zw3.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    public final void a() {
        float f = this.a.e;
        ri4 ri4Var = this.n0;
        ri4Var.setTranslationY((1.0f - f) * (-gl.M(24.0f)));
        ri4Var.setAlpha(f);
        ri4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.e7));
        hashSet.add(Integer.valueOf(ctb.f7));
        hashSet.add(Integer.valueOf(ctb.k7));
        hashSet.add(Integer.valueOf(ctb.T8));
        hashSet.add(Integer.valueOf(ctb.c9));
        hashSet.add(Integer.valueOf(ctb.d9));
        hashSet.add(Integer.valueOf(ctb.C9));
        hashSet.add(Integer.valueOf(ctb.B9));
        hashSet.add(Integer.valueOf(ctb.z9));
        hashSet.add(Integer.valueOf(ctb.A9));
        hashSet.add(Integer.valueOf(ctb.y9));
        hashSet.add(Integer.valueOf(ctb.x9));
        hashSet.add(Integer.valueOf(ctb.w9));
        hashSet.add(Integer.valueOf(ctb.v9));
        hashSet.add(Integer.valueOf(ctb.u9));
        hashSet.add(Integer.valueOf(ctb.t9));
        hashSet.add(Integer.valueOf(ctb.s9));
        hashSet.add(Integer.valueOf(ctb.q9));
        hashSet.add(Integer.valueOf(ctb.p9));
        hashSet.add(Integer.valueOf(ctb.j9));
        hashSet.add(Integer.valueOf(ctb.m9));
        hashSet.add(Integer.valueOf(ctb.g9));
        hashSet.add(Integer.valueOf(ctb.i9));
        hashSet.add(Integer.valueOf(ctb.Z8));
        hashSet.add(Integer.valueOf(ctb.X8));
        hashSet.add(Integer.valueOf(ctb.b9));
        hashSet.add(Integer.valueOf(ctb.a9));
        hashSet.add(Integer.valueOf(ctb.W8));
        hashSet.add(Integer.valueOf(ctb.V8));
        hashSet.add(Integer.valueOf(ctb.U8));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.Ai));
        hashSet.add(Integer.valueOf(ctb.Bi));
        hashSet.add(Integer.valueOf(ctb.K6));
        hashSet.add(Integer.valueOf(ctb.J6));
        hashSet.add(Integer.valueOf(ctb.z6));
        hashSet.add(Integer.valueOf(ctb.sj));
        hashSet.add(Integer.valueOf(ctb.zi));
        hashSet.add(Integer.valueOf(ctb.A6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (ae2.S(bgc.t0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        sb9 sb9Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            a87 a87Var = (a87) arrayList2.get(i2);
            TLRPC.Message message = a87Var.k;
            String str = a87Var.Y;
            long B0 = a87.B0(message);
            if (B0 < 0) {
                i = (int) (-B0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (a87Var.e1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(a87Var.e1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(a87Var);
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
        if (!z || (sb9Var = this.d) == null) {
            return;
        }
        sb9Var.f();
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.l4) {
            eu euVar = this.b;
            int childCount = euVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (euVar.getChildAt(i3) instanceof tg3) {
                    ((tg3) euVar.getChildAt(i3)).j0(0, true);
                }
                euVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, a87 a87Var, int i2) {
        String str;
        if (a87Var != null) {
            if (this.p0.j0()) {
                this.p0.s(a87Var, view, i2);
                return;
            }
            if (view instanceof tg3) {
                this.p0.w(a87Var);
                return;
            }
            byte b = this.E.d;
            li4 li4Var = this.h0;
            ArrayList arrayList = this.f;
            e eVar = this.M;
            if (b == 0) {
                PhotoViewer.r0().T1(null, eVar, null);
                PhotoViewer.r0().n1(arrayList, i, 0L, 0L, 0L, li4Var);
                this.S = PhotoViewer.r0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof tja) {
                    ((tja) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof xja) {
                    xja xjaVar = (xja) view;
                    TLRPC.Document F0 = a87Var.F0();
                    if (!xjaVar.H) {
                        if (xjaVar.G) {
                            vd4.H(k5.a(bgc.t0).a).g(F0);
                            xjaVar.f(true);
                            return;
                        } else {
                            a87 message = xjaVar.getMessage();
                            message.P = true;
                            vd4.H(k5.a(bgc.t0).a).Z(F0, message, 0, 0);
                            xjaVar.f(true);
                            return;
                        }
                    }
                    if (!a87Var.x()) {
                        gl.r2(a87Var, this.L, eVar);
                        return;
                    }
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = arrayList.indexOf(a87Var);
                    if (indexOf >= 0) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(arrayList, indexOf, 0L, 0L, 0L, li4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    } else {
                        ArrayList u = of4.u(a87Var);
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(u, 0, 0L, 0L, 0L, li4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = a87Var.k.media;
                    TLRPC.WebPage webPage = messageMedia != null ? messageMedia.webpage : null;
                    if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                        str = null;
                    } else {
                        if (webPage.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(a87Var) == null) {
                                eVar.createArticleViewer(false).L(a87Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = webPage.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            sw3.D0(this.M, a87Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                            return;
                        }
                        str = webPage.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((aka) view).F;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
                }
            }
        }
    }

    public final void f(a87 a87Var, View view, int i) {
        if (!this.p0.j0()) {
            this.p0.i();
        }
        if (this.p0.j0()) {
            this.p0.s(a87Var, view, i);
        }
    }

    public final void g(String str) {
        if (gl.E3(str)) {
            ij.n0(this.M, str, true, true);
        } else {
            y01.u(this.L, str);
        }
    }

    public ArrayList<cub> getThemeDescriptions() {
        ArrayList<cub> arrayList = new ArrayList<>();
        arrayList.add(new cub(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.h5));
        arrayList.add(new cub(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.a7));
        int i = ctb.i7;
        eu euVar = this.b;
        arrayList.add(new cub(euVar, TLObject.FLAG_13, new Class[]{xja.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i));
        int i2 = ctb.k7;
        arrayList.add(new cub(euVar, TLObject.FLAG_14, new Class[]{xja.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i2));
        arrayList.add(new cub(euVar, 8, new Class[]{xja.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (bub) null, ctb.qj));
        arrayList.add(new cub(euVar, 0, new Class[]{ae6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bub) null, ctb.h6));
        arrayList.add(new cub(euVar, TLObject.FLAG_13, new Class[]{tja.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(euVar, TLObject.FLAG_14, new Class[]{tja.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i2));
        arrayList.add(new cub(euVar, TLObject.FLAG_13, new Class[]{aka.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(euVar, TLObject.FLAG_14, new Class[]{aka.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i2));
        z7b z7bVar = this.c;
        arrayList.add(new cub(z7bVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.G6));
        arrayList.add(new cub(z7bVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.y6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [ii4, java.lang.Runnable] */
    public final void h(final long j, final long j2, final long j3, final long j4, final qj4 qj4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (qj4Var == null ? (byte) -1 : qj4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.E = qj4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        ii4 ii4Var = this.e;
        if (ii4Var != null) {
            gl.r(ii4Var);
        }
        mv3 mv3Var = this.g0;
        gl.r(mv3Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.e0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.d0;
        z7b z7bVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (qj4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.N = true;
            z7bVar.setVisibility(0);
            sb9 sb9Var = this.d;
            if (sb9Var != null) {
                sb9Var.f();
            }
            this.Q++;
            eu euVar = this.b;
            if (euVar.getPinnedHeader() != null) {
                arrayList = arrayList4;
                euVar.getPinnedHeader().setAlpha(0.0f);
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
        sb9 sb9Var2 = this.d;
        if (sb9Var2 != null) {
            sb9Var2.f();
        }
        if (!z5) {
            mv3Var.run();
            z7bVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            qi4 qi4Var = this.i0;
            if (qi4Var != null) {
                ((di3) qi4Var).i(false, null, null, false);
            }
        }
        final int i = this.Q + 1;
        this.Q = i;
        final int i2 = bgc.t0;
        ?? r0 = new Runnable() { // from class: ii4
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
                final aj4 aj4Var = aj4.this;
                ArrayList arrayList5 = aj4Var.f;
                final long j7 = j;
                long j8 = j2;
                String str5 = str2;
                final qj4 qj4Var2 = qj4Var;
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
                        vi7.a0(i7).M0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i5;
                    tL_messages_searchGlobal2.q = str5;
                    tL_messages_searchGlobal2.filter = qj4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : qj4Var2.e;
                    tL_messages_searchGlobal2.community = fg7.s1(i3).h1(j8);
                    if (j6 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j6 / 1000);
                    }
                    if (j5 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z6 && str5.equals(aj4Var.x) && !arrayList5.isEmpty()) {
                        a87 a87Var = (a87) m00.g(i6, arrayList5);
                        tL_messages_searchGlobal2.offset_id = a87Var.e1();
                        tL_messages_searchGlobal2.offset_rate = aj4Var.w;
                        tL_messages_searchGlobal2.offset_peer = fg7.s1(i3).j1(a87.B1(a87Var.k.peer_id));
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
                    tL_messages_search.filter = qj4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : qj4Var2.e;
                    tL_messages_search.peer = fg7.s1(k5.a(i7).a).j1(j7);
                    if (j9 > 0) {
                        tL_messages_search.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        tL_messages_search.max_date = (int) (j10 / 1000);
                    }
                    if (z6) {
                        str5 = str5;
                        if (str5.equals(aj4Var.x) && !arrayList5.isEmpty()) {
                            tL_messages_search.offset_id = ((a87) m00.g(1, arrayList5)).e1();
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
                aj4Var.x = str5;
                aj4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                sj4.H1(aj4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i8 = i;
                final String str6 = str5;
                final int i9 = i3;
                final long j11 = j6;
                connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new lhc() { // from class: ji4
                    @Override // lhc
                    public final void a(Object obj, Object obj2) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i10 = i9;
                        final String str7 = str6;
                        if (tL_error == null) {
                            int size = messages_messages.messages.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                a87 a87Var2 = new a87(i10, messages_messages.messages.get(i11), false, true);
                                a87Var2.J5(str7, true);
                                arrayList10.add(a87Var2);
                            }
                        }
                        final aj4 aj4Var2 = aj4.this;
                        final int i12 = i8;
                        final boolean z8 = z6;
                        final qj4 qj4Var3 = qj4Var2;
                        final long j12 = j7;
                        final long j13 = j11;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        gl.d3(new Runnable() { // from class: ki4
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
                                qi4 qi4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                aj4 aj4Var3 = aj4.this;
                                ti4 ti4Var = aj4Var3.U;
                                yi4 yi4Var = aj4Var3.V;
                                ArrayList arrayList15 = aj4Var3.n;
                                SparseArray sparseArray2 = aj4Var3.h;
                                ArrayList arrayList16 = aj4Var3.e0;
                                HashMap hashMap = aj4Var3.r;
                                ArrayList arrayList17 = aj4Var3.d0;
                                ArrayList arrayList18 = aj4Var3.f;
                                eu euVar2 = aj4Var3.b;
                                z7b z7bVar2 = aj4Var3.c;
                                if (i12 != aj4Var3.Q) {
                                    return;
                                }
                                aj4Var3.N = false;
                                if (tL_error != null) {
                                    rua ruaVar = z7bVar2.d;
                                    t96 t96Var = z7bVar2.e;
                                    ruaVar.setText(ve6.M0(2131745520, null));
                                    t96Var.setVisibility(0);
                                    t96Var.setText(ve6.M0(2131745527, null));
                                    z7bVar2.e(false, true);
                                    return;
                                }
                                z7bVar2.e(false, true);
                                rua ruaVar2 = z7bVar2.d;
                                t96 t96Var2 = z7bVar2.e;
                                TLRPC.messages_Messages messages_messages2 = messages_messages;
                                aj4Var3.w = messages_messages2.next_rate;
                                int i14 = i10;
                                vi7.a0(i14).n1(messages_messages2.users, messages_messages2.chats, true, true);
                                fg7.s1(i14).j4(messages_messages2.users, false);
                                fg7.s1(i14).c4(messages_messages2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                aj4Var3.P = messages_messages2.count;
                                String str9 = str7;
                                aj4Var3.R = str9;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    boolean z10 = z9;
                                    a87 a87Var3 = (a87) arrayList19.get(i15);
                                    ArrayList arrayList20 = arrayList19;
                                    String str10 = a87Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str10);
                                    int i16 = i15;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str10, arrayList13);
                                        arrayList15.add(str10);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(a87Var3);
                                    arrayList18.add(a87Var3);
                                    sparseArray2.put(a87Var3.e1(), a87Var3);
                                    if (PhotoViewer.r0().V0()) {
                                        PhotoViewer r02 = PhotoViewer.r0();
                                        int i17 = aj4Var3.S;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = r02.X6;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = r02.Y6;
                                        if (i17 == r02.c) {
                                            if (sparseArrayArr[0].indexOfKey(a87Var3.e1()) < 0) {
                                                if (r02.P5) {
                                                    arrayList22.add(a87Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, a87Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(a87Var3.e1(), a87Var3);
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
                                if (arrayList18.size() > aj4Var3.P) {
                                    aj4Var3.P = arrayList18.size();
                                }
                                aj4Var3.O = arrayList18.size() >= aj4Var3.P;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                qj4 qj4Var4 = qj4Var3;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str8 = str9;
                                } else if (qj4Var4 != null) {
                                    if (TextUtils.isEmpty(aj4Var3.R)) {
                                        str8 = str9;
                                        if (j12 == 0 && j13 == 0) {
                                            ruaVar2.setText(ve6.M0(2131745521, null));
                                            byte b2 = qj4Var4.d;
                                            String M0 = b2 == 1 ? ve6.M0(2131745526, null) : b2 == 0 ? ve6.M0(2131745524, null) : b2 == 2 ? ve6.M0(2131745525, null) : b2 == 3 ? ve6.M0(2131745523, null) : ve6.M0(2131745522, null);
                                            t96Var2.setVisibility(0);
                                            t96Var2.setText(M0);
                                        }
                                    } else {
                                        str8 = str9;
                                    }
                                    ruaVar2.setText(ve6.M0(2131745520, null));
                                    t96Var2.setVisibility(0);
                                    t96Var2.setText(ve6.M0(2131745527, null));
                                } else {
                                    str8 = str9;
                                    ruaVar2.setText(ve6.M0(2131745520, null));
                                    t96Var2.setVisibility(8);
                                }
                                if (qj4Var4 != null) {
                                    byte b3 = qj4Var4.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            aj4Var3.d = aj4Var3.W;
                                        } else if (b3 == 2) {
                                            aj4Var3.d = aj4Var3.a0;
                                        } else if (b3 == 3) {
                                            aj4Var3.d = aj4Var3.b0;
                                        } else if (b3 == 5) {
                                            aj4Var3.d = aj4Var3.c0;
                                        }
                                    } else if (TextUtils.isEmpty(aj4Var3.R)) {
                                        aj4Var3.d = yi4Var;
                                    } else {
                                        aj4Var3.d = ti4Var;
                                    }
                                } else {
                                    aj4Var3.d = ti4Var;
                                }
                                bc9 adapter = euVar2.getAdapter();
                                sb9 sb9Var3 = aj4Var3.d;
                                if (adapter != sb9Var3) {
                                    euVar2.setAdapter(sb9Var3);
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
                                    if (str8 != null && str8.length() >= 3 && (ve6.M0(2131745621, null).toLowerCase().startsWith(str8) || "saved messages".startsWith(str8))) {
                                        for (int i18 = 0; i18 < arrayList17.size(); i18++) {
                                            if (!(arrayList17.get(i18) instanceof TLRPC.User) || bgc.h(bgc.t0).f().id != ((TLRPC.User) arrayList17.get(i18)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, bgc.h(bgc.t0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        aj4Var3.f0 = r12;
                                        if (str8 != null || str8.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (ve6.M0(2131754135, null).toLowerCase().startsWith(str8) || "archive".startsWith(str8)) {
                                                aj4Var3.f0 = true;
                                            }
                                        }
                                        qi4Var2 = aj4Var3.i0;
                                        i13 = r12;
                                        if (qi4Var2 != null) {
                                            ((di3) qi4Var2).i(TextUtils.isEmpty(aj4Var3.R), arrayList17, arrayList16, aj4Var3.f0);
                                            i13 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    aj4Var3.f0 = r12;
                                    if (str8 != null) {
                                    }
                                    view = null;
                                    qi4Var2 = aj4Var3.i0;
                                    i13 = r12;
                                    if (qi4Var2 != null) {
                                    }
                                }
                                int i19 = -1;
                                View view2 = view;
                                for (int i20 = i13; i20 < size2; i20++) {
                                    View childAt = euVar2.getChildAt(i20);
                                    if (childAt instanceof sm4) {
                                        i19 = RecyclerView.S(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    euVar2.removeView(view2);
                                }
                                if ((aj4Var3.l0.getVisibility() == 0 && euVar2.getChildCount() == 0) || (euVar2.getAdapter() != yi4Var && view2 != null)) {
                                    aj4Var3.getViewTreeObserver().addOnPreDrawListener(new m42(aj4Var3, (sm4) view2, i19, b));
                                }
                                aj4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        gl.e3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        ni4 ni4Var = this.l0;
        if (qj4Var == null) {
            ni4Var.setViewType(1);
            return;
        }
        byte b = qj4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.J)) {
                ni4Var.setViewType(2);
                return;
            } else {
                ni4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            ni4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            ni4Var.setViewType(4);
        } else if (b == 2) {
            ni4Var.setViewType(5);
        }
    }

    public final void i(qi4 qi4Var, boolean z) {
        this.i0 = qi4Var;
        if (!z || qi4Var == null) {
            return;
        }
        ArrayList arrayList = this.d0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((di3) qi4Var).i(false, arrayList, this.e0, this.f0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        eu euVar = this.b;
        if (z) {
            euVar.w1(0, i, 0, i2);
        } else {
            euVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) euVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.s0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = bgc.t0;
        this.r0 = i;
        nr7.f(i).b(this, nr7.l4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.r0).n(this, nr7.l4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        sb9 sb9Var;
        byte b = this.s;
        byte b2 = 3;
        if (gl.P1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (sb9Var = this.d) == this.V) {
            this.s0 = true;
            sb9Var.f();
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

    public void setBlurredBackgroundDrawableFactory(wl0 wl0Var) {
        zl0 zl0Var = new zl0(null);
        zl0Var.e = new i00((byte) 17);
        zl0Var.f(385875968, 402653183);
        zl0Var.e(385875968, 402653183);
        zl0Var.d(0, 0);
        zl0Var.f = 1.0f;
        zl0Var.h = 1.0f;
        ri4 ri4Var = this.n0;
        ul0 c = wl0Var.c(ri4Var, zl0Var, false);
        ri4Var.b = c;
        c.s(gl.M(11.5f));
        ri4Var.b.r(gl.M(5.0f));
    }

    public void setChatPreviewDelegate(e2a e2aVar) {
        this.j0 = e2aVar;
    }

    public void setUiCallback(zi4 zi4Var) {
        this.p0 = zi4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override // vsb
    public final void updateColors() {
        try {
            ri4 ri4Var = this.n0;
            if (ri4Var != null) {
                ri4Var.updateColors();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        if (i == 0) {
            a();
        }
    }

    @Override // z94
    public final void D(float f, int i) {
    }
}
