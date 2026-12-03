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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class dq6 extends e implements noa, wn4, as7 {
    public boolean E;
    public boolean F;
    public int G;
    public a8 H;
    public a8 I;
    public a8 J;
    public hn6 K;
    public final e35[] L;
    public int M;
    public FrameLayout N;
    public a61 O;
    public cn0 P;
    public View Q;
    public de7 R;
    public cq6 S;
    public int T;
    public String U;
    public int V;
    public int a;
    public moa b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public ira s;
    public SparseArray w;
    public a8 x;
    public a8 y;

    public dq6(Bundle bundle, moa moaVar) {
        super(bundle);
        this.E = true;
        this.F = true;
        this.G = -12;
        this.L = new e35[2];
        this.M = -1;
        this.b = moaVar;
    }

    @Override // wn4
    public final List E() {
        Activity parentActivity = getParentActivity();
        vq3 vq3Var = lia.m;
        return Arrays.asList(new vn4((parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false) ? "Disable" : "Enable").concat(" shape detector learning debug"), new yp6(this, (byte) 1)));
    }

    @Override // noa
    public final void R() {
        moa moaVar;
        cq6 cq6Var = this.S;
        if (cq6Var != null && (moaVar = this.b) != null) {
            cq6Var.setNewMediaCounts(moaVar.c);
        }
        f0();
    }

    public final void b0() {
        if (this.S == null) {
            return;
        }
        int i = 0;
        int M = this.K != null ? ol.M(72.0f) : 0;
        cq6 cq6Var = this.S;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = uoa.t2;
        cq6Var.i1(ch0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - ol.M(6.666f), ch0.g(this.mSystemInsets.b), ch0.g(this.mSystemInsets.d + M), this.mSystemInsets.d + M);
        if (this.Q != null) {
            int topPanelShift = this.S.getTopPanelShift() + ol.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            if (this.Q.getLayoutParams().height != topPanelShift) {
                this.Q.getLayoutParams().height = topPanelShift;
                this.Q.requestLayout();
            }
        }
        View view = this.navigationBarFadeView;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i2 = this.mSystemInsets.d;
            layoutParams.height = i2 + M;
            View view2 = this.navigationBarFadeView;
            if (i2 < ol.M(40.0f) && M <= 0) {
                i = 8;
            }
            view2.setVisibility(i);
            this.navigationBarFadeView.requestLayout();
        }
        c0();
    }

    public final void c0() {
        if (this.K == null) {
            return;
        }
        float f = this.P.e;
        float M = ol.M(72.0f) + this.mSystemInsets.d;
        this.K.setTranslationY((M * f) + (-r2));
        float f2 = 1.0f - f;
        this.K.setAlpha(f2);
        this.K.setVisibility(f < 1.0f ? 0 : 4);
        this.N.setTranslationY((M * f2) + (-this.mSystemInsets.d));
        this.N.setAlpha(f);
        this.N.setVisibility(f > 0.0f ? 0 : 4);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (this.S.u0()) {
            return super.canBeginSlide();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ch0 ch0Var;
        int i;
        setHasOwnBackground(true);
        final byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new de0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new yv5(this, (byte) 8));
        a66 a66Var = new a66((byte) 4, context, this);
        this.fragmentView = a66Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().F1().b && getMessagesController().F1().e()) {
            this.T = 11;
        }
        ch0 baseSimpleGlass = getBaseSimpleGlass();
        cq6 cq6Var = new cq6(this, context, this.e, this.b, this.c, this.d, this.T, this, new bq6(this), getResourceProvider(), baseSimpleGlass.c);
        this.S = cq6Var;
        cq6Var.setOnTopPanelShiftChanged(new yp6(this, b));
        this.S.L0.setOpen(true);
        this.S.setPinnedToTop(true);
        a66Var.addView(this.S, tye.c(-1.0f, -1));
        final byte b2 = 3;
        if (d0()) {
            ira a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(pf6.M0(2131754834, null));
            this.s.Y(false, false);
            a8 e = this.s.e(8, R.drawable.msg_zoomin, pf6.M0(2131748393, null));
            this.I = e;
            e.setOnClickListener(new View.OnClickListener(this) { // from class: zp6
                public final /* synthetic */ dq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    qbb qbbVar;
                    qbb qbbVar2;
                    qbb qbbVar3;
                    qbb qbbVar4;
                    int i2;
                    byte b3 = b;
                    vx0 vx0Var = vx0.E;
                    dq6 dq6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean O1 = dq6Var.S.O1(null, null);
                            if (O1 != null) {
                                dq6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = dq6Var.S.P1(null, null);
                            if (P1 != null) {
                                dq6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = dq6Var.E;
                            if (z && !dq6Var.F) {
                                vx0Var.a();
                                a8 a8Var = dq6Var.x;
                                int i3 = -dq6Var.G;
                                dq6Var.G = i3;
                                ol.B3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = dq6Var.x;
                                boolean z2 = !z;
                                dq6Var.E = z2;
                                a8Var2.setChecked(z2);
                                cq6 cq6Var2 = dq6Var.S;
                                boolean z3 = dq6Var.E;
                                boolean z4 = dq6Var.F;
                                dna dnaVar = cq6Var2.f0;
                                if (dnaVar != null && (qbbVar2 = dnaVar.s) != null) {
                                    qbbVar2.n = z3;
                                    qbbVar2.o = z4;
                                    qbbVar2.d(true);
                                }
                                pla plaVar = cq6Var2.h0;
                                if (plaVar != null && (qbbVar = plaVar.s) != null) {
                                    qbbVar.n = z3;
                                    qbbVar.o = z4;
                                    qbbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = dq6Var.F;
                            if (z5 && !dq6Var.E) {
                                vx0Var.a();
                                a8 a8Var3 = dq6Var.y;
                                int i4 = -dq6Var.G;
                                dq6Var.G = i4;
                                ol.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = dq6Var.y;
                                boolean z6 = !z5;
                                dq6Var.F = z6;
                                a8Var4.setChecked(z6);
                                cq6 cq6Var3 = dq6Var.S;
                                boolean z7 = dq6Var.E;
                                boolean z8 = dq6Var.F;
                                dna dnaVar2 = cq6Var3.f0;
                                if (dnaVar2 != null && (qbbVar4 = dnaVar2.s) != null) {
                                    qbbVar4.n = z7;
                                    qbbVar4.o = z8;
                                    qbbVar4.d(true);
                                }
                                pla plaVar2 = cq6Var3.h0;
                                if (plaVar2 != null && (qbbVar3 = plaVar2.s) != null) {
                                    qbbVar3.n = z7;
                                    qbbVar3.o = z8;
                                    qbbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            dq6 dq6Var2 = this.b;
                            de7 de7Var = dq6Var2.R;
                            if (de7Var != null) {
                                de7Var.run();
                                dq6Var2.R = null;
                            }
                            t31.e();
                            boolean z9 = dq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (dq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < dq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((t87) dq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            dq6Var2.S.E(false);
                            if (z9) {
                                dq6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                dq6Var2.getMessagesController().O1().q0(dq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b4 = 28;
                                dq6Var2.R = new de7(dq6Var2, arrayList, z9, b4);
                                z95 z95Var = new z95(dq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? b41.b0(dq6Var2).L(R.raw.contact_check, pf6.G(i2, "StorySavedTitle", new Object[0]), pf6.M0(2131744124, null), pf6.M0(2131743528, null), z95Var).j() : b41.b0(dq6Var2).J(R.raw.chats_archived, pf6.G(i2, "StoryArchived", new Object[0]), pf6.M0(2131743528, null), 5000, false, z95Var).j()).w = new x96(dq6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
            a8 e2 = this.s.e(9, R.drawable.msg_zoomout, pf6.M0(2131748392, null));
            this.J = e2;
            e2.setOnClickListener(new View.OnClickListener(this) { // from class: zp6
                public final /* synthetic */ dq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    qbb qbbVar;
                    qbb qbbVar2;
                    qbb qbbVar3;
                    qbb qbbVar4;
                    int i2;
                    byte b3 = r2;
                    vx0 vx0Var = vx0.E;
                    dq6 dq6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean O1 = dq6Var.S.O1(null, null);
                            if (O1 != null) {
                                dq6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = dq6Var.S.P1(null, null);
                            if (P1 != null) {
                                dq6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = dq6Var.E;
                            if (z && !dq6Var.F) {
                                vx0Var.a();
                                a8 a8Var = dq6Var.x;
                                int i3 = -dq6Var.G;
                                dq6Var.G = i3;
                                ol.B3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = dq6Var.x;
                                boolean z2 = !z;
                                dq6Var.E = z2;
                                a8Var2.setChecked(z2);
                                cq6 cq6Var2 = dq6Var.S;
                                boolean z3 = dq6Var.E;
                                boolean z4 = dq6Var.F;
                                dna dnaVar = cq6Var2.f0;
                                if (dnaVar != null && (qbbVar2 = dnaVar.s) != null) {
                                    qbbVar2.n = z3;
                                    qbbVar2.o = z4;
                                    qbbVar2.d(true);
                                }
                                pla plaVar = cq6Var2.h0;
                                if (plaVar != null && (qbbVar = plaVar.s) != null) {
                                    qbbVar.n = z3;
                                    qbbVar.o = z4;
                                    qbbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = dq6Var.F;
                            if (z5 && !dq6Var.E) {
                                vx0Var.a();
                                a8 a8Var3 = dq6Var.y;
                                int i4 = -dq6Var.G;
                                dq6Var.G = i4;
                                ol.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = dq6Var.y;
                                boolean z6 = !z5;
                                dq6Var.F = z6;
                                a8Var4.setChecked(z6);
                                cq6 cq6Var3 = dq6Var.S;
                                boolean z7 = dq6Var.E;
                                boolean z8 = dq6Var.F;
                                dna dnaVar2 = cq6Var3.f0;
                                if (dnaVar2 != null && (qbbVar4 = dnaVar2.s) != null) {
                                    qbbVar4.n = z7;
                                    qbbVar4.o = z8;
                                    qbbVar4.d(true);
                                }
                                pla plaVar2 = cq6Var3.h0;
                                if (plaVar2 != null && (qbbVar3 = plaVar2.s) != null) {
                                    qbbVar3.n = z7;
                                    qbbVar3.o = z8;
                                    qbbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            dq6 dq6Var2 = this.b;
                            de7 de7Var = dq6Var2.R;
                            if (de7Var != null) {
                                de7Var.run();
                                dq6Var2.R = null;
                            }
                            t31.e();
                            boolean z9 = dq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (dq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < dq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((t87) dq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            dq6Var2.S.E(false);
                            if (z9) {
                                dq6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                dq6Var2.getMessagesController().O1().q0(dq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b4 = 28;
                                dq6Var2.R = new de7(dq6Var2, arrayList, z9, b4);
                                z95 z95Var = new z95(dq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? b41.b0(dq6Var2).L(R.raw.contact_check, pf6.G(i2, "StorySavedTitle", new Object[0]), pf6.M0(2131744124, null), pf6.M0(2131743528, null), z95Var).j() : b41.b0(dq6Var2).J(R.raw.chats_archived, pf6.G(i2, "StoryArchived", new Object[0]), pf6.M0(2131743528, null), 5000, false, z95Var).j()).w = new x96(dq6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
            a8 e3 = this.s.e(10, R.drawable.msg_calendar2, pf6.M0(2131752615, null));
            this.H = e3;
            e3.setEnabled(false);
            this.H.setAlpha(0.5f);
            this.s.a(-1);
            ira iraVar = this.s;
            a8 d = iraVar.d(6, 0, null, pf6.M0(2131748396, null), true, true, iraVar.n0);
            this.x = d;
            d.setChecked(this.E);
            final byte b3 = 2;
            this.x.setOnClickListener(new View.OnClickListener(this) { // from class: zp6
                public final /* synthetic */ dq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    qbb qbbVar;
                    qbb qbbVar2;
                    qbb qbbVar3;
                    qbb qbbVar4;
                    int i2;
                    byte b32 = b3;
                    vx0 vx0Var = vx0.E;
                    dq6 dq6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean O1 = dq6Var.S.O1(null, null);
                            if (O1 != null) {
                                dq6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = dq6Var.S.P1(null, null);
                            if (P1 != null) {
                                dq6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = dq6Var.E;
                            if (z && !dq6Var.F) {
                                vx0Var.a();
                                a8 a8Var = dq6Var.x;
                                int i3 = -dq6Var.G;
                                dq6Var.G = i3;
                                ol.B3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = dq6Var.x;
                                boolean z2 = !z;
                                dq6Var.E = z2;
                                a8Var2.setChecked(z2);
                                cq6 cq6Var2 = dq6Var.S;
                                boolean z3 = dq6Var.E;
                                boolean z4 = dq6Var.F;
                                dna dnaVar = cq6Var2.f0;
                                if (dnaVar != null && (qbbVar2 = dnaVar.s) != null) {
                                    qbbVar2.n = z3;
                                    qbbVar2.o = z4;
                                    qbbVar2.d(true);
                                }
                                pla plaVar = cq6Var2.h0;
                                if (plaVar != null && (qbbVar = plaVar.s) != null) {
                                    qbbVar.n = z3;
                                    qbbVar.o = z4;
                                    qbbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = dq6Var.F;
                            if (z5 && !dq6Var.E) {
                                vx0Var.a();
                                a8 a8Var3 = dq6Var.y;
                                int i4 = -dq6Var.G;
                                dq6Var.G = i4;
                                ol.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = dq6Var.y;
                                boolean z6 = !z5;
                                dq6Var.F = z6;
                                a8Var4.setChecked(z6);
                                cq6 cq6Var3 = dq6Var.S;
                                boolean z7 = dq6Var.E;
                                boolean z8 = dq6Var.F;
                                dna dnaVar2 = cq6Var3.f0;
                                if (dnaVar2 != null && (qbbVar4 = dnaVar2.s) != null) {
                                    qbbVar4.n = z7;
                                    qbbVar4.o = z8;
                                    qbbVar4.d(true);
                                }
                                pla plaVar2 = cq6Var3.h0;
                                if (plaVar2 != null && (qbbVar3 = plaVar2.s) != null) {
                                    qbbVar3.n = z7;
                                    qbbVar3.o = z8;
                                    qbbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            dq6 dq6Var2 = this.b;
                            de7 de7Var = dq6Var2.R;
                            if (de7Var != null) {
                                de7Var.run();
                                dq6Var2.R = null;
                            }
                            t31.e();
                            boolean z9 = dq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (dq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < dq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((t87) dq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            dq6Var2.S.E(false);
                            if (z9) {
                                dq6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                dq6Var2.getMessagesController().O1().q0(dq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b4 = 28;
                                dq6Var2.R = new de7(dq6Var2, arrayList, z9, b4);
                                z95 z95Var = new z95(dq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? b41.b0(dq6Var2).L(R.raw.contact_check, pf6.G(i2, "StorySavedTitle", new Object[0]), pf6.M0(2131744124, null), pf6.M0(2131743528, null), z95Var).j() : b41.b0(dq6Var2).J(R.raw.chats_archived, pf6.G(i2, "StoryArchived", new Object[0]), pf6.M0(2131743528, null), 5000, false, z95Var).j()).w = new x96(dq6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
            ira iraVar2 = this.s;
            a8 d2 = iraVar2.d(7, 0, null, pf6.M0(2131748395, null), true, true, iraVar2.n0);
            this.y = d2;
            d2.setChecked(this.F);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: zp6
                public final /* synthetic */ dq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    qbb qbbVar;
                    qbb qbbVar2;
                    qbb qbbVar3;
                    qbb qbbVar4;
                    int i2;
                    byte b32 = b2;
                    vx0 vx0Var = vx0.E;
                    dq6 dq6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean O1 = dq6Var.S.O1(null, null);
                            if (O1 != null) {
                                dq6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = dq6Var.S.P1(null, null);
                            if (P1 != null) {
                                dq6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = dq6Var.E;
                            if (z && !dq6Var.F) {
                                vx0Var.a();
                                a8 a8Var = dq6Var.x;
                                int i3 = -dq6Var.G;
                                dq6Var.G = i3;
                                ol.B3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = dq6Var.x;
                                boolean z2 = !z;
                                dq6Var.E = z2;
                                a8Var2.setChecked(z2);
                                cq6 cq6Var2 = dq6Var.S;
                                boolean z3 = dq6Var.E;
                                boolean z4 = dq6Var.F;
                                dna dnaVar = cq6Var2.f0;
                                if (dnaVar != null && (qbbVar2 = dnaVar.s) != null) {
                                    qbbVar2.n = z3;
                                    qbbVar2.o = z4;
                                    qbbVar2.d(true);
                                }
                                pla plaVar = cq6Var2.h0;
                                if (plaVar != null && (qbbVar = plaVar.s) != null) {
                                    qbbVar.n = z3;
                                    qbbVar.o = z4;
                                    qbbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = dq6Var.F;
                            if (z5 && !dq6Var.E) {
                                vx0Var.a();
                                a8 a8Var3 = dq6Var.y;
                                int i4 = -dq6Var.G;
                                dq6Var.G = i4;
                                ol.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = dq6Var.y;
                                boolean z6 = !z5;
                                dq6Var.F = z6;
                                a8Var4.setChecked(z6);
                                cq6 cq6Var3 = dq6Var.S;
                                boolean z7 = dq6Var.E;
                                boolean z8 = dq6Var.F;
                                dna dnaVar2 = cq6Var3.f0;
                                if (dnaVar2 != null && (qbbVar4 = dnaVar2.s) != null) {
                                    qbbVar4.n = z7;
                                    qbbVar4.o = z8;
                                    qbbVar4.d(true);
                                }
                                pla plaVar2 = cq6Var3.h0;
                                if (plaVar2 != null && (qbbVar3 = plaVar2.s) != null) {
                                    qbbVar3.n = z7;
                                    qbbVar3.o = z8;
                                    qbbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            dq6 dq6Var2 = this.b;
                            de7 de7Var = dq6Var2.R;
                            if (de7Var != null) {
                                de7Var.run();
                                dq6Var2.R = null;
                            }
                            t31.e();
                            boolean z9 = dq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (dq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < dq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((t87) dq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            dq6Var2.S.E(false);
                            if (z9) {
                                dq6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                dq6Var2.getMessagesController().O1().q0(dq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b4 = 28;
                                dq6Var2.R = new de7(dq6Var2, arrayList, z9, b4);
                                z95 z95Var = new z95(dq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? b41.b0(dq6Var2).L(R.raw.contact_check, pf6.G(i2, "StorySavedTitle", new Object[0]), pf6.M0(2131744124, null), pf6.M0(2131743528, null), z95Var).j() : b41.b0(dq6Var2).J(R.raw.chats_archived, pf6.G(i2, "StoryArchived", new Object[0]), pf6.M0(2131743528, null), 5000, false, z95Var).j()).w = new x96(dq6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        int i2 = this.a;
        e35[] e35VarArr = this.L;
        if (i2 == 1) {
            hn6 hn6Var = new hn6(context, getResourceProvider());
            this.K = hn6Var;
            hn6Var.setClipChildren(false);
            this.K.setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), ol.M(12.0f));
            e35VarArr[0] = e35.c(context, getResourceProvider(), d35.S, 2131746365);
            e35VarArr[1] = e35.c(context, getResourceProvider(), d35.T, 2131746341);
            for (int i3 = 0; i3 < e35VarArr.length; i3++) {
                e35VarArr[i3].setOnClickListener(new w0(this, i3, (byte) 11));
                this.K.addView(e35VarArr[i3]);
                this.K.j(e35VarArr[i3], true, false);
            }
            ch0Var = baseSimpleGlass;
            gm0 c = ch0Var.c.c(this.K, i0e.g(getResourceProvider()), false);
            op8.r(c, ol.M(28.0f), 7.666f);
            this.K.setBackground(c);
            a66Var.addView(this.K, tye.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.N = frameLayout;
            frameLayout.setPadding(ol.M(16.0f), ol.M(8.0f), ol.M(16.0f), ol.M(8.0f));
            a61 a61Var = new a61(getResourceProvider(), context, true);
            this.O = a61Var;
            a61Var.i(pf6.M0(2131745624, null), false, true);
            this.O.setShowZero(true);
            this.O.c(0, false);
            this.O.setEnabled(false);
            final byte b4 = 4;
            this.O.setOnClickListener(new View.OnClickListener(this) { // from class: zp6
                public final /* synthetic */ dq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    qbb qbbVar;
                    qbb qbbVar2;
                    qbb qbbVar3;
                    qbb qbbVar4;
                    int i22;
                    byte b32 = b4;
                    vx0 vx0Var = vx0.E;
                    dq6 dq6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean O1 = dq6Var.S.O1(null, null);
                            if (O1 != null) {
                                dq6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = dq6Var.S.P1(null, null);
                            if (P1 != null) {
                                dq6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = dq6Var.E;
                            if (z && !dq6Var.F) {
                                vx0Var.a();
                                a8 a8Var = dq6Var.x;
                                int i32 = -dq6Var.G;
                                dq6Var.G = i32;
                                ol.B3(i32, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = dq6Var.x;
                                boolean z2 = !z;
                                dq6Var.E = z2;
                                a8Var2.setChecked(z2);
                                cq6 cq6Var2 = dq6Var.S;
                                boolean z3 = dq6Var.E;
                                boolean z4 = dq6Var.F;
                                dna dnaVar = cq6Var2.f0;
                                if (dnaVar != null && (qbbVar2 = dnaVar.s) != null) {
                                    qbbVar2.n = z3;
                                    qbbVar2.o = z4;
                                    qbbVar2.d(true);
                                }
                                pla plaVar = cq6Var2.h0;
                                if (plaVar != null && (qbbVar = plaVar.s) != null) {
                                    qbbVar.n = z3;
                                    qbbVar.o = z4;
                                    qbbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = dq6Var.F;
                            if (z5 && !dq6Var.E) {
                                vx0Var.a();
                                a8 a8Var3 = dq6Var.y;
                                int i4 = -dq6Var.G;
                                dq6Var.G = i4;
                                ol.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = dq6Var.y;
                                boolean z6 = !z5;
                                dq6Var.F = z6;
                                a8Var4.setChecked(z6);
                                cq6 cq6Var3 = dq6Var.S;
                                boolean z7 = dq6Var.E;
                                boolean z8 = dq6Var.F;
                                dna dnaVar2 = cq6Var3.f0;
                                if (dnaVar2 != null && (qbbVar4 = dnaVar2.s) != null) {
                                    qbbVar4.n = z7;
                                    qbbVar4.o = z8;
                                    qbbVar4.d(true);
                                }
                                pla plaVar2 = cq6Var3.h0;
                                if (plaVar2 != null && (qbbVar3 = plaVar2.s) != null) {
                                    qbbVar3.n = z7;
                                    qbbVar3.o = z8;
                                    qbbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            dq6 dq6Var2 = this.b;
                            de7 de7Var = dq6Var2.R;
                            if (de7Var != null) {
                                de7Var.run();
                                dq6Var2.R = null;
                            }
                            t31.e();
                            boolean z9 = dq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (dq6Var2.w != null) {
                                i22 = 0;
                                for (int i5 = 0; i5 < dq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((t87) dq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i22++;
                                    }
                                }
                            } else {
                                i22 = 0;
                            }
                            dq6Var2.S.E(false);
                            if (z9) {
                                dq6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                dq6Var2.getMessagesController().O1().q0(dq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b42 = 28;
                                dq6Var2.R = new de7(dq6Var2, arrayList, z9, b42);
                                z95 z95Var = new z95(dq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? b41.b0(dq6Var2).L(R.raw.contact_check, pf6.G(i22, "StorySavedTitle", new Object[0]), pf6.M0(2131744124, null), pf6.M0(2131743528, null), z95Var).j() : b41.b0(dq6Var2).J(R.raw.chats_archived, pf6.G(i22, "StoryArchived", new Object[0]), pf6.M0(2131743528, null), 5000, false, z95Var).j()).w = new x96(dq6Var2, zArr2, b42);
                                break;
                            }
                            break;
                    }
                }
            });
            this.N.addView(this.O, tye.c(56.0f, -1));
            this.N.setVisibility(4);
            a66Var.addView(this.N, tye.e(-1, 72, 80));
            this.P = new cn0(0, new aq6(this, b), j63.h, 320L, false);
            setBulletinDelegate(new sy(this, (byte) 12));
        } else {
            ch0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.Q = view;
        this.S.e(view);
        View view2 = this.Q;
        view2.setBackground(ch0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(ch0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        hn6 hn6Var2 = this.K;
        a66Var.addView(view4, hn6Var2 != null ? a66Var.indexOfChild(hn6Var2) : a66Var.getChildCount(), tye.e(-1, 0, 80));
        ch0Var.k(a66Var, this.simpleActionBar, getResourceProvider());
        ch0Var.o = new bh0(this, a66Var, (byte) 6);
        this.S.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        g0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(pf6.H(' ', "FoundStories", i));
        }
        b0();
        f0();
        if (this.a == 1) {
            r13 = this.T != 9 ? (byte) 0 : (byte) 1;
            hn6 hn6Var3 = this.K;
            if (hn6Var3 != null && this.M != r13) {
                this.M = r13;
                hn6Var3.r(e35VarArr[r13], false);
            }
        }
        return a66Var;
    }

    public final boolean d0() {
        int i = this.a;
        return i == 1 || i == 2;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.E0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            cq6 cq6Var = this.S;
            if (cq6Var != null) {
                cq6Var.setUserInfo(userFull);
            }
        }
    }

    public final void e0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    public final void f0() {
        int i;
        cq6 cq6Var = this.S;
        if (cq6Var == null || this.simpleActionBar == null) {
            return;
        }
        int closestTab = cq6Var.getClosestTab();
        if (this.a != 3 || closestTab == 8) {
            int[] iArr = this.b.c;
            boolean z = pf6.a0;
            if (closestTab == 8 || closestTab == 9) {
                a8 a8Var = this.J;
                if (a8Var != null) {
                    a8Var.setEnabled(this.S.t());
                    a8 a8Var2 = this.J;
                    a8Var2.setAlpha(a8Var2.isEnabled() ? 1.0f : 0.5f);
                }
                a8 a8Var3 = this.I;
                if (a8Var3 != null) {
                    a8Var3.setEnabled(this.S.s());
                    a8 a8Var4 = this.I;
                    a8Var4.setAlpha(a8Var4.isEnabled() ? 1.0f : 0.5f);
                }
                int W = this.S.W(closestTab);
                if (this.a == 3) {
                    if (W > 0) {
                        e0(pf6.H(' ', "FoundStories", W));
                    }
                } else if (closestTab == 8) {
                    e0(W > 0 ? pf6.G(W, "ProfileMyStoriesCount", new Object[0]) : null);
                } else {
                    e0(W > 0 ? pf6.G(W, "ProfileStoriesArchiveCount", new Object[0]) : null);
                }
                g0(true);
                ira iraVar = this.s;
                if (iraVar != null) {
                    iraVar.Y(W > 0, true);
                }
                a61 a61Var = this.O;
                if (a61Var != null) {
                    boolean z2 = !z && this.V == closestTab;
                    if (closestTab == 8) {
                        SparseArray sparseArray = this.w;
                        a61Var.i(pf6.G(sparseArray == null ? 0 : sparseArray.size(), "ArchiveStories", new Object[0]), z2, true);
                    } else {
                        a61Var.i(pf6.M0(2131745624, null), z2, true);
                    }
                    this.V = closestTab;
                }
                a8 a8Var5 = this.H;
                if (a8Var5 != null) {
                    boolean z3 = W > 0;
                    a8Var5.setEnabled(z3);
                    this.H.setAlpha(z3 ? 1.0f : 0.5f);
                    return;
                }
                return;
            }
            if (closestTab == 11) {
                e0(pf6.G(getMessagesController().F1().c(), "SavedDialogsTabCount", new Object[0]));
                return;
            }
            if (closestTab >= 0) {
                if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                    if (closestTab == 0) {
                        if (this.S.getPhotosVideosTypeFilter() == 1) {
                            e0(pf6.G(iArr[6], "Photos", new Object[0]));
                            return;
                        } else if (this.S.getPhotosVideosTypeFilter() == 2) {
                            e0(pf6.G(iArr[7], "Videos", new Object[0]));
                            return;
                        } else {
                            e0(pf6.G(iArr[0], "Media", new Object[0]));
                            return;
                        }
                    }
                    if (closestTab == 1) {
                        e0(pf6.G(iArr[1], "Files", new Object[0]));
                        return;
                    }
                    if (closestTab == 2) {
                        e0(pf6.G(iArr[2], "Voice", new Object[0]));
                        return;
                    }
                    if (closestTab == 3) {
                        e0(pf6.G(iArr[3], "Links", new Object[0]));
                        return;
                    }
                    if (closestTab == 4) {
                        e0(pf6.G(iArr[4], "MusicFiles", new Object[0]));
                        return;
                    }
                    if (closestTab == 5) {
                        e0(pf6.G(iArr[5], "GIFs", new Object[0]));
                        return;
                    }
                    if (closestTab == 15 && (i = iArr[8]) >= 0) {
                        e0(pf6.G(i, "ProfilePollsCount", new Object[0]));
                    } else if (closestTab == 10) {
                        bg7 L0 = zg7.s1(this.currentAccount).L0(this.e);
                        e0(pf6.G(L0 == null ? 0 : L0.b.size() + L0.c, "Channels", new Object[0]));
                    }
                }
            }
        }
    }

    public final void g0(boolean z) {
        String str;
        int i = this.a;
        boolean z2 = true;
        if (i == 3) {
            str = this.h;
        } else {
            if (i == 2) {
                str = pf6.M0(2131746348, null);
            } else if (i == 1) {
                cq6 cq6Var = this.S;
                if (cq6Var != null && cq6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                str = pf6.M0(z2 ? 2131746348 : 2131746369, null);
            } else {
                long j = (this.f == 0 || this.e != getUserConfig().e()) ? this.e : this.f;
                if (j == 2666000) {
                    str = pf6.M0(2131754237, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = pf6.M0(2131748046, null);
                } else if (uh3.B(j)) {
                    TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                    TLRPC.User X1 = a1 != null ? getMessagesController().X1(Long.valueOf(a1.user_id)) : null;
                    if (X1 != null) {
                        str = ix2.m(0, X1.first_name, X1.last_name);
                    }
                    str = null;
                } else if (uh3.D(j)) {
                    TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                    if (X12 != null) {
                        str = X12.self ? pf6.M0(2131745616, null) : ix2.m(0, X12.first_name, X12.last_name);
                    }
                    str = null;
                } else {
                    TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
                    if (M0 != null) {
                        str = M0.title;
                    }
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = pf6.M0(2131745130, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.U, str2)) {
            return;
        }
        this.U = str2;
        bra braVar = this.simpleActionBar;
        if (!z) {
            braVar.setTitle(str2);
            return;
        }
        braVar.getClass();
        j63 j63Var = j63.h;
        if (braVar.O()) {
            braVar.c.e(str2, z3, 320L, j63Var);
        } else {
            braVar.setTitle(str2);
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
        arrayList.addAll(this.S.getThemeDescriptions());
        return arrayList;
    }

    public final void h0(boolean z, boolean z2) {
        this.J.setEnabled(z);
        this.J.animate().alpha(z ? 1.0f : 0.5f).start();
        this.I.setEnabled(z2);
        this.I.animate().alpha(z2 ? 1.0f : 0.5f).start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (!this.S.u0()) {
            return false;
        }
        cq6 cq6Var = this.S;
        return cq6Var.getSelectedTab() == cq6Var.L0.getFirstTabId();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            cq6 cq6Var = this.S;
            if (!cq6Var.F1) {
                return super.onBackPressed(z);
            }
            if (z) {
                cq6Var.E(false);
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
        this.T = getArguments().getInt("start_from", i == 2 ? 9 : i == 1 ? 8 : 0);
        getNotificationCenter().b(this, es7.E0);
        getNotificationCenter().b(this, es7.i5);
        getNotificationCenter().b(this, es7.a3);
        if (uh3.D(this.e) && this.f == 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e));
            if (mhc.D(X1)) {
                getMessagesController().n3(this.classGuid, X1, false);
                this.d = getMessagesController().Y1(this.e);
            }
        }
        moa moaVar = this.b;
        if (moaVar == null) {
            moaVar = new moa(this);
            this.b = moaVar;
        }
        moaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, es7.E0);
        getNotificationCenter().n(this, es7.i5);
        getNotificationCenter().n(this, es7.a3);
        de7 de7Var = this.R;
        if (de7Var != null) {
            this.R = null;
            ol.d3(de7Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        b0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
