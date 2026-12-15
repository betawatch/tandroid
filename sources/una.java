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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class una extends vy0 implements ov7 {
    public static final /* synthetic */ int P2 = 0;
    public final sh4 A1;
    public o8 A2;
    public final mna B1;
    public int B2;
    public final sna C1;
    public boolean C2;
    public final rna D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final tt3 F2;
    public final byte G1;
    public final j55 G2;
    public final xcb H1;
    public final tm0 H2;
    public final Drawable I1;
    public final tm0 I2;
    public final View[] J1;
    public final tm0 J2;
    public final AnimatorSet[] K1;
    public final jc0 K2;
    public final uo6 L1;
    public final rm0 L2;
    public final HashMap M1;
    public final an0 M2;
    public final hna N1;
    public final rm0 N2;
    public int O1;
    public boolean O2;
    public boolean P1;
    public final boolean Q1;
    public boolean R1;
    public final int S1;
    public final FrameLayout T1;
    public final LinearLayout U1;
    public final yi2 V1;
    public final gw1 W1;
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
    public final xma i1;
    public boolean i2;
    public final yma j1;
    public jna j2;
    public final yk3 k1;
    public float k2;
    public final xma l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final qz8 o1;
    public final if9 o2;
    public final FrameLayout p1;
    public final pu4 p2;
    public final wva q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public nza s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final fna u2;
    public final eg9 v1;
    public ArrayList v2;
    public final uma w1;
    public TL_stories.StoryItem w2;
    public final uma x1;
    public vw5 x2;
    public final bc5 y1;
    public int y2;
    public final bc5 z1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public una(Context context, gw1 gw1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, ayb aybVar) {
        super(1, aybVar, context, true);
        byte b;
        int i;
        float f;
        uma umaVar;
        uma umaVar2;
        int i2;
        LinearLayout linearLayout;
        final byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.F1 = strArr;
        this.J1 = new View[2];
        this.K1 = new AnimatorSet[2];
        this.L1 = new uo6();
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
        this.x2 = vw5.e;
        this.y2 = 4;
        this.z2 = true;
        this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        bm.T(getWindow());
        j55 d = this.V0.d(new oma(this, b5));
        this.G2 = d;
        if (Build.VERSION.SDK_INT < 31 || !hoa.f()) {
            this.F2 = null;
            tm0 tm0Var = new tm0(d, d, d);
            tm0Var.j = this.V0;
            this.I2 = tm0Var;
            this.H2 = tm0Var;
            this.J2 = tm0Var;
        } else {
            tt3 tt3Var = new tt3(false);
            this.F2 = tt3Var;
            this.V0.a(tt3Var);
            n55 n55Var = new n55(d);
            n55Var.f = d;
            n55Var.d = tt3Var;
            n55Var.e = -2;
            n55 n55Var2 = new n55(d);
            n55Var2.f = d;
            n55Var2.d = tt3Var;
            n55Var2.e = -3;
            tm0 tm0Var2 = new tm0(n55Var, n55Var, n55Var);
            this.H2 = tm0Var2;
            tm0Var2.k = true;
            int M = ze6.e(262144) ? bm.M(8.0f) : bm.M(48.0f);
            tm0Var2.d = M;
            tm0Var2.e = M;
            tm0Var2.j = this.V0;
            tm0 tm0Var3 = new tm0(n55Var2, n55Var2, n55Var2);
            this.I2 = tm0Var3;
            tm0Var3.k = true;
            int M2 = bm.M(48.0f);
            tm0Var3.d = M2;
            tm0Var3.e = M2;
            m45 m45Var = this.V0;
            tm0Var3.j = m45Var;
            tm0 tm0Var4 = new tm0(d, d, d);
            this.J2 = tm0Var4;
            tm0Var4.j = m45Var;
        }
        this.H0 = aybVar;
        this.Q1 = z4;
        this.X1 = bm.X(context);
        this.Y1 = z3;
        byte b6 = 3;
        if (z3) {
            this.H0 = new r83(b6);
        }
        d.a(eyb.u0(eyb.X5, this.H0));
        this.W1 = gw1Var;
        Drawable e = o40.e(context, R.drawable.sheet_shadow_round);
        this.I1 = e;
        int i5 = eyb.b5;
        this.a0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(eyb.u0(i5, this.H0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.V = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            bb7 bb7Var = (bb7) arrayList.get(0);
            String q = si3.q(mj7.s1(this.a).b2(bb7.B0(bb7Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                e37.u(sb, mj7.s1(this.a).P2, "/", q, "/");
                sb.append(bb7Var.f1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && bb7Var.B2()) {
                    strArr2[0] = o40.l(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.E1 = arrayList;
        this.D1 = new rna(this, context);
        this.e2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.F = true;
        this.x0 = new qu(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                bb7 bb7Var2 = (bb7) this.E1.get(i6);
                if (bb7Var2.E4()) {
                    this.G1 = (byte) 3;
                } else if (bb7Var2.U3()) {
                    byte b7 = bb7Var2.a4() ? (byte) 2 : (byte) 1;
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
            tL_channels_exportMessageLink.id = ((bb7) arrayList.get(0)).f1();
            tL_channels_exportMessageLink.channel = mj7.s1(this.a).h1(((bb7) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_exportMessageLink, new ds7(this, context, (byte) 26));
        }
        fna fnaVar = new fna(this, context);
        this.u2 = fnaVar;
        this.b = fnaVar;
        fnaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.s0;
        viewGroup.setPadding(i7, 0, i7, this.x2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.h1 = frameLayout;
        frameLayout.setBackground(new gna(this));
        if (this.Y1 && this.f2[1] != null) {
            hna hnaVar = new hna(this, context);
            this.N1 = hnaVar;
            frameLayout.addView(hnaVar, j3f.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        pu4 pu4Var = new pu4(context, this.H0);
        this.p2 = pu4Var;
        zma zmaVar = new zma(this, b2);
        n7 n7Var = pu4Var.r;
        n7Var.addTextChangedListener(zmaVar);
        n7Var.setHint(ii6.M0(2131745074, null));
        n7Var.setOnEditorActionListener(new t6(this, (byte) 25));
        pu4Var.setCloseButtonOnClickListener(new pma(this, b4));
        frameLayout.addView(pu4Var, j3f.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.q2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = eyb.d5;
        gzb.l(aVar, 5, i8, this.H0);
        gzb.l(aVar, 6, eyb.k5, this.H0);
        gzb.l(aVar, 1, eyb.t6, null);
        gzb.l(aVar, 3, eyb.o8, null);
        aVar.setActionBarMenuOnItemClick(new pw8(this, (byte) 15));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, j3f.e(-1, 58, 83));
        eg9 eg9Var = new eg9(context, this.H0);
        this.v1 = eg9Var;
        bc5 bc5Var = new bc5(4);
        this.z1 = bc5Var;
        eg9Var.setLayoutManager(bc5Var);
        bc5Var.O = new vma(this, b3);
        eg9Var.setOnScrollListener(new wma(this, b3));
        sna snaVar = new sna(this, context);
        this.C1 = snaVar;
        eg9Var.setAdapter(snaVar);
        int i9 = eyb.u5;
        gzb.l(eg9Var, 21, i9, this.H0);
        eg9Var.setVerticalScrollBarEnabled(false);
        eg9Var.setHorizontalScrollBarEnabled(false);
        eg9Var.setOverScrollMode(2);
        eg9Var.setSelectorDrawableColor(0);
        eg9Var.setItemSelectorColorProvider(new kja(b2));
        eg9Var.setPadding(0, 0, 0, bm.M(48.0f));
        eg9Var.setClipToPadding(false);
        eg9Var.i(new js1(b));
        eg9Var.setOnItemClickListener(new sf9(this) { // from class: qma
            public final /* synthetic */ una b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // sf9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b8 = b4;
                TLRPC.Dialog dialog2 = null;
                una unaVar = this.b;
                switch (b8) {
                    case 0:
                        pu4 pu4Var2 = unaVar.p2;
                        HashMap hashMap = unaVar.M1;
                        uo6 uo6Var = unaVar.L1;
                        mna mnaVar = unaVar.B1;
                        sna snaVar2 = unaVar.C1;
                        if (snaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = unaVar.t2;
                            if (dialog3 != null) {
                                uo6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                unaVar.R0(2);
                                if (unaVar.C2 || unaVar.D2) {
                                    if (((TLRPC.Dialog) mnaVar.e.f(dialog3.id)) == null) {
                                        mnaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = mnaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    mnaVar.f();
                                    unaVar.r2 = false;
                                    pu4Var2.r.setText("");
                                    unaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < unaVar.E0().getChildCount(); i11++) {
                                    View childAt = unaVar.E0().getChildAt(i11);
                                    if (childAt instanceof xna) {
                                        xna xnaVar = (xna) childAt;
                                        if (xnaVar.getCurrentDialog() == unaVar.t2.id) {
                                            xnaVar.d(null, false, true);
                                            xnaVar.b(true, true);
                                        }
                                    }
                                }
                                unaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = snaVar2.E(i10);
                            if (E != null && (dialog = unaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = mj7.s1(unaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = unaVar.t2;
                                uo6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                unaVar.R0(2);
                                if (unaVar.C2 || unaVar.D2) {
                                    if (((TLRPC.Dialog) mnaVar.e.f(dialog4.id)) == null) {
                                        mnaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = mnaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    mnaVar.f();
                                    unaVar.r2 = false;
                                    pu4Var2.r.setText("");
                                    unaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < unaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = unaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof xna) {
                                        xna xnaVar2 = (xna) childAt2;
                                        if (xnaVar2.getCurrentDialog() == unaVar.t2.id) {
                                            xnaVar2.d(E, B2, true);
                                            xnaVar2.b(true, true);
                                        }
                                    }
                                }
                                unaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = unaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                unaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            rna rnaVar = unaVar.D1;
                            una unaVar2 = rnaVar.L;
                            int i14 = rnaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = rnaVar.d.size();
                                    ArrayList arrayList5 = rnaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((ina) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = rnaVar.e.d;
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
                                    unaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < unaVar2.v2.size()) {
                                    TLObject tLObject2 = ((ko3) unaVar2.v2.get(i16)).a;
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
        eg9Var.setVisibility(8);
        this.b.addView(eg9Var, j3f.e(-1, -1, 51));
        uma umaVar3 = new uma(this, context, this.H0, b4);
        this.w1 = umaVar3;
        umaVar3.setSelectorDrawableColor(0);
        umaVar3.setItemSelectorColorProvider(new kja(b2));
        umaVar3.setPadding(0, 0, 0, bm.M(48.0f));
        umaVar3.setClipToPadding(false);
        getContext();
        bc5 bc5Var2 = new bc5(4);
        this.y1 = bc5Var2;
        umaVar3.setLayoutManager(bc5Var2);
        this.K2 = new jc0(this, (byte) 12);
        bc5Var2.O = new vma(this, b4);
        umaVar3.setHorizontalScrollBarEnabled(false);
        umaVar3.setVerticalScrollBarEnabled(false);
        umaVar3.setOverScrollMode(2);
        umaVar3.i(new js1((byte) 13));
        this.b.addView(umaVar3, j3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        mna mnaVar = new mna(this, context);
        this.B1 = mnaVar;
        umaVar3.setAdapter(mnaVar);
        gzb.l(umaVar3, 21, i9, this.H0);
        umaVar3.setOnItemClickListener(new sf9(this) { // from class: qma
            public final /* synthetic */ una b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // sf9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b8 = b2;
                TLRPC.Dialog dialog2 = null;
                una unaVar = this.b;
                switch (b8) {
                    case 0:
                        pu4 pu4Var2 = unaVar.p2;
                        HashMap hashMap = unaVar.M1;
                        uo6 uo6Var = unaVar.L1;
                        mna mnaVar2 = unaVar.B1;
                        sna snaVar2 = unaVar.C1;
                        if (snaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = unaVar.t2;
                            if (dialog3 != null) {
                                uo6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                unaVar.R0(2);
                                if (unaVar.C2 || unaVar.D2) {
                                    if (((TLRPC.Dialog) mnaVar2.e.f(dialog3.id)) == null) {
                                        mnaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = mnaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    mnaVar2.f();
                                    unaVar.r2 = false;
                                    pu4Var2.r.setText("");
                                    unaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < unaVar.E0().getChildCount(); i11++) {
                                    View childAt = unaVar.E0().getChildAt(i11);
                                    if (childAt instanceof xna) {
                                        xna xnaVar = (xna) childAt;
                                        if (xnaVar.getCurrentDialog() == unaVar.t2.id) {
                                            xnaVar.d(null, false, true);
                                            xnaVar.b(true, true);
                                        }
                                    }
                                }
                                unaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = snaVar2.E(i10);
                            if (E != null && (dialog = unaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = mj7.s1(unaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = unaVar.t2;
                                uo6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                unaVar.R0(2);
                                if (unaVar.C2 || unaVar.D2) {
                                    if (((TLRPC.Dialog) mnaVar2.e.f(dialog4.id)) == null) {
                                        mnaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = mnaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    mnaVar2.f();
                                    unaVar.r2 = false;
                                    pu4Var2.r.setText("");
                                    unaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < unaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = unaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof xna) {
                                        xna xnaVar2 = (xna) childAt2;
                                        if (xnaVar2.getCurrentDialog() == unaVar.t2.id) {
                                            xnaVar2.d(E, B2, true);
                                            xnaVar2.b(true, true);
                                        }
                                    }
                                }
                                unaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = unaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                unaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            rna rnaVar = unaVar.D1;
                            una unaVar2 = rnaVar.L;
                            int i14 = rnaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = rnaVar.d.size();
                                    ArrayList arrayList5 = rnaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((ina) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = rnaVar.e.d;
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
                                    unaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < unaVar2.v2.size()) {
                                    TLObject tLObject2 = ((ko3) unaVar2.v2.get(i16)).a;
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
        umaVar3.setOnScrollListener(new wma(this, b4));
        this.V0.b(umaVar3);
        uma umaVar4 = new uma(this, context, this.H0, b2);
        this.x1 = umaVar4;
        umaVar4.setItemSelectorColorProvider(new kja(b2));
        umaVar4.setSelectorDrawableColor(0);
        umaVar4.setPadding(0, 0, 0, bm.M(48.0f));
        umaVar4.setClipToPadding(false);
        getContext();
        sh4 sh4Var = new sh4(4, 0, umaVar4);
        this.A1 = sh4Var;
        umaVar4.setLayoutManager(sh4Var);
        sh4Var.O = new vma(this, b2);
        umaVar4.setOnItemClickListener(new sf9(this) { // from class: qma
            public final /* synthetic */ una b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // sf9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b8 = b3;
                TLRPC.Dialog dialog2 = null;
                una unaVar = this.b;
                switch (b8) {
                    case 0:
                        pu4 pu4Var2 = unaVar.p2;
                        HashMap hashMap = unaVar.M1;
                        uo6 uo6Var = unaVar.L1;
                        mna mnaVar2 = unaVar.B1;
                        sna snaVar2 = unaVar.C1;
                        if (snaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = unaVar.t2;
                            if (dialog3 != null) {
                                uo6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                unaVar.R0(2);
                                if (unaVar.C2 || unaVar.D2) {
                                    if (((TLRPC.Dialog) mnaVar2.e.f(dialog3.id)) == null) {
                                        mnaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = mnaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    mnaVar2.f();
                                    unaVar.r2 = false;
                                    pu4Var2.r.setText("");
                                    unaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < unaVar.E0().getChildCount(); i11++) {
                                    View childAt = unaVar.E0().getChildAt(i11);
                                    if (childAt instanceof xna) {
                                        xna xnaVar = (xna) childAt;
                                        if (xnaVar.getCurrentDialog() == unaVar.t2.id) {
                                            xnaVar.d(null, false, true);
                                            xnaVar.b(true, true);
                                        }
                                    }
                                }
                                unaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = snaVar2.E(i10);
                            if (E != null && (dialog = unaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = mj7.s1(unaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = unaVar.t2;
                                uo6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                unaVar.R0(2);
                                if (unaVar.C2 || unaVar.D2) {
                                    if (((TLRPC.Dialog) mnaVar2.e.f(dialog4.id)) == null) {
                                        mnaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = mnaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    mnaVar2.f();
                                    unaVar.r2 = false;
                                    pu4Var2.r.setText("");
                                    unaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < unaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = unaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof xna) {
                                        xna xnaVar2 = (xna) childAt2;
                                        if (xnaVar2.getCurrentDialog() == unaVar.t2.id) {
                                            xnaVar2.d(E, B2, true);
                                            xnaVar2.b(true, true);
                                        }
                                    }
                                }
                                unaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = unaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                unaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            rna rnaVar = unaVar.D1;
                            una unaVar2 = rnaVar.L;
                            int i14 = rnaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = rnaVar.d.size();
                                    ArrayList arrayList5 = rnaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((ina) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = rnaVar.e.d;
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
                                    unaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < unaVar2.v2.size()) {
                                    TLObject tLObject2 = ((ko3) unaVar2.v2.get(i16)).a;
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
        umaVar4.setHasFixedSize(true);
        umaVar4.setItemAnimator(null);
        umaVar4.setHorizontalScrollBarEnabled(false);
        umaVar4.setVerticalScrollBarEnabled(false);
        umaVar4.setOnScrollListener(new wma(this, b2));
        umaVar4.i(new js1((byte) 14));
        umaVar4.setAdapter(this.D1);
        gzb.l(umaVar4, 21, i9, this.H0);
        this.o2 = new if9(umaVar4, true);
        ro4 ro4Var = new ro4(context, this.H0);
        ro4Var.setViewType(12);
        xcb xcbVar = new xcb(context, ro4Var, 1, this.H0);
        this.H1 = xcbVar;
        xcbVar.addView(ro4Var, 0);
        xcbVar.setAnimateLayoutChange(true);
        xcbVar.e(false, false);
        boolean z5 = this.Y1;
        lza lzaVar = xcbVar.d;
        if (z5) {
            gzb.X(lzaVar, eyb.Wg, this.H0);
        }
        lzaVar.setText(ii6.M0(2131747813, null));
        umaVar4.setEmptyView(xcbVar);
        umaVar4.setHideIfEmpty(false);
        umaVar4.X1 = true;
        umaVar4.Y1 = false;
        this.b.addView(xcbVar, j3f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(umaVar4, j3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        qz8 qz8Var = new qz8((byte) 6, context, this);
        this.o1 = qz8Var;
        this.b.addView(qz8Var, j3f.e(-1, sv7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.h1(), 51);
        layoutParams.topMargin = bm.M((!this.Y1 || this.f2[1] == null) ? 58.0f : 111.0f);
        this.J1[0] = new View(context);
        View view = this.J1[0];
        int i10 = eyb.P5;
        gzb.h(i10, this.H0, view);
        this.J1[0].setAlpha(0.0f);
        this.J1[0].setTag(1);
        this.b.addView(this.J1[0], layoutParams);
        this.b.addView(frameLayout, j3f.e(-1, (!this.Y1 || this.f2[1] == null) ? 58 : sv7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, bm.h1(), 83);
        layoutParams2.bottomMargin = bm.M(48.0f);
        this.J1[1] = new View(context);
        gzb.h(i10, this.H0, this.J1[1]);
        this.J1[1].setLayoutParams(layoutParams2);
        if (this.e2 || this.f2[0] != null) {
            f = 4.0f;
            if (this.Y1) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.m1 = frameLayout2;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.p1 = frameLayout3;
                frameLayout2.addView(frameLayout3, j3f.d(-1, -1.0f, sv7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, j3f.e(-1, -1, sv7.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                t9f.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new nma(this, (byte) 4));
                wva wvaVar = new wva(context);
                this.q1 = wvaVar;
                wvaVar.setTextSize(15);
                gzb.W(wvaVar, eyb.Cl, this.H0);
                wvaVar.setEllipsizeByGradient(true);
                Q0();
                linearLayout3.addView(wvaVar, j3f.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                gzb.X(textView, eyb.A6, this.H0);
                textView.setText(ii6.M0(2131751726, null).toUpperCase());
                textView.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
                textView.setTypeface(bm.o());
                textView.setGravity(17);
                int i11 = eyb.c6;
                xv9 V = eyb.V(eyb.u0(i11, this.H0), 4, 4);
                czb M3 = gzb.M(i11);
                ayb aybVar2 = this.H0;
                textView.setBackground(V);
                umaVar2 = umaVar4;
                gzb.j(textView, V, null, M3, aybVar2);
                linearLayout3.addView(textView, j3f.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new nma(this, (byte) 5));
                t9f.a(textView);
                this.b.addView(frameLayout2, j3f.e(-1, 58, 83));
                ArrayList arrayList2 = this.E1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((bb7) this.E1.get(0)).k != null && ((bb7) this.E1.get(0)).k.forwards > 0) {
                    final bb7 bb7Var3 = (bb7) this.E1.get(0);
                    if (bf2.N(mj7.s1(this.a).M0(Long.valueOf(-bb7.B0(bb7Var3.k)))) && !bb7.n3(bb7Var3.k)) {
                        final byte b8 = 0;
                        linearLayout = qs9.i(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: tma
                            public final /* synthetic */ una b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b9 = b8;
                                bb7 bb7Var4 = bb7Var3;
                                una unaVar = this.b;
                                switch (b9) {
                                    case 0:
                                        e eVar = unaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            unaVar.dismiss();
                                            eVar.presentFragment(new md7(bb7Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = unaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            unaVar.dismiss();
                                            eVar2.presentFragment(new md7(bb7Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), bm.M(4.0f));
                        xv9 V2 = eyb.V(eyb.u0(i11, this.H0), 6, 6);
                        czb M4 = gzb.M(i11);
                        ayb aybVar3 = this.H0;
                        linearLayout.setBackground(V2);
                        gzb.j(linearLayout, V2, null, M4, aybVar3);
                        t9f.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = eyb.El;
                        gzb.s(imageView, i12, this.H0, PorterDuff.Mode.SRC_IN);
                        umaVar = umaVar3;
                        linearLayout.addView(imageView, j3f.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        gzb.X(textView2, i12, this.H0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(ii6.E(bb7Var3.k.forwards, ','));
                        linearLayout.addView(textView2, j3f.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, j3f.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, j3f.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                umaVar = umaVar3;
                i2 = 11;
                linearLayout = null;
                linearLayout2.addView(linearLayout3, j3f.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                umaVar = umaVar3;
                umaVar2 = umaVar4;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.m1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.p1 = frameLayout5;
                frameLayout4.addView(frameLayout5, j3f.d(-1, -1.0f, sv7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = eyb.c6;
                xv9 V3 = eyb.V(eyb.u0(i13, this.H0), 20, 20);
                czb M5 = gzb.M(i13);
                ayb aybVar4 = this.H0;
                textView3.setBackground(V3);
                gzb.j(textView3, V3, null, M5, aybVar4);
                gzb.X(textView3, this.Y1 ? eyb.Yg : eyb.h5, this.H0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                textView3.setTypeface(bm.o());
                textView3.setGravity(17);
                if (!this.Y1 || this.f2[1] == null) {
                    textView3.setText(ii6.M0(2131751721, null).toUpperCase());
                } else {
                    textView3.setText(ii6.M0(2131742941, null).toUpperCase());
                }
                textView3.setOnClickListener(new nma(this, (byte) 6));
                frameLayout5.addView(textView3, j3f.e(-1, -1, sv7.D1));
                this.b.addView(frameLayout4, j3f.e(-1, 58, 87));
                ArrayList arrayList3 = this.E1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((bb7) this.E1.get(0)).k != null && ((bb7) this.E1.get(0)).k.forwards > 0) {
                    final bb7 bb7Var4 = (bb7) this.E1.get(0);
                    if (bf2.N(mj7.s1(this.a).M0(Long.valueOf(-bb7.B0(bb7Var4.k)))) && !bb7.n3(bb7Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.t1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        xv9 V4 = eyb.V(eyb.u0(this.Y1 ? eyb.Ng : i13, this.H0), 20, 20);
                        czb M6 = gzb.M(this.Y1 ? eyb.Ng : i13);
                        ayb aybVar5 = this.H0;
                        linearLayout4.setBackground(V4);
                        gzb.j(linearLayout4, V4, null, M6, aybVar5);
                        frameLayout5.addView(linearLayout4, j3f.e(-2, -1, 21));
                        final byte b9 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: tma
                            public final /* synthetic */ una b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b92 = b9;
                                bb7 bb7Var42 = bb7Var4;
                                una unaVar = this.b;
                                switch (b92) {
                                    case 0:
                                        e eVar = unaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            unaVar.dismiss();
                                            eVar.presentFragment(new md7(bb7Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = unaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            unaVar.dismiss();
                                            eVar2.presentFragment(new md7(bb7Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        gzb.s(imageView2, this.Y1 ? eyb.Yg : eyb.h5, this.H0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, j3f.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(bb7Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        gzb.X(textView4, this.Y1 ? eyb.Yg : eyb.h5, this.H0);
                        textView4.setGravity(16);
                        textView4.setTypeface(bm.o());
                        linearLayout4.addView(textView4, j3f.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.J1[1].setAlpha(0.0f);
            umaVar = umaVar3;
            umaVar2 = umaVar4;
            f = 4.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.r1 = frameLayout6;
        this.b.addView(frameLayout6, j3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.p1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.s1 = frameLayout7;
        this.b.addView(frameLayout7, j3f.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        xma xmaVar = new xma(this, context, (byte) 0);
        this.i1 = xmaVar;
        xmaVar.setWillNotDraw(false);
        xmaVar.setAlpha(0.0f);
        xmaVar.setVisibility(4);
        this.b.addView(xmaVar, j3f.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        xmaVar.setOnTouchListener(new y52((byte) 20));
        my0 my0Var = this.c;
        boolean z6 = bm.B(eyb.u0(eyb.b5, this.H0)) > 0.721f;
        this.O2 = z6;
        bm.m3(my0Var, z6);
        yma ymaVar = new yma(this, context, fnaVar, this.H0);
        this.j1 = ymaVar;
        ymaVar.K = true;
        if (this.Y1) {
            yw3 editText = ymaVar.getEditText();
            int i14 = eyb.Wg;
            editText.setTextColor(eyb.u0(i14, this.H0));
            ymaVar.getEditText().setCursorColor(eyb.u0(i14, this.H0));
        }
        ymaVar.setHint(ii6.M0(2131745096, null));
        ymaVar.v();
        ymaVar.setPadding(0, 0, bm.M(84.0f), 0);
        xmaVar.addView(ymaVar, j3f.e(-1, -2, 51));
        xmaVar.setClipChildren(false);
        xmaVar.setClipToPadding(false);
        ymaVar.setClipChildren(false);
        ymaVar.getEditText().addTextChangedListener(new zma(this, (byte) 0));
        xma xmaVar2 = new xma(this, context, (byte) 1);
        this.l1 = xmaVar2;
        xmaVar2.setFocusable(true);
        xmaVar2.setFocusableInTouchMode(true);
        xmaVar2.setVisibility(4);
        xmaVar2.setScaleX(0.2f);
        xmaVar2.setScaleY(0.2f);
        xmaVar2.setAlpha(0.0f);
        this.b.addView(xmaVar2, j3f.e(sv7.u1, 50, 85));
        yk3 yk3Var = new yk3(this, context, this.H0);
        this.k1 = yk3Var;
        int M7 = bm.M(52.0f);
        int M8 = bm.M(38.0f);
        yk3Var.L = M7;
        yk3Var.M = M8;
        float M9 = bm.M(1.0f);
        float M10 = bm.M(6.0f);
        yk3Var.P = M9;
        yk3Var.Q = M10;
        yk3Var.t0 = true;
        xmaVar2.addView(yk3Var, j3f.g());
        yk3Var.setOnClickListener(new nma(this, (byte) 0));
        yk3Var.setOnLongClickListener(new yt(this, (byte) 16));
        this.a2.setTextSize(bm.M(12.0f));
        this.a2.setTypeface(bm.o());
        if (num != null) {
            this.S1 = num.intValue();
            FrameLayout frameLayout8 = new FrameLayout(context);
            this.T1 = frameLayout8;
            LinearLayout linearLayout5 = new LinearLayout(context);
            this.U1 = linearLayout5;
            linearLayout5.setPadding(bm.M(12.0f), bm.M(f), bm.M(12.0f), bm.M(f));
            linearLayout5.setClipToPadding(false);
            linearLayout5.setOrientation(0);
            int i15 = eyb.c6;
            xv9 V5 = eyb.V(eyb.u0(i15, this.H0), 6, 6);
            czb M11 = gzb.M(i15);
            ayb aybVar6 = this.H0;
            linearLayout5.setBackground(V5);
            gzb.j(linearLayout5, V5, null, M11, aybVar6);
            yi2 yi2Var = new yi2(24, this.H0, context);
            this.V1 = yi2Var;
            yi2Var.b(eyb.b7, eyb.d7, eyb.e7);
            yi2Var.setDrawUnchecked(true);
            yi2Var.a(false, false);
            yi2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(yi2Var, j3f.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            gzb.X(textView5, i8, this.H0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(ii6.Z(2131743136, bm.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, j3f.t(-2, -2, 16, 9, 0, 0, 0));
            t9f.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new nma(this, (byte) 1));
            frameLayout8.addView(linearLayout5, j3f.e(-2, -2, 17));
            if (this.m1 == null) {
                View view2 = new View(context);
                gzb.h(eyb.X6, this.H0, view2);
                frameLayout8.addView(view2, j3f.a(-1.0f, this.Y1 ? 0.66f : 1.0f / bm.p, 55));
            }
            this.b.addView(frameLayout8, j3f.e(-1, 58, 83));
            if (this.m1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        an0 an0Var = new an0(this.J2.b(qz8Var, null));
        this.M2 = an0Var;
        if (hoa.f()) {
            ze6.e(262144);
        }
        an0Var.b(bm.M(72.0f), true);
        rm0 b10 = this.I2.b(this.u2, s4e.f(this.H0));
        this.L2 = b10;
        b10.V = true;
        b10.t(bm.M(29.0f), bm.M(29.0f), 0.0f, 0.0f);
        b10.v(bm.M(32.0f));
        b10.T.g = 0.4f;
        b10.o();
        rm0 b11 = this.H2.b(xmaVar, s4e.f(this.H0));
        this.N2 = b11;
        b11.s(bm.M(22.0f));
        b11.r(bm.M(9.0f));
        xmaVar.setPadding(bm.M(9.0f), bm.M(7.0f), bm.M(9.0f), bm.M(7.0f));
        FrameLayout frameLayout9 = this.p1;
        if (frameLayout9 != null) {
            rm0 b12 = this.H2.b(frameLayout9, s4e.f(this.H0));
            b12.r(bm.M(9.0f));
            b12.s(bm.M(22.0f));
            this.p1.setBackground(b12);
            this.p1.setPadding(bm.M(9.0f), bm.M(9.0f), bm.M(9.0f), bm.M(9.0f));
        }
        FrameLayout frameLayout10 = this.T1;
        if (frameLayout10 != null) {
            rm0 b13 = this.H2.b(frameLayout10, s4e.f(this.H0));
            b13.r(bm.M(9.0f));
            b13.s(bm.M(22.0f));
            this.T1.setBackground(b13);
            this.T1.setPadding(bm.M(9.0f), bm.M(9.0f), bm.M(9.0f), bm.M(9.0f));
        }
        R0(0);
        om3.y4(k5.a(this.a));
        if (mnaVar.d.isEmpty()) {
            sv7.f(this.a).b(this, sv7.r);
        }
        int i16 = this.a;
        byte b14 = 0;
        am7.a0(i16).a.b(new au(i16, (int) b14, (Object) new ana(this), (byte) 6));
        qy6.d0(this.a).P0(true);
        this.V0.i(this.b);
        this.V0.a = new oma(this, b14);
        bm.T3(1.0f, umaVar, true, false);
        bm.T3(1.0f, umaVar2, false, false);
        my0 my0Var2 = this.c;
        oma omaVar = new oma(this, (byte) 1);
        WeakHashMap weakHashMap = trc.a;
        lrc.i(my0Var2, omaVar);
    }

    public static una B0(Context context, bb7 bb7Var, String str, boolean z, String str2) {
        return new una(context, bb7Var != null ? jo4.t(bb7Var) : null, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, ayb aybVar) {
        int u0 = eyb.u0(i, aybVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            gzb.R(childAt, eyb.V(u0, i4, i3), null, gzb.M(i), aybVar);
            i2++;
        }
    }

    @Override // vy0
    public final boolean A() {
        return false;
    }

    public final void A0() {
        boolean z = false;
        if (this.b2 == null && this.f2[0] == null) {
            return;
        }
        try {
            ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", D0()));
            jna jnaVar = this.j2;
            if ((jnaVar == null || !jnaVar.q0()) && (this.X1 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.X1).H0(new j94((byte) 7, z));
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    public final int C0() {
        uma umaVar = this.w1;
        if (umaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = umaVar.getChildAt(0);
        of9 of9Var = (of9) umaVar.I(childAt);
        if (of9Var == null) {
            return -1000;
        }
        int paddingTop = umaVar.getPaddingTop();
        if (of9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String D0() {
        String str;
        String[] strArr = this.f2;
        hna hnaVar = this.N1;
        if (hnaVar != null) {
            str = strArr[hnaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
            String str2 = tL_exportedMessageLink != null ? tL_exportedMessageLink.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        yi2 yi2Var = this.V1;
        if (yi2Var != null && yi2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", bm.o0(this.S1)).build().toString();
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    public final eg9 E0() {
        return (this.C2 || this.D2) ? this.x1 : this.w1;
    }

    @Override // vy0
    public void F() {
        super.F();
        yma ymaVar = this.j1;
        if (ymaVar != null) {
            ymaVar.q();
        }
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        eg9 eg9Var = this.v1;
        eg9Var.setPivotX(width);
        eg9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        eg9Var.setScaleX(f3);
        eg9Var.setScaleY(f3);
        eg9Var.setAlpha(f);
        eg9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        pu4 pu4Var = this.p2;
        pu4Var.setPivotX(pu4Var.getWidth() / 2.0f);
        pu4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        pu4Var.setScaleX(f6);
        pu4Var.setScaleY(f6);
        pu4Var.setAlpha(f5);
        a aVar = this.q2;
        aVar.getBackButton().setTranslationX((-bm.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(bm.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(bm.M(16.0f) * f5);
        aVar.setAlpha(f);
        eg9Var.getLocationInWindow(iArr);
        float interpolation = f73.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof xna) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < eg9Var.getChildCount(); i2++) {
            View childAt2 = eg9Var.getChildAt(i2);
            if (childAt2 instanceof doa) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((eg9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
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
        animatorSetArr[0].addListener(new dna(this, z, b));
        animatorSetArr[0].start();
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        qna qnaVar;
        if (dialog instanceof lna) {
            H0(view);
            return;
        }
        if (((view instanceof xna) && ((xna) view).G) || ((view instanceof h49) && ((h49) view).o0)) {
            N0(dialog.id, view);
            return;
        }
        eg9 eg9Var = this.v1;
        if (eg9Var.getVisibility() != 8 || (activity = this.X1) == null) {
            return;
        }
        boolean y = si3.y(dialog.id);
        byte b = this.G1;
        if (y) {
            TLRPC.Chat M0 = mj7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if (bf2.T(M0) && !M0.megagroup) {
                TLRPC.Chat M02 = mj7.s1(this.a).M0(Long.valueOf(-dialog.id));
                if ((!bf2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M03 = ii6.M0(2131745230, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M03;
                    if (b == 3) {
                        if (bf2.P(10, M0)) {
                            deVar.U = ii6.M0(2131751043, null);
                        } else {
                            deVar.U = ii6.M0(2131751044, null);
                        }
                    } else if (b != 2) {
                        deVar.U = ii6.M0(2131752408, null);
                    } else if (this.e2) {
                        deVar.U = ii6.M0(2131746229, null);
                    } else if (bf2.P(10, M0)) {
                        deVar.U = ii6.M0(2131751051, null);
                    } else {
                        deVar.U = ii6.M0(2131751052, null);
                    }
                    dt8.z(null, 2131747473, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (si3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M04 = ii6.M0(2131745230, null);
            de deVar2 = alertDialog$Builder2.a;
            deVar2.S = M04;
            if (b == 3) {
                deVar2.U = ii6.M0(2131743646, null);
            } else if (b != 0) {
                deVar2.U = ii6.M0(2131746818, null);
            } else {
                deVar2.U = ii6.M0(2131748825, null);
            }
            dt8.z(null, 2131747473, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        uo6 uo6Var = this.L1;
        if (uo6Var.h(j) >= 0) {
            uo6Var.l(dialog.id);
            this.M1.remove(dialog);
            if (view instanceof h49) {
                ((h49) view).y(false, true);
            } else if (view instanceof xna) {
                ((xna) view).b(false, true);
            }
            R0(1);
        } else {
            TLRPC.User X1 = mj7.s1(this.a).X1(Long.valueOf(dialog.id));
            TLRPC.Chat M05 = mj7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if ((tlc.w(X1) && (((l = mj7.s1(this.a).j4.l(-X1.id)) != null && !l.isEmpty()) || !mj7.s1(this.a).j4.e(-X1.id))) || (si3.y(dialog.id) && (bf2.c0(M05) || (bf2.p0(M05) && bf2.A(this.a, M05, 24))))) {
                this.t2 = dialog;
                this.z1.g1(0, this.g2 - eg9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                bna bnaVar = new bna(this, dialog, atomicReference, view);
                atomicReference.set(new gy8((Object) this, (Object) atomicReference, (Object) bnaVar, (Object) dialog, (byte) 26));
                sv7 f = sv7.f(this.a);
                int i = sv7.v5;
                f.a(bnaVar, i);
                ArrayList l2 = mj7.s1(this.a).j4.l(-dialog.id);
                int i2 = this.a;
                if (l2 != null) {
                    bnaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    mj7.s1(i2).j4.o(-dialog.id);
                    bm.g3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            uo6Var.k(dialog.id, dialog);
            if (view instanceof h49) {
                ((h49) view).y(true, true);
            } else if (view instanceof xna) {
                ((xna) view).b(true, true);
            }
            R0(2);
            long j2 = glc.h(this.a).n;
            if (this.C2) {
                mna mnaVar = this.B1;
                uo6 uo6Var2 = mnaVar.e;
                ArrayList arrayList = mnaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) uo6Var2.f(dialog.id);
                if (dialog2 == null) {
                    mnaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                mnaVar.f();
                this.r2 = false;
                pu4 pu4Var = this.p2;
                pu4Var.r.setText("");
                y0(false);
                bm.w1(pu4Var.r);
            }
        }
        rna rnaVar = this.D1;
        if (rnaVar == null || (qnaVar = rnaVar.I) == null) {
            return;
        }
        qnaVar.m(0, qnaVar.b());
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
            uo6 uo6Var = this.L1;
            int m = uo6Var.m();
            xma xmaVar = this.i1;
            yma ymaVar = this.j1;
            if (i3 >= m) {
                Editable text = ymaVar.getText();
                fx3 fx3Var = ymaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = qy6.d0(this.a).Y(charSequenceArr, true, true);
                yi2 yi2Var = this.V1;
                int i4 = (yi2Var == null || !yi2Var.a.q) ? -1 : this.S1;
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i = 0;
                    while (i2 < uo6Var.m()) {
                        long j = uo6Var.j(i2);
                        long M1 = mj7.s1(this.a).M1(j);
                        if (M1 <= 0) {
                            M1 = si3.j(mj7.s1(this.a).P2(j));
                        }
                        if (xmaVar.getTag() != null && fx3Var.length() > 0 && M1 > 0) {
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
                    hna hnaVar = this.N1;
                    ?? r9 = hnaVar != null ? hnaVar.e : 0;
                    if (this.w2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < uo6Var.m()) {
                            long j2 = uo6Var.j(i5);
                            long M12 = mj7.s1(this.a).M1(j2);
                            if (M12 <= 0) {
                                M12 = si3.j(mj7.s1(this.a).P2(j2));
                            }
                            int i7 = i2;
                            if (this.w2 != null && xmaVar.getTag() != null && fx3Var.length() > 0 && charSequenceArr[i7] != null && M12 > 0) {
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
                            for (int i9 = 0; i9 < uo6Var.m(); i9++) {
                                long j3 = uo6Var.j(i9);
                                long M13 = mj7.s1(this.a).M1(j3);
                                if (M13 <= 0) {
                                    M13 = si3.j(mj7.s1(this.a).P2(j3));
                                }
                                if (xmaVar.getTag() != null && fx3Var.length() > 0 && M13 > 0) {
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
                dk.Z(this.a, arrayList, i, new zmc() { // from class: sma
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [ayb] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // zmc
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        bb7 bb7Var;
                        yma ymaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        bb7 bb7Var2;
                        pga b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        bb7 bb7Var3;
                        bb7 bb7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        una unaVar = una.this;
                        String[] strArr2 = unaVar.F1;
                        xma xmaVar2 = unaVar.i1;
                        yma ymaVar3 = unaVar.j1;
                        HashMap hashMap3 = unaVar.M1;
                        Long l3 = 0L;
                        uo6 uo6Var2 = unaVar.L1;
                        ArrayList arrayList4 = unaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= uo6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = uo6Var2.j(i15);
                                boolean B2 = mj7.s1(unaVar.a).B2(j7);
                                xma xmaVar3 = xmaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(uo6Var2.f(j7));
                                if (tL_forumTopic2 == null || !B2) {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = si3.n(tL_forumTopic2.from_id);
                                }
                                if (tL_forumTopic2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    bb7Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    bb7Var3 = new bb7(unaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (bb7Var3 != null) {
                                    bb7Var3.p = true;
                                }
                                if (xmaVar3.getTag() == null || ymaVar3.a.length() <= 0) {
                                    bb7Var4 = bb7Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    bb7Var4 = bb7Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    pga b2 = pga.b(charSequence == null ? null : charSequence.toString(), j7, bb7Var4, bb7Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.S = l5 == null ? 0L : l5.longValue();
                                    b2.T = j6;
                                    rga.B(unaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = rga.B(unaVar.a).p0(unaVar.E1, j7, !unaVar.z2, false, z10, 0, 0, bb7Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (uo6Var2.m() == 1) {
                                    dk.q0(p0, r11, unaVar.W1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                xmaVar2 = xmaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) uo6Var2.f(longValue2);
                                uo6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!uo6Var2.i()) {
                                unaVar.G0(uo6Var2, arrayList2.size(), uo6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(uo6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            hna hnaVar2 = unaVar.N1;
                            ?? r12 = hnaVar2 != null ? hnaVar2.e : 0;
                            if (unaVar.w2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < uo6Var2.m()) {
                                    long j8 = uo6Var2.j(i17);
                                    boolean B22 = mj7.s1(unaVar.a).B2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(uo6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !B22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = si3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || B22) {
                                        i13 = i17;
                                        l = l6;
                                        bb7Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        bb7Var2 = new bb7(unaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (unaVar.w2 != null) {
                                        if (xmaVar2.getTag() != null && ymaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            bb7 bb7Var5 = bb7Var2;
                                            bb7Var2 = bb7Var5;
                                            rga.B(unaVar.a).q0(pga.b(charSequenceArr3[0].toString(), j8, null, bb7Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = pga.b(null, j8, bb7Var2, bb7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = unaVar.w2;
                                    } else if (xmaVar2.getTag() == null || ymaVar3.a.length() <= 0) {
                                        b = pga.b(strArr[r12], j8, bb7Var2, bb7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = pga.b(charSequence2 == null ? null : charSequence2.toString(), j8, bb7Var2, bb7Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.S = l == null ? 0L : l.longValue();
                                    b.T = j5;
                                    rga.B(unaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < uo6Var2.m()) {
                                    long j9 = uo6Var2.j(i18);
                                    boolean B23 = mj7.s1(unaVar.a).B2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(uo6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !B23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = si3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || B23) {
                                        z3 = z14;
                                        c = 0;
                                        bb7Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        bb7Var = new bb7(unaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (xmaVar2.getTag() == null || ymaVar3.a.length() <= 0) {
                                        ymaVar2 = ymaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        pga b3 = pga.b(charSequence3 == null ? null : charSequence3.toString(), j9, bb7Var, bb7Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            ymaVar2 = ymaVar3;
                                            longValue = 0;
                                        } else {
                                            ymaVar2 = ymaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.S = longValue;
                                        b3.T = j4;
                                        rga.B(unaVar.a).q0(b3);
                                    }
                                    bb7 bb7Var6 = bb7Var;
                                    pga b4 = pga.b(strArr2[r12], j9, bb7Var6, bb7Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.S = l7 == null ? 0L : l7.longValue();
                                    b4.T = j4;
                                    rga.B(unaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    ymaVar3 = ymaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                unaVar.G0(uo6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(uo6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            unaVar.G0(uo6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(uo6Var2.n(i11)), !z2);
                        }
                        jna jnaVar = unaVar.j2;
                        if (jnaVar != null) {
                            jnaVar.S();
                        }
                        unaVar.dismiss();
                    }
                });
                return;
            }
            if (dk.h(getContext(), this.a, uo6Var.j(i3), xmaVar.getTag() != null && ymaVar.a.length() > 0)) {
                return;
            } else {
                i3++;
            }
        }
    }

    @Override // vy0
    public final int L() {
        return this.b.getMeasuredHeight() - this.O1;
    }

    public final void M0(boolean z) {
        xma xmaVar = this.i1;
        byte b = 1;
        if (z == (xmaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.u1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        xmaVar.setTag(z ? 1 : null);
        yma ymaVar = this.j1;
        if (ymaVar.getEditText().isFocused()) {
            bm.w1(ymaVar.getEditText());
        }
        ymaVar.m(true);
        FrameLayout frameLayout = this.T1;
        xma xmaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            xmaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            xmaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = trc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = trc.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.u1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(xmaVar, (Property<xma, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(xmaVar2, (Property<xma, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(xmaVar2, (Property<xma, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(xmaVar2, (Property<xma, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            arrayList.add(ObjectAnimator.ofFloat(this.J1[1], (Property<View, Float>) property, z ? 1.0f : 0.0f));
        }
        FrameLayout frameLayout3 = this.p1;
        if (frameLayout3 != null) {
            Property property2 = View.TRANSLATION_Y;
            if (this.Y1 && z) {
                f = bm.M(this.U1 != null ? 5.0f : 16.0f);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property2, f));
        }
        this.u1.playTogether(arrayList);
        this.u1.setInterpolator(new DecelerateInterpolator());
        this.u1.setDuration(180L);
        this.u1.addListener(new dna(this, z, b));
        this.u1.start();
    }

    public final void N0(long j, View view) {
        int i = -this.y2;
        this.y2 = i;
        bm.D3(i, view, null);
        gy0.E.a();
        String r = j >= 0 ? tlc.r(mj7.s1(this.a).X1(Long.valueOf(j))) : "";
        boolean N3 = mj7.s1(this.a).N3();
        ayb aybVar = this.H0;
        byte b = 1;
        FrameLayout frameLayout = this.r1;
        (N3 ? new m41(frameLayout, aybVar).Q(R.raw.star_premium_2, 36, bm.V2(ii6.a0(null, null, 2131743318, r))) : new m41(frameLayout, aybVar).K(R.raw.star_premium_2, bm.V2(ii6.a0(null, null, 2131743318, r)), ii6.M0(2131743317, null), new pma(this, b))).j();
    }

    public final void O0() {
        kb kbVar;
        xma xmaVar = this.i1;
        if (xmaVar == null) {
            return;
        }
        yma ymaVar = this.j1;
        if (ymaVar == null || !ymaVar.o()) {
            fna fnaVar = this.u2;
            if (fnaVar != null && (kbVar = fnaVar.I) != null && !kbVar.f) {
                Typeface typeface = bm.a;
            }
        } else {
            ymaVar.getEmojiPaddingShown();
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.T1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + bm.M(48.0f);
        }
        FrameLayout frameLayout2 = this.m1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        xmaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void P0() {
        if (this.i2) {
            return;
        }
        boolean z = this.C2;
        uma umaVar = this.w1;
        uma umaVar2 = this.x1;
        uma umaVar3 = z ? umaVar2 : umaVar;
        if (umaVar3.getChildCount() > 0) {
            View childAt = umaVar3.getChildAt(0);
            for (int i = 0; i < umaVar3.getChildCount(); i++) {
                if (umaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = umaVar3.getChildAt(i);
                }
            }
            of9 of9Var = (of9) umaVar3.I(childAt);
            int top = childAt.getTop() - bm.M(8.0f);
            int i2 = (top <= 0 || of9Var == null || of9Var.b() != 0) ? 0 : top;
            if (top < 0 || of9Var == null || of9Var.b() != 0) {
                this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                I0(true);
                top = i2;
            } else {
                this.B2 = childAt.getTop();
                I0(false);
            }
            eg9 eg9Var = this.v1;
            if (eg9Var.getVisibility() == 0) {
                if (eg9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = eg9Var.getChildAt(0);
                for (int i3 = 0; i3 < eg9Var.getChildCount(); i3++) {
                    if (eg9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = eg9Var.getChildAt(i3);
                    }
                }
                of9 of9Var2 = (of9) eg9Var.I(childAt2);
                int top2 = childAt2.getTop() - bm.M(8.0f);
                int i4 = (top2 <= 0 || of9Var2 == null || of9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || of9Var2 == null || of9Var2.b() != 0) {
                    this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    I0(true);
                    top2 = i4;
                } else {
                    this.B2 = childAt2.getTop();
                    I0(false);
                }
                top = bm.X1(eg9Var.getAlpha(), top, top2);
            }
            int i5 = this.g2;
            if (i5 != top) {
                this.h2 = i5;
                float f = top;
                int i6 = (int) (this.k2 + f);
                this.g2 = i6;
                umaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.k2 + f);
                this.g2 = i7;
                umaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.k2);
                this.g2 = i8;
                eg9Var.setTopGlowOffset(i8);
                this.h1.setTranslationY(this.g2 + this.k2);
                this.H1.setTranslationY(this.g2 + this.k2);
                this.b.invalidate();
            }
        }
    }

    public final void Q0() {
        wva wvaVar = this.q1;
        if (wvaVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            wvaVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        uo6 uo6Var = this.L1;
        if (uo6Var.m() == 0) {
            M0(false);
            return;
        }
        ArrayList arrayList = this.E1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.i1.getTag();
        yma ymaVar = this.j1;
        if (tag != null && ymaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < uo6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) uo6Var.n(i2)).id;
            long M1 = mj7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = si3.j(mj7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, uo6Var.m());
        boolean z = i != 0;
        yk3 yk3Var = this.k1;
        yk3Var.g(max, z);
        yk3Var.i(size, j, i != 0);
        M0(true);
        ymaVar.setPadding(0, 0, Math.max(bm.M(84.0f), yk3Var.l()), 0);
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = sv7.r;
        if (i == i3) {
            mna mnaVar = this.B1;
            if (mnaVar != null) {
                mnaVar.E();
            }
            sv7.f(this.a).n(this, i3);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        yma ymaVar = this.j1;
        if (ymaVar != null) {
            bm.w1(ymaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        sv7.f(this.a).n(this, sv7.r);
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            j55 j55Var = this.G2;
            if (j55Var != null) {
                j55Var.a(eyb.u0(eyb.X5, this.H0));
            }
            my0 my0Var = this.c;
            if (my0Var != null) {
                boolean z = bm.B(eyb.u0(eyb.b5, this.H0)) > 0.721f;
                if (z != this.O2) {
                    this.O2 = z;
                    bm.m3(my0Var, z);
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        if (this.t2 != null) {
            z0();
            return;
        }
        yma ymaVar = this.j1;
        if (ymaVar == null || !ymaVar.e) {
            super.onBackPressed();
        } else {
            ymaVar.m(true);
        }
    }

    public final void y0(boolean z) {
        pu4 pu4Var = this.p2;
        n7 n7Var = pu4Var.r;
        n7 n7Var2 = pu4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        uma umaVar = this.w1;
        uma umaVar2 = this.x1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && n7Var2.hasFocus()) || this.D2)) {
            this.r2 = true;
            if (this.t2 == null) {
                bm.W3(umaVar, false, 0.98f, true, true);
                bm.U3(umaVar2, true);
            }
        } else {
            if (this.t2 == null) {
                bm.W3(umaVar, true, 0.98f, true, true);
                bm.U3(umaVar2, false);
            }
            z2 = false;
        }
        if (this.C2 != z2 || z) {
            this.C2 = z2;
            rna rnaVar = this.D1;
            rnaVar.f();
            this.B1.f();
            boolean z3 = this.C2;
            int i = this.B2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((ob6) umaVar2.getLayoutManager()).g1(0, -umaVar2.getPaddingTop());
                } else {
                    ((ob6) umaVar2.getLayoutManager()).g1(0, this.B2 - umaVar2.getPaddingTop());
                }
                rnaVar.E(n7Var2.getText().toString());
                return;
            }
            bc5 bc5Var = this.y1;
            if (i == Integer.MAX_VALUE) {
                bc5Var.g1(0, 0);
            } else {
                bc5Var.g1(0, 0);
            }
        }
    }

    public final void z0() {
        TLRPC.Dialog dialog = this.t2;
        if (dialog != null) {
            View view = null;
            this.t2 = null;
            byte b = 0;
            for (int i = 0; i < E0().getChildCount(); i++) {
                View childAt = E0().getChildAt(i);
                if ((childAt instanceof xna) && ((xna) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            nza nzaVar = this.s2;
            if (nzaVar != null) {
                nzaVar.d();
            }
            E0().setVisibility(0);
            pu4 pu4Var = this.p2;
            pu4Var.setVisibility(0);
            n7 n7Var = pu4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                n7Var.requestFocus();
                bm.H3(n7Var);
            }
            int[] iArr = new int[2];
            nza nzaVar2 = new nza(new vo4(1000.0f));
            oza ozaVar = new oza(0.0f);
            gw1 gw1Var = this.W1;
            ozaVar.b((gw1Var == null || !gw1Var.b) ? 800.0f : 10.0f);
            ozaVar.a(1.0f);
            nzaVar2.m = ozaVar;
            this.s2 = nzaVar2;
            nzaVar2.b(new mma(this, (xna) view, iArr, b));
            this.s2.a(new qx0(this, (byte) 11));
            this.s2.h();
        }
    }

    public void H0(View view) {
    }

    public void G0(uo6 uo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public una(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public una(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, ayb aybVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, aybVar);
    }
}
