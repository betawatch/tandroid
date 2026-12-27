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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class np4 extends FrameLayout implements ypd, m28, zf4 {
    public static final SpannableStringBuilder[] w0 = new SpannableStringBuilder[3];
    public dq4 H;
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
    public final fp4 W;
    public final bp0 a;
    public final gp4 a0;
    public final cw b;
    public final lp4 b0;
    public final ilb c;
    public final ip4 c0;
    public on9 d;
    public final kp4 d0;
    public uo4 e;
    public final ip4 e0;
    public final ArrayList f;
    public final ip4 f0;
    public final ArrayList g0;
    public final SparseArray h;
    public final ArrayList h0;
    public boolean i0;
    public final t04 j0;
    public final xo4 k0;
    public dp4 l0;
    public hea m0;
    public final ArrayList n;
    public final vh6 n0;
    public final zo4 o0;
    public final pp p0;
    public final ep4 q0;
    public final HashMap r;
    public final f24 r0;
    public byte s;
    public mp4 s0;
    public boolean t0;
    public int u0;
    public boolean v0;
    public int w;
    public String x;
    public String y;

    public np4(e eVar) {
        super(eVar.getParentActivity());
        byte b = 0;
        this.a = new bp0(0, this, c93.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.W = new fp4(0, 0L);
        this.g0 = new ArrayList();
        this.h0 = new ArrayList();
        this.j0 = new t04(this, (byte) 5);
        this.k0 = new xo4(this);
        this.p0 = new pp((int[]) null);
        this.r0 = new f24((Object) this, (byte) 29);
        this.P = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.O = parentActivity;
        hrd.h(fqd.X5, null, this);
        cw cwVar = new cw((byte) 19, (Context) parentActivity, (Object) this);
        this.b = cwVar;
        cwVar.setOnItemClickListener(new to4(this, b));
        cwVar.setOnItemLongClickListener(new yo4(this, b));
        vh6 vh6Var = new vh6();
        this.n0 = vh6Var;
        cwVar.setLayoutManager(vh6Var);
        zo4 zo4Var = new zo4((byte) 0, parentActivity, this);
        this.o0 = zo4Var;
        addView(zo4Var);
        addView(cwVar);
        cwVar.setSectionsType(2);
        cwVar.setSkipDrawSection(true);
        cwVar.setOnScrollListener(new bp4(this));
        ep4 ep4Var = new ep4(parentActivity);
        this.q0 = ep4Var;
        String u = oo6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(ep4Var.c, u)) {
            ep4Var.c = u;
            ep4Var.a.t(u, true, true);
        }
        addView(ep4Var, hyg.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.a0 = new gp4(this);
        this.b0 = new lp4(this, getContext());
        this.c0 = new ip4(this, getContext(), 1);
        this.d0 = new kp4(this, getContext());
        this.e0 = new ip4(this, getContext(), 4);
        this.f0 = new ip4(this, getContext(), 2);
        ilb ilbVar = new ilb(parentActivity, zo4Var, 1, null);
        this.c = ilbVar;
        addView(ilbVar);
        cwVar.setEmptyView(ilbVar);
        ilbVar.setVisibility(8);
        a();
    }

    public static CharSequence b(hh7 hh7Var, boolean z) {
        return c(hh7Var, z, 0, null);
    }

    public static CharSequence c(hh7 hh7Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.Chat O0;
        TLRPC.Chat O02;
        TLRPC.User user;
        TLRPC.TL_forumTopic g;
        TLRPC.TL_forumTopic g2;
        int i2;
        if (hh7Var == null || (message = hh7Var.k) == null) {
            return "";
        }
        if (hh7.m4(message)) {
            ph9 c = qh9.f(hh7Var.K1).c(hh7.M1(hh7Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (hh7Var.C4()) {
            return hh7Var.b1 ? oo6.M0(2131744711, null) : hh7Var.U0 ? oo6.M0(2131744712, null) : oo6.M0(2131744713, null);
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
            gr2 gr2Var = new gr2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                gr2Var.L = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(gr2Var, 0, spannableStringBuilder.length(), 0);
        }
        TLRPC.Message message2 = hh7Var.k;
        if (message2.saved_peer_id != null) {
            if (hh7Var.W1() >= 0) {
                user = wp7.w1(aee.w0).b2(Long.valueOf(hh7Var.W1()));
                O0 = null;
            } else if (hh7Var.W1() < 0) {
                O0 = wp7.w1(aee.w0).O0(Long.valueOf(-hh7Var.W1()));
                user = null;
                O02 = null;
            } else {
                user = null;
                O0 = null;
            }
            O02 = O0;
        } else {
            TLRPC.User b2 = message2.from_id.user_id != 0 ? wp7.w1(aee.w0).b2(Long.valueOf(hh7Var.k.from_id.user_id)) : null;
            O0 = hh7Var.k.from_id.chat_id != 0 ? wp7.w1(aee.w0).O0(Long.valueOf(hh7Var.k.peer_id.chat_id)) : null;
            if (O0 == null) {
                O0 = hh7Var.k.from_id.channel_id != 0 ? wp7.w1(aee.w0).O0(Long.valueOf(hh7Var.k.peer_id.channel_id)) : null;
            }
            O02 = hh7Var.k.peer_id.channel_id != 0 ? wp7.w1(aee.w0).O0(Long.valueOf(hh7Var.k.peer_id.channel_id)) : null;
            if (O02 == null) {
                O02 = hh7Var.k.peer_id.chat_id != 0 ? wp7.w1(aee.w0).O0(Long.valueOf(hh7Var.k.peer_id.chat_id)) : null;
            }
            if (!xg2.V(O02) && !z) {
                O02 = null;
            }
            user = b2;
        }
        if (user != null) {
            if (O02 != null) {
                CharSequence charSequence2 = O02.title;
                if (xg2.c0(O02) && (g2 = wp7.w1(aee.w0).m4.g(O02.id, hh7.i2(hh7Var.K1, hh7Var.k, true, false))) != null) {
                    charSequence2 = ix4.j(g2, null, null);
                }
                CharSequence m = o24.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(o24.m(nee.k(user, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = o24.m(nee.r(user), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (O0 != null) {
            CharSequence charSequence3 = O0.title;
            if (xg2.c0(O0) && (g = wp7.w1(aee.w0).m4.g(O0.id, hh7.i2(hh7Var.K1, hh7Var.k, true, false))) != null) {
                charSequence3 = ix4.j(g, null, null);
            }
            charSequence = o24.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        float f = this.a.e;
        ep4 ep4Var = this.q0;
        ep4Var.setTranslationY((1.0f - f) * (-an.M(24.0f)));
        ep4Var.setAlpha(f);
        ep4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.Y6));
        hashSet.add(Integer.valueOf(fqd.Z6));
        hashSet.add(Integer.valueOf(fqd.e7));
        hashSet.add(Integer.valueOf(fqd.N8));
        hashSet.add(Integer.valueOf(fqd.W8));
        hashSet.add(Integer.valueOf(fqd.X8));
        hashSet.add(Integer.valueOf(fqd.w9));
        hashSet.add(Integer.valueOf(fqd.v9));
        hashSet.add(Integer.valueOf(fqd.t9));
        hashSet.add(Integer.valueOf(fqd.u9));
        hashSet.add(Integer.valueOf(fqd.s9));
        hashSet.add(Integer.valueOf(fqd.r9));
        hashSet.add(Integer.valueOf(fqd.q9));
        hashSet.add(Integer.valueOf(fqd.p9));
        hashSet.add(Integer.valueOf(fqd.o9));
        hashSet.add(Integer.valueOf(fqd.n9));
        hashSet.add(Integer.valueOf(fqd.m9));
        hashSet.add(Integer.valueOf(fqd.k9));
        hashSet.add(Integer.valueOf(fqd.j9));
        hashSet.add(Integer.valueOf(fqd.d9));
        hashSet.add(Integer.valueOf(fqd.g9));
        hashSet.add(Integer.valueOf(fqd.a9));
        hashSet.add(Integer.valueOf(fqd.c9));
        hashSet.add(Integer.valueOf(fqd.T8));
        hashSet.add(Integer.valueOf(fqd.R8));
        hashSet.add(Integer.valueOf(fqd.V8));
        hashSet.add(Integer.valueOf(fqd.U8));
        hashSet.add(Integer.valueOf(fqd.Q8));
        hashSet.add(Integer.valueOf(fqd.P8));
        hashSet.add(Integer.valueOf(fqd.O8));
        hashSet.add(Integer.valueOf(fqd.D7));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.si));
        hashSet.add(Integer.valueOf(fqd.ti));
        hashSet.add(Integer.valueOf(fqd.E6));
        hashSet.add(Integer.valueOf(fqd.D6));
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.kj));
        hashSet.add(Integer.valueOf(fqd.ri));
        hashSet.add(Integer.valueOf(fqd.u6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (xg2.S(aee.w0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        on9 on9Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            hh7 hh7Var = (hh7) arrayList2.get(i2);
            TLRPC.Message message = hh7Var.k;
            String str = hh7Var.Y;
            long E0 = hh7.E0(message);
            if (E0 < 0) {
                i = (int) (-E0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (hh7Var.i1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(hh7Var.i1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(hh7Var);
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
        if (!z || (on9Var = this.d) == null) {
            return;
        }
        on9Var.f();
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.r4) {
            cw cwVar = this.b;
            int childCount = cwVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (cwVar.getChildAt(i3) instanceof ul3) {
                    ((ul3) cwVar.getChildAt(i3)).i0(0, true);
                }
                cwVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, hh7 hh7Var, int i2) {
        String str;
        if (hh7Var != null) {
            if (this.s0.z()) {
                this.s0.l(hh7Var, view, i2);
                return;
            }
            if (view instanceof ul3) {
                this.s0.p(hh7Var);
                return;
            }
            byte b = this.H.d;
            xo4 xo4Var = this.k0;
            ArrayList arrayList = this.f;
            e eVar = this.P;
            if (b == 0) {
                PhotoViewer.s0().U1(null, eVar, null);
                PhotoViewer.s0().o1(arrayList, i, 0L, 0L, 0L, xo4Var);
                this.V = PhotoViewer.s0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof nwa) {
                    ((nwa) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof rwa) {
                    rwa rwaVar = (rwa) view;
                    TLRPC.Document I0 = hh7Var.I0();
                    if (!rwaVar.K) {
                        if (rwaVar.J) {
                            gk4.I(k5.a(aee.w0).a).g(I0);
                            rwaVar.f(true);
                            return;
                        } else {
                            hh7 message = rwaVar.getMessage();
                            message.P = true;
                            gk4.I(k5.a(aee.w0).a).a0(I0, message, 0, 0);
                            rwaVar.f(true);
                            return;
                        }
                    }
                    if (!hh7Var.x()) {
                        an.u2(hh7Var, this.O, eVar);
                        return;
                    }
                    PhotoViewer.s0().U1(null, eVar, null);
                    int indexOf = arrayList.indexOf(hh7Var);
                    if (indexOf >= 0) {
                        PhotoViewer.s0().U1(null, eVar, null);
                        PhotoViewer.s0().o1(arrayList, indexOf, 0L, 0L, 0L, xo4Var);
                        this.V = PhotoViewer.s0().c;
                        return;
                    } else {
                        ArrayList s = cz6.s(hh7Var);
                        PhotoViewer.s0().U1(null, eVar, null);
                        PhotoViewer.s0().o1(s, 0, 0L, 0L, 0L, xo4Var);
                        this.V = PhotoViewer.s0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = hh7Var.k.media;
                    TLRPC.WebPage webPage = messageMedia != null ? messageMedia.webpage : null;
                    if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                        str = null;
                    } else {
                        if (webPage.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.N1;
                            if (launchActivity == null || launchActivity.P() == null || LaunchActivity.N1.P().k(hh7Var) == null) {
                                eVar.createArticleViewer(false).L(hh7Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = webPage.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            h24.E0(this.P, hh7Var, this.k0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                            return;
                        }
                        str = webPage.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((uwa) view).I;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    lk4.g(e, true);
                }
            }
        }
    }

    public final void f(hh7 hh7Var, View view, int i) {
        if (!this.s0.z()) {
            this.s0.c();
        }
        if (this.s0.z()) {
            this.s0.l(hh7Var, view, i);
        }
    }

    public final void g(String str) {
        if (an.I3(str)) {
            dl.n0(this.P, str, true, true);
        } else {
            f31.u(this.O, str);
        }
    }

    public ArrayList<jrd> getThemeDescriptions() {
        ArrayList<jrd> arrayList = new ArrayList<>();
        arrayList.add(new jrd(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.b5));
        arrayList.add(new jrd(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.U6));
        int i = fqd.c7;
        cw cwVar = this.b;
        arrayList.add(new jrd(cwVar, TLObject.FLAG_13, new Class[]{rwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i));
        int i2 = fqd.e7;
        arrayList.add(new jrd(cwVar, TLObject.FLAG_14, new Class[]{rwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(cwVar, 8, new Class[]{rwa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (ird) null, fqd.ij));
        arrayList.add(new jrd(cwVar, 0, new Class[]{tn6.class}, new String[]{"progressBar"}, (Drawable[]) null, (ird) null, fqd.b6));
        arrayList.add(new jrd(cwVar, TLObject.FLAG_13, new Class[]{nwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(cwVar, TLObject.FLAG_14, new Class[]{nwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i2));
        arrayList.add(new jrd(cwVar, TLObject.FLAG_13, new Class[]{uwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i));
        arrayList.add(new jrd(cwVar, TLObject.FLAG_14, new Class[]{uwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, i2));
        ilb ilbVar = this.c;
        arrayList.add(new jrd(ilbVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.A6));
        arrayList.add(new jrd(ilbVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.s6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Runnable, uo4] */
    public final void h(final long j, final long j2, final long j3, final long j4, final dq4 dq4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (dq4Var == null ? (byte) -1 : dq4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.H = dq4Var;
        this.I = j;
        this.J = j2;
        this.L = j3;
        this.K = j4;
        this.M = str2;
        this.N = z;
        uo4 uo4Var = this.e;
        if (uo4Var != null) {
            an.r(uo4Var);
        }
        t04 t04Var = this.j0;
        an.r(t04Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.h0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.g0;
        ilb ilbVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (dq4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.Q = true;
            ilbVar.setVisibility(0);
            on9 on9Var = this.d;
            if (on9Var != null) {
                on9Var.f();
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
        on9 on9Var2 = this.d;
        if (on9Var2 != null) {
            on9Var2.f();
        }
        if (!z5) {
            t04Var.run();
            ilbVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            dp4 dp4Var = this.l0;
            if (dp4Var != null) {
                ((en3) dp4Var).i(false, null, null, false);
            }
        }
        final int i = this.T + 1;
        this.T = i;
        final int i2 = aee.w0;
        ?? r0 = new Runnable() { // from class: uo4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                long j5;
                int i3;
                int i4;
                long j6;
                int i5;
                int i6;
                i9d i9dVar;
                final np4 np4Var = np4.this;
                ArrayList arrayList5 = np4Var.f;
                final long j7 = j;
                long j8 = j2;
                String str5 = str2;
                final dq4 dq4Var2 = dq4Var;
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
                        ms7.b0(i7).Q0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    i9d i9dVar2 = new i9d();
                    i9dVar2.limit = i5;
                    i9dVar2.q = str5;
                    i9dVar2.filter = dq4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : dq4Var2.e;
                    i9dVar2.community = wp7.w1(i3).j1(j8);
                    if (j6 > 0) {
                        i9dVar2.min_date = (int) (j6 / 1000);
                    }
                    if (j5 > 0) {
                        i9dVar2.max_date = (int) (j5 / 1000);
                    }
                    if (z6 && str5.equals(np4Var.x) && !arrayList5.isEmpty()) {
                        hh7 hh7Var = (hh7) w50.g(i6, arrayList5);
                        i9dVar2.offset_id = hh7Var.i1();
                        i9dVar2.offset_rate = np4Var.w;
                        i9dVar2.offset_peer = wp7.w1(i3).n1(hh7.F1(hh7Var.k.peer_id));
                    } else {
                        i9dVar2.offset_rate = 0;
                        i9dVar2.offset_id = 0;
                        i9dVar2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    }
                    i9dVar2.flags |= i6;
                    i9dVar2.folder_id = i4;
                    i9dVar = i9dVar2;
                } else {
                    f9d f9dVar = new f9d();
                    f9dVar.q = str5;
                    f9dVar.limit = 20;
                    f9dVar.filter = dq4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : dq4Var2.e;
                    f9dVar.peer = wp7.w1(k5.a(i7).a).n1(j7);
                    if (j9 > 0) {
                        f9dVar.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        f9dVar.max_date = (int) (j10 / 1000);
                    }
                    if (z6) {
                        str5 = str5;
                        if (str5.equals(np4Var.x) && !arrayList5.isEmpty()) {
                            f9dVar.offset_id = ((hh7) w50.g(1, arrayList5)).i1();
                            i3 = i7;
                            j6 = j9;
                            i9dVar = f9dVar;
                        }
                    } else {
                        str5 = str5;
                    }
                    f9dVar.offset_id = 0;
                    i3 = i7;
                    j6 = j9;
                    i9dVar = f9dVar;
                }
                final ArrayList arrayList8 = arrayList6;
                np4Var.x = str5;
                np4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                fq4.K1(np4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i8 = i;
                final String str6 = str5;
                final int i9 = i3;
                final long j11 = j6;
                connectionsManager.sendRequestTyped(i9dVar, new xfe() { // from class: vo4
                    @Override // xfe
                    public final void a(Object obj, Object obj2) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i10 = i9;
                        final String str7 = str6;
                        if (tL_error == null) {
                            int size = messages_messages.messages.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                hh7 hh7Var2 = new hh7(i10, messages_messages.messages.get(i11), false, true);
                                hh7Var2.Y5(str7, true);
                                arrayList10.add(hh7Var2);
                            }
                        }
                        final np4 np4Var2 = np4.this;
                        final int i12 = i8;
                        final boolean z8 = z6;
                        final dq4 dq4Var3 = dq4Var2;
                        final long j12 = j7;
                        final long j13 = j11;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        an.h3(new Runnable() { // from class: wo4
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
                                dp4 dp4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                np4 np4Var3 = np4.this;
                                gp4 gp4Var = np4Var3.a0;
                                lp4 lp4Var = np4Var3.b0;
                                ArrayList arrayList15 = np4Var3.n;
                                SparseArray sparseArray2 = np4Var3.h;
                                ArrayList arrayList16 = np4Var3.h0;
                                HashMap hashMap = np4Var3.r;
                                ArrayList arrayList17 = np4Var3.g0;
                                ArrayList arrayList18 = np4Var3.f;
                                cw cwVar2 = np4Var3.b;
                                ilb ilbVar2 = np4Var3.c;
                                if (i12 != np4Var3.T) {
                                    return;
                                }
                                np4Var3.Q = false;
                                if (tL_error != null) {
                                    y7b y7bVar = ilbVar2.d;
                                    nj6 nj6Var = ilbVar2.e;
                                    y7bVar.setText(oo6.M0(2131745362, null));
                                    nj6Var.setVisibility(0);
                                    nj6Var.setText(oo6.M0(2131745369, null));
                                    ilbVar2.e(false, true);
                                    return;
                                }
                                ilbVar2.e(false, true);
                                y7b y7bVar2 = ilbVar2.d;
                                nj6 nj6Var2 = ilbVar2.e;
                                TLRPC.messages_Messages messages_messages2 = messages_messages;
                                np4Var3.w = messages_messages2.next_rate;
                                int i14 = i10;
                                ms7.b0(i14).r1(messages_messages2.users, messages_messages2.chats, true, true);
                                wp7.w1(i14).q4(messages_messages2.users, false);
                                wp7.w1(i14).j4(messages_messages2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                np4Var3.S = messages_messages2.count;
                                String str9 = str7;
                                np4Var3.U = str9;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    boolean z10 = z9;
                                    hh7 hh7Var3 = (hh7) arrayList19.get(i15);
                                    ArrayList arrayList20 = arrayList19;
                                    String str10 = hh7Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str10);
                                    int i16 = i15;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str10, arrayList13);
                                        arrayList15.add(str10);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(hh7Var3);
                                    arrayList18.add(hh7Var3);
                                    sparseArray2.put(hh7Var3.i1(), hh7Var3);
                                    if (PhotoViewer.s0().W0()) {
                                        PhotoViewer s0 = PhotoViewer.s0();
                                        int i17 = np4Var3.V;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = s0.a7;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = s0.b7;
                                        if (i17 == s0.c) {
                                            if (sparseArrayArr[0].indexOfKey(hh7Var3.i1()) < 0) {
                                                if (s0.S5) {
                                                    arrayList22.add(hh7Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, hh7Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(hh7Var3.i1(), hh7Var3);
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
                                if (arrayList18.size() > np4Var3.S) {
                                    np4Var3.S = arrayList18.size();
                                }
                                np4Var3.R = arrayList18.size() >= np4Var3.S;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                dq4 dq4Var4 = dq4Var3;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str8 = str9;
                                } else if (dq4Var4 != null) {
                                    if (TextUtils.isEmpty(np4Var3.U)) {
                                        str8 = str9;
                                        if (j12 == 0 && j13 == 0) {
                                            y7bVar2.setText(oo6.M0(2131745363, null));
                                            byte b2 = dq4Var4.d;
                                            String M0 = b2 == 1 ? oo6.M0(2131745368, null) : b2 == 0 ? oo6.M0(2131745366, null) : b2 == 2 ? oo6.M0(2131745367, null) : b2 == 3 ? oo6.M0(2131745365, null) : oo6.M0(2131745364, null);
                                            nj6Var2.setVisibility(0);
                                            nj6Var2.setText(M0);
                                        }
                                    } else {
                                        str8 = str9;
                                    }
                                    y7bVar2.setText(oo6.M0(2131745362, null));
                                    nj6Var2.setVisibility(0);
                                    nj6Var2.setText(oo6.M0(2131745369, null));
                                } else {
                                    str8 = str9;
                                    y7bVar2.setText(oo6.M0(2131745362, null));
                                    nj6Var2.setVisibility(8);
                                }
                                if (dq4Var4 != null) {
                                    byte b3 = dq4Var4.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            np4Var3.d = np4Var3.c0;
                                        } else if (b3 == 2) {
                                            np4Var3.d = np4Var3.d0;
                                        } else if (b3 == 3) {
                                            np4Var3.d = np4Var3.e0;
                                        } else if (b3 == 5) {
                                            np4Var3.d = np4Var3.f0;
                                        }
                                    } else if (TextUtils.isEmpty(np4Var3.U)) {
                                        np4Var3.d = lp4Var;
                                    } else {
                                        np4Var3.d = gp4Var;
                                    }
                                } else {
                                    np4Var3.d = gp4Var;
                                }
                                un9 adapter = cwVar2.getAdapter();
                                on9 on9Var3 = np4Var3.d;
                                if (adapter != on9Var3) {
                                    cwVar2.setAdapter(on9Var3);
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
                                    if (str8 != null && str8.length() >= 3 && (oo6.M0(2131745463, null).toLowerCase().startsWith(str8) || "saved messages".startsWith(str8))) {
                                        for (int i18 = 0; i18 < arrayList17.size(); i18++) {
                                            if (!(arrayList17.get(i18) instanceof TLRPC.User) || aee.h(aee.w0).f().id != ((TLRPC.User) arrayList17.get(i18)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, aee.h(aee.w0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        np4Var3.i0 = r12;
                                        if (str8 != null || str8.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (oo6.M0(2131754103, null).toLowerCase().startsWith(str8) || "archive".startsWith(str8)) {
                                                np4Var3.i0 = true;
                                            }
                                        }
                                        dp4Var2 = np4Var3.l0;
                                        i13 = r12;
                                        if (dp4Var2 != null) {
                                            ((en3) dp4Var2).i(TextUtils.isEmpty(np4Var3.U), arrayList17, arrayList16, np4Var3.i0);
                                            i13 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    np4Var3.i0 = r12;
                                    if (str8 != null) {
                                    }
                                    view = null;
                                    dp4Var2 = np4Var3.l0;
                                    i13 = r12;
                                    if (dp4Var2 != null) {
                                    }
                                }
                                int i19 = -1;
                                View view2 = view;
                                for (int i20 = i13; i20 < size2; i20++) {
                                    View childAt = cwVar2.getChildAt(i20);
                                    if (childAt instanceof ht4) {
                                        i19 = RecyclerView.U(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    cwVar2.removeView(view2);
                                }
                                if ((np4Var3.o0.getVisibility() == 0 && cwVar2.getChildCount() == 0) || (cwVar2.getAdapter() != lp4Var && view2 != null)) {
                                    np4Var3.getViewTreeObserver().addOnPreDrawListener(new v62(np4Var3, (ht4) view2, i19, b));
                                }
                                np4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        an.i3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        zo4 zo4Var = this.o0;
        if (dq4Var == null) {
            zo4Var.setViewType(1);
            return;
        }
        byte b = dq4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.M)) {
                zo4Var.setViewType(2);
                return;
            } else {
                zo4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            zo4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            zo4Var.setViewType(4);
        } else if (b == 2) {
            zo4Var.setViewType(5);
        }
    }

    public final void i(dp4 dp4Var, boolean z) {
        this.l0 = dp4Var;
        if (!z || dp4Var == null) {
            return;
        }
        ArrayList arrayList = this.g0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((en3) dp4Var).i(false, arrayList, this.h0, this.i0);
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
        int i = aee.w0;
        this.u0 = i;
        q28.f(i).b(this, q28.r4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q28.f(this.u0).n(this, q28.r4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        on9 on9Var;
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
        if (b != b2 && (on9Var = this.d) == this.b0) {
            this.v0 = true;
            on9Var.f();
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
        ep4 ep4Var = this.q0;
        eo0 c = go0Var.c(ep4Var, jo0Var, false);
        ep4Var.b = c;
        c.s(an.M(11.5f));
        ep4Var.b.r(an.M(5.0f));
    }

    public void setChatPreviewDelegate(hea heaVar) {
        this.m0 = heaVar;
    }

    public void setUiCallback(mp4 mp4Var) {
        this.s0 = mp4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.t0 = z;
    }

    @Override // ypd
    public final void updateColors() {
        try {
            ep4 ep4Var = this.q0;
            if (ep4Var != null) {
                ep4Var.updateColors();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
