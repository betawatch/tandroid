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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class op2 extends e implements as5, nt7, sa4 {
    public RadialProgressView E;
    public pc0 F;
    public bs5 G;
    public TLRPC.FileLocation H;
    public u8 I;
    public TLRPC.Chat J;
    public TLRPC.ChatFull K;
    public final qd[] L;
    public final mp2 M;
    public h35 a;
    public final dn0 b;
    public long c;
    public b91 d;
    public fhc e;
    public String f;
    public boolean h;
    public boolean n;
    public hd r;
    public np2 s;
    public z81 w;
    public bf0 x;
    public AnimatorSet y;

    public op2(Bundle bundle) {
        super(bundle);
        this.b = new dn0(0, this, j63.h, 320L, false);
        this.L = new qd[1];
        this.M = new mp2(this);
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        this.I.setAlpha(f);
        this.I.setScaleX(pl.T1(0.75f, 1.0f, f));
        this.I.setScaleY(pl.T1(0.75f, 1.0f, f));
        this.I.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // as5
    public final void I(float f) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // as5
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // as5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        pl.e3(new zi1(this, photoSize2, inputFile, inputFile2, videoSize, d, str, photoSize));
    }

    public final void Z() {
        this.b.a((this.h == this.n && TextUtils.equals(((wt0) this.r.b).getText().toString(), this.f)) ? false : true, true);
    }

    public final void a0(long j) {
        kh7.s1(this.currentAccount).Z2(j, this.c, true, false, new kp2(this, (byte) 0));
    }

    public final /* synthetic */ void b0() {
        this.H = null;
        kh7.s1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        f0(false, true);
        this.x.n(null, null, this.F, this.J);
    }

    public final void c0(rfc rfcVar) {
        TLRPC.Chat M0;
        TLRPC.ChatPhoto chatPhoto;
        int i = rfcVar.d;
        byte b = 0;
        if (i == 140) {
            if (this.G.g() || (chatPhoto = (M0 = getMessagesController().M0(Long.valueOf(this.c))).photo) == null || chatPhoto.photo_big == null) {
                return;
            }
            lr5 lr5Var = null;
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
                    lr5Var = lr5.j(this.K.chat_photo.video_sizes.get(0), this.K.chat_photo);
                }
            }
            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, lr5Var, null, null, null, 0, this.M, null, 0L, 0L, 0L, true, null, null);
            return;
        }
        if (i == 141) {
            this.G.n(this.H != null, new jp2(this, b), new h5((byte) 6), 0);
            return;
        }
        if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
            rh2 rh2Var = new rh2(bundle);
            rh2Var.B0(this.K);
            presentFragment(rh2Var);
            return;
        }
        if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 0);
            rh2 rh2Var2 = new rh2(bundle2);
            rh2Var2.B0(this.K);
            presentFragment(rh2Var2);
            return;
        }
        if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new zp2(bundle3));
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
            rj.r(this, false, this.J, null, false, true, true, false, new lp2(this));
            return;
        }
        if (i == 146) {
            xq2.e(this.L, this, this.currentAccount, this.J);
            return;
        }
        Object obj = rfcVar.H;
        if (obj instanceof TLRPC.Chat) {
            presentFragment(bw1.ga(-((TLRPC.Chat) obj).id));
        } else if (obj instanceof TLRPC.User) {
            presentFragment(bw1.ga(((TLRPC.User) obj).id));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.actionBar.setBackButtonDrawable(new ee0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new fp2(this, b));
        h35 h35Var = new h35();
        this.a = h35Var;
        h35Var.a(getThemedColor(lvb.d6));
        this.actionBar.T(new jm0(h35Var, h35Var, h35Var), x1e.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        b91 b91Var = new b91(this, context);
        this.d = b91Var;
        jwb.h(lvb.a7, null, b91Var);
        this.F = new pc0(this.J);
        np2 np2Var = new np2(context);
        this.s = np2Var;
        np2Var.a.g(this.J, this.F);
        this.x = this.s.a;
        String l = uh3.l(this.J);
        this.f = l;
        hvb hvbVar = this.resourceProvider;
        byte b2 = 15;
        hd hdVar = new hd(context, b2);
        wt0 wt0Var = new wt0(context, (byte) 2);
        hdVar.b = wt0Var;
        jwb.X(wt0Var, lvb.G6, hvbVar);
        jwb.G(wt0Var, lvb.Xc, hvbVar);
        jwb.D(wt0Var, lvb.H6, hvbVar);
        wt0Var.setTextSize(1, 16.0f);
        wt0Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        wt0Var.setBackground(null);
        wt0Var.setImeOptions(wt0Var.getImeOptions() | TLObject.FLAG_28);
        wt0Var.setInputType(wt0Var.getInputType() | TLObject.FLAG_14);
        wt0Var.setPadding(pl.M(4.0f), pl.M(10.0f), pl.M(4.0f), pl.M(11.0f));
        wt0Var.setMinHeight(pl.M(50.0f));
        hdVar.addView(wt0Var, j0f.d(-1, -2.0f, (ag6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = hdVar;
        wt0Var.setText(l);
        ((wt0) this.r.b).setSelection(l.length());
        ((wt0) this.r.b).addTextChangedListener(new c7(this, b2));
        u8 u8Var = new u8(this, context);
        this.I = u8Var;
        jwb.X(u8Var, lvb.Ji, getResourceProvider());
        this.I.setText(ag6.M0(2131745618, null));
        this.I.setTypeface(pl.o());
        this.I.setTextSize(1, 14.0f);
        this.I.setGravity(17);
        this.I.setVisibility(8);
        this.I.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        this.I.setOnClickListener(new s91(this, (byte) 17));
        x6f.a(this.I);
        this.actionBar.addView(this.I, j0f.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        z81 z81Var = new z81(this, context);
        this.w = z81Var;
        this.s.addView(z81Var, j0f.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.E = radialProgressView;
        radialProgressView.setSize(pl.M(30.0f));
        this.E.setProgressColor(-1);
        this.E.setNoProgress(false);
        this.s.addView(this.E, j0f.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        f0(false, false);
        fhc fhcVar = new fhc(this, new kp2(this, b), new lp2(this), new lp2(this));
        this.e = fhcVar;
        fhcVar.setClipToPadding(false);
        fhc fhcVar2 = this.e;
        ahc ahcVar = fhcVar2.g3;
        ahcVar.r = false;
        ahcVar.s = true;
        fhcVar2.x1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, j0f.c(-1.0f, -1));
        this.d.addView(this.actionBar, j0f.e(-1, -2, 48));
        b91 b91Var2 = this.d;
        lp2 lp2Var = new lp2(this);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(b91Var2, lp2Var);
        b91 b91Var3 = this.d;
        this.fragmentView = b91Var3;
        return b91Var3;
    }

    @Override // as5
    public final boolean d() {
        return true;
    }

    public final boolean d0(rfc rfcVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        Object obj = rfcVar.H;
        byte b = 1;
        if (!(obj instanceof TLRPC.Chat)) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                j = user.id;
                v = bjc.v(user);
                TLRPC.Chat chat = this.J;
                z = chat != null && ((user.bot && user.bot_can_edit) || ne2.y(27, chat));
                z2 = false;
            }
            return false;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
        j = -chat2.id;
        boolean V = ne2.V(chat2);
        TLRPC.Chat chat3 = this.J;
        z = chat3 != null && (chat2.creator || ne2.y(27, chat3));
        z2 = V;
        v = false;
        boolean z3 = z;
        int b2 = xq2.b(this.currentAccount, j);
        boolean z4 = b2 == 1 || b2 == 2;
        if (z3 || z4) {
            ny5 I = ny5.I(this.d, null, view);
            I.l(R.drawable.msg_viewintopic, ag6.M0(v ? 2131751867 : z2 ? 2131751866 : 2131751865, null), new ip2(this, j, b), z4);
            I.m(R.drawable.msg_cancel, new dn1(this, v, z2, j, (byte) 1), ag6.M0(2131751872, null), z3, true);
            I.Z(this.e.Z0(view, true));
            I.c0();
            return true;
        }
        return false;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.V) {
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
        a99 a99Var = (a99) this.e.H1(rt7.g2);
        if (a99Var != null) {
            a99Var.a(!z);
        }
        a99 a99Var2 = (a99) this.e.H1(rt7.f2);
        if (a99Var2 != null) {
            a99Var2.a(z);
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<z81, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<z81, Float>) property2, 0.0f));
        }
        this.y.setDuration(180L);
        this.y.addListener(new z7((byte) 23, (Object) this, z));
        this.y.start();
    }

    @Override // as5
    public final pj8 getCloseIntoObject() {
        return null;
    }

    @Override // as5
    public final String getInitialSearchString() {
        return ((wt0) this.r.b).getText().toString();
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
        bs5 bs5Var = new bs5(3, true, true);
        this.G = bs5Var;
        bs5Var.a = this;
        bs5Var.b = this;
        getNotificationCenter().b(this, rt7.V);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, rt7.V);
        bs5 bs5Var = this.G;
        if (bs5Var != null) {
            bs5Var.c();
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
            h35 h35Var = this.a;
            if (h35Var != null) {
                h35Var.a(getThemedColor(lvb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        bs5 bs5Var = this.G;
        if (bs5Var != null) {
            bs5Var.f = bundle.getString("path");
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        bs5 bs5Var = this.G;
        if (bs5Var != null && (str = bs5Var.f) != null) {
            bundle.putString("path", str);
        }
        hd hdVar = this.r;
        if (hdVar != null) {
            String obj = ((wt0) hdVar.b).getText().toString();
            if (obj.isEmpty()) {
                return;
            }
            bundle.putString("nameTextView", obj);
        }
    }

    @Override // as5
    public final boolean x() {
        return false;
    }

    @Override // as5
    public final void U() {
    }

    @Override // sa4
    public final void J(float f, int i) {
    }
}
