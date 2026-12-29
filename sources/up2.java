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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class up2 extends e implements pu5, ax7, lc4 {
    public RadialProgressView H;
    public sd0 I;
    public qu5 J;
    public TLRPC.FileLocation K;
    public u8 L;
    public bxb M;
    public dxb N;
    public final ze[] O;
    public final sp2 P;
    public a75 a;
    public final fo0 b;
    public long c;
    public v91 d;
    public l8f e;
    public String f;
    public boolean h;
    public boolean n;
    public ie r;
    public tp2 s;
    public u91 w;
    public cg0 x;
    public AnimatorSet y;

    public up2(Bundle bundle) {
        super(bundle);
        this.b = new fo0(0, this, i63.h, 320L, false);
        this.O = new ze[1];
        this.P = new sp2(this);
    }

    @Override // pu5
    public final boolean B() {
        return false;
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        this.L.setAlpha(f);
        this.L.setScaleX(nm.V1(0.75f, 1.0f, f));
        this.L.setScaleY(nm.V1(0.75f, 1.0f, f));
        this.L.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // pu5
    public final void N(float f) {
        RadialProgressView radialProgressView = this.H;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // pu5
    public final void W(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.H;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(0.0f);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.actionBar.setBackButtonDrawable(new ff0(false));
        this.actionBar.setAllowOverlayTitle(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 2));
        a75 a75Var = new a75();
        this.a = a75Var;
        a75Var.a(getThemedColor(yle.X5));
        this.actionBar.U(new kn0(a75Var, a75Var, a75Var), awg.p(this.resourceProvider), false);
        this.actionBar.U0 = true;
        v91 v91Var = new v91(this, context);
        this.d = v91Var;
        ane.h(yle.U6, null, v91Var);
        this.I = new sd0(this.M);
        tp2 tp2Var = new tp2(context);
        this.s = tp2Var;
        tp2Var.a.g(this.M, this.I);
        this.x = this.s.a;
        String l = gj3.l(this.M);
        this.f = l;
        ule uleVar = this.resourceProvider;
        ie ieVar = new ie(context, (byte) 16);
        wc wcVar = new wc(context, (byte) 3);
        ieVar.b = wcVar;
        ane.X(wcVar, yle.A6, uleVar);
        ane.G(wcVar, yle.Rc, uleVar);
        ane.D(wcVar, yle.B6, uleVar);
        wcVar.setTextSize(1, 16.0f);
        wcVar.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        wcVar.setBackground(null);
        wcVar.setImeOptions(wcVar.getImeOptions() | TLObject.FLAG_28);
        wcVar.setInputType(wcVar.getInputType() | TLObject.FLAG_14);
        wcVar.setPadding(nm.M(4.0f), nm.M(10.0f), nm.M(4.0f), nm.M(11.0f));
        wcVar.setMinHeight(nm.M(50.0f));
        ieVar.addView(wcVar, euh.d(-1, -2.0f, (fj6.a0 ? (byte) 5 : (byte) 3) | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = ieVar;
        wcVar.setText(l);
        ((wc) this.r.b).setSelection(l.length());
        ((wc) this.r.b).addTextChangedListener(new u(this, (byte) 18));
        u8 u8Var = new u8(this, context);
        this.L = u8Var;
        ane.X(u8Var, yle.Bi, getResourceProvider());
        this.L.setText(fj6.M0(2131745475, null));
        this.L.setTypeface(nm.o());
        this.L.setTextSize(1, 14.0f);
        this.L.setGravity(17);
        this.L.setVisibility(8);
        this.L.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        this.L.setOnClickListener(new p81(this, (byte) 19));
        u0i.a(this.L);
        this.actionBar.addView(this.L, euh.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        u91 u91Var = new u91(this, context);
        this.w = u91Var;
        this.s.addView(u91Var, euh.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.H = radialProgressView;
        radialProgressView.setSize(nm.M(30.0f));
        this.H.setProgressColor(-1);
        this.H.setNoProgress(false);
        this.s.addView(this.H, euh.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        n0(false, false);
        l8f l8fVar = new l8f(this, new qp2(this, b), new rp2(this), new rp2(this));
        this.e = l8fVar;
        l8fVar.setClipToPadding(false);
        l8f l8fVar2 = this.e;
        f8f f8fVar = l8fVar2.j3;
        f8fVar.r = false;
        f8fVar.s = true;
        l8fVar2.z1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, euh.c(-1.0f, -1));
        this.d.addView(this.actionBar, euh.e(-1, -2, 48));
        v91 v91Var2 = this.d;
        rp2 rp2Var = new rp2(this);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(v91Var2, rp2Var);
        v91 v91Var3 = this.d;
        this.fragmentView = v91Var3;
        return v91Var3;
    }

    @Override // pu5
    public final boolean d() {
        return true;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.V) {
            dxb dxbVar = (dxb) objArr[0];
            if (dxbVar.id == this.c) {
                this.N = dxbVar;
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

    @Override // pu5
    public final gn8 getCloseIntoObject() {
        return null;
    }

    @Override // pu5
    public final String getInitialSearchString() {
        return ((wc) this.r.b).getText().toString();
    }

    public final void h0() {
        this.b.a((this.h == this.n && TextUtils.equals(((wc) this.r.b).getText().toString(), this.f)) ? false : true, true);
    }

    public final void i0(long j) {
        mk7.w1(this.currentAccount).b3(j, this.c, true, false, new qp2(this, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0() {
        this.K = null;
        mk7.w1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        n0(false, true);
        this.x.m(null, null, this.I, this.M);
    }

    public final void k0(v6f v6fVar) {
        bxb O0;
        TLRPC.ChatPhoto chatPhoto;
        int i = v6fVar.d;
        byte b = 0;
        if (i == 140) {
            if (this.J.g() || (chatPhoto = (O0 = getMessagesController().O0(Long.valueOf(this.c))).photo) == null || chatPhoto.photo_big == null) {
                return;
            }
            au5 au5Var = null;
            PhotoViewer.s0().U1(null, this, null);
            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
            int i2 = chatPhoto2.dc_id;
            if (i2 != 0) {
                chatPhoto2.photo_big.dc_id = i2;
            }
            dxb dxbVar = this.N;
            if (dxbVar != null) {
                TLRPC.Photo photo = dxbVar.chat_photo;
                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                    au5Var = au5.j(this.N.chat_photo.video_sizes.get(0), this.N.chat_photo);
                }
            }
            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, au5Var, null, null, null, 0, this.P, null, 0L, 0L, 0L, true, null, null);
            return;
        }
        if (i == 141) {
            this.J.n(this.K != null, new pp2(this, b), new h5((byte) 6), 0);
            return;
        }
        if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
            vh2 vh2Var = new vh2(bundle);
            vh2Var.J0(this.N);
            presentFragment(vh2Var);
            return;
        }
        if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 0);
            vh2 vh2Var2 = new vh2(bundle2);
            vh2Var2.J0(this.N);
            presentFragment(vh2Var2);
            return;
        }
        if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new gq2(bundle3));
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
            qk.r(this, false, this.M, null, false, true, true, false, new rp2(this));
            return;
        }
        if (i == 146) {
            dr2.e(this.O, this, this.currentAccount, this.M);
            return;
        }
        Object obj = v6fVar.H;
        if (obj instanceof bxb) {
            presentFragment(yv1.ra(-((bxb) obj).id));
        } else if (obj instanceof k2d) {
            presentFragment(yv1.ra(((k2d) obj).id));
        }
    }

    public final boolean l0(v6f v6fVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        Object obj = v6fVar.H;
        byte b = 1;
        if (!(obj instanceof bxb)) {
            if (obj instanceof k2d) {
                k2d k2dVar = (k2d) obj;
                j = k2dVar.id;
                v = faf.v(k2dVar);
                bxb bxbVar = this.M;
                z = bxbVar != null && ((k2dVar.bot && k2dVar.bot_can_edit) || qe2.y(27, bxbVar));
                z2 = false;
            }
            return false;
        }
        bxb bxbVar2 = (bxb) obj;
        j = -bxbVar2.id;
        boolean V = qe2.V(bxbVar2);
        bxb bxbVar3 = this.M;
        z = bxbVar3 != null && (bxbVar2.creator || qe2.y(27, bxbVar3));
        z2 = V;
        v = false;
        boolean z3 = z;
        int b2 = dr2.b(this.currentAccount, j);
        boolean z4 = b2 == 1 || b2 == 2;
        if (z3 || z4) {
            h16 I = h16.I(this.d, null, view);
            I.l(R.drawable.msg_viewintopic, fj6.M0(v ? 2131751833 : z2 ? 2131751832 : 2131751831, null), new op2(this, j, b), z4);
            I.m(R.drawable.msg_cancel, new on1(this, v, z2, j, (byte) 1), fj6.M0(2131751838, null), z3, true);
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
        oc9 oc9Var = (oc9) this.e.K1(ex7.g2);
        if (oc9Var != null) {
            oc9Var.a(!z);
        }
        oc9 oc9Var2 = (oc9) this.e.K1(ex7.f2);
        if (oc9Var2 != null) {
            oc9Var2.a(z);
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<u91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<u91, Float>) property2, 0.0f));
        }
        this.y.setDuration(180L);
        this.y.addListener(new y7((Object) this, z, (byte) 22));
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
        bxb O0 = getMessagesController().O0(Long.valueOf(this.c));
        this.M = O0;
        boolean z = O0 != null && ((tL_chatBannedRights = O0.default_banned_rights) == null || !tL_chatBannedRights.manage_linked_peers);
        this.h = z;
        this.n = z;
        this.N = getMessagesController().P0(this.c);
        qu5 qu5Var = new qu5(3, true, true);
        this.J = qu5Var;
        qu5Var.a = this;
        qu5Var.b = this;
        getNotificationCenter().b(this, ex7.V);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.V);
        qu5 qu5Var = this.J;
        if (qu5Var != null) {
            qu5Var.c();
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
            a75 a75Var = this.a;
            if (a75Var != null) {
                a75Var.a(getThemedColor(yle.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // pu5
    public final void p(g6c g6cVar, g6c g6cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new lj1(this, photoSize2, g6cVar, g6cVar2, videoSize, d, str, photoSize));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        qu5 qu5Var = this.J;
        if (qu5Var != null) {
            qu5Var.f = bundle.getString("path");
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        qu5 qu5Var = this.J;
        if (qu5Var != null && (str = qu5Var.f) != null) {
            bundle.putString("path", str);
        }
        ie ieVar = this.r;
        if (ieVar != null) {
            String obj = ((wc) ieVar.b).getText().toString();
            if (obj.isEmpty()) {
                return;
            }
            bundle.putString("nameTextView", obj);
        }
    }

    @Override // pu5
    public final void c0() {
    }

    @Override // lc4
    public final void V(float f, int i) {
    }
}
