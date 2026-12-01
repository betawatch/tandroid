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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ap2 extends e implements yq5, jr7, z94 {
    public RadialProgressView E;
    public bc0 F;
    public zq5 G;
    public TLRPC.FileLocation H;
    public t8 I;
    public TLRPC.Chat J;
    public TLRPC.ChatFull K;
    public final hd[] L;
    public final yo2 M;
    public e25 a;
    public final qm0 b;
    public long c;
    public o81 d;
    public tec e;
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

    @Override // yq5
    public final void H(float f) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // yq5
    public final void O(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // yq5
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new mi1(this, photoSize2, inputFile, inputFile2, videoSize, d, str, photoSize));
    }

    public final void Y() {
        this.b.a((this.h == this.n && TextUtils.equals(((jt0) this.r.b).getText().toString(), this.f)) ? false : true, true);
    }

    public final void Z(long j) {
        fg7.s1(this.currentAccount).Z2(j, this.c, true, false, new wo2(this, (byte) 0));
    }

    public final /* synthetic */ void a0() {
        this.H = null;
        fg7.s1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        e0(false, true);
        this.x.n(null, null, this.F, this.J);
    }

    public final void b0(fdc fdcVar) {
        TLRPC.Chat M0;
        TLRPC.ChatPhoto chatPhoto;
        int i = fdcVar.d;
        byte b = 0;
        if (i == 140) {
            if (this.G.g() || (chatPhoto = (M0 = getMessagesController().M0(Long.valueOf(this.c))).photo) == null || chatPhoto.photo_big == null) {
                return;
            }
            jq5 jq5Var = null;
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
                    jq5Var = jq5.j(this.K.chat_photo.video_sizes.get(0), this.K.chat_photo);
                }
            }
            PhotoViewer.r0().m1(null, M0.photo.photo_big, null, jq5Var, null, null, null, 0, this.M, null, 0L, 0L, 0L, true, null, null);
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
            eh2Var.A0(this.K);
            presentFragment(eh2Var);
            return;
        }
        if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 0);
            eh2 eh2Var2 = new eh2(bundle2);
            eh2Var2.A0(this.K);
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
            d0(true);
            return;
        }
        if (i == 151) {
            d0(false);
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
        Object obj = fdcVar.H;
        if (obj instanceof TLRPC.Chat) {
            presentFragment(ov1.fa(-((TLRPC.Chat) obj).id));
        } else if (obj instanceof TLRPC.User) {
            presentFragment(ov1.fa(((TLRPC.User) obj).id));
        }
    }

    public final boolean c0(fdc fdcVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        Object obj = fdcVar.H;
        byte b = 1;
        if (!(obj instanceof TLRPC.Chat)) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                j = user.id;
                v = ogc.v(user);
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
            ix5 I = ix5.I(this.d, null, view);
            I.l(R.drawable.msg_viewintopic, ve6.M0(v ? 2131751867 : z2 ? 2131751866 : 2131751865, null), new uo2(this, j, b), z4);
            I.m(R.drawable.msg_cancel, new qm1(this, v, z2, j, (byte) 1), ve6.M0(2131751872, null), z3, true);
            I.Z(this.e.Z0(view, true));
            I.c0();
            return true;
        }
        return false;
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
        e25 e25Var = new e25();
        this.a = e25Var;
        e25Var.a(getThemedColor(ctb.d6));
        this.actionBar.T(new wl0(e25Var, e25Var, e25Var), hzd.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        o81 o81Var = new o81(this, context);
        this.d = o81Var;
        aub.h(ctb.a7, null, o81Var);
        this.F = new bc0(this.J);
        zo2 zo2Var = new zo2(context);
        this.s = zo2Var;
        zo2Var.a.g(this.J, this.F);
        this.x = this.s.a;
        String l = bh3.l(this.J);
        this.f = l;
        ysb ysbVar = this.resourceProvider;
        byte b2 = 15;
        yc ycVar = new yc(context, b2);
        jt0 jt0Var = new jt0(context, (byte) 2);
        ycVar.b = jt0Var;
        aub.X(jt0Var, ctb.G6, ysbVar);
        aub.G(jt0Var, ctb.Xc, ysbVar);
        aub.D(jt0Var, ctb.H6, ysbVar);
        jt0Var.setTextSize(1, 16.0f);
        jt0Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        jt0Var.setBackground(null);
        jt0Var.setImeOptions(jt0Var.getImeOptions() | TLObject.FLAG_28);
        jt0Var.setInputType(jt0Var.getInputType() | TLObject.FLAG_14);
        jt0Var.setPadding(gl.M(4.0f), gl.M(10.0f), gl.M(4.0f), gl.M(11.0f));
        jt0Var.setMinHeight(gl.M(50.0f));
        ycVar.addView(jt0Var, uxe.d(-1, -2.0f, (ve6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = ycVar;
        jt0Var.setText(l);
        ((jt0) this.r.b).setSelection(l.length());
        ((jt0) this.r.b).addTextChangedListener(new b7(this, b2));
        t8 t8Var = new t8(this, context);
        this.I = t8Var;
        aub.X(t8Var, ctb.Ji, getResourceProvider());
        this.I.setText(ve6.M0(2131745666, null));
        this.I.setTypeface(gl.o());
        this.I.setTextSize(1, 14.0f);
        this.I.setGravity(17);
        this.I.setVisibility(8);
        this.I.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        this.I.setOnClickListener(new f91(this, (byte) 17));
        f4f.a(this.I);
        this.actionBar.addView(this.I, uxe.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        m81 m81Var = new m81(this, context);
        this.w = m81Var;
        this.s.addView(m81Var, uxe.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.E = radialProgressView;
        radialProgressView.setSize(gl.M(30.0f));
        this.E.setProgressColor(-1);
        this.E.setNoProgress(false);
        this.s.addView(this.E, uxe.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        e0(false, false);
        tec tecVar = new tec(this, new wo2(this, b), new xo2(this), new xo2(this));
        this.e = tecVar;
        tecVar.setClipToPadding(false);
        tec tecVar2 = this.e;
        oec oecVar = tecVar2.g3;
        oecVar.r = false;
        oecVar.s = true;
        tecVar2.x1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, uxe.c(-1.0f, -1));
        this.d.addView(this.actionBar, uxe.e(-1, -2, 48));
        o81 o81Var2 = this.d;
        xo2 xo2Var = new xo2(this);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(o81Var2, xo2Var);
        o81 o81Var3 = this.d;
        this.fragmentView = o81Var3;
        return o81Var3;
    }

    @Override // yq5
    public final boolean d() {
        return true;
    }

    public final void d0(boolean z) {
        if (this.n == z) {
            return;
        }
        x69 x69Var = (x69) this.e.H1(nr7.g2);
        if (x69Var != null) {
            x69Var.a(!z);
        }
        x69 x69Var2 = (x69) this.e.H1(nr7.f2);
        if (x69Var2 != null) {
            x69Var2.a(z);
        }
        this.n = z;
        Y();
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.T) {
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

    public final void e0(boolean z, boolean z2) {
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

    @Override // yq5
    public final rh8 getCloseIntoObject() {
        return null;
    }

    @Override // yq5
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
        zq5 zq5Var = new zq5(3, true, true);
        this.G = zq5Var;
        zq5Var.a = this;
        zq5Var.b = this;
        getNotificationCenter().b(this, nr7.T);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, nr7.T);
        zq5 zq5Var = this.G;
        if (zq5Var != null) {
            zq5Var.c();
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
            e25 e25Var = this.a;
            if (e25Var != null) {
                e25Var.a(getThemedColor(ctb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        zq5 zq5Var = this.G;
        if (zq5Var != null) {
            zq5Var.f = bundle.getString("path");
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        zq5 zq5Var = this.G;
        if (zq5Var != null && (str = zq5Var.f) != null) {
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

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        this.I.setAlpha(f);
        this.I.setScaleX(gl.S1(0.75f, 1.0f, f));
        this.I.setScaleY(gl.S1(0.75f, 1.0f, f));
        this.I.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // yq5
    public final boolean x() {
        return false;
    }

    @Override // yq5
    public final void T() {
    }

    @Override // z94
    public final void D(float f, int i) {
    }
}
