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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cq6 extends e implements moa, vn4, zr7 {
    public boolean E;
    public boolean F;
    public int G;
    public a8 H;
    public a8 I;
    public a8 J;
    public gn6 K;
    public final d35[] L;
    public int M;
    public FrameLayout N;
    public a61 O;
    public cn0 P;
    public View Q;
    public ce7 R;
    public bq6 S;
    public int T;
    public String U;
    public int V;
    public int a;
    public loa b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public hra s;
    public SparseArray w;
    public a8 x;
    public a8 y;

    public cq6(Bundle bundle, loa loaVar) {
        super(bundle);
        this.E = true;
        this.F = true;
        this.G = -12;
        this.L = new d35[2];
        this.M = -1;
        this.b = loaVar;
    }

    @Override // vn4
    public final List E() {
        Activity parentActivity = getParentActivity();
        vq3 vq3Var = kia.m;
        return Arrays.asList(new un4((parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false) ? "Disable" : "Enable").concat(" shape detector learning debug"), new xp6(this, (byte) 1)));
    }

    @Override // moa
    public final void R() {
        loa loaVar;
        bq6 bq6Var = this.S;
        if (bq6Var != null && (loaVar = this.b) != null) {
            bq6Var.setNewMediaCounts(loaVar.c);
        }
        f0();
    }

    public final void b0() {
        if (this.S == null) {
            return;
        }
        int i = 0;
        int M = this.K != null ? ol.M(72.0f) : 0;
        bq6 bq6Var = this.S;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = toa.t2;
        bq6Var.i1(ch0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - ol.M(6.666f), ch0.g(this.mSystemInsets.b), ch0.g(this.mSystemInsets.d + M), this.mSystemInsets.d + M);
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new xv5(this, (byte) 8));
        z56 z56Var = new z56((byte) 4, context, this);
        this.fragmentView = z56Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().F1().b && getMessagesController().F1().e()) {
            this.T = 11;
        }
        ch0 baseSimpleGlass = getBaseSimpleGlass();
        bq6 bq6Var = new bq6(this, context, this.e, this.b, this.c, this.d, this.T, this, new aq6(this), getResourceProvider(), baseSimpleGlass.c);
        this.S = bq6Var;
        bq6Var.setOnTopPanelShiftChanged(new xp6(this, b));
        this.S.L0.setOpen(true);
        this.S.setPinnedToTop(true);
        z56Var.addView(this.S, sye.c(-1.0f, -1));
        final byte b2 = 3;
        if (d0()) {
            hra a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(of6.M0(2131754834, null));
            this.s.Y(false, false);
            a8 e = this.s.e(8, R.drawable.msg_zoomin, of6.M0(2131748393, null));
            this.I = e;
            e.setOnClickListener(new View.OnClickListener(this) { // from class: yp6
                public final /* synthetic */ cq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    pbb pbbVar;
                    pbb pbbVar2;
                    pbb pbbVar3;
                    pbb pbbVar4;
                    int i2;
                    byte b3 = b;
                    vx0 vx0Var = vx0.E;
                    cq6 cq6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean O1 = cq6Var.S.O1(null, null);
                            if (O1 != null) {
                                cq6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = cq6Var.S.P1(null, null);
                            if (P1 != null) {
                                cq6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = cq6Var.E;
                            if (z && !cq6Var.F) {
                                vx0Var.a();
                                a8 a8Var = cq6Var.x;
                                int i3 = -cq6Var.G;
                                cq6Var.G = i3;
                                ol.B3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = cq6Var.x;
                                boolean z2 = !z;
                                cq6Var.E = z2;
                                a8Var2.setChecked(z2);
                                bq6 bq6Var2 = cq6Var.S;
                                boolean z3 = cq6Var.E;
                                boolean z4 = cq6Var.F;
                                cna cnaVar = bq6Var2.f0;
                                if (cnaVar != null && (pbbVar2 = cnaVar.s) != null) {
                                    pbbVar2.n = z3;
                                    pbbVar2.o = z4;
                                    pbbVar2.d(true);
                                }
                                ola olaVar = bq6Var2.h0;
                                if (olaVar != null && (pbbVar = olaVar.s) != null) {
                                    pbbVar.n = z3;
                                    pbbVar.o = z4;
                                    pbbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = cq6Var.F;
                            if (z5 && !cq6Var.E) {
                                vx0Var.a();
                                a8 a8Var3 = cq6Var.y;
                                int i4 = -cq6Var.G;
                                cq6Var.G = i4;
                                ol.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = cq6Var.y;
                                boolean z6 = !z5;
                                cq6Var.F = z6;
                                a8Var4.setChecked(z6);
                                bq6 bq6Var3 = cq6Var.S;
                                boolean z7 = cq6Var.E;
                                boolean z8 = cq6Var.F;
                                cna cnaVar2 = bq6Var3.f0;
                                if (cnaVar2 != null && (pbbVar4 = cnaVar2.s) != null) {
                                    pbbVar4.n = z7;
                                    pbbVar4.o = z8;
                                    pbbVar4.d(true);
                                }
                                ola olaVar2 = bq6Var3.h0;
                                if (olaVar2 != null && (pbbVar3 = olaVar2.s) != null) {
                                    pbbVar3.n = z7;
                                    pbbVar3.o = z8;
                                    pbbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            cq6 cq6Var2 = this.b;
                            ce7 ce7Var = cq6Var2.R;
                            if (ce7Var != null) {
                                ce7Var.run();
                                cq6Var2.R = null;
                            }
                            t31.e();
                            boolean z9 = cq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (cq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < cq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((s87) cq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            cq6Var2.S.E(false);
                            if (z9) {
                                cq6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                cq6Var2.getMessagesController().O1().q0(cq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b4 = 28;
                                cq6Var2.R = new ce7(cq6Var2, arrayList, z9, b4);
                                y95 y95Var = new y95(cq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? b41.b0(cq6Var2).L(R.raw.contact_check, of6.G(i2, "StorySavedTitle", new Object[0]), of6.M0(2131744124, null), of6.M0(2131743528, null), y95Var).j() : b41.b0(cq6Var2).J(R.raw.chats_archived, of6.G(i2, "StoryArchived", new Object[0]), of6.M0(2131743528, null), 5000, false, y95Var).j()).w = new w96(cq6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
            a8 e2 = this.s.e(9, R.drawable.msg_zoomout, of6.M0(2131748392, null));
            this.J = e2;
            e2.setOnClickListener(new View.OnClickListener(this) { // from class: yp6
                public final /* synthetic */ cq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    pbb pbbVar;
                    pbb pbbVar2;
                    pbb pbbVar3;
                    pbb pbbVar4;
                    int i2;
                    byte b3 = r2;
                    vx0 vx0Var = vx0.E;
                    cq6 cq6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean O1 = cq6Var.S.O1(null, null);
                            if (O1 != null) {
                                cq6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = cq6Var.S.P1(null, null);
                            if (P1 != null) {
                                cq6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = cq6Var.E;
                            if (z && !cq6Var.F) {
                                vx0Var.a();
                                a8 a8Var = cq6Var.x;
                                int i3 = -cq6Var.G;
                                cq6Var.G = i3;
                                ol.B3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = cq6Var.x;
                                boolean z2 = !z;
                                cq6Var.E = z2;
                                a8Var2.setChecked(z2);
                                bq6 bq6Var2 = cq6Var.S;
                                boolean z3 = cq6Var.E;
                                boolean z4 = cq6Var.F;
                                cna cnaVar = bq6Var2.f0;
                                if (cnaVar != null && (pbbVar2 = cnaVar.s) != null) {
                                    pbbVar2.n = z3;
                                    pbbVar2.o = z4;
                                    pbbVar2.d(true);
                                }
                                ola olaVar = bq6Var2.h0;
                                if (olaVar != null && (pbbVar = olaVar.s) != null) {
                                    pbbVar.n = z3;
                                    pbbVar.o = z4;
                                    pbbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = cq6Var.F;
                            if (z5 && !cq6Var.E) {
                                vx0Var.a();
                                a8 a8Var3 = cq6Var.y;
                                int i4 = -cq6Var.G;
                                cq6Var.G = i4;
                                ol.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = cq6Var.y;
                                boolean z6 = !z5;
                                cq6Var.F = z6;
                                a8Var4.setChecked(z6);
                                bq6 bq6Var3 = cq6Var.S;
                                boolean z7 = cq6Var.E;
                                boolean z8 = cq6Var.F;
                                cna cnaVar2 = bq6Var3.f0;
                                if (cnaVar2 != null && (pbbVar4 = cnaVar2.s) != null) {
                                    pbbVar4.n = z7;
                                    pbbVar4.o = z8;
                                    pbbVar4.d(true);
                                }
                                ola olaVar2 = bq6Var3.h0;
                                if (olaVar2 != null && (pbbVar3 = olaVar2.s) != null) {
                                    pbbVar3.n = z7;
                                    pbbVar3.o = z8;
                                    pbbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            cq6 cq6Var2 = this.b;
                            ce7 ce7Var = cq6Var2.R;
                            if (ce7Var != null) {
                                ce7Var.run();
                                cq6Var2.R = null;
                            }
                            t31.e();
                            boolean z9 = cq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (cq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < cq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((s87) cq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            cq6Var2.S.E(false);
                            if (z9) {
                                cq6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                cq6Var2.getMessagesController().O1().q0(cq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b4 = 28;
                                cq6Var2.R = new ce7(cq6Var2, arrayList, z9, b4);
                                y95 y95Var = new y95(cq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? b41.b0(cq6Var2).L(R.raw.contact_check, of6.G(i2, "StorySavedTitle", new Object[0]), of6.M0(2131744124, null), of6.M0(2131743528, null), y95Var).j() : b41.b0(cq6Var2).J(R.raw.chats_archived, of6.G(i2, "StoryArchived", new Object[0]), of6.M0(2131743528, null), 5000, false, y95Var).j()).w = new w96(cq6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
            a8 e3 = this.s.e(10, R.drawable.msg_calendar2, of6.M0(2131752615, null));
            this.H = e3;
            e3.setEnabled(false);
            this.H.setAlpha(0.5f);
            this.s.a(-1);
            hra hraVar = this.s;
            a8 d = hraVar.d(6, 0, null, of6.M0(2131748396, null), true, true, hraVar.n0);
            this.x = d;
            d.setChecked(this.E);
            final byte b3 = 2;
            this.x.setOnClickListener(new View.OnClickListener(this) { // from class: yp6
                public final /* synthetic */ cq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    pbb pbbVar;
                    pbb pbbVar2;
                    pbb pbbVar3;
                    pbb pbbVar4;
                    int i2;
                    byte b32 = b3;
                    vx0 vx0Var = vx0.E;
                    cq6 cq6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean O1 = cq6Var.S.O1(null, null);
                            if (O1 != null) {
                                cq6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = cq6Var.S.P1(null, null);
                            if (P1 != null) {
                                cq6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = cq6Var.E;
                            if (z && !cq6Var.F) {
                                vx0Var.a();
                                a8 a8Var = cq6Var.x;
                                int i3 = -cq6Var.G;
                                cq6Var.G = i3;
                                ol.B3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = cq6Var.x;
                                boolean z2 = !z;
                                cq6Var.E = z2;
                                a8Var2.setChecked(z2);
                                bq6 bq6Var2 = cq6Var.S;
                                boolean z3 = cq6Var.E;
                                boolean z4 = cq6Var.F;
                                cna cnaVar = bq6Var2.f0;
                                if (cnaVar != null && (pbbVar2 = cnaVar.s) != null) {
                                    pbbVar2.n = z3;
                                    pbbVar2.o = z4;
                                    pbbVar2.d(true);
                                }
                                ola olaVar = bq6Var2.h0;
                                if (olaVar != null && (pbbVar = olaVar.s) != null) {
                                    pbbVar.n = z3;
                                    pbbVar.o = z4;
                                    pbbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = cq6Var.F;
                            if (z5 && !cq6Var.E) {
                                vx0Var.a();
                                a8 a8Var3 = cq6Var.y;
                                int i4 = -cq6Var.G;
                                cq6Var.G = i4;
                                ol.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = cq6Var.y;
                                boolean z6 = !z5;
                                cq6Var.F = z6;
                                a8Var4.setChecked(z6);
                                bq6 bq6Var3 = cq6Var.S;
                                boolean z7 = cq6Var.E;
                                boolean z8 = cq6Var.F;
                                cna cnaVar2 = bq6Var3.f0;
                                if (cnaVar2 != null && (pbbVar4 = cnaVar2.s) != null) {
                                    pbbVar4.n = z7;
                                    pbbVar4.o = z8;
                                    pbbVar4.d(true);
                                }
                                ola olaVar2 = bq6Var3.h0;
                                if (olaVar2 != null && (pbbVar3 = olaVar2.s) != null) {
                                    pbbVar3.n = z7;
                                    pbbVar3.o = z8;
                                    pbbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            cq6 cq6Var2 = this.b;
                            ce7 ce7Var = cq6Var2.R;
                            if (ce7Var != null) {
                                ce7Var.run();
                                cq6Var2.R = null;
                            }
                            t31.e();
                            boolean z9 = cq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (cq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < cq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((s87) cq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            cq6Var2.S.E(false);
                            if (z9) {
                                cq6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                cq6Var2.getMessagesController().O1().q0(cq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b4 = 28;
                                cq6Var2.R = new ce7(cq6Var2, arrayList, z9, b4);
                                y95 y95Var = new y95(cq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? b41.b0(cq6Var2).L(R.raw.contact_check, of6.G(i2, "StorySavedTitle", new Object[0]), of6.M0(2131744124, null), of6.M0(2131743528, null), y95Var).j() : b41.b0(cq6Var2).J(R.raw.chats_archived, of6.G(i2, "StoryArchived", new Object[0]), of6.M0(2131743528, null), 5000, false, y95Var).j()).w = new w96(cq6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
            hra hraVar2 = this.s;
            a8 d2 = hraVar2.d(7, 0, null, of6.M0(2131748395, null), true, true, hraVar2.n0);
            this.y = d2;
            d2.setChecked(this.F);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: yp6
                public final /* synthetic */ cq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    pbb pbbVar;
                    pbb pbbVar2;
                    pbb pbbVar3;
                    pbb pbbVar4;
                    int i2;
                    byte b32 = b2;
                    vx0 vx0Var = vx0.E;
                    cq6 cq6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean O1 = cq6Var.S.O1(null, null);
                            if (O1 != null) {
                                cq6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = cq6Var.S.P1(null, null);
                            if (P1 != null) {
                                cq6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = cq6Var.E;
                            if (z && !cq6Var.F) {
                                vx0Var.a();
                                a8 a8Var = cq6Var.x;
                                int i3 = -cq6Var.G;
                                cq6Var.G = i3;
                                ol.B3(i3, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = cq6Var.x;
                                boolean z2 = !z;
                                cq6Var.E = z2;
                                a8Var2.setChecked(z2);
                                bq6 bq6Var2 = cq6Var.S;
                                boolean z3 = cq6Var.E;
                                boolean z4 = cq6Var.F;
                                cna cnaVar = bq6Var2.f0;
                                if (cnaVar != null && (pbbVar2 = cnaVar.s) != null) {
                                    pbbVar2.n = z3;
                                    pbbVar2.o = z4;
                                    pbbVar2.d(true);
                                }
                                ola olaVar = bq6Var2.h0;
                                if (olaVar != null && (pbbVar = olaVar.s) != null) {
                                    pbbVar.n = z3;
                                    pbbVar.o = z4;
                                    pbbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = cq6Var.F;
                            if (z5 && !cq6Var.E) {
                                vx0Var.a();
                                a8 a8Var3 = cq6Var.y;
                                int i4 = -cq6Var.G;
                                cq6Var.G = i4;
                                ol.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = cq6Var.y;
                                boolean z6 = !z5;
                                cq6Var.F = z6;
                                a8Var4.setChecked(z6);
                                bq6 bq6Var3 = cq6Var.S;
                                boolean z7 = cq6Var.E;
                                boolean z8 = cq6Var.F;
                                cna cnaVar2 = bq6Var3.f0;
                                if (cnaVar2 != null && (pbbVar4 = cnaVar2.s) != null) {
                                    pbbVar4.n = z7;
                                    pbbVar4.o = z8;
                                    pbbVar4.d(true);
                                }
                                ola olaVar2 = bq6Var3.h0;
                                if (olaVar2 != null && (pbbVar3 = olaVar2.s) != null) {
                                    pbbVar3.n = z7;
                                    pbbVar3.o = z8;
                                    pbbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            cq6 cq6Var2 = this.b;
                            ce7 ce7Var = cq6Var2.R;
                            if (ce7Var != null) {
                                ce7Var.run();
                                cq6Var2.R = null;
                            }
                            t31.e();
                            boolean z9 = cq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (cq6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < cq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((s87) cq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            cq6Var2.S.E(false);
                            if (z9) {
                                cq6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                cq6Var2.getMessagesController().O1().q0(cq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b4 = 28;
                                cq6Var2.R = new ce7(cq6Var2, arrayList, z9, b4);
                                y95 y95Var = new y95(cq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? b41.b0(cq6Var2).L(R.raw.contact_check, of6.G(i2, "StorySavedTitle", new Object[0]), of6.M0(2131744124, null), of6.M0(2131743528, null), y95Var).j() : b41.b0(cq6Var2).J(R.raw.chats_archived, of6.G(i2, "StoryArchived", new Object[0]), of6.M0(2131743528, null), 5000, false, y95Var).j()).w = new w96(cq6Var2, zArr2, b4);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        int i2 = this.a;
        d35[] d35VarArr = this.L;
        if (i2 == 1) {
            gn6 gn6Var = new gn6(context, getResourceProvider());
            this.K = gn6Var;
            gn6Var.setClipChildren(false);
            this.K.setPadding(ol.M(12.0f), ol.M(12.0f), ol.M(12.0f), ol.M(12.0f));
            d35VarArr[0] = d35.c(context, getResourceProvider(), c35.S, 2131746365);
            d35VarArr[1] = d35.c(context, getResourceProvider(), c35.T, 2131746341);
            for (int i3 = 0; i3 < d35VarArr.length; i3++) {
                d35VarArr[i3].setOnClickListener(new w0(this, i3, (byte) 11));
                this.K.addView(d35VarArr[i3]);
                this.K.j(d35VarArr[i3], true, false);
            }
            ch0Var = baseSimpleGlass;
            gm0 c = ch0Var.c.c(this.K, h0e.g(getResourceProvider()), false);
            np8.r(c, ol.M(28.0f), 7.666f);
            this.K.setBackground(c);
            z56Var.addView(this.K, sye.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.N = frameLayout;
            frameLayout.setPadding(ol.M(16.0f), ol.M(8.0f), ol.M(16.0f), ol.M(8.0f));
            a61 a61Var = new a61(getResourceProvider(), context, true);
            this.O = a61Var;
            a61Var.i(of6.M0(2131745624, null), false, true);
            this.O.setShowZero(true);
            this.O.c(0, false);
            this.O.setEnabled(false);
            final byte b4 = 4;
            this.O.setOnClickListener(new View.OnClickListener(this) { // from class: yp6
                public final /* synthetic */ cq6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    pbb pbbVar;
                    pbb pbbVar2;
                    pbb pbbVar3;
                    pbb pbbVar4;
                    int i22;
                    byte b32 = b4;
                    vx0 vx0Var = vx0.E;
                    cq6 cq6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean O1 = cq6Var.S.O1(null, null);
                            if (O1 != null) {
                                cq6Var.h0(true, O1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean P1 = cq6Var.S.P1(null, null);
                            if (P1 != null) {
                                cq6Var.h0(P1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = cq6Var.E;
                            if (z && !cq6Var.F) {
                                vx0Var.a();
                                a8 a8Var = cq6Var.x;
                                int i32 = -cq6Var.G;
                                cq6Var.G = i32;
                                ol.B3(i32, a8Var, null);
                                break;
                            } else {
                                a8 a8Var2 = cq6Var.x;
                                boolean z2 = !z;
                                cq6Var.E = z2;
                                a8Var2.setChecked(z2);
                                bq6 bq6Var2 = cq6Var.S;
                                boolean z3 = cq6Var.E;
                                boolean z4 = cq6Var.F;
                                cna cnaVar = bq6Var2.f0;
                                if (cnaVar != null && (pbbVar2 = cnaVar.s) != null) {
                                    pbbVar2.n = z3;
                                    pbbVar2.o = z4;
                                    pbbVar2.d(true);
                                }
                                ola olaVar = bq6Var2.h0;
                                if (olaVar != null && (pbbVar = olaVar.s) != null) {
                                    pbbVar.n = z3;
                                    pbbVar.o = z4;
                                    pbbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = cq6Var.F;
                            if (z5 && !cq6Var.E) {
                                vx0Var.a();
                                a8 a8Var3 = cq6Var.y;
                                int i4 = -cq6Var.G;
                                cq6Var.G = i4;
                                ol.B3(i4, a8Var3, null);
                                break;
                            } else {
                                a8 a8Var4 = cq6Var.y;
                                boolean z6 = !z5;
                                cq6Var.F = z6;
                                a8Var4.setChecked(z6);
                                bq6 bq6Var3 = cq6Var.S;
                                boolean z7 = cq6Var.E;
                                boolean z8 = cq6Var.F;
                                cna cnaVar2 = bq6Var3.f0;
                                if (cnaVar2 != null && (pbbVar4 = cnaVar2.s) != null) {
                                    pbbVar4.n = z7;
                                    pbbVar4.o = z8;
                                    pbbVar4.d(true);
                                }
                                ola olaVar2 = bq6Var3.h0;
                                if (olaVar2 != null && (pbbVar3 = olaVar2.s) != null) {
                                    pbbVar3.n = z7;
                                    pbbVar3.o = z8;
                                    pbbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            cq6 cq6Var2 = this.b;
                            ce7 ce7Var = cq6Var2.R;
                            if (ce7Var != null) {
                                ce7Var.run();
                                cq6Var2.R = null;
                            }
                            t31.e();
                            boolean z9 = cq6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (cq6Var2.w != null) {
                                i22 = 0;
                                for (int i5 = 0; i5 < cq6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((s87) cq6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i22++;
                                    }
                                }
                            } else {
                                i22 = 0;
                            }
                            cq6Var2.S.E(false);
                            if (z9) {
                                cq6Var2.S.f1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                cq6Var2.getMessagesController().O1().q0(cq6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                byte b42 = 28;
                                cq6Var2.R = new ce7(cq6Var2, arrayList, z9, b42);
                                y95 y95Var = new y95(cq6Var2, zArr2, arrayList, zArr, (byte) 22);
                                (z9 ? b41.b0(cq6Var2).L(R.raw.contact_check, of6.G(i22, "StorySavedTitle", new Object[0]), of6.M0(2131744124, null), of6.M0(2131743528, null), y95Var).j() : b41.b0(cq6Var2).J(R.raw.chats_archived, of6.G(i22, "StoryArchived", new Object[0]), of6.M0(2131743528, null), 5000, false, y95Var).j()).w = new w96(cq6Var2, zArr2, b42);
                                break;
                            }
                            break;
                    }
                }
            });
            this.N.addView(this.O, sye.c(56.0f, -1));
            this.N.setVisibility(4);
            z56Var.addView(this.N, sye.e(-1, 72, 80));
            this.P = new cn0(0, new zp6(this, b), j63.h, 320L, false);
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
        gn6 gn6Var2 = this.K;
        z56Var.addView(view4, gn6Var2 != null ? z56Var.indexOfChild(gn6Var2) : z56Var.getChildCount(), sye.e(-1, 0, 80));
        ch0Var.k(z56Var, this.simpleActionBar, getResourceProvider());
        ch0Var.o = new bh0(this, z56Var, (byte) 6);
        this.S.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        g0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(of6.H(' ', "FoundStories", i));
        }
        b0();
        f0();
        if (this.a == 1) {
            r13 = this.T != 9 ? (byte) 0 : (byte) 1;
            gn6 gn6Var3 = this.K;
            if (gn6Var3 != null && this.M != r13) {
                this.M = r13;
                gn6Var3.r(d35VarArr[r13], false);
            }
        }
        return z56Var;
    }

    public final boolean d0() {
        int i = this.a;
        return i == 1 || i == 2;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.E0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            bq6 bq6Var = this.S;
            if (bq6Var != null) {
                bq6Var.setUserInfo(userFull);
            }
        }
    }

    public final void e0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    public final void f0() {
        int i;
        bq6 bq6Var = this.S;
        if (bq6Var == null || this.simpleActionBar == null) {
            return;
        }
        int closestTab = bq6Var.getClosestTab();
        if (this.a != 3 || closestTab == 8) {
            int[] iArr = this.b.c;
            boolean z = of6.a0;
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
                        e0(of6.H(' ', "FoundStories", W));
                    }
                } else if (closestTab == 8) {
                    e0(W > 0 ? of6.G(W, "ProfileMyStoriesCount", new Object[0]) : null);
                } else {
                    e0(W > 0 ? of6.G(W, "ProfileStoriesArchiveCount", new Object[0]) : null);
                }
                g0(true);
                hra hraVar = this.s;
                if (hraVar != null) {
                    hraVar.Y(W > 0, true);
                }
                a61 a61Var = this.O;
                if (a61Var != null) {
                    boolean z2 = !z && this.V == closestTab;
                    if (closestTab == 8) {
                        SparseArray sparseArray = this.w;
                        a61Var.i(of6.G(sparseArray == null ? 0 : sparseArray.size(), "ArchiveStories", new Object[0]), z2, true);
                    } else {
                        a61Var.i(of6.M0(2131745624, null), z2, true);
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
                e0(of6.G(getMessagesController().F1().c(), "SavedDialogsTabCount", new Object[0]));
                return;
            }
            if (closestTab >= 0) {
                if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                    if (closestTab == 0) {
                        if (this.S.getPhotosVideosTypeFilter() == 1) {
                            e0(of6.G(iArr[6], "Photos", new Object[0]));
                            return;
                        } else if (this.S.getPhotosVideosTypeFilter() == 2) {
                            e0(of6.G(iArr[7], "Videos", new Object[0]));
                            return;
                        } else {
                            e0(of6.G(iArr[0], "Media", new Object[0]));
                            return;
                        }
                    }
                    if (closestTab == 1) {
                        e0(of6.G(iArr[1], "Files", new Object[0]));
                        return;
                    }
                    if (closestTab == 2) {
                        e0(of6.G(iArr[2], "Voice", new Object[0]));
                        return;
                    }
                    if (closestTab == 3) {
                        e0(of6.G(iArr[3], "Links", new Object[0]));
                        return;
                    }
                    if (closestTab == 4) {
                        e0(of6.G(iArr[4], "MusicFiles", new Object[0]));
                        return;
                    }
                    if (closestTab == 5) {
                        e0(of6.G(iArr[5], "GIFs", new Object[0]));
                        return;
                    }
                    if (closestTab == 15 && (i = iArr[8]) >= 0) {
                        e0(of6.G(i, "ProfilePollsCount", new Object[0]));
                    } else if (closestTab == 10) {
                        ag7 L0 = yg7.s1(this.currentAccount).L0(this.e);
                        e0(of6.G(L0 == null ? 0 : L0.b.size() + L0.c, "Channels", new Object[0]));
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
                str = of6.M0(2131746348, null);
            } else if (i == 1) {
                bq6 bq6Var = this.S;
                if (bq6Var != null && bq6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                str = of6.M0(z2 ? 2131746348 : 2131746369, null);
            } else {
                long j = (this.f == 0 || this.e != getUserConfig().e()) ? this.e : this.f;
                if (j == 2666000) {
                    str = of6.M0(2131754237, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = of6.M0(2131748046, null);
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
                        str = X12.self ? of6.M0(2131745616, null) : ix2.m(0, X12.first_name, X12.last_name);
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
                    str = of6.M0(2131745130, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.U, str2)) {
            return;
        }
        this.U = str2;
        ara araVar = this.simpleActionBar;
        if (!z) {
            araVar.setTitle(str2);
            return;
        }
        araVar.getClass();
        j63 j63Var = j63.h;
        if (araVar.O()) {
            araVar.c.e(str2, z3, 320L, j63Var);
        } else {
            araVar.setTitle(str2);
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
        bq6 bq6Var = this.S;
        return bq6Var.getSelectedTab() == bq6Var.L0.getFirstTabId();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            bq6 bq6Var = this.S;
            if (!bq6Var.F1) {
                return super.onBackPressed(z);
            }
            if (z) {
                bq6Var.E(false);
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
        getNotificationCenter().b(this, ds7.E0);
        getNotificationCenter().b(this, ds7.i5);
        getNotificationCenter().b(this, ds7.a3);
        if (uh3.D(this.e) && this.f == 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e));
            if (lhc.D(X1)) {
                getMessagesController().n3(this.classGuid, X1, false);
                this.d = getMessagesController().Y1(this.e);
            }
        }
        loa loaVar = this.b;
        if (loaVar == null) {
            loaVar = new loa(this);
            this.b = loaVar;
        }
        loaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ds7.E0);
        getNotificationCenter().n(this, ds7.i5);
        getNotificationCenter().n(this, ds7.a3);
        ce7 ce7Var = this.R;
        if (ce7Var != null) {
            this.R = null;
            ol.d3(ce7Var);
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
