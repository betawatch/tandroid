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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class go2 extends e implements gr5, ss7, ka4 {
    public RadialProgressView H;
    public nd0 I;
    public hr5 J;
    public TLRPC.FileLocation K;
    public w8 L;
    public iqb M;
    public lqb N;
    public final bf[] O;
    public final eo2 P;
    public g45 a;
    public final zn0 b;
    public long c;
    public b10 d;
    public pgf e;
    public String f;
    public boolean h;
    public boolean n;
    public ke r;
    public fo2 s;
    public i91 w;
    public wf0 x;
    public AnimatorSet y;

    public go2(Bundle bundle) {
        super(bundle);
        this.b = new zn0(0, this, t43.h, 320L, false);
        this.O = new bf[1];
        this.P = new eo2(this);
    }

    @Override // gr5
    public final boolean A() {
        return false;
    }

    @Override // gr5
    public final void D(k1c k1cVar, k1c k1cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, dbd dbdVar) {
        pm.h3(new ui1(this, photoSize2, k1cVar, k1cVar2, dbdVar, d, str, photoSize));
    }

    @Override // gr5
    public final void M(float f) {
        RadialProgressView radialProgressView = this.H;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        this.L.setAlpha(f);
        this.L.setScaleX(pm.V1(0.75f, 1.0f, f));
        this.L.setScaleY(pm.V1(0.75f, 1.0f, f));
        this.L.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // gr5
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
        this.actionBar.setBackButtonDrawable(new ze0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 2));
        g45 g45Var = new g45();
        this.a = g45Var;
        g45Var.a(getThemedColor(ave.X5));
        this.actionBar.U(new en0(g45Var, g45Var, g45Var), u3h.p(this.resourceProvider), false);
        this.actionBar.U0 = true;
        b10 b10Var = new b10(this, context);
        this.d = b10Var;
        bwe.h(ave.U6, null, b10Var);
        this.I = new nd0(this.M);
        fo2 fo2Var = new fo2(context);
        this.s = fo2Var;
        fo2Var.a.g(this.M, this.I);
        this.x = this.s.a;
        String l = nth.l(this.M);
        this.f = l;
        wue wueVar = this.resourceProvider;
        ke keVar = new ke(context, (byte) 16);
        yc ycVar = new yc(context, (byte) 3);
        keVar.b = ycVar;
        bwe.X(ycVar, ave.A6, wueVar);
        bwe.G(ycVar, ave.Rc, wueVar);
        bwe.D(ycVar, ave.B6, wueVar);
        ycVar.setTextSize(1, 16.0f);
        ycVar.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        ycVar.setBackground(null);
        ycVar.setImeOptions(ycVar.getImeOptions() | TLObject.FLAG_28);
        ycVar.setInputType(ycVar.getInputType() | TLObject.FLAG_14);
        ycVar.setPadding(pm.M(4.0f), pm.M(10.0f), pm.M(4.0f), pm.M(11.0f));
        ycVar.setMinHeight(pm.M(50.0f));
        keVar.addView(ycVar, g2i.d(-1, -2.0f, (rf6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = keVar;
        ycVar.setText(l);
        ((yc) this.r.b).setSelection(l.length());
        byte b2 = 19;
        ((yc) this.r.b).addTextChangedListener(new u(this, b2));
        w8 w8Var = new w8(this, context);
        this.L = w8Var;
        bwe.X(w8Var, ave.Bi, getResourceProvider());
        this.L.setText(rf6.M0(2131745475, null));
        this.L.setTypeface(pm.o());
        this.L.setTextSize(1, 14.0f);
        this.L.setGravity(17);
        this.L.setVisibility(8);
        this.L.setPadding(pm.M(12.0f), 0, pm.M(12.0f), 0);
        this.L.setOnClickListener(new d81(this, b2));
        u8i.a(this.L);
        this.actionBar.addView(this.L, g2i.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        i91 i91Var = new i91(this, context);
        this.w = i91Var;
        this.s.addView(i91Var, g2i.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.H = radialProgressView;
        radialProgressView.setSize(pm.M(30.0f));
        this.H.setProgressColor(-1);
        this.H.setNoProgress(false);
        this.s.addView(this.H, g2i.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        m0(false, false);
        pgf pgfVar = new pgf(this, new co2(this, b), new do2(this), new do2(this));
        this.e = pgfVar;
        pgfVar.setClipToPadding(false);
        pgf pgfVar2 = this.e;
        kgf kgfVar = pgfVar2.j3;
        kgfVar.r = false;
        kgfVar.s = true;
        pgfVar2.z1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, g2i.c(-1.0f, -1));
        this.d.addView(this.actionBar, g2i.e(-1, -2, 48));
        b10 b10Var2 = this.d;
        do2 do2Var = new do2(this);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(b10Var2, do2Var);
        b10 b10Var3 = this.d;
        this.fragmentView = b10Var3;
        return b10Var3;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.V) {
            lqb lqbVar = (lqb) objArr[0];
            if (lqbVar.id == this.c) {
                this.N = lqbVar;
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

    @Override // gr5
    public final boolean e() {
        return true;
    }

    public final void e0() {
        this.b.a((this.h == this.n && TextUtils.equals(((yc) this.r.b).getText().toString(), this.f)) ? false : true, true);
    }

    public final void f0(long j) {
        gg7.w1(this.currentAccount).b3(j, this.c, true, false, new co2(this, (byte) 0));
    }

    @Override // gr5
    public final li8 getCloseIntoObject() {
        return null;
    }

    @Override // gr5
    public final String getInitialSearchString() {
        return ((yc) this.r.b).getText().toString();
    }

    public final /* synthetic */ void i0() {
        this.K = null;
        gg7.w1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        m0(false, true);
        this.x.n(null, null, this.I, this.M);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(aff affVar) {
        iqb O0;
        wsb wsbVar;
        int i = affVar.d;
        byte b = 0;
        if (i == 140) {
            if (this.J.g() || (wsbVar = (O0 = getMessagesController().O0(Long.valueOf(this.c))).photo) == null || wsbVar.photo_big == null) {
                return;
            }
            tq5 tq5Var = null;
            PhotoViewer.q0().U1(null, this, null);
            wsb wsbVar2 = O0.photo;
            int i2 = wsbVar2.dc_id;
            if (i2 != 0) {
                wsbVar2.photo_big.dc_id = i2;
            }
            lqb lqbVar = this.N;
            if (lqbVar != null) {
                TLRPC.Photo photo = lqbVar.chat_photo;
                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                    tq5Var = tq5.h(this.N.chat_photo.video_sizes.get(0), this.N.chat_photo);
                }
            }
            PhotoViewer.q0().n1(null, O0.photo.photo_big, null, tq5Var, null, null, null, 0, this.P, null, 0L, 0L, 0L, true, null, null);
            return;
        }
        if (i == 141) {
            this.J.n(this.K != null, new bo2(this, b), new j5((byte) 6), 0);
            return;
        }
        if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
            ig2 ig2Var = new ig2(bundle);
            ig2Var.J0(this.N);
            presentFragment(ig2Var);
            return;
        }
        if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 0);
            ig2 ig2Var2 = new ig2(bundle2);
            ig2Var2.J0(this.N);
            presentFragment(ig2Var2);
            return;
        }
        if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new ro2(bundle3));
            return;
        }
        if (i == 150) {
            l0(true);
            return;
        }
        if (i == 151) {
            l0(false);
            return;
        }
        if (i == 145) {
            sk.r(this, false, this.M, null, false, true, true, false, new do2(this));
            return;
        }
        if (i == 146) {
            qoh.e(this.O, this, this.currentAccount, this.M);
            return;
        }
        Object obj = affVar.H;
        if (obj instanceof iqb) {
            presentFragment(wu1.ra(-((iqb) obj).id));
        } else if (obj instanceof s8d) {
            presentFragment(wu1.ra(((s8d) obj).id));
        }
    }

    public final boolean k0(aff affVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        Object obj = affVar.H;
        byte b = 1;
        if (!(obj instanceof iqb)) {
            if (obj instanceof s8d) {
                s8d s8dVar = (s8d) obj;
                j = s8dVar.id;
                v = iif.v(s8dVar);
                iqb iqbVar = this.M;
                z = iqbVar != null && ((s8dVar.bot && s8dVar.bot_can_edit) || gd2.y(27, iqbVar));
                z2 = false;
            }
            return false;
        }
        iqb iqbVar2 = (iqb) obj;
        j = -iqbVar2.id;
        boolean V = gd2.V(iqbVar2);
        iqb iqbVar3 = this.M;
        z = iqbVar3 != null && (iqbVar2.creator || gd2.y(27, iqbVar3));
        z2 = V;
        v = false;
        boolean z3 = z;
        int b2 = qoh.b(this.currentAccount, j);
        boolean z4 = b2 == 1 || b2 == 2;
        if (z3 || z4) {
            wx5 I = wx5.I(this.d, null, view);
            I.l(R.drawable.msg_viewintopic, rf6.M0(v ? 2131751833 : z2 ? 2131751832 : 2131751831, null), new ao2(this, j, b), z4);
            I.m(R.drawable.msg_cancel, new vm1(this, v, z2, j, (byte) 1), rf6.M0(2131751838, null), z3, true);
            I.Z(this.e.c1(view, true));
            I.c0();
            return true;
        }
        return false;
    }

    public final void l0(boolean z) {
        if (this.n == z) {
            return;
        }
        g79 g79Var = (g79) this.e.K1(ws7.g2);
        if (g79Var != null) {
            g79Var.a(!z);
        }
        g79 g79Var2 = (g79) this.e.K1(ws7.f2);
        if (g79Var2 != null) {
            g79Var2.a(z);
        }
        this.n = z;
        e0();
    }

    public final void m0(boolean z, boolean z2) {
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<i91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<i91, Float>) property2, 0.0f));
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
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        this.c = this.arguments.getLong("community_id", 0L);
        iqb O0 = getMessagesController().O0(Long.valueOf(this.c));
        this.M = O0;
        boolean z = O0 != null && ((tL_chatBannedRights = O0.default_banned_rights) == null || !tL_chatBannedRights.manage_linked_peers);
        this.h = z;
        this.n = z;
        this.N = getMessagesController().P0(this.c);
        hr5 hr5Var = new hr5(3, true, true);
        this.J = hr5Var;
        hr5Var.a = this;
        hr5Var.b = this;
        getNotificationCenter().b(this, ws7.V);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ws7.V);
        hr5 hr5Var = this.J;
        if (hr5Var != null) {
            hr5Var.c();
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
            g45 g45Var = this.a;
            if (g45Var != null) {
                g45Var.a(getThemedColor(ave.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        hr5 hr5Var = this.J;
        if (hr5Var != null) {
            hr5Var.f = bundle.getString("path");
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        hr5 hr5Var = this.J;
        if (hr5Var != null && (str = hr5Var.f) != null) {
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

    @Override // gr5
    public final void b0() {
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }
}
