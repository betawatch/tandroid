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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pq6 extends e implements upa, go4, nt7 {
    public boolean E;
    public boolean F;
    public int G;
    public b8 H;
    public b8 I;
    public b8 J;
    public sn6 K;
    public final n35[] L;
    public int M;
    public FrameLayout N;
    public b61 O;
    public dn0 P;
    public View Q;
    public re7 R;
    public oq6 S;
    public int T;
    public String U;
    public int V;
    public int a;
    public tpa b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public usa s;
    public SparseArray w;
    public b8 x;
    public b8 y;

    public pq6(Bundle bundle, tpa tpaVar) {
        super(bundle);
        this.E = true;
        this.F = true;
        this.G = -12;
        this.L = new n35[2];
        this.M = -1;
        this.b = tpaVar;
    }

    @Override // go4
    public final List E() {
        Activity parentActivity = getParentActivity();
        wq3 wq3Var = sja.m;
        return Arrays.asList(new fo4((parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false) ? "Disable" : "Enable").concat(" shape detector learning debug"), new jq6(this, (byte) 1)));
    }

    @Override // upa
    public final void R() {
        tpa tpaVar;
        oq6 oq6Var = this.S;
        if (oq6Var != null && (tpaVar = this.b) != null) {
            oq6Var.setNewMediaCounts(tpaVar.c);
        }
        f0();
    }

    public final void b0() {
        if (this.S == null) {
            return;
        }
        int i = 0;
        int M = this.K != null ? pl.M(72.0f) : 0;
        oq6 oq6Var = this.S;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = bqa.v2;
        oq6Var.m1(dh0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - pl.M(6.666f), dh0.g(this.mSystemInsets.b), dh0.g(this.mSystemInsets.d + M), this.mSystemInsets.d + M);
        if (this.Q != null) {
            int topPanelShift = this.S.getTopPanelShift() + pl.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            if (i2 < pl.M(40.0f) && M <= 0) {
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
        float M = pl.M(72.0f) + this.mSystemInsets.d;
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
        if (this.S.y0()) {
            return super.canBeginSlide();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        dh0 dh0Var;
        int i;
        setHasOwnBackground(true);
        final byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new ee0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new hw5(this, (byte) 8));
        k66 k66Var = new k66((byte) 4, context, this);
        this.fragmentView = k66Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().F1().b && getMessagesController().F1().e()) {
            this.T = 11;
        }
        dh0 baseSimpleGlass = getBaseSimpleGlass();
        oq6 oq6Var = new oq6(this, context, this.e, this.b, this.c, this.d, this.T, this, new nq6(this), getResourceProvider(), baseSimpleGlass.c);
        this.S = oq6Var;
        oq6Var.setOnTopPanelShiftChanged(new jq6(this, b));
        this.S.L0.setOpen(true);
        this.S.setPinnedToTop(true);
        k66Var.addView(this.S, j0f.c(-1.0f, -1));
        final byte b2 = 3;
        if (d0()) {
            usa a = this.simpleActionBar.D().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(ag6.M0(2131754834, null));
            this.s.Y(false, false);
            b8 e = this.s.e(8, R.drawable.msg_zoomin, ag6.M0(2131748393, null));
            this.I = e;
            e.setOnClickListener(new View.OnClickListener(this) { // from class: lq6
                public final /* synthetic */ pq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    fdb fdbVar;
                    fdb fdbVar2;
                    fdb fdbVar3;
                    fdb fdbVar4;
                    int i2;
                    byte b3 = b;
                    wx0 wx0Var = wx0.E;
                    pq6 pq6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean T1 = pq6Var.S.T1(null, null);
                            if (T1 != null) {
                                pq6Var.h0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = pq6Var.S.U1(null, null);
                            if (U1 != null) {
                                pq6Var.h0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = pq6Var.E;
                            if (z && !pq6Var.F) {
                                wx0Var.a();
                                b8 b8Var = pq6Var.x;
                                int i3 = -pq6Var.G;
                                pq6Var.G = i3;
                                pl.C3(i3, b8Var, null);
                                break;
                            } else {
                                b8 b8Var2 = pq6Var.x;
                                boolean z2 = !z;
                                pq6Var.E = z2;
                                b8Var2.setChecked(z2);
                                oq6 oq6Var2 = pq6Var.S;
                                boolean z3 = pq6Var.E;
                                boolean z4 = pq6Var.F;
                                moa moaVar = oq6Var2.f0;
                                if (moaVar != null && (fdbVar2 = moaVar.s) != null) {
                                    fdbVar2.n = z3;
                                    fdbVar2.o = z4;
                                    fdbVar2.d(true);
                                }
                                xma xmaVar = oq6Var2.h0;
                                if (xmaVar != null && (fdbVar = xmaVar.s) != null) {
                                    fdbVar.n = z3;
                                    fdbVar.o = z4;
                                    fdbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = pq6Var.F;
                            if (z5 && !pq6Var.E) {
                                wx0Var.a();
                                b8 b8Var3 = pq6Var.y;
                                int i4 = -pq6Var.G;
                                pq6Var.G = i4;
                                pl.C3(i4, b8Var3, null);
                                break;
                            } else {
                                b8 b8Var4 = pq6Var.y;
                                boolean z6 = !z5;
                                pq6Var.F = z6;
                                b8Var4.setChecked(z6);
                                oq6 oq6Var3 = pq6Var.S;
                                boolean z7 = pq6Var.E;
                                boolean z8 = pq6Var.F;
                                moa moaVar2 = oq6Var3.f0;
                                if (moaVar2 != null && (fdbVar4 = moaVar2.s) != null) {
                                    fdbVar4.n = z7;
                                    fdbVar4.o = z8;
                                    fdbVar4.d(true);
                                }
                                xma xmaVar2 = oq6Var3.h0;
                                if (xmaVar2 != null && (fdbVar3 = xmaVar2.s) != null) {
                                    fdbVar3.n = z7;
                                    fdbVar3.o = z8;
                                    fdbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            pq6 pq6Var2 = this.b;
                            re7 re7Var = pq6Var2.R;
                            if (re7Var != null) {
                                re7Var.run();
                                pq6Var2.R = null;
                            }
                            u31.e();
                            byte b4 = 0;
                            boolean z9 = pq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (pq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < pq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((e97) pq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            pq6Var2.S.F(false);
                            if (z9) {
                                pq6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                pq6Var2.getMessagesController().O1().q0(pq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                pq6Var2.R = new re7((Object) pq6Var2, (Object) arrayList, z9, (byte) 28);
                                ia5 ia5Var = new ia5(pq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? c41.b0(pq6Var2).L(R.raw.contact_check, ag6.G(i2, "StorySavedTitle", new Object[0]), ag6.M0(2131744079, null), ag6.M0(2131743483, null), ia5Var).j() : c41.b0(pq6Var2).J(R.raw.chats_archived, ag6.G(i2, "StoryArchived", new Object[0]), ag6.M0(2131743483, null), 5000, false, ia5Var).j()).w = new kq6(pq6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
            b8 e2 = this.s.e(9, R.drawable.msg_zoomout, ag6.M0(2131748392, null));
            this.J = e2;
            e2.setOnClickListener(new View.OnClickListener(this) { // from class: lq6
                public final /* synthetic */ pq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    fdb fdbVar;
                    fdb fdbVar2;
                    fdb fdbVar3;
                    fdb fdbVar4;
                    int i2;
                    byte b3 = r2;
                    wx0 wx0Var = wx0.E;
                    pq6 pq6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean T1 = pq6Var.S.T1(null, null);
                            if (T1 != null) {
                                pq6Var.h0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = pq6Var.S.U1(null, null);
                            if (U1 != null) {
                                pq6Var.h0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = pq6Var.E;
                            if (z && !pq6Var.F) {
                                wx0Var.a();
                                b8 b8Var = pq6Var.x;
                                int i3 = -pq6Var.G;
                                pq6Var.G = i3;
                                pl.C3(i3, b8Var, null);
                                break;
                            } else {
                                b8 b8Var2 = pq6Var.x;
                                boolean z2 = !z;
                                pq6Var.E = z2;
                                b8Var2.setChecked(z2);
                                oq6 oq6Var2 = pq6Var.S;
                                boolean z3 = pq6Var.E;
                                boolean z4 = pq6Var.F;
                                moa moaVar = oq6Var2.f0;
                                if (moaVar != null && (fdbVar2 = moaVar.s) != null) {
                                    fdbVar2.n = z3;
                                    fdbVar2.o = z4;
                                    fdbVar2.d(true);
                                }
                                xma xmaVar = oq6Var2.h0;
                                if (xmaVar != null && (fdbVar = xmaVar.s) != null) {
                                    fdbVar.n = z3;
                                    fdbVar.o = z4;
                                    fdbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = pq6Var.F;
                            if (z5 && !pq6Var.E) {
                                wx0Var.a();
                                b8 b8Var3 = pq6Var.y;
                                int i4 = -pq6Var.G;
                                pq6Var.G = i4;
                                pl.C3(i4, b8Var3, null);
                                break;
                            } else {
                                b8 b8Var4 = pq6Var.y;
                                boolean z6 = !z5;
                                pq6Var.F = z6;
                                b8Var4.setChecked(z6);
                                oq6 oq6Var3 = pq6Var.S;
                                boolean z7 = pq6Var.E;
                                boolean z8 = pq6Var.F;
                                moa moaVar2 = oq6Var3.f0;
                                if (moaVar2 != null && (fdbVar4 = moaVar2.s) != null) {
                                    fdbVar4.n = z7;
                                    fdbVar4.o = z8;
                                    fdbVar4.d(true);
                                }
                                xma xmaVar2 = oq6Var3.h0;
                                if (xmaVar2 != null && (fdbVar3 = xmaVar2.s) != null) {
                                    fdbVar3.n = z7;
                                    fdbVar3.o = z8;
                                    fdbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            pq6 pq6Var2 = this.b;
                            re7 re7Var = pq6Var2.R;
                            if (re7Var != null) {
                                re7Var.run();
                                pq6Var2.R = null;
                            }
                            u31.e();
                            byte b4 = 0;
                            boolean z9 = pq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (pq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < pq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((e97) pq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            pq6Var2.S.F(false);
                            if (z9) {
                                pq6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                pq6Var2.getMessagesController().O1().q0(pq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                pq6Var2.R = new re7((Object) pq6Var2, (Object) arrayList, z9, (byte) 28);
                                ia5 ia5Var = new ia5(pq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? c41.b0(pq6Var2).L(R.raw.contact_check, ag6.G(i2, "StorySavedTitle", new Object[0]), ag6.M0(2131744079, null), ag6.M0(2131743483, null), ia5Var).j() : c41.b0(pq6Var2).J(R.raw.chats_archived, ag6.G(i2, "StoryArchived", new Object[0]), ag6.M0(2131743483, null), 5000, false, ia5Var).j()).w = new kq6(pq6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
            b8 e3 = this.s.e(10, R.drawable.msg_calendar2, ag6.M0(2131752615, null));
            this.H = e3;
            e3.setEnabled(false);
            this.H.setAlpha(0.5f);
            this.s.a(-1);
            usa usaVar = this.s;
            b8 d = usaVar.d(6, 0, null, ag6.M0(2131748396, null), true, true, usaVar.n0);
            this.x = d;
            d.setChecked(this.E);
            final byte b3 = 2;
            this.x.setOnClickListener(new View.OnClickListener(this) { // from class: lq6
                public final /* synthetic */ pq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    fdb fdbVar;
                    fdb fdbVar2;
                    fdb fdbVar3;
                    fdb fdbVar4;
                    int i2;
                    byte b32 = b3;
                    wx0 wx0Var = wx0.E;
                    pq6 pq6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean T1 = pq6Var.S.T1(null, null);
                            if (T1 != null) {
                                pq6Var.h0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = pq6Var.S.U1(null, null);
                            if (U1 != null) {
                                pq6Var.h0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = pq6Var.E;
                            if (z && !pq6Var.F) {
                                wx0Var.a();
                                b8 b8Var = pq6Var.x;
                                int i3 = -pq6Var.G;
                                pq6Var.G = i3;
                                pl.C3(i3, b8Var, null);
                                break;
                            } else {
                                b8 b8Var2 = pq6Var.x;
                                boolean z2 = !z;
                                pq6Var.E = z2;
                                b8Var2.setChecked(z2);
                                oq6 oq6Var2 = pq6Var.S;
                                boolean z3 = pq6Var.E;
                                boolean z4 = pq6Var.F;
                                moa moaVar = oq6Var2.f0;
                                if (moaVar != null && (fdbVar2 = moaVar.s) != null) {
                                    fdbVar2.n = z3;
                                    fdbVar2.o = z4;
                                    fdbVar2.d(true);
                                }
                                xma xmaVar = oq6Var2.h0;
                                if (xmaVar != null && (fdbVar = xmaVar.s) != null) {
                                    fdbVar.n = z3;
                                    fdbVar.o = z4;
                                    fdbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = pq6Var.F;
                            if (z5 && !pq6Var.E) {
                                wx0Var.a();
                                b8 b8Var3 = pq6Var.y;
                                int i4 = -pq6Var.G;
                                pq6Var.G = i4;
                                pl.C3(i4, b8Var3, null);
                                break;
                            } else {
                                b8 b8Var4 = pq6Var.y;
                                boolean z6 = !z5;
                                pq6Var.F = z6;
                                b8Var4.setChecked(z6);
                                oq6 oq6Var3 = pq6Var.S;
                                boolean z7 = pq6Var.E;
                                boolean z8 = pq6Var.F;
                                moa moaVar2 = oq6Var3.f0;
                                if (moaVar2 != null && (fdbVar4 = moaVar2.s) != null) {
                                    fdbVar4.n = z7;
                                    fdbVar4.o = z8;
                                    fdbVar4.d(true);
                                }
                                xma xmaVar2 = oq6Var3.h0;
                                if (xmaVar2 != null && (fdbVar3 = xmaVar2.s) != null) {
                                    fdbVar3.n = z7;
                                    fdbVar3.o = z8;
                                    fdbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            pq6 pq6Var2 = this.b;
                            re7 re7Var = pq6Var2.R;
                            if (re7Var != null) {
                                re7Var.run();
                                pq6Var2.R = null;
                            }
                            u31.e();
                            byte b4 = 0;
                            boolean z9 = pq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (pq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < pq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((e97) pq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            pq6Var2.S.F(false);
                            if (z9) {
                                pq6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                pq6Var2.getMessagesController().O1().q0(pq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                pq6Var2.R = new re7((Object) pq6Var2, (Object) arrayList, z9, (byte) 28);
                                ia5 ia5Var = new ia5(pq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? c41.b0(pq6Var2).L(R.raw.contact_check, ag6.G(i2, "StorySavedTitle", new Object[0]), ag6.M0(2131744079, null), ag6.M0(2131743483, null), ia5Var).j() : c41.b0(pq6Var2).J(R.raw.chats_archived, ag6.G(i2, "StoryArchived", new Object[0]), ag6.M0(2131743483, null), 5000, false, ia5Var).j()).w = new kq6(pq6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
            usa usaVar2 = this.s;
            b8 d2 = usaVar2.d(7, 0, null, ag6.M0(2131748395, null), true, true, usaVar2.n0);
            this.y = d2;
            d2.setChecked(this.F);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: lq6
                public final /* synthetic */ pq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    fdb fdbVar;
                    fdb fdbVar2;
                    fdb fdbVar3;
                    fdb fdbVar4;
                    int i2;
                    byte b32 = b2;
                    wx0 wx0Var = wx0.E;
                    pq6 pq6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean T1 = pq6Var.S.T1(null, null);
                            if (T1 != null) {
                                pq6Var.h0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = pq6Var.S.U1(null, null);
                            if (U1 != null) {
                                pq6Var.h0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = pq6Var.E;
                            if (z && !pq6Var.F) {
                                wx0Var.a();
                                b8 b8Var = pq6Var.x;
                                int i3 = -pq6Var.G;
                                pq6Var.G = i3;
                                pl.C3(i3, b8Var, null);
                                break;
                            } else {
                                b8 b8Var2 = pq6Var.x;
                                boolean z2 = !z;
                                pq6Var.E = z2;
                                b8Var2.setChecked(z2);
                                oq6 oq6Var2 = pq6Var.S;
                                boolean z3 = pq6Var.E;
                                boolean z4 = pq6Var.F;
                                moa moaVar = oq6Var2.f0;
                                if (moaVar != null && (fdbVar2 = moaVar.s) != null) {
                                    fdbVar2.n = z3;
                                    fdbVar2.o = z4;
                                    fdbVar2.d(true);
                                }
                                xma xmaVar = oq6Var2.h0;
                                if (xmaVar != null && (fdbVar = xmaVar.s) != null) {
                                    fdbVar.n = z3;
                                    fdbVar.o = z4;
                                    fdbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = pq6Var.F;
                            if (z5 && !pq6Var.E) {
                                wx0Var.a();
                                b8 b8Var3 = pq6Var.y;
                                int i4 = -pq6Var.G;
                                pq6Var.G = i4;
                                pl.C3(i4, b8Var3, null);
                                break;
                            } else {
                                b8 b8Var4 = pq6Var.y;
                                boolean z6 = !z5;
                                pq6Var.F = z6;
                                b8Var4.setChecked(z6);
                                oq6 oq6Var3 = pq6Var.S;
                                boolean z7 = pq6Var.E;
                                boolean z8 = pq6Var.F;
                                moa moaVar2 = oq6Var3.f0;
                                if (moaVar2 != null && (fdbVar4 = moaVar2.s) != null) {
                                    fdbVar4.n = z7;
                                    fdbVar4.o = z8;
                                    fdbVar4.d(true);
                                }
                                xma xmaVar2 = oq6Var3.h0;
                                if (xmaVar2 != null && (fdbVar3 = xmaVar2.s) != null) {
                                    fdbVar3.n = z7;
                                    fdbVar3.o = z8;
                                    fdbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            pq6 pq6Var2 = this.b;
                            re7 re7Var = pq6Var2.R;
                            if (re7Var != null) {
                                re7Var.run();
                                pq6Var2.R = null;
                            }
                            u31.e();
                            byte b4 = 0;
                            boolean z9 = pq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (pq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < pq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((e97) pq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            pq6Var2.S.F(false);
                            if (z9) {
                                pq6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                pq6Var2.getMessagesController().O1().q0(pq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                pq6Var2.R = new re7((Object) pq6Var2, (Object) arrayList, z9, (byte) 28);
                                ia5 ia5Var = new ia5(pq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? c41.b0(pq6Var2).L(R.raw.contact_check, ag6.G(i2, "StorySavedTitle", new Object[0]), ag6.M0(2131744079, null), ag6.M0(2131743483, null), ia5Var).j() : c41.b0(pq6Var2).J(R.raw.chats_archived, ag6.G(i2, "StoryArchived", new Object[0]), ag6.M0(2131743483, null), 5000, false, ia5Var).j()).w = new kq6(pq6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        int i2 = this.a;
        n35[] n35VarArr = this.L;
        if (i2 == 1) {
            sn6 sn6Var = new sn6(context, getResourceProvider());
            this.K = sn6Var;
            sn6Var.setClipChildren(false);
            this.K.setPadding(pl.M(12.0f), pl.M(12.0f), pl.M(12.0f), pl.M(12.0f));
            n35VarArr[0] = n35.c(context, getResourceProvider(), m35.S, 2131746325);
            n35VarArr[1] = n35.c(context, getResourceProvider(), m35.T, 2131746301);
            int i3 = 0;
            while (true) {
                byte b4 = 12;
                if (i3 >= n35VarArr.length) {
                    break;
                }
                n35VarArr[i3].setOnClickListener(new w0(this, i3, b4));
                this.K.addView(n35VarArr[i3]);
                this.K.j(n35VarArr[i3], true, false);
                i3++;
            }
            dh0Var = baseSimpleGlass;
            hm0 c = dh0Var.c.c(this.K, x1e.g(getResourceProvider()), false);
            xq8.r(c, pl.M(28.0f), 7.666f);
            this.K.setBackground(c);
            k66Var.addView(this.K, j0f.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.N = frameLayout;
            frameLayout.setPadding(pl.M(16.0f), pl.M(8.0f), pl.M(16.0f), pl.M(8.0f));
            b61 b61Var = new b61(getResourceProvider(), context, true);
            this.O = b61Var;
            b61Var.i(ag6.M0(2131745581, null), false, true);
            this.O.setShowZero(true);
            this.O.c(0, false);
            this.O.setEnabled(false);
            final byte b5 = 4;
            this.O.setOnClickListener(new View.OnClickListener(this) { // from class: lq6
                public final /* synthetic */ pq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    fdb fdbVar;
                    fdb fdbVar2;
                    fdb fdbVar3;
                    fdb fdbVar4;
                    int i22;
                    byte b32 = b5;
                    wx0 wx0Var = wx0.E;
                    pq6 pq6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean T1 = pq6Var.S.T1(null, null);
                            if (T1 != null) {
                                pq6Var.h0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = pq6Var.S.U1(null, null);
                            if (U1 != null) {
                                pq6Var.h0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = pq6Var.E;
                            if (z && !pq6Var.F) {
                                wx0Var.a();
                                b8 b8Var = pq6Var.x;
                                int i32 = -pq6Var.G;
                                pq6Var.G = i32;
                                pl.C3(i32, b8Var, null);
                                break;
                            } else {
                                b8 b8Var2 = pq6Var.x;
                                boolean z2 = !z;
                                pq6Var.E = z2;
                                b8Var2.setChecked(z2);
                                oq6 oq6Var2 = pq6Var.S;
                                boolean z3 = pq6Var.E;
                                boolean z4 = pq6Var.F;
                                moa moaVar = oq6Var2.f0;
                                if (moaVar != null && (fdbVar2 = moaVar.s) != null) {
                                    fdbVar2.n = z3;
                                    fdbVar2.o = z4;
                                    fdbVar2.d(true);
                                }
                                xma xmaVar = oq6Var2.h0;
                                if (xmaVar != null && (fdbVar = xmaVar.s) != null) {
                                    fdbVar.n = z3;
                                    fdbVar.o = z4;
                                    fdbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = pq6Var.F;
                            if (z5 && !pq6Var.E) {
                                wx0Var.a();
                                b8 b8Var3 = pq6Var.y;
                                int i4 = -pq6Var.G;
                                pq6Var.G = i4;
                                pl.C3(i4, b8Var3, null);
                                break;
                            } else {
                                b8 b8Var4 = pq6Var.y;
                                boolean z6 = !z5;
                                pq6Var.F = z6;
                                b8Var4.setChecked(z6);
                                oq6 oq6Var3 = pq6Var.S;
                                boolean z7 = pq6Var.E;
                                boolean z8 = pq6Var.F;
                                moa moaVar2 = oq6Var3.f0;
                                if (moaVar2 != null && (fdbVar4 = moaVar2.s) != null) {
                                    fdbVar4.n = z7;
                                    fdbVar4.o = z8;
                                    fdbVar4.d(true);
                                }
                                xma xmaVar2 = oq6Var3.h0;
                                if (xmaVar2 != null && (fdbVar3 = xmaVar2.s) != null) {
                                    fdbVar3.n = z7;
                                    fdbVar3.o = z8;
                                    fdbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            pq6 pq6Var2 = this.b;
                            re7 re7Var = pq6Var2.R;
                            if (re7Var != null) {
                                re7Var.run();
                                pq6Var2.R = null;
                            }
                            u31.e();
                            byte b42 = 0;
                            boolean z9 = pq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (pq6Var2.w != null) {
                                i22 = 0;
                                for (int i5 = 0; i5 < pq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((e97) pq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i22++;
                                    }
                                }
                            } else {
                                i22 = 0;
                            }
                            pq6Var2.S.F(false);
                            if (z9) {
                                pq6Var2.S.j1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                pq6Var2.getMessagesController().O1().q0(pq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                pq6Var2.R = new re7((Object) pq6Var2, (Object) arrayList, z9, (byte) 28);
                                ia5 ia5Var = new ia5(pq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? c41.b0(pq6Var2).L(R.raw.contact_check, ag6.G(i22, "StorySavedTitle", new Object[0]), ag6.M0(2131744079, null), ag6.M0(2131743483, null), ia5Var).j() : c41.b0(pq6Var2).J(R.raw.chats_archived, ag6.G(i22, "StoryArchived", new Object[0]), ag6.M0(2131743483, null), 5000, false, ia5Var).j()).w = new kq6(pq6Var2, zArr2, b42);
                                break;
                            }
                            break;
                    }
                }
            });
            this.N.addView(this.O, j0f.c(56.0f, -1));
            this.N.setVisibility(4);
            k66Var.addView(this.N, j0f.e(-1, 72, 80));
            this.P = new dn0(0, new mq6(this, b), j63.h, 320L, false);
            setBulletinDelegate(new ty(this, (byte) 12));
        } else {
            dh0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.Q = view;
        this.S.f(view);
        View view2 = this.Q;
        view2.setBackground(dh0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(dh0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        sn6 sn6Var2 = this.K;
        k66Var.addView(view4, sn6Var2 != null ? k66Var.indexOfChild(sn6Var2) : k66Var.getChildCount(), j0f.e(-1, 0, 80));
        dh0Var.k(k66Var, this.simpleActionBar, getResourceProvider());
        dh0Var.o = new ch0(this, k66Var, (byte) 6);
        this.S.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        g0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(ag6.H(' ', "FoundStories", i));
        }
        b0();
        f0();
        if (this.a == 1) {
            r13 = this.T != 9 ? (byte) 0 : (byte) 1;
            sn6 sn6Var3 = this.K;
            if (sn6Var3 != null && this.M != r13) {
                this.M = r13;
                sn6Var3.r(n35VarArr[r13], false);
            }
        }
        return k66Var;
    }

    public final boolean d0() {
        int i = this.a;
        return i == 1 || i == 2;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.G0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            oq6 oq6Var = this.S;
            if (oq6Var != null) {
                oq6Var.setUserInfo(userFull);
            }
        }
    }

    public final void e0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    public final void f0() {
        int i;
        oq6 oq6Var = this.S;
        if (oq6Var == null || this.simpleActionBar == null) {
            return;
        }
        int closestTab = oq6Var.getClosestTab();
        if (this.a != 3 || closestTab == 8) {
            int[] iArr = this.b.c;
            boolean z = ag6.a0;
            if (closestTab == 8 || closestTab == 9) {
                b8 b8Var = this.J;
                if (b8Var != null) {
                    b8Var.setEnabled(this.S.w());
                    b8 b8Var2 = this.J;
                    b8Var2.setAlpha(b8Var2.isEnabled() ? 1.0f : 0.5f);
                }
                b8 b8Var3 = this.I;
                if (b8Var3 != null) {
                    b8Var3.setEnabled(this.S.t());
                    b8 b8Var4 = this.I;
                    b8Var4.setAlpha(b8Var4.isEnabled() ? 1.0f : 0.5f);
                }
                int Y = this.S.Y(closestTab);
                if (this.a == 3) {
                    if (Y > 0) {
                        e0(ag6.H(' ', "FoundStories", Y));
                    }
                } else if (closestTab == 8) {
                    e0(Y > 0 ? ag6.G(Y, "ProfileMyStoriesCount", new Object[0]) : null);
                } else {
                    e0(Y > 0 ? ag6.G(Y, "ProfileStoriesArchiveCount", new Object[0]) : null);
                }
                g0(true);
                usa usaVar = this.s;
                if (usaVar != null) {
                    usaVar.Y(Y > 0, true);
                }
                b61 b61Var = this.O;
                if (b61Var != null) {
                    boolean z2 = !z && this.V == closestTab;
                    if (closestTab == 8) {
                        SparseArray sparseArray = this.w;
                        b61Var.i(ag6.G(sparseArray == null ? 0 : sparseArray.size(), "ArchiveStories", new Object[0]), z2, true);
                    } else {
                        b61Var.i(ag6.M0(2131745581, null), z2, true);
                    }
                    this.V = closestTab;
                }
                b8 b8Var5 = this.H;
                if (b8Var5 != null) {
                    boolean z3 = Y > 0;
                    b8Var5.setEnabled(z3);
                    this.H.setAlpha(z3 ? 1.0f : 0.5f);
                    return;
                }
                return;
            }
            if (closestTab == 11) {
                e0(ag6.G(getMessagesController().F1().c(), "SavedDialogsTabCount", new Object[0]));
                return;
            }
            if (closestTab >= 0) {
                if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                    if (closestTab == 0) {
                        if (this.S.getPhotosVideosTypeFilter() == 1) {
                            e0(ag6.G(iArr[6], "Photos", new Object[0]));
                            return;
                        } else if (this.S.getPhotosVideosTypeFilter() == 2) {
                            e0(ag6.G(iArr[7], "Videos", new Object[0]));
                            return;
                        } else {
                            e0(ag6.G(iArr[0], "Media", new Object[0]));
                            return;
                        }
                    }
                    if (closestTab == 1) {
                        e0(ag6.G(iArr[1], "Files", new Object[0]));
                        return;
                    }
                    if (closestTab == 2) {
                        e0(ag6.G(iArr[2], "Voice", new Object[0]));
                        return;
                    }
                    if (closestTab == 3) {
                        e0(ag6.G(iArr[3], "Links", new Object[0]));
                        return;
                    }
                    if (closestTab == 4) {
                        e0(ag6.G(iArr[4], "MusicFiles", new Object[0]));
                        return;
                    }
                    if (closestTab == 5) {
                        e0(ag6.G(iArr[5], "GIFs", new Object[0]));
                        return;
                    }
                    if (closestTab == 15 && (i = iArr[8]) >= 0) {
                        e0(ag6.G(i, "ProfilePollsCount", new Object[0]));
                    } else if (closestTab == 10) {
                        mg7 L0 = kh7.s1(this.currentAccount).L0(this.e);
                        e0(ag6.G(L0 == null ? 0 : L0.b.size() + L0.c, "Channels", new Object[0]));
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
                str = ag6.M0(2131746308, null);
            } else if (i == 1) {
                oq6 oq6Var = this.S;
                if (oq6Var != null && oq6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                str = ag6.M0(z2 ? 2131746308 : 2131746329, null);
            } else {
                long j = (this.f == 0 || this.e != getUserConfig().e()) ? this.e : this.f;
                if (j == 2666000) {
                    str = ag6.M0(2131754237, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = ag6.M0(2131748046, null);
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
                        str = X12.self ? ag6.M0(2131745573, null) : ix2.m(0, X12.first_name, X12.last_name);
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
                    str = ag6.M0(2131745087, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.U, str2)) {
            return;
        }
        this.U = str2;
        nsa nsaVar = this.simpleActionBar;
        if (!z) {
            nsaVar.setTitle(str2);
            return;
        }
        nsaVar.getClass();
        j63 j63Var = j63.h;
        if (nsaVar.N()) {
            nsaVar.c.e(str2, z3, 320L, j63Var);
        } else {
            nsaVar.setTitle(str2);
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
        if (!this.S.y0()) {
            return false;
        }
        oq6 oq6Var = this.S;
        return oq6Var.getSelectedTab() == oq6Var.L0.getFirstTabId();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            oq6 oq6Var = this.S;
            if (!oq6Var.F1) {
                return super.onBackPressed(z);
            }
            if (z) {
                oq6Var.F(false);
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
        getNotificationCenter().b(this, rt7.G0);
        getNotificationCenter().b(this, rt7.k5);
        getNotificationCenter().b(this, rt7.c3);
        if (uh3.D(this.e) && this.f == 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e));
            if (bjc.D(X1)) {
                getMessagesController().o3(this.classGuid, X1, false);
                this.d = getMessagesController().Y1(this.e);
            }
        }
        tpa tpaVar = this.b;
        if (tpaVar == null) {
            tpaVar = new tpa(this);
            this.b = tpaVar;
        }
        tpaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, rt7.G0);
        getNotificationCenter().n(this, rt7.k5);
        getNotificationCenter().n(this, rt7.c3);
        re7 re7Var = this.R;
        if (re7Var != null) {
            this.R = null;
            pl.e3(re7Var);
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
