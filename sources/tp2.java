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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tp2 extends e implements nu5, uv7, kc4 {
    public RadialProgressView H;
    public sd0 I;
    public ou5 J;
    public TLRPC.FileLocation K;
    public u8 L;
    public tub M;
    public vub N;
    public final ze[] O;
    public final rp2 P;
    public z65 a;
    public final fo0 b;
    public long c;
    public u91 d;
    public t4f e;
    public String f;
    public boolean h;
    public boolean n;
    public ie r;
    public sp2 s;
    public t91 w;
    public cg0 x;
    public AnimatorSet y;

    public tp2(Bundle bundle) {
        super(bundle);
        this.b = new fo0(0, this, h63.h, 320L, false);
        this.O = new ze[1];
        this.P = new rp2(this);
    }

    @Override // nu5
    public final boolean B() {
        return false;
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        this.L.setAlpha(f);
        this.L.setScaleX(nm.V1(0.75f, 1.0f, f));
        this.L.setScaleY(nm.V1(0.75f, 1.0f, f));
        this.L.setVisibility(f > 0.0f ? 0 : 8);
    }

    @Override // nu5
    public final void N(float f) {
        RadialProgressView radialProgressView = this.H;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override // nu5
    public final void V(boolean z, boolean z2) {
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
        this.actionBar.setActionBarMenuOnItemClick(new fi2(this, (byte) 2));
        z65 z65Var = new z65();
        this.a = z65Var;
        z65Var.a(getThemedColor(aje.X5));
        this.actionBar.U(new kn0(z65Var, z65Var, z65Var), ksg.p(this.resourceProvider), false);
        this.actionBar.U0 = true;
        u91 u91Var = new u91(this, context);
        this.d = u91Var;
        cke.h(aje.U6, null, u91Var);
        this.I = new sd0(this.M);
        sp2 sp2Var = new sp2(context);
        this.s = sp2Var;
        sp2Var.a.g(this.M, this.I);
        this.x = this.s.a;
        String l = fj3.l(this.M);
        this.f = l;
        wie wieVar = this.resourceProvider;
        ie ieVar = new ie(context, (byte) 16);
        wc wcVar = new wc(context, (byte) 3);
        ieVar.b = wcVar;
        cke.X(wcVar, aje.A6, wieVar);
        cke.G(wcVar, aje.Rc, wieVar);
        cke.D(wcVar, aje.B6, wieVar);
        wcVar.setTextSize(1, 16.0f);
        wcVar.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
        wcVar.setBackground(null);
        wcVar.setImeOptions(wcVar.getImeOptions() | TLObject.FLAG_28);
        wcVar.setInputType(wcVar.getInputType() | TLObject.FLAG_14);
        wcVar.setPadding(nm.M(4.0f), nm.M(10.0f), nm.M(4.0f), nm.M(11.0f));
        wcVar.setMinHeight(nm.M(50.0f));
        ieVar.addView(wcVar, nqh.d(-1, -2.0f, (ki6.a0 ? (byte) 5 : (byte) 3) | 16, 13.0f, 0.0f, 13.0f, 0.0f));
        this.r = ieVar;
        wcVar.setText(l);
        ((wc) this.r.b).setSelection(l.length());
        ((wc) this.r.b).addTextChangedListener(new u(this, (byte) 18));
        u8 u8Var = new u8(this, context);
        this.L = u8Var;
        cke.X(u8Var, aje.Bi, getResourceProvider());
        this.L.setText(ki6.M0(2131745508, null));
        this.L.setTypeface(nm.o());
        this.L.setTextSize(1, 14.0f);
        this.L.setGravity(17);
        this.L.setVisibility(8);
        this.L.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        this.L.setOnClickListener(new o81(this, (byte) 19));
        cxh.a(this.L);
        this.actionBar.addView(this.L, nqh.d(-2, 56.0f, 85, 0.0f, 0.0f, 12.0f, 0.0f));
        t91 t91Var = new t91(this, context);
        this.w = t91Var;
        this.s.addView(t91Var, nqh.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.H = radialProgressView;
        radialProgressView.setSize(nm.M(30.0f));
        this.H.setProgressColor(-1);
        this.H.setNoProgress(false);
        this.s.addView(this.H, nqh.d(64, 64.0f, 81, 0.0f, 0.0f, 0.0f, 32.0f));
        n0(false, false);
        t4f t4fVar = new t4f(this, new pp2(this, b), new qp2(this), new qp2(this));
        this.e = t4fVar;
        t4fVar.setClipToPadding(false);
        t4f t4fVar2 = this.e;
        o4f o4fVar = t4fVar2.j3;
        o4fVar.r = false;
        o4fVar.s = true;
        t4fVar2.z1();
        this.actionBar.setBackground(null);
        this.d.addView(this.e, nqh.c(-1.0f, -1));
        this.d.addView(this.actionBar, nqh.e(-1, -2, 48));
        u91 u91Var2 = this.d;
        qp2 qp2Var = new qp2(this);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(u91Var2, qp2Var);
        u91 u91Var3 = this.d;
        this.fragmentView = u91Var3;
        return u91Var3;
    }

    @Override // nu5
    public final boolean d() {
        return true;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.V) {
            vub vubVar = (vub) objArr[0];
            if (vubVar.id == this.c) {
                this.N = vubVar;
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

    @Override // nu5
    public final ol8 getCloseIntoObject() {
        return null;
    }

    @Override // nu5
    public final String getInitialSearchString() {
        return ((wc) this.r.b).getText().toString();
    }

    public final void h0() {
        this.b.a((this.h == this.n && TextUtils.equals(((wc) this.r.b).getText().toString(), this.f)) ? false : true, true);
    }

    public final void i0(long j) {
        gj7.w1(this.currentAccount).d3(j, this.c, true, false, new pp2(this, (byte) 0));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final /* synthetic */ void j0() {
        this.K = null;
        gj7.w1(this.currentAccount).z(this.c, null, null, null, null, 0.0d, null, null, null, null);
        n0(false, true);
        this.x.m(null, null, this.I, this.M);
    }

    public final void k0(d3f d3fVar) {
        tub O0;
        TLRPC.ChatPhoto chatPhoto;
        int i = d3fVar.d;
        byte b = 0;
        if (i == 140) {
            if (this.J.g() || (chatPhoto = (O0 = getMessagesController().O0(Long.valueOf(this.c))).photo) == null || chatPhoto.photo_big == null) {
                return;
            }
            yt5 yt5Var = null;
            PhotoViewer.s0().U1(null, this, null);
            TLRPC.ChatPhoto chatPhoto2 = O0.photo;
            int i2 = chatPhoto2.dc_id;
            if (i2 != 0) {
                chatPhoto2.photo_big.dc_id = i2;
            }
            vub vubVar = this.N;
            if (vubVar != null) {
                TLRPC.Photo photo = vubVar.chat_photo;
                if ((photo instanceof TLRPC.TL_photo) && !photo.video_sizes.isEmpty()) {
                    yt5Var = yt5.j(this.N.chat_photo.video_sizes.get(0), this.N.chat_photo);
                }
            }
            PhotoViewer.s0().n1(null, O0.photo.photo_big, null, yt5Var, null, null, null, 0, this.P, null, 0L, 0L, 0L, true, null, null);
            return;
        }
        if (i == 141) {
            this.J.n(this.K != null, new op2(this, b), new h5((byte) 6), 0);
            return;
        }
        if (i == 142) {
            Bundle bundle = new Bundle();
            bundle.putLong("chat_id", this.c);
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
            uh2 uh2Var = new uh2(bundle);
            uh2Var.J0(this.N);
            presentFragment(uh2Var);
            return;
        }
        if (i == 144) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("chat_id", this.c);
            bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 0);
            uh2 uh2Var2 = new uh2(bundle2);
            uh2Var2.J0(this.N);
            presentFragment(uh2Var2);
            return;
        }
        if (i == 143) {
            Bundle bundle3 = new Bundle();
            bundle3.putLong("community_id", this.c);
            presentFragment(new fq2(bundle3));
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
            qk.r(this, false, this.M, null, false, true, true, false, new qp2(this));
            return;
        }
        if (i == 146) {
            cr2.e(this.O, this, this.currentAccount, this.M);
            return;
        }
        Object obj = d3fVar.H;
        if (obj instanceof tub) {
            presentFragment(yv1.ra(-((tub) obj).id));
        } else if (obj instanceof qzc) {
            presentFragment(yv1.ra(((qzc) obj).id));
        }
    }

    public final boolean l0(d3f d3fVar, View view) {
        long j;
        boolean v;
        boolean z;
        boolean z2;
        Object obj = d3fVar.H;
        byte b = 1;
        if (!(obj instanceof tub)) {
            if (obj instanceof qzc) {
                qzc qzcVar = (qzc) obj;
                j = qzcVar.id;
                v = n6f.v(qzcVar);
                tub tubVar = this.M;
                z = tubVar != null && ((qzcVar.bot && qzcVar.bot_can_edit) || pe2.y(27, tubVar));
                z2 = false;
            }
            return false;
        }
        tub tubVar2 = (tub) obj;
        j = -tubVar2.id;
        boolean V = pe2.V(tubVar2);
        tub tubVar3 = this.M;
        z = tubVar3 != null && (tubVar2.creator || pe2.y(27, tubVar3));
        z2 = V;
        v = false;
        boolean z3 = z;
        int b2 = cr2.b(this.currentAccount, j);
        boolean z4 = b2 == 1 || b2 == 2;
        if (z3 || z4) {
            g16 I = g16.I(this.d, null, view);
            I.l(R.drawable.msg_viewintopic, ki6.M0(v ? 2131751833 : z2 ? 2131751832 : 2131751831, null), new np2(this, j, b), z4);
            I.m(R.drawable.msg_cancel, new nn1(this, v, z2, j, (byte) 1), ki6.M0(2131751838, null), z3, true);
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
        va9 va9Var = (va9) this.e.K1(yv7.g2);
        if (va9Var != null) {
            va9Var.a(!z);
        }
        va9 va9Var2 = (va9) this.e.K1(yv7.f2);
        if (va9Var2 != null) {
            va9Var2.a(z);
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
            animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView3, (Property<RadialProgressView, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.w, (Property<t91, Float>) property, 1.0f));
        } else {
            Property property2 = View.ALPHA;
            animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView2, (Property<RadialProgressView, Float>) property2, 0.0f), ObjectAnimator.ofFloat(this.w, (Property<t91, Float>) property2, 0.0f));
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
        tub O0 = getMessagesController().O0(Long.valueOf(this.c));
        this.M = O0;
        boolean z = O0 != null && ((tL_chatBannedRights = O0.default_banned_rights) == null || !tL_chatBannedRights.manage_linked_peers);
        this.h = z;
        this.n = z;
        this.N = getMessagesController().P0(this.c);
        ou5 ou5Var = new ou5(3, true, true);
        this.J = ou5Var;
        ou5Var.a = this;
        ou5Var.b = this;
        getNotificationCenter().b(this, yv7.V);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yv7.V);
        ou5 ou5Var = this.J;
        if (ou5Var != null) {
            ou5Var.c();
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
            z65 z65Var = this.a;
            if (z65Var != null) {
                z65Var.a(getThemedColor(aje.X5));
            }
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.invalidate();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // nu5
    public final void p(p3c p3cVar, p3c p3cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new kj1(this, photoSize2, p3cVar, p3cVar2, videoSize, d, str, photoSize));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        ou5 ou5Var = this.J;
        if (ou5Var != null) {
            ou5Var.f = bundle.getString("path");
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        ou5 ou5Var = this.J;
        if (ou5Var != null && (str = ou5Var.f) != null) {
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

    @Override // nu5
    public final void c0() {
    }

    @Override // kc4
    public final void a0(float f, int i) {
    }
}
