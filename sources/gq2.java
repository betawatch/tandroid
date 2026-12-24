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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class gq2 extends e implements uu5, tw7, nb4 {
    public RadialProgressView E;
    public ad0 F;
    public vu5 G;
    public TLRPC.FileLocation H;
    public w8 I;
    public TLRPC.Chat J;
    public TLRPC.ChatFull K;
    public final de[] L;
    public final eq2 M;
    public u55 a;
    public final mn0 b;
    public long c;
    public m91 d;
    public pmc e;
    public String f;
    public boolean h;
    public boolean n;
    public kd r;
    public fq2 s;
    public k91 w;
    public mf0 x;
    public AnimatorSet y;

    public gq2(Bundle bundle) {
        super(bundle);
        this.b = new mn0(0, this, a73.h, 320L, false);
        this.L = new de[1];
        this.M = new eq2(this);
    }

    @Override // uu5
    public final void I(float f) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // uu5
    public final void O(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // uu5
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.g3(new kj1(this, photoSize2, inputFile, inputFile2, videoSize, d, str, photoSize));
    }

    public final void Z() {
        this.b.a((this.h == this.n && TextUtils.equals(((cu0) this.r.b).getText().toString(), this.f)) ? false : true, true);
    }

    public final void a0(long j) {
        pk7.u1(this.currentAccount).a3(j, this.c, true, false, new cq2(this, (byte) 0));
    }

    public final /* synthetic */ void b0() {
        this.H = null;
        pk7.u1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        f0(false, true);
        this.x.n(null, null, this.F, this.J);
    }

    public final void c0(ykc ykcVar) {
        TLRPC.Chat M0;
        TLRPC.ChatPhoto chatPhoto;
        int i = ykcVar.d;
        byte b = 0;
        if (i == 140) {
            if (this.G.g() || (chatPhoto = (M0 = getMessagesController().M0(Long.valueOf(this.c))).photo) == null || chatPhoto.photo_big == null) {
                return;
            }
            gu5 gu5Var = null;
            PhotoViewer.s0().U1(null, this, null);
            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
            int i2 = chatPhoto2.dc_id;
            if (i2 != 0) {
                chatPhoto2.photo_big.dc_id = i2;
            }
            TLRPC.ChatFull chatFull = this.K;
            if (chatFull != null) {
                TLRPC.Photo photo = chatFull.chat_photo;
                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                    gu5Var = gu5.j(this.K.chat_photo.video_sizes.get(0), this.K.chat_photo);
                }
            }
            PhotoViewer.s0().n1(null, M0.photo.photo_big, null, gu5Var, null, null, null, 0, this.M, null, 0L, 0L, 0L, true, null, null);
            return;
        }
        if (i == 141) {
            this.G.n(this.H != null, new bq2(this, b), new h5((byte) 6), 0);
            return;
        }
        if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
            ji2 ji2Var = new ji2(bundle);
            ji2Var.C0(this.K);
            presentFragment(ji2Var);
            return;
        }
        if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 0);
            ji2 ji2Var2 = new ji2(bundle2);
            ji2Var2.C0(this.K);
            presentFragment(ji2Var2);
            return;
        }
        if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new rq2(bundle3));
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
            dk.r(this, false, this.J, null, false, true, true, false, new dq2(this));
            return;
        }
        if (i == 146) {
            pr2.e(this.L, this, this.currentAccount, this.J);
            return;
        }
        Object obj = ykcVar.H;
        if (obj instanceof TLRPC.Chat) {
            presentFragment(zv1.fa(-((TLRPC.Chat) obj).id));
        } else if (obj instanceof TLRPC.User) {
            presentFragment(zv1.fa(((TLRPC.User) obj).id));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.actionBar.setBackButtonDrawable(new pe0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        byte b2 = 2;
        this.actionBar.setActionBarMenuOnItemClick(new ui2(this, b2));
        u55 u55Var = new u55();
        this.a = u55Var;
        u55Var.a(getThemedColor(p0c.X5));
        this.actionBar.S(new sm0(u55Var, u55Var, u55Var), v7e.p(this.resourceProvider), false);
        this.actionBar.R0 = true;
        m91 m91Var = new m91(this, context);
        this.d = m91Var;
        r1c.h(p0c.U6, null, m91Var);
        this.F = new ad0(this.J);
        fq2 fq2Var = new fq2(context);
        this.s = fq2Var;
        fq2Var.a.g(this.J, this.F);
        this.x = this.s.a;
        String l = qi3.l(this.J);
        this.f = l;
        k0c k0cVar = this.resourceProvider;
        kd kdVar = new kd(context, (byte) 15);
        cu0 cu0Var = new cu0(context, b2);
        kdVar.b = cu0Var;
        r1c.X(cu0Var, p0c.A6, k0cVar);
        r1c.G(cu0Var, p0c.Rc, k0cVar);
        r1c.D(cu0Var, p0c.B6, k0cVar);
        cu0Var.setTextSize(1, 16.0f);
        cu0Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        cu0Var.setBackground(null);
        cu0Var.setImeOptions(cu0Var.getImeOptions() | TLObject.FLAG_28);
        cu0Var.setInputType(cu0Var.getInputType() | TLObject.FLAG_14);
        cu0Var.setPadding(bm.M(4.0f), bm.M(10.0f), bm.M(4.0f), bm.M(11.0f));
        cu0Var.setMinHeight(bm.M(50.0f));
        kdVar.addView(cu0Var, o6f.d(-1, -2.0f, (wi6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = kdVar;
        cu0Var.setText(l);
        ((cu0) this.r.b).setSelection(l.length());
        ((cu0) this.r.b).addTextChangedListener(new d7(this, (byte) 14));
        w8 w8Var = new w8(this, context);
        this.I = w8Var;
        r1c.X(w8Var, p0c.Bi, getResourceProvider());
        this.I.setText(wi6.M0(2131745536, null));
        this.I.setTypeface(bm.o());
        this.I.setTextSize(1, 14.0f);
        this.I.setGravity(17);
        this.I.setVisibility(8);
        this.I.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        this.I.setOnClickListener(new u81(this, (byte) 18));
        cdf.a(this.I);
        this.actionBar.addView(this.I, o6f.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        k91 k91Var = new k91(this, context);
        this.w = k91Var;
        this.s.addView(k91Var, o6f.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.E = radialProgressView;
        radialProgressView.setSize(bm.M(30.0f));
        this.E.setProgressColor(-1);
        this.E.setNoProgress(false);
        this.s.addView(this.E, o6f.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        f0(false, false);
        pmc pmcVar = new pmc(this, new cq2(this, b), new dq2(this), new dq2(this));
        this.e = pmcVar;
        pmcVar.setClipToPadding(false);
        pmc pmcVar2 = this.e;
        jmc jmcVar = pmcVar2.g3;
        jmcVar.r = false;
        jmcVar.s = true;
        pmcVar2.z1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, o6f.c(-1.0f, -1));
        this.d.addView(this.actionBar, o6f.e(-1, -2, 48));
        m91 m91Var2 = this.d;
        dq2 dq2Var = new dq2(this);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(m91Var2, dq2Var);
        m91 m91Var3 = this.d;
        this.fragmentView = m91Var3;
        return m91Var3;
    }

    @Override // uu5
    public final boolean d() {
        return true;
    }

    public final boolean d0(ykc ykcVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        Object obj = ykcVar.H;
        byte b = 1;
        if (!(obj instanceof TLRPC.Chat)) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                j = user.id;
                v = moc.v(user);
                TLRPC.Chat chat = this.J;
                z = chat != null && ((user.bot && user.bot_can_edit) || bf2.y(27, chat));
                z2 = false;
            }
            return false;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
        j = -chat2.id;
        boolean V = bf2.V(chat2);
        TLRPC.Chat chat3 = this.J;
        z = chat3 != null && (chat2.creator || bf2.y(27, chat3));
        z2 = V;
        v = false;
        boolean z3 = z;
        int b2 = pr2.b(this.currentAccount, j);
        boolean z4 = b2 == 1 || b2 == 2;
        if (z3 || z4) {
            g16 I = g16.I(this.d, null, view);
            I.l(R.drawable.msg_viewintopic, wi6.M0(v ? 2131751866 : z2 ? 2131751865 : 2131751864, null), new aq2(this, j, b), z4);
            I.m(R.drawable.msg_cancel, new hn1(this, v, z2, j, (byte) 1), wi6.M0(2131751871, null), z3, true);
            I.Z(this.e.c1(view, true));
            I.c0();
            return true;
        }
        return false;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.c) {
                this.K = chatFull;
                this.e.g3.O(true);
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

    public final void e0(boolean z) {
        if (this.n == z) {
            return;
        }
        id9 id9Var = (id9) this.e.J1(xw7.g2);
        if (id9Var != null) {
            id9Var.a(!z);
        }
        id9 id9Var2 = (id9) this.e.J1(xw7.f2);
        if (id9Var2 != null) {
            id9Var2.a(z);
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<k91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<k91, Float>) property2, 0.0f));
        }
        this.y.setDuration(180L);
        this.y.addListener(new a8((byte) 22, (Object) this, z));
        this.y.start();
    }

    @Override // uu5
    public final rn8 getCloseIntoObject() {
        return null;
    }

    @Override // uu5
    public final String getInitialSearchString() {
        return ((cu0) this.r.b).getText().toString();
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
        vu5 vu5Var = new vu5(3, true, true);
        this.G = vu5Var;
        vu5Var.a = this;
        vu5Var.b = this;
        getNotificationCenter().b(this, xw7.V);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, xw7.V);
        vu5 vu5Var = this.G;
        if (vu5Var != null) {
            vu5Var.c();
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
            u55 u55Var = this.a;
            if (u55Var != null) {
                u55Var.a(getThemedColor(p0c.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        vu5 vu5Var = this.G;
        if (vu5Var != null) {
            vu5Var.f = bundle.getString("path");
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        vu5 vu5Var = this.G;
        if (vu5Var != null && (str = vu5Var.f) != null) {
            bundle.putString("path", str);
        }
        kd kdVar = this.r;
        if (kdVar != null) {
            String obj = ((cu0) kdVar.b).getText().toString();
            if (obj.isEmpty()) {
                return;
            }
            bundle.putString("nameTextView", obj);
        }
    }

    @Override // uu5
    public final boolean x() {
        return false;
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        this.I.setAlpha(f);
        this.I.setScaleX(bm.V1(0.75f, 1.0f, f));
        this.I.setScaleY(bm.V1(0.75f, 1.0f, f));
        this.I.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // uu5
    public final void T() {
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
