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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bu6 extends e implements dua, ap4, tw7 {
    public boolean E;
    public boolean F;
    public int G;
    public c8 H;
    public c8 I;
    public c8 J;
    public tq6 K;
    public final b65[] L;
    public int M;
    public FrameLayout N;
    public l61 O;
    public mn0 P;
    public View Q;
    public vh7 R;
    public au6 S;
    public int T;
    public String U;
    public int V;
    public int a;
    public cua b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public kxa s;
    public SparseArray w;
    public c8 x;
    public c8 y;

    public bu6(Bundle bundle, cua cuaVar) {
        super(bundle);
        this.E = true;
        this.F = true;
        this.G = -12;
        this.L = new b65[2];
        this.M = -1;
        this.b = cuaVar;
    }

    @Override // ap4
    public final List E() {
        Activity parentActivity = getParentActivity();
        xr3 xr3Var = goa.m;
        return Arrays.asList(new zo4((parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false) ? "Disable" : "Enable").concat(" shape detector learning debug"), new xt6(this, (byte) 1)));
    }

    @Override // dua
    public final void Q() {
        cua cuaVar;
        au6 au6Var = this.S;
        if (au6Var != null && (cuaVar = this.b) != null) {
            au6Var.setNewMediaCounts(cuaVar.c);
        }
        f0();
    }

    public final void b0() {
        if (this.S == null) {
            return;
        }
        int i = 0;
        int M = this.K != null ? bm.M(72.0f) : 0;
        au6 au6Var = this.S;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = kua.f2;
        au6Var.o1(oh0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - bm.M(6.666f), oh0.g(this.mSystemInsets.b), oh0.g(this.mSystemInsets.d + M), this.mSystemInsets.d + M);
        if (this.Q != null) {
            int topPanelShift = this.S.getTopPanelShift() + bm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            if (i2 < bm.M(40.0f) && M <= 0) {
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
        float M = bm.M(72.0f) + this.mSystemInsets.d;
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
        if (this.S.A0()) {
            return super.canBeginSlide();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        oh0 oh0Var;
        int i;
        setHasOwnBackground(true);
        final byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new pe0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 8));
        bm6 bm6Var = new bm6((byte) 3, context, this);
        this.fragmentView = bm6Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().H1().b && getMessagesController().H1().e()) {
            this.T = 11;
        }
        oh0 baseSimpleGlass = getBaseSimpleGlass();
        au6 au6Var = new au6(this, context, this.e, this.b, this.c, this.d, this.T, this, new zt6(this), getResourceProvider(), baseSimpleGlass.c);
        this.S = au6Var;
        au6Var.setOnTopPanelShiftChanged(new xt6(this, b));
        this.S.w0.setOpen(true);
        this.S.setPinnedToTop(true);
        bm6Var.addView(this.S, n6f.c(-1.0f, -1));
        final byte b2 = 2;
        if (d0()) {
            kxa a = this.simpleActionBar.D().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(wi6.M0(2131754834, null));
            this.s.Y(false, false);
            c8 e = this.s.e(8, R.drawable.msg_zoomin, wi6.M0(2131748319, null));
            this.I = e;
            e.setOnClickListener(new View.OnClickListener(this) { // from class: yt6
                public final /* synthetic */ bu6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    rhb rhbVar;
                    rhb rhbVar2;
                    rhb rhbVar3;
                    rhb rhbVar4;
                    int i2;
                    byte b3 = b;
                    cy0 cy0Var = cy0.E;
                    bu6 bu6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean U1 = bu6Var.S.U1(null, null);
                            if (U1 != null) {
                                bu6Var.h0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = bu6Var.S.V1(null, null);
                            if (V1 != null) {
                                bu6Var.h0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = bu6Var.E;
                            if (z && !bu6Var.F) {
                                cy0Var.a();
                                c8 c8Var = bu6Var.x;
                                int i3 = -bu6Var.G;
                                bu6Var.G = i3;
                                bm.E3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = bu6Var.x;
                                boolean z2 = !z;
                                bu6Var.E = z2;
                                c8Var2.setChecked(z2);
                                au6 au6Var2 = bu6Var.S;
                                boolean z3 = bu6Var.E;
                                boolean z4 = bu6Var.F;
                                tsa tsaVar = au6Var2.P;
                                if (tsaVar != null && (rhbVar2 = tsaVar.s) != null) {
                                    rhbVar2.n = z3;
                                    rhbVar2.o = z4;
                                    rhbVar2.d(true);
                                }
                                vsa vsaVar = au6Var2.Q;
                                if (vsaVar != null && (rhbVar = vsaVar.s) != null) {
                                    rhbVar.n = z3;
                                    rhbVar.o = z4;
                                    rhbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = bu6Var.F;
                            if (z5 && !bu6Var.E) {
                                cy0Var.a();
                                c8 c8Var3 = bu6Var.y;
                                int i4 = -bu6Var.G;
                                bu6Var.G = i4;
                                bm.E3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = bu6Var.y;
                                boolean z6 = !z5;
                                bu6Var.F = z6;
                                c8Var4.setChecked(z6);
                                au6 au6Var3 = bu6Var.S;
                                boolean z7 = bu6Var.E;
                                boolean z8 = bu6Var.F;
                                tsa tsaVar2 = au6Var3.P;
                                if (tsaVar2 != null && (rhbVar4 = tsaVar2.s) != null) {
                                    rhbVar4.n = z7;
                                    rhbVar4.o = z8;
                                    rhbVar4.d(true);
                                }
                                vsa vsaVar2 = au6Var3.Q;
                                if (vsaVar2 != null && (rhbVar3 = vsaVar2.s) != null) {
                                    rhbVar3.n = z7;
                                    rhbVar3.o = z8;
                                    rhbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            bu6 bu6Var2 = this.b;
                            vh7 vh7Var = bu6Var2.R;
                            if (vh7Var != null) {
                                vh7Var.run();
                                bu6Var2.R = null;
                            }
                            b41.e();
                            boolean z9 = bu6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (bu6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < bu6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((fc7) bu6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            bu6Var2.S.E(false);
                            if (z9) {
                                bu6Var2.S.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                bu6Var2.getMessagesController().Q1().q0(bu6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                bu6Var2.R = new vh7((Object) bu6Var2, (Object) arrayList, z9, (byte) 28);
                                hd5 hd5Var = new hd5((Object) bu6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? j41.b0(bu6Var2).L(R.raw.contact_check, wi6.G(i2, "StorySavedTitle", new Object[0]), wi6.M0(2131743962, null), wi6.M0(2131743364, null), hd5Var).j() : j41.b0(bu6Var2).J(R.raw.chats_archived, wi6.G(i2, "StoryArchived", new Object[0]), wi6.M0(2131743364, null), 5000, false, hd5Var).j()).w = new xo6((Object) bu6Var2, (Object) zArr2, (byte) 5);
                                break;
                            }
                            break;
                    }
                }
            });
            c8 e2 = this.s.e(9, R.drawable.msg_zoomout, wi6.M0(2131748318, null));
            this.J = e2;
            e2.setOnClickListener(new View.OnClickListener(this) { // from class: yt6
                public final /* synthetic */ bu6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    rhb rhbVar;
                    rhb rhbVar2;
                    rhb rhbVar3;
                    rhb rhbVar4;
                    int i2;
                    byte b3 = r2;
                    cy0 cy0Var = cy0.E;
                    bu6 bu6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean U1 = bu6Var.S.U1(null, null);
                            if (U1 != null) {
                                bu6Var.h0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = bu6Var.S.V1(null, null);
                            if (V1 != null) {
                                bu6Var.h0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = bu6Var.E;
                            if (z && !bu6Var.F) {
                                cy0Var.a();
                                c8 c8Var = bu6Var.x;
                                int i3 = -bu6Var.G;
                                bu6Var.G = i3;
                                bm.E3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = bu6Var.x;
                                boolean z2 = !z;
                                bu6Var.E = z2;
                                c8Var2.setChecked(z2);
                                au6 au6Var2 = bu6Var.S;
                                boolean z3 = bu6Var.E;
                                boolean z4 = bu6Var.F;
                                tsa tsaVar = au6Var2.P;
                                if (tsaVar != null && (rhbVar2 = tsaVar.s) != null) {
                                    rhbVar2.n = z3;
                                    rhbVar2.o = z4;
                                    rhbVar2.d(true);
                                }
                                vsa vsaVar = au6Var2.Q;
                                if (vsaVar != null && (rhbVar = vsaVar.s) != null) {
                                    rhbVar.n = z3;
                                    rhbVar.o = z4;
                                    rhbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = bu6Var.F;
                            if (z5 && !bu6Var.E) {
                                cy0Var.a();
                                c8 c8Var3 = bu6Var.y;
                                int i4 = -bu6Var.G;
                                bu6Var.G = i4;
                                bm.E3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = bu6Var.y;
                                boolean z6 = !z5;
                                bu6Var.F = z6;
                                c8Var4.setChecked(z6);
                                au6 au6Var3 = bu6Var.S;
                                boolean z7 = bu6Var.E;
                                boolean z8 = bu6Var.F;
                                tsa tsaVar2 = au6Var3.P;
                                if (tsaVar2 != null && (rhbVar4 = tsaVar2.s) != null) {
                                    rhbVar4.n = z7;
                                    rhbVar4.o = z8;
                                    rhbVar4.d(true);
                                }
                                vsa vsaVar2 = au6Var3.Q;
                                if (vsaVar2 != null && (rhbVar3 = vsaVar2.s) != null) {
                                    rhbVar3.n = z7;
                                    rhbVar3.o = z8;
                                    rhbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            bu6 bu6Var2 = this.b;
                            vh7 vh7Var = bu6Var2.R;
                            if (vh7Var != null) {
                                vh7Var.run();
                                bu6Var2.R = null;
                            }
                            b41.e();
                            boolean z9 = bu6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (bu6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < bu6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((fc7) bu6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            bu6Var2.S.E(false);
                            if (z9) {
                                bu6Var2.S.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                bu6Var2.getMessagesController().Q1().q0(bu6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                bu6Var2.R = new vh7((Object) bu6Var2, (Object) arrayList, z9, (byte) 28);
                                hd5 hd5Var = new hd5((Object) bu6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? j41.b0(bu6Var2).L(R.raw.contact_check, wi6.G(i2, "StorySavedTitle", new Object[0]), wi6.M0(2131743962, null), wi6.M0(2131743364, null), hd5Var).j() : j41.b0(bu6Var2).J(R.raw.chats_archived, wi6.G(i2, "StoryArchived", new Object[0]), wi6.M0(2131743364, null), 5000, false, hd5Var).j()).w = new xo6((Object) bu6Var2, (Object) zArr2, (byte) 5);
                                break;
                            }
                            break;
                    }
                }
            });
            c8 e3 = this.s.e(10, R.drawable.msg_calendar2, wi6.M0(2131752617, null));
            this.H = e3;
            e3.setEnabled(false);
            this.H.setAlpha(0.5f);
            this.s.a(-1);
            kxa kxaVar = this.s;
            c8 d = kxaVar.d(6, 0, null, wi6.M0(2131748322, null), true, true, kxaVar.n0);
            this.x = d;
            d.setChecked(this.E);
            this.x.setOnClickListener(new View.OnClickListener(this) { // from class: yt6
                public final /* synthetic */ bu6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    rhb rhbVar;
                    rhb rhbVar2;
                    rhb rhbVar3;
                    rhb rhbVar4;
                    int i2;
                    byte b3 = b2;
                    cy0 cy0Var = cy0.E;
                    bu6 bu6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean U1 = bu6Var.S.U1(null, null);
                            if (U1 != null) {
                                bu6Var.h0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = bu6Var.S.V1(null, null);
                            if (V1 != null) {
                                bu6Var.h0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = bu6Var.E;
                            if (z && !bu6Var.F) {
                                cy0Var.a();
                                c8 c8Var = bu6Var.x;
                                int i3 = -bu6Var.G;
                                bu6Var.G = i3;
                                bm.E3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = bu6Var.x;
                                boolean z2 = !z;
                                bu6Var.E = z2;
                                c8Var2.setChecked(z2);
                                au6 au6Var2 = bu6Var.S;
                                boolean z3 = bu6Var.E;
                                boolean z4 = bu6Var.F;
                                tsa tsaVar = au6Var2.P;
                                if (tsaVar != null && (rhbVar2 = tsaVar.s) != null) {
                                    rhbVar2.n = z3;
                                    rhbVar2.o = z4;
                                    rhbVar2.d(true);
                                }
                                vsa vsaVar = au6Var2.Q;
                                if (vsaVar != null && (rhbVar = vsaVar.s) != null) {
                                    rhbVar.n = z3;
                                    rhbVar.o = z4;
                                    rhbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = bu6Var.F;
                            if (z5 && !bu6Var.E) {
                                cy0Var.a();
                                c8 c8Var3 = bu6Var.y;
                                int i4 = -bu6Var.G;
                                bu6Var.G = i4;
                                bm.E3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = bu6Var.y;
                                boolean z6 = !z5;
                                bu6Var.F = z6;
                                c8Var4.setChecked(z6);
                                au6 au6Var3 = bu6Var.S;
                                boolean z7 = bu6Var.E;
                                boolean z8 = bu6Var.F;
                                tsa tsaVar2 = au6Var3.P;
                                if (tsaVar2 != null && (rhbVar4 = tsaVar2.s) != null) {
                                    rhbVar4.n = z7;
                                    rhbVar4.o = z8;
                                    rhbVar4.d(true);
                                }
                                vsa vsaVar2 = au6Var3.Q;
                                if (vsaVar2 != null && (rhbVar3 = vsaVar2.s) != null) {
                                    rhbVar3.n = z7;
                                    rhbVar3.o = z8;
                                    rhbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            bu6 bu6Var2 = this.b;
                            vh7 vh7Var = bu6Var2.R;
                            if (vh7Var != null) {
                                vh7Var.run();
                                bu6Var2.R = null;
                            }
                            b41.e();
                            boolean z9 = bu6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (bu6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < bu6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((fc7) bu6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            bu6Var2.S.E(false);
                            if (z9) {
                                bu6Var2.S.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                bu6Var2.getMessagesController().Q1().q0(bu6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                bu6Var2.R = new vh7((Object) bu6Var2, (Object) arrayList, z9, (byte) 28);
                                hd5 hd5Var = new hd5((Object) bu6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? j41.b0(bu6Var2).L(R.raw.contact_check, wi6.G(i2, "StorySavedTitle", new Object[0]), wi6.M0(2131743962, null), wi6.M0(2131743364, null), hd5Var).j() : j41.b0(bu6Var2).J(R.raw.chats_archived, wi6.G(i2, "StoryArchived", new Object[0]), wi6.M0(2131743364, null), 5000, false, hd5Var).j()).w = new xo6((Object) bu6Var2, (Object) zArr2, (byte) 5);
                                break;
                            }
                            break;
                    }
                }
            });
            kxa kxaVar2 = this.s;
            c8 d2 = kxaVar2.d(7, 0, null, wi6.M0(2131748321, null), true, true, kxaVar2.n0);
            this.y = d2;
            d2.setChecked(this.F);
            final byte b3 = 3;
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: yt6
                public final /* synthetic */ bu6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    rhb rhbVar;
                    rhb rhbVar2;
                    rhb rhbVar3;
                    rhb rhbVar4;
                    int i2;
                    byte b32 = b3;
                    cy0 cy0Var = cy0.E;
                    bu6 bu6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean U1 = bu6Var.S.U1(null, null);
                            if (U1 != null) {
                                bu6Var.h0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = bu6Var.S.V1(null, null);
                            if (V1 != null) {
                                bu6Var.h0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = bu6Var.E;
                            if (z && !bu6Var.F) {
                                cy0Var.a();
                                c8 c8Var = bu6Var.x;
                                int i3 = -bu6Var.G;
                                bu6Var.G = i3;
                                bm.E3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = bu6Var.x;
                                boolean z2 = !z;
                                bu6Var.E = z2;
                                c8Var2.setChecked(z2);
                                au6 au6Var2 = bu6Var.S;
                                boolean z3 = bu6Var.E;
                                boolean z4 = bu6Var.F;
                                tsa tsaVar = au6Var2.P;
                                if (tsaVar != null && (rhbVar2 = tsaVar.s) != null) {
                                    rhbVar2.n = z3;
                                    rhbVar2.o = z4;
                                    rhbVar2.d(true);
                                }
                                vsa vsaVar = au6Var2.Q;
                                if (vsaVar != null && (rhbVar = vsaVar.s) != null) {
                                    rhbVar.n = z3;
                                    rhbVar.o = z4;
                                    rhbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = bu6Var.F;
                            if (z5 && !bu6Var.E) {
                                cy0Var.a();
                                c8 c8Var3 = bu6Var.y;
                                int i4 = -bu6Var.G;
                                bu6Var.G = i4;
                                bm.E3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = bu6Var.y;
                                boolean z6 = !z5;
                                bu6Var.F = z6;
                                c8Var4.setChecked(z6);
                                au6 au6Var3 = bu6Var.S;
                                boolean z7 = bu6Var.E;
                                boolean z8 = bu6Var.F;
                                tsa tsaVar2 = au6Var3.P;
                                if (tsaVar2 != null && (rhbVar4 = tsaVar2.s) != null) {
                                    rhbVar4.n = z7;
                                    rhbVar4.o = z8;
                                    rhbVar4.d(true);
                                }
                                vsa vsaVar2 = au6Var3.Q;
                                if (vsaVar2 != null && (rhbVar3 = vsaVar2.s) != null) {
                                    rhbVar3.n = z7;
                                    rhbVar3.o = z8;
                                    rhbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            bu6 bu6Var2 = this.b;
                            vh7 vh7Var = bu6Var2.R;
                            if (vh7Var != null) {
                                vh7Var.run();
                                bu6Var2.R = null;
                            }
                            b41.e();
                            boolean z9 = bu6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (bu6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < bu6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((fc7) bu6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            bu6Var2.S.E(false);
                            if (z9) {
                                bu6Var2.S.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                bu6Var2.getMessagesController().Q1().q0(bu6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                bu6Var2.R = new vh7((Object) bu6Var2, (Object) arrayList, z9, (byte) 28);
                                hd5 hd5Var = new hd5((Object) bu6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? j41.b0(bu6Var2).L(R.raw.contact_check, wi6.G(i2, "StorySavedTitle", new Object[0]), wi6.M0(2131743962, null), wi6.M0(2131743364, null), hd5Var).j() : j41.b0(bu6Var2).J(R.raw.chats_archived, wi6.G(i2, "StoryArchived", new Object[0]), wi6.M0(2131743364, null), 5000, false, hd5Var).j()).w = new xo6((Object) bu6Var2, (Object) zArr2, (byte) 5);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        int i2 = this.a;
        b65[] b65VarArr = this.L;
        if (i2 == 1) {
            tq6 tq6Var = new tq6(context, getResourceProvider());
            this.K = tq6Var;
            tq6Var.setClipChildren(false);
            this.K.setPadding(bm.M(12.0f), bm.M(12.0f), bm.M(12.0f), bm.M(12.0f));
            b65VarArr[0] = b65.c(context, getResourceProvider(), a65.S, 2131746243);
            b65VarArr[1] = b65.c(context, getResourceProvider(), a65.T, 2131746219);
            for (int i3 = 0; i3 < b65VarArr.length; i3++) {
                b65VarArr[i3].setOnClickListener(new w0(this, i3, (byte) 12));
                this.K.addView(b65VarArr[i3]);
                this.K.j(b65VarArr[i3], true, false);
            }
            oh0Var = baseSimpleGlass;
            qm0 c = oh0Var.c.c(this.K, v7e.g(getResourceProvider()), false);
            vu8.s(c, bm.M(28.0f), 7.666f);
            this.K.setBackground(c);
            bm6Var.addView(this.K, n6f.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.N = frameLayout;
            frameLayout.setPadding(bm.M(16.0f), bm.M(8.0f), bm.M(16.0f), bm.M(8.0f));
            l61 l61Var = new l61(getResourceProvider(), context, true);
            this.O = l61Var;
            l61Var.i(wi6.M0(2131745499, null), false, true);
            this.O.setShowZero(true);
            this.O.c(0, false);
            this.O.setEnabled(false);
            final byte b4 = 4;
            this.O.setOnClickListener(new View.OnClickListener(this) { // from class: yt6
                public final /* synthetic */ bu6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    rhb rhbVar;
                    rhb rhbVar2;
                    rhb rhbVar3;
                    rhb rhbVar4;
                    int i22;
                    byte b32 = b4;
                    cy0 cy0Var = cy0.E;
                    bu6 bu6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean U1 = bu6Var.S.U1(null, null);
                            if (U1 != null) {
                                bu6Var.h0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = bu6Var.S.V1(null, null);
                            if (V1 != null) {
                                bu6Var.h0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = bu6Var.E;
                            if (z && !bu6Var.F) {
                                cy0Var.a();
                                c8 c8Var = bu6Var.x;
                                int i32 = -bu6Var.G;
                                bu6Var.G = i32;
                                bm.E3(i32, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = bu6Var.x;
                                boolean z2 = !z;
                                bu6Var.E = z2;
                                c8Var2.setChecked(z2);
                                au6 au6Var2 = bu6Var.S;
                                boolean z3 = bu6Var.E;
                                boolean z4 = bu6Var.F;
                                tsa tsaVar = au6Var2.P;
                                if (tsaVar != null && (rhbVar2 = tsaVar.s) != null) {
                                    rhbVar2.n = z3;
                                    rhbVar2.o = z4;
                                    rhbVar2.d(true);
                                }
                                vsa vsaVar = au6Var2.Q;
                                if (vsaVar != null && (rhbVar = vsaVar.s) != null) {
                                    rhbVar.n = z3;
                                    rhbVar.o = z4;
                                    rhbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = bu6Var.F;
                            if (z5 && !bu6Var.E) {
                                cy0Var.a();
                                c8 c8Var3 = bu6Var.y;
                                int i4 = -bu6Var.G;
                                bu6Var.G = i4;
                                bm.E3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = bu6Var.y;
                                boolean z6 = !z5;
                                bu6Var.F = z6;
                                c8Var4.setChecked(z6);
                                au6 au6Var3 = bu6Var.S;
                                boolean z7 = bu6Var.E;
                                boolean z8 = bu6Var.F;
                                tsa tsaVar2 = au6Var3.P;
                                if (tsaVar2 != null && (rhbVar4 = tsaVar2.s) != null) {
                                    rhbVar4.n = z7;
                                    rhbVar4.o = z8;
                                    rhbVar4.d(true);
                                }
                                vsa vsaVar2 = au6Var3.Q;
                                if (vsaVar2 != null && (rhbVar3 = vsaVar2.s) != null) {
                                    rhbVar3.n = z7;
                                    rhbVar3.o = z8;
                                    rhbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            bu6 bu6Var2 = this.b;
                            vh7 vh7Var = bu6Var2.R;
                            if (vh7Var != null) {
                                vh7Var.run();
                                bu6Var2.R = null;
                            }
                            b41.e();
                            boolean z9 = bu6Var2.S.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (bu6Var2.w != null) {
                                i22 = 0;
                                for (int i5 = 0; i5 < bu6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((fc7) bu6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i22++;
                                    }
                                }
                            } else {
                                i22 = 0;
                            }
                            bu6Var2.S.E(false);
                            if (z9) {
                                bu6Var2.S.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                bu6Var2.getMessagesController().Q1().q0(bu6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                bu6Var2.R = new vh7((Object) bu6Var2, (Object) arrayList, z9, (byte) 28);
                                hd5 hd5Var = new hd5((Object) bu6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? j41.b0(bu6Var2).L(R.raw.contact_check, wi6.G(i22, "StorySavedTitle", new Object[0]), wi6.M0(2131743962, null), wi6.M0(2131743364, null), hd5Var).j() : j41.b0(bu6Var2).J(R.raw.chats_archived, wi6.G(i22, "StoryArchived", new Object[0]), wi6.M0(2131743364, null), 5000, false, hd5Var).j()).w = new xo6((Object) bu6Var2, (Object) zArr2, (byte) 5);
                                break;
                            }
                            break;
                    }
                }
            });
            this.N.addView(this.O, n6f.c(56.0f, -1));
            this.N.setVisibility(4);
            bm6Var.addView(this.N, n6f.e(-1, 72, 80));
            this.P = new mn0(0, new rq6(this, (byte) 2), a73.h, 320L, false);
            setBulletinDelegate(new dz(this, (byte) 14));
        } else {
            oh0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.Q = view;
        this.S.f(view);
        View view2 = this.Q;
        view2.setBackground(oh0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(oh0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        tq6 tq6Var2 = this.K;
        bm6Var.addView(view4, tq6Var2 != null ? bm6Var.indexOfChild(tq6Var2) : bm6Var.getChildCount(), n6f.e(-1, 0, 80));
        oh0Var.k(bm6Var, this.simpleActionBar, getResourceProvider());
        oh0Var.p = new nh0(this, bm6Var, (byte) 6);
        this.S.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        g0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(wi6.H(' ', "FoundStories", i));
        }
        b0();
        f0();
        if (this.a == 1) {
            r13 = this.T != 9 ? (byte) 0 : (byte) 1;
            tq6 tq6Var3 = this.K;
            if (tq6Var3 != null && this.M != r13) {
                this.M = r13;
                tq6Var3.r(b65VarArr[r13], false);
            }
        }
        return bm6Var;
    }

    public final boolean d0() {
        int i = this.a;
        return i == 1 || i == 2;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.G0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            au6 au6Var = this.S;
            if (au6Var != null) {
                au6Var.setUserInfo(userFull);
            }
        }
    }

    public final void e0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    public final void f0() {
        int i;
        au6 au6Var = this.S;
        if (au6Var == null || this.simpleActionBar == null) {
            return;
        }
        int closestTab = au6Var.getClosestTab();
        if (this.a != 3 || closestTab == 8) {
            int[] iArr = this.b.c;
            boolean z = wi6.a0;
            if (closestTab == 8 || closestTab == 9) {
                c8 c8Var = this.J;
                if (c8Var != null) {
                    c8Var.setEnabled(this.S.t());
                    c8 c8Var2 = this.J;
                    c8Var2.setAlpha(c8Var2.isEnabled() ? 1.0f : 0.5f);
                }
                c8 c8Var3 = this.I;
                if (c8Var3 != null) {
                    c8Var3.setEnabled(this.S.s());
                    c8 c8Var4 = this.I;
                    c8Var4.setAlpha(c8Var4.isEnabled() ? 1.0f : 0.5f);
                }
                int X = this.S.X(closestTab);
                if (this.a == 3) {
                    if (X > 0) {
                        e0(wi6.H(' ', "FoundStories", X));
                    }
                } else if (closestTab == 8) {
                    e0(X > 0 ? wi6.G(X, "ProfileMyStoriesCount", new Object[0]) : null);
                } else {
                    e0(X > 0 ? wi6.G(X, "ProfileStoriesArchiveCount", new Object[0]) : null);
                }
                g0(true);
                kxa kxaVar = this.s;
                if (kxaVar != null) {
                    kxaVar.Y(X > 0, true);
                }
                l61 l61Var = this.O;
                if (l61Var != null) {
                    boolean z2 = !z && this.V == closestTab;
                    if (closestTab == 8) {
                        SparseArray sparseArray = this.w;
                        l61Var.i(wi6.G(sparseArray == null ? 0 : sparseArray.size(), "ArchiveStories", new Object[0]), z2, true);
                    } else {
                        l61Var.i(wi6.M0(2131745499, null), z2, true);
                    }
                    this.V = closestTab;
                }
                c8 c8Var5 = this.H;
                if (c8Var5 != null) {
                    boolean z3 = X > 0;
                    c8Var5.setEnabled(z3);
                    this.H.setAlpha(z3 ? 1.0f : 0.5f);
                    return;
                }
                return;
            }
            if (closestTab == 11) {
                e0(wi6.G(getMessagesController().H1().c(), "SavedDialogsTabCount", new Object[0]));
                return;
            }
            if (closestTab >= 0) {
                if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                    if (closestTab == 0) {
                        if (this.S.getPhotosVideosTypeFilter() == 1) {
                            e0(wi6.G(iArr[6], "Photos", new Object[0]));
                            return;
                        } else if (this.S.getPhotosVideosTypeFilter() == 2) {
                            e0(wi6.G(iArr[7], "Videos", new Object[0]));
                            return;
                        } else {
                            e0(wi6.G(iArr[0], "Media", new Object[0]));
                            return;
                        }
                    }
                    if (closestTab == 1) {
                        e0(wi6.G(iArr[1], "Files", new Object[0]));
                        return;
                    }
                    if (closestTab == 2) {
                        e0(wi6.G(iArr[2], "Voice", new Object[0]));
                        return;
                    }
                    if (closestTab == 3) {
                        e0(wi6.G(iArr[3], "Links", new Object[0]));
                        return;
                    }
                    if (closestTab == 4) {
                        e0(wi6.G(iArr[4], "MusicFiles", new Object[0]));
                        return;
                    }
                    if (closestTab == 5) {
                        e0(wi6.G(iArr[5], "GIFs", new Object[0]));
                        return;
                    }
                    if (closestTab == 15 && (i = iArr[8]) >= 0) {
                        e0(wi6.G(i, "ProfilePollsCount", new Object[0]));
                    } else if (closestTab == 10) {
                        qj7 L0 = pk7.u1(this.currentAccount).L0(this.e);
                        e0(wi6.G(L0 == null ? 0 : L0.b.size() + L0.c, "Channels", new Object[0]));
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
                str = wi6.M0(2131746226, null);
            } else if (i == 1) {
                au6 au6Var = this.S;
                if (au6Var != null && au6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                str = wi6.M0(z2 ? 2131746226 : 2131746247, null);
            } else {
                long j = (this.f == 0 || this.e != getUserConfig().e()) ? this.e : this.f;
                if (j == 2666000) {
                    str = wi6.M0(2131754237, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = wi6.M0(2131747965, null);
                } else if (qi3.B(j)) {
                    TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                    TLRPC.User Z1 = a1 != null ? getMessagesController().Z1(Long.valueOf(a1.user_id)) : null;
                    if (Z1 != null) {
                        str = yx2.m(0, Z1.first_name, Z1.last_name);
                    }
                    str = null;
                } else if (qi3.D(j)) {
                    TLRPC.User Z12 = getMessagesController().Z1(Long.valueOf(j));
                    if (Z12 != null) {
                        str = Z12.self ? wi6.M0(2131745491, null) : yx2.m(0, Z12.first_name, Z12.last_name);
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
                    str = wi6.M0(2131744999, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.U, str2)) {
            return;
        }
        this.U = str2;
        dxa dxaVar = this.simpleActionBar;
        if (!z) {
            dxaVar.setTitle(str2);
            return;
        }
        dxaVar.getClass();
        a73 a73Var = a73.h;
        if (dxaVar.M()) {
            dxaVar.c.f(str2, z3, 320L, a73Var);
        } else {
            dxaVar.setTitle(str2);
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
        if (!this.S.A0()) {
            return false;
        }
        au6 au6Var = this.S;
        return au6Var.getSelectedTab() == au6Var.w0.getFirstTabId();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            au6 au6Var = this.S;
            if (!au6Var.o1) {
                return super.onBackPressed(z);
            }
            if (z) {
                au6Var.E(false);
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
        getNotificationCenter().b(this, xw7.G0);
        getNotificationCenter().b(this, xw7.n5);
        getNotificationCenter().b(this, xw7.c3);
        if (qi3.D(this.e) && this.f == 0) {
            TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.e));
            if (moc.D(Z1)) {
                getMessagesController().q3(this.classGuid, Z1, false);
                this.d = getMessagesController().a2(this.e);
            }
        }
        cua cuaVar = this.b;
        if (cuaVar == null) {
            cuaVar = new cua(this);
            this.b = cuaVar;
        }
        cuaVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, xw7.G0);
        getNotificationCenter().n(this, xw7.n5);
        getNotificationCenter().n(this, xw7.c3);
        vh7 vh7Var = this.R;
        if (vh7Var != null) {
            this.R = null;
            bm.g3(vh7Var);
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
