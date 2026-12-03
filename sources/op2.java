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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class op2 extends e implements tr5, as7, ta4 {
    public RadialProgressView E;
    public pc0 F;
    public ur5 G;
    public TLRPC.FileLocation H;
    public t8 I;
    public TLRPC.Chat J;
    public TLRPC.ChatFull K;
    public final qd[] L;
    public final mp2 M;
    public z25 a;
    public final dn0 b;
    public long c;
    public b91 d;
    public qfc e;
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
        this.b = new dn0(0, this, k63.h, 320L, false);
        this.L = new qd[1];
        this.M = new mp2(this);
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        this.I.setAlpha(f);
        this.I.setScaleX(pl.T1(0.75f, 1.0f, f));
        this.I.setScaleY(pl.T1(0.75f, 1.0f, f));
        this.I.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // tr5
    public final void J(float f) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // tr5
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // tr5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        pl.e3(new aj1(this, photoSize2, inputFile, inputFile2, videoSize, d, str, photoSize));
    }

    public final void Z() {
        this.b.a((this.h == this.n && TextUtils.equals(((wt0) this.r.b).getText().toString(), this.f)) ? false : true, true);
    }

    public final void a0(long j) {
        ah7.s1(this.currentAccount).Z2(j, this.c, true, false, new kp2(this, (byte) 0));
    }

    public final /* synthetic */ void b0() {
        this.H = null;
        ah7.s1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        f0(false, true);
        this.x.n(null, null, this.F, this.J);
    }

    public final void c0(cec cecVar) {
        TLRPC.Chat M0;
        TLRPC.ChatPhoto chatPhoto;
        int i = cecVar.d;
        byte b = 0;
        if (i == 140) {
            if (this.G.g() || (chatPhoto = (M0 = getMessagesController().M0(Long.valueOf(this.c))).photo) == null || chatPhoto.photo_big == null) {
                return;
            }
            er5 er5Var = null;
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
                    er5Var = er5.j(this.K.chat_photo.video_sizes.get(0), this.K.chat_photo);
                }
            }
            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, er5Var, null, null, null, 0, this.M, null, 0L, 0L, 0L, true, null, null);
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
            sh2 sh2Var = new sh2(bundle);
            sh2Var.B0(this.K);
            presentFragment(sh2Var);
            return;
        }
        if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 0);
            sh2 sh2Var2 = new sh2(bundle2);
            sh2Var2.B0(this.K);
            presentFragment(sh2Var2);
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
        Object obj = cecVar.H;
        if (obj instanceof TLRPC.Chat) {
            presentFragment(cw1.ga(-((TLRPC.Chat) obj).id));
        } else if (obj instanceof TLRPC.User) {
            presentFragment(cw1.ga(((TLRPC.User) obj).id));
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
        z25 z25Var = new z25();
        this.a = z25Var;
        z25Var.a(getThemedColor(wtb.d6));
        this.actionBar.T(new jm0(z25Var, z25Var, z25Var), h0e.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        b91 b91Var = new b91(this, context);
        this.d = b91Var;
        uub.h(wtb.a7, null, b91Var);
        this.F = new pc0(this.J);
        np2 np2Var = new np2(context);
        this.s = np2Var;
        np2Var.a.g(this.J, this.F);
        this.x = this.s.a;
        String l = vh3.l(this.J);
        this.f = l;
        stb stbVar = this.resourceProvider;
        byte b2 = 15;
        hd hdVar = new hd(context, b2);
        wt0 wt0Var = new wt0(context, (byte) 2);
        hdVar.b = wt0Var;
        uub.X(wt0Var, wtb.G6, stbVar);
        uub.G(wt0Var, wtb.Xc, stbVar);
        uub.D(wt0Var, wtb.H6, stbVar);
        wt0Var.setTextSize(1, 16.0f);
        wt0Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        wt0Var.setBackground(null);
        wt0Var.setImeOptions(wt0Var.getImeOptions() | TLObject.FLAG_28);
        wt0Var.setInputType(wt0Var.getInputType() | TLObject.FLAG_14);
        wt0Var.setPadding(pl.M(4.0f), pl.M(10.0f), pl.M(4.0f), pl.M(11.0f));
        wt0Var.setMinHeight(pl.M(50.0f));
        hdVar.addView(wt0Var, sye.d(-1, -2.0f, (qf6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = hdVar;
        wt0Var.setText(l);
        ((wt0) this.r.b).setSelection(l.length());
        ((wt0) this.r.b).addTextChangedListener(new b7(this, b2));
        t8 t8Var = new t8(this, context);
        this.I = t8Var;
        uub.X(t8Var, wtb.Ji, getResourceProvider());
        this.I.setText(qf6.M0(2131745659, null));
        this.I.setTypeface(pl.o());
        this.I.setTextSize(1, 14.0f);
        this.I.setGravity(17);
        this.I.setVisibility(8);
        this.I.setPadding(pl.M(12.0f), 0, pl.M(12.0f), 0);
        this.I.setOnClickListener(new s91(this, (byte) 17));
        d5f.a(this.I);
        this.actionBar.addView(this.I, sye.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        z81 z81Var = new z81(this, context);
        this.w = z81Var;
        this.s.addView(z81Var, sye.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.E = radialProgressView;
        radialProgressView.setSize(pl.M(30.0f));
        this.E.setProgressColor(-1);
        this.E.setNoProgress(false);
        this.s.addView(this.E, sye.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        f0(false, false);
        qfc qfcVar = new qfc(this, new kp2(this, b), new lp2(this), new lp2(this));
        this.e = qfcVar;
        qfcVar.setClipToPadding(false);
        qfc qfcVar2 = this.e;
        lfc lfcVar = qfcVar2.g3;
        lfcVar.r = false;
        lfcVar.s = true;
        qfcVar2.y1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, sye.c(-1.0f, -1));
        this.d.addView(this.actionBar, sye.e(-1, -2, 48));
        b91 b91Var2 = this.d;
        lp2 lp2Var = new lp2(this);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(b91Var2, lp2Var);
        b91 b91Var3 = this.d;
        this.fragmentView = b91Var3;
        return b91Var3;
    }

    @Override // tr5
    public final boolean d() {
        return true;
    }

    public final boolean d0(cec cecVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        Object obj = cecVar.H;
        byte b = 1;
        if (!(obj instanceof TLRPC.Chat)) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                j = user.id;
                v = mhc.v(user);
                TLRPC.Chat chat = this.J;
                z = chat != null && ((user.bot && user.bot_can_edit) || oe2.y(27, chat));
                z2 = false;
            }
            return false;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
        j = -chat2.id;
        boolean V = oe2.V(chat2);
        TLRPC.Chat chat3 = this.J;
        z = chat3 != null && (chat2.creator || oe2.y(27, chat3));
        z2 = V;
        v = false;
        boolean z3 = z;
        int b2 = xq2.b(this.currentAccount, j);
        boolean z4 = b2 == 1 || b2 == 2;
        if (z3 || z4) {
            dy5 I = dy5.I(this.d, null, view);
            I.l(R.drawable.msg_viewintopic, qf6.M0(v ? 2131751867 : z2 ? 2131751866 : 2131751865, null), new ip2(this, j, b), z4);
            I.m(R.drawable.msg_cancel, new en1(this, v, z2, j, (byte) 1), qf6.M0(2131751872, null), z3, true);
            I.Z(this.e.Z0(view, true));
            I.c0();
            return true;
        }
        return false;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.T) {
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
        r79 r79Var = (r79) this.e.I1(es7.g2);
        if (r79Var != null) {
            r79Var.a(!z);
        }
        r79 r79Var2 = (r79) this.e.I1(es7.f2);
        if (r79Var2 != null) {
            r79Var2.a(z);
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
        this.y.addListener(new y7((byte) 23, (Object) this, z));
        this.y.start();
    }

    @Override // tr5
    public final ii8 getCloseIntoObject() {
        return null;
    }

    @Override // tr5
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
        ur5 ur5Var = new ur5(3, true, true);
        this.G = ur5Var;
        ur5Var.a = this;
        ur5Var.b = this;
        getNotificationCenter().b(this, es7.T);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, es7.T);
        ur5 ur5Var = this.G;
        if (ur5Var != null) {
            ur5Var.c();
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
            z25 z25Var = this.a;
            if (z25Var != null) {
                z25Var.a(getThemedColor(wtb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        ur5 ur5Var = this.G;
        if (ur5Var != null) {
            ur5Var.f = bundle.getString("path");
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        ur5 ur5Var = this.G;
        if (ur5Var != null && (str = ur5Var.f) != null) {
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

    @Override // tr5
    public final boolean x() {
        return false;
    }

    @Override // tr5
    public final void U() {
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
