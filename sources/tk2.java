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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tk2 extends e {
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
    public final mk2 J;
    public rfc K;
    public TL_account.TL_connectedBot L;
    public boolean M;
    public TL_account.TL_businessBotRights N;
    public boolean O;
    public boolean P;
    public TLRPC.User Q;
    public final LongSparseArray R;
    public int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public r3b a;
    public sk2 b;
    public qce c;
    public pca d;
    public FrameLayout e;
    public EditTextBoldCursor f;
    public View h;
    public b6 n;
    public TextView r;
    public ImageView s;
    public n71 w;
    public boolean x;
    public boolean y;

    public tk2() {
        super(null);
        this.I = 0;
        this.J = new mk2(this, (byte) 4);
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
        this.simpleActionBar.setTitle(oo6.M0(2131752726, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new rk2(this, (byte) 0));
        this.a = this.simpleActionBar.D(1, oo6.M0(2131745508, null), null, null);
        i0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        new LinearLayout(getParentActivity()).setOrientation(0);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
        this.f = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 17.0f);
        hrd.D(this.f, fqd.B6, null);
        EditTextBoldCursor editTextBoldCursor2 = this.f;
        int i = fqd.A6;
        hrd.X(editTextBoldCursor2, i, null);
        this.f.setBackgroundDrawable(null);
        this.f.setMaxLines(1);
        this.f.setLines(1);
        this.f.setPadding(0, 0, 0, 0);
        this.f.setSingleLine(true);
        byte b = 5;
        byte b2 = 3;
        this.f.setGravity((oo6.a0 ? 5 : 3) | 48);
        this.f.setInputType(180224);
        this.f.setImeOptions(6);
        this.f.setHint(oo6.M0(2131752759, null));
        hrd.v(this.f, i, null);
        this.f.setCursorSize(an.M(19.0f));
        this.f.setCursorWidth(1.5f);
        this.f.setOnEditorActionListener(new t6(this, (byte) 9));
        this.f.addTextChangedListener(new d7(this, (byte) 13));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        frameLayout2.addView(this.f, hyg.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.e;
        int i2 = fqd.X5;
        hrd.h(i2, getResourceProvider(), frameLayout3);
        View view = new View(context);
        this.h = view;
        hrd.h(fqd.X6, getResourceProvider(), view);
        FrameLayout frameLayout4 = this.e;
        View view2 = this.h;
        float f = 1.0f / an.p;
        boolean z = oo6.a0;
        frameLayout4.addView(view2, hyg.d(-1, f, 87, z ? 0 : 21, 0.0f, z ? 21 : 0, 0.0f));
        b6 b6Var = new b6(context, (byte) 7);
        this.n = b6Var;
        hrd.h(i2, getResourceProvider(), b6Var);
        TextView textView = new TextView(context);
        this.r = textView;
        textView.setText(oo6.M0(2131752754, null));
        this.r.setTextSize(1, 14.0f);
        TextView textView2 = this.r;
        int i3 = fqd.t6;
        hrd.X(textView2, i3, getResourceProvider());
        this.n.addView(this.r, hyg.e(-2, -2, 17));
        this.s = new ImageView(context);
        sk2 sk2Var = new sk2(getThemedColor(i3));
        this.s.setScaleType(ImageView.ScaleType.CENTER);
        this.s.setImageDrawable(sk2Var);
        this.b = sk2Var;
        this.n.addView(this.s, hyg.e(-2, -2, 17));
        this.s.setAlpha(0.0f);
        this.s.setTranslationY(an.M(8.0f));
        pca pcaVar = new pca(true);
        this.d = pcaVar;
        pcaVar.a = new h3a(this, (byte) 24);
        n71 n71Var = new n71(this, new mk2(this, b2));
        this.w = n71Var;
        TL_account.TL_connectedBot tL_connectedBot = this.L;
        n71Var.i(tL_connectedBot == null ? null : tL_connectedBot.recipients);
        qce qceVar = new qce(this, new gc2(this, b), new pk2(this, (byte) 3), null);
        this.c = qceVar;
        qceVar.z1();
        this.c.setSectionsDrawBackground(true);
        qce qceVar2 = this.c;
        qceVar2.j3.r = false;
        frameLayout.addView(qceVar2, hyg.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final pn9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final void h0(int i, boolean z, final Runnable runnable) {
        final byte b = 1;
        final byte b2 = 0;
        if (!this.O && i == k0 && z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = oo6.M0(2131752730, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = an.X2(oo6.a0(null, null, 2131752731, nee.p(this.Q)));
            alertDialog$Builder.g(oo6.M0(2131752532, null), null);
            alertDialog$Builder.j(oo6.M0(2131754237, null), new ve(this) { // from class: qk2
                public final /* synthetic */ tk2 b;

                {
                    this.b = this;
                }

                @Override // ve
                public final void o(df dfVar2, int i2) {
                    byte b3 = b2;
                    Runnable runnable2 = runnable;
                    tk2 tk2Var = this.b;
                    switch (b3) {
                        case 0:
                            tk2Var.O = true;
                            runnable2.run();
                            break;
                        default:
                            tk2Var.P = true;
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
        String M02 = oo6.M0(2131752730, null);
        df dfVar2 = alertDialog$Builder2.a;
        dfVar2.V = M02;
        dfVar2.X = an.X2(oo6.a0(null, null, 2131752744, nee.p(this.Q)));
        alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
        alertDialog$Builder2.j(oo6.M0(2131754237, null), new ve(this) { // from class: qk2
            public final /* synthetic */ tk2 b;

            {
                this.b = this;
            }

            @Override // ve
            public final void o(df dfVar22, int i2) {
                byte b3 = b;
                Runnable runnable2 = runnable;
                tk2 tk2Var = this.b;
                switch (b3) {
                    case 0:
                        tk2Var.O = true;
                        runnable2.run();
                        break;
                    default:
                        tk2Var.P = true;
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
        n71 n71Var;
        if (this.X) {
            TLRPC.User user = this.Q;
            boolean z = user != null;
            TL_account.TL_connectedBot tL_connectedBot = this.L;
            if (z == (tL_connectedBot != null)) {
                if ((user == null ? 0L : user.id) != (tL_connectedBot != null ? tL_connectedBot.bot_id : 0L) || (user != null && (!this.N.equals(tL_connectedBot.rights) || ((n71Var = this.w) != null && n71Var.g())))) {
                }
            }
            return true;
        }
        return false;
    }

    public final /* synthetic */ void k0(TLObject tLObject) {
        wp7.w1(this.currentAccount).f4((TLRPC.Updates) tLObject, false);
    }

    public final void l0(TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        e T;
        if (tL_error != null) {
            this.a.b(false);
            w51.e0(tL_error);
            return;
        }
        if (tLObject instanceof TLRPC.TL_boolFalse) {
            this.a.b(false);
            uwb.v(null, 2131743328, w51.b0(this), null);
            return;
        }
        if (tLObject instanceof TLRPC.Updates) {
            Utilities.d.b(new be2(this, tLObject, (byte) 18));
        }
        int i = iArr[0] + 1;
        iArr[0] = i;
        if (i == arrayList.size()) {
            r61.a(this.currentAccount).b();
            wp7 messagesController = getMessagesController();
            messagesController.n1.clear();
            messagesController.u1.clear();
            finishFragment();
            if (!z || user == null) {
                if (user == null || (T = LaunchActivity.T()) == null) {
                    return;
                }
                w51.b0(T).Q(R.raw.contact_check, 36, oo6.a0(null, null, 2131752727, nee.r(user))).j();
                return;
            }
            e T2 = LaunchActivity.T();
            if (T2 != null) {
                w51.b0(T2).Q(R.raw.contact_check, 36, oo6.a0(null, null, 2131752760, nee.r(user))).j();
            }
        }
    }

    public final void m0(zae zaeVar, final View view) {
        if (!zaeVar.g || this.w.h(zaeVar)) {
            return;
        }
        int i = zaeVar.d;
        final byte b = 1;
        if (i == -1) {
            n71 n71Var = this.w;
            this.M = true;
            n71Var.h = true;
            this.c.j3.O(true);
            i0(true);
            return;
        }
        final byte b2 = 0;
        if (i == Y) {
            n71 n71Var2 = this.w;
            this.M = false;
            n71Var2.h = false;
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
        if (zaeVar.a == 13) {
            TLRPC.User user = (TLRPC.User) this.R.get(zaeVar.y);
            if (user != null) {
                if (user.bot_business) {
                    this.Q = user;
                    an.x1(this.f);
                    this.c.j3.O(true);
                    i0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = oo6.M0(2131752752, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = an.X2(oo6.M0(2131752753, null));
                alertDialog$Builder.j(oo6.M0(2131747396, null), null);
                showDialog(dfVar);
                return;
            }
            return;
        }
        if (i == a0) {
            boolean z = !this.T;
            this.T = z;
            ((bnd) view).setChecked(z);
            this.c.j3.O(true);
            return;
        }
        if (i == b0) {
            int i2 = -this.S;
            this.S = i2;
            an.F3(i2, view, null);
            return;
        }
        if (i == c0) {
            TL_account.TL_businessBotRights tL_businessBotRights = this.N;
            boolean z2 = !tL_businessBotRights.reply;
            tL_businessBotRights.reply = z2;
            ((zk2) view).c(z2, true);
            this.c.j3.O(true);
            i0(true);
            return;
        }
        if (i == d0) {
            TL_account.TL_businessBotRights tL_businessBotRights2 = this.N;
            boolean z3 = !tL_businessBotRights2.read_messages;
            tL_businessBotRights2.read_messages = z3;
            ((zk2) view).c(z3, true);
            this.c.j3.O(true);
            i0(true);
            return;
        }
        if (i == e0) {
            TL_account.TL_businessBotRights tL_businessBotRights3 = this.N;
            boolean z4 = !tL_businessBotRights3.delete_sent_messages;
            tL_businessBotRights3.delete_sent_messages = z4;
            ((zk2) view).c(z4, true);
            this.c.j3.O(true);
            i0(true);
            return;
        }
        if (i == f0) {
            TL_account.TL_businessBotRights tL_businessBotRights4 = this.N;
            boolean z5 = !tL_businessBotRights4.delete_received_messages;
            tL_businessBotRights4.delete_received_messages = z5;
            ((zk2) view).c(z5, true);
            this.c.j3.O(true);
            i0(true);
            return;
        }
        if (i == g0) {
            boolean z6 = !this.U;
            this.U = z6;
            ((bnd) view).setChecked(z6);
            this.c.j3.O(true);
            return;
        }
        if (i == h0) {
            TL_account.TL_businessBotRights tL_businessBotRights5 = this.N;
            boolean z7 = !tL_businessBotRights5.edit_name;
            tL_businessBotRights5.edit_name = z7;
            ((zk2) view).c(z7, true);
            this.c.j3.O(true);
            i0(true);
            return;
        }
        if (i == i0) {
            TL_account.TL_businessBotRights tL_businessBotRights6 = this.N;
            boolean z8 = !tL_businessBotRights6.edit_bio;
            tL_businessBotRights6.edit_bio = z8;
            ((zk2) view).c(z8, true);
            this.c.j3.O(true);
            i0(true);
            return;
        }
        if (i == j0) {
            TL_account.TL_businessBotRights tL_businessBotRights7 = this.N;
            boolean z9 = !tL_businessBotRights7.edit_profile_photo;
            tL_businessBotRights7.edit_profile_photo = z9;
            ((zk2) view).c(z9, true);
            this.c.j3.O(true);
            i0(true);
            return;
        }
        if (i == k0) {
            final byte b3 = 5;
            h0(i, !this.N.edit_username, new Runnable(this) { // from class: lk2
                public final /* synthetic */ tk2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    View view2 = view;
                    tk2 tk2Var = this.b;
                    tk2Var.getClass();
                    switch (b4) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = tk2Var.N;
                            boolean z10 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z10;
                            ((zk2) view2).c(z10, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = tk2Var.N;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((zk2) view2).c(z11, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = tk2Var.N;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((zk2) view2).c(z12, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = tk2Var.N;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((zk2) view2).c(z13, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = tk2Var.N;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((zk2) view2).c(z14, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = tk2Var.N;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((zk2) view2).c(z15, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == l0) {
            boolean z10 = !this.V;
            this.V = z10;
            ((bnd) view).setChecked(z10);
            this.c.j3.O(true);
            return;
        }
        if (i == m0) {
            h0(i, !this.N.view_gifts, new Runnable(this) { // from class: lk2
                public final /* synthetic */ tk2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b2;
                    View view2 = view;
                    tk2 tk2Var = this.b;
                    tk2Var.getClass();
                    switch (b4) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = tk2Var.N;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((zk2) view2).c(z102, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = tk2Var.N;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((zk2) view2).c(z11, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = tk2Var.N;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((zk2) view2).c(z12, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = tk2Var.N;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((zk2) view2).c(z13, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = tk2Var.N;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((zk2) view2).c(z14, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = tk2Var.N;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((zk2) view2).c(z15, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == n0) {
            h0(i, !this.N.sell_gifts, new Runnable(this) { // from class: lk2
                public final /* synthetic */ tk2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b;
                    View view2 = view;
                    tk2 tk2Var = this.b;
                    tk2Var.getClass();
                    switch (b4) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = tk2Var.N;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((zk2) view2).c(z102, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = tk2Var.N;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((zk2) view2).c(z11, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = tk2Var.N;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((zk2) view2).c(z12, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = tk2Var.N;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((zk2) view2).c(z13, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = tk2Var.N;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((zk2) view2).c(z14, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = tk2Var.N;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((zk2) view2).c(z15, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == o0) {
            final byte b4 = 2;
            h0(i, !this.N.change_gift_settings, new Runnable(this) { // from class: lk2
                public final /* synthetic */ tk2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b4;
                    View view2 = view;
                    tk2 tk2Var = this.b;
                    tk2Var.getClass();
                    switch (b42) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = tk2Var.N;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((zk2) view2).c(z102, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = tk2Var.N;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((zk2) view2).c(z11, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = tk2Var.N;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((zk2) view2).c(z12, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = tk2Var.N;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((zk2) view2).c(z13, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = tk2Var.N;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((zk2) view2).c(z14, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = tk2Var.N;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((zk2) view2).c(z15, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == p0) {
            final byte b5 = 3;
            h0(i, !this.N.transfer_and_upgrade_gifts, new Runnable(this) { // from class: lk2
                public final /* synthetic */ tk2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b5;
                    View view2 = view;
                    tk2 tk2Var = this.b;
                    tk2Var.getClass();
                    switch (b42) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = tk2Var.N;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((zk2) view2).c(z102, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = tk2Var.N;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((zk2) view2).c(z11, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = tk2Var.N;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((zk2) view2).c(z12, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = tk2Var.N;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((zk2) view2).c(z13, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = tk2Var.N;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((zk2) view2).c(z14, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = tk2Var.N;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((zk2) view2).c(z15, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                    }
                }
            });
        } else if (i == q0) {
            final byte b6 = 4;
            h0(i, !this.N.transfer_stars, new Runnable(this) { // from class: lk2
                public final /* synthetic */ tk2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b6;
                    View view2 = view;
                    tk2 tk2Var = this.b;
                    tk2Var.getClass();
                    switch (b42) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = tk2Var.N;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((zk2) view2).c(z102, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = tk2Var.N;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((zk2) view2).c(z11, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = tk2Var.N;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((zk2) view2).c(z12, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = tk2Var.N;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((zk2) view2).c(z13, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = tk2Var.N;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((zk2) view2).c(z14, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = tk2Var.N;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((zk2) view2).c(z15, true);
                            tk2Var.c.j3.O(true);
                            tk2Var.i0(true);
                            break;
                    }
                }
            });
        } else if (i == r0) {
            h0(i, !this.N.manage_stories, new mk2(this, b2));
        }
    }

    public final void n0() {
        TLRPC.User user;
        TL_account.TL_connectedBot tL_connectedBot;
        if (this.a.y.f) {
            return;
        }
        if (!j0()) {
            finishFragment();
            return;
        }
        if (this.w.k(this.c)) {
            TLRPC.User user2 = this.Q;
            boolean z = user2 != null && ((tL_connectedBot = this.L) == null || tL_connectedBot.bot_id != user2.id);
            ArrayList arrayList = new ArrayList();
            TL_account.TL_connectedBot tL_connectedBot2 = this.L;
            if (tL_connectedBot2 != null && ((user = this.Q) == null || tL_connectedBot2.bot_id != user.id)) {
                stc stcVar = new stc();
                stcVar.deleted = true;
                stcVar.bot = getMessagesController().s1(this.L.bot_id);
                stcVar.recipients = new TL_account.TL_inputBusinessBotRecipients();
                arrayList.add(stcVar);
            }
            if (this.Q != null) {
                stc stcVar2 = new stc();
                stcVar2.deleted = false;
                stcVar2.rights = this.N;
                stcVar2.bot = getMessagesController().u1(this.Q);
                stcVar2.recipients = this.w.b();
                arrayList.add(stcVar2);
                TL_account.TL_connectedBot tL_connectedBot3 = this.L;
                if (tL_connectedBot3 != null) {
                    tL_connectedBot3.bot_id = this.Q.id;
                    tL_connectedBot3.recipients = this.w.c();
                    this.L.rights = this.N;
                }
            }
            if (arrayList.isEmpty()) {
                finishFragment();
                return;
            }
            int[] iArr = {0};
            for (int i = 0; i < arrayList.size(); i++) {
                getConnectionsManager().sendRequest((TLMethod) arrayList.get(i), new nk2((Object) this, (Object) iArr, (Object) arrayList, z, (Object) user2, (byte) 0));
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
            ViewPropertyAnimator duration = this.r.animate().alpha(z2 ? 0.0f : 1.0f).translationY(z2 ? -an.M(8.0f) : 0.0f).setDuration(320L);
            c93 c93Var = c93.h;
            duration.setInterpolator(c93Var).start();
            this.s.animate().alpha(z2 ? 1.0f : 0.0f).translationY(z2 ? 0.0f : an.M(8.0f)).setDuration(320L).setInterpolator(c93Var).start();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (j0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = oo6.M0(2131743284, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = oo6.M0(2131752729, null);
                alertDialog$Builder.j(oo6.M0(2131754169, null), new pk2(this, (byte) 0));
                alertDialog$Builder.g(oo6.M0(2131747145, null), new pk2(this, (byte) 1));
                showDialog(dfVar);
                return false;
            }
        } else {
            if (this.Q != null || j0() || (this.d.d.isEmpty() && this.d.e.isEmpty())) {
                return super.onBackPressed(z);
            }
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = oo6.M0(2131752755, null);
                df dfVar2 = alertDialog$Builder2.a;
                dfVar2.V = M02;
                dfVar2.X = oo6.M0(2131752756, null);
                alertDialog$Builder2.j(oo6.M0(2131752757, null), new pk2(this, (byte) 2));
                alertDialog$Builder2.g(oo6.M0(2131752532, null), null);
                showDialog(dfVar2);
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        if (!this.W && !this.X) {
            this.W = true;
            r61.a(this.currentAccount).c(new xi2(this, (byte) 24));
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            sk2 sk2Var = this.b;
            if (sk2Var != null) {
                sk2Var.b(getThemedColor(fqd.t6));
                ImageView imageView = this.s;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            lk4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
