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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class go2 extends e implements xo5, ap7, b94 {
    public RadialProgressView E;
    public rb0 F;
    public yo5 G;
    public TLRPC.FileLocation H;
    public t8 I;
    public TLRPC.Chat J;
    public TLRPC.ChatFull K;
    public final hd[] L;
    public final eo2 M;
    public l05 a;
    public final fm0 b;
    public long c;
    public c81 d;
    public hcc e;
    public String f;
    public boolean h;
    public boolean n;
    public yc r;
    public fo2 s;
    public b81 w;
    public de0 x;
    public AnimatorSet y;

    public go2(Bundle bundle) {
        super(bundle);
        this.b = new fm0(0, this, t43.h, 320L, false);
        this.L = new hd[1];
        this.M = new eo2(this);
    }

    @Override // xo5
    public final void G(float f) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // xo5
    public final void N(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.E;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // xo5
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new ai1(this, photoSize2, inputFile, inputFile2, videoSize, d, str, photoSize));
    }

    public final void X() {
        this.b.a((this.h == this.n && TextUtils.equals(((xs0) this.r.b).getText().toString(), this.f)) ? false : true, true);
    }

    public final void Y(long j) {
        ce7.s1(this.currentAccount).Z2(j, this.c, true, false, new co2(this, (byte) 0));
    }

    public final /* synthetic */ void Z() {
        this.H = null;
        ce7.s1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        d0(false, true);
        this.x.n(null, null, this.F, this.J);
    }

    public final void a0(tac tacVar) {
        TLRPC.Chat M0;
        TLRPC.ChatPhoto chatPhoto;
        int i = tacVar.d;
        byte b = 0;
        if (i == 140) {
            if (this.G.g() || (chatPhoto = (M0 = getMessagesController().M0(Long.valueOf(this.c))).photo) == null || chatPhoto.photo_big == null) {
                return;
            }
            io5 io5Var = null;
            PhotoViewer.q0().T1(null, this, null);
            TLRPC.ChatPhoto chatPhoto2 = M0.photo;
            int i2 = chatPhoto2.dc_id;
            if (i2 != 0) {
                chatPhoto2.photo_big.dc_id = i2;
            }
            TLRPC.ChatFull chatFull = this.K;
            if (chatFull != null) {
                TLRPC.Photo photo = chatFull.chat_photo;
                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                    io5Var = io5.j(this.K.chat_photo.video_sizes.get(0), this.K.chat_photo);
                }
            }
            PhotoViewer.q0().m1(null, M0.photo.photo_big, null, io5Var, null, null, null, 0, this.M, null, 0L, 0L, 0L, true, null, null);
            return;
        }
        if (i == 141) {
            this.G.n(this.H != null, new bo2(this, b), new h5((byte) 6), 0);
            return;
        }
        if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
            kg2 kg2Var = new kg2(bundle);
            kg2Var.A0(this.K);
            presentFragment(kg2Var);
            return;
        }
        if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 0);
            kg2 kg2Var2 = new kg2(bundle2);
            kg2Var2.A0(this.K);
            presentFragment(kg2Var2);
            return;
        }
        if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new ro2(bundle3));
            return;
        }
        if (i == 150) {
            c0(true);
            return;
        }
        if (i == 151) {
            c0(false);
            return;
        }
        if (i == 145) {
            ij.r(this, false, this.J, null, false, true, true, false, new do2(this));
            return;
        }
        if (i == 146) {
            pp2.e(this.L, this, this.currentAccount, this.J);
            return;
        }
        Object obj = tacVar.H;
        if (obj instanceof TLRPC.Chat) {
            presentFragment(cv1.ga(-((TLRPC.Chat) obj).id));
        } else if (obj instanceof TLRPC.User) {
            presentFragment(cv1.ga(((TLRPC.User) obj).id));
        }
    }

    public final boolean b0(tac tacVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        Object obj = tacVar.H;
        byte b = 1;
        if (!(obj instanceof TLRPC.Chat)) {
            if (obj instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) obj;
                j = user.id;
                v = cec.v(user);
                TLRPC.Chat chat = this.J;
                z = chat != null && ((user.bot && user.bot_can_edit) || fd2.y(27, chat));
                z2 = false;
            }
            return false;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) obj;
        j = -chat2.id;
        boolean V = fd2.V(chat2);
        TLRPC.Chat chat3 = this.J;
        z = chat3 != null && (chat2.creator || fd2.y(27, chat3));
        z2 = V;
        v = false;
        boolean z3 = z;
        int b2 = pp2.b(this.currentAccount, j);
        boolean z4 = b2 == 1 || b2 == 2;
        if (z3 || z4) {
            gv5 I = gv5.I(this.d, null, view);
            I.l(R.drawable.msg_viewintopic, sc6.M0(v ? 2131751867 : z2 ? 2131751866 : 2131751865, null), new ao2(this, j, b), z4);
            I.m(R.drawable.msg_cancel, new em1(this, v, z2, j, (byte) 1), sc6.M0(2131751872, null), z3, true);
            I.Z(this.e.Y0(view, true));
            I.c0();
            return true;
        }
        return false;
    }

    public final void c0(boolean z) {
        if (this.n == z) {
            return;
        }
        p49 p49Var = (p49) this.e.E1(ep7.g2);
        if (p49Var != null) {
            p49Var.a(!z);
        }
        p49 p49Var2 = (p49) this.e.E1(ep7.f2);
        if (p49Var2 != null) {
            p49Var2.a(z);
        }
        this.n = z;
        X();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.actionBar.setBackButtonDrawable(new gd0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        byte b2 = 2;
        this.actionBar.setActionBarMenuOnItemClick(new tg2(this, b2));
        l05 l05Var = new l05();
        this.a = l05Var;
        l05Var.a(getThemedColor(pqb.d6));
        this.actionBar.P(new ll0(l05Var, l05Var, l05Var), awd.o(this.resourceProvider), false);
        this.actionBar.R0 = true;
        c81 c81Var = new c81(this, context);
        this.d = c81Var;
        nrb.h(pqb.a7, null, c81Var);
        this.F = new rb0(this.J);
        fo2 fo2Var = new fo2(context);
        this.s = fo2Var;
        fo2Var.a.g(this.J, this.F);
        this.x = this.s.a;
        String l = fg3.l(this.J);
        this.f = l;
        kqb kqbVar = this.resourceProvider;
        byte b3 = 15;
        yc ycVar = new yc(context, b3);
        xs0 xs0Var = new xs0(context, b2);
        ycVar.b = xs0Var;
        nrb.X(xs0Var, pqb.G6, kqbVar);
        nrb.G(xs0Var, pqb.Xc, kqbVar);
        nrb.D(xs0Var, pqb.H6, kqbVar);
        xs0Var.setTextSize(1, 16.0f);
        xs0Var.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        xs0Var.setBackground(null);
        xs0Var.setImeOptions(xs0Var.getImeOptions() | TLObject.FLAG_28);
        xs0Var.setInputType(xs0Var.getInputType() | TLObject.FLAG_14);
        xs0Var.setPadding(gl.M(4.0f), gl.M(10.0f), gl.M(4.0f), gl.M(11.0f));
        xs0Var.setMinHeight(gl.M(50.0f));
        ycVar.addView(xs0Var, que.d(-1, -2.0f, (sc6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = ycVar;
        xs0Var.setText(l);
        ((xs0) this.r.b).setSelection(l.length());
        ((xs0) this.r.b).addTextChangedListener(new b7(this, b3));
        t8 t8Var = new t8(this, context);
        this.I = t8Var;
        nrb.X(t8Var, pqb.Ji, getResourceProvider());
        this.I.setText(sc6.M0(2131745666, null));
        this.I.setTypeface(gl.o());
        this.I.setTextSize(1, 14.0f);
        this.I.setGravity(17);
        this.I.setVisibility(8);
        this.I.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        this.I.setOnClickListener(new t81(this, (byte) 17));
        g1f.a(this.I);
        this.actionBar.addView(this.I, que.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        b81 b81Var = new b81(this, context);
        this.w = b81Var;
        this.s.addView(b81Var, que.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.E = radialProgressView;
        radialProgressView.setSize(gl.M(30.0f));
        this.E.setProgressColor(-1);
        this.E.setNoProgress(false);
        this.s.addView(this.E, que.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        d0(false, false);
        hcc hccVar = new hcc(this, new co2(this, b), new do2(this), new do2(this));
        this.e = hccVar;
        hccVar.setClipToPadding(false);
        hcc hccVar2 = this.e;
        ccc cccVar = hccVar2.g3;
        cccVar.r = false;
        cccVar.s = true;
        hccVar2.u1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, que.c(-1.0f, -1));
        this.d.addView(this.actionBar, que.e(-1, -2, 48));
        c81 c81Var2 = this.d;
        do2 do2Var = new do2(this);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(c81Var2, do2Var);
        c81 c81Var3 = this.d;
        this.fragmentView = c81Var3;
        return c81Var3;
    }

    public final void d0(boolean z, boolean z2) {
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<b81, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<b81, Float>) property2, 0.0f));
        }
        this.y.setDuration(180L);
        this.y.addListener(new y7((byte) 23, (Object) this, z));
        this.y.start();
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.T) {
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

    @Override // xo5
    public final boolean f() {
        return true;
    }

    @Override // xo5
    public final ff8 getCloseIntoObject() {
        return null;
    }

    @Override // xo5
    public final String getInitialSearchString() {
        return ((xs0) this.r.b).getText().toString();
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
        yo5 yo5Var = new yo5(3, true, true);
        this.G = yo5Var;
        yo5Var.a = this;
        yo5Var.b = this;
        getNotificationCenter().b(this, ep7.T);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ep7.T);
        yo5 yo5Var = this.G;
        if (yo5Var != null) {
            yo5Var.c();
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
            l05 l05Var = this.a;
            if (l05Var != null) {
                l05Var.a(getThemedColor(pqb.d6));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        yo5 yo5Var = this.G;
        if (yo5Var != null) {
            yo5Var.f = bundle.getString("path");
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        yo5 yo5Var = this.G;
        if (yo5Var != null && (str = yo5Var.f) != null) {
            bundle.putString("path", str);
        }
        yc ycVar = this.r;
        if (ycVar != null) {
            String obj = ((xs0) ycVar.b).getText().toString();
            if (obj.isEmpty()) {
                return;
            }
            bundle.putString("nameTextView", obj);
        }
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        this.I.setAlpha(f);
        this.I.setScaleX(gl.S1(0.75f, 1.0f, f));
        this.I.setScaleY(gl.S1(0.75f, 1.0f, f));
        this.I.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // xo5
    public final boolean x() {
        return false;
    }

    @Override // xo5
    public final void S() {
    }

    @Override // b94
    public final void v0(float f, int i) {
    }
}
