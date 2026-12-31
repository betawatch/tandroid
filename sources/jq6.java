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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jq6 extends e implements ola, kn4, ss7 {
    public boolean H;
    public boolean I;
    public int J;
    public c8 K;
    public c8 L;
    public c8 M;
    public jn6 N;
    public final n45[] O;
    public int P;
    public FrameLayout Q;
    public k61 R;
    public zn0 S;
    public View T;
    public kd7 U;
    public iq6 V;
    public int W;
    public String X;
    public int Y;
    public int a;
    public nla b;
    public lqb c;
    public t8d d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public woa s;
    public SparseArray w;
    public c8 x;
    public c8 y;

    public jq6(Bundle bundle, nla nlaVar) {
        super(bundle);
        this.H = true;
        this.I = true;
        this.J = -12;
        this.O = new n45[2];
        this.P = -1;
        this.b = nlaVar;
    }

    @Override // kn4
    public final List I() {
        Activity parentActivity = getParentActivity();
        uq3 uq3Var = pga.m;
        return Arrays.asList(new jn4((parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false) ? "Disable" : "Enable").concat(" shape detector learning debug"), new gq6(this, (byte) 1)));
    }

    @Override // ola
    public final void X() {
        nla nlaVar;
        iq6 iq6Var = this.V;
        if (iq6Var != null && (nlaVar = this.b) != null) {
            iq6Var.setNewMediaCounts(nlaVar.c);
        }
        m0();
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
        xh0 xh0Var;
        int i;
        setHasOwnBackground(true);
        final byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new ze0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 9));
        ju5 ju5Var = new ju5((byte) 7, context, this);
        this.fragmentView = ju5Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().J1().b && getMessagesController().J1().e()) {
            this.W = 11;
        }
        xh0 baseSimpleGlass = getBaseSimpleGlass();
        iq6 iq6Var = new iq6(this, context, this.e, this.b, this.c, this.d, this.W, this, new bn3((Object) this, (byte) 20), getResourceProvider(), baseSimpleGlass.c);
        this.V = iq6Var;
        iq6Var.setOnTopPanelShiftChanged(new gq6(this, b));
        this.V.z0.setOpen(true);
        this.V.setPinnedToTop(true);
        ju5Var.addView(this.V, g2i.c(-1.0f, -1));
        final byte b2 = 3;
        if (k0()) {
            woa a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(rf6.M0(2131754834, null));
            this.s.Z(false, false);
            c8 e = this.s.e(8, R.drawable.msg_zoomin, rf6.M0(2131748256, null));
            this.L = e;
            e.setOnClickListener(new View.OnClickListener(this) { // from class: hq6
                public final /* synthetic */ jq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    l8b l8bVar;
                    l8b l8bVar2;
                    l8b l8bVar3;
                    l8b l8bVar4;
                    int i2;
                    byte b3 = b;
                    dy0 dy0Var = dy0.H;
                    jq6 jq6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean V1 = jq6Var.V.V1(null, null);
                            if (V1 != null) {
                                jq6Var.o0(true, V1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean W1 = jq6Var.V.W1(null, null);
                            if (W1 != null) {
                                jq6Var.o0(W1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = jq6Var.H;
                            if (z && !jq6Var.I) {
                                dy0Var.a();
                                c8 c8Var = jq6Var.x;
                                int i3 = -jq6Var.J;
                                jq6Var.J = i3;
                                pm.F3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = jq6Var.x;
                                boolean z2 = !z;
                                jq6Var.H = z2;
                                c8Var2.setChecked(z2);
                                iq6 iq6Var2 = jq6Var.V;
                                boolean z3 = jq6Var.H;
                                boolean z4 = jq6Var.I;
                                lka lkaVar = iq6Var2.S;
                                if (lkaVar != null && (l8bVar2 = lkaVar.s) != null) {
                                    l8bVar2.n = z3;
                                    l8bVar2.o = z4;
                                    l8bVar2.d(true);
                                }
                                lka lkaVar2 = iq6Var2.T;
                                if (lkaVar2 != null && (l8bVar = lkaVar2.s) != null) {
                                    l8bVar.n = z3;
                                    l8bVar.o = z4;
                                    l8bVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = jq6Var.I;
                            if (z5 && !jq6Var.H) {
                                dy0Var.a();
                                c8 c8Var3 = jq6Var.y;
                                int i4 = -jq6Var.J;
                                jq6Var.J = i4;
                                pm.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = jq6Var.y;
                                boolean z6 = !z5;
                                jq6Var.I = z6;
                                c8Var4.setChecked(z6);
                                iq6 iq6Var3 = jq6Var.V;
                                boolean z7 = jq6Var.H;
                                boolean z8 = jq6Var.I;
                                lka lkaVar3 = iq6Var3.S;
                                if (lkaVar3 != null && (l8bVar4 = lkaVar3.s) != null) {
                                    l8bVar4.n = z7;
                                    l8bVar4.o = z8;
                                    l8bVar4.d(true);
                                }
                                lka lkaVar4 = iq6Var3.T;
                                if (lkaVar4 != null && (l8bVar3 = lkaVar4.s) != null) {
                                    l8bVar3.n = z7;
                                    l8bVar3.o = z8;
                                    l8bVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            jq6 jq6Var2 = this.b;
                            kd7 kd7Var = jq6Var2.U;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jq6Var2.U = null;
                            }
                            c41.e();
                            boolean z9 = jq6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (jq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < jq6Var2.w.size(); i5++) {
                                    e0d e0dVar = ((z77) jq6Var2.w.valueAt(i5)).l;
                                    if (e0dVar != null) {
                                        arrayList.add(e0dVar);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            jq6Var2.V.E(false);
                            if (z9) {
                                jq6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    e0d e0dVar2 = (e0d) arrayList.get(i6);
                                    zArr[i6] = e0dVar2.pinned;
                                    e0dVar2.pinned = z9;
                                }
                                jq6Var2.getMessagesController().S1().q0(jq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jq6Var2.U = new kd7(jq6Var2, arrayList, z9, (byte) 29);
                                tb5 tb5Var = new tb5(jq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? j41.b0(jq6Var2).L(R.raw.contact_check, rf6.G(i2, "StorySavedTitle", new Object[0]), rf6.M0(2131743898, null), rf6.M0(2131743300, null), tb5Var).j() : j41.b0(jq6Var2).J(R.raw.chats_archived, rf6.G(i2, "StoryArchived", new Object[0]), rf6.M0(2131743300, null), 5000, false, tb5Var).j()).w = new mj6(jq6Var2, zArr2, (byte) 15);
                                break;
                            }
                            break;
                    }
                }
            });
            c8 e2 = this.s.e(9, R.drawable.msg_zoomout, rf6.M0(2131748255, null));
            this.M = e2;
            e2.setOnClickListener(new View.OnClickListener(this) { // from class: hq6
                public final /* synthetic */ jq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    l8b l8bVar;
                    l8b l8bVar2;
                    l8b l8bVar3;
                    l8b l8bVar4;
                    int i2;
                    byte b3 = r2;
                    dy0 dy0Var = dy0.H;
                    jq6 jq6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean V1 = jq6Var.V.V1(null, null);
                            if (V1 != null) {
                                jq6Var.o0(true, V1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean W1 = jq6Var.V.W1(null, null);
                            if (W1 != null) {
                                jq6Var.o0(W1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = jq6Var.H;
                            if (z && !jq6Var.I) {
                                dy0Var.a();
                                c8 c8Var = jq6Var.x;
                                int i3 = -jq6Var.J;
                                jq6Var.J = i3;
                                pm.F3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = jq6Var.x;
                                boolean z2 = !z;
                                jq6Var.H = z2;
                                c8Var2.setChecked(z2);
                                iq6 iq6Var2 = jq6Var.V;
                                boolean z3 = jq6Var.H;
                                boolean z4 = jq6Var.I;
                                lka lkaVar = iq6Var2.S;
                                if (lkaVar != null && (l8bVar2 = lkaVar.s) != null) {
                                    l8bVar2.n = z3;
                                    l8bVar2.o = z4;
                                    l8bVar2.d(true);
                                }
                                lka lkaVar2 = iq6Var2.T;
                                if (lkaVar2 != null && (l8bVar = lkaVar2.s) != null) {
                                    l8bVar.n = z3;
                                    l8bVar.o = z4;
                                    l8bVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = jq6Var.I;
                            if (z5 && !jq6Var.H) {
                                dy0Var.a();
                                c8 c8Var3 = jq6Var.y;
                                int i4 = -jq6Var.J;
                                jq6Var.J = i4;
                                pm.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = jq6Var.y;
                                boolean z6 = !z5;
                                jq6Var.I = z6;
                                c8Var4.setChecked(z6);
                                iq6 iq6Var3 = jq6Var.V;
                                boolean z7 = jq6Var.H;
                                boolean z8 = jq6Var.I;
                                lka lkaVar3 = iq6Var3.S;
                                if (lkaVar3 != null && (l8bVar4 = lkaVar3.s) != null) {
                                    l8bVar4.n = z7;
                                    l8bVar4.o = z8;
                                    l8bVar4.d(true);
                                }
                                lka lkaVar4 = iq6Var3.T;
                                if (lkaVar4 != null && (l8bVar3 = lkaVar4.s) != null) {
                                    l8bVar3.n = z7;
                                    l8bVar3.o = z8;
                                    l8bVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            jq6 jq6Var2 = this.b;
                            kd7 kd7Var = jq6Var2.U;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jq6Var2.U = null;
                            }
                            c41.e();
                            boolean z9 = jq6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (jq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < jq6Var2.w.size(); i5++) {
                                    e0d e0dVar = ((z77) jq6Var2.w.valueAt(i5)).l;
                                    if (e0dVar != null) {
                                        arrayList.add(e0dVar);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            jq6Var2.V.E(false);
                            if (z9) {
                                jq6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    e0d e0dVar2 = (e0d) arrayList.get(i6);
                                    zArr[i6] = e0dVar2.pinned;
                                    e0dVar2.pinned = z9;
                                }
                                jq6Var2.getMessagesController().S1().q0(jq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jq6Var2.U = new kd7(jq6Var2, arrayList, z9, (byte) 29);
                                tb5 tb5Var = new tb5(jq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? j41.b0(jq6Var2).L(R.raw.contact_check, rf6.G(i2, "StorySavedTitle", new Object[0]), rf6.M0(2131743898, null), rf6.M0(2131743300, null), tb5Var).j() : j41.b0(jq6Var2).J(R.raw.chats_archived, rf6.G(i2, "StoryArchived", new Object[0]), rf6.M0(2131743300, null), 5000, false, tb5Var).j()).w = new mj6(jq6Var2, zArr2, (byte) 15);
                                break;
                            }
                            break;
                    }
                }
            });
            c8 e3 = this.s.e(10, R.drawable.msg_calendar2, rf6.M0(2131752585, null));
            this.K = e3;
            e3.setEnabled(false);
            this.K.setAlpha(0.5f);
            this.s.a(-1);
            woa woaVar = this.s;
            c8 d = woaVar.d(6, 0, null, rf6.M0(2131748259, null), true, true, woaVar.q0);
            this.x = d;
            d.setChecked(this.H);
            final byte b3 = 2;
            this.x.setOnClickListener(new View.OnClickListener(this) { // from class: hq6
                public final /* synthetic */ jq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    l8b l8bVar;
                    l8b l8bVar2;
                    l8b l8bVar3;
                    l8b l8bVar4;
                    int i2;
                    byte b32 = b3;
                    dy0 dy0Var = dy0.H;
                    jq6 jq6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean V1 = jq6Var.V.V1(null, null);
                            if (V1 != null) {
                                jq6Var.o0(true, V1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean W1 = jq6Var.V.W1(null, null);
                            if (W1 != null) {
                                jq6Var.o0(W1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = jq6Var.H;
                            if (z && !jq6Var.I) {
                                dy0Var.a();
                                c8 c8Var = jq6Var.x;
                                int i3 = -jq6Var.J;
                                jq6Var.J = i3;
                                pm.F3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = jq6Var.x;
                                boolean z2 = !z;
                                jq6Var.H = z2;
                                c8Var2.setChecked(z2);
                                iq6 iq6Var2 = jq6Var.V;
                                boolean z3 = jq6Var.H;
                                boolean z4 = jq6Var.I;
                                lka lkaVar = iq6Var2.S;
                                if (lkaVar != null && (l8bVar2 = lkaVar.s) != null) {
                                    l8bVar2.n = z3;
                                    l8bVar2.o = z4;
                                    l8bVar2.d(true);
                                }
                                lka lkaVar2 = iq6Var2.T;
                                if (lkaVar2 != null && (l8bVar = lkaVar2.s) != null) {
                                    l8bVar.n = z3;
                                    l8bVar.o = z4;
                                    l8bVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = jq6Var.I;
                            if (z5 && !jq6Var.H) {
                                dy0Var.a();
                                c8 c8Var3 = jq6Var.y;
                                int i4 = -jq6Var.J;
                                jq6Var.J = i4;
                                pm.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = jq6Var.y;
                                boolean z6 = !z5;
                                jq6Var.I = z6;
                                c8Var4.setChecked(z6);
                                iq6 iq6Var3 = jq6Var.V;
                                boolean z7 = jq6Var.H;
                                boolean z8 = jq6Var.I;
                                lka lkaVar3 = iq6Var3.S;
                                if (lkaVar3 != null && (l8bVar4 = lkaVar3.s) != null) {
                                    l8bVar4.n = z7;
                                    l8bVar4.o = z8;
                                    l8bVar4.d(true);
                                }
                                lka lkaVar4 = iq6Var3.T;
                                if (lkaVar4 != null && (l8bVar3 = lkaVar4.s) != null) {
                                    l8bVar3.n = z7;
                                    l8bVar3.o = z8;
                                    l8bVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            jq6 jq6Var2 = this.b;
                            kd7 kd7Var = jq6Var2.U;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jq6Var2.U = null;
                            }
                            c41.e();
                            boolean z9 = jq6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (jq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < jq6Var2.w.size(); i5++) {
                                    e0d e0dVar = ((z77) jq6Var2.w.valueAt(i5)).l;
                                    if (e0dVar != null) {
                                        arrayList.add(e0dVar);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            jq6Var2.V.E(false);
                            if (z9) {
                                jq6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    e0d e0dVar2 = (e0d) arrayList.get(i6);
                                    zArr[i6] = e0dVar2.pinned;
                                    e0dVar2.pinned = z9;
                                }
                                jq6Var2.getMessagesController().S1().q0(jq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jq6Var2.U = new kd7(jq6Var2, arrayList, z9, (byte) 29);
                                tb5 tb5Var = new tb5(jq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? j41.b0(jq6Var2).L(R.raw.contact_check, rf6.G(i2, "StorySavedTitle", new Object[0]), rf6.M0(2131743898, null), rf6.M0(2131743300, null), tb5Var).j() : j41.b0(jq6Var2).J(R.raw.chats_archived, rf6.G(i2, "StoryArchived", new Object[0]), rf6.M0(2131743300, null), 5000, false, tb5Var).j()).w = new mj6(jq6Var2, zArr2, (byte) 15);
                                break;
                            }
                            break;
                    }
                }
            });
            woa woaVar2 = this.s;
            c8 d2 = woaVar2.d(7, 0, null, rf6.M0(2131748258, null), true, true, woaVar2.q0);
            this.y = d2;
            d2.setChecked(this.I);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: hq6
                public final /* synthetic */ jq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    l8b l8bVar;
                    l8b l8bVar2;
                    l8b l8bVar3;
                    l8b l8bVar4;
                    int i2;
                    byte b32 = b2;
                    dy0 dy0Var = dy0.H;
                    jq6 jq6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean V1 = jq6Var.V.V1(null, null);
                            if (V1 != null) {
                                jq6Var.o0(true, V1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean W1 = jq6Var.V.W1(null, null);
                            if (W1 != null) {
                                jq6Var.o0(W1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = jq6Var.H;
                            if (z && !jq6Var.I) {
                                dy0Var.a();
                                c8 c8Var = jq6Var.x;
                                int i3 = -jq6Var.J;
                                jq6Var.J = i3;
                                pm.F3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = jq6Var.x;
                                boolean z2 = !z;
                                jq6Var.H = z2;
                                c8Var2.setChecked(z2);
                                iq6 iq6Var2 = jq6Var.V;
                                boolean z3 = jq6Var.H;
                                boolean z4 = jq6Var.I;
                                lka lkaVar = iq6Var2.S;
                                if (lkaVar != null && (l8bVar2 = lkaVar.s) != null) {
                                    l8bVar2.n = z3;
                                    l8bVar2.o = z4;
                                    l8bVar2.d(true);
                                }
                                lka lkaVar2 = iq6Var2.T;
                                if (lkaVar2 != null && (l8bVar = lkaVar2.s) != null) {
                                    l8bVar.n = z3;
                                    l8bVar.o = z4;
                                    l8bVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = jq6Var.I;
                            if (z5 && !jq6Var.H) {
                                dy0Var.a();
                                c8 c8Var3 = jq6Var.y;
                                int i4 = -jq6Var.J;
                                jq6Var.J = i4;
                                pm.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = jq6Var.y;
                                boolean z6 = !z5;
                                jq6Var.I = z6;
                                c8Var4.setChecked(z6);
                                iq6 iq6Var3 = jq6Var.V;
                                boolean z7 = jq6Var.H;
                                boolean z8 = jq6Var.I;
                                lka lkaVar3 = iq6Var3.S;
                                if (lkaVar3 != null && (l8bVar4 = lkaVar3.s) != null) {
                                    l8bVar4.n = z7;
                                    l8bVar4.o = z8;
                                    l8bVar4.d(true);
                                }
                                lka lkaVar4 = iq6Var3.T;
                                if (lkaVar4 != null && (l8bVar3 = lkaVar4.s) != null) {
                                    l8bVar3.n = z7;
                                    l8bVar3.o = z8;
                                    l8bVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            jq6 jq6Var2 = this.b;
                            kd7 kd7Var = jq6Var2.U;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jq6Var2.U = null;
                            }
                            c41.e();
                            boolean z9 = jq6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (jq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < jq6Var2.w.size(); i5++) {
                                    e0d e0dVar = ((z77) jq6Var2.w.valueAt(i5)).l;
                                    if (e0dVar != null) {
                                        arrayList.add(e0dVar);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            jq6Var2.V.E(false);
                            if (z9) {
                                jq6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    e0d e0dVar2 = (e0d) arrayList.get(i6);
                                    zArr[i6] = e0dVar2.pinned;
                                    e0dVar2.pinned = z9;
                                }
                                jq6Var2.getMessagesController().S1().q0(jq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jq6Var2.U = new kd7(jq6Var2, arrayList, z9, (byte) 29);
                                tb5 tb5Var = new tb5(jq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? j41.b0(jq6Var2).L(R.raw.contact_check, rf6.G(i2, "StorySavedTitle", new Object[0]), rf6.M0(2131743898, null), rf6.M0(2131743300, null), tb5Var).j() : j41.b0(jq6Var2).J(R.raw.chats_archived, rf6.G(i2, "StoryArchived", new Object[0]), rf6.M0(2131743300, null), 5000, false, tb5Var).j()).w = new mj6(jq6Var2, zArr2, (byte) 15);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        int i2 = this.a;
        n45[] n45VarArr = this.O;
        if (i2 == 1) {
            jn6 jn6Var = new jn6(context, getResourceProvider());
            this.N = jn6Var;
            jn6Var.setClipChildren(false);
            this.N.setPadding(pm.M(12.0f), pm.M(12.0f), pm.M(12.0f), pm.M(12.0f));
            n45VarArr[0] = n45.c(context, getResourceProvider(), m45.V, 2131746182);
            n45VarArr[1] = n45.c(context, getResourceProvider(), m45.W, 2131746158);
            for (int i3 = 0; i3 < n45VarArr.length; i3++) {
                n45VarArr[i3].setOnClickListener(new v0(this, i3, (byte) 12));
                this.N.addView(n45VarArr[i3]);
                this.N.j(n45VarArr[i3], true, false);
            }
            xh0Var = baseSimpleGlass;
            cn0 c = xh0Var.c.c(this.N, u3h.g(getResourceProvider()), false);
            qp8.s(c, pm.M(28.0f), 7.666f);
            this.N.setBackground(c);
            ju5Var.addView(this.N, g2i.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.Q = frameLayout;
            frameLayout.setPadding(pm.M(16.0f), pm.M(8.0f), pm.M(16.0f), pm.M(8.0f));
            k61 k61Var = new k61(getResourceProvider(), context, true);
            this.R = k61Var;
            k61Var.i(rf6.M0(2131745438, null), false, true);
            this.R.setShowZero(true);
            this.R.c(0, false);
            this.R.setEnabled(false);
            final byte b4 = 4;
            this.R.setOnClickListener(new View.OnClickListener(this) { // from class: hq6
                public final /* synthetic */ jq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    l8b l8bVar;
                    l8b l8bVar2;
                    l8b l8bVar3;
                    l8b l8bVar4;
                    int i22;
                    byte b32 = b4;
                    dy0 dy0Var = dy0.H;
                    jq6 jq6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean V1 = jq6Var.V.V1(null, null);
                            if (V1 != null) {
                                jq6Var.o0(true, V1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean W1 = jq6Var.V.W1(null, null);
                            if (W1 != null) {
                                jq6Var.o0(W1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = jq6Var.H;
                            if (z && !jq6Var.I) {
                                dy0Var.a();
                                c8 c8Var = jq6Var.x;
                                int i32 = -jq6Var.J;
                                jq6Var.J = i32;
                                pm.F3(i32, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = jq6Var.x;
                                boolean z2 = !z;
                                jq6Var.H = z2;
                                c8Var2.setChecked(z2);
                                iq6 iq6Var2 = jq6Var.V;
                                boolean z3 = jq6Var.H;
                                boolean z4 = jq6Var.I;
                                lka lkaVar = iq6Var2.S;
                                if (lkaVar != null && (l8bVar2 = lkaVar.s) != null) {
                                    l8bVar2.n = z3;
                                    l8bVar2.o = z4;
                                    l8bVar2.d(true);
                                }
                                lka lkaVar2 = iq6Var2.T;
                                if (lkaVar2 != null && (l8bVar = lkaVar2.s) != null) {
                                    l8bVar.n = z3;
                                    l8bVar.o = z4;
                                    l8bVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = jq6Var.I;
                            if (z5 && !jq6Var.H) {
                                dy0Var.a();
                                c8 c8Var3 = jq6Var.y;
                                int i4 = -jq6Var.J;
                                jq6Var.J = i4;
                                pm.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = jq6Var.y;
                                boolean z6 = !z5;
                                jq6Var.I = z6;
                                c8Var4.setChecked(z6);
                                iq6 iq6Var3 = jq6Var.V;
                                boolean z7 = jq6Var.H;
                                boolean z8 = jq6Var.I;
                                lka lkaVar3 = iq6Var3.S;
                                if (lkaVar3 != null && (l8bVar4 = lkaVar3.s) != null) {
                                    l8bVar4.n = z7;
                                    l8bVar4.o = z8;
                                    l8bVar4.d(true);
                                }
                                lka lkaVar4 = iq6Var3.T;
                                if (lkaVar4 != null && (l8bVar3 = lkaVar4.s) != null) {
                                    l8bVar3.n = z7;
                                    l8bVar3.o = z8;
                                    l8bVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            jq6 jq6Var2 = this.b;
                            kd7 kd7Var = jq6Var2.U;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jq6Var2.U = null;
                            }
                            c41.e();
                            boolean z9 = jq6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (jq6Var2.w != null) {
                                i22 = 0;
                                for (int i5 = 0; i5 < jq6Var2.w.size(); i5++) {
                                    e0d e0dVar = ((z77) jq6Var2.w.valueAt(i5)).l;
                                    if (e0dVar != null) {
                                        arrayList.add(e0dVar);
                                        i22++;
                                    }
                                }
                            } else {
                                i22 = 0;
                            }
                            jq6Var2.V.E(false);
                            if (z9) {
                                jq6Var2.V.m1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    e0d e0dVar2 = (e0d) arrayList.get(i6);
                                    zArr[i6] = e0dVar2.pinned;
                                    e0dVar2.pinned = z9;
                                }
                                jq6Var2.getMessagesController().S1().q0(jq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jq6Var2.U = new kd7(jq6Var2, arrayList, z9, (byte) 29);
                                tb5 tb5Var = new tb5(jq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? j41.b0(jq6Var2).L(R.raw.contact_check, rf6.G(i22, "StorySavedTitle", new Object[0]), rf6.M0(2131743898, null), rf6.M0(2131743300, null), tb5Var).j() : j41.b0(jq6Var2).J(R.raw.chats_archived, rf6.G(i22, "StoryArchived", new Object[0]), rf6.M0(2131743300, null), 5000, false, tb5Var).j()).w = new mj6(jq6Var2, zArr2, (byte) 15);
                                break;
                            }
                            break;
                    }
                }
            });
            this.Q.addView(this.R, g2i.c(56.0f, -1));
            this.Q.setVisibility(4);
            ju5Var.addView(this.Q, g2i.e(-1, 72, 80));
            this.S = new zn0(0, new q56(this, (byte) 8), t43.h, 320L, false);
            setBulletinDelegate(new pz(this, (byte) 14));
        } else {
            xh0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.T = view;
        this.V.f(view);
        View view2 = this.T;
        view2.setBackground(xh0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(xh0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        jn6 jn6Var2 = this.N;
        ju5Var.addView(view4, jn6Var2 != null ? ju5Var.indexOfChild(jn6Var2) : ju5Var.getChildCount(), g2i.e(-1, 0, 80));
        xh0Var.k(ju5Var, this.simpleActionBar, getResourceProvider());
        xh0Var.p = new wh0(this, ju5Var, (byte) 6);
        this.V.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        n0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(rf6.H(' ', "FoundStories", i));
        }
        i0();
        m0();
        if (this.a == 1) {
            r13 = this.W != 9 ? (byte) 0 : (byte) 1;
            jn6 jn6Var3 = this.N;
            if (jn6Var3 != null && this.P != r13) {
                this.P = r13;
                jn6Var3.r(n45VarArr[r13], false);
            }
        }
        return ju5Var;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.G0 && ((Long) objArr[0]).longValue() == this.e) {
            t8d t8dVar = (t8d) objArr[1];
            this.d = t8dVar;
            iq6 iq6Var = this.V;
            if (iq6Var != null) {
                iq6Var.setUserInfo(t8dVar);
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

    public final void i0() {
        if (this.V == null) {
            return;
        }
        int i = 0;
        int M = this.N != null ? pm.M(72.0f) : 0;
        iq6 iq6Var = this.V;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = tla.i2;
        iq6Var.p1(xh0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - pm.M(6.666f), xh0.g(this.mSystemInsets.b), xh0.g(this.mSystemInsets.d + M), this.mSystemInsets.d + M);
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
        j0();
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
        iq6 iq6Var = this.V;
        return iq6Var.getSelectedTab() == iq6Var.z0.getFirstTabId();
    }

    public final void j0() {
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

    public final boolean k0() {
        int i = this.a;
        return i == 1 || i == 2;
    }

    public final void l0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    public final void m0() {
        int i;
        iq6 iq6Var = this.V;
        if (iq6Var == null || this.simpleActionBar == null) {
            return;
        }
        int closestTab = iq6Var.getClosestTab();
        if (this.a != 3 || closestTab == 8) {
            int[] iArr = this.b.c;
            boolean z = rf6.a0;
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
                        l0(rf6.H(' ', "FoundStories", Y));
                    }
                } else if (closestTab == 8) {
                    l0(Y > 0 ? rf6.G(Y, "ProfileMyStoriesCount", new Object[0]) : null);
                } else {
                    l0(Y > 0 ? rf6.G(Y, "ProfileStoriesArchiveCount", new Object[0]) : null);
                }
                n0(true);
                woa woaVar = this.s;
                if (woaVar != null) {
                    woaVar.Z(Y > 0, true);
                }
                k61 k61Var = this.R;
                if (k61Var != null) {
                    boolean z2 = !z && this.Y == closestTab;
                    if (closestTab == 8) {
                        SparseArray sparseArray = this.w;
                        k61Var.i(rf6.G(sparseArray == null ? 0 : sparseArray.size(), "ArchiveStories", new Object[0]), z2, true);
                    } else {
                        k61Var.i(rf6.M0(2131745438, null), z2, true);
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
                l0(rf6.G(getMessagesController().J1().c(), "SavedDialogsTabCount", new Object[0]));
                return;
            }
            if (closestTab >= 0) {
                if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                    if (closestTab == 0) {
                        if (this.V.getPhotosVideosTypeFilter() == 1) {
                            l0(rf6.G(iArr[6], "Photos", new Object[0]));
                            return;
                        } else if (this.V.getPhotosVideosTypeFilter() == 2) {
                            l0(rf6.G(iArr[7], "Videos", new Object[0]));
                            return;
                        } else {
                            l0(rf6.G(iArr[0], "Media", new Object[0]));
                            return;
                        }
                    }
                    if (closestTab == 1) {
                        l0(rf6.G(iArr[1], "Files", new Object[0]));
                        return;
                    }
                    if (closestTab == 2) {
                        l0(rf6.G(iArr[2], "Voice", new Object[0]));
                        return;
                    }
                    if (closestTab == 3) {
                        l0(rf6.G(iArr[3], "Links", new Object[0]));
                        return;
                    }
                    if (closestTab == 4) {
                        l0(rf6.G(iArr[4], "MusicFiles", new Object[0]));
                        return;
                    }
                    if (closestTab == 5) {
                        l0(rf6.G(iArr[5], "GIFs", new Object[0]));
                        return;
                    }
                    if (closestTab == 15 && (i = iArr[8]) >= 0) {
                        l0(rf6.G(i, "ProfilePollsCount", new Object[0]));
                    } else if (closestTab == 10) {
                        hf7 N0 = gg7.w1(this.currentAccount).N0(this.e);
                        l0(rf6.G(N0 == null ? 0 : N0.b.size() + N0.c, "Channels", new Object[0]));
                    }
                }
            }
        }
    }

    public final void n0(boolean z) {
        String str;
        int i = this.a;
        boolean z2 = true;
        if (i == 3) {
            str = this.h;
        } else {
            if (i == 2) {
                str = rf6.M0(2131746165, null);
            } else if (i == 1) {
                iq6 iq6Var = this.V;
                if (iq6Var != null && iq6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                str = rf6.M0(z2 ? 2131746165 : 2131746186, null);
            } else {
                long j = (this.f == 0 || this.e != getUserConfig().e()) ? this.e : this.f;
                if (j == 2666000) {
                    str = rf6.M0(2131754205, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = rf6.M0(2131747904, null);
                } else if (nth.B(j)) {
                    TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                    s8d b2 = c1 != null ? getMessagesController().b2(Long.valueOf(c1.user_id)) : null;
                    if (b2 != null) {
                        str = uv2.m(0, b2.first_name, b2.last_name);
                    }
                    str = null;
                } else if (nth.D(j)) {
                    s8d b22 = getMessagesController().b2(Long.valueOf(j));
                    if (b22 != null) {
                        str = b22.self ? rf6.M0(2131745430, null) : uv2.m(0, b22.first_name, b22.last_name);
                    }
                    str = null;
                } else {
                    iqb O0 = getMessagesController().O0(Long.valueOf(-j));
                    if (O0 != null) {
                        str = O0.title;
                    }
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = rf6.M0(2131744938, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.X, str2)) {
            return;
        }
        this.X = str2;
        poa poaVar = this.simpleActionBar;
        if (!z) {
            poaVar.setTitle(str2);
            return;
        }
        poaVar.getClass();
        t43 t43Var = t43.h;
        if (poaVar.N()) {
            poaVar.c.f(str2, z3, 320L, t43Var);
        } else {
            poaVar.setTitle(str2);
        }
    }

    public final void o0(boolean z, boolean z2) {
        this.M.setEnabled(z);
        this.M.animate().alpha(z ? 1.0f : 0.5f).start();
        this.L.setEnabled(z2);
        this.L.animate().alpha(z2 ? 1.0f : 0.5f).start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            iq6 iq6Var = this.V;
            if (!iq6Var.r1) {
                return super.onBackPressed(z);
            }
            if (z) {
                iq6Var.E(false);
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
        getNotificationCenter().b(this, ws7.G0);
        getNotificationCenter().b(this, ws7.o5);
        getNotificationCenter().b(this, ws7.c3);
        if (nth.D(this.e) && this.f == 0) {
            s8d b2 = getMessagesController().b2(Long.valueOf(this.e));
            if (iif.D(b2)) {
                getMessagesController().r3(this.classGuid, b2, false);
                this.d = getMessagesController().c2(this.e);
            }
        }
        nla nlaVar = this.b;
        if (nlaVar == null) {
            nlaVar = new nla(this);
            this.b = nlaVar;
        }
        nlaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ws7.G0);
        getNotificationCenter().n(this, ws7.o5);
        getNotificationCenter().n(this, ws7.c3);
        kd7 kd7Var = this.U;
        if (kd7Var != null) {
            this.U = null;
            pm.h3(kd7Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        i0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
