// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class p51 extends xjc implements qv7 {
    public String E;
    public TLRPC.InputDocument F;
    public boolean G;
    public String H;
    public String I;
    public long J;
    public boolean K;
    public boolean L;
    public o51 M;
    public hva f;
    public l51 h;
    public k51 n;
    public k3a r;
    public n51 s;
    public n51 w;
    public TLRPC.Document y;
    public final i51 e = new i51(this, 1);
    public boolean x = true;

    public p51() {
        sy6 mediaDataController = getMediaDataController();
        TLRPC.Document document = mediaDataController.z0;
        mediaDataController.p1();
        this.y = document;
        this.L = j0();
    }

    @Override // xjc
    public final void a0(ArrayList arrayList, vjc vjcVar) {
        arrayList.add(kic.k(this.h));
        arrayList.add(kic.v(ki6.M0(2131752699, null)));
        arrayList.add(kic.k(this.s));
        arrayList.add(kic.k(this.w));
        if (this.x) {
            arrayList.add(kic.f(ki6.M0(2131752695, null), ki6.M0(2131752694, null), 1));
        } else if (this.E != null) {
            String M0 = ki6.M0(2131752695, null);
            String str = this.E;
            kic kicVar = new kic(3);
            kicVar.d = 1;
            kicVar.m = M0;
            kicVar.H = str;
            arrayList.add(kicVar);
        } else {
            String M02 = ki6.M0(2131752695, null);
            TLRPC.Document document = this.y;
            kic kicVar2 = new kic(3);
            kicVar2.d = 1;
            kicVar2.m = M02;
            kicVar2.H = document;
            arrayList.add(kicVar2);
        }
        arrayList.add(kic.E(ki6.M0(2131752698, null)));
        boolean j0 = j0();
        this.L = !j0;
        if (!j0) {
            arrayList.add(kic.E(null));
            kic e = kic.e(2, ki6.M0(2131752696, null));
            e.s = true;
            arrayList.add(e);
        }
        kic kicVar3 = new kic(8);
        kicVar3.m = null;
        arrayList.add(kicVar3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xjc
    public final void c0(kic kicVar, View view) {
        int i = kicVar.d;
        byte b = 1;
        if (i == 1) {
            b04 b04Var = new b04(getResourceProvider(), getParentActivity(), true, true);
            b04Var.u1 = new q11(this, view, b);
            b04Var.v1 = new i51(this, 0 == true ? 1 : 0);
            for (View view2 : b04Var.l1.getViewPages()) {
                if (view2 instanceof qz3) {
                    pz3 pz3Var = ((qz3) view2).c;
                    if (pz3Var.I == null) {
                        pz3Var.D(null);
                    }
                }
            }
            showDialog(b04Var);
            return;
        }
        if (i == 2) {
            this.s.setText("");
            this.w.setText("");
            bm.w1(this.s.d);
            bm.w1(this.w.d);
            this.x = true;
            this.n.c("", "");
            k51 k51Var = this.n;
            sy6 d0 = sy6.d0(this.currentAccount);
            TLRPC.Document document = d0.z0;
            d0.p1();
            this.y = document;
            k51Var.setSticker(document);
            i51 i51Var = this.e;
            bm.r(i51Var);
            bm.g3(i51Var, 5000L);
            h0(true);
        }
    }

    @Override // xjc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        bm.Y2(getParentActivity(), this.classGuid);
        getUserConfig().f();
        this.n = new k51(context, this.currentAccount, this.y, getResourceProvider());
        l51 l51Var = new l51(this, context);
        this.h = l51Var;
        l51Var.setWillNotDraw(false);
        this.r = gyb.e0(bm.M(16.0f), this.n, this.h, getResourceProvider());
        this.n.setBackground(new ColorDrawable(0));
        m51 m51Var = new m51(context, (byte) 0);
        m51Var.setScaleType(ImageView.ScaleType.MATRIX);
        m51Var.setImageDrawable(mv8.d(null, this.currentAccount, getUserConfig().e(), gyb.I.o()));
        this.h.addView(m51Var, l3f.e(-1, -1, uv7.D1));
        this.h.addView(this.n, l3f.d(-2, -2.0f, 17, 42.0f, 18.0f, 42.0f, 18.0f));
        n51 n51Var = new n51(this, context, ki6.M0(2131752693, null), getMessagesController().n4.t2.f(), this.resourceProvider, (byte) 0);
        this.s = n51Var;
        n51Var.r = true;
        n51Var.setShowLimitOnFocus(true);
        n51 n51Var2 = this.s;
        int i = gyb.X5;
        izb.h(i, getResourceProvider(), n51Var2);
        this.s.setDivider(true);
        n51 n51Var3 = this.s;
        n51Var3.getClass();
        n51Var3.d(new e92(n51Var3, b));
        n51 n51Var4 = new n51(this, context, ki6.M0(2131752697, null), getMessagesController().n4.u2.f(), this.resourceProvider, (byte) 1);
        this.w = n51Var4;
        n51Var4.setShowLimitOnFocus(true);
        izb.h(i, getResourceProvider(), this.w);
        this.w.setDivider(true);
        n51 n51Var5 = this.w;
        n51Var5.getClass();
        n51Var5.d(new e92(n51Var5, b));
        this.n.c("", "");
        super.createView(context);
        this.b.setBackground(null);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        this.a.h3.r = false;
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 13));
        this.f = this.simpleActionBar.C(1, ki6.M0(2131745586, null), null, null);
        h0(false);
        this.a.addOnLayoutChangeListener(new rx0(this, b));
        byte b2 = 10;
        this.a.k(new y(this, b2));
        za zaVar = this.a;
        zaVar.j3 = true;
        zaVar.setClipChildren(false);
        View view = this.fragmentView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
        }
        m0();
        new g46(this.fragmentView, false, new ah2(this, b2));
        return this.fragmentView;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.G0) {
            m0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final gg9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(boolean z) {
        if (this.f != null) {
            this.f.a(i0(), z);
            za zaVar = this.a;
            if (zaVar == null || zaVar.h3 == null || this.L == (!j0())) {
                return;
            }
            za zaVar2 = this.a;
            if (zaVar2 != null && zaVar2.getChildCount() > 0) {
                View view = null;
                int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i2 = -1;
                for (int i3 = 0; i3 < this.a.getChildCount(); i3++) {
                    int T = RecyclerView.T(this.a.getChildAt(i3));
                    View childAt = this.a.getChildAt(i3);
                    if (T != -1 && childAt.getTop() < i) {
                        i = childAt.getTop();
                        i2 = T;
                        view = childAt;
                    }
                }
                if (view != null) {
                    this.c = i2;
                    int top = view.getTop();
                    this.d = top;
                    if (this.c == 0 && top > bm.M(88.0f)) {
                        this.d = bm.M(88.0f);
                    }
                    this.a.g3.g1(i2, view.getTop() - this.a.getPaddingTop());
                }
            }
            this.a.h3.O(true);
            int i4 = this.c;
            if (i4 >= 0) {
                za zaVar3 = this.a;
                zaVar3.g3.g1(i4, this.d - zaVar3.getPaddingTop());
            }
        }
    }

    public final boolean i0() {
        TLRPC.Document document;
        String charSequence = this.s.getText().toString();
        String str = this.H;
        if (str == null) {
            str = "";
        }
        if (!TextUtils.equals(charSequence, str)) {
            return true;
        }
        String charSequence2 = this.w.getText().toString();
        String str2 = this.I;
        if (!TextUtils.equals(charSequence2, str2 != null ? str2 : "")) {
            return true;
        }
        boolean z = this.x;
        if (((z || (document = this.y) == null) ? 0L : document.id) == this.J) {
            return (z || this.F == null) ? false : true;
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0() {
        n51 n51Var = this.s;
        if (n51Var == null || this.w == null) {
            return true;
        }
        return TextUtils.isEmpty(n51Var.getText()) && TextUtils.isEmpty(this.w.getText()) && this.x;
    }

    public final void k0() {
        p51 p51Var;
        iz2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        if (getParentActivity() == null || getParentActivity() == null || this.M != null) {
            p51Var = this;
        } else {
            p51Var = this;
            o51 o51Var = new o51(p51Var, getParentActivity(), this, this.resourceProvider, (byte) 0);
            p51Var.M = o51Var;
            o51Var.d3 = new ekd(p51Var);
        }
        p51Var.M.p1.getClass();
        ChatAttachAlertPhotoLayout.E0();
        p51Var.M.X0(1, false);
        o51 o51Var2 = p51Var.M;
        o51Var2.Y2 = true;
        o51Var2.b0(new c(p51Var, (byte) 20));
        p51Var.M.v0();
        o51 o51Var3 = p51Var.M;
        o51Var3.z0 = null;
        if (p51Var.visibleDialog != null) {
            o51Var3.show();
        } else {
            p51Var.showDialog(o51Var3);
        }
    }

    public final void l0() {
        TLRPC.Document document;
        hva hvaVar = this.f;
        if (hvaVar.y.f) {
            return;
        }
        hvaVar.b(true);
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        TL_account.updateBusinessIntro updatebusinessintro = new TL_account.updateBusinessIntro();
        TLRPC.TL_inputDocument tL_inputDocument = null;
        if (!j0()) {
            updatebusinessintro.flags |= 1;
            TL_account.TL_inputBusinessIntro tL_inputBusinessIntro = new TL_account.TL_inputBusinessIntro();
            updatebusinessintro.intro = tL_inputBusinessIntro;
            tL_inputBusinessIntro.title = this.s.getText().toString();
            updatebusinessintro.intro.description = this.w.getText().toString();
            if (!this.x && (this.y != null || this.F != null)) {
                TL_account.TL_inputBusinessIntro tL_inputBusinessIntro2 = updatebusinessintro.intro;
                tL_inputBusinessIntro2.flags |= 1;
                TLRPC.InputDocument inputDocument = this.F;
                if (inputDocument != null) {
                    tL_inputBusinessIntro2.sticker = inputDocument;
                } else {
                    oj7 messagesController = getMessagesController();
                    TLRPC.Document document2 = this.y;
                    messagesController.getClass();
                    if (document2 != null) {
                        tL_inputDocument = new TLRPC.TL_inputDocument();
                        tL_inputDocument.id = document2.id;
                        tL_inputDocument.access_hash = document2.access_hash;
                        byte[] bArr = document2.file_reference;
                        tL_inputDocument.file_reference = bArr;
                        if (bArr == null) {
                            tL_inputDocument.file_reference = new byte[0];
                        }
                    }
                    tL_inputBusinessIntro2.sticker = tL_inputDocument;
                }
            }
            if (Y1 != null) {
                Y1.flags2 |= 16;
                TL_account.TL_businessIntro tL_businessIntro = new TL_account.TL_businessIntro();
                Y1.business_intro = tL_businessIntro;
                TL_account.TL_inputBusinessIntro tL_inputBusinessIntro3 = updatebusinessintro.intro;
                tL_businessIntro.title = tL_inputBusinessIntro3.title;
                tL_businessIntro.description = tL_inputBusinessIntro3.description;
                if (!this.x && (document = this.y) != null) {
                    tL_businessIntro.flags |= 1;
                    tL_businessIntro.sticker = document;
                }
            }
        } else if (Y1 != null) {
            Y1.flags2 &= -17;
            Y1.business_intro = null;
        }
        getConnectionsManager().sendRequest(updatebusinessintro, new tf(this, (byte) 9));
        getMessagesStorage().p2(Y1, false);
    }

    public final void m0() {
        TLRPC.Document document;
        vjc vjcVar;
        if (this.K) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().o3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessIntro tL_businessIntro = Y1.business_intro;
        n51 n51Var = this.s;
        if (tL_businessIntro != null) {
            String str = tL_businessIntro.title;
            this.H = str;
            n51Var.setText(str);
            n51 n51Var2 = this.w;
            String str2 = Y1.business_intro.description;
            this.I = str2;
            n51Var2.setText(str2);
            document = Y1.business_intro.sticker;
            this.y = document;
        } else {
            this.H = "";
            n51Var.setText("");
            n51 n51Var3 = this.w;
            this.I = "";
            n51Var3.setText("");
            document = null;
            this.F = null;
            this.y = null;
        }
        this.J = document == null ? 0L : document.id;
        this.x = document == null;
        k51 k51Var = this.n;
        if (k51Var != null) {
            k51Var.c(this.s.getText().toString(), this.w.getText().toString());
            k51 k51Var2 = this.n;
            TLRPC.Document document2 = this.y;
            if (document2 == null || this.x) {
                sy6 d0 = sy6.d0(this.currentAccount);
                TLRPC.Document document3 = d0.z0;
                d0.p1();
                document2 = document3;
            }
            k51Var2.setSticker(document2);
        }
        if (this.x) {
            i51 i51Var = this.e;
            bm.r(i51Var);
            bm.g3(i51Var, 5000L);
        }
        za zaVar = this.a;
        if (zaVar != null && (vjcVar = zaVar.h3) != null) {
            vjcVar.O(true);
        }
        this.K = true;
    }

    public final void n0() {
        if (this.h.getParent() instanceof View) {
            int top = ((View) this.h.getParent()).getTop();
            float i = Utilities.i((top + r1) / (this.h.getMeasuredHeight() - bm.M(36.0f)), 1.0f, 0.65f);
            this.n.setScaleX(i);
            this.n.setScaleY(i);
            this.n.setAlpha(Utilities.i(i * 2.0f, 1.0f, 0.0f));
            this.h.invalidate();
        }
    }

    public final void o0() {
        k51 k51Var = this.n;
        if (k51Var != null && k51Var.isAttachedToWindow() && this.x) {
            k51 k51Var2 = this.n;
            sy6 d0 = sy6.d0(this.currentAccount);
            TLRPC.Document document = d0.z0;
            d0.p1();
            i51 i51Var = new i51(this, (byte) 2);
            if (document == null) {
                k51Var2.getClass();
                return;
            }
            AnimatorSet animatorSet = k51Var2.H;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            k51Var2.n.getImageReceiver().h1 = new xb2(k51Var2, i51Var);
            nqb f = ls3.f(document, gyb.Wc, 1.0f, null);
            if (f != null) {
                k51Var2.n.q(vt5.b(document), zb2.a(document), f, document);
            } else {
                k51Var2.n.j(vt5.b(document), zb2.a(document), vt5.c(xf4.x(document.thumbs, 90, false, null, false), document), null, 0, document);
            }
            k51Var2.n.setOnClickListener(new fd1((Object) k51Var2, (Object) document, (byte) 18));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!i0()) {
            return super.onBackPressed(z);
        }
        final byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ki6.M0(2131743393, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ki6.M0(2131752692, null);
            alertDialog$Builder.j(ki6.M0(2131754201, null), new vd(this) { // from class: j51
                public final /* synthetic */ p51 b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void o(de deVar2, int i) {
                    byte b2 = b;
                    p51 p51Var = this.b;
                    switch (b2) {
                        case 0:
                            p51Var.l0();
                            break;
                        default:
                            p51Var.finishFragment();
                            break;
                    }
                }
            });
            final byte b2 = 1;
            alertDialog$Builder.g(ki6.M0(2131747222, null), new vd(this) { // from class: j51
                public final /* synthetic */ p51 b;

                {
                    this.b = this;
                }

                @Override // vd
                public final void o(de deVar2, int i) {
                    byte b22 = b2;
                    p51 p51Var = this.b;
                    switch (b22) {
                        case 0:
                            p51Var.l0();
                            break;
                        default:
                            p51Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(deVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, uv7.G0);
        sy6.d0(this.currentAccount).D(0);
        sy6.d0(this.currentAccount).Y0(false, true, false, 0);
        sy6.d0(this.currentAccount).Y0(false, true, false, 2);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, uv7.G0);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
