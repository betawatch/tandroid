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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qs2 extends e implements l06, f38, hg4 {
    public RadialProgressView H;
    public le0 I;
    public m06 J;
    public TLRPC.FileLocation K;
    public w8 L;
    public TLRPC.Chat M;
    public TLRPC.ChatFull N;
    public final ef[] O;
    public final os2 P;
    public hb5 a;
    public final fp0 b;
    public long c;
    public fb1 d;
    public yuc e;
    public String f;
    public boolean h;
    public boolean n;
    public me r;
    public ps2 s;
    public eb1 w;
    public yg0 x;
    public AnimatorSet y;

    public qs2(Bundle bundle) {
        super(bundle);
        this.b = new fp0(0, this, m93.h, 320L, false);
        this.O = new ef[1];
        this.P = new os2(this);
    }

    @Override // l06
    public final boolean C() {
        return false;
    }

    @Override // l06
    public final void M(float f) {
        RadialProgressView radialProgressView = this.H;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // l06
    public final void U(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.H;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // l06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new gl1(this, photoSize2, inputFile, inputFile2, videoSize, d, str, photoSize));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.actionBar.setBackButtonDrawable(new ag0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new bl2(this, (byte) 2));
        hb5 hb5Var = new hb5();
        this.a = hb5Var;
        hb5Var.a(getThemedColor(l8c.X5));
        this.actionBar.T(new ko0(hb5Var, hb5Var, hb5Var), fie.p(this.resourceProvider), false);
        this.actionBar.U0 = true;
        fb1 fb1Var = new fb1(this, context);
        this.d = fb1Var;
        n9c.h(l8c.U6, null, fb1Var);
        this.I = new le0(this.M);
        ps2 ps2Var = new ps2(context);
        this.s = ps2Var;
        ps2Var.a.g(this.M, this.I);
        this.x = this.s.a;
        String l = km3.l(this.M);
        this.f = l;
        h8c h8cVar = this.resourceProvider;
        byte b2 = 15;
        me meVar = new me(context, b2);
        ad adVar = new ad(context, (byte) 3);
        meVar.b = adVar;
        n9c.X(adVar, l8c.A6, h8cVar);
        n9c.G(adVar, l8c.Rc, h8cVar);
        n9c.D(adVar, l8c.B6, h8cVar);
        adVar.setTextSize(1, 16.0f);
        adVar.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        adVar.setBackground(null);
        adVar.setImeOptions(adVar.getImeOptions() | TLObject.FLAG_28);
        adVar.setInputType(adVar.getInputType() | TLObject.FLAG_14);
        adVar.setPadding(cn.M(4.0f), cn.M(10.0f), cn.M(4.0f), cn.M(11.0f));
        adVar.setMinHeight(cn.M(50.0f));
        meVar.addView(adVar, mgf.d(-1, -2.0f, (xo6.a0 ? (byte) 5 : (byte) 3) | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = meVar;
        adVar.setText(l);
        ((ad) this.r.b).setSelection(l.length());
        ((ad) this.r.b).addTextChangedListener(new d7(this, b2));
        w8 w8Var = new w8(this, context);
        this.L = w8Var;
        n9c.X(w8Var, l8c.Bi, getResourceProvider());
        this.L.setText(xo6.M0(2131745505, null));
        this.L.setTypeface(cn.o());
        this.L.setTextSize(1, 14.0f);
        this.L.setGravity(17);
        this.L.setVisibility(8);
        this.L.setPadding(cn.M(12.0f), 0, cn.M(12.0f), 0);
        this.L.setOnClickListener(new z91(this, (byte) 19));
        anf.a(this.L);
        this.actionBar.addView(this.L, mgf.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        eb1 eb1Var = new eb1(this, context);
        this.w = eb1Var;
        this.s.addView(eb1Var, mgf.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.H = radialProgressView;
        radialProgressView.setSize(cn.M(30.0f));
        this.H.setProgressColor(-1);
        this.H.setNoProgress(false);
        this.s.addView(this.H, mgf.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        m0(false, false);
        yuc yucVar = new yuc(this, new ms2(this, b), new ns2(this), new ns2(this));
        this.e = yucVar;
        yucVar.setClipToPadding(false);
        yuc yucVar2 = this.e;
        suc sucVar = yucVar2.j3;
        sucVar.r = false;
        sucVar.s = true;
        yucVar2.z1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, mgf.c(-1.0f, -1));
        this.d.addView(this.actionBar, mgf.e(-1, -2, 48));
        fb1 fb1Var2 = this.d;
        ns2 ns2Var = new ns2(this);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(fb1Var2, ns2Var);
        fb1 fb1Var3 = this.d;
        this.fragmentView = fb1Var3;
        return fb1Var3;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.c) {
                this.N = chatFull;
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

    @Override // l06
    public final boolean f() {
        return true;
    }

    public final void g0() {
        this.b.a((this.h == this.n && TextUtils.equals(((ad) this.r.b).getText().toString(), this.f)) ? false : true, true);
    }

    @Override // l06
    public final du8 getCloseIntoObject() {
        return null;
    }

    @Override // l06
    public final String getInitialSearchString() {
        return ((ad) this.r.b).getText().toString();
    }

    public final void h0(long j) {
        pq7.v1(this.currentAccount).c3(j, this.c, true, false, new ms2(this, (byte) 0));
    }

    public final /* synthetic */ void i0() {
        this.K = null;
        pq7.v1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        m0(false, true);
        this.x.m(null, null, this.I, this.M);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(htc htcVar) {
        TLRPC.Chat N0;
        TLRPC.ChatPhoto chatPhoto;
        int i = htcVar.d;
        byte b = 0;
        if (i == 140) {
            if (this.J.g() || (chatPhoto = (N0 = getMessagesController().N0(Long.valueOf(this.c))).photo) == null || chatPhoto.photo_big == null) {
                return;
            }
            xz5 xz5Var = null;
            PhotoViewer.r0().U1(null, this, null);
            TLRPC.ChatPhoto chatPhoto2 = N0.photo;
            int i2 = chatPhoto2.dc_id;
            if (i2 != 0) {
                chatPhoto2.photo_big.dc_id = i2;
            }
            TLRPC.ChatFull chatFull = this.N;
            if (chatFull != null) {
                TLRPC.Photo photo = chatFull.chat_photo;
                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                    xz5Var = xz5.j(this.N.chat_photo.video_sizes.get(0), this.N.chat_photo);
                }
            }
            PhotoViewer.r0().n1(null, N0.photo.photo_big, null, xz5Var, null, null, null, 0, this.P, null, 0L, 0L, 0L, true, null, null);
            return;
        }
        if (i == 141) {
            this.J.n(this.K != null, new ls2(this, b), new h5((byte) 6), 0);
            return;
        }
        if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
            qk2 qk2Var = new qk2(bundle);
            qk2Var.J0(this.N);
            presentFragment(qk2Var);
            return;
        }
        if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 0);
            qk2 qk2Var2 = new qk2(bundle2);
            qk2Var2.J0(this.N);
            presentFragment(qk2Var2);
            return;
        }
        if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new ct2(bundle3));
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
            el.r(this, false, this.M, null, false, true, true, false, new ns2(this));
            return;
        }
        if (i == 146) {
            zt2.e(this.O, this, this.currentAccount, this.M);
            return;
        }
        Object obj = htcVar.H;
        if (obj instanceof TLRPC.Chat) {
            presentFragment(yx1.na(-((TLRPC.Chat) obj).id));
        } else if (obj instanceof TLRPC.User) {
            presentFragment(yx1.na(((TLRPC.User) obj).id));
        }
    }

    public final boolean k0(htc htcVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        Object obj = htcVar.H;
        byte b = 1;
        if (!(obj instanceof TLRPC.Chat)) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                j = user.id;
                v = uwc.v(user);
                TLRPC.Chat chat = this.M;
                z = chat != null && ((user.bot && user.bot_can_edit) || hh2.y(27, chat));
                z2 = false;
            }
            return false;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
        j = -chat2.id;
        boolean V = hh2.V(chat2);
        TLRPC.Chat chat3 = this.M;
        z = chat3 != null && (chat2.creator || hh2.y(27, chat3));
        z2 = V;
        v = false;
        boolean z3 = z;
        int b2 = zt2.b(this.currentAccount, j);
        boolean z4 = b2 == 1 || b2 == 2;
        if (z3 || z4) {
            g76 I = g76.I(this.d, null, view);
            I.l(R.drawable.msg_viewintopic, xo6.M0(v ? 2131751833 : z2 ? 2131751832 : 2131751831, null), new ks2(this, j, b), z4);
            I.m(R.drawable.msg_cancel, new ep1(this, v, z2, j, (byte) 1), xo6.M0(2131751838, null), z3, true);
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
        bk9 bk9Var = (bk9) this.e.J1(j38.g2);
        if (bk9Var != null) {
            bk9Var.a(!z);
        }
        bk9 bk9Var2 = (bk9) this.e.J1(j38.f2);
        if (bk9Var2 != null) {
            bk9Var2.a(z);
        }
        this.n = z;
        g0();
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<eb1, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<eb1, Float>) property2, 0.0f));
        }
        this.y.setDuration(180L);
        this.y.addListener(new a8((byte) 22, (Object) this, z));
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
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.c));
        this.M = N0;
        boolean z = N0 != null && ((tL_chatBannedRights = N0.default_banned_rights) == null || !tL_chatBannedRights.manage_linked_peers);
        this.h = z;
        this.n = z;
        this.N = getMessagesController().O0(this.c);
        m06 m06Var = new m06(3, true, true);
        this.J = m06Var;
        m06Var.a = this;
        m06Var.b = this;
        getNotificationCenter().b(this, j38.V);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, j38.V);
        m06 m06Var = this.J;
        if (m06Var != null) {
            m06Var.c();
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
            hb5 hb5Var = this.a;
            if (hb5Var != null) {
                hb5Var.a(getThemedColor(l8c.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        m06 m06Var = this.J;
        if (m06Var != null) {
            m06Var.f = bundle.getString("path");
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        m06 m06Var = this.J;
        if (m06Var != null && (str = m06Var.f) != null) {
            bundle.putString("path", str);
        }
        me meVar = this.r;
        if (meVar != null) {
            String obj = ((ad) meVar.b).getText().toString();
            if (obj.isEmpty()) {
                return;
            }
            bundle.putString("nameTextView", obj);
        }
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        this.L.setAlpha(f);
        this.L.setScaleX(cn.V1(0.75f, 1.0f, f));
        this.L.setScaleY(cn.V1(0.75f, 1.0f, f));
        this.L.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // l06
    public final void a0() {
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
