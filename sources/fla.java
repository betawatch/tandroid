// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class fla extends ly0 implements nt7 {
    public static final /* synthetic */ int P2 = 0;
    public final vg4 A1;
    public n8 A2;
    public final yka B1;
    public int B2;
    public final dla C1;
    public boolean C2;
    public final cla D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final ws3 F2;
    public final byte G1;
    public final h35 G2;
    public final gab H1;
    public final jm0 H2;
    public final Drawable I1;
    public final jm0 I2;
    public final View[] J1;
    public final jm0 J2;
    public final AnimatorSet[] K1;
    public final ks0 K2;
    public final lm6 L1;
    public final hm0 L2;
    public final HashMap M1;
    public final pm0 M2;
    public final tka N1;
    public final hm0 N2;
    public int O1;
    public boolean O2;
    public boolean P1;
    public final boolean Q1;
    public boolean R1;
    public final int S1;
    public final FrameLayout T1;
    public final LinearLayout U1;
    public final di2 V1;
    public final bw1 W1;
    public final Activity X1;
    public final boolean Y1;
    public boolean Z1;
    public final TextPaint a2;
    public TLRPC.TL_exportedMessageLink b2;
    public boolean c2;
    public boolean d2;
    public final boolean e2;
    public final String[] f2;
    public int g2;
    public final FrameLayout h1;
    public int h2;
    public final jka i1;
    public boolean i2;
    public final kka j1;
    public vka j2;
    public final bk3 k1;
    public float k2;
    public final jka l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final fx8 o1;
    public final yc9 o2;
    public final FrameLayout p1;
    public final st4 p2;
    public final gta q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public axa s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final rka u2;
    public final td9 v1;
    public ArrayList v2;
    public final gka w1;
    public TL_stories.StoryItem w2;
    public final gka x1;
    public nu5 x2;
    public final v95 y1;
    public int y2;
    public final v95 z1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fla(Context context, bw1 bw1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, hvb hvbVar) {
        super(1, hvbVar, context, true);
        byte b;
        int i;
        float f;
        gka gkaVar;
        gka gkaVar2;
        LinearLayout linearLayout;
        int i2;
        byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.F1 = strArr;
        this.J1 = new View[2];
        this.K1 = new AnimatorSet[2];
        this.L1 = new lm6();
        this.M1 = new HashMap();
        this.O1 = -1;
        final byte b4 = 0;
        this.P1 = false;
        new Paint(1);
        this.a2 = new TextPaint(1);
        String[] strArr2 = new String[2];
        this.f2 = strArr2;
        this.v2 = new ArrayList();
        byte b5 = 4;
        int i3 = 4;
        while (true) {
            b = 12;
            if (i3 >= 32) {
                i = 80;
                break;
            }
            i = (1 << i3) - 12;
            if (80 <= i) {
                break;
            } else {
                i3++;
            }
        }
        int i4 = i / 8;
        long[] jArr = new long[i4];
        Object[] objArr = new Object[i4];
        this.x2 = nu5.e;
        this.y2 = 4;
        this.z2 = true;
        this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        pl.T(getWindow());
        h35 d = this.V0.d(new aka(this, b5));
        this.G2 = d;
        if (Build.VERSION.SDK_INT < 31 || !tla.f()) {
            this.F2 = null;
            jm0 jm0Var = new jm0(d, d, d);
            jm0Var.j = this.V0;
            this.I2 = jm0Var;
            this.H2 = jm0Var;
            this.J2 = jm0Var;
        } else {
            ws3 ws3Var = new ws3(false);
            this.F2 = ws3Var;
            this.V0.a(ws3Var);
            k35 k35Var = new k35(d);
            k35Var.f = d;
            k35Var.d = ws3Var;
            k35Var.e = -2;
            k35 k35Var2 = new k35(d);
            k35Var2.f = d;
            k35Var2.d = ws3Var;
            k35Var2.e = -3;
            jm0 jm0Var2 = new jm0(k35Var, k35Var, k35Var);
            this.H2 = jm0Var2;
            jm0Var2.k = true;
            int M = rc6.e(262144) ? pl.M(8.0f) : pl.M(48.0f);
            jm0Var2.d = M;
            jm0Var2.e = M;
            jm0Var2.j = this.V0;
            jm0 jm0Var3 = new jm0(k35Var2, k35Var2, k35Var2);
            this.I2 = jm0Var3;
            jm0Var3.k = true;
            int M2 = pl.M(48.0f);
            jm0Var3.d = M2;
            jm0Var3.e = M2;
            n25 n25Var = this.V0;
            jm0Var3.j = n25Var;
            jm0 jm0Var4 = new jm0(d, d, d);
            this.J2 = jm0Var4;
            jm0Var4.j = n25Var;
        }
        this.H0 = hvbVar;
        this.Q1 = z4;
        this.X1 = pl.X(context);
        this.Y1 = z3;
        byte b6 = 3;
        if (z3) {
            this.H0 = new v73(b6);
        }
        d.a(lvb.v0(lvb.d6, this.H0));
        this.W1 = bw1Var;
        Drawable e = a10.e(context, R.drawable.sheet_shadow_round);
        this.I1 = e;
        int i5 = lvb.h5;
        this.a0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(lvb.v0(i5, this.H0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.V = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            e97 e97Var = (e97) arrayList.get(0);
            String q = uh3.q(kh7.s1(this.a).b2(e97.B0(e97Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                wx6.v(sb, kh7.s1(this.a).P2, "/", q, "/");
                sb.append(e97Var.f1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && e97Var.A2()) {
                    strArr2[0] = a10.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.E1 = arrayList;
        this.D1 = new cla(this, context);
        this.e2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.F = true;
        this.x0 = new gu(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                e97 e97Var2 = (e97) this.E1.get(i6);
                if (e97Var2.D4()) {
                    this.G1 = (byte) 3;
                } else if (e97Var2.T3()) {
                    byte b7 = e97Var2.Z3() ? (byte) 2 : (byte) 1;
                    this.G1 = b7;
                    if (b7 == 2) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        if (z) {
            this.c2 = true;
            TLRPC.TL_channels_exportMessageLink tL_channels_exportMessageLink = new TLRPC.TL_channels_exportMessageLink();
            tL_channels_exportMessageLink.id = ((e97) arrayList.get(0)).f1();
            tL_channels_exportMessageLink.channel = kh7.s1(this.a).h1(((e97) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_exportMessageLink, new cq7(this, context, (byte) 27));
        }
        rka rkaVar = new rka(this, context);
        this.u2 = rkaVar;
        this.b = rkaVar;
        rkaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.s0;
        viewGroup.setPadding(i7, 0, i7, this.x2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.h1 = frameLayout;
        frameLayout.setBackground(new ska(this));
        if (this.Y1 && this.f2[1] != null) {
            tka tkaVar = new tka(this, context);
            this.N1 = tkaVar;
            frameLayout.addView(tkaVar, j0f.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        st4 st4Var = new st4(context, this.H0);
        this.p2 = st4Var;
        lka lkaVar = new lka(this, b2);
        m7 m7Var = st4Var.r;
        m7Var.addTextChangedListener(lkaVar);
        m7Var.setHint(ag6.M0(2131745112, null));
        m7Var.setOnEditorActionListener(new s6(this, (byte) 23));
        st4Var.setCloseButtonOnClickListener(new bka(this, b4));
        frameLayout.addView(st4Var, j0f.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.q2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = lvb.j5;
        jwb.l(aVar, 5, i8, this.H0);
        jwb.l(aVar, 6, lvb.q5, this.H0);
        jwb.l(aVar, 1, lvb.z6, null);
        jwb.l(aVar, 3, lvb.u8, null);
        aVar.setActionBarMenuOnItemClick(new ku8(this, (byte) 15));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, j0f.e(-1, 58, 83));
        td9 td9Var = new td9(context, this.H0);
        this.v1 = td9Var;
        v95 v95Var = new v95(4);
        this.z1 = v95Var;
        td9Var.setLayoutManager(v95Var);
        v95Var.O = new hka(this, b3);
        td9Var.setOnScrollListener(new ika(this, b3));
        dla dlaVar = new dla(this, context);
        this.C1 = dlaVar;
        td9Var.setAdapter(dlaVar);
        int i9 = lvb.A5;
        jwb.l(td9Var, 21, i9, this.H0);
        td9Var.setVerticalScrollBarEnabled(false);
        td9Var.setHorizontalScrollBarEnabled(false);
        td9Var.setOverScrollMode(2);
        td9Var.setSelectorDrawableColor(0);
        byte b8 = 29;
        td9Var.setItemSelectorColorProvider(new zv9(b8));
        td9Var.setPadding(0, 0, 0, pl.M(48.0f));
        td9Var.setClipToPadding(false);
        byte b9 = 11;
        td9Var.i(new bs1(b9));
        td9Var.setOnItemClickListener(new hd9(this) { // from class: cka
            public final /* synthetic */ fla b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // hd9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b10 = b4;
                TLRPC.Dialog dialog2 = null;
                fla flaVar = this.b;
                switch (b10) {
                    case 0:
                        st4 st4Var2 = flaVar.p2;
                        HashMap hashMap = flaVar.M1;
                        lm6 lm6Var = flaVar.L1;
                        yka ykaVar = flaVar.B1;
                        dla dlaVar2 = flaVar.C1;
                        if (dlaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = flaVar.t2;
                            if (dialog3 != null) {
                                lm6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                flaVar.R0(2);
                                if (flaVar.C2 || flaVar.D2) {
                                    if (((TLRPC.Dialog) ykaVar.e.f(dialog3.id)) == null) {
                                        ykaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = ykaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    ykaVar.f();
                                    flaVar.r2 = false;
                                    st4Var2.r.setText("");
                                    flaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < flaVar.E0().getChildCount(); i11++) {
                                    View childAt = flaVar.E0().getChildAt(i11);
                                    if (childAt instanceof ila) {
                                        ila ilaVar = (ila) childAt;
                                        if (ilaVar.getCurrentDialog() == flaVar.t2.id) {
                                            ilaVar.d(null, false, true);
                                            ilaVar.b(true, true);
                                        }
                                    }
                                }
                                flaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = dlaVar2.E(i10);
                            if (E != null && (dialog = flaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = kh7.s1(flaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = flaVar.t2;
                                lm6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                flaVar.R0(2);
                                if (flaVar.C2 || flaVar.D2) {
                                    if (((TLRPC.Dialog) ykaVar.e.f(dialog4.id)) == null) {
                                        ykaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = ykaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    ykaVar.f();
                                    flaVar.r2 = false;
                                    st4Var2.r.setText("");
                                    flaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < flaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = flaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof ila) {
                                        ila ilaVar2 = (ila) childAt2;
                                        if (ilaVar2.getCurrentDialog() == flaVar.t2.id) {
                                            ilaVar2.d(E, B2, true);
                                            ilaVar2.b(true, true);
                                        }
                                    }
                                }
                                flaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = flaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                flaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            cla claVar = flaVar.D1;
                            fla flaVar2 = claVar.L;
                            int i14 = claVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = claVar.d.size();
                                    ArrayList arrayList5 = claVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((uka) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = claVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            tL_dialog = new TLRPC.TL_dialog();
                                            if (tLObject instanceof TLRPC.User) {
                                                tL_dialog.id = ((TLRPC.User) tLObject).id;
                                            } else if (tLObject instanceof TLRPC.Chat) {
                                                tL_dialog.id = -((TLRPC.Chat) tLObject).id;
                                            }
                                            dialog2 = tL_dialog;
                                        }
                                    }
                                }
                                if (dialog2 == null) {
                                    flaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < flaVar2.v2.size()) {
                                    TLObject tLObject2 = ((pn3) flaVar2.v2.get(i16)).a;
                                    tL_dialog = new TLRPC.TL_dialog();
                                    if (tLObject2 instanceof TLRPC.User) {
                                        tL_dialog.id = ((TLRPC.User) tLObject2).id;
                                    } else if (tLObject2 instanceof TLRPC.Chat) {
                                        tL_dialog.id = -((TLRPC.Chat) tLObject2).id;
                                    }
                                    dialog2 = tL_dialog;
                                }
                                if (dialog2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        td9Var.setVisibility(8);
        this.b.addView(td9Var, j0f.e(-1, -1, 51));
        gka gkaVar3 = new gka(this, context, this.H0, b4);
        this.w1 = gkaVar3;
        gkaVar3.setSelectorDrawableColor(0);
        gkaVar3.setItemSelectorColorProvider(new zv9(b8));
        gkaVar3.setPadding(0, 0, 0, pl.M(48.0f));
        gkaVar3.setClipToPadding(false);
        getContext();
        v95 v95Var2 = new v95(4);
        this.y1 = v95Var2;
        gkaVar3.setLayoutManager(v95Var2);
        this.K2 = new ks0(this, b9);
        v95Var2.O = new hka(this, b4);
        gkaVar3.setHorizontalScrollBarEnabled(false);
        gkaVar3.setVerticalScrollBarEnabled(false);
        gkaVar3.setOverScrollMode(2);
        gkaVar3.i(new bs1(b));
        this.b.addView(gkaVar3, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        yka ykaVar = new yka(this, context);
        this.B1 = ykaVar;
        gkaVar3.setAdapter(ykaVar);
        jwb.l(gkaVar3, 21, i9, this.H0);
        final byte b10 = 1;
        gkaVar3.setOnItemClickListener(new hd9(this) { // from class: cka
            public final /* synthetic */ fla b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // hd9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b102 = b10;
                TLRPC.Dialog dialog2 = null;
                fla flaVar = this.b;
                switch (b102) {
                    case 0:
                        st4 st4Var2 = flaVar.p2;
                        HashMap hashMap = flaVar.M1;
                        lm6 lm6Var = flaVar.L1;
                        yka ykaVar2 = flaVar.B1;
                        dla dlaVar2 = flaVar.C1;
                        if (dlaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = flaVar.t2;
                            if (dialog3 != null) {
                                lm6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                flaVar.R0(2);
                                if (flaVar.C2 || flaVar.D2) {
                                    if (((TLRPC.Dialog) ykaVar2.e.f(dialog3.id)) == null) {
                                        ykaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = ykaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    ykaVar2.f();
                                    flaVar.r2 = false;
                                    st4Var2.r.setText("");
                                    flaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < flaVar.E0().getChildCount(); i11++) {
                                    View childAt = flaVar.E0().getChildAt(i11);
                                    if (childAt instanceof ila) {
                                        ila ilaVar = (ila) childAt;
                                        if (ilaVar.getCurrentDialog() == flaVar.t2.id) {
                                            ilaVar.d(null, false, true);
                                            ilaVar.b(true, true);
                                        }
                                    }
                                }
                                flaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = dlaVar2.E(i10);
                            if (E != null && (dialog = flaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = kh7.s1(flaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = flaVar.t2;
                                lm6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                flaVar.R0(2);
                                if (flaVar.C2 || flaVar.D2) {
                                    if (((TLRPC.Dialog) ykaVar2.e.f(dialog4.id)) == null) {
                                        ykaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = ykaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    ykaVar2.f();
                                    flaVar.r2 = false;
                                    st4Var2.r.setText("");
                                    flaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < flaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = flaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof ila) {
                                        ila ilaVar2 = (ila) childAt2;
                                        if (ilaVar2.getCurrentDialog() == flaVar.t2.id) {
                                            ilaVar2.d(E, B2, true);
                                            ilaVar2.b(true, true);
                                        }
                                    }
                                }
                                flaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = flaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                flaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            cla claVar = flaVar.D1;
                            fla flaVar2 = claVar.L;
                            int i14 = claVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = claVar.d.size();
                                    ArrayList arrayList5 = claVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((uka) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = claVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            tL_dialog = new TLRPC.TL_dialog();
                                            if (tLObject instanceof TLRPC.User) {
                                                tL_dialog.id = ((TLRPC.User) tLObject).id;
                                            } else if (tLObject instanceof TLRPC.Chat) {
                                                tL_dialog.id = -((TLRPC.Chat) tLObject).id;
                                            }
                                            dialog2 = tL_dialog;
                                        }
                                    }
                                }
                                if (dialog2 == null) {
                                    flaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < flaVar2.v2.size()) {
                                    TLObject tLObject2 = ((pn3) flaVar2.v2.get(i16)).a;
                                    tL_dialog = new TLRPC.TL_dialog();
                                    if (tLObject2 instanceof TLRPC.User) {
                                        tL_dialog.id = ((TLRPC.User) tLObject2).id;
                                    } else if (tLObject2 instanceof TLRPC.Chat) {
                                        tL_dialog.id = -((TLRPC.Chat) tLObject2).id;
                                    }
                                    dialog2 = tL_dialog;
                                }
                                if (dialog2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        gkaVar3.setOnScrollListener(new ika(this, b4));
        this.V0.b(gkaVar3);
        gka gkaVar4 = new gka(this, context, this.H0, b10);
        this.x1 = gkaVar4;
        gkaVar4.setItemSelectorColorProvider(new zv9(b8));
        gkaVar4.setSelectorDrawableColor(0);
        gkaVar4.setPadding(0, 0, 0, pl.M(48.0f));
        gkaVar4.setClipToPadding(false);
        getContext();
        vg4 vg4Var = new vg4(4, 0, gkaVar4);
        this.A1 = vg4Var;
        gkaVar4.setLayoutManager(vg4Var);
        byte b11 = 1;
        vg4Var.O = new hka(this, b11);
        gkaVar4.setOnItemClickListener(new hd9(this) { // from class: cka
            public final /* synthetic */ fla b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // hd9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b102 = b3;
                TLRPC.Dialog dialog2 = null;
                fla flaVar = this.b;
                switch (b102) {
                    case 0:
                        st4 st4Var2 = flaVar.p2;
                        HashMap hashMap = flaVar.M1;
                        lm6 lm6Var = flaVar.L1;
                        yka ykaVar2 = flaVar.B1;
                        dla dlaVar2 = flaVar.C1;
                        if (dlaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = flaVar.t2;
                            if (dialog3 != null) {
                                lm6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                flaVar.R0(2);
                                if (flaVar.C2 || flaVar.D2) {
                                    if (((TLRPC.Dialog) ykaVar2.e.f(dialog3.id)) == null) {
                                        ykaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = ykaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    ykaVar2.f();
                                    flaVar.r2 = false;
                                    st4Var2.r.setText("");
                                    flaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < flaVar.E0().getChildCount(); i11++) {
                                    View childAt = flaVar.E0().getChildAt(i11);
                                    if (childAt instanceof ila) {
                                        ila ilaVar = (ila) childAt;
                                        if (ilaVar.getCurrentDialog() == flaVar.t2.id) {
                                            ilaVar.d(null, false, true);
                                            ilaVar.b(true, true);
                                        }
                                    }
                                }
                                flaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = dlaVar2.E(i10);
                            if (E != null && (dialog = flaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = kh7.s1(flaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = flaVar.t2;
                                lm6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                flaVar.R0(2);
                                if (flaVar.C2 || flaVar.D2) {
                                    if (((TLRPC.Dialog) ykaVar2.e.f(dialog4.id)) == null) {
                                        ykaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = ykaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    ykaVar2.f();
                                    flaVar.r2 = false;
                                    st4Var2.r.setText("");
                                    flaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < flaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = flaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof ila) {
                                        ila ilaVar2 = (ila) childAt2;
                                        if (ilaVar2.getCurrentDialog() == flaVar.t2.id) {
                                            ilaVar2.d(E, B2, true);
                                            ilaVar2.b(true, true);
                                        }
                                    }
                                }
                                flaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = flaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                flaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            cla claVar = flaVar.D1;
                            fla flaVar2 = claVar.L;
                            int i14 = claVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = claVar.d.size();
                                    ArrayList arrayList5 = claVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((uka) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = claVar.e.d;
                                        if (size3 < arrayList6.size()) {
                                            TLObject tLObject = (TLObject) arrayList6.get(size3);
                                            tL_dialog = new TLRPC.TL_dialog();
                                            if (tLObject instanceof TLRPC.User) {
                                                tL_dialog.id = ((TLRPC.User) tLObject).id;
                                            } else if (tLObject instanceof TLRPC.Chat) {
                                                tL_dialog.id = -((TLRPC.Chat) tLObject).id;
                                            }
                                            dialog2 = tL_dialog;
                                        }
                                    }
                                }
                                if (dialog2 == null) {
                                    flaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < flaVar2.v2.size()) {
                                    TLObject tLObject2 = ((pn3) flaVar2.v2.get(i16)).a;
                                    tL_dialog = new TLRPC.TL_dialog();
                                    if (tLObject2 instanceof TLRPC.User) {
                                        tL_dialog.id = ((TLRPC.User) tLObject2).id;
                                    } else if (tLObject2 instanceof TLRPC.Chat) {
                                        tL_dialog.id = -((TLRPC.Chat) tLObject2).id;
                                    }
                                    dialog2 = tL_dialog;
                                }
                                if (dialog2 == null) {
                                }
                            }
                        }
                        break;
                }
            }
        });
        gkaVar4.setHasFixedSize(true);
        gkaVar4.setItemAnimator(null);
        gkaVar4.setHorizontalScrollBarEnabled(false);
        gkaVar4.setVerticalScrollBarEnabled(false);
        gkaVar4.setOnScrollListener(new ika(this, b11));
        gkaVar4.i(new bs1((byte) 13));
        gkaVar4.setAdapter(this.D1);
        jwb.l(gkaVar4, 21, i9, this.H0);
        this.o2 = new yc9(gkaVar4, true);
        vn4 vn4Var = new vn4(context, this.H0);
        vn4Var.setViewType(12);
        gab gabVar = new gab(context, vn4Var, 1, this.H0);
        this.H1 = gabVar;
        gabVar.addView(vn4Var, 0);
        gabVar.setAnimateLayoutChange(true);
        gabVar.e(false, false);
        boolean z5 = this.Y1;
        ywa ywaVar = gabVar.d;
        if (z5) {
            jwb.X(ywaVar, lvb.eh, this.H0);
        }
        ywaVar.setText(ag6.M0(2131747845, null));
        gkaVar4.setEmptyView(gabVar);
        gkaVar4.setHideIfEmpty(false);
        gkaVar4.X1 = true;
        gkaVar4.Y1 = false;
        this.b.addView(gabVar, j0f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(gkaVar4, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        fx8 fx8Var = new fx8((byte) 5, context, this);
        this.o1 = fx8Var;
        this.b.addView(fx8Var, j0f.e(-1, rt7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, pl.g1(), 51);
        layoutParams.topMargin = pl.M((!this.Y1 || this.f2[1] == null) ? 58.0f : 111.0f);
        this.J1[0] = new View(context);
        View view = this.J1[0];
        int i10 = lvb.V5;
        jwb.h(i10, this.H0, view);
        this.J1[0].setAlpha(0.0f);
        this.J1[0].setTag(1);
        this.b.addView(this.J1[0], layoutParams);
        this.b.addView(frameLayout, j0f.e(-1, (!this.Y1 || this.f2[1] == null) ? 58 : rt7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, pl.g1(), 83);
        layoutParams2.bottomMargin = pl.M(48.0f);
        this.J1[1] = new View(context);
        jwb.h(i10, this.H0, this.J1[1]);
        this.J1[1].setLayoutParams(layoutParams2);
        if (this.e2 || this.f2[0] != null) {
            f = 4.0f;
            if (this.Y1) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.m1 = frameLayout2;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.p1 = frameLayout3;
                frameLayout2.addView(frameLayout3, j0f.d(-1, -1.0f, rt7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, j0f.e(-1, -1, rt7.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                x6f.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new zja(this, (byte) 4));
                gta gtaVar = new gta(context);
                this.q1 = gtaVar;
                gtaVar.setTextSize(15);
                jwb.W(gtaVar, lvb.Kl, this.H0);
                gtaVar.setEllipsizeByGradient(true);
                Q0();
                linearLayout3.addView(gtaVar, j0f.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                jwb.X(textView, lvb.G6, this.H0);
                textView.setText(ag6.M0(2131751724, null).toUpperCase());
                textView.setPadding(pl.M(9.0f), 0, pl.M(9.0f), 0);
                textView.setTypeface(pl.o());
                textView.setGravity(17);
                int i11 = lvb.i6;
                fg0 Y = lvb.Y(lvb.v0(i11, this.H0), 4, 4);
                fwb M3 = jwb.M(i11);
                hvb hvbVar2 = this.H0;
                textView.setBackground(Y);
                gkaVar2 = gkaVar4;
                jwb.j(textView, Y, null, M3, hvbVar2);
                linearLayout3.addView(textView, j0f.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new zja(this, (byte) 5));
                x6f.a(textView);
                this.b.addView(frameLayout2, j0f.e(-1, 58, 83));
                ArrayList arrayList2 = this.E1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((e97) this.E1.get(0)).k != null && ((e97) this.E1.get(0)).k.forwards > 0) {
                    final e97 e97Var3 = (e97) this.E1.get(0);
                    if (ne2.N(kh7.s1(this.a).M0(Long.valueOf(-e97.B0(e97Var3.k)))) && !e97.m3(e97Var3.k)) {
                        final byte b12 = 0;
                        linearLayout = io9.i(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: fka
                            public final /* synthetic */ fla b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b13 = b12;
                                e97 e97Var4 = e97Var3;
                                fla flaVar = this.b;
                                switch (b13) {
                                    case 0:
                                        e eVar = flaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            flaVar.dismiss();
                                            eVar.presentFragment(new nb7(e97Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = flaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            flaVar.dismiss();
                                            eVar2.presentFragment(new nb7(e97Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(pl.M(8.0f), pl.M(4.0f), pl.M(8.0f), pl.M(4.0f));
                        fg0 Y2 = lvb.Y(lvb.v0(i11, this.H0), 6, 6);
                        fwb M4 = jwb.M(i11);
                        hvb hvbVar3 = this.H0;
                        linearLayout.setBackground(Y2);
                        jwb.j(linearLayout, Y2, null, M4, hvbVar3);
                        x6f.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = lvb.Ml;
                        jwb.s(imageView, i12, this.H0, PorterDuff.Mode.SRC_IN);
                        gkaVar = gkaVar3;
                        linearLayout.addView(imageView, j0f.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        jwb.X(textView2, i12, this.H0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(ag6.E(e97Var3.k.forwards, ','));
                        linearLayout.addView(textView2, j0f.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, j0f.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, j0f.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                gkaVar = gkaVar3;
                linearLayout = null;
                i2 = 11;
                linearLayout2.addView(linearLayout3, j0f.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                gkaVar = gkaVar3;
                gkaVar2 = gkaVar4;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.m1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.p1 = frameLayout5;
                frameLayout4.addView(frameLayout5, j0f.d(-1, -1.0f, rt7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = lvb.i6;
                fg0 Y3 = lvb.Y(lvb.v0(i13, this.H0), 20, 20);
                fwb M5 = jwb.M(i13);
                hvb hvbVar4 = this.H0;
                textView3.setBackground(Y3);
                jwb.j(textView3, Y3, null, M5, hvbVar4);
                jwb.X(textView3, this.Y1 ? lvb.gh : lvb.n5, this.H0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
                textView3.setTypeface(pl.o());
                textView3.setGravity(17);
                if (!this.Y1 || this.f2[1] == null) {
                    textView3.setText(ag6.M0(2131751719, null).toUpperCase());
                } else {
                    textView3.setText(ag6.M0(2131742980, null).toUpperCase());
                }
                textView3.setOnClickListener(new zja(this, (byte) 6));
                frameLayout5.addView(textView3, j0f.e(-1, -1, rt7.D1));
                this.b.addView(frameLayout4, j0f.e(-1, 58, 87));
                ArrayList arrayList3 = this.E1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((e97) this.E1.get(0)).k != null && ((e97) this.E1.get(0)).k.forwards > 0) {
                    final e97 e97Var4 = (e97) this.E1.get(0);
                    if (ne2.N(kh7.s1(this.a).M0(Long.valueOf(-e97.B0(e97Var4.k)))) && !e97.m3(e97Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.t1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        fg0 Y4 = lvb.Y(lvb.v0(this.Y1 ? lvb.Vg : i13, this.H0), 20, 20);
                        fwb M6 = jwb.M(this.Y1 ? lvb.Vg : i13);
                        hvb hvbVar5 = this.H0;
                        linearLayout4.setBackground(Y4);
                        jwb.j(linearLayout4, Y4, null, M6, hvbVar5);
                        frameLayout5.addView(linearLayout4, j0f.e(-2, -1, 21));
                        final byte b13 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: fka
                            public final /* synthetic */ fla b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b132 = b13;
                                e97 e97Var42 = e97Var4;
                                fla flaVar = this.b;
                                switch (b132) {
                                    case 0:
                                        e eVar = flaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            flaVar.dismiss();
                                            eVar.presentFragment(new nb7(e97Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = flaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            flaVar.dismiss();
                                            eVar2.presentFragment(new nb7(e97Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        jwb.s(imageView2, this.Y1 ? lvb.gh : lvb.n5, this.H0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, j0f.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(e97Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        jwb.X(textView4, this.Y1 ? lvb.gh : lvb.n5, this.H0);
                        textView4.setGravity(16);
                        textView4.setTypeface(pl.o());
                        linearLayout4.addView(textView4, j0f.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.J1[1].setAlpha(0.0f);
            gkaVar = gkaVar3;
            gkaVar2 = gkaVar4;
            f = 4.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.r1 = frameLayout6;
        this.b.addView(frameLayout6, j0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.p1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.s1 = frameLayout7;
        this.b.addView(frameLayout7, j0f.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        jka jkaVar = new jka(this, context, (byte) 0);
        this.i1 = jkaVar;
        jkaVar.setWillNotDraw(false);
        jkaVar.setAlpha(0.0f);
        jkaVar.setVisibility(4);
        this.b.addView(jkaVar, j0f.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        jkaVar.setOnTouchListener(new d12((byte) 24));
        cy0 cy0Var = this.c;
        boolean z6 = pl.B(lvb.v0(lvb.h5, this.H0)) > 0.721f;
        this.O2 = z6;
        pl.l3(cy0Var, z6);
        kka kkaVar = new kka(this, context, rkaVar, this.H0);
        this.j1 = kkaVar;
        kkaVar.K = true;
        if (this.Y1) {
            bw3 editText = kkaVar.getEditText();
            int i14 = lvb.eh;
            editText.setTextColor(lvb.v0(i14, this.H0));
            kkaVar.getEditText().setCursorColor(lvb.v0(i14, this.H0));
        }
        kkaVar.setHint(ag6.M0(2131745134, null));
        kkaVar.v();
        kkaVar.setPadding(0, 0, pl.M(84.0f), 0);
        jkaVar.addView(kkaVar, j0f.e(-1, -2, 51));
        jkaVar.setClipChildren(false);
        jkaVar.setClipToPadding(false);
        kkaVar.setClipChildren(false);
        kkaVar.getEditText().addTextChangedListener(new lka(this, (byte) 0));
        jka jkaVar2 = new jka(this, context, (byte) 1);
        this.l1 = jkaVar2;
        jkaVar2.setFocusable(true);
        jkaVar2.setFocusableInTouchMode(true);
        jkaVar2.setVisibility(4);
        jkaVar2.setScaleX(0.2f);
        jkaVar2.setScaleY(0.2f);
        jkaVar2.setAlpha(0.0f);
        this.b.addView(jkaVar2, j0f.e(rt7.u1, 50, 85));
        bk3 bk3Var = new bk3(this, context, this.H0);
        this.k1 = bk3Var;
        int M7 = pl.M(52.0f);
        int M8 = pl.M(38.0f);
        bk3Var.L = M7;
        bk3Var.M = M8;
        float M9 = pl.M(1.0f);
        float M10 = pl.M(6.0f);
        bk3Var.P = M9;
        bk3Var.Q = M10;
        bk3Var.t0 = true;
        jkaVar2.addView(bk3Var, j0f.g());
        bk3Var.setOnClickListener(new zja(this, (byte) 0));
        bk3Var.setOnLongClickListener(new mt(this, (byte) 16));
        this.a2.setTextSize(pl.M(12.0f));
        this.a2.setTypeface(pl.o());
        if (num != null) {
            this.S1 = num.intValue();
            FrameLayout frameLayout8 = new FrameLayout(context);
            this.T1 = frameLayout8;
            LinearLayout linearLayout5 = new LinearLayout(context);
            this.U1 = linearLayout5;
            linearLayout5.setPadding(pl.M(12.0f), pl.M(f), pl.M(12.0f), pl.M(f));
            linearLayout5.setClipToPadding(false);
            linearLayout5.setOrientation(0);
            int i15 = lvb.i6;
            fg0 Y5 = lvb.Y(lvb.v0(i15, this.H0), 6, 6);
            fwb M11 = jwb.M(i15);
            hvb hvbVar6 = this.H0;
            linearLayout5.setBackground(Y5);
            jwb.j(linearLayout5, Y5, null, M11, hvbVar6);
            di2 di2Var = new di2(24, this.H0, context);
            this.V1 = di2Var;
            di2Var.b(lvb.h7, lvb.j7, lvb.k7);
            di2Var.setDrawUnchecked(true);
            di2Var.a(false, false);
            di2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(di2Var, j0f.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            jwb.X(textView5, i8, this.H0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(ag6.Z(2131743174, pl.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, j0f.t(-2, -2, 16, 9, 0, 0, 0));
            x6f.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new zja(this, (byte) 1));
            frameLayout8.addView(linearLayout5, j0f.e(-2, -2, 17));
            if (this.m1 == null) {
                View view2 = new View(context);
                jwb.h(lvb.d7, this.H0, view2);
                frameLayout8.addView(view2, j0f.a(-1.0f, this.Y1 ? 0.66f : 1.0f / pl.p, 55));
            }
            this.b.addView(frameLayout8, j0f.e(-1, 58, 83));
            if (this.m1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        pm0 pm0Var = new pm0(this.J2.b(fx8Var, null));
        this.M2 = pm0Var;
        if (tla.f()) {
            rc6.e(262144);
        }
        pm0Var.b(pl.M(72.0f), true);
        hm0 b14 = this.I2.b(this.u2, x1e.f(this.H0));
        this.L2 = b14;
        b14.U = true;
        b14.t(pl.M(29.0f), pl.M(29.0f), 0.0f, 0.0f);
        b14.v(pl.M(32.0f));
        b14.S.g = 0.4f;
        b14.o();
        hm0 b15 = this.H2.b(jkaVar, x1e.f(this.H0));
        this.N2 = b15;
        b15.s(pl.M(22.0f));
        b15.r(pl.M(9.0f));
        jkaVar.setPadding(pl.M(9.0f), pl.M(7.0f), pl.M(9.0f), pl.M(7.0f));
        FrameLayout frameLayout9 = this.p1;
        if (frameLayout9 != null) {
            hm0 b16 = this.H2.b(frameLayout9, x1e.f(this.H0));
            b16.r(pl.M(9.0f));
            b16.s(pl.M(22.0f));
            this.p1.setBackground(b16);
            this.p1.setPadding(pl.M(9.0f), pl.M(9.0f), pl.M(9.0f), pl.M(9.0f));
        }
        FrameLayout frameLayout10 = this.T1;
        if (frameLayout10 != null) {
            hm0 b17 = this.H2.b(frameLayout10, x1e.f(this.H0));
            b17.r(pl.M(9.0f));
            b17.s(pl.M(22.0f));
            this.T1.setBackground(b17);
            this.T1.setPadding(pl.M(9.0f), pl.M(9.0f), pl.M(9.0f), pl.M(9.0f));
        }
        R0(0);
        rl3.x4(k5.a(this.a));
        if (ykaVar.d.isEmpty()) {
            rt7.f(this.a).b(this, rt7.r);
        }
        int i16 = this.a;
        byte b18 = 0;
        ak7.a0(i16).a.b(new ot(i16, (int) b18, (Object) new mka(this), (byte) 6));
        sw6.d0(this.a).P0(true);
        this.V0.i(this.b);
        this.V0.a = new aka(this, b18);
        pl.S3(1.0f, gkaVar, true, false);
        pl.S3(1.0f, gkaVar2, false, false);
        cy0 cy0Var2 = this.c;
        aka akaVar = new aka(this, (byte) 1);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(cy0Var2, akaVar);
    }

    public static fla B0(Context context, e97 e97Var, String str, boolean z, String str2) {
        return new fla(context, e97Var != null ? tg4.u(e97Var) : null, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, hvb hvbVar) {
        int v0 = lvb.v0(i, hvbVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            jwb.R(childAt, lvb.Y(v0, i4, i3), null, jwb.M(i), hvbVar);
            i2++;
        }
    }

    public final void A0() {
        boolean z = false;
        if (this.b2 == null && this.f2[0] == null) {
            return;
        }
        try {
            ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", D0()));
            vka vkaVar = this.j2;
            if ((vkaVar == null || !vkaVar.E()) && (this.X1 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.X1).H0(new l84((byte) 7, z));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final int C0() {
        gka gkaVar = this.w1;
        if (gkaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = gkaVar.getChildAt(0);
        dd9 dd9Var = (dd9) gkaVar.H(childAt);
        if (dd9Var == null) {
            return -1000;
        }
        int paddingTop = gkaVar.getPaddingTop();
        if (dd9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String D0() {
        String str;
        String[] strArr = this.f2;
        tka tkaVar = this.N1;
        if (tkaVar != null) {
            str = strArr[tkaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
            String str2 = tL_exportedMessageLink != null ? tL_exportedMessageLink.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        di2 di2Var = this.V1;
        if (di2Var != null && di2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", pl.o0(this.S1)).build().toString();
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    @Override // ly0
    public void E() {
        super.E();
        kka kkaVar = this.j1;
        if (kkaVar != null) {
            kkaVar.q();
        }
    }

    public final td9 E0() {
        return (this.C2 || this.D2) ? this.x1 : this.w1;
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        td9 td9Var = this.v1;
        td9Var.setPivotX(width);
        td9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        td9Var.setScaleX(f3);
        td9Var.setScaleY(f3);
        td9Var.setAlpha(f);
        td9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        st4 st4Var = this.p2;
        st4Var.setPivotX(st4Var.getWidth() / 2.0f);
        st4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        st4Var.setScaleX(f6);
        st4Var.setScaleY(f6);
        st4Var.setAlpha(f5);
        a aVar = this.q2;
        aVar.getBackButton().setTranslationX((-pl.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(pl.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(pl.M(16.0f) * f5);
        aVar.setAlpha(f);
        td9Var.getLocationInWindow(iArr);
        float interpolation = j63.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof ila) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < td9Var.getChildCount(); i2++) {
            View childAt2 = td9Var.getChildAt(i2);
            if (childAt2 instanceof ola) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((td9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
            }
        }
        this.b.requestLayout();
        E0.invalidate();
    }

    public final void I0(boolean z) {
        byte b = 0;
        View[] viewArr = this.J1;
        if (z) {
            if (viewArr[0].getTag() == null) {
                return;
            }
        } else if (viewArr[0].getTag() != null) {
            return;
        }
        viewArr[0].setTag(z ? null : 1);
        if (z) {
            viewArr[0].setVisibility(0);
        }
        AnimatorSet[] animatorSetArr = this.K1;
        AnimatorSet animatorSet = animatorSetArr[0];
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSetArr[0] = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(viewArr[0], (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        animatorSetArr[0].setDuration(150L);
        animatorSetArr[0].addListener(new pka(this, z, b));
        animatorSetArr[0].start();
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        bla blaVar;
        if (dialog instanceof xka) {
            H0(view);
            return;
        }
        if (((view instanceof ila) && ((ila) view).G) || ((view instanceof t19) && ((t19) view).p0)) {
            N0(dialog.id, view);
            return;
        }
        td9 td9Var = this.v1;
        if (td9Var.getVisibility() != 8 || (activity = this.X1) == null) {
            return;
        }
        boolean y = uh3.y(dialog.id);
        byte b = this.G1;
        if (y) {
            TLRPC.Chat M0 = kh7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if (ne2.T(M0) && !M0.megagroup) {
                TLRPC.Chat M02 = kh7.s1(this.a).M0(Long.valueOf(-dialog.id));
                if ((!ne2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M03 = ag6.M0(2131745268, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M03;
                    if (b == 3) {
                        if (ne2.P(10, M0)) {
                            qdVar.U = ag6.M0(2131751041, null);
                        } else {
                            qdVar.U = ag6.M0(2131751042, null);
                        }
                    } else if (b != 2) {
                        qdVar.U = ag6.M0(2131752406, null);
                    } else if (this.e2) {
                        qdVar.U = ag6.M0(2131746261, null);
                    } else if (ne2.P(10, M0)) {
                        qdVar.U = ag6.M0(2131751049, null);
                    } else {
                        qdVar.U = ag6.M0(2131751050, null);
                    }
                    xq8.y(null, 2131747505, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (uh3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M04 = ag6.M0(2131745268, null);
            qd qdVar2 = alertDialog$Builder2.a;
            qdVar2.S = M04;
            if (b == 3) {
                qdVar2.U = ag6.M0(2131743684, null);
            } else if (b != 0) {
                qdVar2.U = ag6.M0(2131746850, null);
            } else {
                qdVar2.U = ag6.M0(2131748850, null);
            }
            xq8.y(null, 2131747505, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        lm6 lm6Var = this.L1;
        if (lm6Var.h(j) >= 0) {
            lm6Var.l(dialog.id);
            this.M1.remove(dialog);
            if (view instanceof t19) {
                ((t19) view).w(false, true);
            } else if (view instanceof ila) {
                ((ila) view).b(false, true);
            }
            R0(1);
        } else {
            TLRPC.User X1 = kh7.s1(this.a).X1(Long.valueOf(dialog.id));
            TLRPC.Chat M05 = kh7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if ((bjc.w(X1) && (((l = kh7.s1(this.a).j4.l(-X1.id)) != null && !l.isEmpty()) || !kh7.s1(this.a).j4.e(-X1.id))) || (uh3.y(dialog.id) && (ne2.c0(M05) || (ne2.p0(M05) && ne2.A(this.a, M05, 24))))) {
                this.t2 = dialog;
                this.z1.g1(0, this.g2 - td9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                nka nkaVar = new nka(this, dialog, atomicReference, view);
                atomicReference.set(new bw8((Object) this, (Object) atomicReference, (Object) nkaVar, (Object) dialog, (byte) 25));
                rt7 f = rt7.f(this.a);
                int i = rt7.v5;
                f.a(nkaVar, i);
                ArrayList l2 = kh7.s1(this.a).j4.l(-dialog.id);
                int i2 = this.a;
                if (l2 != null) {
                    nkaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    kh7.s1(i2).j4.o(-dialog.id);
                    pl.f3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            lm6Var.k(dialog.id, dialog);
            if (view instanceof t19) {
                ((t19) view).w(true, true);
            } else if (view instanceof ila) {
                ((ila) view).b(true, true);
            }
            R0(2);
            long j2 = nic.h(this.a).n;
            if (this.C2) {
                yka ykaVar = this.B1;
                lm6 lm6Var2 = ykaVar.e;
                ArrayList arrayList = ykaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) lm6Var2.f(dialog.id);
                if (dialog2 == null) {
                    ykaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                ykaVar.f();
                this.r2 = false;
                st4 st4Var = this.p2;
                st4Var.r.setText("");
                y0(false);
                pl.v1(st4Var.r);
            }
        }
        cla claVar = this.D1;
        if (claVar == null || (blaVar = claVar.I) == null) {
            return;
        }
        blaVar.m(0, blaVar.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v32 */
    public final void K0(final boolean z) {
        int i;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            lm6 lm6Var = this.L1;
            int m = lm6Var.m();
            jka jkaVar = this.i1;
            kka kkaVar = this.j1;
            if (i3 >= m) {
                Editable text = kkaVar.getText();
                iw3 iw3Var = kkaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = sw6.d0(this.a).Y(charSequenceArr, true, true);
                di2 di2Var = this.V1;
                int i4 = (di2Var == null || !di2Var.a.q) ? -1 : this.S1;
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i = 0;
                    while (i2 < lm6Var.m()) {
                        long j = lm6Var.j(i2);
                        long M1 = kh7.s1(this.a).M1(j);
                        if (M1 <= 0) {
                            M1 = uh3.j(kh7.s1(this.a).P2(j));
                        }
                        if (jkaVar.getTag() != null && iw3Var.length() > 0 && M1 > 0) {
                            i++;
                        }
                        if (M1 > 0) {
                            i++;
                        }
                        if (M1 > 0 && !arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                        }
                        i2++;
                    }
                } else {
                    tka tkaVar = this.N1;
                    ?? r9 = tkaVar != null ? tkaVar.e : 0;
                    if (this.w2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < lm6Var.m()) {
                            long j2 = lm6Var.j(i5);
                            long M12 = kh7.s1(this.a).M1(j2);
                            if (M12 <= 0) {
                                M12 = uh3.j(kh7.s1(this.a).P2(j2));
                            }
                            int i7 = i2;
                            if (this.w2 != null && jkaVar.getTag() != null && iw3Var.length() > 0 && charSequenceArr[i7] != null && M12 > 0) {
                                i6++;
                            }
                            if (M12 > 0) {
                                i6++;
                            }
                            if (M12 > 0 && !arrayList.contains(Long.valueOf(j2))) {
                                arrayList.add(Long.valueOf(j2));
                            }
                            i5++;
                            i2 = i7;
                        }
                        i = i6;
                    } else {
                        int i8 = 0;
                        if (this.F1[r9] != null) {
                            for (int i9 = 0; i9 < lm6Var.m(); i9++) {
                                long j3 = lm6Var.j(i9);
                                long M13 = kh7.s1(this.a).M1(j3);
                                if (M13 <= 0) {
                                    M13 = uh3.j(kh7.s1(this.a).P2(j3));
                                }
                                if (jkaVar.getTag() != null && iw3Var.length() > 0 && M13 > 0) {
                                    i8++;
                                }
                                if (M13 > 0) {
                                    i8++;
                                }
                                if (M13 > 0 && !arrayList.contains(Long.valueOf(j3))) {
                                    arrayList.add(Long.valueOf(j3));
                                }
                            }
                        }
                        i = i8;
                    }
                }
                final int i10 = i4;
                rj.Z(this.a, arrayList, i, new fkc() { // from class: eka
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [hvb] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // fkc
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        e97 e97Var;
                        kka kkaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        e97 e97Var2;
                        iea b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        e97 e97Var3;
                        e97 e97Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        fla flaVar = fla.this;
                        String[] strArr2 = flaVar.F1;
                        jka jkaVar2 = flaVar.i1;
                        kka kkaVar3 = flaVar.j1;
                        HashMap hashMap3 = flaVar.M1;
                        Long l3 = 0L;
                        lm6 lm6Var2 = flaVar.L1;
                        ArrayList arrayList4 = flaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= lm6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = lm6Var2.j(i15);
                                boolean B2 = kh7.s1(flaVar.a).B2(j7);
                                jka jkaVar3 = jkaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(lm6Var2.f(j7));
                                if (tL_forumTopic2 == null || !B2) {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = uh3.n(tL_forumTopic2.from_id);
                                }
                                if (tL_forumTopic2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    e97Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    e97Var3 = new e97(flaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (e97Var3 != null) {
                                    e97Var3.p = true;
                                }
                                if (jkaVar3.getTag() == null || kkaVar3.a.length() <= 0) {
                                    e97Var4 = e97Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    e97Var4 = e97Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    iea b2 = iea.b(charSequence == null ? null : charSequence.toString(), j7, e97Var4, e97Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.Q = l5 == null ? 0L : l5.longValue();
                                    b2.R = j6;
                                    kea.B(flaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = kea.B(flaVar.a).p0(flaVar.E1, j7, !flaVar.z2, false, z10, 0, 0, e97Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (lm6Var2.m() == 1) {
                                    rj.q0(p0, r11, flaVar.W1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                jkaVar2 = jkaVar3;
                                z7 = z9;
                                l3 = l2;
                                arrayList4 = arrayList2;
                                charSequenceArr3 = charSequenceArr2;
                            }
                            int size = arrayList6.size();
                            int i16 = 0;
                            while (i16 < size) {
                                Object obj2 = arrayList6.get(i16);
                                i16++;
                                long longValue2 = ((Long) obj2).longValue();
                                TLRPC.Dialog dialog = (TLRPC.Dialog) lm6Var2.f(longValue2);
                                lm6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!lm6Var2.i()) {
                                flaVar.G0(lm6Var2, arrayList2.size(), lm6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(lm6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            tka tkaVar2 = flaVar.N1;
                            ?? r12 = tkaVar2 != null ? tkaVar2.e : 0;
                            if (flaVar.w2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < lm6Var2.m()) {
                                    long j8 = lm6Var2.j(i17);
                                    boolean B22 = kh7.s1(flaVar.a).B2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(lm6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !B22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = uh3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || B22) {
                                        i13 = i17;
                                        l = l6;
                                        e97Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        e97Var2 = new e97(flaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (flaVar.w2 != null) {
                                        if (jkaVar2.getTag() != null && kkaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            e97 e97Var5 = e97Var2;
                                            e97Var2 = e97Var5;
                                            kea.B(flaVar.a).q0(iea.b(charSequenceArr3[0].toString(), j8, null, e97Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = iea.b(null, j8, e97Var2, e97Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = flaVar.w2;
                                    } else if (jkaVar2.getTag() == null || kkaVar3.a.length() <= 0) {
                                        b = iea.b(strArr[r12], j8, e97Var2, e97Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = iea.b(charSequence2 == null ? null : charSequence2.toString(), j8, e97Var2, e97Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.Q = l == null ? 0L : l.longValue();
                                    b.R = j5;
                                    kea.B(flaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < lm6Var2.m()) {
                                    long j9 = lm6Var2.j(i18);
                                    boolean B23 = kh7.s1(flaVar.a).B2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(lm6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !B23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = uh3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || B23) {
                                        z3 = z14;
                                        c = 0;
                                        e97Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        e97Var = new e97(flaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (jkaVar2.getTag() == null || kkaVar3.a.length() <= 0) {
                                        kkaVar2 = kkaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        iea b3 = iea.b(charSequence3 == null ? null : charSequence3.toString(), j9, e97Var, e97Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            kkaVar2 = kkaVar3;
                                            longValue = 0;
                                        } else {
                                            kkaVar2 = kkaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.Q = longValue;
                                        b3.R = j4;
                                        kea.B(flaVar.a).q0(b3);
                                    }
                                    e97 e97Var6 = e97Var;
                                    iea b4 = iea.b(strArr2[r12], j9, e97Var6, e97Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.Q = l7 == null ? 0L : l7.longValue();
                                    b4.R = j4;
                                    kea.B(flaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    kkaVar3 = kkaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                flaVar.G0(lm6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(lm6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            flaVar.G0(lm6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(lm6Var2.n(i11)), !z2);
                        }
                        vka vkaVar = flaVar.j2;
                        if (vkaVar != null) {
                            vkaVar.o();
                        }
                        flaVar.dismiss();
                    }
                });
                return;
            }
            if (rj.h(getContext(), this.a, lm6Var.j(i3), jkaVar.getTag() != null && kkaVar.a.length() > 0)) {
                return;
            } else {
                i3++;
            }
        }
    }

    @Override // ly0
    public final int L() {
        return this.b.getMeasuredHeight() - this.O1;
    }

    public final void M0(boolean z) {
        jka jkaVar = this.i1;
        byte b = 1;
        if (z == (jkaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.u1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        jkaVar.setTag(z ? 1 : null);
        kka kkaVar = this.j1;
        if (kkaVar.getEditText().isFocused()) {
            pl.v1(kkaVar.getEditText());
        }
        kkaVar.m(true);
        FrameLayout frameLayout = this.T1;
        jka jkaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            jkaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            jkaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = zoc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = zoc.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.u1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(jkaVar, (Property<jka, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(jkaVar2, (Property<jka, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(jkaVar2, (Property<jka, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(jkaVar2, (Property<jka, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            arrayList.add(ObjectAnimator.ofFloat(this.J1[1], (Property<View, Float>) property, z ? 1.0f : 0.0f));
        }
        FrameLayout frameLayout3 = this.p1;
        if (frameLayout3 != null) {
            Property property2 = View.TRANSLATION_Y;
            if (this.Y1 && z) {
                f = pl.M(this.U1 != null ? 5.0f : 16.0f);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property2, f));
        }
        this.u1.playTogether(arrayList);
        this.u1.setInterpolator(new DecelerateInterpolator());
        this.u1.setDuration(180L);
        this.u1.addListener(new pka(this, z, b));
        this.u1.start();
    }

    public final void N0(long j, View view) {
        int i = -this.y2;
        this.y2 = i;
        pl.C3(i, view, null);
        wx0.E.a();
        String r = j >= 0 ? bjc.r(kh7.s1(this.a).X1(Long.valueOf(j))) : "";
        boolean N3 = kh7.s1(this.a).N3();
        hvb hvbVar = this.H0;
        byte b = 1;
        FrameLayout frameLayout = this.r1;
        (N3 ? new c41(frameLayout, hvbVar).Q(R.raw.star_premium_2, 36, pl.U2(ag6.a0(null, null, 2131743356, r))) : new c41(frameLayout, hvbVar).K(R.raw.star_premium_2, pl.U2(ag6.a0(null, null, 2131743356, r)), ag6.M0(2131743355, null), new bka(this, b))).j();
    }

    public final void O0() {
        hb hbVar;
        jka jkaVar = this.i1;
        if (jkaVar == null) {
            return;
        }
        kka kkaVar = this.j1;
        if (kkaVar == null || !kkaVar.o()) {
            rka rkaVar = this.u2;
            if (rkaVar != null && (hbVar = rkaVar.I) != null && !hbVar.f) {
                Typeface typeface = pl.a;
            }
        } else {
            kkaVar.getEmojiPaddingShown();
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.T1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + pl.M(48.0f);
        }
        FrameLayout frameLayout2 = this.m1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        jkaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void P0() {
        if (this.i2) {
            return;
        }
        boolean z = this.C2;
        gka gkaVar = this.w1;
        gka gkaVar2 = this.x1;
        gka gkaVar3 = z ? gkaVar2 : gkaVar;
        if (gkaVar3.getChildCount() > 0) {
            View childAt = gkaVar3.getChildAt(0);
            for (int i = 0; i < gkaVar3.getChildCount(); i++) {
                if (gkaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = gkaVar3.getChildAt(i);
                }
            }
            dd9 dd9Var = (dd9) gkaVar3.H(childAt);
            int top = childAt.getTop() - pl.M(8.0f);
            int i2 = (top <= 0 || dd9Var == null || dd9Var.b() != 0) ? 0 : top;
            if (top < 0 || dd9Var == null || dd9Var.b() != 0) {
                this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                I0(true);
                top = i2;
            } else {
                this.B2 = childAt.getTop();
                I0(false);
            }
            td9 td9Var = this.v1;
            if (td9Var.getVisibility() == 0) {
                if (td9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = td9Var.getChildAt(0);
                for (int i3 = 0; i3 < td9Var.getChildCount(); i3++) {
                    if (td9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = td9Var.getChildAt(i3);
                    }
                }
                dd9 dd9Var2 = (dd9) td9Var.H(childAt2);
                int top2 = childAt2.getTop() - pl.M(8.0f);
                int i4 = (top2 <= 0 || dd9Var2 == null || dd9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || dd9Var2 == null || dd9Var2.b() != 0) {
                    this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    I0(true);
                    top2 = i4;
                } else {
                    this.B2 = childAt2.getTop();
                    I0(false);
                }
                top = pl.W1(td9Var.getAlpha(), top, top2);
            }
            int i5 = this.g2;
            if (i5 != top) {
                this.h2 = i5;
                float f = top;
                int i6 = (int) (this.k2 + f);
                this.g2 = i6;
                gkaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.k2 + f);
                this.g2 = i7;
                gkaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.k2);
                this.g2 = i8;
                td9Var.setTopGlowOffset(i8);
                this.h1.setTranslationY(this.g2 + this.k2);
                this.H1.setTranslationY(this.g2 + this.k2);
                this.b.invalidate();
            }
        }
    }

    public final void Q0() {
        gta gtaVar = this.q1;
        if (gtaVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            gtaVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        lm6 lm6Var = this.L1;
        if (lm6Var.m() == 0) {
            M0(false);
            return;
        }
        ArrayList arrayList = this.E1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.i1.getTag();
        kka kkaVar = this.j1;
        if (tag != null && kkaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < lm6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) lm6Var.n(i2)).id;
            long M1 = kh7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = uh3.j(kh7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, lm6Var.m());
        boolean z = i != 0;
        bk3 bk3Var = this.k1;
        bk3Var.g(max, z);
        bk3Var.i(size, j, i != 0);
        M0(true);
        kkaVar.setPadding(0, 0, Math.max(pl.M(84.0f), bk3Var.l()), 0);
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.r;
        if (i == i3) {
            yka ykaVar = this.B1;
            if (ykaVar != null) {
                ykaVar.E();
            }
            rt7.f(this.a).n(this, i3);
        }
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        kka kkaVar = this.j1;
        if (kkaVar != null) {
            pl.v1(kkaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        rt7.f(this.a).n(this, rt7.r);
    }

    @Override // ly0
    public final void l0() {
        try {
            super.l0();
            h35 h35Var = this.G2;
            if (h35Var != null) {
                h35Var.a(lvb.v0(lvb.d6, this.H0));
            }
            cy0 cy0Var = this.c;
            if (cy0Var != null) {
                boolean z = pl.B(lvb.v0(lvb.h5, this.H0)) > 0.721f;
                if (z != this.O2) {
                    this.O2 = z;
                    pl.l3(cy0Var, z);
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // ly0, android.app.Dialog
    public final void onBackPressed() {
        if (this.t2 != null) {
            z0();
            return;
        }
        kka kkaVar = this.j1;
        if (kkaVar == null || !kkaVar.e) {
            super.onBackPressed();
        } else {
            kkaVar.m(true);
        }
    }

    public final void y0(boolean z) {
        st4 st4Var = this.p2;
        m7 m7Var = st4Var.r;
        m7 m7Var2 = st4Var.r;
        boolean isEmpty = TextUtils.isEmpty(m7Var.getText());
        gka gkaVar = this.w1;
        gka gkaVar2 = this.x1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && m7Var2.hasFocus()) || this.D2)) {
            this.r2 = true;
            if (this.t2 == null) {
                pl.V3(gkaVar, false, 0.98f, true, true);
                pl.T3(gkaVar2, true);
            }
        } else {
            if (this.t2 == null) {
                pl.V3(gkaVar, true, 0.98f, true, true);
                pl.T3(gkaVar2, false);
            }
            z2 = false;
        }
        if (this.C2 != z2 || z) {
            this.C2 = z2;
            cla claVar = this.D1;
            claVar.f();
            this.B1.f();
            boolean z3 = this.C2;
            int i = this.B2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((g96) gkaVar2.getLayoutManager()).g1(0, -gkaVar2.getPaddingTop());
                } else {
                    ((g96) gkaVar2.getLayoutManager()).g1(0, this.B2 - gkaVar2.getPaddingTop());
                }
                claVar.E(m7Var2.getText().toString());
                return;
            }
            v95 v95Var = this.y1;
            if (i == Integer.MAX_VALUE) {
                v95Var.g1(0, 0);
            } else {
                v95Var.g1(0, 0);
            }
        }
    }

    @Override // ly0
    public final boolean z() {
        return false;
    }

    public final void z0() {
        TLRPC.Dialog dialog = this.t2;
        if (dialog != null) {
            View view = null;
            this.t2 = null;
            byte b = 0;
            for (int i = 0; i < E0().getChildCount(); i++) {
                View childAt = E0().getChildAt(i);
                if ((childAt instanceof ila) && ((ila) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            axa axaVar = this.s2;
            if (axaVar != null) {
                axaVar.d();
            }
            E0().setVisibility(0);
            st4 st4Var = this.p2;
            st4Var.setVisibility(0);
            m7 m7Var = st4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                m7Var.requestFocus();
                pl.G3(m7Var);
            }
            int[] iArr = new int[2];
            axa axaVar2 = new axa(new zn4(1000.0f));
            bxa bxaVar = new bxa(0.0f);
            bw1 bw1Var = this.W1;
            bxaVar.b((bw1Var == null || !bw1Var.b) ? 800.0f : 10.0f);
            bxaVar.a(1.0f);
            axaVar2.m = bxaVar;
            this.s2 = axaVar2;
            axaVar2.b(new yja(this, (ila) view, iArr, b));
            this.s2.a(new gx0(this, (byte) 11));
            this.s2.h();
        }
    }

    public void H0(View view) {
    }

    public void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public fla(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public fla(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, hvb hvbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, hvbVar);
    }
}
