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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a71 extends yde implements a38 {
    public String H;
    public TLRPC.InputDocument I;
    public boolean J;
    public String K;
    public String L;
    public long M;
    public boolean N;
    public boolean O;
    public z61 P;
    public q4b f;
    public w61 h;
    public v61 n;
    public gca r;
    public y61 s;
    public y61 w;
    public TLRPC.Document y;
    public final t61 e = new t61(this, 1);
    public boolean x = true;

    public a71() {
        q57 mediaDataController = getMediaDataController();
        TLRPC.Document document = mediaDataController.C0;
        mediaDataController.q1();
        this.y = document;
        this.O = q0();
    }

    @Override // yde, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        an.a3(getParentActivity(), this.classGuid);
        getUserConfig().f();
        this.n = new v61(context, this.currentAccount, this.y, getResourceProvider());
        w61 w61Var = new w61(this, context);
        this.h = w61Var;
        w61Var.setWillNotDraw(false);
        this.r = ord.f0(an.M(16.0f), this.n, this.h, getResourceProvider());
        x61 x61Var = new x61(context, (byte) 0);
        x61Var.setScaleType(ImageView.ScaleType.MATRIX);
        x61Var.setImageDrawable(n39.d(null, this.currentAccount, getUserConfig().e(), ord.I.o()));
        this.h.addView(x61Var, tzg.e(-1, -1, e38.D1));
        this.h.addView(this.n, tzg.d(-2, -2.0f, 17, 42.0f, 18.0f, 42.0f, 18.0f));
        y61 y61Var = new y61(this, context, qo6.M0(2131752661, null), getMessagesController().r4.B2.f(), this.resourceProvider, (byte) 0);
        this.s = y61Var;
        y61Var.r = true;
        y61Var.setShowLimitOnFocus(true);
        y61 y61Var2 = this.s;
        int i = ord.X5;
        qsd.h(i, getResourceProvider(), y61Var2);
        this.s.setDivider(true);
        y61 y61Var3 = this.s;
        y61Var3.getClass();
        y61Var3.d(new xa2(y61Var3, b));
        y61 y61Var4 = new y61(this, context, qo6.M0(2131752665, null), getMessagesController().r4.C2.f(), this.resourceProvider, (byte) 1);
        this.w = y61Var4;
        y61Var4.setShowLimitOnFocus(true);
        qsd.h(i, getResourceProvider(), this.w);
        this.w.setDivider(true);
        y61 y61Var5 = this.w;
        y61Var5.getClass();
        y61Var5.d(new xa2(y61Var5, b));
        this.n.c("", "");
        super.createView(context);
        this.b.setBackground(null);
        this.a.z1();
        this.a.setSectionsDrawBackground(true);
        this.a.j3.r = false;
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 13));
        this.f = this.simpleActionBar.D(1, qo6.M0(2131745508, null), null, null);
        o0(false);
        this.a.addOnLayoutChangeListener(new zy0(this, b));
        this.a.l(new x(this, (byte) 11));
        za zaVar = this.a;
        zaVar.l3 = true;
        zaVar.setClipChildren(false);
        View view = this.fragmentView;
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).setClipChildren(false);
        }
        t0();
        new ka6(this.fragmentView, false, new yi2(this, (byte) 9));
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.G0) {
            t0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override // yde
    public final void h0(ArrayList arrayList, wde wdeVar) {
        arrayList.add(lce.k(this.h));
        arrayList.add(lce.v(qo6.M0(2131752667, null)));
        arrayList.add(lce.k(this.s));
        arrayList.add(lce.k(this.w));
        if (this.x) {
            arrayList.add(lce.f(qo6.M0(2131752663, null), qo6.M0(2131752662, null), 1));
        } else if (this.H != null) {
            String M0 = qo6.M0(2131752663, null);
            String str = this.H;
            lce lceVar = new lce(3);
            lceVar.d = 1;
            lceVar.m = M0;
            lceVar.H = str;
            arrayList.add(lceVar);
        } else {
            String M02 = qo6.M0(2131752663, null);
            TLRPC.Document document = this.y;
            lce lceVar2 = new lce(3);
            lceVar2.d = 1;
            lceVar2.m = M02;
            lceVar2.H = document;
            arrayList.add(lceVar2);
        }
        arrayList.add(lce.E(qo6.M0(2131752666, null)));
        boolean q0 = q0();
        this.O = !q0;
        if (!q0) {
            arrayList.add(lce.E(null));
            lce e = lce.e(2, qo6.M0(2131752664, null));
            e.s = true;
            arrayList.add(e);
        }
        lce lceVar3 = new lce(8);
        lceVar3.m = null;
        arrayList.add(lceVar3);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yde
    public final void j0(lce lceVar, View view) {
        int i = lceVar.d;
        byte b = 1;
        if (i == 1) {
            y34 y34Var = new y34(getResourceProvider(), getParentActivity(), true, true);
            y34Var.x1 = new a31(this, view, b);
            y34Var.y1 = new t61(this, 0 == true ? 1 : 0);
            for (View view2 : y34Var.o1.getViewPages()) {
                if (view2 instanceof n34) {
                    m34 m34Var = ((n34) view2).c;
                    if (m34Var.L == null) {
                        m34Var.D(null);
                    }
                }
            }
            showDialog(y34Var);
            return;
        }
        if (i == 2) {
            this.s.setText("");
            this.w.setText("");
            an.x1(this.s.d);
            an.x1(this.w.d);
            this.x = true;
            this.n.c("", "");
            v61 v61Var = this.n;
            q57 e0 = q57.e0(this.currentAccount);
            TLRPC.Document document = e0.C0;
            e0.q1();
            this.y = document;
            v61Var.setSticker(document);
            t61 t61Var = this.e;
            an.r(t61Var);
            an.i3(t61Var, 5000L);
            o0(true);
        }
    }

    public final void o0(boolean z) {
        if (this.f != null) {
            this.f.a(p0(), z);
            za zaVar = this.a;
            if (zaVar == null || zaVar.j3 == null || this.O == (!q0())) {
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
                    if (this.c == 0 && top > an.M(88.0f)) {
                        this.d = an.M(88.0f);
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

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!p0()) {
            return super.onBackPressed(z);
        }
        final byte b = 0;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = qo6.M0(2131743284, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131752660, null);
            alertDialog$Builder.j(qo6.M0(2131754169, null), new ve(this) { // from class: u61
                public final /* synthetic */ a71 b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i) {
                    byte b2 = b;
                    a71 a71Var = this.b;
                    switch (b2) {
                        case 0:
                            a71Var.s0();
                            break;
                        default:
                            a71Var.finishFragment();
                            break;
                    }
                }
            });
            final byte b2 = 1;
            alertDialog$Builder.g(qo6.M0(2131747145, null), new ve(this) { // from class: u61
                public final /* synthetic */ a71 b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i) {
                    byte b22 = b2;
                    a71 a71Var = this.b;
                    switch (b22) {
                        case 0:
                            a71Var.s0();
                            break;
                        default:
                            a71Var.finishFragment();
                            break;
                    }
                }
            });
            showDialog(dfVar);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, e38.G0);
        q57.e0(this.currentAccount).E(0);
        q57.e0(this.currentAccount).Z0(false, true, false, 0);
        q57.e0(this.currentAccount).Z0(false, true, false, 2);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.G0);
        super.onFragmentDestroy();
    }

    public final boolean p0() {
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

    public final boolean q0() {
        y61 y61Var = this.s;
        if (y61Var == null || this.w == null) {
            return true;
        }
        return TextUtils.isEmpty(y61Var.getText()) && TextUtils.isEmpty(this.w.getText()) && this.x;
    }

    public final void r0() {
        a71 a71Var;
        h13.e().T = null;
        if (getParentActivity() == null) {
            return;
        }
        if (getParentActivity() == null || getParentActivity() == null || this.P != null) {
            a71Var = this;
        } else {
            a71Var = this;
            z61 z61Var = new z61(a71Var, getParentActivity(), this, this.resourceProvider, (byte) 0);
            a71Var.P = z61Var;
            z61Var.g3 = new mgf((Object) a71Var, (byte) 13);
        }
        a71Var.P.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        a71Var.P.X0(1, false);
        z61 z61Var2 = a71Var.P;
        z61Var2.b3 = true;
        z61Var2.a0(new d(a71Var, (byte) 20));
        a71Var.P.v0();
        z61 z61Var3 = a71Var.P;
        z61Var3.C0 = null;
        if (a71Var.visibleDialog != null) {
            z61Var3.show();
        } else {
            a71Var.showDialog(z61Var3);
        }
    }

    public final void s0() {
        TLRPC.Document document;
        q4b q4bVar = this.f;
        if (q4bVar.y.f) {
            return;
        }
        q4bVar.b(true);
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        wuc wucVar = new wuc();
        TLRPC.TL_inputDocument tL_inputDocument = null;
        if (!q0()) {
            TL_account.TL_inputBusinessIntro tL_inputBusinessIntro = new TL_account.TL_inputBusinessIntro();
            wucVar.intro = tL_inputBusinessIntro;
            tL_inputBusinessIntro.title = this.s.getText().toString();
            wucVar.intro.description = this.w.getText().toString();
            if (!this.x && (this.y != null || this.I != null)) {
                TL_account.TL_inputBusinessIntro tL_inputBusinessIntro2 = wucVar.intro;
                tL_inputBusinessIntro2.flags |= 1;
                TLRPC.InputDocument inputDocument = this.I;
                if (inputDocument != null) {
                    tL_inputBusinessIntro2.sticker = inputDocument;
                } else {
                    kq7 messagesController = getMessagesController();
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
            if (c2 != null) {
                c2.flags2 |= 16;
                TL_account.TL_businessIntro tL_businessIntro = new TL_account.TL_businessIntro();
                c2.business_intro = tL_businessIntro;
                TL_account.TL_inputBusinessIntro tL_inputBusinessIntro3 = wucVar.intro;
                tL_businessIntro.title = tL_inputBusinessIntro3.title;
                tL_businessIntro.description = tL_inputBusinessIntro3.description;
                if (!this.x && (document = this.y) != null) {
                    tL_businessIntro.flags |= 1;
                    tL_businessIntro.sticker = document;
                }
            }
        } else if (c2 != null) {
            c2.flags2 &= -17;
            c2.business_intro = null;
        }
        getConnectionsManager().sendRequest(wucVar, new sg(this, (byte) 9));
        getMessagesStorage().q2(c2, false);
    }

    public final void t0() {
        TLRPC.Document document;
        wde wdeVar;
        if (this.N) {
            return;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
        if (c2 == null) {
            getMessagesController().t3(getClassGuid(), getUserConfig().f(), true);
            return;
        }
        TL_account.TL_businessIntro tL_businessIntro = c2.business_intro;
        y61 y61Var = this.s;
        if (tL_businessIntro != null) {
            String str = tL_businessIntro.title;
            this.K = str;
            y61Var.setText(str);
            y61 y61Var2 = this.w;
            String str2 = c2.business_intro.description;
            this.L = str2;
            y61Var2.setText(str2);
            document = c2.business_intro.sticker;
            this.y = document;
        } else {
            this.K = "";
            y61Var.setText("");
            y61 y61Var3 = this.w;
            this.L = "";
            y61Var3.setText("");
            document = null;
            this.I = null;
            this.y = null;
        }
        this.M = document == null ? 0L : document.id;
        this.x = document == null;
        v61 v61Var = this.n;
        if (v61Var != null) {
            v61Var.c(this.s.getText().toString(), this.w.getText().toString());
            v61 v61Var2 = this.n;
            TLRPC.Document document2 = this.y;
            if (document2 == null || this.x) {
                q57 e0 = q57.e0(this.currentAccount);
                TLRPC.Document document3 = e0.C0;
                e0.q1();
                document2 = document3;
            }
            v61Var2.setSticker(document2);
        }
        if (this.x) {
            t61 t61Var = this.e;
            an.r(t61Var);
            an.i3(t61Var, 5000L);
        }
        za zaVar = this.a;
        if (zaVar != null && (wdeVar = zaVar.j3) != null) {
            wdeVar.O(true);
        }
        this.N = true;
    }

    public final void u0() {
        if (this.h.getParent() instanceof View) {
            int top = ((View) this.h.getParent()).getTop();
            float i = Utilities.i((top + r1) / (this.h.getMeasuredHeight() - an.M(36.0f)), 1.0f, 0.65f);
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
        v61 v61Var = this.n;
        if (v61Var != null && v61Var.isAttachedToWindow() && this.x) {
            v61 v61Var2 = this.n;
            q57 e0 = q57.e0(this.currentAccount);
            TLRPC.Document document = e0.C0;
            e0.q1();
            t61 t61Var = new t61(this, (byte) 2);
            if (document == null) {
                v61Var2.getClass();
                return;
            }
            AnimatorSet animatorSet = v61Var2.J;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            v61Var2.n.getImageReceiver().k1 = new td2(v61Var2, t61Var);
            j0c f = bw3.f(document, ord.Wc, 1.0f, null);
            if (f != null) {
                v61Var2.n.q(oz5.b(document), vd2.a(document), f, document);
            } else {
                v61Var2.n.j(oz5.b(document), vd2.a(document), oz5.c(hk4.y(document.thumbs, 90, false, null, false), document), null, 0, document);
            }
            v61Var2.n.setOnClickListener(new pe1((Object) v61Var2, (Object) document, (byte) 18));
        }
    }
}
