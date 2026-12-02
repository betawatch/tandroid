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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class jp6 extends e implements yna, cn4, kr7 {
    public boolean E;
    public boolean F;
    public int G;
    public a8 H;
    public a8 I;
    public a8 J;
    public nm6 K;
    public final j25[] L;
    public int M;
    public FrameLayout N;
    public o51 O;
    public qm0 P;
    public View Q;
    public kd7 R;
    public ip6 S;
    public int T;
    public String U;
    public int V;
    public int a;
    public xna b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public sqa s;
    public SparseArray w;
    public a8 x;
    public a8 y;

    public jp6(Bundle bundle, xna xnaVar) {
        super(bundle);
        this.E = true;
        this.F = true;
        this.G = -12;
        this.L = new j25[2];
        this.M = -1;
        this.b = xnaVar;
    }

    @Override // cn4
    public final List E() {
        Activity parentActivity = getParentActivity();
        aq3 aq3Var = vha.m;
        return Arrays.asList(new bn4((parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false) ? "Disable" : "Enable").concat(" shape detector learning debug"), new ep6(this, (byte) 1)));
    }

    @Override // yna
    public final void R() {
        xna xnaVar;
        ip6 ip6Var = this.S;
        if (ip6Var != null && (xnaVar = this.b) != null) {
            ip6Var.setNewMediaCounts(xnaVar.c);
        }
        f0();
    }

    public final void b0() {
        if (this.S == null) {
            return;
        }
        int i = 0;
        int M = this.K != null ? gl.M(72.0f) : 0;
        ip6 ip6Var = this.S;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = foa.t2;
        ip6Var.i1(pg0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - gl.M(6.666f), pg0.g(this.mSystemInsets.b), pg0.g(this.mSystemInsets.d + M), this.mSystemInsets.d + M);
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
        c0();
    }

    public final void c0() {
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 8));
        f56 f56Var = new f56((byte) 4, context, this);
        this.fragmentView = f56Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().F1().b && getMessagesController().F1().e()) {
            this.T = 11;
        }
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        ip6 ip6Var = new ip6(this, context, this.e, this.b, this.c, this.d, this.T, this, new hp6(this), getResourceProvider(), baseSimpleGlass.c);
        this.S = ip6Var;
        ip6Var.setOnTopPanelShiftChanged(new ep6(this, b));
        this.S.L0.setOpen(true);
        this.S.setPinnedToTop(true);
        f56Var.addView(this.S, vxe.c(-1.0f, -1));
        final byte b2 = 3;
        if (d0()) {
            sqa a = this.simpleActionBar.F().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(ue6.M0(2131754834, null));
            this.s.Y(false, false);
            a8 e = this.s.e(8, R.drawable.msg_zoomin, ue6.M0(2131748393, null));
            this.I = e;
            e.setOnClickListener(new View.OnClickListener(this) { // from class: fp6
                public final /* synthetic */ jp6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    xab xabVar;
                    xab xabVar2;
                    xab xabVar3;
                    xab xabVar4;
                    int i2;
                    byte b3 = b;
                    jx0 jx0Var = jx0.E;
                    jp6 jp6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean O1 = jp6Var.S.O1(null, null);
                            if (O1 != null) {
                                jp6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = jp6Var.S.P1(null, null);
                            if (P1 != null) {
                                jp6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = jp6Var.E;
                            if (z && !jp6Var.F) {
                                jx0Var.a();
                                a8 a8Var = jp6Var.x;
                                int i3 = -jp6Var.G;
                                jp6Var.G = i3;
                                gl.B3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = jp6Var.x;
                                boolean z2 = !z;
                                jp6Var.E = z2;
                                a8Var2.setChecked(z2);
                                ip6 ip6Var2 = jp6Var.S;
                                boolean z3 = jp6Var.E;
                                boolean z4 = jp6Var.F;
                                oma omaVar = ip6Var2.f0;
                                if (omaVar != null && (xabVar2 = omaVar.s) != null) {
                                    xabVar2.n = z3;
                                    xabVar2.o = z4;
                                    xabVar2.d(true);
                                }
                                ala alaVar = ip6Var2.h0;
                                if (alaVar != null && (xabVar = alaVar.s) != null) {
                                    xabVar.n = z3;
                                    xabVar.o = z4;
                                    xabVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = jp6Var.F;
                            if (z5 && !jp6Var.E) {
                                jx0Var.a();
                                a8 a8Var3 = jp6Var.y;
                                int i4 = -jp6Var.G;
                                jp6Var.G = i4;
                                gl.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = jp6Var.y;
                                boolean z6 = !z5;
                                jp6Var.F = z6;
                                a8Var4.setChecked(z6);
                                ip6 ip6Var3 = jp6Var.S;
                                boolean z7 = jp6Var.E;
                                boolean z8 = jp6Var.F;
                                oma omaVar2 = ip6Var3.f0;
                                if (omaVar2 != null && (xabVar4 = omaVar2.s) != null) {
                                    xabVar4.n = z7;
                                    xabVar4.o = z8;
                                    xabVar4.d(true);
                                }
                                ala alaVar2 = ip6Var3.h0;
                                if (alaVar2 != null && (xabVar3 = alaVar2.s) != null) {
                                    xabVar3.n = z7;
                                    xabVar3.o = z8;
                                    xabVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            jp6 jp6Var2 = this.b;
                            kd7 kd7Var = jp6Var2.R;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jp6Var2.R = null;
                            }
                            h31.e();
                            boolean z9 = jp6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (jp6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < jp6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((z77) jp6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            jp6Var2.S.E(false);
                            if (z9) {
                                jp6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                jp6Var2.getMessagesController().O1().q0(jp6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b4 = 28;
                                jp6Var2.R = new kd7(jp6Var2, arrayList, z9, b4);
                                e95 e95Var = new e95(jp6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? p31.b0(jp6Var2).L(R.raw.contact_check, ue6.G(i2, "StorySavedTitle", new Object[0]), ue6.M0(2131744125, null), ue6.M0(2131743529, null), e95Var).j() : p31.b0(jp6Var2).J(R.raw.chats_archived, ue6.G(i2, "StoryArchived", new Object[0]), ue6.M0(2131743529, null), 5000, false, e95Var).j()).w = new c96(jp6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
            a8 e2 = this.s.e(9, R.drawable.msg_zoomout, ue6.M0(2131748392, null));
            this.J = e2;
            e2.setOnClickListener(new View.OnClickListener(this) { // from class: fp6
                public final /* synthetic */ jp6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    xab xabVar;
                    xab xabVar2;
                    xab xabVar3;
                    xab xabVar4;
                    int i2;
                    byte b3 = r2;
                    jx0 jx0Var = jx0.E;
                    jp6 jp6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean O1 = jp6Var.S.O1(null, null);
                            if (O1 != null) {
                                jp6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = jp6Var.S.P1(null, null);
                            if (P1 != null) {
                                jp6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = jp6Var.E;
                            if (z && !jp6Var.F) {
                                jx0Var.a();
                                a8 a8Var = jp6Var.x;
                                int i3 = -jp6Var.G;
                                jp6Var.G = i3;
                                gl.B3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = jp6Var.x;
                                boolean z2 = !z;
                                jp6Var.E = z2;
                                a8Var2.setChecked(z2);
                                ip6 ip6Var2 = jp6Var.S;
                                boolean z3 = jp6Var.E;
                                boolean z4 = jp6Var.F;
                                oma omaVar = ip6Var2.f0;
                                if (omaVar != null && (xabVar2 = omaVar.s) != null) {
                                    xabVar2.n = z3;
                                    xabVar2.o = z4;
                                    xabVar2.d(true);
                                }
                                ala alaVar = ip6Var2.h0;
                                if (alaVar != null && (xabVar = alaVar.s) != null) {
                                    xabVar.n = z3;
                                    xabVar.o = z4;
                                    xabVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = jp6Var.F;
                            if (z5 && !jp6Var.E) {
                                jx0Var.a();
                                a8 a8Var3 = jp6Var.y;
                                int i4 = -jp6Var.G;
                                jp6Var.G = i4;
                                gl.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = jp6Var.y;
                                boolean z6 = !z5;
                                jp6Var.F = z6;
                                a8Var4.setChecked(z6);
                                ip6 ip6Var3 = jp6Var.S;
                                boolean z7 = jp6Var.E;
                                boolean z8 = jp6Var.F;
                                oma omaVar2 = ip6Var3.f0;
                                if (omaVar2 != null && (xabVar4 = omaVar2.s) != null) {
                                    xabVar4.n = z7;
                                    xabVar4.o = z8;
                                    xabVar4.d(true);
                                }
                                ala alaVar2 = ip6Var3.h0;
                                if (alaVar2 != null && (xabVar3 = alaVar2.s) != null) {
                                    xabVar3.n = z7;
                                    xabVar3.o = z8;
                                    xabVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            jp6 jp6Var2 = this.b;
                            kd7 kd7Var = jp6Var2.R;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jp6Var2.R = null;
                            }
                            h31.e();
                            boolean z9 = jp6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (jp6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < jp6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((z77) jp6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            jp6Var2.S.E(false);
                            if (z9) {
                                jp6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                jp6Var2.getMessagesController().O1().q0(jp6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b4 = 28;
                                jp6Var2.R = new kd7(jp6Var2, arrayList, z9, b4);
                                e95 e95Var = new e95(jp6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? p31.b0(jp6Var2).L(R.raw.contact_check, ue6.G(i2, "StorySavedTitle", new Object[0]), ue6.M0(2131744125, null), ue6.M0(2131743529, null), e95Var).j() : p31.b0(jp6Var2).J(R.raw.chats_archived, ue6.G(i2, "StoryArchived", new Object[0]), ue6.M0(2131743529, null), 5000, false, e95Var).j()).w = new c96(jp6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
            a8 e3 = this.s.e(10, R.drawable.msg_calendar2, ue6.M0(2131752615, null));
            this.H = e3;
            e3.setEnabled(false);
            this.H.setAlpha(0.5f);
            this.s.a(-1);
            sqa sqaVar = this.s;
            a8 d = sqaVar.d(6, 0, null, ue6.M0(2131748396, null), true, true, sqaVar.n0);
            this.x = d;
            d.setChecked(this.E);
            final byte b3 = 2;
            this.x.setOnClickListener(new View.OnClickListener(this) { // from class: fp6
                public final /* synthetic */ jp6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    xab xabVar;
                    xab xabVar2;
                    xab xabVar3;
                    xab xabVar4;
                    int i2;
                    byte b32 = b3;
                    jx0 jx0Var = jx0.E;
                    jp6 jp6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean O1 = jp6Var.S.O1(null, null);
                            if (O1 != null) {
                                jp6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = jp6Var.S.P1(null, null);
                            if (P1 != null) {
                                jp6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = jp6Var.E;
                            if (z && !jp6Var.F) {
                                jx0Var.a();
                                a8 a8Var = jp6Var.x;
                                int i3 = -jp6Var.G;
                                jp6Var.G = i3;
                                gl.B3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = jp6Var.x;
                                boolean z2 = !z;
                                jp6Var.E = z2;
                                a8Var2.setChecked(z2);
                                ip6 ip6Var2 = jp6Var.S;
                                boolean z3 = jp6Var.E;
                                boolean z4 = jp6Var.F;
                                oma omaVar = ip6Var2.f0;
                                if (omaVar != null && (xabVar2 = omaVar.s) != null) {
                                    xabVar2.n = z3;
                                    xabVar2.o = z4;
                                    xabVar2.d(true);
                                }
                                ala alaVar = ip6Var2.h0;
                                if (alaVar != null && (xabVar = alaVar.s) != null) {
                                    xabVar.n = z3;
                                    xabVar.o = z4;
                                    xabVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = jp6Var.F;
                            if (z5 && !jp6Var.E) {
                                jx0Var.a();
                                a8 a8Var3 = jp6Var.y;
                                int i4 = -jp6Var.G;
                                jp6Var.G = i4;
                                gl.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = jp6Var.y;
                                boolean z6 = !z5;
                                jp6Var.F = z6;
                                a8Var4.setChecked(z6);
                                ip6 ip6Var3 = jp6Var.S;
                                boolean z7 = jp6Var.E;
                                boolean z8 = jp6Var.F;
                                oma omaVar2 = ip6Var3.f0;
                                if (omaVar2 != null && (xabVar4 = omaVar2.s) != null) {
                                    xabVar4.n = z7;
                                    xabVar4.o = z8;
                                    xabVar4.d(true);
                                }
                                ala alaVar2 = ip6Var3.h0;
                                if (alaVar2 != null && (xabVar3 = alaVar2.s) != null) {
                                    xabVar3.n = z7;
                                    xabVar3.o = z8;
                                    xabVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            jp6 jp6Var2 = this.b;
                            kd7 kd7Var = jp6Var2.R;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jp6Var2.R = null;
                            }
                            h31.e();
                            boolean z9 = jp6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (jp6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < jp6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((z77) jp6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            jp6Var2.S.E(false);
                            if (z9) {
                                jp6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                jp6Var2.getMessagesController().O1().q0(jp6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b4 = 28;
                                jp6Var2.R = new kd7(jp6Var2, arrayList, z9, b4);
                                e95 e95Var = new e95(jp6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? p31.b0(jp6Var2).L(R.raw.contact_check, ue6.G(i2, "StorySavedTitle", new Object[0]), ue6.M0(2131744125, null), ue6.M0(2131743529, null), e95Var).j() : p31.b0(jp6Var2).J(R.raw.chats_archived, ue6.G(i2, "StoryArchived", new Object[0]), ue6.M0(2131743529, null), 5000, false, e95Var).j()).w = new c96(jp6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
            sqa sqaVar2 = this.s;
            a8 d2 = sqaVar2.d(7, 0, null, ue6.M0(2131748395, null), true, true, sqaVar2.n0);
            this.y = d2;
            d2.setChecked(this.F);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: fp6
                public final /* synthetic */ jp6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    xab xabVar;
                    xab xabVar2;
                    xab xabVar3;
                    xab xabVar4;
                    int i2;
                    byte b32 = b2;
                    jx0 jx0Var = jx0.E;
                    jp6 jp6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean O1 = jp6Var.S.O1(null, null);
                            if (O1 != null) {
                                jp6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = jp6Var.S.P1(null, null);
                            if (P1 != null) {
                                jp6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = jp6Var.E;
                            if (z && !jp6Var.F) {
                                jx0Var.a();
                                a8 a8Var = jp6Var.x;
                                int i3 = -jp6Var.G;
                                jp6Var.G = i3;
                                gl.B3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = jp6Var.x;
                                boolean z2 = !z;
                                jp6Var.E = z2;
                                a8Var2.setChecked(z2);
                                ip6 ip6Var2 = jp6Var.S;
                                boolean z3 = jp6Var.E;
                                boolean z4 = jp6Var.F;
                                oma omaVar = ip6Var2.f0;
                                if (omaVar != null && (xabVar2 = omaVar.s) != null) {
                                    xabVar2.n = z3;
                                    xabVar2.o = z4;
                                    xabVar2.d(true);
                                }
                                ala alaVar = ip6Var2.h0;
                                if (alaVar != null && (xabVar = alaVar.s) != null) {
                                    xabVar.n = z3;
                                    xabVar.o = z4;
                                    xabVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = jp6Var.F;
                            if (z5 && !jp6Var.E) {
                                jx0Var.a();
                                a8 a8Var3 = jp6Var.y;
                                int i4 = -jp6Var.G;
                                jp6Var.G = i4;
                                gl.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = jp6Var.y;
                                boolean z6 = !z5;
                                jp6Var.F = z6;
                                a8Var4.setChecked(z6);
                                ip6 ip6Var3 = jp6Var.S;
                                boolean z7 = jp6Var.E;
                                boolean z8 = jp6Var.F;
                                oma omaVar2 = ip6Var3.f0;
                                if (omaVar2 != null && (xabVar4 = omaVar2.s) != null) {
                                    xabVar4.n = z7;
                                    xabVar4.o = z8;
                                    xabVar4.d(true);
                                }
                                ala alaVar2 = ip6Var3.h0;
                                if (alaVar2 != null && (xabVar3 = alaVar2.s) != null) {
                                    xabVar3.n = z7;
                                    xabVar3.o = z8;
                                    xabVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            jp6 jp6Var2 = this.b;
                            kd7 kd7Var = jp6Var2.R;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jp6Var2.R = null;
                            }
                            h31.e();
                            boolean z9 = jp6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (jp6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < jp6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((z77) jp6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            jp6Var2.S.E(false);
                            if (z9) {
                                jp6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                jp6Var2.getMessagesController().O1().q0(jp6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b4 = 28;
                                jp6Var2.R = new kd7(jp6Var2, arrayList, z9, b4);
                                e95 e95Var = new e95(jp6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? p31.b0(jp6Var2).L(R.raw.contact_check, ue6.G(i2, "StorySavedTitle", new Object[0]), ue6.M0(2131744125, null), ue6.M0(2131743529, null), e95Var).j() : p31.b0(jp6Var2).J(R.raw.chats_archived, ue6.G(i2, "StoryArchived", new Object[0]), ue6.M0(2131743529, null), 5000, false, e95Var).j()).w = new c96(jp6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        int i2 = this.a;
        j25[] j25VarArr = this.L;
        if (i2 == 1) {
            nm6 nm6Var = new nm6(context, getResourceProvider());
            this.K = nm6Var;
            nm6Var.setClipChildren(false);
            this.K.setPadding(gl.M(12.0f), gl.M(12.0f), gl.M(12.0f), gl.M(12.0f));
            j25VarArr[0] = j25.c(context, getResourceProvider(), i25.S, 2131746365);
            j25VarArr[1] = j25.c(context, getResourceProvider(), i25.T, 2131746341);
            for (int i3 = 0; i3 < j25VarArr.length; i3++) {
                j25VarArr[i3].setOnClickListener(new w0(this, i3, (byte) 11));
                this.K.addView(j25VarArr[i3]);
                this.K.j(j25VarArr[i3], true, false);
            }
            pg0Var = baseSimpleGlass;
            ul0 c = pg0Var.c.c(this.K, izd.g(getResourceProvider()), false);
            zo8.r(c, gl.M(28.0f), 7.666f);
            this.K.setBackground(c);
            f56Var.addView(this.K, vxe.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.N = frameLayout;
            frameLayout.setPadding(gl.M(16.0f), gl.M(8.0f), gl.M(16.0f), gl.M(8.0f));
            o51 o51Var = new o51(getResourceProvider(), context, true);
            this.O = o51Var;
            o51Var.i(ue6.M0(2131745624, null), false, true);
            this.O.setShowZero(true);
            this.O.c(0, false);
            this.O.setEnabled(false);
            final byte b4 = 4;
            this.O.setOnClickListener(new View.OnClickListener(this) { // from class: fp6
                public final /* synthetic */ jp6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    xab xabVar;
                    xab xabVar2;
                    xab xabVar3;
                    xab xabVar4;
                    int i22;
                    byte b32 = b4;
                    jx0 jx0Var = jx0.E;
                    jp6 jp6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean O1 = jp6Var.S.O1(null, null);
                            if (O1 != null) {
                                jp6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = jp6Var.S.P1(null, null);
                            if (P1 != null) {
                                jp6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = jp6Var.E;
                            if (z && !jp6Var.F) {
                                jx0Var.a();
                                a8 a8Var = jp6Var.x;
                                int i32 = -jp6Var.G;
                                jp6Var.G = i32;
                                gl.B3(i32, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = jp6Var.x;
                                boolean z2 = !z;
                                jp6Var.E = z2;
                                a8Var2.setChecked(z2);
                                ip6 ip6Var2 = jp6Var.S;
                                boolean z3 = jp6Var.E;
                                boolean z4 = jp6Var.F;
                                oma omaVar = ip6Var2.f0;
                                if (omaVar != null && (xabVar2 = omaVar.s) != null) {
                                    xabVar2.n = z3;
                                    xabVar2.o = z4;
                                    xabVar2.d(true);
                                }
                                ala alaVar = ip6Var2.h0;
                                if (alaVar != null && (xabVar = alaVar.s) != null) {
                                    xabVar.n = z3;
                                    xabVar.o = z4;
                                    xabVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = jp6Var.F;
                            if (z5 && !jp6Var.E) {
                                jx0Var.a();
                                a8 a8Var3 = jp6Var.y;
                                int i4 = -jp6Var.G;
                                jp6Var.G = i4;
                                gl.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = jp6Var.y;
                                boolean z6 = !z5;
                                jp6Var.F = z6;
                                a8Var4.setChecked(z6);
                                ip6 ip6Var3 = jp6Var.S;
                                boolean z7 = jp6Var.E;
                                boolean z8 = jp6Var.F;
                                oma omaVar2 = ip6Var3.f0;
                                if (omaVar2 != null && (xabVar4 = omaVar2.s) != null) {
                                    xabVar4.n = z7;
                                    xabVar4.o = z8;
                                    xabVar4.d(true);
                                }
                                ala alaVar2 = ip6Var3.h0;
                                if (alaVar2 != null && (xabVar3 = alaVar2.s) != null) {
                                    xabVar3.n = z7;
                                    xabVar3.o = z8;
                                    xabVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            jp6 jp6Var2 = this.b;
                            kd7 kd7Var = jp6Var2.R;
                            if (kd7Var != null) {
                                kd7Var.run();
                                jp6Var2.R = null;
                            }
                            h31.e();
                            boolean z9 = jp6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (jp6Var2.w != null) {
                                i22 = 0;
                                for (int i5 = 0; i5 < jp6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((z77) jp6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i22++;
                                    }
                                }
                            } else {
                                i22 = 0;
                            }
                            jp6Var2.S.E(false);
                            if (z9) {
                                jp6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                jp6Var2.getMessagesController().O1().q0(jp6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b42 = 28;
                                jp6Var2.R = new kd7(jp6Var2, arrayList, z9, b42);
                                e95 e95Var = new e95(jp6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? p31.b0(jp6Var2).L(R.raw.contact_check, ue6.G(i22, "StorySavedTitle", new Object[0]), ue6.M0(2131744125, null), ue6.M0(2131743529, null), e95Var).j() : p31.b0(jp6Var2).J(R.raw.chats_archived, ue6.G(i22, "StoryArchived", new Object[0]), ue6.M0(2131743529, null), 5000, false, e95Var).j()).w = new c96(jp6Var2, zArr2, b42);
                                break;
                            }
                            break;
                    }
                }
            });
            this.N.addView(this.O, vxe.c(56.0f, -1));
            this.N.setVisibility(4);
            f56Var.addView(this.N, vxe.e(-1, 72, 80));
            this.P = new qm0(0, new gp6(this, b), q53.h, 320L, false);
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
        nm6 nm6Var2 = this.K;
        f56Var.addView(view4, nm6Var2 != null ? f56Var.indexOfChild(nm6Var2) : f56Var.getChildCount(), vxe.e(-1, 0, 80));
        pg0Var.k(f56Var, this.simpleActionBar, getResourceProvider());
        pg0Var.o = new og0(this, f56Var, (byte) 6);
        this.S.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        g0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(ue6.H(' ', "FoundStories", i));
        }
        b0();
        f0();
        if (this.a == 1) {
            r13 = this.T != 9 ? (byte) 0 : (byte) 1;
            nm6 nm6Var3 = this.K;
            if (nm6Var3 != null && this.M != r13) {
                this.M = r13;
                nm6Var3.r(j25VarArr[r13], false);
            }
        }
        return f56Var;
    }

    public final boolean d0() {
        int i = this.a;
        return i == 1 || i == 2;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.E0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            ip6 ip6Var = this.S;
            if (ip6Var != null) {
                ip6Var.setUserInfo(userFull);
            }
        }
    }

    public final void e0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    public final void f0() {
        int i;
        ip6 ip6Var = this.S;
        if (ip6Var == null || this.simpleActionBar == null) {
            return;
        }
        int closestTab = ip6Var.getClosestTab();
        if (this.a != 3 || closestTab == 8) {
            int[] iArr = this.b.c;
            boolean z = ue6.a0;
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
                        e0(ue6.H(' ', "FoundStories", W));
                    }
                } else if (closestTab == 8) {
                    e0(W > 0 ? ue6.G(W, "ProfileMyStoriesCount", new Object[0]) : null);
                } else {
                    e0(W > 0 ? ue6.G(W, "ProfileStoriesArchiveCount", new Object[0]) : null);
                }
                g0(true);
                sqa sqaVar = this.s;
                if (sqaVar != null) {
                    sqaVar.Y(W > 0, true);
                }
                o51 o51Var = this.O;
                if (o51Var != null) {
                    boolean z2 = !z && this.V == closestTab;
                    if (closestTab == 8) {
                        SparseArray sparseArray = this.w;
                        o51Var.i(ue6.G(sparseArray == null ? 0 : sparseArray.size(), "ArchiveStories", new Object[0]), z2, true);
                    } else {
                        o51Var.i(ue6.M0(2131745624, null), z2, true);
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
                e0(ue6.G(getMessagesController().F1().c(), "SavedDialogsTabCount", new Object[0]));
                return;
            }
            if (closestTab >= 0) {
                if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                    if (closestTab == 0) {
                        if (this.S.getPhotosVideosTypeFilter() == 1) {
                            e0(ue6.G(iArr[6], "Photos", new Object[0]));
                            return;
                        } else if (this.S.getPhotosVideosTypeFilter() == 2) {
                            e0(ue6.G(iArr[7], "Videos", new Object[0]));
                            return;
                        } else {
                            e0(ue6.G(iArr[0], "Media", new Object[0]));
                            return;
                        }
                    }
                    if (closestTab == 1) {
                        e0(ue6.G(iArr[1], "Files", new Object[0]));
                        return;
                    }
                    if (closestTab == 2) {
                        e0(ue6.G(iArr[2], "Voice", new Object[0]));
                        return;
                    }
                    if (closestTab == 3) {
                        e0(ue6.G(iArr[3], "Links", new Object[0]));
                        return;
                    }
                    if (closestTab == 4) {
                        e0(ue6.G(iArr[4], "MusicFiles", new Object[0]));
                        return;
                    }
                    if (closestTab == 5) {
                        e0(ue6.G(iArr[5], "GIFs", new Object[0]));
                        return;
                    }
                    if (closestTab == 15 && (i = iArr[8]) >= 0) {
                        e0(ue6.G(i, "ProfilePollsCount", new Object[0]));
                    } else if (closestTab == 10) {
                        hf7 L0 = fg7.s1(this.currentAccount).L0(this.e);
                        e0(ue6.G(L0 == null ? 0 : L0.b.size() + L0.c, "Channels", new Object[0]));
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
                str = ue6.M0(2131746348, null);
            } else if (i == 1) {
                ip6 ip6Var = this.S;
                if (ip6Var != null && ip6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                str = ue6.M0(z2 ? 2131746348 : 2131746369, null);
            } else {
                long j = (this.f == 0 || this.e != getUserConfig().e()) ? this.e : this.f;
                if (j == 2666000) {
                    str = ue6.M0(2131754237, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = ue6.M0(2131748046, null);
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
                        str = X12.self ? ue6.M0(2131745616, null) : pw2.m(0, X12.first_name, X12.last_name);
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
                    str = ue6.M0(2131745130, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.U, str2)) {
            return;
        }
        this.U = str2;
        lqa lqaVar = this.simpleActionBar;
        if (!z) {
            lqaVar.setTitle(str2);
            return;
        }
        lqaVar.getClass();
        q53 q53Var = q53.h;
        if (lqaVar.O()) {
            lqaVar.c.e(str2, z3, 320L, q53Var);
        } else {
            lqaVar.setTitle(str2);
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
        ip6 ip6Var = this.S;
        return ip6Var.getSelectedTab() == ip6Var.L0.getFirstTabId();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            ip6 ip6Var = this.S;
            if (!ip6Var.F1) {
                return super.onBackPressed(z);
            }
            if (z) {
                ip6Var.E(false);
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
        getNotificationCenter().b(this, or7.E0);
        getNotificationCenter().b(this, or7.i5);
        getNotificationCenter().b(this, or7.a3);
        if (bh3.D(this.e) && this.f == 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e));
            if (rgc.D(X1)) {
                getMessagesController().o3(this.classGuid, X1, false);
                this.d = getMessagesController().Y1(this.e);
            }
        }
        xna xnaVar = this.b;
        if (xnaVar == null) {
            xnaVar = new xna(this);
            this.b = xnaVar;
        }
        xnaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, or7.E0);
        getNotificationCenter().n(this, or7.i5);
        getNotificationCenter().n(this, or7.a3);
        kd7 kd7Var = this.R;
        if (kd7Var != null) {
            this.R = null;
            gl.d3(kd7Var);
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
