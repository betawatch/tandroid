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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class co6 extends e implements sla, im4, kp7 {
    public boolean E;
    public boolean F;
    public int G;
    public a8 H;
    public a8 I;
    public a8 J;
    public hl6 K;
    public final n15[] L;
    public int M;
    public FrameLayout N;
    public c61 O;
    public fn0 P;
    public View Q;
    public ec7 R;
    public bo6 S;
    public int T;
    public String U;
    public int V;
    public int a;
    public rla b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public moa s;
    public SparseArray w;
    public a8 x;
    public a8 y;

    public co6(Bundle bundle, rla rlaVar) {
        super(bundle);
        this.E = true;
        this.F = true;
        this.G = -12;
        this.L = new n15[2];
        this.M = -1;
        this.b = rlaVar;
    }

    @Override // im4
    public final List D() {
        Activity parentActivity = getParentActivity();
        bq3 bq3Var = qfa.m;
        return Arrays.asList(new hm4((parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false) ? "Disable" : "Enable").concat(" shape detector learning debug"), new yn6(this, (byte) 1)));
    }

    @Override // sla
    public final void Q() {
        rla rlaVar;
        bo6 bo6Var = this.S;
        if (bo6Var != null && (rlaVar = this.b) != null) {
            bo6Var.setNewMediaCounts(rlaVar.c);
        }
        f0();
    }

    public final void b0() {
        if (this.S == null) {
            return;
        }
        int i = 0;
        int L = this.K != null ? hm.L(72.0f) : 0;
        bo6 bo6Var = this.S;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = zla.t2;
        bo6Var.i1(fh0.f(currentActionBarHeight - a.getCurrentActionBarHeight()) - hm.L(6.666f), fh0.e(this.mSystemInsets.b), fh0.e(this.mSystemInsets.d + L), this.mSystemInsets.d + L);
        if (this.Q != null) {
            int topPanelShift = this.S.getTopPanelShift() + hm.L(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            if (this.Q.getLayoutParams().height != topPanelShift) {
                this.Q.getLayoutParams().height = topPanelShift;
                this.Q.requestLayout();
            }
        }
        View view = this.navigationBarFadeView;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i2 = this.mSystemInsets.d;
            layoutParams.height = i2 + L;
            View view2 = this.navigationBarFadeView;
            if (i2 < hm.L(40.0f) && L <= 0) {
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
        float L = hm.L(72.0f) + this.mSystemInsets.d;
        this.K.setTranslationY((L * f) + (-r2));
        float f2 = 1.0f - f;
        this.K.setAlpha(f2);
        this.K.setVisibility(f < 1.0f ? 0 : 4);
        this.N.setTranslationY((L * f2) + (-this.mSystemInsets.d));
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
        fh0 fh0Var;
        int i;
        setHasOwnBackground(true);
        final byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new ge0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new tn5(this, (byte) 9));
        a46 a46Var = new a46((byte) 4, context, this);
        this.fragmentView = a46Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().G1().b && getMessagesController().G1().e()) {
            this.T = 11;
        }
        fh0 baseSimpleGlass = getBaseSimpleGlass();
        bo6 bo6Var = new bo6(this, context, this.e, this.b, this.c, this.d, this.T, this, new ao6(this), getResourceProvider(), baseSimpleGlass.c);
        this.S = bo6Var;
        bo6Var.setOnTopPanelShiftChanged(new yn6(this, b));
        this.S.L0.setOpen(true);
        this.S.setPinnedToTop(true);
        a46Var.addView(this.S, dve.c(-1.0f, -1));
        final byte b2 = 3;
        if (d0()) {
            moa a = this.simpleActionBar.v().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(nd6.M0(2131754834, null));
            this.s.Y(false, false);
            a8 e = this.s.e(8, R.drawable.msg_zoomin, nd6.M0(2131748372, null));
            this.I = e;
            e.setOnClickListener(new View.OnClickListener(this) { // from class: zn6
                public final /* synthetic */ co6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    s8b s8bVar;
                    s8b s8bVar2;
                    s8b s8bVar3;
                    s8b s8bVar4;
                    int i2;
                    byte b3 = b;
                    xx0 xx0Var = xx0.E;
                    co6 co6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean O1 = co6Var.S.O1(null, null);
                            if (O1 != null) {
                                co6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = co6Var.S.P1(null, null);
                            if (P1 != null) {
                                co6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = co6Var.E;
                            if (z && !co6Var.F) {
                                xx0Var.a();
                                a8 a8Var = co6Var.x;
                                int i3 = -co6Var.G;
                                co6Var.G = i3;
                                hm.A3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = co6Var.x;
                                boolean z2 = !z;
                                co6Var.E = z2;
                                a8Var2.setChecked(z2);
                                bo6 bo6Var2 = co6Var.S;
                                boolean z3 = co6Var.E;
                                boolean z4 = co6Var.F;
                                jka jkaVar = bo6Var2.f0;
                                if (jkaVar != null && (s8bVar2 = jkaVar.s) != null) {
                                    s8bVar2.n = z3;
                                    s8bVar2.o = z4;
                                    s8bVar2.d(true);
                                }
                                via viaVar = bo6Var2.h0;
                                if (viaVar != null && (s8bVar = viaVar.s) != null) {
                                    s8bVar.n = z3;
                                    s8bVar.o = z4;
                                    s8bVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = co6Var.F;
                            if (z5 && !co6Var.E) {
                                xx0Var.a();
                                a8 a8Var3 = co6Var.y;
                                int i4 = -co6Var.G;
                                co6Var.G = i4;
                                hm.A3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = co6Var.y;
                                boolean z6 = !z5;
                                co6Var.F = z6;
                                a8Var4.setChecked(z6);
                                bo6 bo6Var3 = co6Var.S;
                                boolean z7 = co6Var.E;
                                boolean z8 = co6Var.F;
                                jka jkaVar2 = bo6Var3.f0;
                                if (jkaVar2 != null && (s8bVar4 = jkaVar2.s) != null) {
                                    s8bVar4.n = z7;
                                    s8bVar4.o = z8;
                                    s8bVar4.d(true);
                                }
                                via viaVar2 = bo6Var3.h0;
                                if (viaVar2 != null && (s8bVar3 = viaVar2.s) != null) {
                                    s8bVar3.n = z7;
                                    s8bVar3.o = z8;
                                    s8bVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            co6 co6Var2 = this.b;
                            ec7 ec7Var = co6Var2.R;
                            if (ec7Var != null) {
                                ec7Var.run();
                                co6Var2.R = null;
                            }
                            v31.e();
                            boolean z9 = co6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (co6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < co6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((s67) co6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            co6Var2.S.E(false);
                            if (z9) {
                                co6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                co6Var2.getMessagesController().P1().q0(co6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                co6Var2.R = new ec7((Object) co6Var2, (Object) arrayList, z9, (byte) 28);
                                y75 y75Var = new y75(co6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? d41.b0(co6Var2).L(R.raw.contact_check, nd6.G(i2, "StorySavedTitle", new Object[0]), nd6.M0(2131744106, null), nd6.M0(2131743510, null), y75Var).j() : d41.b0(co6Var2).J(R.raw.chats_archived, nd6.G(i2, "StoryArchived", new Object[0]), nd6.M0(2131743510, null), 5000, false, y75Var).j()).w = new x56(co6Var2, zArr2, (byte) 29);
                                break;
                            }
                            break;
                    }
                }
            });
            a8 e2 = this.s.e(9, R.drawable.msg_zoomout, nd6.M0(2131748371, null));
            this.J = e2;
            e2.setOnClickListener(new View.OnClickListener(this) { // from class: zn6
                public final /* synthetic */ co6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    s8b s8bVar;
                    s8b s8bVar2;
                    s8b s8bVar3;
                    s8b s8bVar4;
                    int i2;
                    byte b3 = r2;
                    xx0 xx0Var = xx0.E;
                    co6 co6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean O1 = co6Var.S.O1(null, null);
                            if (O1 != null) {
                                co6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = co6Var.S.P1(null, null);
                            if (P1 != null) {
                                co6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = co6Var.E;
                            if (z && !co6Var.F) {
                                xx0Var.a();
                                a8 a8Var = co6Var.x;
                                int i3 = -co6Var.G;
                                co6Var.G = i3;
                                hm.A3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = co6Var.x;
                                boolean z2 = !z;
                                co6Var.E = z2;
                                a8Var2.setChecked(z2);
                                bo6 bo6Var2 = co6Var.S;
                                boolean z3 = co6Var.E;
                                boolean z4 = co6Var.F;
                                jka jkaVar = bo6Var2.f0;
                                if (jkaVar != null && (s8bVar2 = jkaVar.s) != null) {
                                    s8bVar2.n = z3;
                                    s8bVar2.o = z4;
                                    s8bVar2.d(true);
                                }
                                via viaVar = bo6Var2.h0;
                                if (viaVar != null && (s8bVar = viaVar.s) != null) {
                                    s8bVar.n = z3;
                                    s8bVar.o = z4;
                                    s8bVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = co6Var.F;
                            if (z5 && !co6Var.E) {
                                xx0Var.a();
                                a8 a8Var3 = co6Var.y;
                                int i4 = -co6Var.G;
                                co6Var.G = i4;
                                hm.A3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = co6Var.y;
                                boolean z6 = !z5;
                                co6Var.F = z6;
                                a8Var4.setChecked(z6);
                                bo6 bo6Var3 = co6Var.S;
                                boolean z7 = co6Var.E;
                                boolean z8 = co6Var.F;
                                jka jkaVar2 = bo6Var3.f0;
                                if (jkaVar2 != null && (s8bVar4 = jkaVar2.s) != null) {
                                    s8bVar4.n = z7;
                                    s8bVar4.o = z8;
                                    s8bVar4.d(true);
                                }
                                via viaVar2 = bo6Var3.h0;
                                if (viaVar2 != null && (s8bVar3 = viaVar2.s) != null) {
                                    s8bVar3.n = z7;
                                    s8bVar3.o = z8;
                                    s8bVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            co6 co6Var2 = this.b;
                            ec7 ec7Var = co6Var2.R;
                            if (ec7Var != null) {
                                ec7Var.run();
                                co6Var2.R = null;
                            }
                            v31.e();
                            boolean z9 = co6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (co6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < co6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((s67) co6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            co6Var2.S.E(false);
                            if (z9) {
                                co6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                co6Var2.getMessagesController().P1().q0(co6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                co6Var2.R = new ec7((Object) co6Var2, (Object) arrayList, z9, (byte) 28);
                                y75 y75Var = new y75(co6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? d41.b0(co6Var2).L(R.raw.contact_check, nd6.G(i2, "StorySavedTitle", new Object[0]), nd6.M0(2131744106, null), nd6.M0(2131743510, null), y75Var).j() : d41.b0(co6Var2).J(R.raw.chats_archived, nd6.G(i2, "StoryArchived", new Object[0]), nd6.M0(2131743510, null), 5000, false, y75Var).j()).w = new x56(co6Var2, zArr2, (byte) 29);
                                break;
                            }
                            break;
                    }
                }
            });
            a8 e3 = this.s.e(10, R.drawable.msg_calendar2, nd6.M0(2131752591, null));
            this.H = e3;
            e3.setEnabled(false);
            this.H.setAlpha(0.5f);
            this.s.a(-1);
            moa moaVar = this.s;
            a8 d = moaVar.d(6, 0, null, nd6.M0(2131748375, null), true, true, moaVar.n0);
            this.x = d;
            d.setChecked(this.E);
            final byte b3 = 2;
            this.x.setOnClickListener(new View.OnClickListener(this) { // from class: zn6
                public final /* synthetic */ co6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    s8b s8bVar;
                    s8b s8bVar2;
                    s8b s8bVar3;
                    s8b s8bVar4;
                    int i2;
                    byte b32 = b3;
                    xx0 xx0Var = xx0.E;
                    co6 co6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean O1 = co6Var.S.O1(null, null);
                            if (O1 != null) {
                                co6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = co6Var.S.P1(null, null);
                            if (P1 != null) {
                                co6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = co6Var.E;
                            if (z && !co6Var.F) {
                                xx0Var.a();
                                a8 a8Var = co6Var.x;
                                int i3 = -co6Var.G;
                                co6Var.G = i3;
                                hm.A3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = co6Var.x;
                                boolean z2 = !z;
                                co6Var.E = z2;
                                a8Var2.setChecked(z2);
                                bo6 bo6Var2 = co6Var.S;
                                boolean z3 = co6Var.E;
                                boolean z4 = co6Var.F;
                                jka jkaVar = bo6Var2.f0;
                                if (jkaVar != null && (s8bVar2 = jkaVar.s) != null) {
                                    s8bVar2.n = z3;
                                    s8bVar2.o = z4;
                                    s8bVar2.d(true);
                                }
                                via viaVar = bo6Var2.h0;
                                if (viaVar != null && (s8bVar = viaVar.s) != null) {
                                    s8bVar.n = z3;
                                    s8bVar.o = z4;
                                    s8bVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = co6Var.F;
                            if (z5 && !co6Var.E) {
                                xx0Var.a();
                                a8 a8Var3 = co6Var.y;
                                int i4 = -co6Var.G;
                                co6Var.G = i4;
                                hm.A3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = co6Var.y;
                                boolean z6 = !z5;
                                co6Var.F = z6;
                                a8Var4.setChecked(z6);
                                bo6 bo6Var3 = co6Var.S;
                                boolean z7 = co6Var.E;
                                boolean z8 = co6Var.F;
                                jka jkaVar2 = bo6Var3.f0;
                                if (jkaVar2 != null && (s8bVar4 = jkaVar2.s) != null) {
                                    s8bVar4.n = z7;
                                    s8bVar4.o = z8;
                                    s8bVar4.d(true);
                                }
                                via viaVar2 = bo6Var3.h0;
                                if (viaVar2 != null && (s8bVar3 = viaVar2.s) != null) {
                                    s8bVar3.n = z7;
                                    s8bVar3.o = z8;
                                    s8bVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            co6 co6Var2 = this.b;
                            ec7 ec7Var = co6Var2.R;
                            if (ec7Var != null) {
                                ec7Var.run();
                                co6Var2.R = null;
                            }
                            v31.e();
                            boolean z9 = co6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (co6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < co6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((s67) co6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            co6Var2.S.E(false);
                            if (z9) {
                                co6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                co6Var2.getMessagesController().P1().q0(co6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                co6Var2.R = new ec7((Object) co6Var2, (Object) arrayList, z9, (byte) 28);
                                y75 y75Var = new y75(co6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? d41.b0(co6Var2).L(R.raw.contact_check, nd6.G(i2, "StorySavedTitle", new Object[0]), nd6.M0(2131744106, null), nd6.M0(2131743510, null), y75Var).j() : d41.b0(co6Var2).J(R.raw.chats_archived, nd6.G(i2, "StoryArchived", new Object[0]), nd6.M0(2131743510, null), 5000, false, y75Var).j()).w = new x56(co6Var2, zArr2, (byte) 29);
                                break;
                            }
                            break;
                    }
                }
            });
            moa moaVar2 = this.s;
            a8 d2 = moaVar2.d(7, 0, null, nd6.M0(2131748374, null), true, true, moaVar2.n0);
            this.y = d2;
            d2.setChecked(this.F);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: zn6
                public final /* synthetic */ co6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    s8b s8bVar;
                    s8b s8bVar2;
                    s8b s8bVar3;
                    s8b s8bVar4;
                    int i2;
                    byte b32 = b2;
                    xx0 xx0Var = xx0.E;
                    co6 co6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean O1 = co6Var.S.O1(null, null);
                            if (O1 != null) {
                                co6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = co6Var.S.P1(null, null);
                            if (P1 != null) {
                                co6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = co6Var.E;
                            if (z && !co6Var.F) {
                                xx0Var.a();
                                a8 a8Var = co6Var.x;
                                int i3 = -co6Var.G;
                                co6Var.G = i3;
                                hm.A3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = co6Var.x;
                                boolean z2 = !z;
                                co6Var.E = z2;
                                a8Var2.setChecked(z2);
                                bo6 bo6Var2 = co6Var.S;
                                boolean z3 = co6Var.E;
                                boolean z4 = co6Var.F;
                                jka jkaVar = bo6Var2.f0;
                                if (jkaVar != null && (s8bVar2 = jkaVar.s) != null) {
                                    s8bVar2.n = z3;
                                    s8bVar2.o = z4;
                                    s8bVar2.d(true);
                                }
                                via viaVar = bo6Var2.h0;
                                if (viaVar != null && (s8bVar = viaVar.s) != null) {
                                    s8bVar.n = z3;
                                    s8bVar.o = z4;
                                    s8bVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = co6Var.F;
                            if (z5 && !co6Var.E) {
                                xx0Var.a();
                                a8 a8Var3 = co6Var.y;
                                int i4 = -co6Var.G;
                                co6Var.G = i4;
                                hm.A3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = co6Var.y;
                                boolean z6 = !z5;
                                co6Var.F = z6;
                                a8Var4.setChecked(z6);
                                bo6 bo6Var3 = co6Var.S;
                                boolean z7 = co6Var.E;
                                boolean z8 = co6Var.F;
                                jka jkaVar2 = bo6Var3.f0;
                                if (jkaVar2 != null && (s8bVar4 = jkaVar2.s) != null) {
                                    s8bVar4.n = z7;
                                    s8bVar4.o = z8;
                                    s8bVar4.d(true);
                                }
                                via viaVar2 = bo6Var3.h0;
                                if (viaVar2 != null && (s8bVar3 = viaVar2.s) != null) {
                                    s8bVar3.n = z7;
                                    s8bVar3.o = z8;
                                    s8bVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            co6 co6Var2 = this.b;
                            ec7 ec7Var = co6Var2.R;
                            if (ec7Var != null) {
                                ec7Var.run();
                                co6Var2.R = null;
                            }
                            v31.e();
                            boolean z9 = co6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (co6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < co6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((s67) co6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            co6Var2.S.E(false);
                            if (z9) {
                                co6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                co6Var2.getMessagesController().P1().q0(co6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                co6Var2.R = new ec7((Object) co6Var2, (Object) arrayList, z9, (byte) 28);
                                y75 y75Var = new y75(co6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? d41.b0(co6Var2).L(R.raw.contact_check, nd6.G(i2, "StorySavedTitle", new Object[0]), nd6.M0(2131744106, null), nd6.M0(2131743510, null), y75Var).j() : d41.b0(co6Var2).J(R.raw.chats_archived, nd6.G(i2, "StoryArchived", new Object[0]), nd6.M0(2131743510, null), 5000, false, y75Var).j()).w = new x56(co6Var2, zArr2, (byte) 29);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        int i2 = this.a;
        n15[] n15VarArr = this.L;
        if (i2 == 1) {
            hl6 hl6Var = new hl6(context, getResourceProvider());
            this.K = hl6Var;
            hl6Var.setClipChildren(false);
            this.K.setPadding(hm.L(12.0f), hm.L(12.0f), hm.L(12.0f), hm.L(12.0f));
            n15VarArr[0] = n15.c(context, getResourceProvider(), m15.S, 2131746346);
            n15VarArr[1] = n15.c(context, getResourceProvider(), m15.T, 2131746322);
            for (int i3 = 0; i3 < n15VarArr.length; i3++) {
                n15VarArr[i3].setOnClickListener(new w0(this, i3, (byte) 11));
                this.K.addView(n15VarArr[i3]);
                this.K.j(n15VarArr[i3], true, false);
            }
            fh0Var = baseSimpleGlass;
            jm0 c = fh0Var.c.c(this.K, swd.g(getResourceProvider()), false);
            um8.r(c, hm.L(28.0f), 7.666f);
            this.K.setBackground(c);
            a46Var.addView(this.K, dve.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.N = frameLayout;
            frameLayout.setPadding(hm.L(16.0f), hm.L(8.0f), hm.L(16.0f), hm.L(8.0f));
            c61 c61Var = new c61(getResourceProvider(), context, true);
            this.O = c61Var;
            c61Var.i(nd6.M0(2131745605, null), false, true);
            this.O.setShowZero(true);
            this.O.c(0, false);
            this.O.setEnabled(false);
            final byte b4 = 4;
            this.O.setOnClickListener(new View.OnClickListener(this) { // from class: zn6
                public final /* synthetic */ co6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    s8b s8bVar;
                    s8b s8bVar2;
                    s8b s8bVar3;
                    s8b s8bVar4;
                    int i22;
                    byte b32 = b4;
                    xx0 xx0Var = xx0.E;
                    co6 co6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean O1 = co6Var.S.O1(null, null);
                            if (O1 != null) {
                                co6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = co6Var.S.P1(null, null);
                            if (P1 != null) {
                                co6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = co6Var.E;
                            if (z && !co6Var.F) {
                                xx0Var.a();
                                a8 a8Var = co6Var.x;
                                int i32 = -co6Var.G;
                                co6Var.G = i32;
                                hm.A3(i32, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = co6Var.x;
                                boolean z2 = !z;
                                co6Var.E = z2;
                                a8Var2.setChecked(z2);
                                bo6 bo6Var2 = co6Var.S;
                                boolean z3 = co6Var.E;
                                boolean z4 = co6Var.F;
                                jka jkaVar = bo6Var2.f0;
                                if (jkaVar != null && (s8bVar2 = jkaVar.s) != null) {
                                    s8bVar2.n = z3;
                                    s8bVar2.o = z4;
                                    s8bVar2.d(true);
                                }
                                via viaVar = bo6Var2.h0;
                                if (viaVar != null && (s8bVar = viaVar.s) != null) {
                                    s8bVar.n = z3;
                                    s8bVar.o = z4;
                                    s8bVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = co6Var.F;
                            if (z5 && !co6Var.E) {
                                xx0Var.a();
                                a8 a8Var3 = co6Var.y;
                                int i4 = -co6Var.G;
                                co6Var.G = i4;
                                hm.A3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = co6Var.y;
                                boolean z6 = !z5;
                                co6Var.F = z6;
                                a8Var4.setChecked(z6);
                                bo6 bo6Var3 = co6Var.S;
                                boolean z7 = co6Var.E;
                                boolean z8 = co6Var.F;
                                jka jkaVar2 = bo6Var3.f0;
                                if (jkaVar2 != null && (s8bVar4 = jkaVar2.s) != null) {
                                    s8bVar4.n = z7;
                                    s8bVar4.o = z8;
                                    s8bVar4.d(true);
                                }
                                via viaVar2 = bo6Var3.h0;
                                if (viaVar2 != null && (s8bVar3 = viaVar2.s) != null) {
                                    s8bVar3.n = z7;
                                    s8bVar3.o = z8;
                                    s8bVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            co6 co6Var2 = this.b;
                            ec7 ec7Var = co6Var2.R;
                            if (ec7Var != null) {
                                ec7Var.run();
                                co6Var2.R = null;
                            }
                            v31.e();
                            boolean z9 = co6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (co6Var2.w != null) {
                                i22 = 0;
                                for (int i5 = 0; i5 < co6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((s67) co6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i22++;
                                    }
                                }
                            } else {
                                i22 = 0;
                            }
                            co6Var2.S.E(false);
                            if (z9) {
                                co6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                co6Var2.getMessagesController().P1().q0(co6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                co6Var2.R = new ec7((Object) co6Var2, (Object) arrayList, z9, (byte) 28);
                                y75 y75Var = new y75(co6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? d41.b0(co6Var2).L(R.raw.contact_check, nd6.G(i22, "StorySavedTitle", new Object[0]), nd6.M0(2131744106, null), nd6.M0(2131743510, null), y75Var).j() : d41.b0(co6Var2).J(R.raw.chats_archived, nd6.G(i22, "StoryArchived", new Object[0]), nd6.M0(2131743510, null), 5000, false, y75Var).j()).w = new x56(co6Var2, zArr2, (byte) 29);
                                break;
                            }
                            break;
                    }
                }
            });
            this.N.addView(this.O, dve.c(56.0f, -1));
            this.N.setVisibility(4);
            a46Var.addView(this.N, dve.e(-1, 72, 80));
            this.P = new fn0(0, new lh6(this, (byte) 3), r53.h, 320L, false);
            setBulletinDelegate(new s20(this, (byte) 12));
        } else {
            fh0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.Q = view;
        this.S.e(view);
        View view2 = this.Q;
        view2.setBackground(fh0Var.a(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(fh0Var.b(view3));
        View view4 = this.navigationBarFadeView;
        hl6 hl6Var2 = this.K;
        a46Var.addView(view4, hl6Var2 != null ? a46Var.indexOfChild(hl6Var2) : a46Var.getChildCount(), dve.e(-1, 0, 80));
        fh0Var.i(a46Var, this.simpleActionBar, getResourceProvider());
        fh0Var.o = new eh0(this, a46Var, (byte) 6);
        this.S.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        g0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(nd6.H(' ', "FoundStories", i));
        }
        b0();
        f0();
        if (this.a == 1) {
            r13 = this.T != 9 ? (byte) 0 : (byte) 1;
            hl6 hl6Var3 = this.K;
            if (hl6Var3 != null && this.M != r13) {
                this.M = r13;
                hl6Var3.r(n15VarArr[r13], false);
            }
        }
        return a46Var;
    }

    public final boolean d0() {
        int i = this.a;
        return i == 1 || i == 2;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.E0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            bo6 bo6Var = this.S;
            if (bo6Var != null) {
                bo6Var.setUserInfo(userFull);
            }
        }
    }

    public final void e0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    public final void f0() {
        int i;
        bo6 bo6Var = this.S;
        if (bo6Var == null || this.simpleActionBar == null) {
            return;
        }
        int closestTab = bo6Var.getClosestTab();
        if (this.a != 3 || closestTab == 8) {
            int[] iArr = this.b.c;
            boolean z = nd6.a0;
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
                        e0(nd6.H(' ', "FoundStories", W));
                    }
                } else if (closestTab == 8) {
                    e0(W > 0 ? nd6.G(W, "ProfileMyStoriesCount", new Object[0]) : null);
                } else {
                    e0(W > 0 ? nd6.G(W, "ProfileStoriesArchiveCount", new Object[0]) : null);
                }
                g0(true);
                moa moaVar = this.s;
                if (moaVar != null) {
                    moaVar.Y(W > 0, true);
                }
                c61 c61Var = this.O;
                if (c61Var != null) {
                    boolean z2 = !z && this.V == closestTab;
                    if (closestTab == 8) {
                        SparseArray sparseArray = this.w;
                        c61Var.i(nd6.G(sparseArray == null ? 0 : sparseArray.size(), "ArchiveStories", new Object[0]), z2, true);
                    } else {
                        c61Var.i(nd6.M0(2131745605, null), z2, true);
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
                e0(nd6.G(getMessagesController().G1().c(), "SavedDialogsTabCount", new Object[0]));
                return;
            }
            if (closestTab >= 0) {
                if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                    if (closestTab == 0) {
                        if (this.S.getPhotosVideosTypeFilter() == 1) {
                            e0(nd6.G(iArr[6], "Photos", new Object[0]));
                            return;
                        } else if (this.S.getPhotosVideosTypeFilter() == 2) {
                            e0(nd6.G(iArr[7], "Videos", new Object[0]));
                            return;
                        } else {
                            e0(nd6.G(iArr[0], "Media", new Object[0]));
                            return;
                        }
                    }
                    if (closestTab == 1) {
                        e0(nd6.G(iArr[1], "Files", new Object[0]));
                        return;
                    }
                    if (closestTab == 2) {
                        e0(nd6.G(iArr[2], "Voice", new Object[0]));
                        return;
                    }
                    if (closestTab == 3) {
                        e0(nd6.G(iArr[3], "Links", new Object[0]));
                        return;
                    }
                    if (closestTab == 4) {
                        e0(nd6.G(iArr[4], "MusicFiles", new Object[0]));
                        return;
                    }
                    if (closestTab == 5) {
                        e0(nd6.G(iArr[5], "GIFs", new Object[0]));
                        return;
                    }
                    if (closestTab == 15 && (i = iArr[8]) >= 0) {
                        e0(nd6.G(i, "ProfilePollsCount", new Object[0]));
                    } else if (closestTab == 10) {
                        ae7 M0 = ye7.t1(this.currentAccount).M0(this.e);
                        e0(nd6.G(M0 == null ? 0 : M0.b.size() + M0.c, "Channels", new Object[0]));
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
                str = nd6.M0(2131746329, null);
            } else if (i == 1) {
                bo6 bo6Var = this.S;
                if (bo6Var != null && bo6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                str = nd6.M0(z2 ? 2131746329 : 2131746350, null);
            } else {
                long j = (this.f == 0 || this.e != getUserConfig().e()) ? this.e : this.f;
                if (j == 2666000) {
                    str = nd6.M0(2131754213, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = nd6.M0(2131748025, null);
                } else if (fh3.B(j)) {
                    TLRPC.EncryptedChat b1 = getMessagesController().b1(Integer.valueOf((int) (j & 4294967295L)));
                    TLRPC.User Y1 = b1 != null ? getMessagesController().Y1(Long.valueOf(b1.user_id)) : null;
                    if (Y1 != null) {
                        str = rw2.m(0, Y1.first_name, Y1.last_name);
                    }
                    str = null;
                } else if (fh3.D(j)) {
                    TLRPC.User Y12 = getMessagesController().Y1(Long.valueOf(j));
                    if (Y12 != null) {
                        str = Y12.self ? nd6.M0(2131745597, null) : rw2.m(0, Y12.first_name, Y12.last_name);
                    }
                    str = null;
                } else {
                    TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j));
                    if (N0 != null) {
                        str = N0.title;
                    }
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    str = nd6.M0(2131745111, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.U, str2)) {
            return;
        }
        this.U = str2;
        eoa eoaVar = this.simpleActionBar;
        if (!z) {
            eoaVar.setTitle(str2);
        } else {
            eoaVar.getClass();
            eoaVar.L(str2, z3, 320L, r53.h);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        int navigationBarColor = super.getNavigationBarColor();
        return (getLastStoryViewer() == null || !getLastStoryViewer().y()) ? navigationBarColor : getLastStoryViewer().e(navigationBarColor);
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
        bo6 bo6Var = this.S;
        return bo6Var.getSelectedTab() == bo6Var.L0.getFirstTabId();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            bo6 bo6Var = this.S;
            if (!bo6Var.F1) {
                return super.onBackPressed(z);
            }
            if (z) {
                bo6Var.E(false);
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
        getNotificationCenter().b(this, op7.E0);
        getNotificationCenter().b(this, op7.i5);
        getNotificationCenter().b(this, op7.a3);
        if (fh3.D(this.e) && this.f == 0) {
            TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.e));
            if (nec.D(Y1)) {
                getMessagesController().p3(this.classGuid, Y1, false);
                this.d = getMessagesController().Z1(this.e);
            }
        }
        rla rlaVar = this.b;
        if (rlaVar == null) {
            rlaVar = new rla(this);
            this.b = rlaVar;
        }
        rlaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, op7.E0);
        getNotificationCenter().n(this, op7.i5);
        getNotificationCenter().n(this, op7.a3);
        ec7 ec7Var = this.R;
        if (ec7Var != null) {
            this.R = null;
            hm.c3(ec7Var);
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
