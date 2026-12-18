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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class po4 extends FrameLayout implements c6c, r18, df4 {
    public static final SpannableStringBuilder[] w0 = new SpannableStringBuilder[3];
    public hp4 H;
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
    public final ho4 W;
    public final fo0 a;
    public final io4 a0;
    public final ev b;
    public final no4 b0;
    public final rkb c;
    public final ko4 c0;
    public an9 d;
    public final mo4 d0;
    public yn4 e;
    public final ko4 e0;
    public final ArrayList f;
    public final ko4 f0;
    public final ArrayList g0;
    public final SparseArray h;
    public final ArrayList h0;
    public boolean i0;
    public final rz3 j0;
    public final bo4 k0;
    public fo4 l0;
    public zda m0;
    public final ArrayList n;
    public final ug6 n0;
    public final co4 o0;
    public final ro p0;
    public final go4 q0;
    public final HashMap r;
    public final b24 r0;
    public byte s;
    public oo4 s0;
    public boolean t0;
    public int u0;
    public boolean v0;
    public int w;
    public String x;
    public String y;

    public po4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new fo0(0, this, i83.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.W = new ho4(0, 0L);
        this.g0 = new ArrayList();
        this.h0 = new ArrayList();
        this.j0 = new rz3(this, (byte) 5);
        this.k0 = new bo4(this);
        this.p0 = new ro((int[]) null);
        this.r0 = new b24((Object) this, (byte) 26);
        this.P = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.O = parentActivity;
        m7c.h(j6c.X5, null, this);
        ev evVar = new ev((byte) 19, (Context) parentActivity, (Object) this);
        this.b = evVar;
        evVar.setOnItemClickListener(new t(this, (byte) 29));
        evVar.setOnItemLongClickListener(new ah3(this));
        ug6 ug6Var = new ug6();
        this.n0 = ug6Var;
        evVar.setLayoutManager(ug6Var);
        co4 co4Var = new co4((byte) 0, parentActivity, this);
        this.o0 = co4Var;
        addView(co4Var);
        addView(evVar);
        evVar.setSectionsType(2);
        evVar.setSkipDrawSection(true);
        evVar.setOnScrollListener(new do4(this));
        go4 go4Var = new go4(parentActivity);
        this.q0 = go4Var;
        String u = on6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(go4Var.c, u)) {
            go4Var.c = u;
            go4Var.a.t(u, true, true);
        }
        addView(go4Var, zdf.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.a0 = new io4(this);
        this.b0 = new no4(this, getContext());
        this.c0 = new ko4(this, getContext(), 1);
        this.d0 = new mo4(this, getContext());
        this.e0 = new ko4(this, getContext(), 4);
        this.f0 = new ko4(this, getContext(), 2);
        rkb rkbVar = new rkb(parentActivity, co4Var, 1, null);
        this.c = rkbVar;
        addView(rkbVar);
        evVar.setEmptyView(rkbVar);
        rkbVar.setVisibility(8);
        a();
    }

    public static CharSequence b(ug7 ug7Var, boolean z) {
        return c(ug7Var, z, 0, null);
    }

    public static CharSequence c(ug7 ug7Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.Chat M0;
        TLRPC.Chat M02;
        TLRPC.User user;
        TLRPC.TL_forumTopic f;
        TLRPC.TL_forumTopic f2;
        int i2;
        if (ug7Var == null || (message = ug7Var.k) == null) {
            return "";
        }
        if (ug7.f4(message)) {
            ah9 c = bh9.f(ug7Var.K1).c(ug7.J1(ug7Var.k));
            return c != null ? c.b : "";
        }
        CharSequence charSequence = null;
        if (ug7Var.v4()) {
            return ug7Var.b1 ? on6.M0(2131744782, null) : ug7Var.U0 ? on6.M0(2131744783, null) : on6.M0(2131744784, null);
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
            mq2 mq2Var = new mq2(i == 0 ? 2 : 1, a.b.getDrawable(i2).mutate());
            if (i == 1 || i == 2) {
                mq2Var.L = 0.85f;
            }
            SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
            spannableStringBuilder.setSpan(mq2Var, 0, spannableStringBuilder.length(), 0);
        }
        TLRPC.Message message2 = ug7Var.k;
        if (message2.saved_peer_id != null) {
            if (ug7Var.S1() >= 0) {
                user = ep7.s1(ztc.w0).X1(Long.valueOf(ug7Var.S1()));
                M0 = null;
            } else if (ug7Var.S1() < 0) {
                M0 = ep7.s1(ztc.w0).M0(Long.valueOf(-ug7Var.S1()));
                user = null;
                M02 = null;
            } else {
                user = null;
                M0 = null;
            }
            M02 = M0;
        } else {
            TLRPC.User X1 = message2.from_id.user_id != 0 ? ep7.s1(ztc.w0).X1(Long.valueOf(ug7Var.k.from_id.user_id)) : null;
            M0 = ug7Var.k.from_id.chat_id != 0 ? ep7.s1(ztc.w0).M0(Long.valueOf(ug7Var.k.peer_id.chat_id)) : null;
            if (M0 == null) {
                M0 = ug7Var.k.from_id.channel_id != 0 ? ep7.s1(ztc.w0).M0(Long.valueOf(ug7Var.k.peer_id.channel_id)) : null;
            }
            M02 = ug7Var.k.peer_id.channel_id != 0 ? ep7.s1(ztc.w0).M0(Long.valueOf(ug7Var.k.peer_id.channel_id)) : null;
            if (M02 == null) {
                M02 = ug7Var.k.peer_id.chat_id != 0 ? ep7.s1(ztc.w0).M0(Long.valueOf(ug7Var.k.peer_id.chat_id)) : null;
            }
            if (!dg2.V(M02) && !z) {
                M02 = null;
            }
            user = X1;
        }
        if (user != null) {
            if (M02 != null) {
                CharSequence charSequence2 = M02.title;
                if (dg2.c0(M02) && (f2 = ep7.s1(ztc.w0).m4.f(M02.id, ug7.e2(ug7Var.K1, ug7Var.k, true, false))) != null) {
                    charSequence2 = lw4.j(f2, null, null);
                }
                CharSequence m = m14.m(charSequence2, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(m14.m(muc.k(user, true), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                charSequence = spannableStringBuilder2;
            } else {
                charSequence = m14.m(muc.r(user), textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
            }
        } else if (M0 != null) {
            CharSequence charSequence3 = M0.title;
            if (dg2.c0(M0) && (f = ep7.s1(ztc.w0).m4.f(M0.id, ug7.e2(ug7Var.K1, ug7Var.k, true, false))) != null) {
                charSequence3 = lw4.j(f, null, null);
            }
            charSequence = m14.m(charSequence3, textPaint == null ? null : textPaint.getFontMetricsInt(), false, null, 0);
        }
        return charSequence != null ? charSequence : "";
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 0) {
            a();
        }
    }

    public final void a() {
        float f = this.a.e;
        go4 go4Var = this.q0;
        go4Var.setTranslationY((1.0f - f) * (-cm.M(24.0f)));
        go4Var.setAlpha(f);
        go4Var.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.Y6));
        hashSet.add(Integer.valueOf(j6c.Z6));
        hashSet.add(Integer.valueOf(j6c.e7));
        hashSet.add(Integer.valueOf(j6c.N8));
        hashSet.add(Integer.valueOf(j6c.W8));
        hashSet.add(Integer.valueOf(j6c.X8));
        hashSet.add(Integer.valueOf(j6c.w9));
        hashSet.add(Integer.valueOf(j6c.v9));
        hashSet.add(Integer.valueOf(j6c.t9));
        hashSet.add(Integer.valueOf(j6c.u9));
        hashSet.add(Integer.valueOf(j6c.s9));
        hashSet.add(Integer.valueOf(j6c.r9));
        hashSet.add(Integer.valueOf(j6c.q9));
        hashSet.add(Integer.valueOf(j6c.p9));
        hashSet.add(Integer.valueOf(j6c.o9));
        hashSet.add(Integer.valueOf(j6c.n9));
        hashSet.add(Integer.valueOf(j6c.m9));
        hashSet.add(Integer.valueOf(j6c.k9));
        hashSet.add(Integer.valueOf(j6c.j9));
        hashSet.add(Integer.valueOf(j6c.d9));
        hashSet.add(Integer.valueOf(j6c.g9));
        hashSet.add(Integer.valueOf(j6c.a9));
        hashSet.add(Integer.valueOf(j6c.c9));
        hashSet.add(Integer.valueOf(j6c.T8));
        hashSet.add(Integer.valueOf(j6c.R8));
        hashSet.add(Integer.valueOf(j6c.V8));
        hashSet.add(Integer.valueOf(j6c.U8));
        hashSet.add(Integer.valueOf(j6c.Q8));
        hashSet.add(Integer.valueOf(j6c.P8));
        hashSet.add(Integer.valueOf(j6c.O8));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.si));
        hashSet.add(Integer.valueOf(j6c.ti));
        hashSet.add(Integer.valueOf(j6c.E6));
        hashSet.add(Integer.valueOf(j6c.D6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.kj));
        hashSet.add(Integer.valueOf(j6c.ri));
        hashSet.add(Integer.valueOf(j6c.u6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0028, code lost:
    
        if (dg2.S(ztc.w0, r5) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(ArrayList arrayList, long j) {
        an9 an9Var;
        int i;
        int i2 = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList2 = this.f;
            if (i2 >= arrayList2.size()) {
                break;
            }
            ug7 ug7Var = (ug7) arrayList2.get(i2);
            TLRPC.Message message = ug7Var.k;
            String str = ug7Var.Y;
            long B0 = ug7.B0(message);
            if (B0 < 0) {
                i = (int) (-B0);
            }
            i = 0;
            if (i == j) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    if (ug7Var.f1() == ((Integer) arrayList.get(i3)).intValue()) {
                        arrayList2.remove(i2);
                        this.h.remove(ug7Var.f1());
                        HashMap hashMap = this.r;
                        ArrayList arrayList3 = (ArrayList) hashMap.get(str);
                        arrayList3.remove(ug7Var);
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
        if (!z || (an9Var = this.d) == null) {
            return;
        }
        an9Var.f();
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
            ev evVar = this.b;
            int childCount = evVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (evVar.getChildAt(i3) instanceof yk3) {
                    ((yk3) evVar.getChildAt(i3)).h0(0, true);
                }
                evVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, ug7 ug7Var, int i2) {
        String str;
        if (ug7Var != null) {
            if (this.s0.k()) {
                this.s0.g(ug7Var, view, i2);
                return;
            }
            if (view instanceof yk3) {
                this.s0.h(ug7Var);
                return;
            }
            byte b = this.H.d;
            bo4 bo4Var = this.k0;
            ArrayList arrayList = this.f;
            e eVar = this.P;
            if (b == 0) {
                PhotoViewer.q0().T1(null, eVar, null);
                PhotoViewer.q0().n1(arrayList, i, 0L, 0L, 0L, bo4Var);
                this.V = PhotoViewer.q0().c;
                return;
            }
            if (b == 3 || b == 5) {
                if (view instanceof fwa) {
                    ((fwa) view).a();
                    return;
                }
                return;
            }
            if (b == 1) {
                if (view instanceof jwa) {
                    jwa jwaVar = (jwa) view;
                    TLRPC.Document F0 = ug7Var.F0();
                    if (!jwaVar.K) {
                        if (jwaVar.J) {
                            kj4.H(k5.a(ztc.w0).a).g(F0);
                            jwaVar.f(true);
                            return;
                        } else {
                            ug7 message = jwaVar.getMessage();
                            message.P = true;
                            kj4.H(k5.a(ztc.w0).a).Z(F0, message, 0, 0);
                            jwaVar.f(true);
                            return;
                        }
                    }
                    if (!ug7Var.x()) {
                        cm.t2(ug7Var, this.O, eVar);
                        return;
                    }
                    PhotoViewer.q0().T1(null, eVar, null);
                    int indexOf = arrayList.indexOf(ug7Var);
                    if (indexOf >= 0) {
                        PhotoViewer.q0().T1(null, eVar, null);
                        PhotoViewer.q0().n1(arrayList, indexOf, 0L, 0L, 0L, bo4Var);
                        this.V = PhotoViewer.q0().c;
                        return;
                    } else {
                        ArrayList r = ny6.r(ug7Var);
                        PhotoViewer.q0().T1(null, eVar, null);
                        PhotoViewer.q0().n1(r, 0, 0L, 0L, 0L, bo4Var);
                        this.V = PhotoViewer.q0().c;
                        return;
                    }
                }
                return;
            }
            if (b == 2) {
                try {
                    TLRPC.MessageMedia messageMedia = ug7Var.k.media;
                    TLRPC.WebPage webPage = messageMedia != null ? messageMedia.webpage : null;
                    if (webPage == null || (webPage instanceof TLRPC.TL_webPageEmpty)) {
                        str = null;
                    } else {
                        if (webPage.cached_page != null) {
                            LaunchActivity launchActivity = LaunchActivity.L1;
                            if (launchActivity == null || launchActivity.O() == null || LaunchActivity.L1.O().k(ug7Var) == null) {
                                eVar.createArticleViewer(false).L(ug7Var, null, null, null);
                                return;
                            }
                            return;
                        }
                        String str2 = webPage.embed_url;
                        if (str2 != null && str2.length() != 0) {
                            f14.D0(this.P, ug7Var, this.k0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                            return;
                        }
                        str = webPage.url;
                    }
                    if (str == null) {
                        ArrayList arrayList2 = ((mwa) view).I;
                        str = arrayList2.size() > 0 ? ((CharSequence) arrayList2.get(0)).toString() : null;
                    }
                    if (str != null) {
                        g(str);
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
    }

    public final void f(ug7 ug7Var, View view, int i) {
        if (!this.s0.k()) {
            this.s0.c();
        }
        if (this.s0.k()) {
            this.s0.g(ug7Var, view, i);
        }
    }

    public final void g(String str) {
        if (cm.G3(str)) {
            ek.n0(this.P, str, true, true);
        } else {
            l21.u(this.O, str);
        }
    }

    public ArrayList<o7c> getThemeDescriptions() {
        ArrayList<o7c> arrayList = new ArrayList<>();
        arrayList.add(new o7c(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.b5));
        arrayList.add(new o7c(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.U6));
        int i = j6c.c7;
        ev evVar = this.b;
        arrayList.add(new o7c(evVar, TLObject.FLAG_13, new Class[]{jwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i));
        int i2 = j6c.e7;
        arrayList.add(new o7c(evVar, TLObject.FLAG_14, new Class[]{jwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(evVar, 8, new Class[]{jwa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (n7c) null, j6c.ij));
        arrayList.add(new o7c(evVar, 0, new Class[]{tm6.class}, new String[]{"progressBar"}, (Drawable[]) null, (n7c) null, j6c.b6));
        arrayList.add(new o7c(evVar, TLObject.FLAG_13, new Class[]{fwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(evVar, TLObject.FLAG_14, new Class[]{fwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(evVar, TLObject.FLAG_13, new Class[]{mwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(evVar, TLObject.FLAG_14, new Class[]{mwa.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        rkb rkbVar = this.c;
        arrayList.add(new o7c(rkbVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.A6));
        arrayList.add(new o7c(rkbVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.s6));
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Runnable, yn4] */
    public final void h(final long j, final long j2, final long j3, final long j4, final hp4 hp4Var, final boolean z, String str, boolean z2) {
        ArrayList arrayList;
        final String str2 = str == null ? "" : str;
        Locale locale = Locale.ENGLISH;
        final String str3 = j + j2 + j3 + j4 + ((int) (hp4Var == null ? (byte) -1 : hp4Var.d)) + str2 + z;
        String str4 = this.y;
        boolean z3 = str4 != null && str4.equals(str3);
        boolean z4 = !z3 && z2;
        this.H = hp4Var;
        this.I = j;
        this.J = j2;
        this.L = j3;
        this.K = j4;
        this.M = str2;
        this.N = z;
        yn4 yn4Var = this.e;
        if (yn4Var != null) {
            cm.r(yn4Var);
        }
        rz3 rz3Var = this.j0;
        cm.r(rz3Var);
        if (z3 && z2) {
            return;
        }
        ArrayList arrayList2 = this.h0;
        final boolean z5 = z3;
        ArrayList arrayList3 = this.g0;
        rkb rkbVar = this.c;
        ArrayList arrayList4 = this.f;
        if (z4 || (hp4Var == null && j2 == 0 && j == 0 && j3 == 0 && j4 == 0)) {
            arrayList4.clear();
            this.n.clear();
            this.r.clear();
            this.Q = true;
            rkbVar.setVisibility(0);
            an9 an9Var = this.d;
            if (an9Var != null) {
                an9Var.f();
            }
            this.T++;
            ev evVar = this.b;
            if (evVar.getPinnedHeader() != null) {
                arrayList = arrayList4;
                evVar.getPinnedHeader().setAlpha(0.0f);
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
        an9 an9Var2 = this.d;
        if (an9Var2 != null) {
            an9Var2.f();
        }
        if (!z5) {
            rz3Var.run();
            rkbVar.e(true, !z2);
        }
        if (TextUtils.isEmpty(str2)) {
            arrayList2.clear();
            arrayList3.clear();
            fo4 fo4Var = this.l0;
            if (fo4Var != null) {
                ((hm3) fo4Var).i(false, null, null, false);
            }
        }
        final int i = this.T + 1;
        this.T = i;
        final int i2 = ztc.w0;
        ?? r0 = new Runnable() { // from class: yn4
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
                final po4 po4Var = po4.this;
                ArrayList arrayList5 = po4Var.f;
                final long j7 = j;
                long j8 = j2;
                String str5 = str2;
                final hp4 hp4Var2 = hp4Var;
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
                        sr7.a0(i7).P0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                        i4 = z7 ? 1 : 0;
                        arrayList6 = arrayList7;
                    }
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                    tL_messages_searchGlobal2.limit = i5;
                    tL_messages_searchGlobal2.q = str5;
                    tL_messages_searchGlobal2.filter = hp4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : hp4Var2.e;
                    tL_messages_searchGlobal2.community = ep7.s1(i3).h1(j8);
                    if (j6 > 0) {
                        tL_messages_searchGlobal2.min_date = (int) (j6 / 1000);
                    }
                    if (j5 > 0) {
                        tL_messages_searchGlobal2.max_date = (int) (j5 / 1000);
                    }
                    if (z6 && str5.equals(po4Var.x) && !arrayList5.isEmpty()) {
                        ug7 ug7Var = (ug7) y40.g(i6, arrayList5);
                        tL_messages_searchGlobal2.offset_id = ug7Var.f1();
                        tL_messages_searchGlobal2.offset_rate = po4Var.w;
                        tL_messages_searchGlobal2.offset_peer = ep7.s1(i3).j1(ug7.C1(ug7Var.k.peer_id));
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
                    tL_messages_search.filter = hp4Var2 == null ? new TLRPC.TL_inputMessagesFilterEmpty() : hp4Var2.e;
                    tL_messages_search.peer = ep7.s1(k5.a(i7).a).j1(j7);
                    if (j9 > 0) {
                        tL_messages_search.min_date = (int) (j9 / 1000);
                    }
                    if (j10 > 0) {
                        tL_messages_search.max_date = (int) (j10 / 1000);
                    }
                    if (z6) {
                        str5 = str5;
                        if (str5.equals(po4Var.x) && !arrayList5.isEmpty()) {
                            tL_messages_search.offset_id = ((ug7) y40.g(1, arrayList5)).f1();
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
                po4Var.x = str5;
                po4Var.y = str3;
                final ArrayList arrayList9 = new ArrayList();
                jp4.I1(po4Var.x, arrayList9);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i8 = i;
                final String str6 = str5;
                final int i9 = i3;
                final long j11 = j6;
                connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new rvc() { // from class: zn4
                    @Override // rvc
                    public final void a(Object obj, Object obj2) {
                        final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                        final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        final ArrayList arrayList10 = new ArrayList();
                        final int i10 = i9;
                        final String str7 = str6;
                        if (tL_error == null) {
                            int size = messages_messages.messages.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                ug7 ug7Var2 = new ug7(i10, messages_messages.messages.get(i11), false, true);
                                ug7Var2.R5(str7, true);
                                arrayList10.add(ug7Var2);
                            }
                        }
                        final po4 po4Var2 = po4.this;
                        final int i12 = i8;
                        final boolean z8 = z6;
                        final hp4 hp4Var3 = hp4Var2;
                        final long j12 = j7;
                        final long j13 = j11;
                        final ArrayList arrayList11 = arrayList8;
                        final ArrayList arrayList12 = arrayList9;
                        cm.f3(new Runnable() { // from class: ao4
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
                                fo4 fo4Var2;
                                ArrayList arrayList13;
                                ArrayList arrayList14;
                                SparseArray sparseArray;
                                ?? r16;
                                char c;
                                po4 po4Var3 = po4.this;
                                io4 io4Var = po4Var3.a0;
                                no4 no4Var = po4Var3.b0;
                                ArrayList arrayList15 = po4Var3.n;
                                SparseArray sparseArray2 = po4Var3.h;
                                ArrayList arrayList16 = po4Var3.h0;
                                HashMap hashMap = po4Var3.r;
                                ArrayList arrayList17 = po4Var3.g0;
                                ArrayList arrayList18 = po4Var3.f;
                                ev evVar2 = po4Var3.b;
                                rkb rkbVar2 = po4Var3.c;
                                if (i12 != po4Var3.T) {
                                    return;
                                }
                                po4Var3.Q = false;
                                if (tL_error != null) {
                                    h7b h7bVar = rkbVar2.d;
                                    mi6 mi6Var = rkbVar2.e;
                                    h7bVar.setText(on6.M0(2131745404, null));
                                    mi6Var.setVisibility(0);
                                    mi6Var.setText(on6.M0(2131745411, null));
                                    rkbVar2.e(false, true);
                                    return;
                                }
                                rkbVar2.e(false, true);
                                h7b h7bVar2 = rkbVar2.d;
                                mi6 mi6Var2 = rkbVar2.e;
                                TLRPC.messages_Messages messages_messages2 = messages_messages;
                                po4Var3.w = messages_messages2.next_rate;
                                int i14 = i10;
                                sr7.a0(i14).q1(messages_messages2.users, messages_messages2.chats, true, true);
                                ep7.s1(i14).k4(messages_messages2.users, false);
                                ep7.s1(i14).d4(messages_messages2.chats, false);
                                boolean z9 = z8;
                                if (!z9) {
                                    arrayList18.clear();
                                    sparseArray2.clear();
                                    arrayList15.clear();
                                    hashMap.clear();
                                }
                                po4Var3.S = messages_messages2.count;
                                String str9 = str7;
                                po4Var3.U = str9;
                                ArrayList arrayList19 = arrayList10;
                                int size2 = arrayList19.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    boolean z10 = z9;
                                    ug7 ug7Var3 = (ug7) arrayList19.get(i15);
                                    ArrayList arrayList20 = arrayList19;
                                    String str10 = ug7Var3.Y;
                                    ArrayList arrayList21 = (ArrayList) hashMap.get(str10);
                                    int i16 = i15;
                                    if (arrayList21 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap.put(str10, arrayList13);
                                        arrayList15.add(str10);
                                    } else {
                                        arrayList13 = arrayList21;
                                    }
                                    arrayList13.add(ug7Var3);
                                    arrayList18.add(ug7Var3);
                                    sparseArray2.put(ug7Var3.f1(), ug7Var3);
                                    if (PhotoViewer.q0().V0()) {
                                        PhotoViewer q0 = PhotoViewer.q0();
                                        int i17 = po4Var3.V;
                                        arrayList14 = arrayList15;
                                        ArrayList arrayList22 = q0.a7;
                                        sparseArray = sparseArray2;
                                        SparseArray[] sparseArrayArr = q0.b7;
                                        if (i17 == q0.c) {
                                            if (sparseArrayArr[0].indexOfKey(ug7Var3.f1()) < 0) {
                                                if (q0.S5) {
                                                    arrayList22.add(ug7Var3);
                                                    c = 0;
                                                } else {
                                                    c = 0;
                                                    arrayList22.add(0, ug7Var3);
                                                }
                                                r16 = c;
                                                sparseArrayArr[c].put(ug7Var3.f1(), ug7Var3);
                                            } else {
                                                r16 = 0;
                                            }
                                            q0.R5[r16] = arrayList22.size() == q0.L5 ? true : r16;
                                            q0.M1();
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
                                if (arrayList18.size() > po4Var3.S) {
                                    po4Var3.S = arrayList18.size();
                                }
                                po4Var3.R = arrayList18.size() >= po4Var3.S;
                                boolean isEmpty2 = arrayList18.isEmpty();
                                hp4 hp4Var4 = hp4Var3;
                                byte b = 2;
                                if (!isEmpty2) {
                                    str8 = str9;
                                } else if (hp4Var4 != null) {
                                    if (TextUtils.isEmpty(po4Var3.U)) {
                                        str8 = str9;
                                        if (j12 == 0 && j13 == 0) {
                                            h7bVar2.setText(on6.M0(2131745405, null));
                                            byte b2 = hp4Var4.d;
                                            String M0 = b2 == 1 ? on6.M0(2131745410, null) : b2 == 0 ? on6.M0(2131745408, null) : b2 == 2 ? on6.M0(2131745409, null) : b2 == 3 ? on6.M0(2131745407, null) : on6.M0(2131745406, null);
                                            mi6Var2.setVisibility(0);
                                            mi6Var2.setText(M0);
                                        }
                                    } else {
                                        str8 = str9;
                                    }
                                    h7bVar2.setText(on6.M0(2131745404, null));
                                    mi6Var2.setVisibility(0);
                                    mi6Var2.setText(on6.M0(2131745411, null));
                                } else {
                                    str8 = str9;
                                    h7bVar2.setText(on6.M0(2131745404, null));
                                    mi6Var2.setVisibility(8);
                                }
                                if (hp4Var4 != null) {
                                    byte b3 = hp4Var4.d;
                                    if (b3 != 0) {
                                        if (b3 == 1) {
                                            po4Var3.d = po4Var3.c0;
                                        } else if (b3 == 2) {
                                            po4Var3.d = po4Var3.d0;
                                        } else if (b3 == 3) {
                                            po4Var3.d = po4Var3.e0;
                                        } else if (b3 == 5) {
                                            po4Var3.d = po4Var3.f0;
                                        }
                                    } else if (TextUtils.isEmpty(po4Var3.U)) {
                                        po4Var3.d = no4Var;
                                    } else {
                                        po4Var3.d = io4Var;
                                    }
                                } else {
                                    po4Var3.d = io4Var;
                                }
                                gn9 adapter = evVar2.getAdapter();
                                an9 an9Var3 = po4Var3.d;
                                if (adapter != an9Var3) {
                                    evVar2.setAdapter(an9Var3);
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
                                    if (str8 != null && str8.length() >= 3 && (on6.M0(2131745505, null).toLowerCase().startsWith(str8) || "saved messages".startsWith(str8))) {
                                        for (int i18 = 0; i18 < arrayList17.size(); i18++) {
                                            if (!(arrayList17.get(i18) instanceof TLRPC.User) || ztc.h(ztc.w0).f().id != ((TLRPC.User) arrayList17.get(i18)).id) {
                                            }
                                        }
                                        r12 = 0;
                                        arrayList17.add(0, ztc.h(ztc.w0).f());
                                        arrayList16.clear();
                                        arrayList16.addAll(arrayList12);
                                        po4Var3.i0 = r12;
                                        if (str8 != null || str8.length() < 3) {
                                            view = null;
                                        } else {
                                            view = null;
                                            if (on6.M0(2131754135, null).toLowerCase().startsWith(str8) || "archive".startsWith(str8)) {
                                                po4Var3.i0 = true;
                                            }
                                        }
                                        fo4Var2 = po4Var3.l0;
                                        i13 = r12;
                                        if (fo4Var2 != null) {
                                            ((hm3) fo4Var2).i(TextUtils.isEmpty(po4Var3.U), arrayList17, arrayList16, po4Var3.i0);
                                            i13 = r12;
                                        }
                                    }
                                    r12 = 0;
                                    arrayList16.clear();
                                    arrayList16.addAll(arrayList12);
                                    po4Var3.i0 = r12;
                                    if (str8 != null) {
                                    }
                                    view = null;
                                    fo4Var2 = po4Var3.l0;
                                    i13 = r12;
                                    if (fo4Var2 != null) {
                                    }
                                }
                                int i19 = -1;
                                View view2 = view;
                                for (int i20 = i13; i20 < size2; i20++) {
                                    View childAt = evVar2.getChildAt(i20);
                                    if (childAt instanceof js4) {
                                        i19 = RecyclerView.U(childAt);
                                        view2 = childAt;
                                    }
                                }
                                if (view2 != null) {
                                    evVar2.removeView(view2);
                                }
                                if ((po4Var3.o0.getVisibility() == 0 && evVar2.getChildCount() == 0) || (evVar2.getAdapter() != no4Var && view2 != null)) {
                                    po4Var3.getViewTreeObserver().addOnPreDrawListener(new g62(po4Var3, (js4) view2, i19, b));
                                }
                                po4Var3.d.f();
                            }
                        });
                    }
                });
            }
        };
        this.e = r0;
        cm.g3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 0L);
        co4 co4Var = this.o0;
        if (hp4Var == null) {
            co4Var.setViewType(1);
            return;
        }
        byte b = hp4Var.d;
        if (b == 0) {
            if (TextUtils.isEmpty(this.M)) {
                co4Var.setViewType(2);
                return;
            } else {
                co4Var.setViewType(1);
                return;
            }
        }
        if (b == 1) {
            co4Var.setViewType(3);
            return;
        }
        if (b == 3 || b == 5) {
            co4Var.setViewType(4);
        } else if (b == 2) {
            co4Var.setViewType(5);
        }
    }

    public final void i(fo4 fo4Var, boolean z) {
        this.l0 = fo4Var;
        if (!z || fo4Var == null) {
            return;
        }
        ArrayList arrayList = this.g0;
        if (arrayList.isEmpty()) {
            return;
        }
        ((hm3) fo4Var).i(false, arrayList, this.h0, this.i0);
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.v0 = z;
        setPadding(0, i, 0, i2);
        ev evVar = this.b;
        if (z) {
            evVar.x1(0, i, 0, i2);
        } else {
            evVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) evVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.v0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = ztc.w0;
        this.u0 = i;
        v18.f(i).b(this, v18.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.u0).n(this, v18.n4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        an9 an9Var;
        byte b = this.s;
        byte b2 = 3;
        if (cm.R1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (an9Var = this.d) == this.b0) {
            this.v0 = true;
            an9Var.f();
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

    public void setBlurredBackgroundDrawableFactory(jn0 jn0Var) {
        nn0 nn0Var = new nn0(null);
        nn0Var.e = new xz((byte) 19);
        nn0Var.d(385875968, 402653183);
        nn0Var.c(385875968, 402653183);
        nn0Var.b(0, 0);
        nn0Var.f = 1.0f;
        nn0Var.h = 1.0f;
        go4 go4Var = this.q0;
        hn0 c = jn0Var.c(go4Var, nn0Var, false);
        go4Var.b = c;
        c.s(cm.M(11.5f));
        go4Var.b.r(cm.M(5.0f));
    }

    public void setChatPreviewDelegate(zda zdaVar) {
        this.m0 = zdaVar;
    }

    public void setUiCallback(oo4 oo4Var) {
        this.s0 = oo4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.t0 = z;
    }

    @Override // c6c
    public final void updateColors() {
        try {
            go4 go4Var = this.q0;
            if (go4Var != null) {
                go4Var.updateColors();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}
