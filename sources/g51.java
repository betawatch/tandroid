// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class g51 extends lgf implements fq7 {
    public String H;
    public hzb I;
    public boolean J;
    public String K;
    public String L;
    public long M;
    public boolean N;
    public boolean O;
    public f51 P;
    public vja f;
    public c51 h;
    public b51 n;
    public du9 r;
    public e51 s;
    public e51 w;
    public dsb y;
    public final z41 e = new z41(this, 1);
    public boolean x = true;

    public g51() {
        ut6 mediaDataController = getMediaDataController();
        dsb dsbVar = mediaDataController.C0;
        mediaDataController.q1();
        this.y = dsbVar;
        this.O = p0();
    }

    @Override // lgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        pm.a3(getParentActivity(), this.classGuid);
        getUserConfig().f();
        this.n = new b51(context, this.currentAccount, this.y, getResourceProvider());
        c51 c51Var = new c51(this, context);
        this.h = c51Var;
        c51Var.setWillNotDraw(false);
        this.r = eve.f0(pm.M(16.0f), this.n, this.h, getResourceProvider());
        d51 d51Var = new d51(context, (byte) 0);
        d51Var.setScaleType(ImageView.ScaleType.MATRIX);
        d51Var.setImageDrawable(ro8.d(null, this.currentAccount, getUserConfig().e(), eve.I.o()));
        this.h.addView(d51Var, f2i.e(-1, -1, jq7.D1));
        this.h.addView(this.n, f2i.d(-2, -2.0f, 17, 42.0f, 18.0f, 42.0f, 18.0f));
        e51 e51Var = new e51(this, context, md6.M0(2131752661, null), getMessagesController().r4.C2.f(), this.resourceProvider, (byte) 0);
        this.s = e51Var;
        e51Var.r = true;
        e51Var.setShowLimitOnFocus(true);
        e51 e51Var2 = this.s;
        int i = eve.X5;
        fwe.h(i, getResourceProvider(), e51Var2);
        this.s.setDivider(true);
        e51 e51Var3 = this.s;
        e51Var3.getClass();
        e51Var3.d(new b72(e51Var3, b));
        e51 e51Var4 = new e51(this, context, md6.M0(2131752665, null), getMessagesController().r4.D2.f(), this.resourceProvider, (byte) 1);
        this.w = e51Var4;
        e51Var4.setShowLimitOnFocus(true);
        fwe.h(i, getResourceProvider(), this.w);
        this.w.setDivider(true);
        e51 e51Var5 = this.w;
        e51Var5.getClass();
        e51Var5.d(new b72(e51Var5, b));
        this.n.c("", "");
        super.createView(context);
        this.b.setBackground(null);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        this.a.j3.r = false;
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 13));
        this.f = this.simpleActionBar.D(1, md6.M0(2131745475, null), null, null);
        m0(false);
        this.a.addOnLayoutChangeListener(new kx0(this, b));
        this.a.l(new x(this, (byte) 11));
        za zaVar = this.a;
        zaVar.l3 = true;
        zaVar.setClipChildren(false);
        View view = this.fragmentView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
        }
        t0();
        new bz5(this.fragmentView, false, new fe2(this, (byte) 9));
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.G0) {
            t0();
        }
    }

    @Override // lgf
    public final void e0(ArrayList arrayList, jgf jgfVar) {
        arrayList.add(zef.k(this.h));
        arrayList.add(zef.v(md6.M0(2131752667, null)));
        arrayList.add(zef.k(this.s));
        arrayList.add(zef.k(this.w));
        if (this.x) {
            arrayList.add(zef.f(md6.M0(2131752663, null), md6.M0(2131752662, null), 1));
        } else if (this.H != null) {
            String M0 = md6.M0(2131752663, null);
            String str = this.H;
            zef zefVar = new zef(3);
            zefVar.d = 1;
            zefVar.m = M0;
            zefVar.H = str;
            arrayList.add(zefVar);
        } else {
            String M02 = md6.M0(2131752663, null);
            dsb dsbVar = this.y;
            zef zefVar2 = new zef(3);
            zefVar2.d = 1;
            zefVar2.m = M02;
            zefVar2.H = dsbVar;
            arrayList.add(zefVar2);
        }
        arrayList.add(zef.E(md6.M0(2131752666, null)));
        boolean p0 = p0();
        this.O = !p0;
        if (!p0) {
            arrayList.add(zef.E(null));
            zef e = zef.e(2, md6.M0(2131752664, null));
            e.s = true;
            arrayList.add(e);
        }
        zef zefVar3 = new zef(8);
        zefVar3.m = null;
        arrayList.add(zefVar3);
    }

    @Override // lgf
    public final CharSequence g0() {
        return md6.M0(2131752668, null);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lgf
    public final void h0(zef zefVar, View view) {
        int i = zefVar.d;
        byte b = 1;
        if (i == 1) {
            sx3 sx3Var = new sx3(getResourceProvider(), getParentActivity(), true, true);
            sx3Var.x1 = new j11(this, view, b);
            sx3Var.y1 = new z41(this, 0 == true ? 1 : 0);
            for (View view2 : sx3Var.o1.getViewPages()) {
                if (view2 instanceof hx3) {
                    gx3 gx3Var = ((hx3) view2).c;
                    if (gx3Var.L == null) {
                        gx3Var.D(null);
                    }
                }
            }
            showDialog(sx3Var);
            return;
        }
        if (i == 2) {
            this.s.setText("");
            this.w.setText("");
            pm.x1(this.s.d);
            pm.x1(this.w.d);
            this.x = true;
            this.n.c("", "");
            b51 b51Var = this.n;
            ut6 e0 = ut6.e0(this.currentAccount);
            dsb dsbVar = e0.C0;
            e0.q1();
            this.y = dsbVar;
            b51Var.setSticker(dsbVar);
            z41 z41Var = this.e;
            pm.r(z41Var);
            pm.i3(z41Var, 5000L);
            m0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void m0(boolean z) {
        if (this.f != null) {
            this.f.a(n0(), z);
            za zaVar = this.a;
            if (zaVar == null || zaVar.j3 == null || this.O == (!p0())) {
                return;
            }
            za zaVar2 = this.a;
            if (zaVar2 != null && zaVar2.getChildCount() > 0) {
                View view = null;
                int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i2 = -1;
                for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
                    int U = RecyclerView.U(this.a.getChildAt(i3));
                    View childAt = this.a.getChildAt(i3);
                    if (U != -1 && childAt.getTop() < i) {
                        i = childAt.getTop();
                        i2 = U;
                        view = childAt;
                    }
                }
                if (view != null) {
                    this.c = i2;
                    int top = view.getTop();
                    this.d = top;
                    if (this.c == 0 && top > pm.M(88.0f)) {
                        this.d = pm.M(88.0f);
                    }
                    this.a.i3.g1(i2, view.getTop() - this.a.getPaddingTop());
                }
            }
            this.a.j3.O(true);
            int i4 = this.c;
            if (i4 >= 0) {
                za zaVar3 = this.a;
                zaVar3.i3.g1(i4, this.d - zaVar3.getPaddingTop());
            }
        }
    }

    public final boolean n0() {
        dsb dsbVar;
        String charSequence = this.s.getText().toString();
        String str = this.K;
        if (str == null) {
            str = "";
        }
        if (!TextUtils.equals(charSequence, str)) {
            return true;
        }
        String charSequence2 = this.w.getText().toString();
        String str2 = this.L;
        if (!TextUtils.equals(charSequence2, str2 != null ? str2 : "")) {
            return true;
        }
        boolean z = this.x;
        if (((z || (dsbVar = this.y) == null) ? 0L : dsbVar.id) == this.M) {
            return (z || this.I == null) ? false : true;
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!n0()) {
            return super.onBackPressed(z);
        }
        final byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = md6.M0(2131743186, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131752660, null);
            alertDialog$Builder.j(md6.M0(2131754169, null), new te(this) { // from class: a51
                public final /* synthetic */ g51 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void r(bf bfVar2, int i) {
                    byte b2 = b;
                    g51 g51Var = this.b;
                    switch (b2) {
                        case 0:
                            g51Var.s0();
                            break;
                        default:
                            g51Var.finishFragment();
                            break;
                    }
                }
            });
            final byte b2 = 1;
            alertDialog$Builder.g(md6.M0(2131747112, null), new te(this) { // from class: a51
                public final /* synthetic */ g51 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void r(bf bfVar2, int i) {
                    byte b22 = b2;
                    g51 g51Var = this.b;
                    switch (b22) {
                        case 0:
                            g51Var.s0();
                            break;
                        default:
                            g51Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(bfVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, jq7.G0);
        ut6.e0(this.currentAccount).E(0);
        ut6.e0(this.currentAccount).Z0(false, true, false, 0);
        ut6.e0(this.currentAccount).Z0(false, true, false, 2);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, jq7.G0);
        super.onFragmentDestroy();
    }

    public final boolean p0() {
        e51 e51Var = this.s;
        if (e51Var == null || this.w == null) {
            return true;
        }
        return TextUtils.isEmpty(e51Var.getText()) && TextUtils.isEmpty(this.w.getText()) && this.x;
    }

    public final void r0() {
        g51 g51Var;
        aw2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        if (getParentActivity() == null || getParentActivity() == null || this.P != null) {
            g51Var = this;
        } else {
            g51Var = this;
            f51 f51Var = new f51(g51Var, getParentActivity(), this, this.resourceProvider, (byte) 0);
            g51Var.P = f51Var;
            f51Var.g3 = new pk6(g51Var, (byte) 11);
        }
        g51Var.P.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        g51Var.P.X0(1, false);
        f51 f51Var2 = g51Var.P;
        f51Var2.b3 = true;
        f51Var2.a0(new d(g51Var, (byte) 20));
        g51Var.P.v0();
        f51 f51Var3 = g51Var.P;
        f51Var3.C0 = null;
        if (g51Var.visibleDialog != null) {
            f51Var3.show();
        } else {
            g51Var.showDialog(f51Var3);
        }
    }

    public final void s0() {
        dsb dsbVar;
        vja vjaVar = this.f;
        if (vjaVar.y.f) {
            return;
        }
        vjaVar.b(true);
        x8d c2 = getMessagesController().c2(getUserConfig().e());
        dzd dzdVar = new dzd();
        byte b = 0;
        izb izbVar = null;
        if (!p0()) {
            fyb fybVar = new fyb();
            dzdVar.intro = fybVar;
            fybVar.title = this.s.getText().toString();
            dzdVar.intro.description = this.w.getText().toString();
            if (!this.x && (this.y != null || this.I != null)) {
                hzb hzbVar = this.I;
                fyb fybVar2 = dzdVar.intro;
                if (hzbVar != null) {
                    fybVar2.sticker = hzbVar;
                } else {
                    rd7 messagesController = getMessagesController();
                    dsb dsbVar2 = this.y;
                    messagesController.getClass();
                    if (dsbVar2 != null) {
                        izbVar = new izb(b);
                        izbVar.id = dsbVar2.id;
                        izbVar.access_hash = dsbVar2.access_hash;
                        byte[] bArr = dsbVar2.file_reference;
                        izbVar.file_reference = bArr;
                        if (bArr == null) {
                            izbVar.file_reference = new byte[0];
                        }
                    }
                    fybVar2.sticker = izbVar;
                }
            }
            if (c2 != null) {
                c2.flags2 |= 16;
                eib eibVar = new eib();
                c2.business_intro = eibVar;
                fyb fybVar3 = dzdVar.intro;
                eibVar.title = fybVar3.title;
                eibVar.description = fybVar3.description;
                if (!this.x && (dsbVar = this.y) != null) {
                    eibVar.sticker = dsbVar;
                }
            }
        } else if (c2 != null) {
            c2.flags2 &= -17;
            c2.business_intro = null;
        }
        getConnectionsManager().sendRequest(dzdVar, new jg(this, (byte) 9));
        getMessagesStorage().r2(c2, false);
    }

    public final void t0() {
        dsb dsbVar;
        jgf jgfVar;
        if (this.N) {
            return;
        }
        x8d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        eib eibVar = c2.business_intro;
        e51 e51Var = this.s;
        if (eibVar != null) {
            String str = eibVar.title;
            this.K = str;
            e51Var.setText(str);
            e51 e51Var2 = this.w;
            String str2 = c2.business_intro.description;
            this.L = str2;
            e51Var2.setText(str2);
            dsbVar = c2.business_intro.sticker;
            this.y = dsbVar;
        } else {
            this.K = "";
            e51Var.setText("");
            e51 e51Var3 = this.w;
            this.L = "";
            e51Var3.setText("");
            dsbVar = null;
            this.I = null;
            this.y = null;
        }
        this.M = dsbVar == null ? 0L : dsbVar.id;
        this.x = dsbVar == null;
        b51 b51Var = this.n;
        if (b51Var != null) {
            b51Var.c(this.s.getText().toString(), this.w.getText().toString());
            b51 b51Var2 = this.n;
            dsb dsbVar2 = this.y;
            if (dsbVar2 == null || this.x) {
                ut6 e0 = ut6.e0(this.currentAccount);
                dsb dsbVar3 = e0.C0;
                e0.q1();
                dsbVar2 = dsbVar3;
            }
            b51Var2.setSticker(dsbVar2);
        }
        if (this.x) {
            z41 z41Var = this.e;
            pm.r(z41Var);
            pm.i3(z41Var, 5000L);
        }
        za zaVar = this.a;
        if (zaVar != null && (jgfVar = zaVar.j3) != null) {
            jgfVar.O(true);
        }
        this.N = true;
    }

    public final void u0() {
        if (this.h.getParent() instanceof View) {
            int top = ((View) this.h.getParent()).getTop();
            float i = Utilities.i((top + r1) / (this.h.getMeasuredHeight() - pm.M(36.0f)), 1.0f, 0.65f);
            this.n.setScaleX(i);
            this.n.setScaleY(i);
            this.n.setAlpha(Utilities.i(i * 2.0f, 1.0f, 0.0f));
            this.h.invalidate();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0() {
        b51 b51Var = this.n;
        if (b51Var != null && b51Var.isAttachedToWindow() && this.x) {
            b51 b51Var2 = this.n;
            ut6 e0 = ut6.e0(this.currentAccount);
            dsb dsbVar = e0.C0;
            e0.q1();
            byte b = 2;
            z41 z41Var = new z41(this, b);
            if (dsbVar == null) {
                b51Var2.getClass();
                return;
            }
            AnimatorSet animatorSet = b51Var2.J;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            b51Var2.n.getImageReceiver().k1 = new xy(b51Var2, z41Var, b);
            aeb e = iuh.e(dsbVar, eve.Wc, 1.0f, null);
            if (e != null) {
                b51Var2.n.q(vo5.b(dsbVar), q92.a(dsbVar), e, dsbVar);
            } else {
                b51Var2.n.j(vo5.b(dsbVar), q92.a(dsbVar), vo5.c(sc4.y(dsbVar.thumbs, 90, false, null, false), dsbVar), null, 0, dsbVar);
            }
            b51Var2.n.setOnClickListener(new mc1((Object) b51Var2, (Object) dsbVar, (byte) 17));
        }
    }
}
