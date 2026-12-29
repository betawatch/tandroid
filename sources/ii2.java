// default package

import android.content.Context;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ii2 extends e {
    public static final int Y = -2;
    public static final int Z = -3;
    public static final int a0 = -4;
    public static final int b0 = -5;
    public static final int c0 = -6;
    public static final int d0 = -7;
    public static final int e0 = -8;
    public static final int f0 = -9;
    public static final int g0 = -10;
    public static final int h0 = -11;
    public static final int i0 = -12;
    public static final int j0 = -13;
    public static final int k0 = -14;
    public static final int l0 = -15;
    public static final int m0 = -16;
    public static final int n0 = -17;
    public static final int o0 = -18;
    public static final int p0 = -19;
    public static final int q0 = -20;
    public static final int r0 = -21;
    public String H;
    public int I;
    public final bi2 J;
    public y5d K;
    public xzb L;
    public boolean M;
    public TL_account.TL_businessBotRights N;
    public boolean O;
    public boolean P;
    public k2d Q;
    public final LongSparseArray R;
    public int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public jva a;
    public hi2 b;
    public l8f c;
    public q5a d;
    public FrameLayout e;
    public EditTextBoldCursor f;
    public View h;
    public a6 n;
    public TextView r;
    public ImageView s;
    public l61 w;
    public boolean x;
    public boolean y;

    public ii2() {
        super(null);
        this.I = 0;
        this.J = new bi2(this, (byte) 4);
        this.N = TL_account.TL_businessBotRights.makeDefault();
        this.Q = null;
        this.R = new LongSparseArray();
        this.S = -4;
        this.T = true;
        this.U = false;
        this.V = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(fj6.M0(2131752726, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 0));
        this.a = this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
        i0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        new LinearLayout(getParentActivity()).setOrientation(0);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
        this.f = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 17.0f);
        ane.D(this.f, yle.B6, null);
        EditTextBoldCursor editTextBoldCursor2 = this.f;
        int i = yle.A6;
        ane.X(editTextBoldCursor2, i, null);
        this.f.setBackgroundDrawable(null);
        this.f.setMaxLines(1);
        this.f.setLines(1);
        this.f.setPadding(0, 0, 0, 0);
        this.f.setSingleLine(true);
        byte b = 5;
        byte b2 = 3;
        this.f.setGravity((fj6.a0 ? 5 : 3) | 48);
        this.f.setInputType(180224);
        this.f.setImeOptions(6);
        this.f.setHint(fj6.M0(2131752759, null));
        ane.v(this.f, i, null);
        this.f.setCursorSize(nm.M(19.0f));
        this.f.setCursorWidth(1.5f);
        this.f.setOnEditorActionListener(new s6(this, (byte) 9));
        this.f.addTextChangedListener(new u(this, (byte) 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        frameLayout2.addView(this.f, euh.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.e;
        int i2 = yle.X5;
        ane.h(i2, getResourceProvider(), frameLayout3);
        View view = new View(context);
        this.h = view;
        ane.h(yle.X6, getResourceProvider(), view);
        FrameLayout frameLayout4 = this.e;
        View view2 = this.h;
        float f = 1.0f / nm.p;
        boolean z = fj6.a0;
        frameLayout4.addView(view2, euh.d(-1, f, 87, z ? 0 : 21, 0.0f, z ? 21 : 0, 0.0f));
        a6 a6Var = new a6(context, (byte) 8);
        this.n = a6Var;
        ane.h(i2, getResourceProvider(), a6Var);
        TextView textView = new TextView(context);
        this.r = textView;
        textView.setText(fj6.M0(2131752754, null));
        this.r.setTextSize(1, 14.0f);
        TextView textView2 = this.r;
        int i3 = yle.t6;
        ane.X(textView2, i3, getResourceProvider());
        this.n.addView(this.r, euh.e(-2, -2, 17));
        this.s = new ImageView(context);
        hi2 hi2Var = new hi2(getThemedColor(i3));
        this.s.setScaleType(ImageView.ScaleType.CENTER);
        this.s.setImageDrawable(hi2Var);
        this.b = hi2Var;
        this.n.addView(this.s, euh.e(-2, -2, 17));
        this.s.setAlpha(0.0f);
        this.s.setTranslationY(nm.M(8.0f));
        q5a q5aVar = new q5a(true);
        this.d = q5aVar;
        q5aVar.a = new oag(this);
        l61 l61Var = new l61(this, new bi2(this, b2));
        this.w = l61Var;
        xzb xzbVar = this.L;
        l61Var.i(xzbVar == null ? null : xzbVar.recipients);
        l8f l8fVar = new l8f(this, new ga2(this, b), new ei2(this, (byte) 3), null);
        this.c = l8fVar;
        l8fVar.z1();
        this.c.setSectionsDrawBackground(true);
        l8f l8fVar2 = this.c;
        l8fVar2.j3.r = false;
        frameLayout.addView(l8fVar2, euh.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final void h0(int i, boolean z, final Runnable runnable) {
        final byte b = 1;
        final byte b2 = 0;
        if (!this.O && i == k0 && z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = fj6.M0(2131752730, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = nm.X2(fj6.a0(null, null, 2131752731, faf.p(this.Q)));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            alertDialog$Builder.j(fj6.M0(2131754237, null), new re(this) { // from class: fi2
                public final /* synthetic */ ii2 b;

                {
                    this.b = this;
                }

                @Override // re
                public final void u(ze zeVar2, int i2) {
                    byte b3 = b2;
                    Runnable runnable2 = runnable;
                    ii2 ii2Var = this.b;
                    switch (b3) {
                        case 0:
                            ii2Var.O = true;
                            runnable2.run();
                            break;
                        default:
                            ii2Var.P = true;
                            runnable2.run();
                            break;
                    }
                }
            });
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
            return;
        }
        if (this.P || !z || (i != n0 && i != o0 && i != p0 && i != q0)) {
            runnable.run();
            return;
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M02 = fj6.M0(2131752730, null);
        ze zeVar2 = alertDialog$Builder2.a;
        zeVar2.V = M02;
        zeVar2.X = nm.X2(fj6.a0(null, null, 2131752744, faf.p(this.Q)));
        alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder2.j(fj6.M0(2131754237, null), new re(this) { // from class: fi2
            public final /* synthetic */ ii2 b;

            {
                this.b = this;
            }

            @Override // re
            public final void u(ze zeVar22, int i2) {
                byte b3 = b;
                Runnable runnable2 = runnable;
                ii2 ii2Var = this.b;
                switch (b3) {
                    case 0:
                        ii2Var.O = true;
                        runnable2.run();
                        break;
                    default:
                        ii2Var.P = true;
                        runnable2.run();
                        break;
                }
            }
        });
        alertDialog$Builder2.c(-1);
        alertDialog$Builder2.o();
    }

    public final void i0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(j0(), z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean j0() {
        l61 l61Var;
        if (this.X) {
            k2d k2dVar = this.Q;
            boolean z = k2dVar != null;
            xzb xzbVar = this.L;
            if (z == (xzbVar != null)) {
                if ((k2dVar == null ? 0L : k2dVar.id) != (xzbVar != null ? xzbVar.bot_id : 0L) || (k2dVar != null && (!this.N.equals(xzbVar.rights) || ((l61Var = this.w) != null && l61Var.g())))) {
                }
            }
            return true;
        }
        return false;
    }

    public final /* synthetic */ void k0(TLObject tLObject) {
        mk7.w1(this.currentAccount).d4((y1d) tLObject, false);
    }

    public final void l0(TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, k2d k2dVar) {
        e T;
        if (tL_error != null) {
            this.a.b(false);
            v41.e0(tL_error);
            return;
        }
        if (mob.d(psb.a, tLObject)) {
            this.a.b(false);
            mob.w(null, 2131743294, v41.b0(this), null);
            return;
        }
        if (tLObject instanceof y1d) {
            Utilities.d.b(new ac2(this, tLObject, (byte) 18));
        }
        int i = iArr[0] + 1;
        iArr[0] = i;
        if (i == arrayList.size()) {
            q51.a(this.currentAccount).b();
            mk7 messagesController = getMessagesController();
            messagesController.n1.clear();
            messagesController.u1.clear();
            finishFragment();
            if (!z || k2dVar == null) {
                if (k2dVar == null || (T = LaunchActivity.T()) == null) {
                    return;
                }
                v41.b0(T).Q(R.raw.contact_check, 36, fj6.a0(null, null, 2131752727, faf.r(k2dVar))).j();
                return;
            }
            e T2 = LaunchActivity.T();
            if (T2 != null) {
                v41.b0(T2).Q(R.raw.contact_check, 36, fj6.a0(null, null, 2131752760, faf.r(k2dVar))).j();
            }
        }
    }

    public final void m0(v6f v6fVar, final View view) {
        if (!v6fVar.g || this.w.h(v6fVar)) {
            return;
        }
        int i = v6fVar.d;
        final byte b = 1;
        if (i == -1) {
            l61 l61Var = this.w;
            this.M = true;
            l61Var.h = true;
            this.c.j3.O(true);
            i0(true);
            return;
        }
        final byte b2 = 0;
        if (i == Y) {
            l61 l61Var2 = this.w;
            this.M = false;
            l61Var2.h = false;
            this.c.j3.O(true);
            i0(true);
            return;
        }
        if (i == Z) {
            this.Q = null;
            this.c.j3.O(true);
            i0(true);
            return;
        }
        if (v6fVar.a == 13) {
            k2d k2dVar = (k2d) this.R.get(v6fVar.y);
            if (k2dVar != null) {
                if (k2dVar.bot_business) {
                    this.Q = k2dVar;
                    nm.x1(this.f);
                    this.c.j3.O(true);
                    i0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = fj6.M0(2131752752, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = nm.X2(fj6.M0(2131752753, null));
                alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                showDialog(zeVar);
                return;
            }
            return;
        }
        if (i == a0) {
            boolean z = !this.T;
            this.T = z;
            ((sie) view).setChecked(z);
            this.c.j3.O(true);
            return;
        }
        if (i == b0) {
            int i2 = -this.S;
            this.S = i2;
            nm.F3(i2, view, null);
            return;
        }
        if (i == c0) {
            TL_account.TL_businessBotRights tL_businessBotRights = this.N;
            boolean z2 = !tL_businessBotRights.reply;
            tL_businessBotRights.reply = z2;
            ((oi2) view).c(z2, true);
            this.c.j3.O(true);
            i0(true);
            return;
        }
        if (i == d0) {
            TL_account.TL_businessBotRights tL_businessBotRights2 = this.N;
            boolean z3 = !tL_businessBotRights2.read_messages;
            tL_businessBotRights2.read_messages = z3;
            ((oi2) view).c(z3, true);
            this.c.j3.O(true);
            i0(true);
            return;
        }
        if (i == e0) {
            TL_account.TL_businessBotRights tL_businessBotRights3 = this.N;
            boolean z4 = !tL_businessBotRights3.delete_sent_messages;
            tL_businessBotRights3.delete_sent_messages = z4;
            ((oi2) view).c(z4, true);
            this.c.j3.O(true);
            i0(true);
            return;
        }
        if (i == f0) {
            TL_account.TL_businessBotRights tL_businessBotRights4 = this.N;
            boolean z5 = !tL_businessBotRights4.delete_received_messages;
            tL_businessBotRights4.delete_received_messages = z5;
            ((oi2) view).c(z5, true);
            this.c.j3.O(true);
            i0(true);
            return;
        }
        if (i == g0) {
            boolean z6 = !this.U;
            this.U = z6;
            ((sie) view).setChecked(z6);
            this.c.j3.O(true);
            return;
        }
        if (i == h0) {
            TL_account.TL_businessBotRights tL_businessBotRights5 = this.N;
            boolean z7 = !tL_businessBotRights5.edit_name;
            tL_businessBotRights5.edit_name = z7;
            ((oi2) view).c(z7, true);
            this.c.j3.O(true);
            i0(true);
            return;
        }
        if (i == i0) {
            TL_account.TL_businessBotRights tL_businessBotRights6 = this.N;
            boolean z8 = !tL_businessBotRights6.edit_bio;
            tL_businessBotRights6.edit_bio = z8;
            ((oi2) view).c(z8, true);
            this.c.j3.O(true);
            i0(true);
            return;
        }
        if (i == j0) {
            TL_account.TL_businessBotRights tL_businessBotRights7 = this.N;
            boolean z9 = !tL_businessBotRights7.edit_profile_photo;
            tL_businessBotRights7.edit_profile_photo = z9;
            ((oi2) view).c(z9, true);
            this.c.j3.O(true);
            i0(true);
            return;
        }
        if (i == k0) {
            final byte b3 = 5;
            h0(i, !this.N.edit_username, new Runnable(this) { // from class: ai2
                public final /* synthetic */ ii2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    View view2 = view;
                    ii2 ii2Var = this.b;
                    ii2Var.getClass();
                    switch (b4) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = ii2Var.N;
                            boolean z10 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z10;
                            ((oi2) view2).c(z10, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = ii2Var.N;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((oi2) view2).c(z11, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = ii2Var.N;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((oi2) view2).c(z12, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = ii2Var.N;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((oi2) view2).c(z13, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = ii2Var.N;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((oi2) view2).c(z14, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = ii2Var.N;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((oi2) view2).c(z15, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == l0) {
            boolean z10 = !this.V;
            this.V = z10;
            ((sie) view).setChecked(z10);
            this.c.j3.O(true);
            return;
        }
        if (i == m0) {
            h0(i, !this.N.view_gifts, new Runnable(this) { // from class: ai2
                public final /* synthetic */ ii2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b2;
                    View view2 = view;
                    ii2 ii2Var = this.b;
                    ii2Var.getClass();
                    switch (b4) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = ii2Var.N;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((oi2) view2).c(z102, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = ii2Var.N;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((oi2) view2).c(z11, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = ii2Var.N;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((oi2) view2).c(z12, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = ii2Var.N;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((oi2) view2).c(z13, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = ii2Var.N;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((oi2) view2).c(z14, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = ii2Var.N;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((oi2) view2).c(z15, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == n0) {
            h0(i, !this.N.sell_gifts, new Runnable(this) { // from class: ai2
                public final /* synthetic */ ii2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b;
                    View view2 = view;
                    ii2 ii2Var = this.b;
                    ii2Var.getClass();
                    switch (b4) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = ii2Var.N;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((oi2) view2).c(z102, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = ii2Var.N;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((oi2) view2).c(z11, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = ii2Var.N;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((oi2) view2).c(z12, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = ii2Var.N;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((oi2) view2).c(z13, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = ii2Var.N;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((oi2) view2).c(z14, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = ii2Var.N;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((oi2) view2).c(z15, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == o0) {
            final byte b4 = 2;
            h0(i, !this.N.change_gift_settings, new Runnable(this) { // from class: ai2
                public final /* synthetic */ ii2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b4;
                    View view2 = view;
                    ii2 ii2Var = this.b;
                    ii2Var.getClass();
                    switch (b42) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = ii2Var.N;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((oi2) view2).c(z102, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = ii2Var.N;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((oi2) view2).c(z11, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = ii2Var.N;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((oi2) view2).c(z12, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = ii2Var.N;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((oi2) view2).c(z13, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = ii2Var.N;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((oi2) view2).c(z14, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = ii2Var.N;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((oi2) view2).c(z15, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == p0) {
            final byte b5 = 3;
            h0(i, !this.N.transfer_and_upgrade_gifts, new Runnable(this) { // from class: ai2
                public final /* synthetic */ ii2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b5;
                    View view2 = view;
                    ii2 ii2Var = this.b;
                    ii2Var.getClass();
                    switch (b42) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = ii2Var.N;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((oi2) view2).c(z102, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = ii2Var.N;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((oi2) view2).c(z11, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = ii2Var.N;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((oi2) view2).c(z12, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = ii2Var.N;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((oi2) view2).c(z13, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = ii2Var.N;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((oi2) view2).c(z14, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = ii2Var.N;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((oi2) view2).c(z15, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                    }
                }
            });
        } else if (i == q0) {
            final byte b6 = 4;
            h0(i, !this.N.transfer_stars, new Runnable(this) { // from class: ai2
                public final /* synthetic */ ii2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b6;
                    View view2 = view;
                    ii2 ii2Var = this.b;
                    ii2Var.getClass();
                    switch (b42) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = ii2Var.N;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((oi2) view2).c(z102, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = ii2Var.N;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((oi2) view2).c(z11, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = ii2Var.N;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((oi2) view2).c(z12, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = ii2Var.N;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((oi2) view2).c(z13, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = ii2Var.N;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((oi2) view2).c(z14, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = ii2Var.N;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((oi2) view2).c(z15, true);
                            ii2Var.c.j3.O(true);
                            ii2Var.i0(true);
                            break;
                    }
                }
            });
        } else if (i == r0) {
            h0(i, !this.N.manage_stories, new bi2(this, b2));
        }
    }

    public final void n0() {
        k2d k2dVar;
        xzb xzbVar;
        if (this.a.y.f) {
            return;
        }
        if (!j0()) {
            finishFragment();
            return;
        }
        if (this.w.k(this.c)) {
            k2d k2dVar2 = this.Q;
            boolean z = k2dVar2 != null && ((xzbVar = this.L) == null || xzbVar.bot_id != k2dVar2.id);
            ArrayList arrayList = new ArrayList();
            xzb xzbVar2 = this.L;
            if (xzbVar2 != null && ((k2dVar = this.Q) == null || xzbVar2.bot_id != k2dVar.id)) {
                aqd aqdVar = new aqd();
                aqdVar.deleted = true;
                aqdVar.bot = getMessagesController().s1(this.L.bot_id);
                aqdVar.recipients = new t4c();
                arrayList.add(aqdVar);
            }
            if (this.Q != null) {
                aqd aqdVar2 = new aqd();
                aqdVar2.deleted = false;
                aqdVar2.rights = this.N;
                aqdVar2.bot = getMessagesController().u1(this.Q);
                aqdVar2.recipients = this.w.b();
                arrayList.add(aqdVar2);
                xzb xzbVar3 = this.L;
                if (xzbVar3 != null) {
                    xzbVar3.bot_id = this.Q.id;
                    xzbVar3.recipients = this.w.c();
                    this.L.rights = this.N;
                }
            }
            if (arrayList.isEmpty()) {
                finishFragment();
                return;
            }
            int[] iArr = {0};
            for (int i = 0; i < arrayList.size(); i++) {
                getConnectionsManager().sendRequest((TLMethod) arrayList.get(i), new ci2((Object) this, (Object) iArr, (Object) arrayList, z, (Object) k2dVar2, (byte) 0));
            }
        }
    }

    public final void o0() {
        boolean z = this.x;
        boolean e = this.d.e();
        boolean z2 = true;
        LongSparseArray longSparseArray = this.R;
        if (z != (e || this.y || longSparseArray.size() > 0)) {
            if (!this.d.e() && !this.y && longSparseArray.size() <= 0) {
                z2 = false;
            }
            this.x = z2;
            ViewPropertyAnimator duration = this.r.animate().alpha(z2 ? 0.0f : 1.0f).translationY(z2 ? -nm.M(8.0f) : 0.0f).setDuration(320L);
            i63 i63Var = i63.h;
            duration.setInterpolator(i63Var).start();
            this.s.animate().alpha(z2 ? 1.0f : 0.0f).translationY(z2 ? 0.0f : nm.M(8.0f)).setDuration(320L).setInterpolator(i63Var).start();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (j0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = fj6.M0(2131743250, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131752729, null);
                alertDialog$Builder.j(fj6.M0(2131754169, null), new ei2(this, (byte) 0));
                alertDialog$Builder.g(fj6.M0(2131747112, null), new ei2(this, (byte) 1));
                showDialog(zeVar);
                return false;
            }
        } else {
            if (this.Q != null || j0() || (this.d.d.isEmpty() && this.d.e.isEmpty())) {
                return super.onBackPressed(z);
            }
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = fj6.M0(2131752755, null);
                ze zeVar2 = alertDialog$Builder2.a;
                zeVar2.V = M02;
                zeVar2.X = fj6.M0(2131752756, null);
                alertDialog$Builder2.j(fj6.M0(2131752757, null), new ei2(this, (byte) 2));
                alertDialog$Builder2.g(fj6.M0(2131752532, null), null);
                showDialog(zeVar2);
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        if (!this.W && !this.X) {
            this.W = true;
            q51.a(this.currentAccount).c(new ng2(this, (byte) 24));
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            hi2 hi2Var = this.b;
            if (hi2Var != null) {
                hi2Var.b(getThemedColor(yle.t6));
                ImageView imageView = this.s;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
