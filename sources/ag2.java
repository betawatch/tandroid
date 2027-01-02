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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ag2 extends e {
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
    public final tf2 J;
    public ded K;
    public npb L;
    public boolean M;
    public bib N;
    public boolean O;
    public boolean P;
    public w8d Q;
    public final LongSparseArray R;
    public int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public vja a;
    public zf2 b;
    public ogf c;
    public jv9 d;
    public FrameLayout e;
    public EditTextBoldCursor f;
    public View h;
    public c6 n;
    public TextView r;
    public ImageView s;
    public t51 w;
    public boolean x;
    public boolean y;

    public ag2() {
        super(null);
        this.I = 0;
        this.J = new tf2(this, (byte) 4);
        bib bibVar = new bib();
        bibVar.reply = true;
        bibVar.read_messages = true;
        bibVar.delete_sent_messages = true;
        bibVar.delete_received_messages = true;
        this.N = bibVar;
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
        this.simpleActionBar.setTitle(md6.M0(2131752726, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new yf2(this, (byte) 0));
        this.a = this.simpleActionBar.D(1, md6.M0(2131745475, null), null, null);
        g0(false);
        FrameLayout frameLayout = new FrameLayout(context);
        new LinearLayout(getParentActivity()).setOrientation(0);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getParentActivity());
        this.f = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 17.0f);
        fwe.D(this.f, eve.B6, null);
        EditTextBoldCursor editTextBoldCursor2 = this.f;
        int i = eve.A6;
        fwe.X(editTextBoldCursor2, i, null);
        this.f.setBackgroundDrawable(null);
        this.f.setMaxLines(1);
        this.f.setLines(1);
        this.f.setPadding(0, 0, 0, 0);
        this.f.setSingleLine(true);
        byte b = 5;
        byte b2 = 3;
        this.f.setGravity((md6.a0 ? 5 : 3) | 48);
        this.f.setInputType(180224);
        this.f.setImeOptions(6);
        this.f.setHint(md6.M0(2131752759, null));
        fwe.v(this.f, i, null);
        this.f.setCursorSize(pm.M(19.0f));
        this.f.setCursorWidth(1.5f);
        this.f.setOnEditorActionListener(new u6(this, (byte) 9));
        this.f.addTextChangedListener(new u(this, (byte) 17));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        frameLayout2.addView(this.f, f2i.d(-1, -1.0f, 48, 21.0f, 15.0f, 21.0f, 15.0f));
        FrameLayout frameLayout3 = this.e;
        int i2 = eve.X5;
        fwe.h(i2, getResourceProvider(), frameLayout3);
        View view = new View(context);
        this.h = view;
        fwe.h(eve.X6, getResourceProvider(), view);
        FrameLayout frameLayout4 = this.e;
        View view2 = this.h;
        float f = 1.0f / pm.p;
        boolean z = md6.a0;
        byte b3 = 21;
        frameLayout4.addView(view2, f2i.d(-1, f, 87, z ? 0 : 21, 0.0f, z ? 21 : 0, 0.0f));
        c6 c6Var = new c6(context, (byte) 8);
        this.n = c6Var;
        fwe.h(i2, getResourceProvider(), c6Var);
        TextView textView = new TextView(context);
        this.r = textView;
        textView.setText(md6.M0(2131752754, null));
        this.r.setTextSize(1, 14.0f);
        TextView textView2 = this.r;
        int i3 = eve.t6;
        fwe.X(textView2, i3, getResourceProvider());
        this.n.addView(this.r, f2i.e(-2, -2, 17));
        this.s = new ImageView(context);
        zf2 zf2Var = new zf2(getThemedColor(i3));
        this.s.setScaleType(ImageView.ScaleType.CENTER);
        this.s.setImageDrawable(zf2Var);
        this.b = zf2Var;
        this.n.addView(this.s, f2i.e(-2, -2, 17));
        this.s.setAlpha(0.0f);
        this.s.setTranslationY(pm.M(8.0f));
        jv9 jv9Var = new jv9(true);
        this.d = jv9Var;
        jv9Var.a = new yhg(this, b3);
        t51 t51Var = new t51(this, new tf2(this, b2));
        this.w = t51Var;
        npb npbVar = this.L;
        t51Var.i(npbVar == null ? null : npbVar.recipients);
        ogf ogfVar = new ogf(this, new i82(this, b), new wf2(this, (byte) 3), null);
        this.c = ogfVar;
        ogfVar.z1();
        this.c.setSectionsDrawBackground(true);
        ogf ogfVar2 = this.c;
        ogfVar2.j3.r = false;
        frameLayout.addView(ogfVar2, f2i.c(-1.0f, -1));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void e0(int i, boolean z, final Runnable runnable) {
        final byte b = 1;
        final byte b2 = 0;
        if (!this.O && i == k0 && z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = md6.M0(2131752730, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = pm.X2(md6.a0(null, null, 2131752731, hif.p(this.Q)));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            alertDialog$Builder.j(md6.M0(2131754237, null), new te(this) { // from class: xf2
                public final /* synthetic */ ag2 b;

                {
                    this.b = this;
                }

                @Override // te
                public final void r(bf bfVar2, int i2) {
                    byte b3 = b2;
                    Runnable runnable2 = runnable;
                    ag2 ag2Var = this.b;
                    switch (b3) {
                        case 0:
                            ag2Var.O = true;
                            runnable2.run();
                            break;
                        default:
                            ag2Var.P = true;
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
        String M02 = md6.M0(2131752730, null);
        bf bfVar2 = alertDialog$Builder2.a;
        bfVar2.V = M02;
        bfVar2.X = pm.X2(md6.a0(null, null, 2131752744, hif.p(this.Q)));
        alertDialog$Builder2.g(md6.M0(2131752532, null), null);
        alertDialog$Builder2.j(md6.M0(2131754237, null), new te(this) { // from class: xf2
            public final /* synthetic */ ag2 b;

            {
                this.b = this;
            }

            @Override // te
            public final void r(bf bfVar22, int i2) {
                byte b3 = b;
                Runnable runnable2 = runnable;
                ag2 ag2Var = this.b;
                switch (b3) {
                    case 0:
                        ag2Var.O = true;
                        runnable2.run();
                        break;
                    default:
                        ag2Var.P = true;
                        runnable2.run();
                        break;
                }
            }
        });
        alertDialog$Builder2.c(-1);
        alertDialog$Builder2.o();
    }

    public final void g0(boolean z) {
        if (this.a == null) {
            return;
        }
        this.a.a(h0(), z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final a89 getListViewForSimpleGlass() {
        return this.c;
    }

    public final boolean h0() {
        t51 t51Var;
        if (this.X) {
            w8d w8dVar = this.Q;
            boolean z = w8dVar != null;
            npb npbVar = this.L;
            if (z == (npbVar != null)) {
                if ((w8dVar == null ? 0L : w8dVar.id) != (npbVar != null ? npbVar.bot_id : 0L) || (w8dVar != null && (!this.N.equals(npbVar.rights) || ((t51Var = this.w) != null && t51Var.g())))) {
                }
            }
            return true;
        }
        return false;
    }

    public final /* synthetic */ void i0(TLObject tLObject) {
        rd7.w1(this.currentAccount).d4((k8d) tLObject, false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(bvb bvbVar, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, w8d w8dVar) {
        e T;
        if (bvbVar != null) {
            this.a.b(false);
            d41.c0(bvbVar);
            return;
        }
        if (dja.b(xfb.a, tLObject)) {
            this.a.b(false);
            dja.u(null, 2131743230, d41.b0(this), null);
            return;
        }
        if (tLObject instanceof k8d) {
            Utilities.d.b(new x92(this, tLObject, (byte) 18));
        }
        int i = iArr[0] + 1;
        iArr[0] = i;
        if (i == arrayList.size()) {
            y41.a(this.currentAccount).b();
            rd7 messagesController = getMessagesController();
            messagesController.n1.clear();
            messagesController.u1.clear();
            finishFragment();
            if (!z || w8dVar == null) {
                if (w8dVar == null || (T = LaunchActivity.T()) == null) {
                    return;
                }
                d41.b0(T).Q(R.raw.contact_check, 36, md6.a0(null, null, 2131752727, hif.r(w8dVar))).j();
                return;
            }
            e T2 = LaunchActivity.T();
            if (T2 != null) {
                d41.b0(T2).Q(R.raw.contact_check, 36, md6.a0(null, null, 2131752760, hif.r(w8dVar))).j();
            }
        }
    }

    public final void k0(zef zefVar, final View view) {
        if (!zefVar.g || this.w.h(zefVar)) {
            return;
        }
        int i = zefVar.d;
        final byte b = 1;
        if (i == -1) {
            t51 t51Var = this.w;
            this.M = true;
            t51Var.h = true;
            this.c.j3.O(true);
            g0(true);
            return;
        }
        final byte b2 = 0;
        if (i == Y) {
            t51 t51Var2 = this.w;
            this.M = false;
            t51Var2.h = false;
            this.c.j3.O(true);
            g0(true);
            return;
        }
        if (i == Z) {
            this.Q = null;
            this.c.j3.O(true);
            g0(true);
            return;
        }
        if (zefVar.a == 13) {
            w8d w8dVar = (w8d) this.R.get(zefVar.y);
            if (w8dVar != null) {
                if (w8dVar.bot_business) {
                    this.Q = w8dVar;
                    pm.x1(this.f);
                    this.c.j3.O(true);
                    g0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.resourceProvider, getParentActivity());
                String M0 = md6.M0(2131752752, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = pm.X2(md6.M0(2131752753, null));
                alertDialog$Builder.j(md6.M0(2131747363, null), null);
                showDialog(bfVar);
                return;
            }
            return;
        }
        if (i == a0) {
            boolean z = !this.T;
            this.T = z;
            ((zre) view).setChecked(z);
            this.c.j3.O(true);
            return;
        }
        if (i == b0) {
            int i2 = -this.S;
            this.S = i2;
            pm.F3(i2, view, null);
            return;
        }
        if (i == c0) {
            bib bibVar = this.N;
            boolean z2 = !bibVar.reply;
            bibVar.reply = z2;
            ((gg2) view).c(z2, true);
            this.c.j3.O(true);
            g0(true);
            return;
        }
        if (i == d0) {
            bib bibVar2 = this.N;
            boolean z3 = !bibVar2.read_messages;
            bibVar2.read_messages = z3;
            ((gg2) view).c(z3, true);
            this.c.j3.O(true);
            g0(true);
            return;
        }
        if (i == e0) {
            bib bibVar3 = this.N;
            boolean z4 = !bibVar3.delete_sent_messages;
            bibVar3.delete_sent_messages = z4;
            ((gg2) view).c(z4, true);
            this.c.j3.O(true);
            g0(true);
            return;
        }
        if (i == f0) {
            bib bibVar4 = this.N;
            boolean z5 = !bibVar4.delete_received_messages;
            bibVar4.delete_received_messages = z5;
            ((gg2) view).c(z5, true);
            this.c.j3.O(true);
            g0(true);
            return;
        }
        if (i == g0) {
            boolean z6 = !this.U;
            this.U = z6;
            ((zre) view).setChecked(z6);
            this.c.j3.O(true);
            return;
        }
        if (i == h0) {
            bib bibVar5 = this.N;
            boolean z7 = !bibVar5.edit_name;
            bibVar5.edit_name = z7;
            ((gg2) view).c(z7, true);
            this.c.j3.O(true);
            g0(true);
            return;
        }
        if (i == i0) {
            bib bibVar6 = this.N;
            boolean z8 = !bibVar6.edit_bio;
            bibVar6.edit_bio = z8;
            ((gg2) view).c(z8, true);
            this.c.j3.O(true);
            g0(true);
            return;
        }
        if (i == j0) {
            bib bibVar7 = this.N;
            boolean z9 = !bibVar7.edit_profile_photo;
            bibVar7.edit_profile_photo = z9;
            ((gg2) view).c(z9, true);
            this.c.j3.O(true);
            g0(true);
            return;
        }
        if (i == k0) {
            final byte b3 = 5;
            e0(i, !this.N.edit_username, new Runnable(this) { // from class: sf2
                public final /* synthetic */ ag2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b3;
                    View view2 = view;
                    ag2 ag2Var = this.b;
                    ag2Var.getClass();
                    switch (b4) {
                        case 0:
                            bib bibVar8 = ag2Var.N;
                            boolean z10 = !bibVar8.view_gifts;
                            bibVar8.view_gifts = z10;
                            ((gg2) view2).c(z10, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 1:
                            bib bibVar9 = ag2Var.N;
                            boolean z11 = !bibVar9.sell_gifts;
                            bibVar9.sell_gifts = z11;
                            ((gg2) view2).c(z11, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 2:
                            bib bibVar10 = ag2Var.N;
                            boolean z12 = !bibVar10.change_gift_settings;
                            bibVar10.change_gift_settings = z12;
                            ((gg2) view2).c(z12, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 3:
                            bib bibVar11 = ag2Var.N;
                            boolean z13 = !bibVar11.transfer_and_upgrade_gifts;
                            bibVar11.transfer_and_upgrade_gifts = z13;
                            ((gg2) view2).c(z13, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 4:
                            bib bibVar12 = ag2Var.N;
                            boolean z14 = !bibVar12.transfer_stars;
                            bibVar12.transfer_stars = z14;
                            ((gg2) view2).c(z14, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        default:
                            bib bibVar13 = ag2Var.N;
                            boolean z15 = !bibVar13.edit_username;
                            bibVar13.edit_username = z15;
                            ((gg2) view2).c(z15, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == l0) {
            boolean z10 = !this.V;
            this.V = z10;
            ((zre) view).setChecked(z10);
            this.c.j3.O(true);
            return;
        }
        if (i == m0) {
            e0(i, !this.N.view_gifts, new Runnable(this) { // from class: sf2
                public final /* synthetic */ ag2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b2;
                    View view2 = view;
                    ag2 ag2Var = this.b;
                    ag2Var.getClass();
                    switch (b4) {
                        case 0:
                            bib bibVar8 = ag2Var.N;
                            boolean z102 = !bibVar8.view_gifts;
                            bibVar8.view_gifts = z102;
                            ((gg2) view2).c(z102, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 1:
                            bib bibVar9 = ag2Var.N;
                            boolean z11 = !bibVar9.sell_gifts;
                            bibVar9.sell_gifts = z11;
                            ((gg2) view2).c(z11, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 2:
                            bib bibVar10 = ag2Var.N;
                            boolean z12 = !bibVar10.change_gift_settings;
                            bibVar10.change_gift_settings = z12;
                            ((gg2) view2).c(z12, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 3:
                            bib bibVar11 = ag2Var.N;
                            boolean z13 = !bibVar11.transfer_and_upgrade_gifts;
                            bibVar11.transfer_and_upgrade_gifts = z13;
                            ((gg2) view2).c(z13, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 4:
                            bib bibVar12 = ag2Var.N;
                            boolean z14 = !bibVar12.transfer_stars;
                            bibVar12.transfer_stars = z14;
                            ((gg2) view2).c(z14, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        default:
                            bib bibVar13 = ag2Var.N;
                            boolean z15 = !bibVar13.edit_username;
                            bibVar13.edit_username = z15;
                            ((gg2) view2).c(z15, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == n0) {
            e0(i, !this.N.sell_gifts, new Runnable(this) { // from class: sf2
                public final /* synthetic */ ag2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = b;
                    View view2 = view;
                    ag2 ag2Var = this.b;
                    ag2Var.getClass();
                    switch (b4) {
                        case 0:
                            bib bibVar8 = ag2Var.N;
                            boolean z102 = !bibVar8.view_gifts;
                            bibVar8.view_gifts = z102;
                            ((gg2) view2).c(z102, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 1:
                            bib bibVar9 = ag2Var.N;
                            boolean z11 = !bibVar9.sell_gifts;
                            bibVar9.sell_gifts = z11;
                            ((gg2) view2).c(z11, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 2:
                            bib bibVar10 = ag2Var.N;
                            boolean z12 = !bibVar10.change_gift_settings;
                            bibVar10.change_gift_settings = z12;
                            ((gg2) view2).c(z12, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 3:
                            bib bibVar11 = ag2Var.N;
                            boolean z13 = !bibVar11.transfer_and_upgrade_gifts;
                            bibVar11.transfer_and_upgrade_gifts = z13;
                            ((gg2) view2).c(z13, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 4:
                            bib bibVar12 = ag2Var.N;
                            boolean z14 = !bibVar12.transfer_stars;
                            bibVar12.transfer_stars = z14;
                            ((gg2) view2).c(z14, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        default:
                            bib bibVar13 = ag2Var.N;
                            boolean z15 = !bibVar13.edit_username;
                            bibVar13.edit_username = z15;
                            ((gg2) view2).c(z15, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == o0) {
            final byte b4 = 2;
            e0(i, !this.N.change_gift_settings, new Runnable(this) { // from class: sf2
                public final /* synthetic */ ag2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b4;
                    View view2 = view;
                    ag2 ag2Var = this.b;
                    ag2Var.getClass();
                    switch (b42) {
                        case 0:
                            bib bibVar8 = ag2Var.N;
                            boolean z102 = !bibVar8.view_gifts;
                            bibVar8.view_gifts = z102;
                            ((gg2) view2).c(z102, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 1:
                            bib bibVar9 = ag2Var.N;
                            boolean z11 = !bibVar9.sell_gifts;
                            bibVar9.sell_gifts = z11;
                            ((gg2) view2).c(z11, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 2:
                            bib bibVar10 = ag2Var.N;
                            boolean z12 = !bibVar10.change_gift_settings;
                            bibVar10.change_gift_settings = z12;
                            ((gg2) view2).c(z12, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 3:
                            bib bibVar11 = ag2Var.N;
                            boolean z13 = !bibVar11.transfer_and_upgrade_gifts;
                            bibVar11.transfer_and_upgrade_gifts = z13;
                            ((gg2) view2).c(z13, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 4:
                            bib bibVar12 = ag2Var.N;
                            boolean z14 = !bibVar12.transfer_stars;
                            bibVar12.transfer_stars = z14;
                            ((gg2) view2).c(z14, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        default:
                            bib bibVar13 = ag2Var.N;
                            boolean z15 = !bibVar13.edit_username;
                            bibVar13.edit_username = z15;
                            ((gg2) view2).c(z15, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                    }
                }
            });
            return;
        }
        if (i == p0) {
            final byte b5 = 3;
            e0(i, !this.N.transfer_and_upgrade_gifts, new Runnable(this) { // from class: sf2
                public final /* synthetic */ ag2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b5;
                    View view2 = view;
                    ag2 ag2Var = this.b;
                    ag2Var.getClass();
                    switch (b42) {
                        case 0:
                            bib bibVar8 = ag2Var.N;
                            boolean z102 = !bibVar8.view_gifts;
                            bibVar8.view_gifts = z102;
                            ((gg2) view2).c(z102, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 1:
                            bib bibVar9 = ag2Var.N;
                            boolean z11 = !bibVar9.sell_gifts;
                            bibVar9.sell_gifts = z11;
                            ((gg2) view2).c(z11, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 2:
                            bib bibVar10 = ag2Var.N;
                            boolean z12 = !bibVar10.change_gift_settings;
                            bibVar10.change_gift_settings = z12;
                            ((gg2) view2).c(z12, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 3:
                            bib bibVar11 = ag2Var.N;
                            boolean z13 = !bibVar11.transfer_and_upgrade_gifts;
                            bibVar11.transfer_and_upgrade_gifts = z13;
                            ((gg2) view2).c(z13, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 4:
                            bib bibVar12 = ag2Var.N;
                            boolean z14 = !bibVar12.transfer_stars;
                            bibVar12.transfer_stars = z14;
                            ((gg2) view2).c(z14, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        default:
                            bib bibVar13 = ag2Var.N;
                            boolean z15 = !bibVar13.edit_username;
                            bibVar13.edit_username = z15;
                            ((gg2) view2).c(z15, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                    }
                }
            });
        } else if (i == q0) {
            final byte b6 = 4;
            e0(i, !this.N.transfer_stars, new Runnable(this) { // from class: sf2
                public final /* synthetic */ ag2 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b6;
                    View view2 = view;
                    ag2 ag2Var = this.b;
                    ag2Var.getClass();
                    switch (b42) {
                        case 0:
                            bib bibVar8 = ag2Var.N;
                            boolean z102 = !bibVar8.view_gifts;
                            bibVar8.view_gifts = z102;
                            ((gg2) view2).c(z102, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 1:
                            bib bibVar9 = ag2Var.N;
                            boolean z11 = !bibVar9.sell_gifts;
                            bibVar9.sell_gifts = z11;
                            ((gg2) view2).c(z11, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 2:
                            bib bibVar10 = ag2Var.N;
                            boolean z12 = !bibVar10.change_gift_settings;
                            bibVar10.change_gift_settings = z12;
                            ((gg2) view2).c(z12, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 3:
                            bib bibVar11 = ag2Var.N;
                            boolean z13 = !bibVar11.transfer_and_upgrade_gifts;
                            bibVar11.transfer_and_upgrade_gifts = z13;
                            ((gg2) view2).c(z13, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        case 4:
                            bib bibVar12 = ag2Var.N;
                            boolean z14 = !bibVar12.transfer_stars;
                            bibVar12.transfer_stars = z14;
                            ((gg2) view2).c(z14, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                        default:
                            bib bibVar13 = ag2Var.N;
                            boolean z15 = !bibVar13.edit_username;
                            bibVar13.edit_username = z15;
                            ((gg2) view2).c(z15, true);
                            ag2Var.c.j3.O(true);
                            ag2Var.g0(true);
                            break;
                    }
                }
            });
        } else if (i == r0) {
            e0(i, !this.N.manage_stories, new tf2(this, b2));
        }
    }

    public final void l0() {
        w8d w8dVar;
        npb npbVar;
        if (this.a.y.f) {
            return;
        }
        if (!h0()) {
            finishFragment();
            return;
        }
        if (this.w.k(this.c)) {
            w8d w8dVar2 = this.Q;
            boolean z = w8dVar2 != null && ((npbVar = this.L) == null || npbVar.bot_id != w8dVar2.id);
            ArrayList arrayList = new ArrayList();
            npb npbVar2 = this.L;
            if (npbVar2 != null && ((w8dVar = this.Q) == null || npbVar2.bot_id != w8dVar.id)) {
                hzd hzdVar = new hzd();
                hzdVar.deleted = true;
                hzdVar.bot = getMessagesController().s1(this.L.bot_id);
                hzdVar.recipients = new cyb();
                arrayList.add(hzdVar);
            }
            if (this.Q != null) {
                hzd hzdVar2 = new hzd();
                hzdVar2.deleted = false;
                hzdVar2.rights = this.N;
                hzdVar2.bot = getMessagesController().u1(this.Q);
                hzdVar2.recipients = this.w.b();
                arrayList.add(hzdVar2);
                npb npbVar3 = this.L;
                if (npbVar3 != null) {
                    npbVar3.bot_id = this.Q.id;
                    npbVar3.recipients = this.w.c();
                    this.L.rights = this.N;
                }
            }
            if (arrayList.isEmpty()) {
                finishFragment();
                return;
            }
            int[] iArr = {0};
            for (int i = 0; i < arrayList.size(); i++) {
                getConnectionsManager().sendRequest((TLMethod) arrayList.get(i), new uf2((Object) this, (Object) iArr, (Object) arrayList, z, (Object) w8dVar2, (byte) 0));
            }
        }
    }

    public final void m0() {
        boolean z = this.x;
        boolean e = this.d.e();
        boolean z2 = true;
        LongSparseArray longSparseArray = this.R;
        if (z != (e || this.y || longSparseArray.size() > 0)) {
            if (!this.d.e() && !this.y && longSparseArray.size() <= 0) {
                z2 = false;
            }
            this.x = z2;
            ViewPropertyAnimator duration = this.r.animate().alpha(z2 ? 0.0f : 1.0f).translationY(z2 ? -pm.M(8.0f) : 0.0f).setDuration(320L);
            q33 q33Var = q33.h;
            duration.setInterpolator(q33Var).start();
            this.s.animate().alpha(z2 ? 1.0f : 0.0f).translationY(z2 ? 0.0f : pm.M(8.0f)).setDuration(320L).setInterpolator(q33Var).start();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (h0()) {
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = md6.M0(2131743186, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = md6.M0(2131752729, null);
                alertDialog$Builder.j(md6.M0(2131754169, null), new wf2(this, (byte) 0));
                alertDialog$Builder.g(md6.M0(2131747112, null), new wf2(this, (byte) 1));
                showDialog(bfVar);
                return false;
            }
        } else {
            if (this.Q != null || h0() || (this.d.d.isEmpty() && this.d.e.isEmpty())) {
                return super.onBackPressed(z);
            }
            if (z) {
                AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(getParentActivity());
                String M02 = md6.M0(2131752755, null);
                bf bfVar2 = alertDialog$Builder2.a;
                bfVar2.V = M02;
                bfVar2.X = md6.M0(2131752756, null);
                alertDialog$Builder2.j(md6.M0(2131752757, null), new wf2(this, (byte) 2));
                alertDialog$Builder2.g(md6.M0(2131752532, null), null);
                showDialog(bfVar2);
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        if (!this.W && !this.X) {
            this.W = true;
            y41.a(this.currentAccount).c(new fe2(this, (byte) 24));
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            zf2 zf2Var = this.b;
            if (zf2Var != null) {
                zf2Var.b(getThemedColor(eve.t6));
                ImageView imageView = this.s;
                if (imageView != null) {
                    imageView.invalidate();
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
