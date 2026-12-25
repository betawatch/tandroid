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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class qz6 extends e implements t0b, yt4, r28 {
    public boolean H;
    public boolean I;
    public int J;
    public c8 K;
    public c8 L;
    public c8 M;
    public rw6 N;
    public final mb5[] O;
    public int P;
    public FrameLayout Q;
    public d81 R;
    public ep0 S;
    public View T;
    public jn7 U;
    public pz6 V;
    public int W;
    public String X;
    public int Y;
    public int a;
    public s0b b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public c4b s;
    public SparseArray w;
    public c8 x;
    public c8 y;

    public qz6(Bundle bundle, s0b s0bVar) {
        super(bundle);
        this.H = true;
        this.I = true;
        this.J = -12;
        this.O = new mb5[2];
        this.P = -1;
        this.b = s0bVar;
    }

    @Override // yt4
    public final List I() {
        Activity parentActivity = getParentActivity();
        ov3 ov3Var = wua.m;
        return Arrays.asList(new xt4((parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false) ? "Disable" : "Enable").concat(" shape detector learning debug"), new mz6(this, (byte) 1)));
    }

    @Override // t0b
    public final void W() {
        s0b s0bVar;
        pz6 pz6Var = this.V;
        if (pz6Var != null && (s0bVar = this.b) != null) {
            pz6Var.setNewMediaCounts(s0bVar.c);
        }
        m0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (this.V.A0()) {
            return super.canBeginSlide();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        zi0 zi0Var;
        int i;
        setHasOwnBackground(true);
        final byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 8));
        ff6 ff6Var = new ff6((byte) 4, context, this);
        this.fragmentView = ff6Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().J1().b && getMessagesController().J1().e()) {
            this.W = 11;
        }
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        pz6 pz6Var = new pz6(this, context, this.e, this.b, this.c, this.d, this.W, this, new oz6(this), getResourceProvider(), baseSimpleGlass.c);
        this.V = pz6Var;
        pz6Var.setOnTopPanelShiftChanged(new mz6(this, b));
        this.V.z0.setOpen(true);
        this.V.setPinnedToTop(true);
        ff6Var.addView(this.V, eff.c(-1.0f, -1));
        final byte b2 = 3;
        if (k0()) {
            c4b a = this.simpleActionBar.F().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(uo6.M0(2131754834, null));
            this.s.Y(false, false);
            c8 e = this.s.e(8, R.drawable.msg_zoomin, uo6.M0(2131748289, null));
            this.L = e;
            e.setOnClickListener(new View.OnClickListener(this) { // from class: nz6
                public final /* synthetic */ qz6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    nob nobVar;
                    nob nobVar2;
                    nob nobVar3;
                    nob nobVar4;
                    int i2;
                    byte b3 = b;
                    sz0 sz0Var = sz0.H;
                    qz6 qz6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean U1 = qz6Var.V.U1(null, null);
                            if (U1 != null) {
                                qz6Var.o0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = qz6Var.V.V1(null, null);
                            if (V1 != null) {
                                qz6Var.o0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = qz6Var.H;
                            if (z && !qz6Var.I) {
                                sz0Var.a();
                                c8 c8Var = qz6Var.x;
                                int i3 = -qz6Var.J;
                                qz6Var.J = i3;
                                cn.E3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = qz6Var.x;
                                boolean z2 = !z;
                                qz6Var.H = z2;
                                c8Var2.setChecked(z2);
                                pz6 pz6Var2 = qz6Var.V;
                                boolean z3 = qz6Var.H;
                                boolean z4 = qz6Var.I;
                                kza kzaVar = pz6Var2.S;
                                if (kzaVar != null && (nobVar2 = kzaVar.s) != null) {
                                    nobVar2.n = z3;
                                    nobVar2.o = z4;
                                    nobVar2.d(true);
                                }
                                mza mzaVar = pz6Var2.T;
                                if (mzaVar != null && (nobVar = mzaVar.s) != null) {
                                    nobVar.n = z3;
                                    nobVar.o = z4;
                                    nobVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = qz6Var.I;
                            if (z5 && !qz6Var.H) {
                                sz0Var.a();
                                c8 c8Var3 = qz6Var.y;
                                int i4 = -qz6Var.J;
                                qz6Var.J = i4;
                                cn.E3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = qz6Var.y;
                                boolean z6 = !z5;
                                qz6Var.I = z6;
                                c8Var4.setChecked(z6);
                                pz6 pz6Var3 = qz6Var.V;
                                boolean z7 = qz6Var.H;
                                boolean z8 = qz6Var.I;
                                kza kzaVar2 = pz6Var3.S;
                                if (kzaVar2 != null && (nobVar4 = kzaVar2.s) != null) {
                                    nobVar4.n = z7;
                                    nobVar4.o = z8;
                                    nobVar4.d(true);
                                }
                                mza mzaVar2 = pz6Var3.T;
                                if (mzaVar2 != null && (nobVar3 = mzaVar2.s) != null) {
                                    nobVar3.n = z7;
                                    nobVar3.o = z8;
                                    nobVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            qz6 qz6Var2 = this.b;
                            jn7 jn7Var = qz6Var2.U;
                            if (jn7Var != null) {
                                jn7Var.run();
                                qz6Var2.U = null;
                            }
                            u51.e();
                            boolean z9 = qz6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (qz6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < qz6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((qh7) qz6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            qz6Var2.V.E(false);
                            if (z9) {
                                qz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                qz6Var2.getMessagesController().S1().q0(qz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                qz6Var2.U = new jn7((Object) qz6Var2, (Object) arrayList, z9, (byte) 29);
                                ti5 ti5Var = new ti5((Object) qz6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? b61.b0(qz6Var2).L(R.raw.contact_check, uo6.G(i2, "StorySavedTitle", new Object[0]), uo6.M0(2131743934, null), uo6.M0(2131743336, null), ti5Var).j() : b61.b0(qz6Var2).J(R.raw.chats_archived, uo6.G(i2, "StoryArchived", new Object[0]), uo6.M0(2131743336, null), 5000, false, ti5Var).j()).w = new ht6((Object) qz6Var2, (Object) zArr2, (byte) 12);
                                break;
                            }
                            break;
                    }
                }
            });
            c8 e2 = this.s.e(9, R.drawable.msg_zoomout, uo6.M0(2131748288, null));
            this.M = e2;
            e2.setOnClickListener(new View.OnClickListener(this) { // from class: nz6
                public final /* synthetic */ qz6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    nob nobVar;
                    nob nobVar2;
                    nob nobVar3;
                    nob nobVar4;
                    int i2;
                    byte b3 = r2;
                    sz0 sz0Var = sz0.H;
                    qz6 qz6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean U1 = qz6Var.V.U1(null, null);
                            if (U1 != null) {
                                qz6Var.o0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = qz6Var.V.V1(null, null);
                            if (V1 != null) {
                                qz6Var.o0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = qz6Var.H;
                            if (z && !qz6Var.I) {
                                sz0Var.a();
                                c8 c8Var = qz6Var.x;
                                int i3 = -qz6Var.J;
                                qz6Var.J = i3;
                                cn.E3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = qz6Var.x;
                                boolean z2 = !z;
                                qz6Var.H = z2;
                                c8Var2.setChecked(z2);
                                pz6 pz6Var2 = qz6Var.V;
                                boolean z3 = qz6Var.H;
                                boolean z4 = qz6Var.I;
                                kza kzaVar = pz6Var2.S;
                                if (kzaVar != null && (nobVar2 = kzaVar.s) != null) {
                                    nobVar2.n = z3;
                                    nobVar2.o = z4;
                                    nobVar2.d(true);
                                }
                                mza mzaVar = pz6Var2.T;
                                if (mzaVar != null && (nobVar = mzaVar.s) != null) {
                                    nobVar.n = z3;
                                    nobVar.o = z4;
                                    nobVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = qz6Var.I;
                            if (z5 && !qz6Var.H) {
                                sz0Var.a();
                                c8 c8Var3 = qz6Var.y;
                                int i4 = -qz6Var.J;
                                qz6Var.J = i4;
                                cn.E3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = qz6Var.y;
                                boolean z6 = !z5;
                                qz6Var.I = z6;
                                c8Var4.setChecked(z6);
                                pz6 pz6Var3 = qz6Var.V;
                                boolean z7 = qz6Var.H;
                                boolean z8 = qz6Var.I;
                                kza kzaVar2 = pz6Var3.S;
                                if (kzaVar2 != null && (nobVar4 = kzaVar2.s) != null) {
                                    nobVar4.n = z7;
                                    nobVar4.o = z8;
                                    nobVar4.d(true);
                                }
                                mza mzaVar2 = pz6Var3.T;
                                if (mzaVar2 != null && (nobVar3 = mzaVar2.s) != null) {
                                    nobVar3.n = z7;
                                    nobVar3.o = z8;
                                    nobVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            qz6 qz6Var2 = this.b;
                            jn7 jn7Var = qz6Var2.U;
                            if (jn7Var != null) {
                                jn7Var.run();
                                qz6Var2.U = null;
                            }
                            u51.e();
                            boolean z9 = qz6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (qz6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < qz6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((qh7) qz6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            qz6Var2.V.E(false);
                            if (z9) {
                                qz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                qz6Var2.getMessagesController().S1().q0(qz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                qz6Var2.U = new jn7((Object) qz6Var2, (Object) arrayList, z9, (byte) 29);
                                ti5 ti5Var = new ti5((Object) qz6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? b61.b0(qz6Var2).L(R.raw.contact_check, uo6.G(i2, "StorySavedTitle", new Object[0]), uo6.M0(2131743934, null), uo6.M0(2131743336, null), ti5Var).j() : b61.b0(qz6Var2).J(R.raw.chats_archived, uo6.G(i2, "StoryArchived", new Object[0]), uo6.M0(2131743336, null), 5000, false, ti5Var).j()).w = new ht6((Object) qz6Var2, (Object) zArr2, (byte) 12);
                                break;
                            }
                            break;
                    }
                }
            });
            c8 e3 = this.s.e(10, R.drawable.msg_calendar2, uo6.M0(2131752585, null));
            this.K = e3;
            e3.setEnabled(false);
            this.K.setAlpha(0.5f);
            this.s.a(-1);
            c4b c4bVar = this.s;
            c8 d = c4bVar.d(6, 0, null, uo6.M0(2131748292, null), true, true, c4bVar.q0);
            this.x = d;
            d.setChecked(this.H);
            final byte b3 = 2;
            this.x.setOnClickListener(new View.OnClickListener(this) { // from class: nz6
                public final /* synthetic */ qz6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    nob nobVar;
                    nob nobVar2;
                    nob nobVar3;
                    nob nobVar4;
                    int i2;
                    byte b32 = b3;
                    sz0 sz0Var = sz0.H;
                    qz6 qz6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean U1 = qz6Var.V.U1(null, null);
                            if (U1 != null) {
                                qz6Var.o0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = qz6Var.V.V1(null, null);
                            if (V1 != null) {
                                qz6Var.o0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = qz6Var.H;
                            if (z && !qz6Var.I) {
                                sz0Var.a();
                                c8 c8Var = qz6Var.x;
                                int i3 = -qz6Var.J;
                                qz6Var.J = i3;
                                cn.E3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = qz6Var.x;
                                boolean z2 = !z;
                                qz6Var.H = z2;
                                c8Var2.setChecked(z2);
                                pz6 pz6Var2 = qz6Var.V;
                                boolean z3 = qz6Var.H;
                                boolean z4 = qz6Var.I;
                                kza kzaVar = pz6Var2.S;
                                if (kzaVar != null && (nobVar2 = kzaVar.s) != null) {
                                    nobVar2.n = z3;
                                    nobVar2.o = z4;
                                    nobVar2.d(true);
                                }
                                mza mzaVar = pz6Var2.T;
                                if (mzaVar != null && (nobVar = mzaVar.s) != null) {
                                    nobVar.n = z3;
                                    nobVar.o = z4;
                                    nobVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = qz6Var.I;
                            if (z5 && !qz6Var.H) {
                                sz0Var.a();
                                c8 c8Var3 = qz6Var.y;
                                int i4 = -qz6Var.J;
                                qz6Var.J = i4;
                                cn.E3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = qz6Var.y;
                                boolean z6 = !z5;
                                qz6Var.I = z6;
                                c8Var4.setChecked(z6);
                                pz6 pz6Var3 = qz6Var.V;
                                boolean z7 = qz6Var.H;
                                boolean z8 = qz6Var.I;
                                kza kzaVar2 = pz6Var3.S;
                                if (kzaVar2 != null && (nobVar4 = kzaVar2.s) != null) {
                                    nobVar4.n = z7;
                                    nobVar4.o = z8;
                                    nobVar4.d(true);
                                }
                                mza mzaVar2 = pz6Var3.T;
                                if (mzaVar2 != null && (nobVar3 = mzaVar2.s) != null) {
                                    nobVar3.n = z7;
                                    nobVar3.o = z8;
                                    nobVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            qz6 qz6Var2 = this.b;
                            jn7 jn7Var = qz6Var2.U;
                            if (jn7Var != null) {
                                jn7Var.run();
                                qz6Var2.U = null;
                            }
                            u51.e();
                            boolean z9 = qz6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (qz6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < qz6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((qh7) qz6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            qz6Var2.V.E(false);
                            if (z9) {
                                qz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                qz6Var2.getMessagesController().S1().q0(qz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                qz6Var2.U = new jn7((Object) qz6Var2, (Object) arrayList, z9, (byte) 29);
                                ti5 ti5Var = new ti5((Object) qz6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? b61.b0(qz6Var2).L(R.raw.contact_check, uo6.G(i2, "StorySavedTitle", new Object[0]), uo6.M0(2131743934, null), uo6.M0(2131743336, null), ti5Var).j() : b61.b0(qz6Var2).J(R.raw.chats_archived, uo6.G(i2, "StoryArchived", new Object[0]), uo6.M0(2131743336, null), 5000, false, ti5Var).j()).w = new ht6((Object) qz6Var2, (Object) zArr2, (byte) 12);
                                break;
                            }
                            break;
                    }
                }
            });
            c4b c4bVar2 = this.s;
            c8 d2 = c4bVar2.d(7, 0, null, uo6.M0(2131748291, null), true, true, c4bVar2.q0);
            this.y = d2;
            d2.setChecked(this.I);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: nz6
                public final /* synthetic */ qz6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    nob nobVar;
                    nob nobVar2;
                    nob nobVar3;
                    nob nobVar4;
                    int i2;
                    byte b32 = b2;
                    sz0 sz0Var = sz0.H;
                    qz6 qz6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean U1 = qz6Var.V.U1(null, null);
                            if (U1 != null) {
                                qz6Var.o0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = qz6Var.V.V1(null, null);
                            if (V1 != null) {
                                qz6Var.o0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = qz6Var.H;
                            if (z && !qz6Var.I) {
                                sz0Var.a();
                                c8 c8Var = qz6Var.x;
                                int i3 = -qz6Var.J;
                                qz6Var.J = i3;
                                cn.E3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = qz6Var.x;
                                boolean z2 = !z;
                                qz6Var.H = z2;
                                c8Var2.setChecked(z2);
                                pz6 pz6Var2 = qz6Var.V;
                                boolean z3 = qz6Var.H;
                                boolean z4 = qz6Var.I;
                                kza kzaVar = pz6Var2.S;
                                if (kzaVar != null && (nobVar2 = kzaVar.s) != null) {
                                    nobVar2.n = z3;
                                    nobVar2.o = z4;
                                    nobVar2.d(true);
                                }
                                mza mzaVar = pz6Var2.T;
                                if (mzaVar != null && (nobVar = mzaVar.s) != null) {
                                    nobVar.n = z3;
                                    nobVar.o = z4;
                                    nobVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = qz6Var.I;
                            if (z5 && !qz6Var.H) {
                                sz0Var.a();
                                c8 c8Var3 = qz6Var.y;
                                int i4 = -qz6Var.J;
                                qz6Var.J = i4;
                                cn.E3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = qz6Var.y;
                                boolean z6 = !z5;
                                qz6Var.I = z6;
                                c8Var4.setChecked(z6);
                                pz6 pz6Var3 = qz6Var.V;
                                boolean z7 = qz6Var.H;
                                boolean z8 = qz6Var.I;
                                kza kzaVar2 = pz6Var3.S;
                                if (kzaVar2 != null && (nobVar4 = kzaVar2.s) != null) {
                                    nobVar4.n = z7;
                                    nobVar4.o = z8;
                                    nobVar4.d(true);
                                }
                                mza mzaVar2 = pz6Var3.T;
                                if (mzaVar2 != null && (nobVar3 = mzaVar2.s) != null) {
                                    nobVar3.n = z7;
                                    nobVar3.o = z8;
                                    nobVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            qz6 qz6Var2 = this.b;
                            jn7 jn7Var = qz6Var2.U;
                            if (jn7Var != null) {
                                jn7Var.run();
                                qz6Var2.U = null;
                            }
                            u51.e();
                            boolean z9 = qz6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (qz6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < qz6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((qh7) qz6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            qz6Var2.V.E(false);
                            if (z9) {
                                qz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                qz6Var2.getMessagesController().S1().q0(qz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                qz6Var2.U = new jn7((Object) qz6Var2, (Object) arrayList, z9, (byte) 29);
                                ti5 ti5Var = new ti5((Object) qz6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? b61.b0(qz6Var2).L(R.raw.contact_check, uo6.G(i2, "StorySavedTitle", new Object[0]), uo6.M0(2131743934, null), uo6.M0(2131743336, null), ti5Var).j() : b61.b0(qz6Var2).J(R.raw.chats_archived, uo6.G(i2, "StoryArchived", new Object[0]), uo6.M0(2131743336, null), 5000, false, ti5Var).j()).w = new ht6((Object) qz6Var2, (Object) zArr2, (byte) 12);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        int i2 = this.a;
        mb5[] mb5VarArr = this.O;
        if (i2 == 1) {
            rw6 rw6Var = new rw6(context, getResourceProvider());
            this.N = rw6Var;
            rw6Var.setClipChildren(false);
            this.N.setPadding(cn.M(12.0f), cn.M(12.0f), cn.M(12.0f), cn.M(12.0f));
            mb5VarArr[0] = mb5.c(context, getResourceProvider(), lb5.V, 2131746215);
            mb5VarArr[1] = mb5.c(context, getResourceProvider(), lb5.W, 2131746191);
            for (int i3 = 0; i3 < mb5VarArr.length; i3++) {
                mb5VarArr[i3].setOnClickListener(new v0(this, i3, (byte) 12));
                this.N.addView(mb5VarArr[i3]);
                this.N.j(mb5VarArr[i3], true, false);
            }
            zi0Var = baseSimpleGlass;
            ho0 c = zi0Var.c.c(this.N, che.g(getResourceProvider()), false);
            k09.s(c, cn.M(28.0f), 7.666f);
            this.N.setBackground(c);
            ff6Var.addView(this.N, eff.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.Q = frameLayout;
            frameLayout.setPadding(cn.M(16.0f), cn.M(8.0f), cn.M(16.0f), cn.M(8.0f));
            d81 d81Var = new d81(getResourceProvider(), context, true);
            this.R = d81Var;
            d81Var.i(uo6.M0(2131745471, null), false, true);
            this.R.setShowZero(true);
            this.R.c(0, false);
            this.R.setEnabled(false);
            final byte b4 = 4;
            this.R.setOnClickListener(new View.OnClickListener(this) { // from class: nz6
                public final /* synthetic */ qz6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    nob nobVar;
                    nob nobVar2;
                    nob nobVar3;
                    nob nobVar4;
                    int i22;
                    byte b32 = b4;
                    sz0 sz0Var = sz0.H;
                    qz6 qz6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean U1 = qz6Var.V.U1(null, null);
                            if (U1 != null) {
                                qz6Var.o0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = qz6Var.V.V1(null, null);
                            if (V1 != null) {
                                qz6Var.o0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = qz6Var.H;
                            if (z && !qz6Var.I) {
                                sz0Var.a();
                                c8 c8Var = qz6Var.x;
                                int i32 = -qz6Var.J;
                                qz6Var.J = i32;
                                cn.E3(i32, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = qz6Var.x;
                                boolean z2 = !z;
                                qz6Var.H = z2;
                                c8Var2.setChecked(z2);
                                pz6 pz6Var2 = qz6Var.V;
                                boolean z3 = qz6Var.H;
                                boolean z4 = qz6Var.I;
                                kza kzaVar = pz6Var2.S;
                                if (kzaVar != null && (nobVar2 = kzaVar.s) != null) {
                                    nobVar2.n = z3;
                                    nobVar2.o = z4;
                                    nobVar2.d(true);
                                }
                                mza mzaVar = pz6Var2.T;
                                if (mzaVar != null && (nobVar = mzaVar.s) != null) {
                                    nobVar.n = z3;
                                    nobVar.o = z4;
                                    nobVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = qz6Var.I;
                            if (z5 && !qz6Var.H) {
                                sz0Var.a();
                                c8 c8Var3 = qz6Var.y;
                                int i4 = -qz6Var.J;
                                qz6Var.J = i4;
                                cn.E3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = qz6Var.y;
                                boolean z6 = !z5;
                                qz6Var.I = z6;
                                c8Var4.setChecked(z6);
                                pz6 pz6Var3 = qz6Var.V;
                                boolean z7 = qz6Var.H;
                                boolean z8 = qz6Var.I;
                                kza kzaVar2 = pz6Var3.S;
                                if (kzaVar2 != null && (nobVar4 = kzaVar2.s) != null) {
                                    nobVar4.n = z7;
                                    nobVar4.o = z8;
                                    nobVar4.d(true);
                                }
                                mza mzaVar2 = pz6Var3.T;
                                if (mzaVar2 != null && (nobVar3 = mzaVar2.s) != null) {
                                    nobVar3.n = z7;
                                    nobVar3.o = z8;
                                    nobVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            qz6 qz6Var2 = this.b;
                            jn7 jn7Var = qz6Var2.U;
                            if (jn7Var != null) {
                                jn7Var.run();
                                qz6Var2.U = null;
                            }
                            u51.e();
                            boolean z9 = qz6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (qz6Var2.w != null) {
                                i22 = 0;
                                for (int i5 = 0; i5 < qz6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((qh7) qz6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i22++;
                                    }
                                }
                            } else {
                                i22 = 0;
                            }
                            qz6Var2.V.E(false);
                            if (z9) {
                                qz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                qz6Var2.getMessagesController().S1().q0(qz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                qz6Var2.U = new jn7((Object) qz6Var2, (Object) arrayList, z9, (byte) 29);
                                ti5 ti5Var = new ti5((Object) qz6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? b61.b0(qz6Var2).L(R.raw.contact_check, uo6.G(i22, "StorySavedTitle", new Object[0]), uo6.M0(2131743934, null), uo6.M0(2131743336, null), ti5Var).j() : b61.b0(qz6Var2).J(R.raw.chats_archived, uo6.G(i22, "StoryArchived", new Object[0]), uo6.M0(2131743336, null), 5000, false, ti5Var).j()).w = new ht6((Object) qz6Var2, (Object) zArr2, (byte) 12);
                                break;
                            }
                            break;
                    }
                }
            });
            this.Q.addView(this.R, eff.c(56.0f, -1));
            this.Q.setVisibility(4);
            ff6Var.addView(this.Q, eff.e(-1, 72, 80));
            this.S = new ep0(0, new gs6(this, b4), k93.h, 320L, false);
            setBulletinDelegate(new k00(this, (byte) 14));
        } else {
            zi0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.T = view;
        this.V.f(view);
        View view2 = this.T;
        view2.setBackground(zi0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(zi0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        rw6 rw6Var2 = this.N;
        ff6Var.addView(view4, rw6Var2 != null ? ff6Var.indexOfChild(rw6Var2) : ff6Var.getChildCount(), eff.e(-1, 0, 80));
        zi0Var.k(ff6Var, this.simpleActionBar, getResourceProvider());
        zi0Var.p = new yi0(this, ff6Var, (byte) 6);
        this.V.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        n0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(uo6.H(' ', "FoundStories", i));
        }
        i0();
        m0();
        if (this.a == 1) {
            r13 = this.W != 9 ? (byte) 0 : (byte) 1;
            rw6 rw6Var3 = this.N;
            if (rw6Var3 != null && this.P != r13) {
                this.P = r13;
                rw6Var3.r(mb5VarArr[r13], false);
            }
        }
        return ff6Var;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.G0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            pz6 pz6Var = this.V;
            if (pz6Var != null) {
                pz6Var.setUserInfo(userFull);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        int navigationBarColor = super.getNavigationBarColor();
        return (getLastStoryViewer() == null || !getLastStoryViewer().x()) ? navigationBarColor : getLastStoryViewer().e(navigationBarColor);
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
        int M = this.N != null ? cn.M(72.0f) : 0;
        pz6 pz6Var = this.V;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = a1b.i2;
        pz6Var.o1(zi0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - cn.M(6.666f), zi0.g(this.mSystemInsets.b), zi0.g(this.mSystemInsets.d + M), this.mSystemInsets.d + M);
        if (this.T != null) {
            int topPanelShift = this.V.getTopPanelShift() + cn.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            if (i2 < cn.M(40.0f) && M <= 0) {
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
        if (!this.V.A0()) {
            return false;
        }
        pz6 pz6Var = this.V;
        return pz6Var.getSelectedTab() == pz6Var.z0.getFirstTabId();
    }

    public final void j0() {
        if (this.N == null) {
            return;
        }
        float f = this.S.e;
        float M = cn.M(72.0f) + this.mSystemInsets.d;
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
        pz6 pz6Var = this.V;
        if (pz6Var == null || this.simpleActionBar == null) {
            return;
        }
        int closestTab = pz6Var.getClosestTab();
        if (this.a != 3 || closestTab == 8) {
            int[] iArr = this.b.c;
            boolean z = uo6.a0;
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
                int X = this.V.X(closestTab);
                if (this.a == 3) {
                    if (X > 0) {
                        l0(uo6.H(' ', "FoundStories", X));
                    }
                } else if (closestTab == 8) {
                    l0(X > 0 ? uo6.G(X, "ProfileMyStoriesCount", new Object[0]) : null);
                } else {
                    l0(X > 0 ? uo6.G(X, "ProfileStoriesArchiveCount", new Object[0]) : null);
                }
                n0(true);
                c4b c4bVar = this.s;
                if (c4bVar != null) {
                    c4bVar.Y(X > 0, true);
                }
                d81 d81Var = this.R;
                if (d81Var != null) {
                    boolean z2 = !z && this.Y == closestTab;
                    if (closestTab == 8) {
                        SparseArray sparseArray = this.w;
                        d81Var.i(uo6.G(sparseArray == null ? 0 : sparseArray.size(), "ArchiveStories", new Object[0]), z2, true);
                    } else {
                        d81Var.i(uo6.M0(2131745471, null), z2, true);
                    }
                    this.Y = closestTab;
                }
                c8 c8Var5 = this.K;
                if (c8Var5 != null) {
                    boolean z3 = X > 0;
                    c8Var5.setEnabled(z3);
                    this.K.setAlpha(z3 ? 1.0f : 0.5f);
                    return;
                }
                return;
            }
            if (closestTab == 11) {
                l0(uo6.G(getMessagesController().J1().c(), "SavedDialogsTabCount", new Object[0]));
                return;
            }
            if (closestTab >= 0) {
                if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                    if (closestTab == 0) {
                        if (this.V.getPhotosVideosTypeFilter() == 1) {
                            l0(uo6.G(iArr[6], "Photos", new Object[0]));
                            return;
                        } else if (this.V.getPhotosVideosTypeFilter() == 2) {
                            l0(uo6.G(iArr[7], "Videos", new Object[0]));
                            return;
                        } else {
                            l0(uo6.G(iArr[0], "Media", new Object[0]));
                            return;
                        }
                    }
                    if (closestTab == 1) {
                        l0(uo6.G(iArr[1], "Files", new Object[0]));
                        return;
                    }
                    if (closestTab == 2) {
                        l0(uo6.G(iArr[2], "Voice", new Object[0]));
                        return;
                    }
                    if (closestTab == 3) {
                        l0(uo6.G(iArr[3], "Links", new Object[0]));
                        return;
                    }
                    if (closestTab == 4) {
                        l0(uo6.G(iArr[4], "MusicFiles", new Object[0]));
                        return;
                    }
                    if (closestTab == 5) {
                        l0(uo6.G(iArr[5], "GIFs", new Object[0]));
                        return;
                    }
                    if (closestTab == 15 && (i = iArr[8]) >= 0) {
                        l0(uo6.G(i, "ProfilePollsCount", new Object[0]));
                    } else if (closestTab == 10) {
                        dp7 N0 = cq7.w1(this.currentAccount).N0(this.e);
                        l0(uo6.G(N0 == null ? 0 : N0.b.size() + N0.c, "Channels", new Object[0]));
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
                str = uo6.M0(2131746198, null);
            } else if (i == 1) {
                pz6 pz6Var = this.V;
                if (pz6Var != null && pz6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                str = uo6.M0(z2 ? 2131746198 : 2131746219, null);
            } else {
                long j = (this.f == 0 || this.e != getUserConfig().e()) ? this.e : this.f;
                if (j == 2666000) {
                    str = uo6.M0(2131754205, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = uo6.M0(2131747937, null);
                } else if (im3.B(j)) {
                    TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                    TLRPC.User b2 = c1 != null ? getMessagesController().b2(Long.valueOf(c1.user_id)) : null;
                    if (b2 != null) {
                        str = h03.m(0, b2.first_name, b2.last_name);
                    }
                    str = null;
                } else if (im3.D(j)) {
                    TLRPC.User b22 = getMessagesController().b2(Long.valueOf(j));
                    if (b22 != null) {
                        str = b22.self ? uo6.M0(2131745463, null) : h03.m(0, b22.first_name, b22.last_name);
                    }
                    str = null;
                } else {
                    TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
                    if (O0 != null) {
                        str = O0.title;
                    }
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = uo6.M0(2131744971, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.X, str2)) {
            return;
        }
        this.X = str2;
        v3b v3bVar = this.simpleActionBar;
        if (!z) {
            v3bVar.setTitle(str2);
            return;
        }
        v3bVar.getClass();
        k93 k93Var = k93.h;
        if (v3bVar.O()) {
            v3bVar.c.f(str2, z3, 320L, k93Var);
        } else {
            v3bVar.setTitle(str2);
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
            pz6 pz6Var = this.V;
            if (!pz6Var.r1) {
                return super.onBackPressed(z);
            }
            if (z) {
                pz6Var.E(false);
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
        getNotificationCenter().b(this, v28.G0);
        getNotificationCenter().b(this, v28.o5);
        getNotificationCenter().b(this, v28.c3);
        if (im3.D(this.e) && this.f == 0) {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.e));
            if (lvc.D(b2)) {
                getMessagesController().t3(this.classGuid, b2, false);
                this.d = getMessagesController().c2(this.e);
            }
        }
        s0b s0bVar = this.b;
        if (s0bVar == null) {
            s0bVar = new s0b(this);
            this.b = s0bVar;
        }
        s0bVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v28.G0);
        getNotificationCenter().n(this, v28.o5);
        getNotificationCenter().n(this, v28.c3);
        jn7 jn7Var = this.U;
        if (jn7Var != null) {
            this.U = null;
            cn.g3(jn7Var);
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
