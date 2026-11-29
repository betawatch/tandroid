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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dp2 extends e implements tp5, kp7, v94 {
    public RadialProgressView E;
    public rc0 F;
    public up5 G;
    public TLRPC.FileLocation H;
    public t8 I;
    public TLRPC.Chat J;
    public TLRPC.ChatFull K;
    public final ie[] L;
    public final bp2 M;
    public h15 a;
    public final fn0 b;
    public long c;
    public d91 d;
    public scc e;
    public String f;
    public boolean h;
    public boolean n;
    public zd r;
    public cp2 s;
    public b91 w;
    public df0 x;
    public AnimatorSet y;

    public dp2(Bundle bundle) {
        super(bundle);
        this.b = new fn0(0, this, r53.h, 320L, false);
        this.L = new ie[1];
        this.M = new bp2(this);
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        this.I.setAlpha(f);
        this.I.setScaleX(hm.R1(0.75f, 1.0f, f));
        this.I.setScaleY(hm.R1(0.75f, 1.0f, f));
        this.I.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // tp5
    public final void H(float f) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // tp5
    public final void O(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // tp5
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hm.c3(new yi1(this, photoSize2, inputFile, inputFile2, videoSize, d, str, photoSize));
    }

    public final void Z() {
        this.b.a((this.h == this.n && TextUtils.equals(((wc) this.r.b).getText().toString(), this.f)) ? false : true, true);
    }

    public final void a0(long j) {
        ye7.t1(this.currentAccount).a3(j, this.c, true, false, new zo2(this, (byte) 0));
    }

    public final /* synthetic */ void b0() {
        this.H = null;
        ye7.t1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        f0(false, true);
        this.x.n(null, null, this.F, this.J);
    }

    public final void c0(ebc ebcVar) {
        TLRPC.Chat N0;
        TLRPC.ChatPhoto chatPhoto;
        int i = ebcVar.d;
        byte b = 0;
        if (i == 140) {
            if (this.G.g() || (chatPhoto = (N0 = getMessagesController().N0(Long.valueOf(this.c))).photo) == null || chatPhoto.photo_big == null) {
                return;
            }
            ep5 ep5Var = null;
            PhotoViewer.r0().T1(null, this, null);
            TLRPC.ChatPhoto chatPhoto2 = N0.photo;
            int i2 = chatPhoto2.dc_id;
            if (i2 != 0) {
                chatPhoto2.photo_big.dc_id = i2;
            }
            TLRPC.ChatFull chatFull = this.K;
            if (chatFull != null) {
                TLRPC.Photo photo = chatFull.chat_photo;
                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                    ep5Var = ep5.j(this.K.chat_photo.video_sizes.get(0), this.K.chat_photo);
                }
            }
            PhotoViewer.r0().m1(null, N0.photo.photo_big, null, ep5Var, null, null, null, 0, this.M, null, 0L, 0L, 0L, true, null, null);
            return;
        }
        if (i == 141) {
            this.G.n(this.H != null, new yo2(this, b), new h5((byte) 6), 0);
            return;
        }
        if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
            hh2 hh2Var = new hh2(bundle);
            hh2Var.B0(this.K);
            presentFragment(hh2Var);
            return;
        }
        if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 0);
            hh2 hh2Var2 = new hh2(bundle2);
            hh2Var2.B0(this.K);
            presentFragment(hh2Var2);
            return;
        }
        if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new op2(bundle3));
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
            jk.r(this, false, this.J, null, false, true, true, false, new ap2(this));
            return;
        }
        if (i == 146) {
            mq2.e(this.L, this, this.currentAccount, this.J);
            return;
        }
        Object obj = ebcVar.H;
        if (obj instanceof TLRPC.Chat) {
            presentFragment(zv1.ha(-((TLRPC.Chat) obj).id));
        } else if (obj instanceof TLRPC.User) {
            presentFragment(zv1.ha(((TLRPC.User) obj).id));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.actionBar.setBackButtonDrawable(new ge0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 2));
        h15 h15Var = new h15();
        this.a = h15Var;
        h15Var.a(getThemedColor(brb.d6));
        this.actionBar.Q(new lm0(h15Var, h15Var, h15Var), swd.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        d91 d91Var = new d91(this, context);
        this.d = d91Var;
        asb.h(brb.a7, null, d91Var);
        this.F = new rc0(this.J);
        cp2 cp2Var = new cp2(context);
        this.s = cp2Var;
        cp2Var.a.g(this.J, this.F);
        this.x = this.s.a;
        String l = fh3.l(this.J);
        this.f = l;
        wqb wqbVar = this.resourceProvider;
        zd zdVar = new zd(context, (byte) 15);
        wc wcVar = new wc(context, (byte) 3);
        zdVar.b = wcVar;
        asb.X(wcVar, brb.G6, wqbVar);
        asb.G(wcVar, brb.Xc, wqbVar);
        asb.D(wcVar, brb.H6, wqbVar);
        wcVar.setTextSize(1, 16.0f);
        wcVar.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        wcVar.setBackground(null);
        wcVar.setImeOptions(wcVar.getImeOptions() | TLObject.FLAG_28);
        wcVar.setInputType(wcVar.getInputType() | TLObject.FLAG_14);
        wcVar.setPadding(hm.L(4.0f), hm.L(10.0f), hm.L(4.0f), hm.L(11.0f));
        wcVar.setMinHeight(hm.L(50.0f));
        zdVar.addView(wcVar, dve.d(-1, -2.0f, (nd6.a0 ? (byte) 5 : (byte) 3) | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = zdVar;
        wcVar.setText(l);
        ((wc) this.r.b).setSelection(l.length());
        ((wc) this.r.b).addTextChangedListener(new b7(this, (byte) 16));
        t8 t8Var = new t8(this, context);
        this.I = t8Var;
        asb.X(t8Var, brb.Ji, getResourceProvider());
        this.I.setText(nd6.M0(2131745642, null));
        this.I.setTypeface(hm.o());
        this.I.setTextSize(1, 14.0f);
        this.I.setGravity(17);
        this.I.setVisibility(8);
        this.I.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        this.I.setOnClickListener(new l81(this, (byte) 18));
        s1f.a(this.I);
        this.actionBar.addView(this.I, dve.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        b91 b91Var = new b91(this, context);
        this.w = b91Var;
        this.s.addView(b91Var, dve.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.E = radialProgressView;
        radialProgressView.setSize(hm.L(30.0f));
        this.E.setProgressColor(-1);
        this.E.setNoProgress(false);
        this.s.addView(this.E, dve.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        f0(false, false);
        scc sccVar = new scc(this, new zo2(this, b), new ap2(this), new ap2(this));
        this.e = sccVar;
        sccVar.setClipToPadding(false);
        scc sccVar2 = this.e;
        ncc nccVar = sccVar2.g3;
        nccVar.r = false;
        nccVar.s = true;
        sccVar2.t1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, dve.c(-1.0f, -1));
        this.d.addView(this.actionBar, dve.e(-1, -2, 48));
        d91 d91Var2 = this.d;
        ap2 ap2Var = new ap2(this);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(d91Var2, ap2Var);
        d91 d91Var3 = this.d;
        this.fragmentView = d91Var3;
        return d91Var3;
    }

    public final boolean d0(ebc ebcVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        Object obj = ebcVar.H;
        byte b = 1;
        if (!(obj instanceof TLRPC.Chat)) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                j = user.id;
                v = nec.v(user);
                TLRPC.Chat chat = this.J;
                z = chat != null && ((user.bot && user.bot_can_edit) || de2.y(27, chat));
                z2 = false;
            }
            return false;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
        j = -chat2.id;
        boolean V = de2.V(chat2);
        TLRPC.Chat chat3 = this.J;
        z = chat3 != null && (chat2.creator || de2.y(27, chat3));
        z2 = V;
        v = false;
        boolean z3 = z;
        int b2 = mq2.b(this.currentAccount, j);
        boolean z4 = b2 == 1 || b2 == 2;
        if (z3 || z4) {
            bw5 G = bw5.G(this.d, null, view);
            G.k(R.drawable.msg_viewintopic, nd6.M0(v ? 2131751843 : z2 ? 2131751842 : 2131751841, null), new xo2(this, j, b), z4);
            G.l(R.drawable.msg_cancel, new cn1(this, v, z2, j, (byte) 1), nd6.M0(2131751848, null), z3, true);
            G.X(this.e.X0(view, true));
            G.a0();
            return true;
        }
        return false;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.T) {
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
        w49 w49Var = (w49) this.e.D1(op7.g2);
        if (w49Var != null) {
            w49Var.a(!z);
        }
        w49 w49Var2 = (w49) this.e.D1(op7.f2);
        if (w49Var2 != null) {
            w49Var2.a(z);
        }
        this.n = z;
        Z();
    }

    @Override // tp5
    public final boolean f() {
        return true;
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<b91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<b91, Float>) property2, 0.0f));
        }
        this.y.setDuration(180L);
        this.y.addListener(new y7((byte) 23, (Object) this, z));
        this.y.start();
    }

    @Override // tp5
    public final pf8 getCloseIntoObject() {
        return null;
    }

    @Override // tp5
    public final String getInitialSearchString() {
        return ((wc) this.r.b).getText().toString();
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
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(this.c));
        this.J = N0;
        boolean z = N0 != null && ((tL_chatBannedRights = N0.default_banned_rights) == null || !tL_chatBannedRights.manage_linked_peers);
        this.h = z;
        this.n = z;
        this.K = getMessagesController().O0(this.c);
        up5 up5Var = new up5(3, true, true);
        this.G = up5Var;
        up5Var.a = this;
        up5Var.b = this;
        getNotificationCenter().b(this, op7.T);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, op7.T);
        up5 up5Var = this.G;
        if (up5Var != null) {
            up5Var.c();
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
            h15 h15Var = this.a;
            if (h15Var != null) {
                h15Var.a(getThemedColor(brb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        up5 up5Var = this.G;
        if (up5Var != null) {
            up5Var.f = bundle.getString("path");
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        up5 up5Var = this.G;
        if (up5Var != null && (str = up5Var.f) != null) {
            bundle.putString("path", str);
        }
        zd zdVar = this.r;
        if (zdVar != null) {
            String obj = ((wc) zdVar.b).getText().toString();
            if (obj.isEmpty()) {
                return;
            }
            bundle.putString("nameTextView", obj);
        }
    }

    @Override // tp5
    public final boolean w() {
        return false;
    }

    @Override // tp5
    public final void T() {
    }

    @Override // v94
    public final void X(float f, int i) {
    }
}
