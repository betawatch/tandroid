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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class g61 extends msc implements r18 {
    public String H;
    public TLRPC.InputDocument I;
    public boolean J;
    public String K;
    public String L;
    public long M;
    public boolean N;
    public boolean O;
    public f61 P;
    public c3b f;
    public c61 h;
    public b61 n;
    public aba r;
    public e61 s;
    public e61 w;
    public TLRPC.Document y;
    public final z51 e = new z51(this, 1);
    public boolean x = true;

    public g61() {
        l47 mediaDataController = getMediaDataController();
        TLRPC.Document document = mediaDataController.C0;
        mediaDataController.p1();
        this.y = document;
        this.O = p0();
    }

    @Override // msc, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        cm.Y2(getParentActivity(), this.classGuid);
        getUserConfig().f();
        this.n = new b61(context, this.currentAccount, this.y, getResourceProvider());
        c61 c61Var = new c61(this, context);
        this.h = c61Var;
        c61Var.setWillNotDraw(false);
        this.r = j6c.e0(cm.M(16.0f), this.n, this.h, getResourceProvider());
        d61 d61Var = new d61(context, (byte) 0);
        d61Var.setScaleType(ImageView.ScaleType.MATRIX);
        d61Var.setImageDrawable(f29.d(null, this.currentAccount, getUserConfig().e(), j6c.I.o()));
        this.h.addView(d61Var, zdf.e(-1, -1, v18.D1));
        this.h.addView(this.n, zdf.d(-2, -2.0f, 17, 42.0f, 18.0f, 42.0f, 18.0f));
        e61 e61Var = new e61(this, context, on6.M0(2131752693, null), getMessagesController().q4.u2.f(), this.resourceProvider, (byte) 0);
        this.s = e61Var;
        e61Var.r = true;
        e61Var.setShowLimitOnFocus(true);
        e61 e61Var2 = this.s;
        int i = j6c.X5;
        m7c.h(i, getResourceProvider(), e61Var2);
        this.s.setDivider(true);
        e61 e61Var3 = this.s;
        e61Var3.getClass();
        e61Var3.d(new ha2(e61Var3, b));
        e61 e61Var4 = new e61(this, context, on6.M0(2131752697, null), getMessagesController().q4.v2.f(), this.resourceProvider, (byte) 1);
        this.w = e61Var4;
        e61Var4.setShowLimitOnFocus(true);
        m7c.h(i, getResourceProvider(), this.w);
        this.w.setDivider(true);
        e61 e61Var5 = this.w;
        e61Var5.getClass();
        e61Var5.d(new ha2(e61Var5, b));
        this.n.c("", "");
        super.createView(context);
        this.b.setBackground(null);
        this.a.y1();
        this.a.setSectionsDrawBackground(true);
        this.a.k3.r = false;
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 13));
        this.f = this.simpleActionBar.B(1, on6.M0(2131745550, null), null, null);
        n0(false);
        this.a.addOnLayoutChangeListener(new fy0(this, b));
        this.a.l(new x(this, (byte) 10));
        za zaVar = this.a;
        zaVar.m3 = true;
        zaVar.setClipChildren(false);
        View view = this.fragmentView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
        }
        s0();
        new k96(this.fragmentView, false, new di2(this, (byte) 9));
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.G0) {
            s0();
        }
    }

    @Override // msc
    public final void g0(ArrayList arrayList, ksc kscVar) {
        arrayList.add(zqc.k(this.h));
        arrayList.add(zqc.v(on6.M0(2131752699, null)));
        arrayList.add(zqc.k(this.s));
        arrayList.add(zqc.k(this.w));
        if (this.x) {
            arrayList.add(zqc.f(on6.M0(2131752695, null), on6.M0(2131752694, null), 1));
        } else if (this.H != null) {
            String M0 = on6.M0(2131752695, null);
            String str = this.H;
            zqc zqcVar = new zqc(3);
            zqcVar.d = 1;
            zqcVar.m = M0;
            zqcVar.H = str;
            arrayList.add(zqcVar);
        } else {
            String M02 = on6.M0(2131752695, null);
            TLRPC.Document document = this.y;
            zqc zqcVar2 = new zqc(3);
            zqcVar2.d = 1;
            zqcVar2.m = M02;
            zqcVar2.H = document;
            arrayList.add(zqcVar2);
        }
        arrayList.add(zqc.E(on6.M0(2131752698, null)));
        boolean p0 = p0();
        this.O = !p0;
        if (!p0) {
            arrayList.add(zqc.E(null));
            zqc e = zqc.e(2, on6.M0(2131752696, null));
            e.s = true;
            arrayList.add(e);
        }
        zqc zqcVar3 = new zqc(8);
        zqcVar3.m = null;
        arrayList.add(zqcVar3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // msc
    public final void i0(zqc zqcVar, View view) {
        int i = zqcVar.d;
        byte b = 1;
        if (i == 1) {
            v24 v24Var = new v24(getResourceProvider(), getParentActivity(), true, true);
            v24Var.x1 = new g21(this, view, b);
            v24Var.y1 = new z51(this, 0 == true ? 1 : 0);
            for (View view2 : v24Var.o1.getViewPages()) {
                if (view2 instanceof k24) {
                    j24 j24Var = ((k24) view2).c;
                    if (j24Var.L == null) {
                        j24Var.D(null);
                    }
                }
            }
            showDialog(v24Var);
            return;
        }
        if (i == 2) {
            this.s.setText("");
            this.w.setText("");
            cm.w1(this.s.d);
            cm.w1(this.w.d);
            this.x = true;
            this.n.c("", "");
            b61 b61Var = this.n;
            l47 d0 = l47.d0(this.currentAccount);
            TLRPC.Document document = d0.C0;
            d0.p1();
            this.y = document;
            b61Var.setSticker(document);
            z51 z51Var = this.e;
            cm.r(z51Var);
            cm.g3(z51Var, 5000L);
            n0(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void n0(boolean z) {
        if (this.f != null) {
            this.f.a(o0(), z);
            za zaVar = this.a;
            if (zaVar == null || zaVar.k3 == null || this.O == (!p0())) {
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
                    if (this.c == 0 && top > cm.M(88.0f)) {
                        this.d = cm.M(88.0f);
                    }
                    this.a.j3.g1(i2, view.getTop() - this.a.getPaddingTop());
                }
            }
            this.a.k3.O(true);
            int i4 = this.c;
            if (i4 >= 0) {
                za zaVar3 = this.a;
                zaVar3.j3.g1(i4, this.d - zaVar3.getPaddingTop());
            }
        }
    }

    public final boolean o0() {
        TLRPC.Document document;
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
        if (((z || (document = this.y) == null) ? 0L : document.id) == this.M) {
            return (z || this.I == null) ? false : true;
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!o0()) {
            return super.onBackPressed(z);
        }
        final byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = on6.M0(2131743357, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131752692, null);
            alertDialog$Builder.j(on6.M0(2131754201, null), new wd(this) { // from class: a61
                public final /* synthetic */ g61 b;

                {
                    this.b = this;
                }

                @Override // wd
                public final void p(ee eeVar2, int i) {
                    byte b2 = b;
                    g61 g61Var = this.b;
                    switch (b2) {
                        case 0:
                            g61Var.r0();
                            break;
                        default:
                            g61Var.finishFragment();
                            break;
                    }
                }
            });
            final byte b2 = 1;
            alertDialog$Builder.g(on6.M0(2131747186, null), new wd(this) { // from class: a61
                public final /* synthetic */ g61 b;

                {
                    this.b = this;
                }

                @Override // wd
                public final void p(ee eeVar2, int i) {
                    byte b22 = b2;
                    g61 g61Var = this.b;
                    switch (b22) {
                        case 0:
                            g61Var.r0();
                            break;
                        default:
                            g61Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(eeVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, v18.G0);
        l47.d0(this.currentAccount).D(0);
        l47.d0(this.currentAccount).Y0(false, true, false, 0);
        l47.d0(this.currentAccount).Y0(false, true, false, 2);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.G0);
        super.onFragmentDestroy();
    }

    public final boolean p0() {
        e61 e61Var = this.s;
        if (e61Var == null || this.w == null) {
            return true;
        }
        return TextUtils.isEmpty(e61Var.getText()) && TextUtils.isEmpty(this.w.getText()) && this.x;
    }

    public final void q0() {
        g61 g61Var;
        n03.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        if (getParentActivity() == null || getParentActivity() == null || this.P != null) {
            g61Var = this;
        } else {
            g61Var = this;
            f61 f61Var = new f61(g61Var, getParentActivity(), this, this.resourceProvider, (byte) 0);
            g61Var.P = f61Var;
            f61Var.g3 = new sud((Object) g61Var, (byte) 13);
        }
        g61Var.P.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        g61Var.P.X0(1, false);
        f61 f61Var2 = g61Var.P;
        f61Var2.b3 = true;
        f61Var2.a0(new c(g61Var, (byte) 20));
        g61Var.P.u0();
        f61 f61Var3 = g61Var.P;
        f61Var3.C0 = null;
        if (g61Var.visibleDialog != null) {
            f61Var3.show();
        } else {
            g61Var.showDialog(f61Var3);
        }
    }

    public final void r0() {
        TLRPC.Document document;
        c3b c3bVar = this.f;
        if (c3bVar.y.f) {
            return;
        }
        c3bVar.b(true);
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        TL_account.updateBusinessIntro updatebusinessintro = new TL_account.updateBusinessIntro();
        TLRPC.TL_inputDocument tL_inputDocument = null;
        if (!p0()) {
            updatebusinessintro.flags |= 1;
            TL_account.TL_inputBusinessIntro tL_inputBusinessIntro = new TL_account.TL_inputBusinessIntro();
            updatebusinessintro.intro = tL_inputBusinessIntro;
            tL_inputBusinessIntro.title = this.s.getText().toString();
            updatebusinessintro.intro.description = this.w.getText().toString();
            if (!this.x && (this.y != null || this.I != null)) {
                TL_account.TL_inputBusinessIntro tL_inputBusinessIntro2 = updatebusinessintro.intro;
                tL_inputBusinessIntro2.flags |= 1;
                TLRPC.InputDocument inputDocument = this.I;
                if (inputDocument != null) {
                    tL_inputBusinessIntro2.sticker = inputDocument;
                } else {
                    ep7 messagesController = getMessagesController();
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
        getConnectionsManager().sendRequest(updatebusinessintro, new uf(this, (byte) 9));
        getMessagesStorage().p2(Y1, false);
    }

    public final void s0() {
        TLRPC.Document document;
        ksc kscVar;
        if (this.N) {
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
        if (Y1 == null) {
            getMessagesController().o3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessIntro tL_businessIntro = Y1.business_intro;
        e61 e61Var = this.s;
        if (tL_businessIntro != null) {
            String str = tL_businessIntro.title;
            this.K = str;
            e61Var.setText(str);
            e61 e61Var2 = this.w;
            String str2 = Y1.business_intro.description;
            this.L = str2;
            e61Var2.setText(str2);
            document = Y1.business_intro.sticker;
            this.y = document;
        } else {
            this.K = "";
            e61Var.setText("");
            e61 e61Var3 = this.w;
            this.L = "";
            e61Var3.setText("");
            document = null;
            this.I = null;
            this.y = null;
        }
        this.M = document == null ? 0L : document.id;
        this.x = document == null;
        b61 b61Var = this.n;
        if (b61Var != null) {
            b61Var.c(this.s.getText().toString(), this.w.getText().toString());
            b61 b61Var2 = this.n;
            TLRPC.Document document2 = this.y;
            if (document2 == null || this.x) {
                l47 d0 = l47.d0(this.currentAccount);
                TLRPC.Document document3 = d0.C0;
                d0.p1();
                document2 = document3;
            }
            b61Var2.setSticker(document2);
        }
        if (this.x) {
            z51 z51Var = this.e;
            cm.r(z51Var);
            cm.g3(z51Var, 5000L);
        }
        za zaVar = this.a;
        if (zaVar != null && (kscVar = zaVar.k3) != null) {
            kscVar.O(true);
        }
        this.N = true;
    }

    public final void t0() {
        if (this.h.getParent() instanceof View) {
            int top = ((View) this.h.getParent()).getTop();
            float i = Utilities.i((top + r1) / (this.h.getMeasuredHeight() - cm.M(36.0f)), 1.0f, 0.65f);
            this.n.setScaleX(i);
            this.n.setScaleY(i);
            this.n.setAlpha(Utilities.i(i * 2.0f, 1.0f, 0.0f));
            this.h.invalidate();
        }
    }

    public final void u0() {
        b61 b61Var = this.n;
        if (b61Var != null && b61Var.isAttachedToWindow() && this.x) {
            b61 b61Var2 = this.n;
            l47 d0 = l47.d0(this.currentAccount);
            TLRPC.Document document = d0.C0;
            d0.p1();
            z51 z51Var = new z51(this, (byte) 2);
            if (document == null) {
                b61Var2.getClass();
                return;
            }
            AnimatorSet animatorSet = b61Var2.J;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            b61Var2.n.getImageReceiver().k1 = new ad2(b61Var2, z51Var);
            oyb f = av3.f(document, j6c.Wc, 1.0f, null);
            if (f != null) {
                b61Var2.n.q(qy5.b(document), cd2.a(document), f, document);
            } else {
                b61Var2.n.j(qy5.b(document), cd2.a(document), qy5.c(kj4.x(document.thumbs, 90, false, null, false), document), null, 0, document);
            }
            b61Var2.n.setOnClickListener(new wd1((Object) b61Var2, (Object) document, (byte) 18));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
