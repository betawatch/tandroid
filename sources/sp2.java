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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class sp2 extends e implements hs5, ut7, wa4 {
    public RadialProgressView E;
    public uc0 F;
    public is5 G;
    public TLRPC.FileLocation H;
    public v8 I;
    public TLRPC.Chat J;
    public TLRPC.ChatFull K;
    public final wd[] L;
    public final qp2 M;
    public n35 a;
    public final in0 b;
    public long c;
    public g91 d;
    public mhc e;
    public String f;
    public boolean h;
    public boolean n;
    public ld r;
    public rp2 s;
    public e91 w;
    public gf0 x;
    public AnimatorSet y;

    public sp2(Bundle bundle) {
        super(bundle);
        this.b = new in0(0, this, n63.h, 320L, false);
        this.L = new wd[1];
        this.M = new qp2(this);
    }

    @Override // hs5
    public final void I(float f) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // hs5
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // hs5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        ul.e3(new fj1(this, photoSize2, inputFile, inputFile2, videoSize, d, str, photoSize));
    }

    public final void Z() {
        this.b.a((this.h == this.n && TextUtils.equals(((bu0) this.r.b).getText().toString(), this.f)) ? false : true, true);
    }

    public final void a0(long j) {
        qh7.s1(this.currentAccount).Z2(j, this.c, true, false, new op2(this, (byte) 0));
    }

    public final /* synthetic */ void b0() {
        this.H = null;
        qh7.s1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        f0(false, true);
        this.x.n(null, null, this.F, this.J);
    }

    public final void c0(yfc yfcVar) {
        TLRPC.Chat M0;
        TLRPC.ChatPhoto chatPhoto;
        int i = yfcVar.d;
        byte b = 0;
        if (i == 140) {
            if (this.G.g() || (chatPhoto = (M0 = getMessagesController().M0(Long.valueOf(this.c))).photo) == null || chatPhoto.photo_big == null) {
                return;
            }
            sr5 sr5Var = null;
            PhotoViewer.r0().T1(null, this, null);
            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
            int i2 = chatPhoto2.dc_id;
            if (i2 != 0) {
                chatPhoto2.photo_big.dc_id = i2;
            }
            TLRPC.ChatFull chatFull = this.K;
            if (chatFull != null) {
                TLRPC.Photo photo = chatFull.chat_photo;
                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                    sr5Var = sr5.j(this.K.chat_photo.video_sizes.get(0), this.K.chat_photo);
                }
            }
            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, sr5Var, null, null, null, 0, this.M, null, 0L, 0L, 0L, true, null, null);
            return;
        }
        if (i == 141) {
            this.G.n(this.H != null, new np2(this, b), new h5((byte) 6), 0);
            return;
        }
        if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
            wh2 wh2Var = new wh2(bundle);
            wh2Var.B0(this.K);
            presentFragment(wh2Var);
            return;
        }
        if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 0);
            wh2 wh2Var2 = new wh2(bundle2);
            wh2Var2.B0(this.K);
            presentFragment(wh2Var2);
            return;
        }
        if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new dq2(bundle3));
            return;
        }
        if (i == 150) {
            e0(true);
            return;
        }
        if (i == 151) {
            e0(false);
            return;
        }
        if (i == 145) {
            xj.r(this, false, this.J, null, false, true, true, false, new pp2(this));
            return;
        }
        if (i == 146) {
            br2.e(this.L, this, this.currentAccount, this.J);
            return;
        }
        Object obj = yfcVar.H;
        if (obj instanceof TLRPC.Chat) {
            presentFragment(gw1.ga(-((TLRPC.Chat) obj).id));
        } else if (obj instanceof TLRPC.User) {
            presentFragment(gw1.ga(((TLRPC.User) obj).id));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.actionBar.setBackButtonDrawable(new je0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new jp2(this, b));
        n35 n35Var = new n35();
        this.a = n35Var;
        n35Var.a(getThemedColor(svb.d6));
        this.actionBar.T(new nm0(n35Var, n35Var, n35Var), c2e.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        g91 g91Var = new g91(this, context);
        this.d = g91Var;
        qwb.h(svb.a7, null, g91Var);
        this.F = new uc0(this.J);
        rp2 rp2Var = new rp2(context);
        this.s = rp2Var;
        rp2Var.a.g(this.J, this.F);
        this.x = this.s.a;
        String l = ai3.l(this.J);
        this.f = l;
        nvb nvbVar = this.resourceProvider;
        byte b2 = 15;
        ld ldVar = new ld(context, b2);
        bu0 bu0Var = new bu0(context, (byte) 2);
        ldVar.b = bu0Var;
        qwb.X(bu0Var, svb.G6, nvbVar);
        qwb.G(bu0Var, svb.Xc, nvbVar);
        qwb.D(bu0Var, svb.H6, nvbVar);
        bu0Var.setTextSize(1, 16.0f);
        bu0Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        bu0Var.setBackground(null);
        bu0Var.setImeOptions(bu0Var.getImeOptions() | TLObject.FLAG_28);
        bu0Var.setInputType(bu0Var.getInputType() | TLObject.FLAG_14);
        bu0Var.setPadding(ul.M(4.0f), ul.M(10.0f), ul.M(4.0f), ul.M(11.0f));
        bu0Var.setMinHeight(ul.M(50.0f));
        ldVar.addView(bu0Var, n0f.d(-1, -2.0f, (fg6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = ldVar;
        bu0Var.setText(l);
        ((bu0) this.r.b).setSelection(l.length());
        ((bu0) this.r.b).addTextChangedListener(new d7(this, b2));
        v8 v8Var = new v8(this, context);
        this.I = v8Var;
        qwb.X(v8Var, svb.Hi, getResourceProvider());
        this.I.setText(fg6.M0(2131745619, null));
        this.I.setTypeface(ul.o());
        this.I.setTextSize(1, 14.0f);
        this.I.setGravity(17);
        this.I.setVisibility(8);
        this.I.setPadding(ul.M(12.0f), 0, ul.M(12.0f), 0);
        this.I.setOnClickListener(new x91(this, (byte) 17));
        b7f.a(this.I);
        this.actionBar.addView(this.I, n0f.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        e91 e91Var = new e91(this, context);
        this.w = e91Var;
        this.s.addView(e91Var, n0f.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.E = radialProgressView;
        radialProgressView.setSize(ul.M(30.0f));
        this.E.setProgressColor(-1);
        this.E.setNoProgress(false);
        this.s.addView(this.E, n0f.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        f0(false, false);
        mhc mhcVar = new mhc(this, new op2(this, b), new pp2(this), new pp2(this));
        this.e = mhcVar;
        mhcVar.setClipToPadding(false);
        mhc mhcVar2 = this.e;
        hhc hhcVar = mhcVar2.h3;
        hhcVar.r = false;
        hhcVar.s = true;
        mhcVar2.y1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, n0f.c(-1.0f, -1));
        this.d.addView(this.actionBar, n0f.e(-1, -2, 48));
        g91 g91Var2 = this.d;
        pp2 pp2Var = new pp2(this);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(g91Var2, pp2Var);
        g91 g91Var3 = this.d;
        this.fragmentView = g91Var3;
        return g91Var3;
    }

    public final boolean d0(yfc yfcVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        Object obj = yfcVar.H;
        byte b = 1;
        if (!(obj instanceof TLRPC.Chat)) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                j = user.id;
                v = ijc.v(user);
                TLRPC.Chat chat = this.J;
                z = chat != null && ((user.bot && user.bot_can_edit) || se2.y(27, chat));
                z2 = false;
            }
            return false;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
        j = -chat2.id;
        boolean V = se2.V(chat2);
        TLRPC.Chat chat3 = this.J;
        z = chat3 != null && (chat2.creator || se2.y(27, chat3));
        z2 = V;
        v = false;
        boolean z3 = z;
        int b2 = br2.b(this.currentAccount, j);
        boolean z4 = b2 == 1 || b2 == 2;
        if (z3 || z4) {
            sy5 I = sy5.I(this.d, null, view);
            I.l(R.drawable.msg_viewintopic, fg6.M0(v ? 2131751868 : z2 ? 2131751867 : 2131751866, null), new mp2(this, j, b), z4);
            I.m(R.drawable.msg_cancel, new jn1(this, v, z2, j, (byte) 1), fg6.M0(2131751873, null), z3, true);
            I.Z(this.e.a1(view, true));
            I.c0();
            return true;
        }
        return false;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.c) {
                this.K = chatFull;
                this.e.h3.O(true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        if (this.G.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return dialog != this.G.c && super.dismissDialogOnPause(dialog);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // hs5
    public final boolean e() {
        return true;
    }

    public final void e0(boolean z) {
        if (this.n == z) {
            return;
        }
        j99 j99Var = (j99) this.e.I1(yt7.g2);
        if (j99Var != null) {
            j99Var.a(!z);
        }
        j99 j99Var2 = (j99) this.e.I1(yt7.f2);
        if (j99Var2 != null) {
            j99Var2.a(z);
        }
        this.n = z;
        Z();
    }

    public final void f0(boolean z, boolean z2) {
        if (this.E == null) {
            return;
        }
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.y = null;
        }
        if (!z2) {
            RadialProgressView radialProgressView = this.E;
            if (z) {
                radialProgressView.setAlpha(1.0f);
                this.E.setVisibility(0);
                this.w.setAlpha(1.0f);
                this.w.setVisibility(0);
                return;
            }
            radialProgressView.setAlpha(0.0f);
            this.E.setVisibility(4);
            this.w.setAlpha(0.0f);
            this.w.setVisibility(4);
            return;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.y = animatorSet2;
        RadialProgressView radialProgressView2 = this.E;
        if (z) {
            radialProgressView2.setVisibility(0);
            this.w.setVisibility(0);
            AnimatorSet animatorSet3 = this.y;
            RadialProgressView radialProgressView3 = this.E;
            Property property = View.ALPHA;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<e91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<e91, Float>) property2, 0.0f));
        }
        this.y.setDuration(180L);
        this.y.addListener(new a8((byte) 23, (Object) this, z));
        this.y.start();
    }

    @Override // hs5
    public final xj8 getCloseIntoObject() {
        return null;
    }

    @Override // hs5
    public final String getInitialSearchString() {
        return ((bu0) this.r.b).getText().toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.G.h(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        this.c = this.arguments.getLong("community_id", 0L);
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.c));
        this.J = M0;
        boolean z = M0 != null && ((tL_chatBannedRights = M0.default_banned_rights) == null || !tL_chatBannedRights.manage_linked_peers);
        this.h = z;
        this.n = z;
        this.K = getMessagesController().N0(this.c);
        is5 is5Var = new is5(3, true, true);
        this.G = is5Var;
        is5Var.a = this;
        is5Var.b = this;
        getNotificationCenter().b(this, yt7.V);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yt7.V);
        is5 is5Var = this.G;
        if (is5Var != null) {
            is5Var.c();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        this.G.i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        this.G.j(i, strArr, iArr);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        this.G.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            n35 n35Var = this.a;
            if (n35Var != null) {
                n35Var.a(getThemedColor(svb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        this.I.setAlpha(f);
        this.I.setScaleX(ul.T1(0.75f, 1.0f, f));
        this.I.setScaleY(ul.T1(0.75f, 1.0f, f));
        this.I.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        is5 is5Var = this.G;
        if (is5Var != null) {
            is5Var.f = bundle.getString("path");
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        is5 is5Var = this.G;
        if (is5Var != null && (str = is5Var.f) != null) {
            bundle.putString("path", str);
        }
        ld ldVar = this.r;
        if (ldVar != null) {
            String obj = ((bu0) ldVar.b).getText().toString();
            if (obj.isEmpty()) {
                return;
            }
            bundle.putString("nameTextView", obj);
        }
    }

    @Override // hs5
    public final boolean y() {
        return false;
    }

    @Override // hs5
    public final void U() {
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
