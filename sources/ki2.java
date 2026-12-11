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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ki2 extends e {
    public static final int V = -2;
    public static final int W = -3;
    public static final int X = -4;
    public static final int Y = -5;
    public static final int Z = -6;
    public static final int a0 = -7;
    public static final int b0 = -8;
    public static final int c0 = -9;
    public static final int d0 = -10;
    public static final int e0 = -11;
    public static final int f0 = -12;
    public static final int g0 = -13;
    public static final int h0 = -14;
    public static final int i0 = -15;
    public static final int j0 = -16;
    public static final int k0 = -17;
    public static final int l0 = -18;
    public static final int m0 = -19;
    public static final int n0 = -20;
    public static final int o0 = -21;
    public String E;
    public int F;
    public final di2 G;
    public TL_account.connectedBots H;
    public TL_account.TL_connectedBot I;
    public boolean J;
    public TL_account.TL_businessBotRights K;
    public boolean L;
    public boolean M;
    public TLRPC.User N;
    public final LongSparseArray O;
    public int P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public tta a;
    public ji2 b;
    public whc c;
    public g3a d;
    public FrameLayout e;
    public EditTextBoldCursor f;
    public View h;
    public b6 n;
    public TextView r;
    public ImageView s;
    public d61 w;
    public boolean x;
    public boolean y;

    public ki2() {
        super(null);
        this.F = 0;
        this.G = new di2(this, (byte) 4);
        this.K = TL_account.TL_businessBotRights.makeDefault();
        this.N = null;
        this.O = new LongSparseArray();
        this.P = -4;
        this.Q = true;
        this.R = false;
        this.S = false;
    }

    public final void a0(int i, boolean z, final Runnable runnable) {
        final byte b = 1;
        final byte b2 = 0;
        if (!this.L && i == h0 && z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = jh6.M0(2131752762, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = am.V2(jh6.a0(null, null, 2131752763, rjc.p(this.N)));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            alertDialog$Builder.j(jh6.M0(2131754269, null), new ud(this) { // from class: hi2
                public final /* synthetic */ ki2 b;

                {
                    this.b = this;
                }

                @Override // ud
                public final void p(ce ceVar2, int i2) {
                    byte b3 = b2;
                    Runnable runnable2 = runnable;
                    ki2 ki2Var = this.b;
                    switch (b3) {
                        case 0:
                            ki2Var.L = true;
                            runnable2.run();
                            break;
                        default:
                            ki2Var.M = true;
                            runnable2.run();
                            break;
                    }
                }
            });
            alertDialog$Builder.c(-1);
            alertDialog$Builder.o();
            return;
        }
        if (this.M || !z || (i != k0 && i != l0 && i != m0 && i != n0)) {
            runnable.run();
            return;
        }
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M02 = jh6.M0(2131752762, null);
        ce ceVar2 = alertDialog$Builder2.a;
        ceVar2.S = M02;
        ceVar2.U = am.V2(jh6.a0(null, null, 2131752776, rjc.p(this.N)));
        alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder2.j(jh6.M0(2131754269, null), new ud(this) { // from class: hi2
            public final /* synthetic */ ki2 b;

            {
                this.b = this;
            }

            @Override // ud
            public final void p(ce ceVar22, int i2) {
                byte b3 = b;
                Runnable runnable2 = runnable;
                ki2 ki2Var = this.b;
                switch (b3) {
                    case 0:
                        ki2Var.L = true;
                        runnable2.run();
                        break;
                    default:
                        ki2Var.M = true;
                        runnable2.run();
                        break;
                }
            }
        });
        alertDialog$Builder2.c(-1);
        alertDialog$Builder2.o();
    }

    public final void b0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(c0(), z);
    }

    public final boolean c0() {
        d61 d61Var;
        if (this.U) {
            TLRPC.User user = this.N;
            boolean z = user != null;
            TL_account.TL_connectedBot tL_connectedBot = this.I;
            if (z == (tL_connectedBot != null)) {
                if ((user == null ? 0L : user.id) != (tL_connectedBot != null ? tL_connectedBot.bot_id : 0L) || (user != null && (!this.K.equals(tL_connectedBot.rights) || ((d61Var = this.w) != null && d61Var.g())))) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setTitle(jh6.M0(2131752758, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ii2(this, (byte) 0));
        this.a = this.simpleActionBar.C(1, jh6.M0(2131745602, null), null, null);
        b0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        new LinearLayout(getParentActivity()).setOrientation(0);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
        this.f = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 17.0f);
        hxb.D(this.f, jwb.H6, null);
        EditTextBoldCursor editTextBoldCursor2 = this.f;
        int i = jwb.G6;
        hxb.X(editTextBoldCursor2, i, null);
        this.f.setBackgroundDrawable(null);
        this.f.setMaxLines(1);
        this.f.setLines(1);
        this.f.setPadding(0, 0, 0, 0);
        this.f.setSingleLine(true);
        byte b = 5;
        byte b2 = 3;
        this.f.setGravity((jh6.a0 ? 5 : 3) | 48);
        this.f.setInputType(180224);
        this.f.setImeOptions(6);
        this.f.setHint(jh6.M0(2131752791, null));
        hxb.v(this.f, i, null);
        this.f.setCursorSize(am.M(19.0f));
        this.f.setCursorWidth(1.5f);
        this.f.setOnEditorActionListener(new t6(this, (byte) 8));
        this.f.addTextChangedListener(new d7(this, (byte) 12));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        frameLayout2.addView(this.f, b1f.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.e;
        int i2 = jwb.d6;
        hxb.h(i2, getResourceProvider(), frameLayout3);
        View view = new View(context);
        this.h = view;
        hxb.h(jwb.d7, getResourceProvider(), view);
        FrameLayout frameLayout4 = this.e;
        View view2 = this.h;
        float f = 1.0f / am.p;
        boolean z = jh6.a0;
        frameLayout4.addView(view2, b1f.d(-1, f, 87, z ? 0 : 21, 0.0f, z ? 21 : 0, 0.0f));
        b6 b6Var = new b6(context, (byte) 6);
        this.n = b6Var;
        hxb.h(i2, getResourceProvider(), b6Var);
        TextView textView = new TextView(context);
        this.r = textView;
        textView.setText(jh6.M0(2131752786, null));
        this.r.setTextSize(1, 14.0f);
        TextView textView2 = this.r;
        int i3 = jwb.z6;
        hxb.X(textView2, i3, getResourceProvider());
        this.n.addView(this.r, b1f.e(-2, -2, 17));
        this.s = new ImageView(context);
        ji2 ji2Var = new ji2(getThemedColor(i3));
        this.s.setScaleType(ImageView.ScaleType.CENTER);
        this.s.setImageDrawable(ji2Var);
        this.b = ji2Var;
        this.n.addView(this.s, b1f.e(-2, -2, 17));
        this.s.setAlpha(0.0f);
        this.s.setTranslationY(am.M(8.0f));
        g3a g3aVar = new g3a(true);
        this.d = g3aVar;
        g3aVar.a = new a55(this);
        d61 d61Var = new d61(this, new di2(this, b2));
        this.w = d61Var;
        TL_account.TL_connectedBot tL_connectedBot = this.I;
        d61Var.i(tL_connectedBot == null ? null : tL_connectedBot.recipients);
        whc whcVar = new whc(this, new ia2(this, b), new gi2(this, b2), null);
        this.c = whcVar;
        whcVar.y1();
        this.c.setSectionsDrawBackground(true);
        whc whcVar2 = this.c;
        whcVar2.h3.r = false;
        frameLayout.addView(whcVar2, b1f.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final /* synthetic */ void d0(TLObject tLObject) {
        li7.s1(this.currentAccount).Z3((TLRPC.Updates) tLObject, false);
    }

    public final void e0(TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        e S;
        if (tL_error != null) {
            this.a.b(false);
            m41.e0(tL_error);
            return;
        }
        if (tLObject instanceof TLRPC.TL_boolFalse) {
            this.a.b(false);
            gwb.x(null, 2131743453, m41.b0(this), null);
            return;
        }
        if (tLObject instanceof TLRPC.Updates) {
            Utilities.d.b(new bc2(this, tLObject, (byte) 18));
        }
        int i = iArr[0] + 1;
        iArr[0] = i;
        if (i == arrayList.size()) {
            h51.a(this.currentAccount).b();
            li7 messagesController = getMessagesController();
            messagesController.k1.clear();
            messagesController.r1.clear();
            finishFragment();
            if (!z || user == null) {
                if (user == null || (S = LaunchActivity.S()) == null) {
                    return;
                }
                m41.b0(S).Q(R.raw.contact_check, 36, jh6.a0(null, null, 2131752759, rjc.r(user))).j();
                return;
            }
            e S2 = LaunchActivity.S();
            if (S2 != null) {
                m41.b0(S2).Q(R.raw.contact_check, 36, jh6.a0(null, null, 2131752792, rjc.r(user))).j();
            }
        }
    }

    public final void f0(ggc ggcVar, final View view) {
        if (!ggcVar.g || this.w.h(ggcVar)) {
            return;
        }
        int i = ggcVar.d;
        final byte b = 1;
        if (i == -1) {
            d61 d61Var = this.w;
            this.J = true;
            d61Var.h = true;
            this.c.h3.O(true);
            b0(true);
            return;
        }
        final byte b2 = 0;
        if (i == V) {
            d61 d61Var2 = this.w;
            this.J = false;
            d61Var2.h = false;
            this.c.h3.O(true);
            b0(true);
            return;
        }
        if (i == W) {
            this.N = null;
            this.c.h3.O(true);
            b0(true);
            return;
        }
        if (ggcVar.a == 13) {
            TLRPC.User user = (TLRPC.User) this.O.get(ggcVar.y);
            if (user != null) {
                if (user.bot_business) {
                    this.N = user;
                    am.w1(this.f);
                    this.c.h3.O(true);
                    b0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = jh6.M0(2131752784, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = am.V2(jh6.M0(2131752785, null));
                alertDialog$Builder.j(jh6.M0(2131747489, null), null);
                showDialog(ceVar);
                return;
            }
            return;
        }
        if (i == X) {
            boolean z = !this.Q;
            this.Q = z;
            ((etb) view).setChecked(z);
            this.c.h3.O(true);
            return;
        }
        if (i == Y) {
            int i2 = -this.P;
            this.P = i2;
            am.D3(i2, view, null);
            return;
        }
        if (i == Z) {
            TL_account.TL_businessBotRights tL_businessBotRights = this.K;
            boolean z2 = !tL_businessBotRights.reply;
            tL_businessBotRights.reply = z2;
            ((ri2) view).c(z2, true);
            this.c.h3.O(true);
            b0(true);
            return;
        }
        if (i == a0) {
            TL_account.TL_businessBotRights tL_businessBotRights2 = this.K;
            boolean z3 = !tL_businessBotRights2.read_messages;
            tL_businessBotRights2.read_messages = z3;
            ((ri2) view).c(z3, true);
            this.c.h3.O(true);
            b0(true);
            return;
        }
        if (i == b0) {
            TL_account.TL_businessBotRights tL_businessBotRights3 = this.K;
            boolean z4 = !tL_businessBotRights3.delete_sent_messages;
            tL_businessBotRights3.delete_sent_messages = z4;
            ((ri2) view).c(z4, true);
            this.c.h3.O(true);
            b0(true);
            return;
        }
        if (i == c0) {
            TL_account.TL_businessBotRights tL_businessBotRights4 = this.K;
            boolean z5 = !tL_businessBotRights4.delete_received_messages;
            tL_businessBotRights4.delete_received_messages = z5;
            ((ri2) view).c(z5, true);
            this.c.h3.O(true);
            b0(true);
            return;
        }
        if (i == d0) {
            boolean z6 = !this.R;
            this.R = z6;
            ((etb) view).setChecked(z6);
            this.c.h3.O(true);
            return;
        }
        if (i == e0) {
            TL_account.TL_businessBotRights tL_businessBotRights5 = this.K;
            boolean z7 = !tL_businessBotRights5.edit_name;
            tL_businessBotRights5.edit_name = z7;
            ((ri2) view).c(z7, true);
            this.c.h3.O(true);
            b0(true);
            return;
        }
        if (i == f0) {
            TL_account.TL_businessBotRights tL_businessBotRights6 = this.K;
            boolean z8 = !tL_businessBotRights6.edit_bio;
            tL_businessBotRights6.edit_bio = z8;
            ((ri2) view).c(z8, true);
            this.c.h3.O(true);
            b0(true);
            return;
        }
        if (i == g0) {
            TL_account.TL_businessBotRights tL_businessBotRights7 = this.K;
            boolean z9 = !tL_businessBotRights7.edit_profile_photo;
            tL_businessBotRights7.edit_profile_photo = z9;
            ((ri2) view).c(z9, true);
            this.c.h3.O(true);
            b0(true);
            return;
        }
        if (i == h0) {
            final byte b3 = 5;
            a0(i, !this.K.edit_username, new Runnable(this) { // from class: ci2
                public final /* synthetic */ ki2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    View view2 = view;
                    ki2 ki2Var = this.b;
                    ki2Var.getClass();
                    switch (b4) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = ki2Var.K;
                            boolean z10 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z10;
                            ((ri2) view2).c(z10, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = ki2Var.K;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((ri2) view2).c(z11, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = ki2Var.K;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((ri2) view2).c(z12, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = ki2Var.K;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((ri2) view2).c(z13, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = ki2Var.K;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((ri2) view2).c(z14, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = ki2Var.K;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((ri2) view2).c(z15, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == i0) {
            boolean z10 = !this.S;
            this.S = z10;
            ((etb) view).setChecked(z10);
            this.c.h3.O(true);
            return;
        }
        if (i == j0) {
            a0(i, !this.K.view_gifts, new Runnable(this) { // from class: ci2
                public final /* synthetic */ ki2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b2;
                    View view2 = view;
                    ki2 ki2Var = this.b;
                    ki2Var.getClass();
                    switch (b4) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = ki2Var.K;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((ri2) view2).c(z102, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = ki2Var.K;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((ri2) view2).c(z11, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = ki2Var.K;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((ri2) view2).c(z12, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = ki2Var.K;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((ri2) view2).c(z13, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = ki2Var.K;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((ri2) view2).c(z14, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = ki2Var.K;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((ri2) view2).c(z15, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == k0) {
            a0(i, !this.K.sell_gifts, new Runnable(this) { // from class: ci2
                public final /* synthetic */ ki2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b;
                    View view2 = view;
                    ki2 ki2Var = this.b;
                    ki2Var.getClass();
                    switch (b4) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = ki2Var.K;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((ri2) view2).c(z102, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = ki2Var.K;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((ri2) view2).c(z11, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = ki2Var.K;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((ri2) view2).c(z12, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = ki2Var.K;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((ri2) view2).c(z13, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = ki2Var.K;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((ri2) view2).c(z14, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = ki2Var.K;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((ri2) view2).c(z15, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == l0) {
            final byte b4 = 2;
            a0(i, !this.K.change_gift_settings, new Runnable(this) { // from class: ci2
                public final /* synthetic */ ki2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b4;
                    View view2 = view;
                    ki2 ki2Var = this.b;
                    ki2Var.getClass();
                    switch (b42) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = ki2Var.K;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((ri2) view2).c(z102, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = ki2Var.K;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((ri2) view2).c(z11, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = ki2Var.K;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((ri2) view2).c(z12, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = ki2Var.K;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((ri2) view2).c(z13, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = ki2Var.K;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((ri2) view2).c(z14, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = ki2Var.K;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((ri2) view2).c(z15, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == m0) {
            final byte b5 = 3;
            a0(i, !this.K.transfer_and_upgrade_gifts, new Runnable(this) { // from class: ci2
                public final /* synthetic */ ki2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b5;
                    View view2 = view;
                    ki2 ki2Var = this.b;
                    ki2Var.getClass();
                    switch (b42) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = ki2Var.K;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((ri2) view2).c(z102, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = ki2Var.K;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((ri2) view2).c(z11, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = ki2Var.K;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((ri2) view2).c(z12, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = ki2Var.K;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((ri2) view2).c(z13, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = ki2Var.K;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((ri2) view2).c(z14, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = ki2Var.K;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((ri2) view2).c(z15, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                    }
                }
            });
        } else if (i == n0) {
            final byte b6 = 4;
            a0(i, !this.K.transfer_stars, new Runnable(this) { // from class: ci2
                public final /* synthetic */ ki2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b6;
                    View view2 = view;
                    ki2 ki2Var = this.b;
                    ki2Var.getClass();
                    switch (b42) {
                        case 0:
                            TL_account.TL_businessBotRights tL_businessBotRights8 = ki2Var.K;
                            boolean z102 = !tL_businessBotRights8.view_gifts;
                            tL_businessBotRights8.view_gifts = z102;
                            ((ri2) view2).c(z102, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 1:
                            TL_account.TL_businessBotRights tL_businessBotRights9 = ki2Var.K;
                            boolean z11 = !tL_businessBotRights9.sell_gifts;
                            tL_businessBotRights9.sell_gifts = z11;
                            ((ri2) view2).c(z11, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 2:
                            TL_account.TL_businessBotRights tL_businessBotRights10 = ki2Var.K;
                            boolean z12 = !tL_businessBotRights10.change_gift_settings;
                            tL_businessBotRights10.change_gift_settings = z12;
                            ((ri2) view2).c(z12, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 3:
                            TL_account.TL_businessBotRights tL_businessBotRights11 = ki2Var.K;
                            boolean z13 = !tL_businessBotRights11.transfer_and_upgrade_gifts;
                            tL_businessBotRights11.transfer_and_upgrade_gifts = z13;
                            ((ri2) view2).c(z13, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        case 4:
                            TL_account.TL_businessBotRights tL_businessBotRights12 = ki2Var.K;
                            boolean z14 = !tL_businessBotRights12.transfer_stars;
                            tL_businessBotRights12.transfer_stars = z14;
                            ((ri2) view2).c(z14, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                        default:
                            TL_account.TL_businessBotRights tL_businessBotRights13 = ki2Var.K;
                            boolean z15 = !tL_businessBotRights13.edit_username;
                            tL_businessBotRights13.edit_username = z15;
                            ((ri2) view2).c(z15, true);
                            ki2Var.c.h3.O(true);
                            ki2Var.b0(true);
                            break;
                    }
                }
            });
        } else if (i == o0) {
            a0(i, !this.K.manage_stories, new di2(this, b2));
        }
    }

    public final void g0() {
        TLRPC.User user;
        TL_account.TL_connectedBot tL_connectedBot;
        if (this.a.y.f) {
            return;
        }
        if (!c0()) {
            finishFragment();
            return;
        }
        if (this.w.k(this.c)) {
            TLRPC.User user2 = this.N;
            boolean z = user2 != null && ((tL_connectedBot = this.I) == null || tL_connectedBot.bot_id != user2.id);
            ArrayList arrayList = new ArrayList();
            TL_account.TL_connectedBot tL_connectedBot2 = this.I;
            if (tL_connectedBot2 != null && ((user = this.N) == null || tL_connectedBot2.bot_id != user.id)) {
                TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                updateconnectedbot.deleted = true;
                updateconnectedbot.bot = getMessagesController().o1(this.I.bot_id);
                updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                arrayList.add(updateconnectedbot);
            }
            if (this.N != null) {
                TL_account.updateConnectedBot updateconnectedbot2 = new TL_account.updateConnectedBot();
                updateconnectedbot2.deleted = false;
                updateconnectedbot2.rights = this.K;
                updateconnectedbot2.bot = getMessagesController().q1(this.N);
                updateconnectedbot2.recipients = this.w.b();
                arrayList.add(updateconnectedbot2);
                TL_account.TL_connectedBot tL_connectedBot3 = this.I;
                if (tL_connectedBot3 != null) {
                    tL_connectedBot3.bot_id = this.N.id;
                    tL_connectedBot3.recipients = this.w.c();
                    this.I.rights = this.K;
                }
            }
            if (arrayList.isEmpty()) {
                finishFragment();
                return;
            }
            int[] iArr = {0};
            for (int i = 0; i < arrayList.size(); i++) {
                getConnectionsManager().sendRequest((TLObject) arrayList.get(i), new ei2(this, iArr, arrayList, z, user2));
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final void h0() {
        boolean z = this.x;
        boolean e = this.d.e();
        boolean z2 = true;
        LongSparseArray longSparseArray = this.O;
        if (z != (e || this.y || longSparseArray.size() > 0)) {
            if (!this.d.e() && !this.y && longSparseArray.size() <= 0) {
                z2 = false;
            }
            this.x = z2;
            ViewPropertyAnimator duration = this.r.animate().alpha(z2 ? 0.0f : 1.0f).translationY(z2 ? -am.M(8.0f) : 0.0f).setDuration(320L);
            r63 r63Var = r63.h;
            duration.setInterpolator(r63Var).start();
            this.s.animate().alpha(z2 ? 1.0f : 0.0f).translationY(z2 ? 0.0f : am.M(8.0f)).setDuration(320L).setInterpolator(r63Var).start();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        byte b = 0;
        if (c0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = jh6.M0(2131743409, null);
                ce ceVar = alertDialog$Builder.a;
                ceVar.S = M0;
                ceVar.U = jh6.M0(2131752761, null);
                alertDialog$Builder.j(jh6.M0(2131754201, null), new gi2(this, b));
                alertDialog$Builder.g(jh6.M0(2131747238, null), new gi2(this, (byte) 1));
                showDialog(ceVar);
                return false;
            }
        } else {
            if (this.N != null || c0() || (this.d.d.isEmpty() && this.d.e.isEmpty())) {
                return super.onBackPressed(z);
            }
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = jh6.M0(2131752787, null);
                ce ceVar2 = alertDialog$Builder2.a;
                ceVar2.S = M02;
                ceVar2.U = jh6.M0(2131752788, null);
                alertDialog$Builder2.j(jh6.M0(2131752789, null), new gi2(this, (byte) 2));
                alertDialog$Builder2.g(jh6.M0(2131752564, null), null);
                showDialog(ceVar2);
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        if (!this.T && !this.U) {
            this.T = true;
            h51.a(this.currentAccount).c(new rg2(this, (byte) 24));
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            ji2 ji2Var = this.b;
            if (ji2Var != null) {
                ji2Var.b(getThemedColor(jwb.z6));
                ImageView imageView = this.s;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
