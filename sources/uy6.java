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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class uy6 extends e implements f0b, us4, r18 {
    public boolean H;
    public boolean I;
    public int J;
    public c8 K;
    public c8 L;
    public c8 M;
    public kv6 N;
    public final fa5[] O;
    public int P;
    public FrameLayout Q;
    public f71 R;
    public fo0 S;
    public View T;
    public hm7 U;
    public ty6 V;
    public int W;
    public String X;
    public int Y;
    public int a;
    public e0b b;
    public TLRPC.ChatFull c;
    public TLRPC.UserFull d;
    public long e;
    public long f;
    public String h;
    public String n;
    public int r;
    public g3b s;
    public SparseArray w;
    public c8 x;
    public c8 y;

    public uy6(Bundle bundle, e0b e0bVar) {
        super(bundle);
        this.H = true;
        this.I = true;
        this.J = -12;
        this.O = new fa5[2];
        this.P = -1;
        this.b = e0bVar;
    }

    @Override // us4
    public final List H() {
        Activity parentActivity = getParentActivity();
        ju3 ju3Var = gua.m;
        return Arrays.asList(new ts4((parentActivity.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false) ? "Disable" : "Enable").concat(" shape detector learning debug"), new qy6(this, (byte) 1)));
    }

    @Override // f0b
    public final void W() {
        e0b e0bVar;
        ty6 ty6Var = this.V;
        if (ty6Var != null && (e0bVar = this.b) != null) {
            ty6Var.setNewMediaCounts(e0bVar.c);
        }
        m0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        if (this.V.z0()) {
            return super.canBeginSlide();
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        zh0 zh0Var;
        int i;
        setHasOwnBackground(true);
        final byte b = 0;
        this.simpleActionBar.setBackButtonDrawable(new af0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 8));
        la6 la6Var = new la6((byte) 5, context, this);
        this.fragmentView = la6Var;
        if (this.a == 0 && this.e == getUserConfig().e() && this.f == 0 && !getMessagesController().F1().b && getMessagesController().F1().e()) {
            this.W = 11;
        }
        zh0 baseSimpleGlass = getBaseSimpleGlass();
        ty6 ty6Var = new ty6(this, context, this.e, this.b, this.c, this.d, this.W, this, new sy6(this), getResourceProvider(), baseSimpleGlass.c);
        this.V = ty6Var;
        ty6Var.setOnTopPanelShiftChanged(new qy6(this, b));
        this.V.z0.setOpen(true);
        this.V.setPinnedToTop(true);
        la6Var.addView(this.V, zdf.c(-1.0f, -1));
        final byte b2 = 3;
        if (k0()) {
            g3b a = this.simpleActionBar.C().a(0, R.drawable.ic_ab_other);
            this.s = a;
            a.setContentDescription(on6.M0(2131754834, null));
            this.s.Y(false, false);
            c8 e = this.s.e(8, R.drawable.msg_zoomin, on6.M0(2131748332, null));
            this.L = e;
            e.setOnClickListener(new View.OnClickListener(this) { // from class: ry6
                public final /* synthetic */ uy6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    onb onbVar;
                    onb onbVar2;
                    onb onbVar3;
                    onb onbVar4;
                    int i2;
                    byte b3 = b;
                    uy0 uy0Var = uy0.H;
                    uy6 uy6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean T1 = uy6Var.V.T1(null, null);
                            if (T1 != null) {
                                uy6Var.o0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = uy6Var.V.U1(null, null);
                            if (U1 != null) {
                                uy6Var.o0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = uy6Var.H;
                            if (z && !uy6Var.I) {
                                uy0Var.a();
                                c8 c8Var = uy6Var.x;
                                int i3 = -uy6Var.J;
                                uy6Var.J = i3;
                                cm.D3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = uy6Var.x;
                                boolean z2 = !z;
                                uy6Var.H = z2;
                                c8Var2.setChecked(z2);
                                ty6 ty6Var2 = uy6Var.V;
                                boolean z3 = uy6Var.H;
                                boolean z4 = uy6Var.I;
                                tya tyaVar = ty6Var2.S;
                                if (tyaVar != null && (onbVar2 = tyaVar.s) != null) {
                                    onbVar2.n = z3;
                                    onbVar2.o = z4;
                                    onbVar2.d(true);
                                }
                                vya vyaVar = ty6Var2.T;
                                if (vyaVar != null && (onbVar = vyaVar.s) != null) {
                                    onbVar.n = z3;
                                    onbVar.o = z4;
                                    onbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = uy6Var.I;
                            if (z5 && !uy6Var.H) {
                                uy0Var.a();
                                c8 c8Var3 = uy6Var.y;
                                int i4 = -uy6Var.J;
                                uy6Var.J = i4;
                                cm.D3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = uy6Var.y;
                                boolean z6 = !z5;
                                uy6Var.I = z6;
                                c8Var4.setChecked(z6);
                                ty6 ty6Var3 = uy6Var.V;
                                boolean z7 = uy6Var.H;
                                boolean z8 = uy6Var.I;
                                tya tyaVar2 = ty6Var3.S;
                                if (tyaVar2 != null && (onbVar4 = tyaVar2.s) != null) {
                                    onbVar4.n = z7;
                                    onbVar4.o = z8;
                                    onbVar4.d(true);
                                }
                                vya vyaVar2 = ty6Var3.T;
                                if (vyaVar2 != null && (onbVar3 = vyaVar2.s) != null) {
                                    onbVar3.n = z7;
                                    onbVar3.o = z8;
                                    onbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            uy6 uy6Var2 = this.b;
                            hm7 hm7Var = uy6Var2.U;
                            if (hm7Var != null) {
                                hm7Var.run();
                                uy6Var2.U = null;
                            }
                            w41.e();
                            boolean z9 = uy6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (uy6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < uy6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((ug7) uy6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            uy6Var2.V.E(false);
                            if (z9) {
                                uy6Var2.V.k1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                uy6Var2.getMessagesController().O1().q0(uy6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                uy6Var2.U = new hm7((Object) uy6Var2, (Object) arrayList, z9, (byte) 29);
                                yf5 yf5Var = new yf5(uy6Var2, zArr2, arrayList, zArr, (byte) 23);
                                (z9 ? d51.b0(uy6Var2).L(R.raw.contact_check, on6.G(i2, "StorySavedTitle", new Object[0]), on6.M0(2131744005, null), on6.M0(2131743409, null), yf5Var).j() : d51.b0(uy6Var2).J(R.raw.chats_archived, on6.G(i2, "StoryArchived", new Object[0]), on6.M0(2131743409, null), 5000, false, yf5Var).j()).w = new ps6((Object) uy6Var2, (Object) zArr2, (byte) 11);
                                break;
                            }
                            break;
                    }
                }
            });
            c8 e2 = this.s.e(9, R.drawable.msg_zoomout, on6.M0(2131748331, null));
            this.M = e2;
            e2.setOnClickListener(new View.OnClickListener(this) { // from class: ry6
                public final /* synthetic */ uy6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    onb onbVar;
                    onb onbVar2;
                    onb onbVar3;
                    onb onbVar4;
                    int i2;
                    byte b3 = r2;
                    uy0 uy0Var = uy0.H;
                    uy6 uy6Var = this.b;
                    switch (b3) {
                        case 0:
                            Boolean T1 = uy6Var.V.T1(null, null);
                            if (T1 != null) {
                                uy6Var.o0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = uy6Var.V.U1(null, null);
                            if (U1 != null) {
                                uy6Var.o0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = uy6Var.H;
                            if (z && !uy6Var.I) {
                                uy0Var.a();
                                c8 c8Var = uy6Var.x;
                                int i3 = -uy6Var.J;
                                uy6Var.J = i3;
                                cm.D3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = uy6Var.x;
                                boolean z2 = !z;
                                uy6Var.H = z2;
                                c8Var2.setChecked(z2);
                                ty6 ty6Var2 = uy6Var.V;
                                boolean z3 = uy6Var.H;
                                boolean z4 = uy6Var.I;
                                tya tyaVar = ty6Var2.S;
                                if (tyaVar != null && (onbVar2 = tyaVar.s) != null) {
                                    onbVar2.n = z3;
                                    onbVar2.o = z4;
                                    onbVar2.d(true);
                                }
                                vya vyaVar = ty6Var2.T;
                                if (vyaVar != null && (onbVar = vyaVar.s) != null) {
                                    onbVar.n = z3;
                                    onbVar.o = z4;
                                    onbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = uy6Var.I;
                            if (z5 && !uy6Var.H) {
                                uy0Var.a();
                                c8 c8Var3 = uy6Var.y;
                                int i4 = -uy6Var.J;
                                uy6Var.J = i4;
                                cm.D3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = uy6Var.y;
                                boolean z6 = !z5;
                                uy6Var.I = z6;
                                c8Var4.setChecked(z6);
                                ty6 ty6Var3 = uy6Var.V;
                                boolean z7 = uy6Var.H;
                                boolean z8 = uy6Var.I;
                                tya tyaVar2 = ty6Var3.S;
                                if (tyaVar2 != null && (onbVar4 = tyaVar2.s) != null) {
                                    onbVar4.n = z7;
                                    onbVar4.o = z8;
                                    onbVar4.d(true);
                                }
                                vya vyaVar2 = ty6Var3.T;
                                if (vyaVar2 != null && (onbVar3 = vyaVar2.s) != null) {
                                    onbVar3.n = z7;
                                    onbVar3.o = z8;
                                    onbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            uy6 uy6Var2 = this.b;
                            hm7 hm7Var = uy6Var2.U;
                            if (hm7Var != null) {
                                hm7Var.run();
                                uy6Var2.U = null;
                            }
                            w41.e();
                            boolean z9 = uy6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (uy6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < uy6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((ug7) uy6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            uy6Var2.V.E(false);
                            if (z9) {
                                uy6Var2.V.k1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                uy6Var2.getMessagesController().O1().q0(uy6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                uy6Var2.U = new hm7((Object) uy6Var2, (Object) arrayList, z9, (byte) 29);
                                yf5 yf5Var = new yf5(uy6Var2, zArr2, arrayList, zArr, (byte) 23);
                                (z9 ? d51.b0(uy6Var2).L(R.raw.contact_check, on6.G(i2, "StorySavedTitle", new Object[0]), on6.M0(2131744005, null), on6.M0(2131743409, null), yf5Var).j() : d51.b0(uy6Var2).J(R.raw.chats_archived, on6.G(i2, "StoryArchived", new Object[0]), on6.M0(2131743409, null), 5000, false, yf5Var).j()).w = new ps6((Object) uy6Var2, (Object) zArr2, (byte) 11);
                                break;
                            }
                            break;
                    }
                }
            });
            c8 e3 = this.s.e(10, R.drawable.msg_calendar2, on6.M0(2131752617, null));
            this.K = e3;
            e3.setEnabled(false);
            this.K.setAlpha(0.5f);
            this.s.a(-1);
            g3b g3bVar = this.s;
            c8 d = g3bVar.d(6, 0, null, on6.M0(2131748335, null), true, true, g3bVar.q0);
            this.x = d;
            d.setChecked(this.H);
            final byte b3 = 2;
            this.x.setOnClickListener(new View.OnClickListener(this) { // from class: ry6
                public final /* synthetic */ uy6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    onb onbVar;
                    onb onbVar2;
                    onb onbVar3;
                    onb onbVar4;
                    int i2;
                    byte b32 = b3;
                    uy0 uy0Var = uy0.H;
                    uy6 uy6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean T1 = uy6Var.V.T1(null, null);
                            if (T1 != null) {
                                uy6Var.o0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = uy6Var.V.U1(null, null);
                            if (U1 != null) {
                                uy6Var.o0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = uy6Var.H;
                            if (z && !uy6Var.I) {
                                uy0Var.a();
                                c8 c8Var = uy6Var.x;
                                int i3 = -uy6Var.J;
                                uy6Var.J = i3;
                                cm.D3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = uy6Var.x;
                                boolean z2 = !z;
                                uy6Var.H = z2;
                                c8Var2.setChecked(z2);
                                ty6 ty6Var2 = uy6Var.V;
                                boolean z3 = uy6Var.H;
                                boolean z4 = uy6Var.I;
                                tya tyaVar = ty6Var2.S;
                                if (tyaVar != null && (onbVar2 = tyaVar.s) != null) {
                                    onbVar2.n = z3;
                                    onbVar2.o = z4;
                                    onbVar2.d(true);
                                }
                                vya vyaVar = ty6Var2.T;
                                if (vyaVar != null && (onbVar = vyaVar.s) != null) {
                                    onbVar.n = z3;
                                    onbVar.o = z4;
                                    onbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = uy6Var.I;
                            if (z5 && !uy6Var.H) {
                                uy0Var.a();
                                c8 c8Var3 = uy6Var.y;
                                int i4 = -uy6Var.J;
                                uy6Var.J = i4;
                                cm.D3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = uy6Var.y;
                                boolean z6 = !z5;
                                uy6Var.I = z6;
                                c8Var4.setChecked(z6);
                                ty6 ty6Var3 = uy6Var.V;
                                boolean z7 = uy6Var.H;
                                boolean z8 = uy6Var.I;
                                tya tyaVar2 = ty6Var3.S;
                                if (tyaVar2 != null && (onbVar4 = tyaVar2.s) != null) {
                                    onbVar4.n = z7;
                                    onbVar4.o = z8;
                                    onbVar4.d(true);
                                }
                                vya vyaVar2 = ty6Var3.T;
                                if (vyaVar2 != null && (onbVar3 = vyaVar2.s) != null) {
                                    onbVar3.n = z7;
                                    onbVar3.o = z8;
                                    onbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            uy6 uy6Var2 = this.b;
                            hm7 hm7Var = uy6Var2.U;
                            if (hm7Var != null) {
                                hm7Var.run();
                                uy6Var2.U = null;
                            }
                            w41.e();
                            boolean z9 = uy6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (uy6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < uy6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((ug7) uy6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            uy6Var2.V.E(false);
                            if (z9) {
                                uy6Var2.V.k1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                uy6Var2.getMessagesController().O1().q0(uy6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                uy6Var2.U = new hm7((Object) uy6Var2, (Object) arrayList, z9, (byte) 29);
                                yf5 yf5Var = new yf5(uy6Var2, zArr2, arrayList, zArr, (byte) 23);
                                (z9 ? d51.b0(uy6Var2).L(R.raw.contact_check, on6.G(i2, "StorySavedTitle", new Object[0]), on6.M0(2131744005, null), on6.M0(2131743409, null), yf5Var).j() : d51.b0(uy6Var2).J(R.raw.chats_archived, on6.G(i2, "StoryArchived", new Object[0]), on6.M0(2131743409, null), 5000, false, yf5Var).j()).w = new ps6((Object) uy6Var2, (Object) zArr2, (byte) 11);
                                break;
                            }
                            break;
                    }
                }
            });
            g3b g3bVar2 = this.s;
            c8 d2 = g3bVar2.d(7, 0, null, on6.M0(2131748334, null), true, true, g3bVar2.q0);
            this.y = d2;
            d2.setChecked(this.I);
            this.y.setOnClickListener(new View.OnClickListener(this) { // from class: ry6
                public final /* synthetic */ uy6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    onb onbVar;
                    onb onbVar2;
                    onb onbVar3;
                    onb onbVar4;
                    int i2;
                    byte b32 = b2;
                    uy0 uy0Var = uy0.H;
                    uy6 uy6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean T1 = uy6Var.V.T1(null, null);
                            if (T1 != null) {
                                uy6Var.o0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = uy6Var.V.U1(null, null);
                            if (U1 != null) {
                                uy6Var.o0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = uy6Var.H;
                            if (z && !uy6Var.I) {
                                uy0Var.a();
                                c8 c8Var = uy6Var.x;
                                int i3 = -uy6Var.J;
                                uy6Var.J = i3;
                                cm.D3(i3, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = uy6Var.x;
                                boolean z2 = !z;
                                uy6Var.H = z2;
                                c8Var2.setChecked(z2);
                                ty6 ty6Var2 = uy6Var.V;
                                boolean z3 = uy6Var.H;
                                boolean z4 = uy6Var.I;
                                tya tyaVar = ty6Var2.S;
                                if (tyaVar != null && (onbVar2 = tyaVar.s) != null) {
                                    onbVar2.n = z3;
                                    onbVar2.o = z4;
                                    onbVar2.d(true);
                                }
                                vya vyaVar = ty6Var2.T;
                                if (vyaVar != null && (onbVar = vyaVar.s) != null) {
                                    onbVar.n = z3;
                                    onbVar.o = z4;
                                    onbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = uy6Var.I;
                            if (z5 && !uy6Var.H) {
                                uy0Var.a();
                                c8 c8Var3 = uy6Var.y;
                                int i4 = -uy6Var.J;
                                uy6Var.J = i4;
                                cm.D3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = uy6Var.y;
                                boolean z6 = !z5;
                                uy6Var.I = z6;
                                c8Var4.setChecked(z6);
                                ty6 ty6Var3 = uy6Var.V;
                                boolean z7 = uy6Var.H;
                                boolean z8 = uy6Var.I;
                                tya tyaVar2 = ty6Var3.S;
                                if (tyaVar2 != null && (onbVar4 = tyaVar2.s) != null) {
                                    onbVar4.n = z7;
                                    onbVar4.o = z8;
                                    onbVar4.d(true);
                                }
                                vya vyaVar2 = ty6Var3.T;
                                if (vyaVar2 != null && (onbVar3 = vyaVar2.s) != null) {
                                    onbVar3.n = z7;
                                    onbVar3.o = z8;
                                    onbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            uy6 uy6Var2 = this.b;
                            hm7 hm7Var = uy6Var2.U;
                            if (hm7Var != null) {
                                hm7Var.run();
                                uy6Var2.U = null;
                            }
                            w41.e();
                            boolean z9 = uy6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (uy6Var2.w != null) {
                                i2 = 0;
                                for (int i5 = 0; i5 < uy6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((ug7) uy6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i2++;
                                    }
                                }
                            } else {
                                i2 = 0;
                            }
                            uy6Var2.V.E(false);
                            if (z9) {
                                uy6Var2.V.k1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                uy6Var2.getMessagesController().O1().q0(uy6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                uy6Var2.U = new hm7((Object) uy6Var2, (Object) arrayList, z9, (byte) 29);
                                yf5 yf5Var = new yf5(uy6Var2, zArr2, arrayList, zArr, (byte) 23);
                                (z9 ? d51.b0(uy6Var2).L(R.raw.contact_check, on6.G(i2, "StorySavedTitle", new Object[0]), on6.M0(2131744005, null), on6.M0(2131743409, null), yf5Var).j() : d51.b0(uy6Var2).J(R.raw.chats_archived, on6.G(i2, "StoryArchived", new Object[0]), on6.M0(2131743409, null), 5000, false, yf5Var).j()).w = new ps6((Object) uy6Var2, (Object) zArr2, (byte) 11);
                                break;
                            }
                            break;
                    }
                }
            });
        }
        int i2 = this.a;
        fa5[] fa5VarArr = this.O;
        if (i2 == 1) {
            kv6 kv6Var = new kv6(context, getResourceProvider());
            this.N = kv6Var;
            kv6Var.setClipChildren(false);
            this.N.setPadding(cm.M(12.0f), cm.M(12.0f), cm.M(12.0f), cm.M(12.0f));
            fa5VarArr[0] = fa5.c(context, getResourceProvider(), ea5.V, 2131746257);
            fa5VarArr[1] = fa5.c(context, getResourceProvider(), ea5.W, 2131746233);
            for (int i3 = 0; i3 < fa5VarArr.length; i3++) {
                fa5VarArr[i3].setOnClickListener(new v0(this, i3, (byte) 12));
                this.N.addView(fa5VarArr[i3]);
                this.N.j(fa5VarArr[i3], true, false);
            }
            zh0Var = baseSimpleGlass;
            hn0 c = zh0Var.c.c(this.N, pfe.g(getResourceProvider()), false);
            wz8.s(c, cm.M(28.0f), 7.666f);
            this.N.setBackground(c);
            la6Var.addView(this.N, zdf.e(-2, 72, 81));
            FrameLayout frameLayout = new FrameLayout(context);
            this.Q = frameLayout;
            frameLayout.setPadding(cm.M(16.0f), cm.M(8.0f), cm.M(16.0f), cm.M(8.0f));
            f71 f71Var = new f71(getResourceProvider(), context, true);
            this.R = f71Var;
            f71Var.i(on6.M0(2131745513, null), false, true);
            this.R.setShowZero(true);
            this.R.c(0, false);
            this.R.setEnabled(false);
            final byte b4 = 4;
            this.R.setOnClickListener(new View.OnClickListener(this) { // from class: ry6
                public final /* synthetic */ uy6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    onb onbVar;
                    onb onbVar2;
                    onb onbVar3;
                    onb onbVar4;
                    int i22;
                    byte b32 = b4;
                    uy0 uy0Var = uy0.H;
                    uy6 uy6Var = this.b;
                    switch (b32) {
                        case 0:
                            Boolean T1 = uy6Var.V.T1(null, null);
                            if (T1 != null) {
                                uy6Var.o0(true, T1.booleanValue());
                                break;
                            }
                            break;
                        case 1:
                            Boolean U1 = uy6Var.V.U1(null, null);
                            if (U1 != null) {
                                uy6Var.o0(U1.booleanValue(), true);
                                break;
                            }
                            break;
                        case 2:
                            boolean z = uy6Var.H;
                            if (z && !uy6Var.I) {
                                uy0Var.a();
                                c8 c8Var = uy6Var.x;
                                int i32 = -uy6Var.J;
                                uy6Var.J = i32;
                                cm.D3(i32, c8Var, null);
                                break;
                            } else {
                                c8 c8Var2 = uy6Var.x;
                                boolean z2 = !z;
                                uy6Var.H = z2;
                                c8Var2.setChecked(z2);
                                ty6 ty6Var2 = uy6Var.V;
                                boolean z3 = uy6Var.H;
                                boolean z4 = uy6Var.I;
                                tya tyaVar = ty6Var2.S;
                                if (tyaVar != null && (onbVar2 = tyaVar.s) != null) {
                                    onbVar2.n = z3;
                                    onbVar2.o = z4;
                                    onbVar2.d(true);
                                }
                                vya vyaVar = ty6Var2.T;
                                if (vyaVar != null && (onbVar = vyaVar.s) != null) {
                                    onbVar.n = z3;
                                    onbVar.o = z4;
                                    onbVar.d(true);
                                    break;
                                }
                            }
                            break;
                        case 3:
                            boolean z5 = uy6Var.I;
                            if (z5 && !uy6Var.H) {
                                uy0Var.a();
                                c8 c8Var3 = uy6Var.y;
                                int i4 = -uy6Var.J;
                                uy6Var.J = i4;
                                cm.D3(i4, c8Var3, null);
                                break;
                            } else {
                                c8 c8Var4 = uy6Var.y;
                                boolean z6 = !z5;
                                uy6Var.I = z6;
                                c8Var4.setChecked(z6);
                                ty6 ty6Var3 = uy6Var.V;
                                boolean z7 = uy6Var.H;
                                boolean z8 = uy6Var.I;
                                tya tyaVar2 = ty6Var3.S;
                                if (tyaVar2 != null && (onbVar4 = tyaVar2.s) != null) {
                                    onbVar4.n = z7;
                                    onbVar4.o = z8;
                                    onbVar4.d(true);
                                }
                                vya vyaVar2 = ty6Var3.T;
                                if (vyaVar2 != null && (onbVar3 = vyaVar2.s) != null) {
                                    onbVar3.n = z7;
                                    onbVar3.o = z8;
                                    onbVar3.d(true);
                                    break;
                                }
                            }
                            break;
                        default:
                            uy6 uy6Var2 = this.b;
                            hm7 hm7Var = uy6Var2.U;
                            if (hm7Var != null) {
                                hm7Var.run();
                                uy6Var2.U = null;
                            }
                            w41.e();
                            boolean z9 = uy6Var2.V.getClosestTab() == 9;
                            ArrayList arrayList = new ArrayList();
                            if (uy6Var2.w != null) {
                                i22 = 0;
                                for (int i5 = 0; i5 < uy6Var2.w.size(); i5++) {
                                    TL_stories.StoryItem storyItem = ((ug7) uy6Var2.w.valueAt(i5)).l;
                                    if (storyItem != null) {
                                        arrayList.add(storyItem);
                                        i22++;
                                    }
                                }
                            } else {
                                i22 = 0;
                            }
                            uy6Var2.V.E(false);
                            if (z9) {
                                uy6Var2.V.k1(8);
                            }
                            if (!arrayList.isEmpty()) {
                                boolean[] zArr = new boolean[arrayList.size()];
                                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                                    TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) arrayList.get(i6);
                                    zArr[i6] = storyItem2.pinned;
                                    storyItem2.pinned = z9;
                                }
                                uy6Var2.getMessagesController().O1().q0(uy6Var2.e, arrayList, false);
                                boolean[] zArr2 = {false};
                                uy6Var2.U = new hm7((Object) uy6Var2, (Object) arrayList, z9, (byte) 29);
                                yf5 yf5Var = new yf5(uy6Var2, zArr2, arrayList, zArr, (byte) 23);
                                (z9 ? d51.b0(uy6Var2).L(R.raw.contact_check, on6.G(i22, "StorySavedTitle", new Object[0]), on6.M0(2131744005, null), on6.M0(2131743409, null), yf5Var).j() : d51.b0(uy6Var2).J(R.raw.chats_archived, on6.G(i22, "StoryArchived", new Object[0]), on6.M0(2131743409, null), 5000, false, yf5Var).j()).w = new ps6((Object) uy6Var2, (Object) zArr2, (byte) 11);
                                break;
                            }
                            break;
                    }
                }
            });
            this.Q.addView(this.R, zdf.c(56.0f, -1));
            this.Q.setVisibility(4);
            la6Var.addView(this.Q, zdf.e(-1, 72, 80));
            this.S = new fo0(0, new vw6(this, r13), i83.h, 320L, false);
            setBulletinDelegate(new iz(this, (byte) 13));
        } else {
            zh0Var = baseSimpleGlass;
        }
        View view = new View(context);
        this.T = view;
        this.V.f(view);
        View view2 = this.T;
        view2.setBackground(zh0Var.b(view2));
        View view3 = new View(context);
        this.navigationBarFadeView = view3;
        view3.setBackground(zh0Var.d(view3));
        View view4 = this.navigationBarFadeView;
        kv6 kv6Var2 = this.N;
        la6Var.addView(view4, kv6Var2 != null ? la6Var.indexOfChild(kv6Var2) : la6Var.getChildCount(), zdf.e(-1, 0, 80));
        zh0Var.k(la6Var, this.simpleActionBar, getResourceProvider());
        zh0Var.p = new yh0(this, la6Var, (byte) 6);
        this.V.setPagesGlassEngine(this.glassEngine);
        this.simpleActionBar.setBackground(null);
        n0(false);
        if (this.a == 3 && (i = this.r) != -1) {
            this.simpleActionBar.setSubtitle(on6.H(' ', "FoundStories", i));
        }
        i0();
        m0();
        if (this.a == 1) {
            r13 = this.W != 9 ? (byte) 0 : (byte) 1;
            kv6 kv6Var3 = this.N;
            if (kv6Var3 != null && this.P != r13) {
                this.P = r13;
                kv6Var3.r(fa5VarArr[r13], false);
            }
        }
        return la6Var;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.G0 && ((Long) objArr[0]).longValue() == this.e) {
            TLRPC.UserFull userFull = (TLRPC.UserFull) objArr[1];
            this.d = userFull;
            ty6 ty6Var = this.V;
            if (ty6Var != null) {
                ty6Var.setUserInfo(userFull);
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
        int M = this.N != null ? cm.M(72.0f) : 0;
        ty6 ty6Var = this.V;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b;
        int[] iArr = m0b.h2;
        ty6Var.n1(zh0.h(currentActionBarHeight - a.getCurrentActionBarHeight()) - cm.M(6.666f), zh0.g(this.mSystemInsets.b), zh0.g(this.mSystemInsets.d + M), this.mSystemInsets.d + M);
        if (this.T != null) {
            int topPanelShift = this.V.getTopPanelShift() + cm.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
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
            if (i2 < cm.M(40.0f) && M <= 0) {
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
        if (!this.V.z0()) {
            return false;
        }
        ty6 ty6Var = this.V;
        return ty6Var.getSelectedTab() == ty6Var.z0.getFirstTabId();
    }

    public final void j0() {
        if (this.N == null) {
            return;
        }
        float f = this.S.e;
        float M = cm.M(72.0f) + this.mSystemInsets.d;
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
        ty6 ty6Var = this.V;
        if (ty6Var == null || this.simpleActionBar == null) {
            return;
        }
        int closestTab = ty6Var.getClosestTab();
        if (this.a != 3 || closestTab == 8) {
            int[] iArr = this.b.c;
            boolean z = on6.a0;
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
                int W = this.V.W(closestTab);
                if (this.a == 3) {
                    if (W > 0) {
                        l0(on6.H(' ', "FoundStories", W));
                    }
                } else if (closestTab == 8) {
                    l0(W > 0 ? on6.G(W, "ProfileMyStoriesCount", new Object[0]) : null);
                } else {
                    l0(W > 0 ? on6.G(W, "ProfileStoriesArchiveCount", new Object[0]) : null);
                }
                n0(true);
                g3b g3bVar = this.s;
                if (g3bVar != null) {
                    g3bVar.Y(W > 0, true);
                }
                f71 f71Var = this.R;
                if (f71Var != null) {
                    boolean z2 = !z && this.Y == closestTab;
                    if (closestTab == 8) {
                        SparseArray sparseArray = this.w;
                        f71Var.i(on6.G(sparseArray == null ? 0 : sparseArray.size(), "ArchiveStories", new Object[0]), z2, true);
                    } else {
                        f71Var.i(on6.M0(2131745513, null), z2, true);
                    }
                    this.Y = closestTab;
                }
                c8 c8Var5 = this.K;
                if (c8Var5 != null) {
                    boolean z3 = W > 0;
                    c8Var5.setEnabled(z3);
                    this.K.setAlpha(z3 ? 1.0f : 0.5f);
                    return;
                }
                return;
            }
            if (closestTab == 11) {
                l0(on6.G(getMessagesController().F1().c(), "SavedDialogsTabCount", new Object[0]));
                return;
            }
            if (closestTab >= 0) {
                if (closestTab >= iArr.length || iArr[closestTab] >= 0) {
                    if (closestTab == 0) {
                        if (this.V.getPhotosVideosTypeFilter() == 1) {
                            l0(on6.G(iArr[6], "Photos", new Object[0]));
                            return;
                        } else if (this.V.getPhotosVideosTypeFilter() == 2) {
                            l0(on6.G(iArr[7], "Videos", new Object[0]));
                            return;
                        } else {
                            l0(on6.G(iArr[0], "Media", new Object[0]));
                            return;
                        }
                    }
                    if (closestTab == 1) {
                        l0(on6.G(iArr[1], "Files", new Object[0]));
                        return;
                    }
                    if (closestTab == 2) {
                        l0(on6.G(iArr[2], "Voice", new Object[0]));
                        return;
                    }
                    if (closestTab == 3) {
                        l0(on6.G(iArr[3], "Links", new Object[0]));
                        return;
                    }
                    if (closestTab == 4) {
                        l0(on6.G(iArr[4], "MusicFiles", new Object[0]));
                        return;
                    }
                    if (closestTab == 5) {
                        l0(on6.G(iArr[5], "GIFs", new Object[0]));
                        return;
                    }
                    if (closestTab == 15 && (i = iArr[8]) >= 0) {
                        l0(on6.G(i, "ProfilePollsCount", new Object[0]));
                    } else if (closestTab == 10) {
                        fo7 L0 = ep7.s1(this.currentAccount).L0(this.e);
                        l0(on6.G(L0 == null ? 0 : L0.b.size() + L0.c, "Channels", new Object[0]));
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
                str = on6.M0(2131746240, null);
            } else if (i == 1) {
                ty6 ty6Var = this.V;
                if (ty6Var != null && ty6Var.getClosestTab() != 9) {
                    z2 = false;
                }
                str = on6.M0(z2 ? 2131746240 : 2131746261, null);
            } else {
                long j = (this.f == 0 || this.e != getUserConfig().e()) ? this.e : this.f;
                if (j == 2666000) {
                    str = on6.M0(2131754237, null);
                } else if (this.f != 0 && j == getUserConfig().e()) {
                    str = on6.M0(2131747978, null);
                } else if (gl3.B(j)) {
                    TLRPC.EncryptedChat a1 = getMessagesController().a1(Integer.valueOf((int) (j & 4294967295L)));
                    TLRPC.User X1 = a1 != null ? getMessagesController().X1(Long.valueOf(a1.user_id)) : null;
                    if (X1 != null) {
                        str = gz2.m(0, X1.first_name, X1.last_name);
                    }
                    str = null;
                } else if (gl3.D(j)) {
                    TLRPC.User X12 = getMessagesController().X1(Long.valueOf(j));
                    if (X12 != null) {
                        str = X12.self ? on6.M0(2131745505, null) : gz2.m(0, X12.first_name, X12.last_name);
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
                    str = on6.M0(2131745013, null);
                }
            }
        }
        String str2 = str;
        boolean z3 = z2;
        if (TextUtils.equals(this.X, str2)) {
            return;
        }
        this.X = str2;
        z2b z2bVar = this.simpleActionBar;
        if (!z) {
            z2bVar.setTitle(str2);
            return;
        }
        z2bVar.getClass();
        i83 i83Var = i83.h;
        if (z2bVar.M()) {
            z2bVar.c.f(str2, z3, 320L, i83Var);
        } else {
            z2bVar.setTitle(str2);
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
            ty6 ty6Var = this.V;
            if (!ty6Var.p1) {
                return super.onBackPressed(z);
            }
            if (z) {
                ty6Var.E(false);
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
        getNotificationCenter().b(this, v18.G0);
        getNotificationCenter().b(this, v18.k5);
        getNotificationCenter().b(this, v18.c3);
        if (gl3.D(this.e) && this.f == 0) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.e));
            if (muc.D(X1)) {
                getMessagesController().o3(this.classGuid, X1, false);
                this.d = getMessagesController().Y1(this.e);
            }
        }
        e0b e0bVar = this.b;
        if (e0bVar == null) {
            e0bVar = new e0b(this);
            this.b = e0bVar;
        }
        e0bVar.y.add(this);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, v18.G0);
        getNotificationCenter().n(this, v18.k5);
        getNotificationCenter().n(this, v18.c3);
        hm7 hm7Var = this.U;
        if (hm7Var != null) {
            this.U = null;
            cm.f3(hm7Var);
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
