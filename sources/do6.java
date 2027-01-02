// default package

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class do6 extends e implements tga, ql4, fq7 {
    public boolean H;
    public boolean I;
    public int J;
    public c8 K;
    public c8 L;
    public c8 M;
    public el6 N;
    public final r25[] O;
    public int P;
    public FrameLayout Q;
    public e61 R;
    public wn0 S;
    public View T;
    public xa7 U;
    public co6 V;
    public int W;
    public String X;
    public int Y;
    public int a;
    public sga b;
    public nlb c;
    public x8d d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public zja s;
    public SparseArray w;
    public c8 x;
    public c8 y;

    public do6(Bundle bundle, sga sgaVar) {
        super(bundle);
        this.H = true;
        this.I = true;
        this.J = -12;
        this.O = new r25[2];
        this.P = -1;
        this.b = sgaVar;
    }

    @Override // ql4
    public final List H() {
        Activity parentActivity = getParentActivity();
        lp3 lp3Var = bca.m;
        return Arrays.asList(new pl4((parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false) ? "Disable" : "Enable").concat(" shape detector learning debug"), new ao6(this, (byte) 1)));
    }

    @Override // tga
    public final void X() {
        sga sgaVar;
        co6 co6Var = this.V;
        if (co6Var != null && (sgaVar = this.b) != null) {
            co6Var.setNewMediaCounts(sgaVar.c);
        }
        l0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (this.V.B0()) {
            return super.canBeginSlide();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        wh0 wh0Var;
        int i;
        setHasOwnBackground(true);
        final byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new ye0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new kn5(this, (byte) 10));
        ks5 ks5Var = new ks5((byte) 7, context, this);
        this.fragmentView = ks5Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().J1().b && getMessagesController().J1().e()) {
            this.W = 11;
        }
        wh0 baseSimpleGlass = getBaseSimpleGlass();
        co6 co6Var = new co6(this, context, this.e, this.b, this.c, this.d, this.W, this, new ya3((Object) this, (byte) 25), getResourceProvider(), baseSimpleGlass.c);
        this.V = co6Var;
        co6Var.setOnTopPanelShiftChanged(new ao6(this, b));
        this.V.z0.setOpen(true);
        this.V.setPinnedToTop(true);
        ks5Var.addView(this.V, f2i.c(-1.0f, -1));
        final byte b2 = 3;
        if (j0()) {
            zja a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(md6.M0(2131754834, null));
            this.s.Z(false, false);
            c8 e = this.s.e(8, R.drawable.msg_zoomin, md6.M0(2131748256, null));
            this.L = e;
            e.setOnClickListener(new View.OnClickListener(this) { // from class: bo6
                public final /* synthetic */ do6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g3b g3bVar;
                    g3b g3bVar2;
                    g3b g3bVar3;
                    g3b g3bVar4;
                    int i2;
                    byte b3 = b;
                    yx0 yx0Var = yx0.H;
                    do6 do6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean V1 = do6Var.V.V1(null, null);
                            if (V1 != null) {
                                do6Var.n0(true, V1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean W1 = do6Var.V.W1(null, null);
                            if (W1 != null) {
                                do6Var.n0(W1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = do6Var.H;
                            if (z && !do6Var.I) {
                                yx0Var.a();
                                c8 c8Var = do6Var.x;
                                int i3 = -do6Var.J;
                                do6Var.J = i3;
                                pm.F3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = do6Var.x;
                                boolean z2 = !z;
                                do6Var.H = z2;
                                c8Var2.setChecked(z2);
                                co6 co6Var2 = do6Var.V;
                                boolean z3 = do6Var.H;
                                boolean z4 = do6Var.I;
                                vfa vfaVar = co6Var2.S;
                                if (vfaVar != null && (g3bVar2 = vfaVar.s) != null) {
                                    g3bVar2.n = z3;
                                    g3bVar2.o = z4;
                                    g3bVar2.d(true);
                                }
                                vfa vfaVar2 = co6Var2.T;
                                if (vfaVar2 != null && (g3bVar = vfaVar2.s) != null) {
                                    g3bVar.n = z3;
                                    g3bVar.o = z4;
                                    g3bVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = do6Var.I;
                            if (z5 && !do6Var.H) {
                                yx0Var.a();
                                c8 c8Var3 = do6Var.y;
                                int i4 = -do6Var.J;
                                do6Var.J = i4;
                                pm.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = do6Var.y;
                                boolean z6 = !z5;
                                do6Var.I = z6;
                                c8Var4.setChecked(z6);
                                co6 co6Var3 = do6Var.V;
                                boolean z7 = do6Var.H;
                                boolean z8 = do6Var.I;
                                vfa vfaVar3 = co6Var3.S;
                                if (vfaVar3 != null && (g3bVar4 = vfaVar3.s) != null) {
                                    g3bVar4.n = z7;
                                    g3bVar4.o = z8;
                                    g3bVar4.d(true);
                                }
                                vfa vfaVar4 = co6Var3.T;
                                if (vfaVar4 != null && (g3bVar3 = vfaVar4.s) != null) {
                                    g3bVar3.n = z7;
                                    g3bVar3.o = z8;
                                    g3bVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            do6 do6Var2 = this.b;
                            xa7 xa7Var = do6Var2.U;
                            if (xa7Var != null) {
                                xa7Var.run();
                                do6Var2.U = null;
                            }
                            w31.e();
                            boolean z9 = do6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (do6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < do6Var2.w.size(); i5++) {
                                    i0d i0dVar = ((n57) do6Var2.w.valueAt(i5)).l;
                                    if (i0dVar != null) {
                                        arrayList.add(i0dVar);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            do6Var2.V.E(false);
                            if (z9) {
                                do6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    i0d i0dVar2 = (i0d) arrayList.get(i6);
                                    zArr[i6] = i0dVar2.pinned;
                                    i0dVar2.pinned = z9;
                                }
                                do6Var2.getMessagesController().S1().q0(do6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                do6Var2.U = new xa7(do6Var2, arrayList, z9, (byte) 29);
                                x95 x95Var = new x95(do6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? d41.b0(do6Var2).L(R.raw.contact_check, md6.G(i2, "StorySavedTitle", new Object[0]), md6.M0(2131743845, null), md6.M0(2131743238, null), x95Var).j() : d41.b0(do6Var2).J(R.raw.chats_archived, md6.G(i2, "StoryArchived", new Object[0]), md6.M0(2131743238, null), 5000, false, x95Var).j()).w = new hh6(do6Var2, zArr2, (byte) 15);
                                break;
                            }
                            break;
                    }
                }
            });
            c8 e2 = this.s.e(9, R.drawable.msg_zoomout, md6.M0(2131748255, null));
            this.M = e2;
            e2.setOnClickListener(new View.OnClickListener(this) { // from class: bo6
                public final /* synthetic */ do6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g3b g3bVar;
                    g3b g3bVar2;
                    g3b g3bVar3;
                    g3b g3bVar4;
                    int i2;
                    byte b3 = r2;
                    yx0 yx0Var = yx0.H;
                    do6 do6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean V1 = do6Var.V.V1(null, null);
                            if (V1 != null) {
                                do6Var.n0(true, V1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean W1 = do6Var.V.W1(null, null);
                            if (W1 != null) {
                                do6Var.n0(W1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = do6Var.H;
                            if (z && !do6Var.I) {
                                yx0Var.a();
                                c8 c8Var = do6Var.x;
                                int i3 = -do6Var.J;
                                do6Var.J = i3;
                                pm.F3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = do6Var.x;
                                boolean z2 = !z;
                                do6Var.H = z2;
                                c8Var2.setChecked(z2);
                                co6 co6Var2 = do6Var.V;
                                boolean z3 = do6Var.H;
                                boolean z4 = do6Var.I;
                                vfa vfaVar = co6Var2.S;
                                if (vfaVar != null && (g3bVar2 = vfaVar.s) != null) {
                                    g3bVar2.n = z3;
                                    g3bVar2.o = z4;
                                    g3bVar2.d(true);
                                }
                                vfa vfaVar2 = co6Var2.T;
                                if (vfaVar2 != null && (g3bVar = vfaVar2.s) != null) {
                                    g3bVar.n = z3;
                                    g3bVar.o = z4;
                                    g3bVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = do6Var.I;
                            if (z5 && !do6Var.H) {
                                yx0Var.a();
                                c8 c8Var3 = do6Var.y;
                                int i4 = -do6Var.J;
                                do6Var.J = i4;
                                pm.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = do6Var.y;
                                boolean z6 = !z5;
                                do6Var.I = z6;
                                c8Var4.setChecked(z6);
                                co6 co6Var3 = do6Var.V;
                                boolean z7 = do6Var.H;
                                boolean z8 = do6Var.I;
                                vfa vfaVar3 = co6Var3.S;
                                if (vfaVar3 != null && (g3bVar4 = vfaVar3.s) != null) {
                                    g3bVar4.n = z7;
                                    g3bVar4.o = z8;
                                    g3bVar4.d(true);
                                }
                                vfa vfaVar4 = co6Var3.T;
                                if (vfaVar4 != null && (g3bVar3 = vfaVar4.s) != null) {
                                    g3bVar3.n = z7;
                                    g3bVar3.o = z8;
                                    g3bVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            do6 do6Var2 = this.b;
                            xa7 xa7Var = do6Var2.U;
                            if (xa7Var != null) {
                                xa7Var.run();
                                do6Var2.U = null;
                            }
                            w31.e();
                            boolean z9 = do6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (do6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < do6Var2.w.size(); i5++) {
                                    i0d i0dVar = ((n57) do6Var2.w.valueAt(i5)).l;
                                    if (i0dVar != null) {
                                        arrayList.add(i0dVar);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            do6Var2.V.E(false);
                            if (z9) {
                                do6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    i0d i0dVar2 = (i0d) arrayList.get(i6);
                                    zArr[i6] = i0dVar2.pinned;
                                    i0dVar2.pinned = z9;
                                }
                                do6Var2.getMessagesController().S1().q0(do6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                do6Var2.U = new xa7(do6Var2, arrayList, z9, (byte) 29);
                                x95 x95Var = new x95(do6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? d41.b0(do6Var2).L(R.raw.contact_check, md6.G(i2, "StorySavedTitle", new Object[0]), md6.M0(2131743845, null), md6.M0(2131743238, null), x95Var).j() : d41.b0(do6Var2).J(R.raw.chats_archived, md6.G(i2, "StoryArchived", new Object[0]), md6.M0(2131743238, null), 5000, false, x95Var).j()).w = new hh6(do6Var2, zArr2, (byte) 15);
                                break;
                            }
                            break;
                    }
                }
            });
            c8 e3 = this.s.e(10, R.drawable.msg_calendar2, md6.M0(2131752585, null));
            this.K = e3;
            e3.setEnabled(false);
            this.K.setAlpha(0.5f);
            this.s.a(-1);
            zja zjaVar = this.s;
            c8 d = zjaVar.d(6, 0, null, md6.M0(2131748259, null), true, true, zjaVar.q0);
            this.x = d;
            d.setChecked(this.H);
            final byte b3 = 2;
            this.x.setOnClickListener(new View.OnClickListener(this) { // from class: bo6
                public final /* synthetic */ do6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g3b g3bVar;
                    g3b g3bVar2;
                    g3b g3bVar3;
                    g3b g3bVar4;
                    int i2;
                    byte b32 = b3;
                    yx0 yx0Var = yx0.H;
                    do6 do6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean V1 = do6Var.V.V1(null, null);
                            if (V1 != null) {
                                do6Var.n0(true, V1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean W1 = do6Var.V.W1(null, null);
                            if (W1 != null) {
                                do6Var.n0(W1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = do6Var.H;
                            if (z && !do6Var.I) {
                                yx0Var.a();
                                c8 c8Var = do6Var.x;
                                int i3 = -do6Var.J;
                                do6Var.J = i3;
                                pm.F3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = do6Var.x;
                                boolean z2 = !z;
                                do6Var.H = z2;
                                c8Var2.setChecked(z2);
                                co6 co6Var2 = do6Var.V;
                                boolean z3 = do6Var.H;
                                boolean z4 = do6Var.I;
                                vfa vfaVar = co6Var2.S;
                                if (vfaVar != null && (g3bVar2 = vfaVar.s) != null) {
                                    g3bVar2.n = z3;
                                    g3bVar2.o = z4;
                                    g3bVar2.d(true);
                                }
                                vfa vfaVar2 = co6Var2.T;
                                if (vfaVar2 != null && (g3bVar = vfaVar2.s) != null) {
                                    g3bVar.n = z3;
                                    g3bVar.o = z4;
                                    g3bVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = do6Var.I;
                            if (z5 && !do6Var.H) {
                                yx0Var.a();
                                c8 c8Var3 = do6Var.y;
                                int i4 = -do6Var.J;
                                do6Var.J = i4;
                                pm.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = do6Var.y;
                                boolean z6 = !z5;
                                do6Var.I = z6;
                                c8Var4.setChecked(z6);
                                co6 co6Var3 = do6Var.V;
                                boolean z7 = do6Var.H;
                                boolean z8 = do6Var.I;
                                vfa vfaVar3 = co6Var3.S;
                                if (vfaVar3 != null && (g3bVar4 = vfaVar3.s) != null) {
                                    g3bVar4.n = z7;
                                    g3bVar4.o = z8;
                                    g3bVar4.d(true);
                                }
                                vfa vfaVar4 = co6Var3.T;
                                if (vfaVar4 != null && (g3bVar3 = vfaVar4.s) != null) {
                                    g3bVar3.n = z7;
                                    g3bVar3.o = z8;
                                    g3bVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            do6 do6Var2 = this.b;
                            xa7 xa7Var = do6Var2.U;
                            if (xa7Var != null) {
                                xa7Var.run();
                                do6Var2.U = null;
                            }
                            w31.e();
                            boolean z9 = do6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (do6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < do6Var2.w.size(); i5++) {
                                    i0d i0dVar = ((n57) do6Var2.w.valueAt(i5)).l;
                                    if (i0dVar != null) {
                                        arrayList.add(i0dVar);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            do6Var2.V.E(false);
                            if (z9) {
                                do6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    i0d i0dVar2 = (i0d) arrayList.get(i6);
                                    zArr[i6] = i0dVar2.pinned;
                                    i0dVar2.pinned = z9;
                                }
                                do6Var2.getMessagesController().S1().q0(do6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                do6Var2.U = new xa7(do6Var2, arrayList, z9, (byte) 29);
                                x95 x95Var = new x95(do6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? d41.b0(do6Var2).L(R.raw.contact_check, md6.G(i2, "StorySavedTitle", new Object[0]), md6.M0(2131743845, null), md6.M0(2131743238, null), x95Var).j() : d41.b0(do6Var2).J(R.raw.chats_archived, md6.G(i2, "StoryArchived", new Object[0]), md6.M0(2131743238, null), 5000, false, x95Var).j()).w = new hh6(do6Var2, zArr2, (byte) 15);
                                break;
                            }
                            break;
                    }
                }
            });
            zja zjaVar2 = this.s;
            c8 d2 = zjaVar2.d(7, 0, null, md6.M0(2131748258, null), true, true, zjaVar2.q0);
            this.y = d2;
            d2.setChecked(this.I);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: bo6
                public final /* synthetic */ do6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g3b g3bVar;
                    g3b g3bVar2;
                    g3b g3bVar3;
                    g3b g3bVar4;
                    int i2;
                    byte b32 = b2;
                    yx0 yx0Var = yx0.H;
                    do6 do6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean V1 = do6Var.V.V1(null, null);
                            if (V1 != null) {
                                do6Var.n0(true, V1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean W1 = do6Var.V.W1(null, null);
                            if (W1 != null) {
                                do6Var.n0(W1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = do6Var.H;
                            if (z && !do6Var.I) {
                                yx0Var.a();
                                c8 c8Var = do6Var.x;
                                int i3 = -do6Var.J;
                                do6Var.J = i3;
                                pm.F3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = do6Var.x;
                                boolean z2 = !z;
                                do6Var.H = z2;
                                c8Var2.setChecked(z2);
                                co6 co6Var2 = do6Var.V;
                                boolean z3 = do6Var.H;
                                boolean z4 = do6Var.I;
                                vfa vfaVar = co6Var2.S;
                                if (vfaVar != null && (g3bVar2 = vfaVar.s) != null) {
                                    g3bVar2.n = z3;
                                    g3bVar2.o = z4;
                                    g3bVar2.d(true);
                                }
                                vfa vfaVar2 = co6Var2.T;
                                if (vfaVar2 != null && (g3bVar = vfaVar2.s) != null) {
                                    g3bVar.n = z3;
                                    g3bVar.o = z4;
                                    g3bVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = do6Var.I;
                            if (z5 && !do6Var.H) {
                                yx0Var.a();
                                c8 c8Var3 = do6Var.y;
                                int i4 = -do6Var.J;
                                do6Var.J = i4;
                                pm.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = do6Var.y;
                                boolean z6 = !z5;
                                do6Var.I = z6;
                                c8Var4.setChecked(z6);
                                co6 co6Var3 = do6Var.V;
                                boolean z7 = do6Var.H;
                                boolean z8 = do6Var.I;
                                vfa vfaVar3 = co6Var3.S;
                                if (vfaVar3 != null && (g3bVar4 = vfaVar3.s) != null) {
                                    g3bVar4.n = z7;
                                    g3bVar4.o = z8;
                                    g3bVar4.d(true);
                                }
                                vfa vfaVar4 = co6Var3.T;
                                if (vfaVar4 != null && (g3bVar3 = vfaVar4.s) != null) {
                                    g3bVar3.n = z7;
                                    g3bVar3.o = z8;
                                    g3bVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            do6 do6Var2 = this.b;
                            xa7 xa7Var = do6Var2.U;
                            if (xa7Var != null) {
                                xa7Var.run();
                                do6Var2.U = null;
                            }
                            w31.e();
                            boolean z9 = do6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (do6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < do6Var2.w.size(); i5++) {
                                    i0d i0dVar = ((n57) do6Var2.w.valueAt(i5)).l;
                                    if (i0dVar != null) {
                                        arrayList.add(i0dVar);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            do6Var2.V.E(false);
                            if (z9) {
                                do6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    i0d i0dVar2 = (i0d) arrayList.get(i6);
                                    zArr[i6] = i0dVar2.pinned;
                                    i0dVar2.pinned = z9;
                                }
                                do6Var2.getMessagesController().S1().q0(do6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                do6Var2.U = new xa7(do6Var2, arrayList, z9, (byte) 29);
                                x95 x95Var = new x95(do6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? d41.b0(do6Var2).L(R.raw.contact_check, md6.G(i2, "StorySavedTitle", new Object[0]), md6.M0(2131743845, null), md6.M0(2131743238, null), x95Var).j() : d41.b0(do6Var2).J(R.raw.chats_archived, md6.G(i2, "StoryArchived", new Object[0]), md6.M0(2131743238, null), 5000, false, x95Var).j()).w = new hh6(do6Var2, zArr2, (byte) 15);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        int i2 = this.a;
        r25[] r25VarArr = this.O;
        if (i2 == 1) {
            el6 el6Var = new el6(context, getResourceProvider());
            this.N = el6Var;
            el6Var.setClipChildren(false);
            this.N.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
            r25VarArr[0] = r25.c(context, getResourceProvider(), q25.V, 2131746182);
            r25VarArr[1] = r25.c(context, getResourceProvider(), q25.W, 2131746158);
            for (int i3 = 0; i3 < r25VarArr.length; i3++) {
                r25VarArr[i3].setOnClickListener(new v0(this, i3, (byte) 12));
                this.N.addView(r25VarArr[i3]);
                this.N.j(r25VarArr[i3], true, false);
            }
            wh0Var = baseSimpleGlass;
            zm0 c = wh0Var.c.c(this.N, n3h.g(getResourceProvider()), false);
            qm8.s(c, pm.M(28.0f), 7.666f);
            this.N.setBackground(c);
            ks5Var.addView(this.N, f2i.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.Q = frameLayout;
            frameLayout.setPadding(pm.M(16.0f), pm.M(8.0f), pm.M(16.0f), pm.M(8.0f));
            e61 e61Var = new e61(getResourceProvider(), context, true);
            this.R = e61Var;
            e61Var.i(md6.M0(2131745438, null), false, true);
            this.R.setShowZero(true);
            this.R.c(0, false);
            this.R.setEnabled(false);
            final byte b4 = 4;
            this.R.setOnClickListener(new View.OnClickListener(this) { // from class: bo6
                public final /* synthetic */ do6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g3b g3bVar;
                    g3b g3bVar2;
                    g3b g3bVar3;
                    g3b g3bVar4;
                    int i22;
                    byte b32 = b4;
                    yx0 yx0Var = yx0.H;
                    do6 do6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean V1 = do6Var.V.V1(null, null);
                            if (V1 != null) {
                                do6Var.n0(true, V1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean W1 = do6Var.V.W1(null, null);
                            if (W1 != null) {
                                do6Var.n0(W1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = do6Var.H;
                            if (z && !do6Var.I) {
                                yx0Var.a();
                                c8 c8Var = do6Var.x;
                                int i32 = -do6Var.J;
                                do6Var.J = i32;
                                pm.F3(i32, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = do6Var.x;
                                boolean z2 = !z;
                                do6Var.H = z2;
                                c8Var2.setChecked(z2);
                                co6 co6Var2 = do6Var.V;
                                boolean z3 = do6Var.H;
                                boolean z4 = do6Var.I;
                                vfa vfaVar = co6Var2.S;
                                if (vfaVar != null && (g3bVar2 = vfaVar.s) != null) {
                                    g3bVar2.n = z3;
                                    g3bVar2.o = z4;
                                    g3bVar2.d(true);
                                }
                                vfa vfaVar2 = co6Var2.T;
                                if (vfaVar2 != null && (g3bVar = vfaVar2.s) != null) {
                                    g3bVar.n = z3;
                                    g3bVar.o = z4;
                                    g3bVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = do6Var.I;
                            if (z5 && !do6Var.H) {
                                yx0Var.a();
                                c8 c8Var3 = do6Var.y;
                                int i4 = -do6Var.J;
                                do6Var.J = i4;
                                pm.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = do6Var.y;
                                boolean z6 = !z5;
                                do6Var.I = z6;
                                c8Var4.setChecked(z6);
                                co6 co6Var3 = do6Var.V;
                                boolean z7 = do6Var.H;
                                boolean z8 = do6Var.I;
                                vfa vfaVar3 = co6Var3.S;
                                if (vfaVar3 != null && (g3bVar4 = vfaVar3.s) != null) {
                                    g3bVar4.n = z7;
                                    g3bVar4.o = z8;
                                    g3bVar4.d(true);
                                }
                                vfa vfaVar4 = co6Var3.T;
                                if (vfaVar4 != null && (g3bVar3 = vfaVar4.s) != null) {
                                    g3bVar3.n = z7;
                                    g3bVar3.o = z8;
                                    g3bVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            do6 do6Var2 = this.b;
                            xa7 xa7Var = do6Var2.U;
                            if (xa7Var != null) {
                                xa7Var.run();
                                do6Var2.U = null;
                            }
                            w31.e();
                            boolean z9 = do6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (do6Var2.w != null) {
                                i22 = 0;
                                for (int i5 = 0; i5 < do6Var2.w.size(); i5++) {
                                    i0d i0dVar = ((n57) do6Var2.w.valueAt(i5)).l;
                                    if (i0dVar != null) {
                                        arrayList.add(i0dVar);
                                        i22++;
                                    }
                                }
                            } else {
                                i22 = 0;
                            }
                            do6Var2.V.E(false);
                            if (z9) {
                                do6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    i0d i0dVar2 = (i0d) arrayList.get(i6);
                                    zArr[i6] = i0dVar2.pinned;
                                    i0dVar2.pinned = z9;
                                }
                                do6Var2.getMessagesController().S1().q0(do6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                do6Var2.U = new xa7(do6Var2, arrayList, z9, (byte) 29);
                                x95 x95Var = new x95(do6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? d41.b0(do6Var2).L(R.raw.contact_check, md6.G(i22, "StorySavedTitle", new Object[0]), md6.M0(2131743845, null), md6.M0(2131743238, null), x95Var).j() : d41.b0(do6Var2).J(R.raw.chats_archived, md6.G(i22, "StoryArchived", new Object[0]), md6.M0(2131743238, null), 5000, false, x95Var).j()).w = new hh6(do6Var2, zArr2, (byte) 15);
                                break;
                            }
                            break;
                    }
                }
            });
            this.Q.addView(this.R, f2i.c(56.0f, -1));
            this.Q.setVisibility(4);
            ks5Var.addView(this.Q, f2i.e(-1, 72, 80));
            this.S = new wn0(0, new l36(this, (byte) 8), q33.h, 320L, false);
            setBulletinDelegate(new oz(this, (byte) 14));
        } else {
            wh0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.T = view;
        this.V.f(view);
        View view2 = this.T;
        view2.setBackground(wh0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(wh0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        el6 el6Var2 = this.N;
        ks5Var.addView(view4, el6Var2 != null ? ks5Var.indexOfChild(el6Var2) : ks5Var.getChildCount(), f2i.e(-1, 0, 80));
        wh0Var.k(ks5Var, this.simpleActionBar, getResourceProvider());
        wh0Var.p = new vh0(this, ks5Var, (byte) 6);
        this.V.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        m0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(md6.H(' ', "FoundStories", i));
        }
        h0();
        l0();
        if (this.a == 1) {
            r13 = this.W != 9 ? (byte) 0 : (byte) 1;
            el6 el6Var3 = this.N;
            if (el6Var3 != null && this.P != r13) {
                this.P = r13;
                el6Var3.r(r25VarArr[r13], false);
            }
        }
        return ks5Var;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.G0 && ((Long) objArr[0]).longValue() == this.e) {
            x8d x8dVar = (x8d) objArr[1];
            this.d = x8dVar;
            co6 co6Var = this.V;
            if (co6Var != null) {
                co6Var.setUserInfo(x8dVar);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        int navigationBarColor = super.getNavigationBarColor();
        return (getLastStoryViewer() == null || !getLastStoryViewer().w()) ? navigationBarColor : getLastStoryViewer().e(navigationBarColor);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.V.getThemeDescriptions());
        return arrayList;
    }

    public final void h0() {
        if (this.V == null) {
            return;
        }
        int i = 0;
        int M = this.N != null ? pm.M(72.0f) : 0;
        co6 co6Var = this.V;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = yga.i2;
        co6Var.p1(wh0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - pm.M(6.666f), wh0.g(this.mSystemInsets.b), wh0.g(this.mSystemInsets.d + M), this.mSystemInsets.d + M);
        if (this.T != null) {
            int topPanelShift = this.V.getTopPanelShift() + pm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            if (this.T.getLayoutParams().height != topPanelShift) {
                this.T.getLayoutParams().height = topPanelShift;
                this.T.requestLayout();
            }
        }
        View view = this.navigationBarFadeView;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i2 = this.mSystemInsets.d;
            layoutParams.height = i2 + M;
            View view2 = this.navigationBarFadeView;
            if (i2 < pm.M(40.0f) && M <= 0) {
                i = 8;
            }
            view2.setVisibility(i);
            this.navigationBarFadeView.requestLayout();
        }
        i0();
    }

    public final void i0() {
        if (this.N == null) {
            return;
        }
        float f = this.S.e;
        float M = pm.M(72.0f) + this.mSystemInsets.d;
        this.N.setTranslationY((M * f) + (-r2));
        float f2 = 1.0f - f;
        this.N.setAlpha(f2);
        this.N.setVisibility(f < 1.0f ? 0 : 4);
        this.Q.setTranslationY((M * f2) + (-this.mSystemInsets.d));
        this.Q.setAlpha(f);
        this.Q.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (!this.V.B0()) {
            return false;
        }
        co6 co6Var = this.V;
        return co6Var.getSelectedTab() == co6Var.z0.getFirstTabId();
    }

    public final boolean j0() {
        int i = this.a;
        return i == 1 || i == 2;
    }

    public final void k0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    public final void l0() {
        int i;
        co6 co6Var = this.V;
        if (co6Var == null || this.simpleActionBar == null) {
            return;
        }
        int closestTab = co6Var.getClosestTab();
        if (this.a != 3 || closestTab == 8) {
            int[] iArr = this.b.c;
            boolean z = md6.a0;
            if (closestTab == 8 || closestTab == 9) {
                c8 c8Var = this.M;
                if (c8Var != null) {
                    c8Var.setEnabled(this.V.t());
                    c8 c8Var2 = this.M;
                    c8Var2.setAlpha(c8Var2.isEnabled() ? 1.0f : 0.5f);
                }
                c8 c8Var3 = this.L;
                if (c8Var3 != null) {
                    c8Var3.setEnabled(this.V.s());
                    c8 c8Var4 = this.L;
                    c8Var4.setAlpha(c8Var4.isEnabled() ? 1.0f : 0.5f);
                }
                int Y = this.V.Y(closestTab);
                if (this.a == 3) {
                    if (Y > 0) {
                        k0(md6.H(' ', "FoundStories", Y));
                    }
                } else if (closestTab == 8) {
                    k0(Y > 0 ? md6.G(Y, "ProfileMyStoriesCount", new Object[0]) : null);
                } else {
                    k0(Y > 0 ? md6.G(Y, "ProfileStoriesArchiveCount", new Object[0]) : null);
                }
                m0(true);
                zja zjaVar = this.s;
                if (zjaVar != null) {
                    zjaVar.Z(Y > 0, true);
                }
                e61 e61Var = this.R;
                if (e61Var != null) {
                    boolean z2 = !z && this.Y == closestTab;
                    if (closestTab == 8) {
                        SparseArray sparseArray = this.w;
                        e61Var.i(md6.G(sparseArray == null ? 0 : sparseArray.size(), "ArchiveStories", new Object[0]), z2, true);
                    } else {
                        e61Var.i(md6.M0(2131745438, null), z2, true);
                    }
                    this.Y = closestTab;
                }
                c8 c8Var5 = this.K;
                if (c8Var5 != null) {
                    boolean z3 = Y > 0;
                    c8Var5.setEnabled(z3);
                    this.K.setAlpha(z3 ? 1.0f : 0.5f);
                    return;
                }
                return;
            }
            if (closestTab == 11) {
                k0(md6.G(getMessagesController().J1().c(), "SavedDialogsTabCount", new Object[0]));
                return;
            }
            if (closestTab >= 0) {
                if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                    if (closestTab == 0) {
                        if (this.V.getPhotosVideosTypeFilter() == 1) {
                            k0(md6.G(iArr[6], "Photos", new Object[0]));
                            return;
                        } else if (this.V.getPhotosVideosTypeFilter() == 2) {
                            k0(md6.G(iArr[7], "Videos", new Object[0]));
                            return;
                        } else {
                            k0(md6.G(iArr[0], "Media", new Object[0]));
                            return;
                        }
                    }
                    if (closestTab == 1) {
                        k0(md6.G(iArr[1], "Files", new Object[0]));
                        return;
                    }
                    if (closestTab == 2) {
                        k0(md6.G(iArr[2], "Voice", new Object[0]));
                        return;
                    }
                    if (closestTab == 3) {
                        k0(md6.G(iArr[3], "Links", new Object[0]));
                        return;
                    }
                    if (closestTab == 4) {
                        k0(md6.G(iArr[4], "MusicFiles", new Object[0]));
                        return;
                    }
                    if (closestTab == 5) {
                        k0(md6.G(iArr[5], "GIFs", new Object[0]));
                        return;
                    }
                    if (closestTab == 15 && (i = iArr[8]) >= 0) {
                        k0(md6.G(i, "ProfilePollsCount", new Object[0]));
                    } else if (closestTab == 10) {
                        sc7 N0 = rd7.w1(this.currentAccount).N0(this.e);
                        k0(md6.G(N0 == null ? 0 : N0.b.size() + N0.c, "Channels", new Object[0]));
                    }
                }
            }
        }
    }

    public final void m0(boolean z) {
        String str;
        int i = this.a;
        boolean z2 = true;
        if (i == 3) {
            str = this.h;
        } else {
            if (i == 2) {
                str = md6.M0(2131746165, null);
            } else if (i == 1) {
                co6 co6Var = this.V;
                if (co6Var != null && co6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                str = md6.M0(z2 ? 2131746165 : 2131746186, null);
            } else {
                long j = (this.f == 0 || this.e != getUserConfig().e()) ? this.e : this.f;
                if (j == 2666000) {
                    str = md6.M0(2131754205, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = md6.M0(2131747904, null);
                } else if (pth.B(j)) {
                    eub c1 = getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                    w8d b2 = c1 != null ? getMessagesController().b2(Long.valueOf(c1.user_id)) : null;
                    if (b2 != null) {
                        str = wu2.m(0, b2.first_name, b2.last_name);
                    }
                    str = null;
                } else if (pth.D(j)) {
                    w8d b22 = getMessagesController().b2(Long.valueOf(j));
                    if (b22 != null) {
                        str = b22.self ? md6.M0(2131745430, null) : wu2.m(0, b22.first_name, b22.last_name);
                    }
                    str = null;
                } else {
                    jlb O0 = getMessagesController().O0(Long.valueOf(-j));
                    if (O0 != null) {
                        str = O0.title;
                    }
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = md6.M0(2131744938, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.X, str2)) {
            return;
        }
        this.X = str2;
        sja sjaVar = this.simpleActionBar;
        if (!z) {
            sjaVar.setTitle(str2);
            return;
        }
        sjaVar.getClass();
        q33 q33Var = q33.h;
        if (sjaVar.O()) {
            sjaVar.c.f(str2, z3, 320L, q33Var);
        } else {
            sjaVar.setTitle(str2);
        }
    }

    public final void n0(boolean z, boolean z2) {
        this.M.setEnabled(z);
        this.M.animate().alpha(z ? 1.0f : 0.5f).start();
        this.L.setEnabled(z2);
        this.L.animate().alpha(z2 ? 1.0f : 0.5f).start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            co6 co6Var = this.V;
            if (!co6Var.r1) {
                return super.onBackPressed(z);
            }
            if (z) {
                co6Var.E(false);
            }
        } else if (z) {
            closeSheet();
            return false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        this.a = getArguments().getInt(TeXSymbolParser.TYPE_ATTR, 0);
        this.e = getArguments().getLong("dialog_id");
        this.f = getArguments().getLong("topic_id", 0L);
        this.h = getArguments().getString("hashtag", "");
        this.n = getArguments().getString("username", "");
        this.r = getArguments().getInt("storiesCount", -1);
        int i = this.a;
        this.W = getArguments().getInt("start_from", i == 2 ? 9 : i == 1 ? 8 : 0);
        getNotificationCenter().b(this, jq7.G0);
        getNotificationCenter().b(this, jq7.o5);
        getNotificationCenter().b(this, jq7.c3);
        if (pth.D(this.e) && this.f == 0) {
            w8d b2 = getMessagesController().b2(Long.valueOf(this.e));
            if (hif.D(b2)) {
                getMessagesController().r3(this.classGuid, b2, false);
                this.d = getMessagesController().c2(this.e);
            }
        }
        sga sgaVar = this.b;
        if (sgaVar == null) {
            sgaVar = new sga(this);
            this.b = sgaVar;
        }
        sgaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, jq7.G0);
        getNotificationCenter().n(this, jq7.o5);
        getNotificationCenter().n(this, jq7.c3);
        xa7 xa7Var = this.U;
        if (xa7Var != null) {
            this.U = null;
            pm.h3(xa7Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        h0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
