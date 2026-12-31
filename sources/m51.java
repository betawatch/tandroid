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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m51 extends mgf implements ss7 {
    public String H;
    public c1c I;
    public boolean J;
    public String K;
    public String L;
    public long M;
    public boolean N;
    public boolean O;
    public l51 P;
    public soa f;
    public i51 h;
    public h51 n;
    public ly9 r;
    public k51 s;
    public k51 w;
    public TLRPC.Document y;
    public final f51 e = new f51(this, 1);
    public boolean x = true;

    public m51() {
        cw6 mediaDataController = getMediaDataController();
        TLRPC.Document document = mediaDataController.C0;
        mediaDataController.q1();
        this.y = document;
        this.O = p0();
    }

    @Override // mgf, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        pm.a3(getParentActivity(), this.classGuid);
        getUserConfig().f();
        this.n = new h51(context, this.currentAccount, this.y, getResourceProvider());
        i51 i51Var = new i51(this, context);
        this.h = i51Var;
        i51Var.setWillNotDraw(false);
        this.r = ave.f0(pm.M(16.0f), this.n, this.h, getResourceProvider());
        j51 j51Var = new j51(context, (byte) 0);
        j51Var.setScaleType(ImageView.ScaleType.MATRIX);
        j51Var.setImageDrawable(ur8.d(null, this.currentAccount, getUserConfig().e(), ave.I.o()));
        this.h.addView(j51Var, g2i.e(-1, -1, ws7.D1));
        this.h.addView(this.n, g2i.d(-2, -2.0f, 17, 42.0f, 18.0f, 42.0f, 18.0f));
        k51 k51Var = new k51(this, context, rf6.M0(2131752661, null), getMessagesController().r4.C2.f(), this.resourceProvider, (byte) 0);
        this.s = k51Var;
        k51Var.r = true;
        k51Var.setShowLimitOnFocus(true);
        k51 k51Var2 = this.s;
        int i = ave.X5;
        bwe.h(i, getResourceProvider(), k51Var2);
        this.s.setDivider(true);
        k51 k51Var3 = this.s;
        k51Var3.getClass();
        k51Var3.d(new r72(k51Var3, b));
        k51 k51Var4 = new k51(this, context, rf6.M0(2131752665, null), getMessagesController().r4.D2.f(), this.resourceProvider, (byte) 1);
        this.w = k51Var4;
        k51Var4.setShowLimitOnFocus(true);
        bwe.h(i, getResourceProvider(), this.w);
        this.w.setDivider(true);
        k51 k51Var5 = this.w;
        k51Var5.getClass();
        k51Var5.d(new r72(k51Var5, b));
        this.n.c("", "");
        super.createView(context);
        this.b.setBackground(null);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        this.a.j3.r = false;
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 13));
        this.f = this.simpleActionBar.D(1, rf6.M0(2131745475, null), null, null);
        n0(false);
        this.a.addOnLayoutChangeListener(new ox0(this, b));
        this.a.l(new x(this, (byte) 11));
        za zaVar = this.a;
        zaVar.l3 = true;
        zaVar.setClipChildren(false);
        View view = this.fragmentView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
        }
        s0();
        new d16(this.fragmentView, false, new af2(this, (byte) 9));
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.G0) {
            s0();
        }
    }

    @Override // mgf
    public final void e0(ArrayList arrayList, kgf kgfVar) {
        arrayList.add(aff.k(this.h));
        arrayList.add(aff.v(rf6.M0(2131752667, null)));
        arrayList.add(aff.k(this.s));
        arrayList.add(aff.k(this.w));
        if (this.x) {
            arrayList.add(aff.f(rf6.M0(2131752663, null), rf6.M0(2131752662, null), 1));
        } else if (this.H != null) {
            String M0 = rf6.M0(2131752663, null);
            String str = this.H;
            aff affVar = new aff(3);
            affVar.d = 1;
            affVar.m = M0;
            affVar.H = str;
            arrayList.add(affVar);
        } else {
            String M02 = rf6.M0(2131752663, null);
            TLRPC.Document document = this.y;
            aff affVar2 = new aff(3);
            affVar2.d = 1;
            affVar2.m = M02;
            affVar2.H = document;
            arrayList.add(affVar2);
        }
        arrayList.add(aff.E(rf6.M0(2131752666, null)));
        boolean p0 = p0();
        this.O = !p0;
        if (!p0) {
            arrayList.add(aff.E(null));
            aff e = aff.e(2, rf6.M0(2131752664, null));
            e.s = true;
            arrayList.add(e);
        }
        aff affVar3 = new aff(8);
        affVar3.m = null;
        arrayList.add(affVar3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final rb9 getListViewForSimpleGlass() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mgf
    public final void i0(aff affVar, View view) {
        int i = affVar.d;
        byte b = 1;
        if (i == 1) {
            fz3 fz3Var = new fz3(getResourceProvider(), getParentActivity(), true, true);
            fz3Var.x1 = new o11(this, view, b);
            fz3Var.y1 = new f51(this, 0 == true ? 1 : 0);
            for (View view2 : fz3Var.o1.getViewPages()) {
                if (view2 instanceof uy3) {
                    ty3 ty3Var = ((uy3) view2).c;
                    if (ty3Var.L == null) {
                        ty3Var.D(null);
                    }
                }
            }
            showDialog(fz3Var);
            return;
        }
        if (i == 2) {
            this.s.setText("");
            this.w.setText("");
            pm.x1(this.s.d);
            pm.x1(this.w.d);
            this.x = true;
            this.n.c("", "");
            h51 h51Var = this.n;
            cw6 e0 = cw6.e0(this.currentAccount);
            TLRPC.Document document = e0.C0;
            e0.q1();
            this.y = document;
            h51Var.setSticker(document);
            f51 f51Var = this.e;
            pm.r(f51Var);
            pm.i3(f51Var, 5000L);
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
            String M0 = rf6.M0(2131743248, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131752660, null);
            alertDialog$Builder.j(rf6.M0(2131754169, null), new te(this) { // from class: g51
                public final /* synthetic */ m51 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void q(bf bfVar2, int i) {
                    byte b2 = b;
                    m51 m51Var = this.b;
                    switch (b2) {
                        case 0:
                            m51Var.r0();
                            break;
                        default:
                            m51Var.finishFragment();
                            break;
                    }
                }
            });
            final byte b2 = 1;
            alertDialog$Builder.g(rf6.M0(2131747112, null), new te(this) { // from class: g51
                public final /* synthetic */ m51 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void q(bf bfVar2, int i) {
                    byte b22 = b2;
                    m51 m51Var = this.b;
                    switch (b22) {
                        case 0:
                            m51Var.r0();
                            break;
                        default:
                            m51Var.finishFragment();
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
        getNotificationCenter().b(this, ws7.G0);
        cw6.e0(this.currentAccount).E(0);
        cw6.e0(this.currentAccount).Z0(false, true, false, 0);
        cw6.e0(this.currentAccount).Z0(false, true, false, 2);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ws7.G0);
        super.onFragmentDestroy();
    }

    public final boolean p0() {
        k51 k51Var = this.s;
        if (k51Var == null || this.w == null) {
            return true;
        }
        return TextUtils.isEmpty(k51Var.getText()) && TextUtils.isEmpty(this.w.getText()) && this.x;
    }

    public final void q0() {
        m51 m51Var;
        zw2.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        if (getParentActivity() == null || getParentActivity() == null || this.P != null) {
            m51Var = this;
        } else {
            m51Var = this;
            l51 l51Var = new l51(m51Var, getParentActivity(), this, this.resourceProvider, (byte) 0);
            m51Var.P = l51Var;
            l51Var.g3 = new jt2((Object) m51Var, (byte) 14);
        }
        m51Var.P.s1.getClass();
        ChatAttachAlertPhotoLayout.C0();
        m51Var.P.X0(1, false);
        l51 l51Var2 = m51Var.P;
        l51Var2.b3 = true;
        l51Var2.a0(new d(m51Var, (byte) 20));
        m51Var.P.u0();
        l51 l51Var3 = m51Var.P;
        l51Var3.C0 = null;
        if (m51Var.visibleDialog != null) {
            l51Var3.show();
        } else {
            m51Var.showDialog(l51Var3);
        }
    }

    public final void r0() {
        TLRPC.Document document;
        soa soaVar = this.f;
        if (soaVar.y.f) {
            return;
        }
        soaVar.b(true);
        t8d c2 = getMessagesController().c2(getUserConfig().e());
        yyd yydVar = new yyd();
        byte b = 0;
        d1c d1cVar = null;
        if (!p0()) {
            a0c a0cVar = new a0c();
            yydVar.intro = a0cVar;
            a0cVar.title = this.s.getText().toString();
            yydVar.intro.description = this.w.getText().toString();
            if (!this.x && (this.y != null || this.I != null)) {
                a0c a0cVar2 = yydVar.intro;
                a0cVar2.flags |= 1;
                c1c c1cVar = this.I;
                if (c1cVar != null) {
                    a0cVar2.sticker = c1cVar;
                } else {
                    gg7 messagesController = getMessagesController();
                    TLRPC.Document document2 = this.y;
                    messagesController.getClass();
                    if (document2 != null) {
                        d1cVar = new d1c(b);
                        d1cVar.id = document2.id;
                        d1cVar.access_hash = document2.access_hash;
                        byte[] bArr = document2.file_reference;
                        d1cVar.file_reference = bArr;
                        if (bArr == null) {
                            d1cVar.file_reference = new byte[0];
                        }
                    }
                    a0cVar2.sticker = d1cVar;
                }
            }
            if (c2 != null) {
                c2.flags2 |= 16;
                nnb nnbVar = new nnb();
                c2.business_intro = nnbVar;
                a0c a0cVar3 = yydVar.intro;
                nnbVar.title = a0cVar3.title;
                nnbVar.description = a0cVar3.description;
                if (!this.x && (document = this.y) != null) {
                    nnbVar.flags |= 1;
                    nnbVar.sticker = document;
                }
            }
        } else if (c2 != null) {
            c2.flags2 &= -17;
            c2.business_intro = null;
        }
        getConnectionsManager().sendRequest(yydVar, new hg(this, (byte) 9));
        getMessagesStorage().r2(c2, false);
    }

    public final void s0() {
        TLRPC.Document document;
        kgf kgfVar;
        if (this.N) {
            return;
        }
        t8d c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().r3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        nnb nnbVar = c2.business_intro;
        k51 k51Var = this.s;
        if (nnbVar != null) {
            String str = nnbVar.title;
            this.K = str;
            k51Var.setText(str);
            k51 k51Var2 = this.w;
            String str2 = c2.business_intro.description;
            this.L = str2;
            k51Var2.setText(str2);
            document = c2.business_intro.sticker;
            this.y = document;
        } else {
            this.K = "";
            k51Var.setText("");
            k51 k51Var3 = this.w;
            this.L = "";
            k51Var3.setText("");
            document = null;
            this.I = null;
            this.y = null;
        }
        this.M = document == null ? 0L : document.id;
        this.x = document == null;
        h51 h51Var = this.n;
        if (h51Var != null) {
            h51Var.c(this.s.getText().toString(), this.w.getText().toString());
            h51 h51Var2 = this.n;
            TLRPC.Document document2 = this.y;
            if (document2 == null || this.x) {
                cw6 e0 = cw6.e0(this.currentAccount);
                TLRPC.Document document3 = e0.C0;
                e0.q1();
                document2 = document3;
            }
            h51Var2.setSticker(document2);
        }
        if (this.x) {
            f51 f51Var = this.e;
            pm.r(f51Var);
            pm.i3(f51Var, 5000L);
        }
        za zaVar = this.a;
        if (zaVar != null && (kgfVar = zaVar.j3) != null) {
            kgfVar.O(true);
        }
        this.N = true;
    }

    public final void t0() {
        if (this.h.getParent() instanceof View) {
            int top = ((View) this.h.getParent()).getTop();
            float i = Utilities.i((top + r1) / (this.h.getMeasuredHeight() - pm.M(36.0f)), 1.0f, 0.65f);
            this.n.setScaleX(i);
            this.n.setScaleY(i);
            this.n.setAlpha(Utilities.i(i * 2.0f, 1.0f, 0.0f));
            this.h.invalidate();
        }
    }

    public final void u0() {
        h51 h51Var = this.n;
        if (h51Var != null && h51Var.isAttachedToWindow() && this.x) {
            h51 h51Var2 = this.n;
            cw6 e0 = cw6.e0(this.currentAccount);
            TLRPC.Document document = e0.C0;
            e0.q1();
            f51 f51Var = new f51(this, (byte) 2);
            if (document == null) {
                h51Var2.getClass();
                return;
            }
            AnimatorSet animatorSet = h51Var2.J;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            h51Var2.n.getImageReceiver().k1 = new ja2(h51Var2, f51Var);
            ijb f = lr3.f(document, ave.Wc, 1.0f, null);
            if (f != null) {
                h51Var2.n.q(tq5.c(document), la2.a(document), f, document);
            } else {
                h51Var2.n.j(tq5.c(document), la2.a(document), tq5.d(le4.y(document.thumbs, 90, false, null, false), document), null, 0, document);
            }
            h51Var2.n.setOnClickListener(new sc1((Object) h51Var2, (Object) document, (byte) 17));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
