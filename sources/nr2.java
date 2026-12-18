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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nr2 extends e implements ez5, r18, df4 {
    public RadialProgressView H;
    public ld0 I;
    public fz5 J;
    public TLRPC.FileLocation K;
    public w8 L;
    public TLRPC.Chat M;
    public TLRPC.ChatFull N;
    public final ee[] O;
    public final lr2 P;
    public y95 a;
    public final fo0 b;
    public long c;
    public ga1 d;
    public qsc e;
    public String f;
    public boolean h;
    public boolean n;
    public ld r;
    public mr2 s;
    public ea1 w;
    public xf0 x;
    public AnimatorSet y;

    public nr2(Bundle bundle) {
        super(bundle);
        this.b = new fo0(0, this, i83.h, 320L, false);
        this.O = new ee[1];
        this.P = new lr2(this);
    }

    @Override // ez5
    public final boolean A() {
        return false;
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        this.L.setAlpha(f);
        this.L.setScaleX(cm.U1(0.75f, 1.0f, f));
        this.L.setScaleY(cm.U1(0.75f, 1.0f, f));
        this.L.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // ez5
    public final void M(float f) {
        RadialProgressView radialProgressView = this.H;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // ez5
    public final void U(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.H;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // ez5
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cm.f3(new hk1(this, photoSize2, inputFile, inputFile2, videoSize, d, str, photoSize));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.actionBar.setBackButtonDrawable(new af0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        byte b2 = 2;
        this.actionBar.setActionBarMenuOnItemClick(new xj2(this, b2));
        y95 y95Var = new y95();
        this.a = y95Var;
        y95Var.a(getThemedColor(j6c.X5));
        this.actionBar.S(new jn0(y95Var, y95Var, y95Var), pfe.o(this.resourceProvider), false);
        this.actionBar.U0 = true;
        ga1 ga1Var = new ga1(this, context);
        this.d = ga1Var;
        m7c.h(j6c.U6, null, ga1Var);
        this.I = new ld0(this.M);
        mr2 mr2Var = new mr2(context);
        this.s = mr2Var;
        mr2Var.a.g(this.M, this.I);
        this.x = this.s.a;
        String l = gl3.l(this.M);
        this.f = l;
        f6c f6cVar = this.resourceProvider;
        ld ldVar = new ld(context, (byte) 15);
        uu0 uu0Var = new uu0(context, b2);
        ldVar.b = uu0Var;
        m7c.X(uu0Var, j6c.A6, f6cVar);
        m7c.G(uu0Var, j6c.Rc, f6cVar);
        m7c.D(uu0Var, j6c.B6, f6cVar);
        uu0Var.setTextSize(1, 16.0f);
        uu0Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        uu0Var.setBackground(null);
        uu0Var.setImeOptions(uu0Var.getImeOptions() | TLObject.FLAG_28);
        uu0Var.setInputType(uu0Var.getInputType() | TLObject.FLAG_14);
        uu0Var.setPadding(cm.M(4.0f), cm.M(10.0f), cm.M(4.0f), cm.M(11.0f));
        uu0Var.setMinHeight(cm.M(50.0f));
        ldVar.addView(uu0Var, zdf.d(-1, -2.0f, (on6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = ldVar;
        uu0Var.setText(l);
        ((uu0) this.r.b).setSelection(l.length());
        ((uu0) this.r.b).addTextChangedListener(new d7(this, (byte) 14));
        w8 w8Var = new w8(this, context);
        this.L = w8Var;
        m7c.X(w8Var, j6c.Bi, getResourceProvider());
        this.L.setText(on6.M0(2131745550, null));
        this.L.setTypeface(cm.o());
        this.L.setTextSize(1, 14.0f);
        this.L.setGravity(17);
        this.L.setVisibility(8);
        this.L.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        this.L.setOnClickListener(new o91(this, (byte) 18));
        nkf.a(this.L);
        this.actionBar.addView(this.L, zdf.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        ea1 ea1Var = new ea1(this, context);
        this.w = ea1Var;
        this.s.addView(ea1Var, zdf.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.H = radialProgressView;
        radialProgressView.setSize(cm.M(30.0f));
        this.H.setProgressColor(-1);
        this.H.setNoProgress(false);
        this.s.addView(this.H, zdf.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        m0(false, false);
        qsc qscVar = new qsc(this, new jr2(this, b), new kr2(this), new kr2(this));
        this.e = qscVar;
        qscVar.setClipToPadding(false);
        qsc qscVar2 = this.e;
        ksc kscVar = qscVar2.k3;
        kscVar.r = false;
        kscVar.s = true;
        qscVar2.y1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, zdf.c(-1.0f, -1));
        this.d.addView(this.actionBar, zdf.e(-1, -2, 48));
        ga1 ga1Var2 = this.d;
        kr2 kr2Var = new kr2(this);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(ga1Var2, kr2Var);
        ga1 ga1Var3 = this.d;
        this.fragmentView = ga1Var3;
        return ga1Var3;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.c) {
                this.N = chatFull;
                this.e.k3.O(true);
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

    @Override // ez5
    public final boolean f() {
        return true;
    }

    public final void g0() {
        this.b.a((this.h == this.n && TextUtils.equals(((uu0) this.r.b).getText().toString(), this.f)) ? false : true, true);
    }

    @Override // ez5
    public final qs8 getCloseIntoObject() {
        return null;
    }

    @Override // ez5
    public final String getInitialSearchString() {
        return ((uu0) this.r.b).getText().toString();
    }

    public final void h0(long j) {
        ep7.s1(this.currentAccount).Z2(j, this.c, true, false, new jr2(this, (byte) 0));
    }

    public final /* synthetic */ void i0() {
        this.K = null;
        ep7.s1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        m0(false, true);
        this.x.m(null, null, this.I, this.M);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(zqc zqcVar) {
        TLRPC.Chat M0;
        TLRPC.ChatPhoto chatPhoto;
        int i = zqcVar.d;
        byte b = 0;
        if (i == 140) {
            if (this.J.g() || (chatPhoto = (M0 = getMessagesController().M0(Long.valueOf(this.c))).photo) == null || chatPhoto.photo_big == null) {
                return;
            }
            qy5 qy5Var = null;
            PhotoViewer.q0().T1(null, this, null);
            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
            int i2 = chatPhoto2.dc_id;
            if (i2 != 0) {
                chatPhoto2.photo_big.dc_id = i2;
            }
            TLRPC.ChatFull chatFull = this.N;
            if (chatFull != null) {
                TLRPC.Photo photo = chatFull.chat_photo;
                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                    qy5Var = qy5.j(this.N.chat_photo.video_sizes.get(0), this.N.chat_photo);
                }
            }
            PhotoViewer.q0().m1(null, M0.photo.photo_big, null, qy5Var, null, null, null, 0, this.P, null, 0L, 0L, 0L, true, null, null);
            return;
        }
        if (i == 141) {
            this.J.n(this.K != null, new ir2(this, b), new h5((byte) 6), 0);
            return;
        }
        if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
            mj2 mj2Var = new mj2(bundle);
            mj2Var.J0(this.N);
            presentFragment(mj2Var);
            return;
        }
        if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 0);
            mj2 mj2Var2 = new mj2(bundle2);
            mj2Var2.J0(this.N);
            presentFragment(mj2Var2);
            return;
        }
        if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new yr2(bundle3));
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
            ek.r(this, false, this.M, null, false, true, true, false, new kr2(this));
            return;
        }
        if (i == 146) {
            ws2.e(this.O, this, this.currentAccount, this.M);
            return;
        }
        Object obj = zqcVar.H;
        if (obj instanceof TLRPC.Chat) {
            presentFragment(zw1.ka(-((TLRPC.Chat) obj).id));
        } else if (obj instanceof TLRPC.User) {
            presentFragment(zw1.ka(((TLRPC.User) obj).id));
        }
    }

    public final boolean k0(zqc zqcVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        Object obj = zqcVar.H;
        byte b = 1;
        if (!(obj instanceof TLRPC.Chat)) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                j = user.id;
                v = muc.v(user);
                TLRPC.Chat chat = this.M;
                z = chat != null && ((user.bot && user.bot_can_edit) || dg2.y(27, chat));
                z2 = false;
            }
            return false;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
        j = -chat2.id;
        boolean V = dg2.V(chat2);
        TLRPC.Chat chat3 = this.M;
        z = chat3 != null && (chat2.creator || dg2.y(27, chat3));
        z2 = V;
        v = false;
        boolean z3 = z;
        int b2 = ws2.b(this.currentAccount, j);
        boolean z4 = b2 == 1 || b2 == 2;
        if (z3 || z4) {
            y56 I = y56.I(this.d, null, view);
            I.l(R.drawable.msg_viewintopic, on6.M0(v ? 2131751869 : z2 ? 2131751868 : 2131751867, null), new hr2(this, j, b), z4);
            I.m(R.drawable.msg_cancel, new fo1(this, v, z2, j, (byte) 1), on6.M0(2131751874, null), z3, true);
            I.Z(this.e.b1(view, true));
            I.c0();
            return true;
        }
        return false;
    }

    public final void l0(boolean z) {
        if (this.n == z) {
            return;
        }
        hi9 hi9Var = (hi9) this.e.I1(v18.g2);
        if (hi9Var != null) {
            hi9Var.a(!z);
        }
        hi9 hi9Var2 = (hi9) this.e.I1(v18.f2);
        if (hi9Var2 != null) {
            hi9Var2.a(z);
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<ea1, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<ea1, Float>) property2, 0.0f));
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
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.c));
        this.M = M0;
        boolean z = M0 != null && ((tL_chatBannedRights = M0.default_banned_rights) == null || !tL_chatBannedRights.manage_linked_peers);
        this.h = z;
        this.n = z;
        this.N = getMessagesController().N0(this.c);
        fz5 fz5Var = new fz5(3, true, true);
        this.J = fz5Var;
        fz5Var.a = this;
        fz5Var.b = this;
        getNotificationCenter().b(this, v18.V);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v18.V);
        fz5 fz5Var = this.J;
        if (fz5Var != null) {
            fz5Var.c();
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
            y95 y95Var = this.a;
            if (y95Var != null) {
                y95Var.a(getThemedColor(j6c.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        fz5 fz5Var = this.J;
        if (fz5Var != null) {
            fz5Var.f = bundle.getString("path");
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        fz5 fz5Var = this.J;
        if (fz5Var != null && (str = fz5Var.f) != null) {
            bundle.putString("path", str);
        }
        ld ldVar = this.r;
        if (ldVar != null) {
            String obj = ((uu0) ldVar.b).getText().toString();
            if (obj.isEmpty()) {
                return;
            }
            bundle.putString("nameTextView", obj);
        }
    }

    @Override // ez5
    public final void a0() {
    }

    @Override // df4
    public final void z0(float f, int i) {
    }
}
