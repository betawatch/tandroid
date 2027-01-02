// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import java.util.WeakHashMap;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kn2 extends e implements ip5, fq7, s84 {
    public RadialProgressView H;
    public md0 I;
    public jp5 J;
    public TLRPC.FileLocation K;
    public w8 L;
    public jlb M;
    public nlb N;
    public final bf[] O;
    public final in2 P;
    public k25 a;
    public final wn0 b;
    public long c;
    public a10 d;
    public ogf e;
    public String f;
    public boolean h;
    public boolean n;
    public ke r;
    public jn2 s;
    public c91 w;
    public vf0 x;
    public AnimatorSet y;

    public kn2(Bundle bundle) {
        super(bundle);
        this.b = new wn0(0, this, q33.h, 320L, false);
        this.O = new bf[1];
        this.P = new in2(this);
    }

    @Override // ip5
    public final boolean A() {
        return false;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        this.L.setAlpha(f);
        this.L.setScaleX(pm.V1(0.75f, 1.0f, f));
        this.L.setScaleY(pm.V1(0.75f, 1.0f, f));
        this.L.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // ip5
    public final void M(float f) {
        RadialProgressView radialProgressView = this.H;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // ip5
    public final void N(qzb qzbVar, qzb qzbVar2, double d, String str, qnc qncVar, qnc qncVar2, boolean z, hbd hbdVar) {
        pm.h3(new ni1(this, qncVar2, qzbVar, qzbVar2, hbdVar, d, str, qncVar));
    }

    @Override // ip5
    public final void V(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.H;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.actionBar.setBackButtonDrawable(new ye0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new yf2(this, (byte) 2));
        k25 k25Var = new k25();
        this.a = k25Var;
        k25Var.a(getThemedColor(eve.X5));
        this.actionBar.U(new bn0(k25Var, k25Var, k25Var), n3h.p(this.resourceProvider), false);
        this.actionBar.U0 = true;
        a10 a10Var = new a10(this, context);
        this.d = a10Var;
        fwe.h(eve.U6, null, a10Var);
        this.I = new md0(this.M);
        jn2 jn2Var = new jn2(context);
        this.s = jn2Var;
        jn2Var.a.h(this.M, this.I);
        this.x = this.s.a;
        String l = pth.l(this.M);
        this.f = l;
        ave aveVar = this.resourceProvider;
        ke keVar = new ke(context, (byte) 16);
        yc ycVar = new yc(context, (byte) 3);
        keVar.b = ycVar;
        fwe.X(ycVar, eve.A6, aveVar);
        fwe.G(ycVar, eve.Rc, aveVar);
        fwe.D(ycVar, eve.B6, aveVar);
        ycVar.setTextSize(1, 16.0f);
        ycVar.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        ycVar.setBackground(null);
        ycVar.setImeOptions(ycVar.getImeOptions() | TLObject.FLAG_28);
        ycVar.setInputType(ycVar.getInputType() | TLObject.FLAG_14);
        ycVar.setPadding(pm.M(4.0f), pm.M(10.0f), pm.M(4.0f), pm.M(11.0f));
        ycVar.setMinHeight(pm.M(50.0f));
        keVar.addView(ycVar, f2i.d(-1, -2.0f, (md6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = keVar;
        ycVar.setText(l);
        ((yc) this.r.b).setSelection(l.length());
        byte b2 = 19;
        ((yc) this.r.b).addTextChangedListener(new u(this, b2));
        w8 w8Var = new w8(this, context);
        this.L = w8Var;
        fwe.X(w8Var, eve.Bi, getResourceProvider());
        this.L.setText(md6.M0(2131745475, null));
        this.L.setTypeface(pm.o());
        this.L.setTextSize(1, 14.0f);
        this.L.setGravity(17);
        this.L.setVisibility(8);
        this.L.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        this.L.setOnClickListener(new x71(this, b2));
        bai.a(this.L);
        this.actionBar.addView(this.L, f2i.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        c91 c91Var = new c91(this, context);
        this.w = c91Var;
        this.s.addView(c91Var, f2i.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.H = radialProgressView;
        radialProgressView.setSize(pm.M(30.0f));
        this.H.setProgressColor(-1);
        this.H.setNoProgress(false);
        this.s.addView(this.H, f2i.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        l0(false, false);
        ogf ogfVar = new ogf(this, new gn2(this, b), new hn2(this), new hn2(this));
        this.e = ogfVar;
        ogfVar.setClipToPadding(false);
        ogf ogfVar2 = this.e;
        jgf jgfVar = ogfVar2.j3;
        jgfVar.r = false;
        jgfVar.s = true;
        ogfVar2.z1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, f2i.c(-1.0f, -1));
        this.d.addView(this.actionBar, f2i.e(-1, -2, 48));
        a10 a10Var2 = this.d;
        hn2 hn2Var = new hn2(this);
        WeakHashMap weakHashMap = eqf.a;
        wpf.i(a10Var2, hn2Var);
        a10 a10Var3 = this.d;
        this.fragmentView = a10Var3;
        return a10Var3;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.V) {
            nlb nlbVar = (nlb) objArr[0];
            if (nlbVar.id == this.c) {
                this.N = nlbVar;
                this.e.j3.O(true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        if (this.J.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return dialog != this.J.c && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e0() {
        this.b.a((this.h == this.n && TextUtils.equals(((yc) this.r.b).getText().toString(), this.f)) ? false : true, true);
    }

    @Override // ip5
    public final boolean g() {
        return true;
    }

    public final void g0(long j) {
        rd7.w1(this.currentAccount).b3(j, this.c, true, false, new gn2(this, (byte) 0));
    }

    @Override // ip5
    public final rf8 getCloseIntoObject() {
        return null;
    }

    @Override // ip5
    public final String getInitialSearchString() {
        return ((yc) this.r.b).getText().toString();
    }

    public final /* synthetic */ void h0() {
        this.K = null;
        rd7.w1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        l0(false, true);
        this.x.m(null, null, this.I, this.M);
    }

    public final void i0(zef zefVar) {
        jlb O0;
        cob cobVar;
        int i = zefVar.d;
        byte b = 0;
        if (i == 140) {
            if (this.J.g() || (cobVar = (O0 = getMessagesController().O0(Long.valueOf(this.c))).photo) == null || cobVar.photo_big == null) {
                return;
            }
            vo5 vo5Var = null;
            PhotoViewer.s0().U1(null, this, null);
            cob cobVar2 = O0.photo;
            int i2 = cobVar2.dc_id;
            if (i2 != 0) {
                cobVar2.photo_big.dc_id = i2;
            }
            nlb nlbVar = this.N;
            if (nlbVar != null) {
                TLRPC.Photo photo = nlbVar.chat_photo;
                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                    vo5Var = vo5.i(this.N.chat_photo.video_sizes.get(0), this.N.chat_photo);
                }
            }
            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, vo5Var, null, null, null, 0, this.P, null, 0L, 0L, 0L, true, null, null);
            return;
        }
        if (i == 141) {
            this.J.n(this.K != null, new fn2(this, b), new j5((byte) 6), 0);
            return;
        }
        if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
            nf2 nf2Var = new nf2(bundle);
            nf2Var.J0(this.N);
            presentFragment(nf2Var);
            return;
        }
        if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 0);
            nf2 nf2Var2 = new nf2(bundle2);
            nf2Var2.J0(this.N);
            presentFragment(nf2Var2);
            return;
        }
        if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new vn2(bundle3));
            return;
        }
        if (i == 150) {
            k0(true);
            return;
        }
        if (i == 151) {
            k0(false);
            return;
        }
        if (i == 145) {
            sk.r(this, false, this.M, null, false, true, true, false, new hn2(this));
            return;
        }
        if (i == 146) {
            noh.e(this.O, this, this.currentAccount, this.M);
            return;
        }
        Object obj = zefVar.H;
        if (obj instanceof jlb) {
            presentFragment(ku1.ra(-((jlb) obj).id));
        } else if (obj instanceof w8d) {
            presentFragment(ku1.ra(((w8d) obj).id));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0(zef zefVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        Object obj = zefVar.H;
        byte b = 1;
        if (!(obj instanceof jlb)) {
            if (obj instanceof w8d) {
                w8d w8dVar = (w8d) obj;
                j = w8dVar.id;
                v = hif.v(w8dVar);
                jlb jlbVar = this.M;
                z = jlbVar != null && ((w8dVar.bot && w8dVar.bot_can_edit) || lc2.y(27, jlbVar));
                z2 = false;
            }
            return false;
        }
        jlb jlbVar2 = (jlb) obj;
        j = -jlbVar2.id;
        boolean V = lc2.V(jlbVar2);
        jlb jlbVar3 = this.M;
        z = jlbVar3 != null && (jlbVar2.creator || lc2.y(27, jlbVar3));
        z2 = V;
        v = false;
        boolean z3 = z;
        int b2 = noh.b(this.currentAccount, j);
        boolean z4 = b2 == 1 || b2 == 2;
        if (z3 || z4) {
            uv5 I = uv5.I(this.d, null, view);
            I.l(R.drawable.msg_viewintopic, md6.M0(v ? 2131751833 : z2 ? 2131751832 : 2131751831, null), new en2(this, j, b), z4);
            I.m(R.drawable.msg_cancel, new om1(this, v, z2, j, (byte) 1), md6.M0(2131751838, null), z3, true);
            I.Z(this.e.c1(view, true));
            I.c0();
            return true;
        }
        return false;
    }

    public final void k0(boolean z) {
        if (this.n == z) {
            return;
        }
        s39 s39Var = (s39) this.e.K1(jq7.g2);
        if (s39Var != null) {
            s39Var.a(!z);
        }
        s39 s39Var2 = (s39) this.e.K1(jq7.f2);
        if (s39Var2 != null) {
            s39Var2.a(z);
        }
        this.n = z;
        e0();
    }

    public final void l0(boolean z, boolean z2) {
        if (this.H == null) {
            return;
        }
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.y = null;
        }
        if (!z2) {
            RadialProgressView radialProgressView = this.H;
            if (z) {
                radialProgressView.setAlpha(1.0f);
                this.H.setVisibility(0);
                this.w.setAlpha(1.0f);
                this.w.setVisibility(0);
                return;
            }
            radialProgressView.setAlpha(0.0f);
            this.H.setVisibility(4);
            this.w.setAlpha(0.0f);
            this.w.setVisibility(4);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.y = animatorSet2;
        RadialProgressView radialProgressView2 = this.H;
        if (z) {
            radialProgressView2.setVisibility(0);
            this.w.setVisibility(0);
            AnimatorSet animatorSet3 = this.y;
            RadialProgressView radialProgressView3 = this.H;
            Property property = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<c91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<c91, Float>) property2, 0.0f));
        }
        this.y.setDuration(180L);
        this.y.addListener(new a8((Object) this, z, (byte) 22));
        this.y.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.J.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        mlb mlbVar;
        this.c = this.arguments.getLong("community_id", 0L);
        jlb O0 = getMessagesController().O0(Long.valueOf(this.c));
        this.M = O0;
        boolean z = O0 != null && ((mlbVar = O0.default_banned_rights) == null || !mlbVar.manage_linked_peers);
        this.h = z;
        this.n = z;
        this.N = getMessagesController().P0(this.c);
        jp5 jp5Var = new jp5(3, true, true);
        this.J = jp5Var;
        jp5Var.a = this;
        jp5Var.b = this;
        getNotificationCenter().b(this, jq7.V);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, jq7.V);
        jp5 jp5Var = this.J;
        if (jp5Var != null) {
            jp5Var.c();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.J.i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.J.j(i, strArr, iArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.J.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            k25 k25Var = this.a;
            if (k25Var != null) {
                k25Var.a(getThemedColor(eve.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        jp5 jp5Var = this.J;
        if (jp5Var != null) {
            jp5Var.f = bundle.getString("path");
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        jp5 jp5Var = this.J;
        if (jp5Var != null && (str = jp5Var.f) != null) {
            bundle.putString("path", str);
        }
        ke keVar = this.r;
        if (keVar != null) {
            String obj = ((yc) keVar.b).getText().toString();
            if (obj.isEmpty()) {
                return;
            }
            bundle.putString("nameTextView", obj);
        }
    }

    @Override // ip5
    public final void b0() {
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
