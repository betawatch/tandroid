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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ek4 extends FrameLayout implements evb, nt7, sa4 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public vk4 E;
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
    public final wj4 T;
    public final xj4 U;
    public final ck4 V;
    public final zj4 W;
    public final dn0 a;
    public final bk4 a0;
    public final su b;
    public final zj4 b0;
    public final gab c;
    public final zj4 c0;
    public sd9 d;
    public final ArrayList d0;
    public mj4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final hw3 g0;
    public final SparseArray h;
    public final pj4 h0;
    public uj4 i0;
    public c4a j0;
    public final g96 k0;
    public final rj4 l0;
    public final co m0;
    public final ArrayList n;
    public final vj4 n0;
    public final zx3 o0;
    public dk4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public ek4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new dn0(0, this, j63.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new wj4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new hw3(this, (byte) 5);
        this.h0 = new pj4(this);
        this.m0 = new co((int[]) null);
        this.o0 = new zx3((Object) this, (byte) 26);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        jwb.h(lvb.d6, null, this);
        su suVar = new su((byte) 19, (Context) parentActivity, (Object) this);
        this.b = suVar;
        suVar.setOnItemClickListener(new g4d(this, (byte) 1));
        suVar.setOnItemLongClickListener(new qj4((Object) this, (byte) 0));
        g96 g96Var = new g96();
        this.k0 = g96Var;
        suVar.setLayoutManager(g96Var);
        rj4 rj4Var = new rj4((byte) 0, parentActivity, this);
        this.l0 = rj4Var;
        addView(rj4Var);
        addView(suVar);
        suVar.setSectionsType(2);
        suVar.setSkipDrawSection(true);
        suVar.setOnScrollListener(new sj4(this));
        vj4 vj4Var = new vj4(parentActivity);
        this.n0 = vj4Var;
        String u = ag6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(vj4Var.c, u)) {
            vj4Var.c = u;
            vj4Var.a.t(u, true, true);
        }
        addView(vj4Var, j0f.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new xj4(this);
        this.V = new ck4(this, getContext());
        this.W = new zj4(this, getContext(), 1);
        this.a0 = new bk4(this, getContext());
        this.b0 = new zj4(this, getContext(), 4);
        this.c0 = new zj4(this, getContext(), 2);
        gab gabVar = new gab(parentActivity, rj4Var, 1, null);
        this.c = gabVar;
        addView(gabVar);
        suVar.setEmptyView(gabVar);
        gabVar.setVisibility(8);
        a();
    }

    public static CharSequence b(e97 e97Var, boolean z) {
        return c(e97Var, z, 0, null);
    }

    public static CharSequence c(e97 e97Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        TLRPC.User user;
        TLRPC.TL_forumTopic f;
        TLRPC.TL_forumTopic f2;
        int i2;
        if (e97Var == null || (message = e97Var.k) == null) {
            return "";
        }
        if (e97.b4(message)) {
            t79 c = u79.f(e97Var.K1).c(e97.J1(e97Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (e97Var.r4()) {
            return e97Var.b1 ? ag6.M0(2131744856, null) : e97Var.U0 ? ag6.M0(2131744857, null) : ag6.M0(2131744858, null);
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
        TLRPC.Message message2 = e97Var.k;
        if (message2.saved_peer_id != null) {
            if (e97Var.Q1() >= 0) {
                user = kh7.s1(nic.t0).X1(Long.valueOf(e97Var.Q1()));
                M0 = null;
            } else if (e97Var.Q1() < 0) {
                M0 = kh7.s1(nic.t0).M0(Long.valueOf(-e97Var.Q1()));
                user = null;
                M02 = null;
            } else {
                user = null;
                M0 = null;
            }
            M02 = M0;
        } else {
            TLRPC.User X1 = message2.from_id.user_id != 0 ? kh7.s1(nic.t0).X1(Long.valueOf(e97Var.k.from_id.user_id)) : null;
            M0 = e97Var.k.from_id.chat_id != 0 ? kh7.s1(nic.t0).M0(Long.valueOf(e97Var.k.peer_id.chat_id)) : null;
            if (M0 == null) {
                M0 = e97Var.k.from_id.channel_id != 0 ? kh7.s1(nic.t0).M0(Long.valueOf(e97Var.k.peer_id.channel_id)) : null;
            }
            M02 = e97Var.k.peer_id.channel_id != 0 ? kh7.s1(nic.t0).M0(Long.valueOf(e97Var.k.peer_id.channel_id)) : null;
            if (M02 == null) {
                M02 = e97Var.k.peer_id.chat_id != 0 ? kh7.s1(nic.t0).M0(Long.valueOf(e97Var.k.peer_id.chat_id)) : null;
            }
            if (!ne2.V(M02) && !z) {
                M02 = null;
            }
            user = X1;
        }
        if (user != null) {
            if (M02 != null) {
                CharSequence charSequence2 = M02.title;
                if (ne2.c0(M02) && (f2 = kh7.s1(nic.t0).j4.f(M02.id, e97.c2(e97Var.K1, e97Var.k, true, false))) != null) {
                    charSequence2 = tr4.k(f2, null, null);
                }
                CharSequence m = ux3.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(ux3.m(bjc.k(user, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = ux3.m(bjc.r(user), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (M0 != null) {
            CharSequence charSequence3 = M0.title;
            if (ne2.c0(M0) && (f = kh7.s1(nic.t0).j4.f(M0.id, e97.c2(e97Var.K1, e97Var.k, true, false))) != null) {
                charSequence3 = tr4.k(f, null, null);
            }
            charSequence = ux3.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        float f = this.a.e;
        vj4 vj4Var = this.n0;
        vj4Var.setTranslationY((1.0f - f) * (-pl.M(24.0f)));
        vj4Var.setAlpha(f);
        vj4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.e7));
        hashSet.add(Integer.valueOf(lvb.f7));
        hashSet.add(Integer.valueOf(lvb.k7));
        hashSet.add(Integer.valueOf(lvb.T8));
        hashSet.add(Integer.valueOf(lvb.c9));
        hashSet.add(Integer.valueOf(lvb.d9));
        hashSet.add(Integer.valueOf(lvb.C9));
        hashSet.add(Integer.valueOf(lvb.B9));
        hashSet.add(Integer.valueOf(lvb.z9));
        hashSet.add(Integer.valueOf(lvb.A9));
        hashSet.add(Integer.valueOf(lvb.y9));
        hashSet.add(Integer.valueOf(lvb.x9));
        hashSet.add(Integer.valueOf(lvb.w9));
        hashSet.add(Integer.valueOf(lvb.v9));
        hashSet.add(Integer.valueOf(lvb.u9));
        hashSet.add(Integer.valueOf(lvb.t9));
        hashSet.add(Integer.valueOf(lvb.s9));
        hashSet.add(Integer.valueOf(lvb.q9));
        hashSet.add(Integer.valueOf(lvb.p9));
        hashSet.add(Integer.valueOf(lvb.j9));
        hashSet.add(Integer.valueOf(lvb.m9));
        hashSet.add(Integer.valueOf(lvb.g9));
        hashSet.add(Integer.valueOf(lvb.i9));
        hashSet.add(Integer.valueOf(lvb.Z8));
        hashSet.add(Integer.valueOf(lvb.X8));
        hashSet.add(Integer.valueOf(lvb.b9));
        hashSet.add(Integer.valueOf(lvb.a9));
        hashSet.add(Integer.valueOf(lvb.W8));
        hashSet.add(Integer.valueOf(lvb.V8));
        hashSet.add(Integer.valueOf(lvb.U8));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.Ai));
        hashSet.add(Integer.valueOf(lvb.Bi));
        hashSet.add(Integer.valueOf(lvb.K6));
        hashSet.add(Integer.valueOf(lvb.J6));
        hashSet.add(Integer.valueOf(lvb.z6));
        hashSet.add(Integer.valueOf(lvb.sj));
        hashSet.add(Integer.valueOf(lvb.zi));
        hashSet.add(Integer.valueOf(lvb.A6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (ne2.S(nic.t0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        sd9 sd9Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            e97 e97Var = (e97) arrayList2.get(i2);
            TLRPC.Message message = e97Var.k;
            String str = e97Var.Y;
            long B0 = e97.B0(message);
            if (B0 < 0) {
                i = (int) (-B0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (e97Var.f1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(e97Var.f1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(e97Var);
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
        if (!z || (sd9Var = this.d) == null) {
            return;
        }
        sd9Var.f();
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.n4) {
            su suVar = this.b;
            int childCount = suVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (suVar.getChildAt(i3) instanceof mh3) {
                    ((mh3) suVar.getChildAt(i3)).j0(0, true);
                }
                suVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, e97 e97Var, int i2) {
        String str;
        if (e97Var != null) {
            if (this.p0.A0()) {
                this.p0.n(e97Var, view, i2);
                return;
            }
            if (view instanceof mh3) {
                this.p0.i0(e97Var);
                return;
            }
            byte b = this.E.d;
            pj4 pj4Var = this.h0;
            ArrayList arrayList = this.f;
            e eVar = this.M;
            if (b == 0) {
                PhotoViewer.r0().T1(null, eVar, null);
                PhotoViewer.r0().n1(arrayList, i, 0L, 0L, 0L, pj4Var);
                this.S = PhotoViewer.r0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof qla) {
                    ((qla) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof vla) {
                    vla vlaVar = (vla) view;
                    TLRPC.Document F0 = e97Var.F0();
                    if (!vlaVar.H) {
                        if (vlaVar.G) {
                            ze4.H(k5.a(nic.t0).a).g(F0);
                            vlaVar.f(true);
                            return;
                        } else {
                            e97 message = vlaVar.getMessage();
                            message.P = true;
                            ze4.H(k5.a(nic.t0).a).Z(F0, message, 0, 0);
                            vlaVar.f(true);
                            return;
                        }
                    }
                    if (!e97Var.x()) {
                        pl.s2(e97Var, this.L, eVar);
                        return;
                    }
                    PhotoViewer.r0().T1(null, eVar, null);
                    int indexOf = arrayList.indexOf(e97Var);
                    if (indexOf >= 0) {
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(arrayList, indexOf, 0L, 0L, 0L, pj4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    } else {
                        ArrayList u = tg4.u(e97Var);
                        PhotoViewer.r0().T1(null, eVar, null);
                        PhotoViewer.r0().n1(u, 0, 0L, 0L, 0L, pj4Var);
                        this.S = PhotoViewer.r0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = e97Var.k.media;
                    TLRPC.WebPage webPage = messageMedia != null ? messageMedia.webpage : null;
                    if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                        str = null;
                    } else {
                        if (webPage.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.H1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.H1.O().k(e97Var) == null) {
                                eVar.createArticleViewer(false).L(e97Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = webPage.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            nx3.D0(this.M, e97Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                            return;
                        }
                        str = webPage.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((yla) view).F;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    ef4.g(e, true);
                }
            }
        }
    }

    public final void f(e97 e97Var, View view, int i) {
        if (!this.p0.A0()) {
            this.p0.j();
        }
        if (this.p0.A0()) {
            this.p0.n(e97Var, view, i);
        }
    }

    public final void g(String str) {
        if (pl.F3(str)) {
            rj.n0(this.M, str, true, true);
        } else {
            l11.u(this.L, str);
        }
    }

    public ArrayList<lwb> getThemeDescriptions() {
        ArrayList<lwb> arrayList = new ArrayList<>();
        arrayList.add(new lwb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.h5));
        arrayList.add(new lwb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.a7));
        int i = lvb.i7;
        su suVar = this.b;
        arrayList.add(new lwb(suVar, TLObject.FLAG_13, new Class[]{vla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i));
        int i2 = lvb.k7;
        arrayList.add(new lwb(suVar, TLObject.FLAG_14, new Class[]{vla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(suVar, 8, new Class[]{vla.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (kwb) null, lvb.qj));
        arrayList.add(new lwb(suVar, 0, new Class[]{ff6.class}, new String[]{"progressBar"}, (Drawable[]) null, (kwb) null, lvb.h6));
        arrayList.add(new lwb(suVar, TLObject.FLAG_13, new Class[]{qla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(suVar, TLObject.FLAG_14, new Class[]{qla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(suVar, TLObject.FLAG_13, new Class[]{yla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(suVar, TLObject.FLAG_14, new Class[]{yla.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i2));
        gab gabVar = this.c;
        arrayList.add(new lwb(gabVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.G6));
        arrayList.add(new lwb(gabVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.y6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Runnable, mj4] */
    public final void h(final long j, final long j2, final long j3, final long j4, final vk4 vk4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (vk4Var == null ? (byte) -1 : vk4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.E = vk4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        mj4 mj4Var = this.e;
        if (mj4Var != null) {
            pl.r(mj4Var);
        }
        hw3 hw3Var = this.g0;
        pl.r(hw3Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.e0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.d0;
        gab gabVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (vk4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.N = true;
            gabVar.setVisibility(0);
            sd9 sd9Var = this.d;
            if (sd9Var != null) {
                sd9Var.f();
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
        sd9 sd9Var2 = this.d;
        if (sd9Var2 != null) {
            sd9Var2.f();
        }
        if (!z5) {
            hw3Var.run();
            gabVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            uj4 uj4Var = this.i0;
            if (uj4Var != null) {
                ((wi3) uj4Var).i(false, null, null, false);
            }
        }
        final int i = this.Q + 1;
        this.Q = i;
        final int i2 = nic.t0;
        ?? r0 = new Runnable() { // from class: mj4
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
                final ek4 ek4Var = ek4.this;
                ArrayList arrayList5 = ek4Var.f;
                final long j7 = j;
                long j8 = j2;
                String str5 = str2;
                final vk4 vk4Var2 = vk4Var;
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
                        ak7.a0(i7).N0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i5;
                    tL_messages_searchGlobal2.q = str5;
                    tL_messages_searchGlobal2.filter = vk4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : vk4Var2.e;
                    tL_messages_searchGlobal2.community = kh7.s1(i3).h1(j8);
                    if (j6 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j6 / 1000);
                    }
                    if (j5 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z6 && str5.equals(ek4Var.x) && !arrayList5.isEmpty()) {
                        e97 e97Var = (e97) a10.g(i6, arrayList5);
                        tL_messages_searchGlobal2.offset_id = e97Var.f1();
                        tL_messages_searchGlobal2.offset_rate = ek4Var.w;
                        tL_messages_searchGlobal2.offset_peer = kh7.s1(i3).j1(e97.C1(e97Var.k.peer_id));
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
                    tL_messages_search.filter = vk4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : vk4Var2.e;
                    tL_messages_search.peer = kh7.s1(k5.a(i7).a).j1(j7);
                    if (j9 > 0) {
                        tL_messages_search.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        tL_messages_search.max_date = (int) (j10 / 1000);
                    }
                    if (z6) {
                        str5 = str5;
                        if (str5.equals(ek4Var.x) && !arrayList5.isEmpty()) {
                            tL_messages_search.offset_id = ((e97) a10.g(1, arrayList5)).f1();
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
                ek4Var.x = str5;
                ek4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                xk4.H1(ek4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i8 = i;
                final String str6 = str5;
                final int i9 = i3;
                final long j11 = j6;
                connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new yjc() { // from class: nj4
                    @Override // yjc
                    public final void a(Object obj, Object obj2) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i10 = i9;
                        final String str7 = str6;
                        if (tL_error == null) {
                            int size = messages_messages.messages.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                e97 e97Var2 = new e97(i10, messages_messages.messages.get(i11), false, true);
                                e97Var2.L5(str7, true);
                                arrayList10.add(e97Var2);
                            }
                        }
                        final ek4 ek4Var2 = ek4.this;
                        final int i12 = i8;
                        final boolean z8 = z6;
                        final vk4 vk4Var3 = vk4Var2;
                        final long j12 = j7;
                        final long j13 = j11;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        pl.e3(new Runnable() { // from class: oj4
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
                                uj4 uj4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                ek4 ek4Var3 = ek4.this;
                                xj4 xj4Var = ek4Var3.U;
                                ck4 ck4Var = ek4Var3.V;
                                ArrayList arrayList15 = ek4Var3.n;
                                SparseArray sparseArray2 = ek4Var3.h;
                                ArrayList arrayList16 = ek4Var3.e0;
                                HashMap hashMap = ek4Var3.r;
                                ArrayList arrayList17 = ek4Var3.d0;
                                ArrayList arrayList18 = ek4Var3.f;
                                su suVar2 = ek4Var3.b;
                                gab gabVar2 = ek4Var3.c;
                                if (i12 != ek4Var3.Q) {
                                    return;
                                }
                                ek4Var3.N = false;
                                if (tL_error != null) {
                                    ywa ywaVar = gabVar2.d;
                                    ya6 ya6Var = gabVar2.e;
                                    ywaVar.setText(ag6.M0(2131745472, null));
                                    ya6Var.setVisibility(0);
                                    ya6Var.setText(ag6.M0(2131745479, null));
                                    gabVar2.e(false, true);
                                    return;
                                }
                                gabVar2.e(false, true);
                                ywa ywaVar2 = gabVar2.d;
                                ya6 ya6Var2 = gabVar2.e;
                                TLRPC.messages_Messages messages_messages2 = messages_messages;
                                ek4Var3.w = messages_messages2.next_rate;
                                int i14 = i10;
                                ak7.a0(i14).o1(messages_messages2.users, messages_messages2.chats, true, true);
                                kh7.s1(i14).k4(messages_messages2.users, false);
                                kh7.s1(i14).d4(messages_messages2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                ek4Var3.P = messages_messages2.count;
                                String str9 = str7;
                                ek4Var3.R = str9;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    boolean z10 = z9;
                                    e97 e97Var3 = (e97) arrayList19.get(i15);
                                    ArrayList arrayList20 = arrayList19;
                                    String str10 = e97Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str10);
                                    int i16 = i15;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str10, arrayList13);
                                        arrayList15.add(str10);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(e97Var3);
                                    arrayList18.add(e97Var3);
                                    sparseArray2.put(e97Var3.f1(), e97Var3);
                                    if (PhotoViewer.r0().V0()) {
                                        PhotoViewer r02 = PhotoViewer.r0();
                                        int i17 = ek4Var3.S;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = r02.X6;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = r02.Y6;
                                        if (i17 == r02.c) {
                                            if (sparseArrayArr[0].indexOfKey(e97Var3.f1()) < 0) {
                                                if (r02.P5) {
                                                    arrayList22.add(e97Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, e97Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(e97Var3.f1(), e97Var3);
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
                                if (arrayList18.size() > ek4Var3.P) {
                                    ek4Var3.P = arrayList18.size();
                                }
                                ek4Var3.O = arrayList18.size() >= ek4Var3.P;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                vk4 vk4Var4 = vk4Var3;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str8 = str9;
                                } else if (vk4Var4 != null) {
                                    if (TextUtils.isEmpty(ek4Var3.R)) {
                                        str8 = str9;
                                        if (j12 == 0 && j13 == 0) {
                                            ywaVar2.setText(ag6.M0(2131745473, null));
                                            byte b2 = vk4Var4.d;
                                            String M0 = b2 == 1 ? ag6.M0(2131745478, null) : b2 == 0 ? ag6.M0(2131745476, null) : b2 == 2 ? ag6.M0(2131745477, null) : b2 == 3 ? ag6.M0(2131745475, null) : ag6.M0(2131745474, null);
                                            ya6Var2.setVisibility(0);
                                            ya6Var2.setText(M0);
                                        }
                                    } else {
                                        str8 = str9;
                                    }
                                    ywaVar2.setText(ag6.M0(2131745472, null));
                                    ya6Var2.setVisibility(0);
                                    ya6Var2.setText(ag6.M0(2131745479, null));
                                } else {
                                    str8 = str9;
                                    ywaVar2.setText(ag6.M0(2131745472, null));
                                    ya6Var2.setVisibility(8);
                                }
                                if (vk4Var4 != null) {
                                    byte b3 = vk4Var4.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            ek4Var3.d = ek4Var3.W;
                                        } else if (b3 == 2) {
                                            ek4Var3.d = ek4Var3.a0;
                                        } else if (b3 == 3) {
                                            ek4Var3.d = ek4Var3.b0;
                                        } else if (b3 == 5) {
                                            ek4Var3.d = ek4Var3.c0;
                                        }
                                    } else if (TextUtils.isEmpty(ek4Var3.R)) {
                                        ek4Var3.d = ck4Var;
                                    } else {
                                        ek4Var3.d = xj4Var;
                                    }
                                } else {
                                    ek4Var3.d = xj4Var;
                                }
                                yd9 adapter = suVar2.getAdapter();
                                sd9 sd9Var3 = ek4Var3.d;
                                if (adapter != sd9Var3) {
                                    suVar2.setAdapter(sd9Var3);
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
                                    if (str8 != null && str8.length() >= 3 && (ag6.M0(2131745573, null).toLowerCase().startsWith(str8) || "saved messages".startsWith(str8))) {
                                        for (int i18 = 0; i18 < arrayList17.size(); i18++) {
                                            if (!(arrayList17.get(i18) instanceof TLRPC.User) || nic.h(nic.t0).f().id != ((TLRPC.User) arrayList17.get(i18)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, nic.h(nic.t0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        ek4Var3.f0 = r12;
                                        if (str8 != null || str8.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (ag6.M0(2131754135, null).toLowerCase().startsWith(str8) || "archive".startsWith(str8)) {
                                                ek4Var3.f0 = true;
                                            }
                                        }
                                        uj4Var2 = ek4Var3.i0;
                                        i13 = r12;
                                        if (uj4Var2 != null) {
                                            ((wi3) uj4Var2).i(TextUtils.isEmpty(ek4Var3.R), arrayList17, arrayList16, ek4Var3.f0);
                                            i13 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    ek4Var3.f0 = r12;
                                    if (str8 != null) {
                                    }
                                    view = null;
                                    uj4Var2 = ek4Var3.i0;
                                    i13 = r12;
                                    if (uj4Var2 != null) {
                                    }
                                }
                                int i19 = -1;
                                View view2 = view;
                                for (int i20 = i13; i20 < size2; i20++) {
                                    View childAt = suVar2.getChildAt(i20);
                                    if (childAt instanceof vn4) {
                                        i19 = RecyclerView.S(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    suVar2.removeView(view2);
                                }
                                if ((ek4Var3.l0.getVisibility() == 0 && suVar2.getChildCount() == 0) || (suVar2.getAdapter() != ck4Var && view2 != null)) {
                                    ek4Var3.getViewTreeObserver().addOnPreDrawListener(new z42(ek4Var3, (vn4) view2, i19, b));
                                }
                                ek4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        pl.f3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        rj4 rj4Var = this.l0;
        if (vk4Var == null) {
            rj4Var.setViewType(1);
            return;
        }
        byte b = vk4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.J)) {
                rj4Var.setViewType(2);
                return;
            } else {
                rj4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            rj4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            rj4Var.setViewType(4);
        } else if (b == 2) {
            rj4Var.setViewType(5);
        }
    }

    public final void i(uj4 uj4Var, boolean z) {
        this.i0 = uj4Var;
        if (!z || uj4Var == null) {
            return;
        }
        ArrayList arrayList = this.d0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((wi3) uj4Var).i(false, arrayList, this.e0, this.f0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        su suVar = this.b;
        if (z) {
            suVar.w1(0, i, 0, i2);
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
        int i = nic.t0;
        this.r0 = i;
        rt7.f(i).b(this, rt7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.r0).n(this, rt7.n4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        sd9 sd9Var;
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
        if (b != b2 && (sd9Var = this.d) == this.V) {
            this.s0 = true;
            sd9Var.f();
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
        vj4 vj4Var = this.n0;
        hm0 c = jm0Var.c(vj4Var, mm0Var, false);
        vj4Var.b = c;
        c.s(pl.M(11.5f));
        vj4Var.b.r(pl.M(5.0f));
    }

    public void setChatPreviewDelegate(c4a c4aVar) {
        this.j0 = c4aVar;
    }

    public void setUiCallback(dk4 dk4Var) {
        this.p0 = dk4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override // evb
    public final void updateColors() {
        try {
            vj4 vj4Var = this.n0;
            if (vj4Var != null) {
                vj4Var.updateColors();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // sa4
    public final void J(float f, int i) {
    }
}
