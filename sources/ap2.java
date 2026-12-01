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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ap2 extends e implements xq5, kr7, y94 {
    public RadialProgressView E;
    public bc0 F;
    public yq5 G;
    public TLRPC.FileLocation H;
    public t8 I;
    public TLRPC.Chat J;
    public TLRPC.ChatFull K;
    public final hd[] L;
    public final yo2 M;
    public d25 a;
    public final qm0 b;
    public long c;
    public o81 d;
    public vec e;
    public String f;
    public boolean h;
    public boolean n;
    public yc r;
    public zo2 s;
    public m81 w;
    public ne0 x;
    public AnimatorSet y;

    public ap2(Bundle bundle) {
        super(bundle);
        this.b = new qm0(0, this, q53.h, 320L, false);
        this.L = new hd[1];
        this.M = new yo2(this);
    }

    @Override // xq5
    public final void I(float f) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // xq5
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // xq5
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new mi1(this, photoSize2, inputFile, inputFile2, videoSize, d, str, photoSize));
    }

    public final void Z() {
        this.b.a((this.h == this.n && TextUtils.equals(((jt0) this.r.b).getText().toString(), this.f)) ? false : true, true);
    }

    public final void a0(long j) {
        fg7.s1(this.currentAccount).Z2(j, this.c, true, false, new wo2(this, (byte) 0));
    }

    public final /* synthetic */ void b0() {
        this.H = null;
        fg7.s1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        f0(false, true);
        this.x.n(null, null, this.F, this.J);
    }

    public final void c0(hdc hdcVar) {
        TLRPC.Chat M0;
        TLRPC.ChatPhoto chatPhoto;
        int i = hdcVar.d;
        byte b = 0;
        if (i == 140) {
            if (this.G.g() || (chatPhoto = (M0 = getMessagesController().M0(Long.valueOf(this.c))).photo) == null || chatPhoto.photo_big == null) {
                return;
            }
            iq5 iq5Var = null;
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
                    iq5Var = iq5.j(this.K.chat_photo.video_sizes.get(0), this.K.chat_photo);
                }
            }
            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, iq5Var, null, null, null, 0, this.M, null, 0L, 0L, 0L, true, null, null);
            return;
        }
        if (i == 141) {
            this.G.n(this.H != null, new vo2(this, b), new h5((byte) 6), 0);
            return;
        }
        if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
            eh2 eh2Var = new eh2(bundle);
            eh2Var.B0(this.K);
            presentFragment(eh2Var);
            return;
        }
        if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 0);
            eh2 eh2Var2 = new eh2(bundle2);
            eh2Var2.B0(this.K);
            presentFragment(eh2Var2);
            return;
        }
        if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new lp2(bundle3));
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
            ij.r(this, false, this.J, null, false, true, true, false, new xo2(this));
            return;
        }
        if (i == 146) {
            jq2.e(this.L, this, this.currentAccount, this.J);
            return;
        }
        Object obj = hdcVar.H;
        if (obj instanceof TLRPC.Chat) {
            presentFragment(ov1.ga(-((TLRPC.Chat) obj).id));
        } else if (obj instanceof TLRPC.User) {
            presentFragment(ov1.ga(((TLRPC.User) obj).id));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.actionBar.setBackButtonDrawable(new qd0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ro2(this, b));
        d25 d25Var = new d25();
        this.a = d25Var;
        d25Var.a(getThemedColor(etb.d6));
        this.actionBar.T(new wl0(d25Var, d25Var, d25Var), izd.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        o81 o81Var = new o81(this, context);
        this.d = o81Var;
        cub.h(etb.a7, null, o81Var);
        this.F = new bc0(this.J);
        zo2 zo2Var = new zo2(context);
        this.s = zo2Var;
        zo2Var.a.g(this.J, this.F);
        this.x = this.s.a;
        String l = bh3.l(this.J);
        this.f = l;
        atb atbVar = this.resourceProvider;
        byte b2 = 15;
        yc ycVar = new yc(context, b2);
        jt0 jt0Var = new jt0(context, (byte) 2);
        ycVar.b = jt0Var;
        cub.X(jt0Var, etb.G6, atbVar);
        cub.G(jt0Var, etb.Xc, atbVar);
        cub.D(jt0Var, etb.H6, atbVar);
        jt0Var.setTextSize(1, 16.0f);
        jt0Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        jt0Var.setBackground(null);
        jt0Var.setImeOptions(jt0Var.getImeOptions() | TLObject.FLAG_28);
        jt0Var.setInputType(jt0Var.getInputType() | TLObject.FLAG_14);
        jt0Var.setPadding(gl.M(4.0f), gl.M(10.0f), gl.M(4.0f), gl.M(11.0f));
        jt0Var.setMinHeight(gl.M(50.0f));
        ycVar.addView(jt0Var, vxe.d(-1, -2.0f, (ue6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = ycVar;
        jt0Var.setText(l);
        ((jt0) this.r.b).setSelection(l.length());
        ((jt0) this.r.b).addTextChangedListener(new b7(this, b2));
        t8 t8Var = new t8(this, context);
        this.I = t8Var;
        cub.X(t8Var, etb.Ji, getResourceProvider());
        this.I.setText(ue6.M0(2131745664, null));
        this.I.setTypeface(gl.o());
        this.I.setTextSize(1, 14.0f);
        this.I.setGravity(17);
        this.I.setVisibility(8);
        this.I.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        this.I.setOnClickListener(new f91(this, (byte) 17));
        g4f.a(this.I);
        this.actionBar.addView(this.I, vxe.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        m81 m81Var = new m81(this, context);
        this.w = m81Var;
        this.s.addView(m81Var, vxe.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.E = radialProgressView;
        radialProgressView.setSize(gl.M(30.0f));
        this.E.setProgressColor(-1);
        this.E.setNoProgress(false);
        this.s.addView(this.E, vxe.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        f0(false, false);
        vec vecVar = new vec(this, new wo2(this, b), new xo2(this), new xo2(this));
        this.e = vecVar;
        vecVar.setClipToPadding(false);
        vec vecVar2 = this.e;
        qec qecVar = vecVar2.g3;
        qecVar.r = false;
        qecVar.s = true;
        vecVar2.x1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, vxe.c(-1.0f, -1));
        this.d.addView(this.actionBar, vxe.e(-1, -2, 48));
        o81 o81Var2 = this.d;
        xo2 xo2Var = new xo2(this);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(o81Var2, xo2Var);
        o81 o81Var3 = this.d;
        this.fragmentView = o81Var3;
        return o81Var3;
    }

    @Override // xq5
    public final boolean d() {
        return true;
    }

    public final boolean d0(hdc hdcVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        Object obj = hdcVar.H;
        byte b = 1;
        if (!(obj instanceof TLRPC.Chat)) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                j = user.id;
                v = rgc.v(user);
                TLRPC.Chat chat = this.J;
                z = chat != null && ((user.bot && user.bot_can_edit) || ae2.y(27, chat));
                z2 = false;
            }
            return false;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
        j = -chat2.id;
        boolean V = ae2.V(chat2);
        TLRPC.Chat chat3 = this.J;
        z = chat3 != null && (chat2.creator || ae2.y(27, chat3));
        z2 = V;
        v = false;
        boolean z3 = z;
        int b2 = jq2.b(this.currentAccount, j);
        boolean z4 = b2 == 1 || b2 == 2;
        if (z3 || z4) {
            hx5 I = hx5.I(this.d, null, view);
            I.l(R.drawable.msg_viewintopic, ue6.M0(v ? 2131751867 : z2 ? 2131751866 : 2131751865, null), new uo2(this, j, b), z4);
            I.m(R.drawable.msg_cancel, new qm1(this, v, z2, j, (byte) 1), ue6.M0(2131751872, null), z3, true);
            I.Z(this.e.Z0(view, true));
            I.c0();
            return true;
        }
        return false;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.T) {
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
        z69 z69Var = (z69) this.e.H1(or7.g2);
        if (z69Var != null) {
            z69Var.a(!z);
        }
        z69 z69Var2 = (z69) this.e.H1(or7.f2);
        if (z69Var2 != null) {
            z69Var2.a(z);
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<m81, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<m81, Float>) property2, 0.0f));
        }
        this.y.setDuration(180L);
        this.y.addListener(new y7((byte) 23, (Object) this, z));
        this.y.start();
    }

    @Override // xq5
    public final sh8 getCloseIntoObject() {
        return null;
    }

    @Override // xq5
    public final String getInitialSearchString() {
        return ((jt0) this.r.b).getText().toString();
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
        yq5 yq5Var = new yq5(3, true, true);
        this.G = yq5Var;
        yq5Var.a = this;
        yq5Var.b = this;
        getNotificationCenter().b(this, or7.T);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, or7.T);
        yq5 yq5Var = this.G;
        if (yq5Var != null) {
            yq5Var.c();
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
            d25 d25Var = this.a;
            if (d25Var != null) {
                d25Var.a(getThemedColor(etb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        yq5 yq5Var = this.G;
        if (yq5Var != null) {
            yq5Var.f = bundle.getString("path");
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        yq5 yq5Var = this.G;
        if (yq5Var != null && (str = yq5Var.f) != null) {
            bundle.putString("path", str);
        }
        yc ycVar = this.r;
        if (ycVar != null) {
            String obj = ((jt0) ycVar.b).getText().toString();
            if (obj.isEmpty()) {
                return;
            }
            bundle.putString("nameTextView", obj);
        }
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        this.I.setAlpha(f);
        this.I.setScaleX(gl.S1(0.75f, 1.0f, f));
        this.I.setScaleY(gl.S1(0.75f, 1.0f, f));
        this.I.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // xq5
    public final boolean x() {
        return false;
    }

    @Override // xq5
    public final void U() {
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
