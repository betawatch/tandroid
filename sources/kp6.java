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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kp6 extends e implements xna, dn4, jr7 {
    public boolean E;
    public boolean F;
    public int G;
    public a8 H;
    public a8 I;
    public a8 J;
    public om6 K;
    public final k25[] L;
    public int M;
    public FrameLayout N;
    public o51 O;
    public qm0 P;
    public View Q;
    public kd7 R;
    public jp6 S;
    public int T;
    public String U;
    public int V;
    public int a;
    public wna b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public rqa s;
    public SparseArray w;
    public a8 x;
    public a8 y;

    public kp6(Bundle bundle, wna wnaVar) {
        super(bundle);
        this.E = true;
        this.F = true;
        this.G = -12;
        this.L = new k25[2];
        this.M = -1;
        this.b = wnaVar;
    }

    @Override // dn4
    public final List E() {
        Activity parentActivity = getParentActivity();
        bq3 bq3Var = uha.m;
        return Arrays.asList(new cn4((parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false) ? "Disable" : "Enable").concat(" shape detector learning debug"), new fp6(this, (byte) 1)));
    }

    @Override // xna
    public final void Q() {
        wna wnaVar;
        jp6 jp6Var = this.S;
        if (jp6Var != null && (wnaVar = this.b) != null) {
            jp6Var.setNewMediaCounts(wnaVar.c);
        }
        e0();
    }

    public final void a0() {
        if (this.S == null) {
            return;
        }
        int i = 0;
        int M = this.K != null ? gl.M(72.0f) : 0;
        jp6 jp6Var = this.S;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = eoa.t2;
        jp6Var.i1(pg0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - gl.M(6.666f), pg0.g(this.mSystemInsets.b), pg0.g(this.mSystemInsets.d + M), this.mSystemInsets.d + M);
        if (this.Q != null) {
            int topPanelShift = this.S.getTopPanelShift() + gl.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            if (i2 < gl.M(40.0f) && M <= 0) {
                i = 8;
            }
            view2.setVisibility(i);
            this.navigationBarFadeView.requestLayout();
        }
        b0();
    }

    public final void b0() {
        if (this.K == null) {
            return;
        }
        float f = this.P.e;
        float M = gl.M(72.0f) + this.mSystemInsets.d;
        this.K.setTranslationY((M * f) + (-r2));
        float f2 = 1.0f - f;
        this.K.setAlpha(f2);
        this.K.setVisibility(f < 1.0f ? 0 : 4);
        this.N.setTranslationY((M * f2) + (-this.mSystemInsets.d));
        this.N.setAlpha(f);
        this.N.setVisibility(f > 0.0f ? 0 : 4);
    }

    public final boolean c0() {
        int i = this.a;
        return i == 1 || i == 2;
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
        pg0 pg0Var;
        int i;
        setHasOwnBackground(true);
        final byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new qd0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ev5(this, (byte) 8));
        g56 g56Var = new g56((byte) 4, context, this);
        this.fragmentView = g56Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().F1().b && getMessagesController().F1().e()) {
            this.T = 11;
        }
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        jp6 jp6Var = new jp6(this, context, this.e, this.b, this.c, this.d, this.T, this, new ip6(this), getResourceProvider(), baseSimpleGlass.c);
        this.S = jp6Var;
        jp6Var.setOnTopPanelShiftChanged(new fp6(this, b));
        this.S.L0.setOpen(true);
        this.S.setPinnedToTop(true);
        g56Var.addView(this.S, uxe.c(-1.0f, -1));
        final byte b2 = 3;
        if (c0()) {
            rqa a = this.simpleActionBar.F().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(ve6.M0(2131754834, null));
            this.s.Y(false, false);
            a8 e = this.s.e(8, R.drawable.msg_zoomin, ve6.M0(2131748396, null));
            this.I = e;
            e.setOnClickListener(new View.OnClickListener(this) { // from class: gp6
                public final /* synthetic */ kp6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    wab wabVar;
                    wab wabVar2;
                    wab wabVar3;
                    wab wabVar4;
                    int i2;
                    byte b3 = b;
                    jx0 jx0Var = jx0.E;
                    kp6 kp6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean O1 = kp6Var.S.O1(null, null);
                            if (O1 != null) {
                                kp6Var.g0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = kp6Var.S.P1(null, null);
                            if (P1 != null) {
                                kp6Var.g0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = kp6Var.E;
                            if (z && !kp6Var.F) {
                                jx0Var.a();
                                a8 a8Var = kp6Var.x;
                                int i3 = -kp6Var.G;
                                kp6Var.G = i3;
                                gl.B3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = kp6Var.x;
                                boolean z2 = !z;
                                kp6Var.E = z2;
                                a8Var2.setChecked(z2);
                                jp6 jp6Var2 = kp6Var.S;
                                boolean z3 = kp6Var.E;
                                boolean z4 = kp6Var.F;
                                oma omaVar = jp6Var2.f0;
                                if (omaVar != null && (wabVar2 = omaVar.s) != null) {
                                    wabVar2.n = z3;
                                    wabVar2.o = z4;
                                    wabVar2.d(true);
                                }
                                zka zkaVar = jp6Var2.h0;
                                if (zkaVar != null && (wabVar = zkaVar.s) != null) {
                                    wabVar.n = z3;
                                    wabVar.o = z4;
                                    wabVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = kp6Var.F;
                            if (z5 && !kp6Var.E) {
                                jx0Var.a();
                                a8 a8Var3 = kp6Var.y;
                                int i4 = -kp6Var.G;
                                kp6Var.G = i4;
                                gl.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = kp6Var.y;
                                boolean z6 = !z5;
                                kp6Var.F = z6;
                                a8Var4.setChecked(z6);
                                jp6 jp6Var3 = kp6Var.S;
                                boolean z7 = kp6Var.E;
                                boolean z8 = kp6Var.F;
                                oma omaVar2 = jp6Var3.f0;
                                if (omaVar2 != null && (wabVar4 = omaVar2.s) != null) {
                                    wabVar4.n = z7;
                                    wabVar4.o = z8;
                                    wabVar4.d(true);
                                }
                                zka zkaVar2 = jp6Var3.h0;
                                if (zkaVar2 != null && (wabVar3 = zkaVar2.s) != null) {
                                    wabVar3.n = z7;
                                    wabVar3.o = z8;
                                    wabVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            kp6 kp6Var2 = this.b;
                            kd7 kd7Var = kp6Var2.R;
                            if (kd7Var != null) {
                                kd7Var.run();
                                kp6Var2.R = null;
                            }
                            h31.e();
                            boolean z9 = kp6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (kp6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < kp6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((a87) kp6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            kp6Var2.S.E(false);
                            if (z9) {
                                kp6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                kp6Var2.getMessagesController().O1().q0(kp6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b4 = 28;
                                kp6Var2.R = new kd7(kp6Var2, arrayList, z9, b4);
                                f95 f95Var = new f95(kp6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? p31.b0(kp6Var2).L(R.raw.contact_check, ve6.G(i2, "StorySavedTitle", new Object[0]), ve6.M0(2131744130, null), ve6.M0(2131743534, null), f95Var).j() : p31.b0(kp6Var2).J(R.raw.chats_archived, ve6.G(i2, "StoryArchived", new Object[0]), ve6.M0(2131743534, null), 5000, false, f95Var).j()).w = new d96(kp6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
            a8 e2 = this.s.e(9, R.drawable.msg_zoomout, ve6.M0(2131748395, null));
            this.J = e2;
            e2.setOnClickListener(new View.OnClickListener(this) { // from class: gp6
                public final /* synthetic */ kp6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    wab wabVar;
                    wab wabVar2;
                    wab wabVar3;
                    wab wabVar4;
                    int i2;
                    byte b3 = r2;
                    jx0 jx0Var = jx0.E;
                    kp6 kp6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean O1 = kp6Var.S.O1(null, null);
                            if (O1 != null) {
                                kp6Var.g0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = kp6Var.S.P1(null, null);
                            if (P1 != null) {
                                kp6Var.g0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = kp6Var.E;
                            if (z && !kp6Var.F) {
                                jx0Var.a();
                                a8 a8Var = kp6Var.x;
                                int i3 = -kp6Var.G;
                                kp6Var.G = i3;
                                gl.B3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = kp6Var.x;
                                boolean z2 = !z;
                                kp6Var.E = z2;
                                a8Var2.setChecked(z2);
                                jp6 jp6Var2 = kp6Var.S;
                                boolean z3 = kp6Var.E;
                                boolean z4 = kp6Var.F;
                                oma omaVar = jp6Var2.f0;
                                if (omaVar != null && (wabVar2 = omaVar.s) != null) {
                                    wabVar2.n = z3;
                                    wabVar2.o = z4;
                                    wabVar2.d(true);
                                }
                                zka zkaVar = jp6Var2.h0;
                                if (zkaVar != null && (wabVar = zkaVar.s) != null) {
                                    wabVar.n = z3;
                                    wabVar.o = z4;
                                    wabVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = kp6Var.F;
                            if (z5 && !kp6Var.E) {
                                jx0Var.a();
                                a8 a8Var3 = kp6Var.y;
                                int i4 = -kp6Var.G;
                                kp6Var.G = i4;
                                gl.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = kp6Var.y;
                                boolean z6 = !z5;
                                kp6Var.F = z6;
                                a8Var4.setChecked(z6);
                                jp6 jp6Var3 = kp6Var.S;
                                boolean z7 = kp6Var.E;
                                boolean z8 = kp6Var.F;
                                oma omaVar2 = jp6Var3.f0;
                                if (omaVar2 != null && (wabVar4 = omaVar2.s) != null) {
                                    wabVar4.n = z7;
                                    wabVar4.o = z8;
                                    wabVar4.d(true);
                                }
                                zka zkaVar2 = jp6Var3.h0;
                                if (zkaVar2 != null && (wabVar3 = zkaVar2.s) != null) {
                                    wabVar3.n = z7;
                                    wabVar3.o = z8;
                                    wabVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            kp6 kp6Var2 = this.b;
                            kd7 kd7Var = kp6Var2.R;
                            if (kd7Var != null) {
                                kd7Var.run();
                                kp6Var2.R = null;
                            }
                            h31.e();
                            boolean z9 = kp6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (kp6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < kp6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((a87) kp6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            kp6Var2.S.E(false);
                            if (z9) {
                                kp6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                kp6Var2.getMessagesController().O1().q0(kp6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b4 = 28;
                                kp6Var2.R = new kd7(kp6Var2, arrayList, z9, b4);
                                f95 f95Var = new f95(kp6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? p31.b0(kp6Var2).L(R.raw.contact_check, ve6.G(i2, "StorySavedTitle", new Object[0]), ve6.M0(2131744130, null), ve6.M0(2131743534, null), f95Var).j() : p31.b0(kp6Var2).J(R.raw.chats_archived, ve6.G(i2, "StoryArchived", new Object[0]), ve6.M0(2131743534, null), 5000, false, f95Var).j()).w = new d96(kp6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
            a8 e3 = this.s.e(10, R.drawable.msg_calendar2, ve6.M0(2131752615, null));
            this.H = e3;
            e3.setEnabled(false);
            this.H.setAlpha(0.5f);
            this.s.a(-1);
            rqa rqaVar = this.s;
            a8 d = rqaVar.d(6, 0, null, ve6.M0(2131748399, null), true, true, rqaVar.n0);
            this.x = d;
            d.setChecked(this.E);
            final byte b3 = 2;
            this.x.setOnClickListener(new View.OnClickListener(this) { // from class: gp6
                public final /* synthetic */ kp6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    wab wabVar;
                    wab wabVar2;
                    wab wabVar3;
                    wab wabVar4;
                    int i2;
                    byte b32 = b3;
                    jx0 jx0Var = jx0.E;
                    kp6 kp6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean O1 = kp6Var.S.O1(null, null);
                            if (O1 != null) {
                                kp6Var.g0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = kp6Var.S.P1(null, null);
                            if (P1 != null) {
                                kp6Var.g0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = kp6Var.E;
                            if (z && !kp6Var.F) {
                                jx0Var.a();
                                a8 a8Var = kp6Var.x;
                                int i3 = -kp6Var.G;
                                kp6Var.G = i3;
                                gl.B3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = kp6Var.x;
                                boolean z2 = !z;
                                kp6Var.E = z2;
                                a8Var2.setChecked(z2);
                                jp6 jp6Var2 = kp6Var.S;
                                boolean z3 = kp6Var.E;
                                boolean z4 = kp6Var.F;
                                oma omaVar = jp6Var2.f0;
                                if (omaVar != null && (wabVar2 = omaVar.s) != null) {
                                    wabVar2.n = z3;
                                    wabVar2.o = z4;
                                    wabVar2.d(true);
                                }
                                zka zkaVar = jp6Var2.h0;
                                if (zkaVar != null && (wabVar = zkaVar.s) != null) {
                                    wabVar.n = z3;
                                    wabVar.o = z4;
                                    wabVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = kp6Var.F;
                            if (z5 && !kp6Var.E) {
                                jx0Var.a();
                                a8 a8Var3 = kp6Var.y;
                                int i4 = -kp6Var.G;
                                kp6Var.G = i4;
                                gl.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = kp6Var.y;
                                boolean z6 = !z5;
                                kp6Var.F = z6;
                                a8Var4.setChecked(z6);
                                jp6 jp6Var3 = kp6Var.S;
                                boolean z7 = kp6Var.E;
                                boolean z8 = kp6Var.F;
                                oma omaVar2 = jp6Var3.f0;
                                if (omaVar2 != null && (wabVar4 = omaVar2.s) != null) {
                                    wabVar4.n = z7;
                                    wabVar4.o = z8;
                                    wabVar4.d(true);
                                }
                                zka zkaVar2 = jp6Var3.h0;
                                if (zkaVar2 != null && (wabVar3 = zkaVar2.s) != null) {
                                    wabVar3.n = z7;
                                    wabVar3.o = z8;
                                    wabVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            kp6 kp6Var2 = this.b;
                            kd7 kd7Var = kp6Var2.R;
                            if (kd7Var != null) {
                                kd7Var.run();
                                kp6Var2.R = null;
                            }
                            h31.e();
                            boolean z9 = kp6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (kp6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < kp6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((a87) kp6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            kp6Var2.S.E(false);
                            if (z9) {
                                kp6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                kp6Var2.getMessagesController().O1().q0(kp6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b4 = 28;
                                kp6Var2.R = new kd7(kp6Var2, arrayList, z9, b4);
                                f95 f95Var = new f95(kp6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? p31.b0(kp6Var2).L(R.raw.contact_check, ve6.G(i2, "StorySavedTitle", new Object[0]), ve6.M0(2131744130, null), ve6.M0(2131743534, null), f95Var).j() : p31.b0(kp6Var2).J(R.raw.chats_archived, ve6.G(i2, "StoryArchived", new Object[0]), ve6.M0(2131743534, null), 5000, false, f95Var).j()).w = new d96(kp6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
            rqa rqaVar2 = this.s;
            a8 d2 = rqaVar2.d(7, 0, null, ve6.M0(2131748398, null), true, true, rqaVar2.n0);
            this.y = d2;
            d2.setChecked(this.F);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: gp6
                public final /* synthetic */ kp6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    wab wabVar;
                    wab wabVar2;
                    wab wabVar3;
                    wab wabVar4;
                    int i2;
                    byte b32 = b2;
                    jx0 jx0Var = jx0.E;
                    kp6 kp6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean O1 = kp6Var.S.O1(null, null);
                            if (O1 != null) {
                                kp6Var.g0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = kp6Var.S.P1(null, null);
                            if (P1 != null) {
                                kp6Var.g0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = kp6Var.E;
                            if (z && !kp6Var.F) {
                                jx0Var.a();
                                a8 a8Var = kp6Var.x;
                                int i3 = -kp6Var.G;
                                kp6Var.G = i3;
                                gl.B3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = kp6Var.x;
                                boolean z2 = !z;
                                kp6Var.E = z2;
                                a8Var2.setChecked(z2);
                                jp6 jp6Var2 = kp6Var.S;
                                boolean z3 = kp6Var.E;
                                boolean z4 = kp6Var.F;
                                oma omaVar = jp6Var2.f0;
                                if (omaVar != null && (wabVar2 = omaVar.s) != null) {
                                    wabVar2.n = z3;
                                    wabVar2.o = z4;
                                    wabVar2.d(true);
                                }
                                zka zkaVar = jp6Var2.h0;
                                if (zkaVar != null && (wabVar = zkaVar.s) != null) {
                                    wabVar.n = z3;
                                    wabVar.o = z4;
                                    wabVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = kp6Var.F;
                            if (z5 && !kp6Var.E) {
                                jx0Var.a();
                                a8 a8Var3 = kp6Var.y;
                                int i4 = -kp6Var.G;
                                kp6Var.G = i4;
                                gl.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = kp6Var.y;
                                boolean z6 = !z5;
                                kp6Var.F = z6;
                                a8Var4.setChecked(z6);
                                jp6 jp6Var3 = kp6Var.S;
                                boolean z7 = kp6Var.E;
                                boolean z8 = kp6Var.F;
                                oma omaVar2 = jp6Var3.f0;
                                if (omaVar2 != null && (wabVar4 = omaVar2.s) != null) {
                                    wabVar4.n = z7;
                                    wabVar4.o = z8;
                                    wabVar4.d(true);
                                }
                                zka zkaVar2 = jp6Var3.h0;
                                if (zkaVar2 != null && (wabVar3 = zkaVar2.s) != null) {
                                    wabVar3.n = z7;
                                    wabVar3.o = z8;
                                    wabVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            kp6 kp6Var2 = this.b;
                            kd7 kd7Var = kp6Var2.R;
                            if (kd7Var != null) {
                                kd7Var.run();
                                kp6Var2.R = null;
                            }
                            h31.e();
                            boolean z9 = kp6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (kp6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < kp6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((a87) kp6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            kp6Var2.S.E(false);
                            if (z9) {
                                kp6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                kp6Var2.getMessagesController().O1().q0(kp6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b4 = 28;
                                kp6Var2.R = new kd7(kp6Var2, arrayList, z9, b4);
                                f95 f95Var = new f95(kp6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? p31.b0(kp6Var2).L(R.raw.contact_check, ve6.G(i2, "StorySavedTitle", new Object[0]), ve6.M0(2131744130, null), ve6.M0(2131743534, null), f95Var).j() : p31.b0(kp6Var2).J(R.raw.chats_archived, ve6.G(i2, "StoryArchived", new Object[0]), ve6.M0(2131743534, null), 5000, false, f95Var).j()).w = new d96(kp6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        int i2 = this.a;
        k25[] k25VarArr = this.L;
        if (i2 == 1) {
            om6 om6Var = new om6(context, getResourceProvider());
            this.K = om6Var;
            om6Var.setClipChildren(false);
            this.K.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
            k25VarArr[0] = k25.c(context, getResourceProvider(), j25.S, 2131746370);
            k25VarArr[1] = k25.c(context, getResourceProvider(), j25.T, 2131746346);
            for (int i3 = 0; i3 < k25VarArr.length; i3++) {
                k25VarArr[i3].setOnClickListener(new w0(this, i3, (byte) 11));
                this.K.addView(k25VarArr[i3]);
                this.K.j(k25VarArr[i3], true, false);
            }
            pg0Var = baseSimpleGlass;
            ul0 c = pg0Var.c.c(this.K, hzd.g(getResourceProvider()), false);
            yo8.r(c, gl.M(28.0f), 7.666f);
            this.K.setBackground(c);
            g56Var.addView(this.K, uxe.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.N = frameLayout;
            frameLayout.setPadding(gl.M(16.0f), gl.M(8.0f), gl.M(16.0f), gl.M(8.0f));
            o51 o51Var = new o51(getResourceProvider(), context, true);
            this.O = o51Var;
            o51Var.i(ve6.M0(2131745629, null), false, true);
            this.O.setShowZero(true);
            this.O.c(0, false);
            this.O.setEnabled(false);
            final byte b4 = 4;
            this.O.setOnClickListener(new View.OnClickListener(this) { // from class: gp6
                public final /* synthetic */ kp6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    wab wabVar;
                    wab wabVar2;
                    wab wabVar3;
                    wab wabVar4;
                    int i22;
                    byte b32 = b4;
                    jx0 jx0Var = jx0.E;
                    kp6 kp6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean O1 = kp6Var.S.O1(null, null);
                            if (O1 != null) {
                                kp6Var.g0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = kp6Var.S.P1(null, null);
                            if (P1 != null) {
                                kp6Var.g0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = kp6Var.E;
                            if (z && !kp6Var.F) {
                                jx0Var.a();
                                a8 a8Var = kp6Var.x;
                                int i32 = -kp6Var.G;
                                kp6Var.G = i32;
                                gl.B3(i32, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = kp6Var.x;
                                boolean z2 = !z;
                                kp6Var.E = z2;
                                a8Var2.setChecked(z2);
                                jp6 jp6Var2 = kp6Var.S;
                                boolean z3 = kp6Var.E;
                                boolean z4 = kp6Var.F;
                                oma omaVar = jp6Var2.f0;
                                if (omaVar != null && (wabVar2 = omaVar.s) != null) {
                                    wabVar2.n = z3;
                                    wabVar2.o = z4;
                                    wabVar2.d(true);
                                }
                                zka zkaVar = jp6Var2.h0;
                                if (zkaVar != null && (wabVar = zkaVar.s) != null) {
                                    wabVar.n = z3;
                                    wabVar.o = z4;
                                    wabVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = kp6Var.F;
                            if (z5 && !kp6Var.E) {
                                jx0Var.a();
                                a8 a8Var3 = kp6Var.y;
                                int i4 = -kp6Var.G;
                                kp6Var.G = i4;
                                gl.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = kp6Var.y;
                                boolean z6 = !z5;
                                kp6Var.F = z6;
                                a8Var4.setChecked(z6);
                                jp6 jp6Var3 = kp6Var.S;
                                boolean z7 = kp6Var.E;
                                boolean z8 = kp6Var.F;
                                oma omaVar2 = jp6Var3.f0;
                                if (omaVar2 != null && (wabVar4 = omaVar2.s) != null) {
                                    wabVar4.n = z7;
                                    wabVar4.o = z8;
                                    wabVar4.d(true);
                                }
                                zka zkaVar2 = jp6Var3.h0;
                                if (zkaVar2 != null && (wabVar3 = zkaVar2.s) != null) {
                                    wabVar3.n = z7;
                                    wabVar3.o = z8;
                                    wabVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            kp6 kp6Var2 = this.b;
                            kd7 kd7Var = kp6Var2.R;
                            if (kd7Var != null) {
                                kd7Var.run();
                                kp6Var2.R = null;
                            }
                            h31.e();
                            boolean z9 = kp6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (kp6Var2.w != null) {
                                i22 = 0;
                                for (int i5 = 0; i5 < kp6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((a87) kp6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i22++;
                                    }
                                }
                            } else {
                                i22 = 0;
                            }
                            kp6Var2.S.E(false);
                            if (z9) {
                                kp6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                kp6Var2.getMessagesController().O1().q0(kp6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b42 = 28;
                                kp6Var2.R = new kd7(kp6Var2, arrayList, z9, b42);
                                f95 f95Var = new f95(kp6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? p31.b0(kp6Var2).L(R.raw.contact_check, ve6.G(i22, "StorySavedTitle", new Object[0]), ve6.M0(2131744130, null), ve6.M0(2131743534, null), f95Var).j() : p31.b0(kp6Var2).J(R.raw.chats_archived, ve6.G(i22, "StoryArchived", new Object[0]), ve6.M0(2131743534, null), 5000, false, f95Var).j()).w = new d96(kp6Var2, zArr2, b42);
                                break;
                            }
                            break;
                    }
                }
            });
            this.N.addView(this.O, uxe.c(56.0f, -1));
            this.N.setVisibility(4);
            g56Var.addView(this.N, uxe.e(-1, 72, 80));
            this.P = new qm0(0, new hp6(this, b), q53.h, 320L, false);
            setBulletinDelegate(new fy(this, (byte) 12));
        } else {
            pg0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.Q = view;
        this.S.e(view);
        View view2 = this.Q;
        view2.setBackground(pg0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(pg0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        om6 om6Var2 = this.K;
        g56Var.addView(view4, om6Var2 != null ? g56Var.indexOfChild(om6Var2) : g56Var.getChildCount(), uxe.e(-1, 0, 80));
        pg0Var.k(g56Var, this.simpleActionBar, getResourceProvider());
        pg0Var.o = new og0(this, g56Var, (byte) 6);
        this.S.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        f0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(ve6.H(' ', "FoundStories", i));
        }
        a0();
        e0();
        if (this.a == 1) {
            r13 = this.T != 9 ? (byte) 0 : (byte) 1;
            om6 om6Var3 = this.K;
            if (om6Var3 != null && this.M != r13) {
                this.M = r13;
                om6Var3.r(k25VarArr[r13], false);
            }
        }
        return g56Var;
    }

    public final void d0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.E0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            jp6 jp6Var = this.S;
            if (jp6Var != null) {
                jp6Var.setUserInfo(userFull);
            }
        }
    }

    public final void e0() {
        int i;
        jp6 jp6Var = this.S;
        if (jp6Var == null || this.simpleActionBar == null) {
            return;
        }
        int closestTab = jp6Var.getClosestTab();
        if (this.a != 3 || closestTab == 8) {
            int[] iArr = this.b.c;
            boolean z = ve6.a0;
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
                        d0(ve6.H(' ', "FoundStories", W));
                    }
                } else if (closestTab == 8) {
                    d0(W > 0 ? ve6.G(W, "ProfileMyStoriesCount", new Object[0]) : null);
                } else {
                    d0(W > 0 ? ve6.G(W, "ProfileStoriesArchiveCount", new Object[0]) : null);
                }
                f0(true);
                rqa rqaVar = this.s;
                if (rqaVar != null) {
                    rqaVar.Y(W > 0, true);
                }
                o51 o51Var = this.O;
                if (o51Var != null) {
                    boolean z2 = !z && this.V == closestTab;
                    if (closestTab == 8) {
                        SparseArray sparseArray = this.w;
                        o51Var.i(ve6.G(sparseArray == null ? 0 : sparseArray.size(), "ArchiveStories", new Object[0]), z2, true);
                    } else {
                        o51Var.i(ve6.M0(2131745629, null), z2, true);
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
                d0(ve6.G(getMessagesController().F1().c(), "SavedDialogsTabCount", new Object[0]));
                return;
            }
            if (closestTab >= 0) {
                if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                    if (closestTab == 0) {
                        if (this.S.getPhotosVideosTypeFilter() == 1) {
                            d0(ve6.G(iArr[6], "Photos", new Object[0]));
                            return;
                        } else if (this.S.getPhotosVideosTypeFilter() == 2) {
                            d0(ve6.G(iArr[7], "Videos", new Object[0]));
                            return;
                        } else {
                            d0(ve6.G(iArr[0], "Media", new Object[0]));
                            return;
                        }
                    }
                    if (closestTab == 1) {
                        d0(ve6.G(iArr[1], "Files", new Object[0]));
                        return;
                    }
                    if (closestTab == 2) {
                        d0(ve6.G(iArr[2], "Voice", new Object[0]));
                        return;
                    }
                    if (closestTab == 3) {
                        d0(ve6.G(iArr[3], "Links", new Object[0]));
                        return;
                    }
                    if (closestTab == 4) {
                        d0(ve6.G(iArr[4], "MusicFiles", new Object[0]));
                        return;
                    }
                    if (closestTab == 5) {
                        d0(ve6.G(iArr[5], "GIFs", new Object[0]));
                        return;
                    }
                    if (closestTab == 15 && (i = iArr[8]) >= 0) {
                        d0(ve6.G(i, "ProfilePollsCount", new Object[0]));
                    } else if (closestTab == 10) {
                        hf7 L0 = fg7.s1(this.currentAccount).L0(this.e);
                        d0(ve6.G(L0 == null ? 0 : L0.b.size() + L0.c, "Channels", new Object[0]));
                    }
                }
            }
        }
    }

    public final void f0(boolean z) {
        String str;
        int i = this.a;
        boolean z2 = true;
        if (i == 3) {
            str = this.h;
        } else {
            if (i == 2) {
                str = ve6.M0(2131746353, null);
            } else if (i == 1) {
                jp6 jp6Var = this.S;
                if (jp6Var != null && jp6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                str = ve6.M0(z2 ? 2131746353 : 2131746374, null);
            } else {
                long j = (this.f == 0 || this.e != getUserConfig().e()) ? this.e : this.f;
                if (j == 2666000) {
                    str = ve6.M0(2131754237, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = ve6.M0(2131748049, null);
                } else if (bh3.B(j)) {
                    TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                    TLRPC.User X1 = a1 != null ? getMessagesController().X1(Long.valueOf(a1.user_id)) : null;
                    if (X1 != null) {
                        str = pw2.m(0, X1.first_name, X1.last_name);
                    }
                    str = null;
                } else if (bh3.D(j)) {
                    TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                    if (X12 != null) {
                        str = X12.self ? ve6.M0(2131745621, null) : pw2.m(0, X12.first_name, X12.last_name);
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
                    str = ve6.M0(2131745135, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.U, str2)) {
            return;
        }
        this.U = str2;
        kqa kqaVar = this.simpleActionBar;
        if (!z) {
            kqaVar.setTitle(str2);
            return;
        }
        kqaVar.getClass();
        q53 q53Var = q53.h;
        if (kqaVar.O()) {
            kqaVar.c.e(str2, z3, 320L, q53Var);
        } else {
            kqaVar.setTitle(str2);
        }
    }

    public final void g0(boolean z, boolean z2) {
        this.J.setEnabled(z);
        this.J.animate().alpha(z ? 1.0f : 0.5f).start();
        this.I.setEnabled(z2);
        this.I.animate().alpha(z2 ? 1.0f : 0.5f).start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        int navigationBarColor = super.getNavigationBarColor();
        return (getLastStoryViewer() == null || !getLastStoryViewer().x()) ? navigationBarColor : getLastStoryViewer().e(navigationBarColor);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.S.getThemeDescriptions());
        return arrayList;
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
        jp6 jp6Var = this.S;
        return jp6Var.getSelectedTab() == jp6Var.L0.getFirstTabId();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            jp6 jp6Var = this.S;
            if (!jp6Var.F1) {
                return super.onBackPressed(z);
            }
            if (z) {
                jp6Var.E(false);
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
        getNotificationCenter().b(this, nr7.E0);
        getNotificationCenter().b(this, nr7.i5);
        getNotificationCenter().b(this, nr7.a3);
        if (bh3.D(this.e) && this.f == 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e));
            if (ogc.D(X1)) {
                getMessagesController().o3(this.classGuid, X1, false);
                this.d = getMessagesController().Y1(this.e);
            }
        }
        wna wnaVar = this.b;
        if (wnaVar == null) {
            wnaVar = new wna(this);
            this.b = wnaVar;
        }
        wnaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, nr7.E0);
        getNotificationCenter().n(this, nr7.i5);
        getNotificationCenter().n(this, nr7.a3);
        kd7 kd7Var = this.R;
        if (kd7Var != null) {
            this.R = null;
            gl.d3(kd7Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        a0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
