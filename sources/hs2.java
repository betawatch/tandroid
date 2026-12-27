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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hs2 extends e implements b06, m28, zf4 {
    public RadialProgressView H;
    public je0 I;
    public c06 J;
    public TLRPC.FileLocation K;
    public w8 L;
    public TLRPC.Chat M;
    public TLRPC.ChatFull N;
    public final df[] O;
    public final fs2 P;
    public ab5 a;
    public final bp0 b;
    public long c;
    public ya1 d;
    public qce e;
    public String f;
    public boolean h;
    public boolean n;
    public me r;
    public gs2 s;
    public xa1 w;
    public vg0 x;
    public AnimatorSet y;

    public hs2(Bundle bundle) {
        super(bundle);
        this.b = new bp0(0, this, c93.h, 320L, false);
        this.O = new df[1];
        this.P = new fs2(this);
    }

    @Override // b06
    public final boolean A() {
        return false;
    }

    @Override // b06
    public final void L(float f) {
        RadialProgressView radialProgressView = this.H;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        this.L.setAlpha(f);
        this.L.setScaleX(an.V1(0.75f, 1.0f, f));
        this.L.setScaleY(an.V1(0.75f, 1.0f, f));
        this.L.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // b06
    public final void U(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.H;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // b06
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        an.h3(new zk1(this, photoSize2, inputFile, inputFile2, videoSize, d, str, photoSize));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.actionBar.setBackButtonDrawable(new yf0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new rk2(this, (byte) 2));
        ab5 ab5Var = new ab5();
        this.a = ab5Var;
        ab5Var.a(getThemedColor(fqd.X5));
        this.actionBar.U(new go0(ab5Var, ab5Var, ab5Var), d0g.p(this.resourceProvider), false);
        this.actionBar.U0 = true;
        ya1 ya1Var = new ya1(this, context);
        this.d = ya1Var;
        hrd.h(fqd.U6, null, ya1Var);
        this.I = new je0(this.M);
        gs2 gs2Var = new gs2(context);
        this.s = gs2Var;
        gs2Var.a.g(this.M, this.I);
        this.x = this.s.a;
        String l = cm3.l(this.M);
        this.f = l;
        bqd bqdVar = this.resourceProvider;
        byte b2 = 15;
        me meVar = new me(context, b2);
        ad adVar = new ad(context, (byte) 3);
        meVar.b = adVar;
        hrd.X(adVar, fqd.A6, bqdVar);
        hrd.G(adVar, fqd.Rc, bqdVar);
        hrd.D(adVar, fqd.B6, bqdVar);
        adVar.setTextSize(1, 16.0f);
        adVar.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        adVar.setBackground(null);
        adVar.setImeOptions(adVar.getImeOptions() | TLObject.FLAG_28);
        adVar.setInputType(adVar.getInputType() | TLObject.FLAG_14);
        adVar.setPadding(an.M(4.0f), an.M(10.0f), an.M(4.0f), an.M(11.0f));
        adVar.setMinHeight(an.M(50.0f));
        meVar.addView(adVar, hyg.d(-1, -2.0f, (oo6.a0 ? (byte) 5 : (byte) 3) | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = meVar;
        adVar.setText(l);
        ((ad) this.r.b).setSelection(l.length());
        ((ad) this.r.b).addTextChangedListener(new d7(this, b2));
        w8 w8Var = new w8(this, context);
        this.L = w8Var;
        hrd.X(w8Var, fqd.Bi, getResourceProvider());
        this.L.setText(oo6.M0(2131745508, null));
        this.L.setTypeface(an.o());
        this.L.setTextSize(1, 14.0f);
        this.L.setGravity(17);
        this.L.setVisibility(8);
        this.L.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        this.L.setOnClickListener(new s91(this, (byte) 19));
        y4h.a(this.L);
        this.actionBar.addView(this.L, hyg.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        xa1 xa1Var = new xa1(this, context);
        this.w = xa1Var;
        this.s.addView(xa1Var, hyg.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.H = radialProgressView;
        radialProgressView.setSize(an.M(30.0f));
        this.H.setProgressColor(-1);
        this.H.setNoProgress(false);
        this.s.addView(this.H, hyg.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        n0(false, false);
        qce qceVar = new qce(this, new ds2(this, b), new es2(this), new es2(this));
        this.e = qceVar;
        qceVar.setClipToPadding(false);
        qce qceVar2 = this.e;
        kce kceVar = qceVar2.j3;
        kceVar.r = false;
        kceVar.s = true;
        qceVar2.z1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, hyg.c(-1.0f, -1));
        this.d.addView(this.actionBar, hyg.e(-1, -2, 48));
        ya1 ya1Var2 = this.d;
        es2 es2Var = new es2(this);
        WeakHashMap weakHashMap = dme.a;
        vle.i(ya1Var2, es2Var);
        ya1 ya1Var3 = this.d;
        this.fragmentView = ya1Var3;
        return ya1Var3;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.V) {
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

    @Override // b06
    public final boolean g() {
        return true;
    }

    @Override // b06
    public final zs8 getCloseIntoObject() {
        return null;
    }

    @Override // b06
    public final String getInitialSearchString() {
        return ((ad) this.r.b).getText().toString();
    }

    public final void h0() {
        this.b.a((this.h == this.n && TextUtils.equals(((ad) this.r.b).getText().toString(), this.f)) ? false : true, true);
    }

    public final void i0(long j) {
        wp7.w1(this.currentAccount).d3(j, this.c, true, false, new ds2(this, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0() {
        this.K = null;
        wp7.w1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        n0(false, true);
        this.x.m(null, null, this.I, this.M);
    }

    public final void k0(zae zaeVar) {
        TLRPC.Chat O0;
        TLRPC.ChatPhoto chatPhoto;
        int i = zaeVar.d;
        byte b = 0;
        if (i == 140) {
            if (this.J.g() || (chatPhoto = (O0 = getMessagesController().O0(Long.valueOf(this.c))).photo) == null || chatPhoto.photo_big == null) {
                return;
            }
            mz5 mz5Var = null;
            PhotoViewer.s0().U1(null, this, null);
            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
            int i2 = chatPhoto2.dc_id;
            if (i2 != 0) {
                chatPhoto2.photo_big.dc_id = i2;
            }
            TLRPC.ChatFull chatFull = this.N;
            if (chatFull != null) {
                TLRPC.Photo photo = chatFull.chat_photo;
                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                    mz5Var = mz5.j(this.N.chat_photo.video_sizes.get(0), this.N.chat_photo);
                }
            }
            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, mz5Var, null, null, null, 0, this.P, null, 0L, 0L, 0L, true, null, null);
            return;
        }
        if (i == 141) {
            this.J.n(this.K != null, new cs2(this, b), new h5((byte) 6), 0);
            return;
        }
        if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
            gk2 gk2Var = new gk2(bundle);
            gk2Var.J0(this.N);
            presentFragment(gk2Var);
            return;
        }
        if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 0);
            gk2 gk2Var2 = new gk2(bundle2);
            gk2Var2.J0(this.N);
            presentFragment(gk2Var2);
            return;
        }
        if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new ts2(bundle3));
            return;
        }
        if (i == 150) {
            m0(true);
            return;
        }
        if (i == 151) {
            m0(false);
            return;
        }
        if (i == 145) {
            dl.r(this, false, this.M, null, false, true, true, false, new es2(this));
            return;
        }
        if (i == 146) {
            qt2.e(this.O, this, this.currentAccount, this.M);
            return;
        }
        Object obj = zaeVar.H;
        if (obj instanceof TLRPC.Chat) {
            presentFragment(qx1.ra(-((TLRPC.Chat) obj).id));
        } else if (obj instanceof TLRPC.User) {
            presentFragment(qx1.ra(((TLRPC.User) obj).id));
        }
    }

    public final boolean l0(zae zaeVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        Object obj = zaeVar.H;
        byte b = 1;
        if (!(obj instanceof TLRPC.Chat)) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                j = user.id;
                v = nee.v(user);
                TLRPC.Chat chat = this.M;
                z = chat != null && ((user.bot && user.bot_can_edit) || xg2.y(27, chat));
                z2 = false;
            }
            return false;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
        j = -chat2.id;
        boolean V = xg2.V(chat2);
        TLRPC.Chat chat3 = this.M;
        z = chat3 != null && (chat2.creator || xg2.y(27, chat3));
        z2 = V;
        v = false;
        boolean z3 = z;
        int b2 = qt2.b(this.currentAccount, j);
        boolean z4 = b2 == 1 || b2 == 2;
        if (z3 || z4) {
            w66 I = w66.I(this.d, null, view);
            I.l(R.drawable.msg_viewintopic, oo6.M0(v ? 2131751833 : z2 ? 2131751832 : 2131751831, null), new bs2(this, j, b), z4);
            I.m(R.drawable.msg_cancel, new xo1(this, v, z2, j, (byte) 1), oo6.M0(2131751838, null), z3, true);
            I.Z(this.e.c1(view, true));
            I.c0();
            return true;
        }
        return false;
    }

    public final void m0(boolean z) {
        if (this.n == z) {
            return;
        }
        wi9 wi9Var = (wi9) this.e.K1(q28.g2);
        if (wi9Var != null) {
            wi9Var.a(!z);
        }
        wi9 wi9Var2 = (wi9) this.e.K1(q28.f2);
        if (wi9Var2 != null) {
            wi9Var2.a(z);
        }
        this.n = z;
        h0();
    }

    public final void n0(boolean z, boolean z2) {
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<xa1, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<xa1, Float>) property2, 0.0f));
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
        TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(this.c));
        this.M = O0;
        boolean z = O0 != null && ((tL_chatBannedRights = O0.default_banned_rights) == null || !tL_chatBannedRights.manage_linked_peers);
        this.h = z;
        this.n = z;
        this.N = getMessagesController().P0(this.c);
        c06 c06Var = new c06(3, true, true);
        this.J = c06Var;
        c06Var.a = this;
        c06Var.b = this;
        getNotificationCenter().b(this, q28.V);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, q28.V);
        c06 c06Var = this.J;
        if (c06Var != null) {
            c06Var.c();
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
            ab5 ab5Var = this.a;
            if (ab5Var != null) {
                ab5Var.a(getThemedColor(fqd.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        c06 c06Var = this.J;
        if (c06Var != null) {
            c06Var.f = bundle.getString("path");
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        c06 c06Var = this.J;
        if (c06Var != null && (str = c06Var.f) != null) {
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

    @Override // b06
    public final void a0() {
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
