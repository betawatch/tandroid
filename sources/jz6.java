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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jz6 extends e implements m0b, st4, m28 {
    public boolean H;
    public boolean I;
    public int J;
    public c8 K;
    public c8 L;
    public c8 M;
    public lw6 N;
    public final hb5[] O;
    public int P;
    public FrameLayout Q;
    public y71 R;
    public bp0 S;
    public View T;
    public an7 U;
    public iz6 V;
    public int W;
    public String X;
    public int Y;
    public int a;
    public l0b b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public v3b s;
    public SparseArray w;
    public c8 x;
    public c8 y;

    public jz6(Bundle bundle, l0b l0bVar) {
        super(bundle);
        this.H = true;
        this.I = true;
        this.J = -12;
        this.O = new hb5[2];
        this.P = -1;
        this.b = l0bVar;
    }

    @Override // st4
    public final List H() {
        Activity parentActivity = getParentActivity();
        jv3 jv3Var = oua.m;
        return Arrays.asList(new rt4((parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false) ? "Disable" : "Enable").concat(" shape detector learning debug"), new fz6(this, (byte) 1)));
    }

    @Override // m0b
    public final void W() {
        l0b l0bVar;
        iz6 iz6Var = this.V;
        if (iz6Var != null && (l0bVar = this.b) != null) {
            iz6Var.setNewMediaCounts(l0bVar.c);
        }
        n0();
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
        wi0 wi0Var;
        int i;
        setHasOwnBackground(true);
        final byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new yf0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r46(this, (byte) 8));
        ye6 ye6Var = new ye6((byte) 4, context, this);
        this.fragmentView = ye6Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().J1().b && getMessagesController().J1().e()) {
            this.W = 11;
        }
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        iz6 iz6Var = new iz6(this, context, this.e, this.b, this.c, this.d, this.W, this, new hz6(this), getResourceProvider(), baseSimpleGlass.c);
        this.V = iz6Var;
        iz6Var.setOnTopPanelShiftChanged(new fz6(this, b));
        this.V.z0.setOpen(true);
        this.V.setPinnedToTop(true);
        ye6Var.addView(this.V, hyg.c(-1.0f, -1));
        final byte b2 = 3;
        if (l0()) {
            v3b a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(oo6.M0(2131754834, null));
            this.s.Y(false, false);
            c8 e = this.s.e(8, R.drawable.msg_zoomin, oo6.M0(2131748289, null));
            this.L = e;
            e.setOnClickListener(new View.OnClickListener(this) { // from class: gz6
                public final /* synthetic */ jz6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    gob gobVar;
                    gob gobVar2;
                    gob gobVar3;
                    gob gobVar4;
                    int i2;
                    byte b3 = b;
                    oz0 oz0Var = oz0.H;
                    jz6 jz6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean U1 = jz6Var.V.U1(null, null);
                            if (U1 != null) {
                                jz6Var.p0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = jz6Var.V.V1(null, null);
                            if (V1 != null) {
                                jz6Var.p0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = jz6Var.H;
                            if (z && !jz6Var.I) {
                                oz0Var.a();
                                c8 c8Var = jz6Var.x;
                                int i3 = -jz6Var.J;
                                jz6Var.J = i3;
                                an.F3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = jz6Var.x;
                                boolean z2 = !z;
                                jz6Var.H = z2;
                                c8Var2.setChecked(z2);
                                iz6 iz6Var2 = jz6Var.V;
                                boolean z3 = jz6Var.H;
                                boolean z4 = jz6Var.I;
                                dza dzaVar = iz6Var2.S;
                                if (dzaVar != null && (gobVar2 = dzaVar.s) != null) {
                                    gobVar2.n = z3;
                                    gobVar2.o = z4;
                                    gobVar2.d(true);
                                }
                                fza fzaVar = iz6Var2.T;
                                if (fzaVar != null && (gobVar = fzaVar.s) != null) {
                                    gobVar.n = z3;
                                    gobVar.o = z4;
                                    gobVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = jz6Var.I;
                            if (z5 && !jz6Var.H) {
                                oz0Var.a();
                                c8 c8Var3 = jz6Var.y;
                                int i4 = -jz6Var.J;
                                jz6Var.J = i4;
                                an.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = jz6Var.y;
                                boolean z6 = !z5;
                                jz6Var.I = z6;
                                c8Var4.setChecked(z6);
                                iz6 iz6Var3 = jz6Var.V;
                                boolean z7 = jz6Var.H;
                                boolean z8 = jz6Var.I;
                                dza dzaVar2 = iz6Var3.S;
                                if (dzaVar2 != null && (gobVar4 = dzaVar2.s) != null) {
                                    gobVar4.n = z7;
                                    gobVar4.o = z8;
                                    gobVar4.d(true);
                                }
                                fza fzaVar2 = iz6Var3.T;
                                if (fzaVar2 != null && (gobVar3 = fzaVar2.s) != null) {
                                    gobVar3.n = z7;
                                    gobVar3.o = z8;
                                    gobVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            jz6 jz6Var2 = this.b;
                            an7 an7Var = jz6Var2.U;
                            if (an7Var != null) {
                                an7Var.run();
                                jz6Var2.U = null;
                            }
                            p51.e();
                            boolean z9 = jz6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (jz6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < jz6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((hh7) jz6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            jz6Var2.V.E(false);
                            if (z9) {
                                jz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                jz6Var2.getMessagesController().S1().q0(jz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jz6Var2.U = new an7((Object) jz6Var2, (Object) arrayList, z9, (byte) 29);
                                mi5 mi5Var = new mi5((Object) jz6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? w51.b0(jz6Var2).L(R.raw.contact_check, oo6.G(i2, "StorySavedTitle", new Object[0]), oo6.M0(2131743934, null), oo6.M0(2131743336, null), mi5Var).j() : w51.b0(jz6Var2).J(R.raw.chats_archived, oo6.G(i2, "StoryArchived", new Object[0]), oo6.M0(2131743336, null), 5000, false, mi5Var).j()).w = new bt6((Object) jz6Var2, (Object) zArr2, (byte) 12);
                                break;
                            }
                            break;
                    }
                }
            });
            c8 e2 = this.s.e(9, R.drawable.msg_zoomout, oo6.M0(2131748288, null));
            this.M = e2;
            e2.setOnClickListener(new View.OnClickListener(this) { // from class: gz6
                public final /* synthetic */ jz6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    gob gobVar;
                    gob gobVar2;
                    gob gobVar3;
                    gob gobVar4;
                    int i2;
                    byte b3 = r2;
                    oz0 oz0Var = oz0.H;
                    jz6 jz6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean U1 = jz6Var.V.U1(null, null);
                            if (U1 != null) {
                                jz6Var.p0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = jz6Var.V.V1(null, null);
                            if (V1 != null) {
                                jz6Var.p0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = jz6Var.H;
                            if (z && !jz6Var.I) {
                                oz0Var.a();
                                c8 c8Var = jz6Var.x;
                                int i3 = -jz6Var.J;
                                jz6Var.J = i3;
                                an.F3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = jz6Var.x;
                                boolean z2 = !z;
                                jz6Var.H = z2;
                                c8Var2.setChecked(z2);
                                iz6 iz6Var2 = jz6Var.V;
                                boolean z3 = jz6Var.H;
                                boolean z4 = jz6Var.I;
                                dza dzaVar = iz6Var2.S;
                                if (dzaVar != null && (gobVar2 = dzaVar.s) != null) {
                                    gobVar2.n = z3;
                                    gobVar2.o = z4;
                                    gobVar2.d(true);
                                }
                                fza fzaVar = iz6Var2.T;
                                if (fzaVar != null && (gobVar = fzaVar.s) != null) {
                                    gobVar.n = z3;
                                    gobVar.o = z4;
                                    gobVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = jz6Var.I;
                            if (z5 && !jz6Var.H) {
                                oz0Var.a();
                                c8 c8Var3 = jz6Var.y;
                                int i4 = -jz6Var.J;
                                jz6Var.J = i4;
                                an.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = jz6Var.y;
                                boolean z6 = !z5;
                                jz6Var.I = z6;
                                c8Var4.setChecked(z6);
                                iz6 iz6Var3 = jz6Var.V;
                                boolean z7 = jz6Var.H;
                                boolean z8 = jz6Var.I;
                                dza dzaVar2 = iz6Var3.S;
                                if (dzaVar2 != null && (gobVar4 = dzaVar2.s) != null) {
                                    gobVar4.n = z7;
                                    gobVar4.o = z8;
                                    gobVar4.d(true);
                                }
                                fza fzaVar2 = iz6Var3.T;
                                if (fzaVar2 != null && (gobVar3 = fzaVar2.s) != null) {
                                    gobVar3.n = z7;
                                    gobVar3.o = z8;
                                    gobVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            jz6 jz6Var2 = this.b;
                            an7 an7Var = jz6Var2.U;
                            if (an7Var != null) {
                                an7Var.run();
                                jz6Var2.U = null;
                            }
                            p51.e();
                            boolean z9 = jz6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (jz6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < jz6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((hh7) jz6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            jz6Var2.V.E(false);
                            if (z9) {
                                jz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                jz6Var2.getMessagesController().S1().q0(jz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jz6Var2.U = new an7((Object) jz6Var2, (Object) arrayList, z9, (byte) 29);
                                mi5 mi5Var = new mi5((Object) jz6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? w51.b0(jz6Var2).L(R.raw.contact_check, oo6.G(i2, "StorySavedTitle", new Object[0]), oo6.M0(2131743934, null), oo6.M0(2131743336, null), mi5Var).j() : w51.b0(jz6Var2).J(R.raw.chats_archived, oo6.G(i2, "StoryArchived", new Object[0]), oo6.M0(2131743336, null), 5000, false, mi5Var).j()).w = new bt6((Object) jz6Var2, (Object) zArr2, (byte) 12);
                                break;
                            }
                            break;
                    }
                }
            });
            c8 e3 = this.s.e(10, R.drawable.msg_calendar2, oo6.M0(2131752585, null));
            this.K = e3;
            e3.setEnabled(false);
            this.K.setAlpha(0.5f);
            this.s.a(-1);
            v3b v3bVar = this.s;
            c8 d = v3bVar.d(6, 0, null, oo6.M0(2131748292, null), true, true, v3bVar.q0);
            this.x = d;
            d.setChecked(this.H);
            final byte b3 = 2;
            this.x.setOnClickListener(new View.OnClickListener(this) { // from class: gz6
                public final /* synthetic */ jz6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    gob gobVar;
                    gob gobVar2;
                    gob gobVar3;
                    gob gobVar4;
                    int i2;
                    byte b32 = b3;
                    oz0 oz0Var = oz0.H;
                    jz6 jz6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean U1 = jz6Var.V.U1(null, null);
                            if (U1 != null) {
                                jz6Var.p0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = jz6Var.V.V1(null, null);
                            if (V1 != null) {
                                jz6Var.p0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = jz6Var.H;
                            if (z && !jz6Var.I) {
                                oz0Var.a();
                                c8 c8Var = jz6Var.x;
                                int i3 = -jz6Var.J;
                                jz6Var.J = i3;
                                an.F3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = jz6Var.x;
                                boolean z2 = !z;
                                jz6Var.H = z2;
                                c8Var2.setChecked(z2);
                                iz6 iz6Var2 = jz6Var.V;
                                boolean z3 = jz6Var.H;
                                boolean z4 = jz6Var.I;
                                dza dzaVar = iz6Var2.S;
                                if (dzaVar != null && (gobVar2 = dzaVar.s) != null) {
                                    gobVar2.n = z3;
                                    gobVar2.o = z4;
                                    gobVar2.d(true);
                                }
                                fza fzaVar = iz6Var2.T;
                                if (fzaVar != null && (gobVar = fzaVar.s) != null) {
                                    gobVar.n = z3;
                                    gobVar.o = z4;
                                    gobVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = jz6Var.I;
                            if (z5 && !jz6Var.H) {
                                oz0Var.a();
                                c8 c8Var3 = jz6Var.y;
                                int i4 = -jz6Var.J;
                                jz6Var.J = i4;
                                an.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = jz6Var.y;
                                boolean z6 = !z5;
                                jz6Var.I = z6;
                                c8Var4.setChecked(z6);
                                iz6 iz6Var3 = jz6Var.V;
                                boolean z7 = jz6Var.H;
                                boolean z8 = jz6Var.I;
                                dza dzaVar2 = iz6Var3.S;
                                if (dzaVar2 != null && (gobVar4 = dzaVar2.s) != null) {
                                    gobVar4.n = z7;
                                    gobVar4.o = z8;
                                    gobVar4.d(true);
                                }
                                fza fzaVar2 = iz6Var3.T;
                                if (fzaVar2 != null && (gobVar3 = fzaVar2.s) != null) {
                                    gobVar3.n = z7;
                                    gobVar3.o = z8;
                                    gobVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            jz6 jz6Var2 = this.b;
                            an7 an7Var = jz6Var2.U;
                            if (an7Var != null) {
                                an7Var.run();
                                jz6Var2.U = null;
                            }
                            p51.e();
                            boolean z9 = jz6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (jz6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < jz6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((hh7) jz6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            jz6Var2.V.E(false);
                            if (z9) {
                                jz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                jz6Var2.getMessagesController().S1().q0(jz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jz6Var2.U = new an7((Object) jz6Var2, (Object) arrayList, z9, (byte) 29);
                                mi5 mi5Var = new mi5((Object) jz6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? w51.b0(jz6Var2).L(R.raw.contact_check, oo6.G(i2, "StorySavedTitle", new Object[0]), oo6.M0(2131743934, null), oo6.M0(2131743336, null), mi5Var).j() : w51.b0(jz6Var2).J(R.raw.chats_archived, oo6.G(i2, "StoryArchived", new Object[0]), oo6.M0(2131743336, null), 5000, false, mi5Var).j()).w = new bt6((Object) jz6Var2, (Object) zArr2, (byte) 12);
                                break;
                            }
                            break;
                    }
                }
            });
            v3b v3bVar2 = this.s;
            c8 d2 = v3bVar2.d(7, 0, null, oo6.M0(2131748291, null), true, true, v3bVar2.q0);
            this.y = d2;
            d2.setChecked(this.I);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: gz6
                public final /* synthetic */ jz6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    gob gobVar;
                    gob gobVar2;
                    gob gobVar3;
                    gob gobVar4;
                    int i2;
                    byte b32 = b2;
                    oz0 oz0Var = oz0.H;
                    jz6 jz6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean U1 = jz6Var.V.U1(null, null);
                            if (U1 != null) {
                                jz6Var.p0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = jz6Var.V.V1(null, null);
                            if (V1 != null) {
                                jz6Var.p0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = jz6Var.H;
                            if (z && !jz6Var.I) {
                                oz0Var.a();
                                c8 c8Var = jz6Var.x;
                                int i3 = -jz6Var.J;
                                jz6Var.J = i3;
                                an.F3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = jz6Var.x;
                                boolean z2 = !z;
                                jz6Var.H = z2;
                                c8Var2.setChecked(z2);
                                iz6 iz6Var2 = jz6Var.V;
                                boolean z3 = jz6Var.H;
                                boolean z4 = jz6Var.I;
                                dza dzaVar = iz6Var2.S;
                                if (dzaVar != null && (gobVar2 = dzaVar.s) != null) {
                                    gobVar2.n = z3;
                                    gobVar2.o = z4;
                                    gobVar2.d(true);
                                }
                                fza fzaVar = iz6Var2.T;
                                if (fzaVar != null && (gobVar = fzaVar.s) != null) {
                                    gobVar.n = z3;
                                    gobVar.o = z4;
                                    gobVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = jz6Var.I;
                            if (z5 && !jz6Var.H) {
                                oz0Var.a();
                                c8 c8Var3 = jz6Var.y;
                                int i4 = -jz6Var.J;
                                jz6Var.J = i4;
                                an.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = jz6Var.y;
                                boolean z6 = !z5;
                                jz6Var.I = z6;
                                c8Var4.setChecked(z6);
                                iz6 iz6Var3 = jz6Var.V;
                                boolean z7 = jz6Var.H;
                                boolean z8 = jz6Var.I;
                                dza dzaVar2 = iz6Var3.S;
                                if (dzaVar2 != null && (gobVar4 = dzaVar2.s) != null) {
                                    gobVar4.n = z7;
                                    gobVar4.o = z8;
                                    gobVar4.d(true);
                                }
                                fza fzaVar2 = iz6Var3.T;
                                if (fzaVar2 != null && (gobVar3 = fzaVar2.s) != null) {
                                    gobVar3.n = z7;
                                    gobVar3.o = z8;
                                    gobVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            jz6 jz6Var2 = this.b;
                            an7 an7Var = jz6Var2.U;
                            if (an7Var != null) {
                                an7Var.run();
                                jz6Var2.U = null;
                            }
                            p51.e();
                            boolean z9 = jz6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (jz6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < jz6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((hh7) jz6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            jz6Var2.V.E(false);
                            if (z9) {
                                jz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                jz6Var2.getMessagesController().S1().q0(jz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jz6Var2.U = new an7((Object) jz6Var2, (Object) arrayList, z9, (byte) 29);
                                mi5 mi5Var = new mi5((Object) jz6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? w51.b0(jz6Var2).L(R.raw.contact_check, oo6.G(i2, "StorySavedTitle", new Object[0]), oo6.M0(2131743934, null), oo6.M0(2131743336, null), mi5Var).j() : w51.b0(jz6Var2).J(R.raw.chats_archived, oo6.G(i2, "StoryArchived", new Object[0]), oo6.M0(2131743336, null), 5000, false, mi5Var).j()).w = new bt6((Object) jz6Var2, (Object) zArr2, (byte) 12);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        int i2 = this.a;
        hb5[] hb5VarArr = this.O;
        if (i2 == 1) {
            lw6 lw6Var = new lw6(context, getResourceProvider());
            this.N = lw6Var;
            lw6Var.setClipChildren(false);
            this.N.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
            hb5VarArr[0] = hb5.c(context, getResourceProvider(), gb5.V, 2131746215);
            hb5VarArr[1] = hb5.c(context, getResourceProvider(), gb5.W, 2131746191);
            for (int i3 = 0; i3 < hb5VarArr.length; i3++) {
                hb5VarArr[i3].setOnClickListener(new v0(this, i3, (byte) 12));
                this.N.addView(hb5VarArr[i3]);
                this.N.j(hb5VarArr[i3], true, false);
            }
            wi0Var = baseSimpleGlass;
            eo0 c = wi0Var.c.c(this.N, d0g.g(getResourceProvider()), false);
            g09.s(c, an.M(28.0f), 7.666f);
            this.N.setBackground(c);
            ye6Var.addView(this.N, hyg.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.Q = frameLayout;
            frameLayout.setPadding(an.M(16.0f), an.M(8.0f), an.M(16.0f), an.M(8.0f));
            y71 y71Var = new y71(getResourceProvider(), context, true);
            this.R = y71Var;
            y71Var.i(oo6.M0(2131745471, null), false, true);
            this.R.setShowZero(true);
            this.R.c(0, false);
            this.R.setEnabled(false);
            final byte b4 = 4;
            this.R.setOnClickListener(new View.OnClickListener(this) { // from class: gz6
                public final /* synthetic */ jz6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    gob gobVar;
                    gob gobVar2;
                    gob gobVar3;
                    gob gobVar4;
                    int i22;
                    byte b32 = b4;
                    oz0 oz0Var = oz0.H;
                    jz6 jz6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean U1 = jz6Var.V.U1(null, null);
                            if (U1 != null) {
                                jz6Var.p0(true, U1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean V1 = jz6Var.V.V1(null, null);
                            if (V1 != null) {
                                jz6Var.p0(V1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = jz6Var.H;
                            if (z && !jz6Var.I) {
                                oz0Var.a();
                                c8 c8Var = jz6Var.x;
                                int i32 = -jz6Var.J;
                                jz6Var.J = i32;
                                an.F3(i32, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = jz6Var.x;
                                boolean z2 = !z;
                                jz6Var.H = z2;
                                c8Var2.setChecked(z2);
                                iz6 iz6Var2 = jz6Var.V;
                                boolean z3 = jz6Var.H;
                                boolean z4 = jz6Var.I;
                                dza dzaVar = iz6Var2.S;
                                if (dzaVar != null && (gobVar2 = dzaVar.s) != null) {
                                    gobVar2.n = z3;
                                    gobVar2.o = z4;
                                    gobVar2.d(true);
                                }
                                fza fzaVar = iz6Var2.T;
                                if (fzaVar != null && (gobVar = fzaVar.s) != null) {
                                    gobVar.n = z3;
                                    gobVar.o = z4;
                                    gobVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = jz6Var.I;
                            if (z5 && !jz6Var.H) {
                                oz0Var.a();
                                c8 c8Var3 = jz6Var.y;
                                int i4 = -jz6Var.J;
                                jz6Var.J = i4;
                                an.F3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = jz6Var.y;
                                boolean z6 = !z5;
                                jz6Var.I = z6;
                                c8Var4.setChecked(z6);
                                iz6 iz6Var3 = jz6Var.V;
                                boolean z7 = jz6Var.H;
                                boolean z8 = jz6Var.I;
                                dza dzaVar2 = iz6Var3.S;
                                if (dzaVar2 != null && (gobVar4 = dzaVar2.s) != null) {
                                    gobVar4.n = z7;
                                    gobVar4.o = z8;
                                    gobVar4.d(true);
                                }
                                fza fzaVar2 = iz6Var3.T;
                                if (fzaVar2 != null && (gobVar3 = fzaVar2.s) != null) {
                                    gobVar3.n = z7;
                                    gobVar3.o = z8;
                                    gobVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            jz6 jz6Var2 = this.b;
                            an7 an7Var = jz6Var2.U;
                            if (an7Var != null) {
                                an7Var.run();
                                jz6Var2.U = null;
                            }
                            p51.e();
                            boolean z9 = jz6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (jz6Var2.w != null) {
                                i22 = 0;
                                for (int i5 = 0; i5 < jz6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((hh7) jz6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i22++;
                                    }
                                }
                            } else {
                                i22 = 0;
                            }
                            jz6Var2.V.E(false);
                            if (z9) {
                                jz6Var2.V.l1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                jz6Var2.getMessagesController().S1().q0(jz6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                jz6Var2.U = new an7((Object) jz6Var2, (Object) arrayList, z9, (byte) 29);
                                mi5 mi5Var = new mi5((Object) jz6Var2, (Object) zArr2, (Object) arrayList, (Object) zArr, (byte) 21);
                                (z9 ? w51.b0(jz6Var2).L(R.raw.contact_check, oo6.G(i22, "StorySavedTitle", new Object[0]), oo6.M0(2131743934, null), oo6.M0(2131743336, null), mi5Var).j() : w51.b0(jz6Var2).J(R.raw.chats_archived, oo6.G(i22, "StoryArchived", new Object[0]), oo6.M0(2131743336, null), 5000, false, mi5Var).j()).w = new bt6((Object) jz6Var2, (Object) zArr2, (byte) 12);
                                break;
                            }
                            break;
                    }
                }
            });
            this.Q.addView(this.R, hyg.c(56.0f, -1));
            this.Q.setVisibility(4);
            ye6Var.addView(this.Q, hyg.e(-1, 72, 80));
            this.S = new bp0(0, new as6(this, b4), c93.h, 320L, false);
            setBulletinDelegate(new i00(this, (byte) 14));
        } else {
            wi0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.T = view;
        this.V.f(view);
        View view2 = this.T;
        view2.setBackground(wi0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(wi0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        lw6 lw6Var2 = this.N;
        ye6Var.addView(view4, lw6Var2 != null ? ye6Var.indexOfChild(lw6Var2) : ye6Var.getChildCount(), hyg.e(-1, 0, 80));
        wi0Var.k(ye6Var, this.simpleActionBar, getResourceProvider());
        wi0Var.p = new vi0(this, ye6Var, (byte) 6);
        this.V.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        o0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(oo6.H(' ', "FoundStories", i));
        }
        j0();
        n0();
        if (this.a == 1) {
            r13 = this.W != 9 ? (byte) 0 : (byte) 1;
            lw6 lw6Var3 = this.N;
            if (lw6Var3 != null && this.P != r13) {
                this.P = r13;
                lw6Var3.r(hb5VarArr[r13], false);
            }
        }
        return ye6Var;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.G0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            iz6 iz6Var = this.V;
            if (iz6Var != null) {
                iz6Var.setUserInfo(userFull);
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

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (!this.V.A0()) {
            return false;
        }
        iz6 iz6Var = this.V;
        return iz6Var.getSelectedTab() == iz6Var.z0.getFirstTabId();
    }

    public final void j0() {
        if (this.V == null) {
            return;
        }
        int i = 0;
        int M = this.N != null ? an.M(72.0f) : 0;
        iz6 iz6Var = this.V;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = t0b.i2;
        iz6Var.o1(wi0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - an.M(6.666f), wi0.g(this.mSystemInsets.b), wi0.g(this.mSystemInsets.d + M), this.mSystemInsets.d + M);
        if (this.T != null) {
            int topPanelShift = this.V.getTopPanelShift() + an.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            if (i2 < an.M(40.0f) && M <= 0) {
                i = 8;
            }
            view2.setVisibility(i);
            this.navigationBarFadeView.requestLayout();
        }
        k0();
    }

    public final void k0() {
        if (this.N == null) {
            return;
        }
        float f = this.S.e;
        float M = an.M(72.0f) + this.mSystemInsets.d;
        this.N.setTranslationY((M * f) + (-r2));
        float f2 = 1.0f - f;
        this.N.setAlpha(f2);
        this.N.setVisibility(f < 1.0f ? 0 : 4);
        this.Q.setTranslationY((M * f2) + (-this.mSystemInsets.d));
        this.Q.setAlpha(f);
        this.Q.setVisibility(f > 0.0f ? 0 : 4);
    }

    public final boolean l0() {
        int i = this.a;
        return i == 1 || i == 2;
    }

    public final void m0(String str) {
        this.simpleActionBar.setSubtitleAnimated(str);
    }

    public final void n0() {
        int i;
        iz6 iz6Var = this.V;
        if (iz6Var == null || this.simpleActionBar == null) {
            return;
        }
        int closestTab = iz6Var.getClosestTab();
        if (this.a != 3 || closestTab == 8) {
            int[] iArr = this.b.c;
            boolean z = oo6.a0;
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
                        m0(oo6.H(' ', "FoundStories", X));
                    }
                } else if (closestTab == 8) {
                    m0(X > 0 ? oo6.G(X, "ProfileMyStoriesCount", new Object[0]) : null);
                } else {
                    m0(X > 0 ? oo6.G(X, "ProfileStoriesArchiveCount", new Object[0]) : null);
                }
                o0(true);
                v3b v3bVar = this.s;
                if (v3bVar != null) {
                    v3bVar.Y(X > 0, true);
                }
                y71 y71Var = this.R;
                if (y71Var != null) {
                    boolean z2 = !z && this.Y == closestTab;
                    if (closestTab == 8) {
                        SparseArray sparseArray = this.w;
                        y71Var.i(oo6.G(sparseArray == null ? 0 : sparseArray.size(), "ArchiveStories", new Object[0]), z2, true);
                    } else {
                        y71Var.i(oo6.M0(2131745471, null), z2, true);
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
                m0(oo6.G(getMessagesController().J1().c(), "SavedDialogsTabCount", new Object[0]));
                return;
            }
            if (closestTab >= 0) {
                if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                    if (closestTab == 0) {
                        if (this.V.getPhotosVideosTypeFilter() == 1) {
                            m0(oo6.G(iArr[6], "Photos", new Object[0]));
                            return;
                        } else if (this.V.getPhotosVideosTypeFilter() == 2) {
                            m0(oo6.G(iArr[7], "Videos", new Object[0]));
                            return;
                        } else {
                            m0(oo6.G(iArr[0], "Media", new Object[0]));
                            return;
                        }
                    }
                    if (closestTab == 1) {
                        m0(oo6.G(iArr[1], "Files", new Object[0]));
                        return;
                    }
                    if (closestTab == 2) {
                        m0(oo6.G(iArr[2], "Voice", new Object[0]));
                        return;
                    }
                    if (closestTab == 3) {
                        m0(oo6.G(iArr[3], "Links", new Object[0]));
                        return;
                    }
                    if (closestTab == 4) {
                        m0(oo6.G(iArr[4], "MusicFiles", new Object[0]));
                        return;
                    }
                    if (closestTab == 5) {
                        m0(oo6.G(iArr[5], "GIFs", new Object[0]));
                        return;
                    }
                    if (closestTab == 15 && (i = iArr[8]) >= 0) {
                        m0(oo6.G(i, "ProfilePollsCount", new Object[0]));
                    } else if (closestTab == 10) {
                        xo7 N0 = wp7.w1(this.currentAccount).N0(this.e);
                        m0(oo6.G(N0 == null ? 0 : N0.b.size() + N0.c, "Channels", new Object[0]));
                    }
                }
            }
        }
    }

    public final void o0(boolean z) {
        String str;
        int i = this.a;
        boolean z2 = true;
        if (i == 3) {
            str = this.h;
        } else {
            if (i == 2) {
                str = oo6.M0(2131746198, null);
            } else if (i == 1) {
                iz6 iz6Var = this.V;
                if (iz6Var != null && iz6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                str = oo6.M0(z2 ? 2131746198 : 2131746219, null);
            } else {
                long j = (this.f == 0 || this.e != getUserConfig().e()) ? this.e : this.f;
                if (j == 2666000) {
                    str = oo6.M0(2131754205, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = oo6.M0(2131747937, null);
                } else if (cm3.B(j)) {
                    TLRPC.EncryptedChat c1 = getMessagesController().c1(Integer.valueOf((int) (j & 4294967295L)));
                    TLRPC.User b2 = c1 != null ? getMessagesController().b2(Long.valueOf(c1.user_id)) : null;
                    if (b2 != null) {
                        str = a03.m(0, b2.first_name, b2.last_name);
                    }
                    str = null;
                } else if (cm3.D(j)) {
                    TLRPC.User b22 = getMessagesController().b2(Long.valueOf(j));
                    if (b22 != null) {
                        str = b22.self ? oo6.M0(2131745463, null) : a03.m(0, b22.first_name, b22.last_name);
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
                    str = oo6.M0(2131744971, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.X, str2)) {
            return;
        }
        this.X = str2;
        o3b o3bVar = this.simpleActionBar;
        if (!z) {
            o3bVar.setTitle(str2);
            return;
        }
        o3bVar.getClass();
        c93 c93Var = c93.h;
        if (o3bVar.N()) {
            o3bVar.c.f(str2, z3, 320L, c93Var);
        } else {
            o3bVar.setTitle(str2);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!hasShownSheet()) {
            iz6 iz6Var = this.V;
            if (!iz6Var.r1) {
                return super.onBackPressed(z);
            }
            if (z) {
                iz6Var.E(false);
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
        getNotificationCenter().b(this, q28.G0);
        getNotificationCenter().b(this, q28.o5);
        getNotificationCenter().b(this, q28.c3);
        if (cm3.D(this.e) && this.f == 0) {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.e));
            if (nee.D(b2)) {
                getMessagesController().t3(this.classGuid, b2, false);
                this.d = getMessagesController().c2(this.e);
            }
        }
        l0b l0bVar = this.b;
        if (l0bVar == null) {
            l0bVar = new l0b(this);
            this.b = l0bVar;
        }
        l0bVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, q28.G0);
        getNotificationCenter().n(this, q28.o5);
        getNotificationCenter().n(this, q28.c3);
        an7 an7Var = this.U;
        if (an7Var != null) {
            this.U = null;
            an.h3(an7Var);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        j0();
    }

    public final void p0(boolean z, boolean z2) {
        this.M.setEnabled(z);
        this.M.animate().alpha(z ? 1.0f : 0.5f).start();
        this.L.setEnabled(z2);
        this.L.animate().alpha(z2 ? 1.0f : 0.5f).start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
