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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class gma extends vy0 implements nu7 {
    public static final /* synthetic */ int P2 = 0;
    public final ch4 A1;
    public o8 A2;
    public final yla B1;
    public int B2;
    public final ema C1;
    public boolean C2;
    public final dma D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final ct3 F2;
    public final byte G1;
    public final s45 G2;
    public final gbb H1;
    public final tm0 H2;
    public final Drawable I1;
    public final tm0 I2;
    public final View[] J1;
    public final tm0 J2;
    public final AnimatorSet[] K1;
    public final ic0 K2;
    public final vn6 L1;
    public final rm0 L2;
    public final HashMap M1;
    public final an0 M2;
    public final tla N1;
    public final rm0 N2;
    public int O1;
    public boolean O2;
    public boolean P1;
    public final boolean Q1;
    public boolean R1;
    public final int S1;
    public final FrameLayout T1;
    public final LinearLayout U1;
    public final mi2 V1;
    public final hw1 W1;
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
    public final jla i1;
    public boolean i2;
    public final kla j1;
    public vla j2;
    public final kk3 k1;
    public float k2;
    public final jla l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final ly8 o1;
    public final ce9 o2;
    public final FrameLayout p1;
    public final zt4 p2;
    public final kua q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public zxa s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final rla u2;
    public final ye9 v1;
    public ArrayList v2;
    public final gla w1;
    public TL_stories.StoryItem w2;
    public final gla x1;
    public xv5 x2;
    public final gb5 y1;
    public int y2;
    public final gb5 z1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gma(Context context, hw1 hw1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, ewb ewbVar) {
        super(1, ewbVar, context, true);
        byte b;
        int i;
        gla glaVar;
        gla glaVar2;
        int i2;
        LinearLayout linearLayout;
        final byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.F1 = strArr;
        this.J1 = new View[2];
        this.K1 = new AnimatorSet[2];
        this.L1 = new vn6();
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
        this.x2 = xv5.e;
        this.y2 = 4;
        this.z2 = true;
        this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        am.T(getWindow());
        s45 d = this.V0.d(new ala(this, b5));
        this.G2 = d;
        if (Build.VERSION.SDK_INT < 31 || !uma.f()) {
            this.F2 = null;
            tm0 tm0Var = new tm0(d, d, d);
            tm0Var.j = this.V0;
            this.I2 = tm0Var;
            this.H2 = tm0Var;
            this.J2 = tm0Var;
        } else {
            ct3 ct3Var = new ct3(false);
            this.F2 = ct3Var;
            this.V0.a(ct3Var);
            v45 v45Var = new v45(d);
            v45Var.f = d;
            v45Var.d = ct3Var;
            v45Var.e = -2;
            v45 v45Var2 = new v45(d);
            v45Var2.f = d;
            v45Var2.d = ct3Var;
            v45Var2.e = -3;
            tm0 tm0Var2 = new tm0(v45Var, v45Var, v45Var);
            this.H2 = tm0Var2;
            tm0Var2.k = true;
            int M = ae6.e(262144) ? am.M(8.0f) : am.M(48.0f);
            tm0Var2.d = M;
            tm0Var2.e = M;
            tm0Var2.j = this.V0;
            tm0 tm0Var3 = new tm0(v45Var2, v45Var2, v45Var2);
            this.I2 = tm0Var3;
            tm0Var3.k = true;
            int M2 = am.M(48.0f);
            tm0Var3.d = M2;
            tm0Var3.e = M2;
            y35 y35Var = this.V0;
            tm0Var3.j = y35Var;
            tm0 tm0Var4 = new tm0(d, d, d);
            this.J2 = tm0Var4;
            tm0Var4.j = y35Var;
        }
        this.H0 = ewbVar;
        this.Q1 = z4;
        this.X1 = am.X(context);
        this.Y1 = z3;
        byte b6 = 3;
        if (z3) {
            this.H0 = new d83(b6);
        }
        d.a(jwb.w0(jwb.d6, this.H0));
        this.W1 = hw1Var;
        Drawable e = j10.e(context, R.drawable.sheet_shadow_round);
        this.I1 = e;
        int i5 = jwb.h5;
        this.a0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(jwb.w0(i5, this.H0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.V = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            ca7 ca7Var = (ca7) arrayList.get(0);
            String q = fi3.q(li7.s1(this.a).b2(ca7.B0(ca7Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                xz6.u(sb, li7.s1(this.a).P2, "/", q, "/");
                sb.append(ca7Var.f1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && ca7Var.A2()) {
                    strArr2[0] = j10.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.E1 = arrayList;
        this.D1 = new dma(this, context);
        this.e2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.F = true;
        this.x0 = new pu(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                ca7 ca7Var2 = (ca7) this.E1.get(i6);
                if (ca7Var2.D4()) {
                    this.G1 = (byte) 3;
                } else if (ca7Var2.T3()) {
                    byte b7 = ca7Var2.Z3() ? (byte) 2 : (byte) 1;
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
            tL_channels_exportMessageLink.id = ((ca7) arrayList.get(0)).f1();
            tL_channels_exportMessageLink.channel = li7.s1(this.a).h1(((ca7) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_exportMessageLink, new dr7(this, context, (byte) 26));
        }
        rla rlaVar = new rla(this, context);
        this.u2 = rlaVar;
        this.b = rlaVar;
        rlaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.s0;
        viewGroup.setPadding(i7, 0, i7, this.x2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.h1 = frameLayout;
        frameLayout.setBackground(new sla(this));
        if (this.Y1 && this.f2[1] != null) {
            tla tlaVar = new tla(this, context);
            this.N1 = tlaVar;
            frameLayout.addView(tlaVar, b1f.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        zt4 zt4Var = new zt4(context, this.H0);
        this.p2 = zt4Var;
        lla llaVar = new lla(this, b2);
        n7 n7Var = zt4Var.r;
        n7Var.addTextChangedListener(llaVar);
        n7Var.setHint(jh6.M0(2131745090, null));
        n7Var.setOnEditorActionListener(new t6(this, (byte) 25));
        zt4Var.setCloseButtonOnClickListener(new bla(this, b4));
        frameLayout.addView(zt4Var, b1f.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.q2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = jwb.j5;
        hxb.l(aVar, 5, i8, this.H0);
        hxb.l(aVar, 6, jwb.q5, this.H0);
        hxb.l(aVar, 1, jwb.z6, null);
        hxb.l(aVar, 3, jwb.u8, null);
        aVar.setActionBarMenuOnItemClick(new mv8(this, (byte) 15));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, b1f.e(-1, 58, 83));
        ye9 ye9Var = new ye9(context, this.H0);
        this.v1 = ye9Var;
        gb5 gb5Var = new gb5(4);
        this.z1 = gb5Var;
        ye9Var.setLayoutManager(gb5Var);
        gb5Var.O = new hla(this, b3);
        ye9Var.setOnScrollListener(new ila(this, b3));
        ema emaVar = new ema(this, context);
        this.C1 = emaVar;
        ye9Var.setAdapter(emaVar);
        int i9 = jwb.A5;
        hxb.l(ye9Var, 21, i9, this.H0);
        ye9Var.setVerticalScrollBarEnabled(false);
        ye9Var.setHorizontalScrollBarEnabled(false);
        ye9Var.setOverScrollMode(2);
        ye9Var.setSelectorDrawableColor(0);
        byte b8 = 29;
        ye9Var.setItemSelectorColorProvider(new xw9(b8));
        ye9Var.setPadding(0, 0, 0, am.M(48.0f));
        ye9Var.setClipToPadding(false);
        ye9Var.i(new ks1(b));
        ye9Var.setOnItemClickListener(new me9(this) { // from class: cla
            public final /* synthetic */ gma b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // me9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b4;
                TLRPC.Dialog dialog2 = null;
                gma gmaVar = this.b;
                switch (b9) {
                    case 0:
                        zt4 zt4Var2 = gmaVar.p2;
                        HashMap hashMap = gmaVar.M1;
                        vn6 vn6Var = gmaVar.L1;
                        yla ylaVar = gmaVar.B1;
                        ema emaVar2 = gmaVar.C1;
                        if (emaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = gmaVar.t2;
                            if (dialog3 != null) {
                                vn6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                gmaVar.R0(2);
                                if (gmaVar.C2 || gmaVar.D2) {
                                    if (((TLRPC.Dialog) ylaVar.e.f(dialog3.id)) == null) {
                                        ylaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = ylaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    ylaVar.f();
                                    gmaVar.r2 = false;
                                    zt4Var2.r.setText("");
                                    gmaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < gmaVar.E0().getChildCount(); i11++) {
                                    View childAt = gmaVar.E0().getChildAt(i11);
                                    if (childAt instanceof jma) {
                                        jma jmaVar = (jma) childAt;
                                        if (jmaVar.getCurrentDialog() == gmaVar.t2.id) {
                                            jmaVar.d(null, false, true);
                                            jmaVar.b(true, true);
                                        }
                                    }
                                }
                                gmaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = emaVar2.E(i10);
                            if (E != null && (dialog = gmaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = li7.s1(gmaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = gmaVar.t2;
                                vn6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                gmaVar.R0(2);
                                if (gmaVar.C2 || gmaVar.D2) {
                                    if (((TLRPC.Dialog) ylaVar.e.f(dialog4.id)) == null) {
                                        ylaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = ylaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    ylaVar.f();
                                    gmaVar.r2 = false;
                                    zt4Var2.r.setText("");
                                    gmaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < gmaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = gmaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof jma) {
                                        jma jmaVar2 = (jma) childAt2;
                                        if (jmaVar2.getCurrentDialog() == gmaVar.t2.id) {
                                            jmaVar2.d(E, B2, true);
                                            jmaVar2.b(true, true);
                                        }
                                    }
                                }
                                gmaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = gmaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                gmaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            dma dmaVar = gmaVar.D1;
                            gma gmaVar2 = dmaVar.L;
                            int i14 = dmaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = dmaVar.d.size();
                                    ArrayList arrayList5 = dmaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((ula) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = dmaVar.e.d;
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
                                    gmaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < gmaVar2.v2.size()) {
                                    TLObject tLObject2 = ((xn3) gmaVar2.v2.get(i16)).a;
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
        ye9Var.setVisibility(8);
        this.b.addView(ye9Var, b1f.e(-1, -1, 51));
        gla glaVar3 = new gla(this, context, this.H0, b4);
        this.w1 = glaVar3;
        glaVar3.setSelectorDrawableColor(0);
        glaVar3.setItemSelectorColorProvider(new xw9(b8));
        glaVar3.setPadding(0, 0, 0, am.M(48.0f));
        glaVar3.setClipToPadding(false);
        getContext();
        gb5 gb5Var2 = new gb5(4);
        this.y1 = gb5Var2;
        glaVar3.setLayoutManager(gb5Var2);
        this.K2 = new ic0(this, (byte) 12);
        gb5Var2.O = new hla(this, b4);
        glaVar3.setHorizontalScrollBarEnabled(false);
        glaVar3.setVerticalScrollBarEnabled(false);
        glaVar3.setOverScrollMode(2);
        glaVar3.i(new ks1((byte) 13));
        this.b.addView(glaVar3, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        yla ylaVar = new yla(this, context);
        this.B1 = ylaVar;
        glaVar3.setAdapter(ylaVar);
        hxb.l(glaVar3, 21, i9, this.H0);
        glaVar3.setOnItemClickListener(new me9(this) { // from class: cla
            public final /* synthetic */ gma b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // me9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b2;
                TLRPC.Dialog dialog2 = null;
                gma gmaVar = this.b;
                switch (b9) {
                    case 0:
                        zt4 zt4Var2 = gmaVar.p2;
                        HashMap hashMap = gmaVar.M1;
                        vn6 vn6Var = gmaVar.L1;
                        yla ylaVar2 = gmaVar.B1;
                        ema emaVar2 = gmaVar.C1;
                        if (emaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = gmaVar.t2;
                            if (dialog3 != null) {
                                vn6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                gmaVar.R0(2);
                                if (gmaVar.C2 || gmaVar.D2) {
                                    if (((TLRPC.Dialog) ylaVar2.e.f(dialog3.id)) == null) {
                                        ylaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = ylaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    ylaVar2.f();
                                    gmaVar.r2 = false;
                                    zt4Var2.r.setText("");
                                    gmaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < gmaVar.E0().getChildCount(); i11++) {
                                    View childAt = gmaVar.E0().getChildAt(i11);
                                    if (childAt instanceof jma) {
                                        jma jmaVar = (jma) childAt;
                                        if (jmaVar.getCurrentDialog() == gmaVar.t2.id) {
                                            jmaVar.d(null, false, true);
                                            jmaVar.b(true, true);
                                        }
                                    }
                                }
                                gmaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = emaVar2.E(i10);
                            if (E != null && (dialog = gmaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = li7.s1(gmaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = gmaVar.t2;
                                vn6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                gmaVar.R0(2);
                                if (gmaVar.C2 || gmaVar.D2) {
                                    if (((TLRPC.Dialog) ylaVar2.e.f(dialog4.id)) == null) {
                                        ylaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = ylaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    ylaVar2.f();
                                    gmaVar.r2 = false;
                                    zt4Var2.r.setText("");
                                    gmaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < gmaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = gmaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof jma) {
                                        jma jmaVar2 = (jma) childAt2;
                                        if (jmaVar2.getCurrentDialog() == gmaVar.t2.id) {
                                            jmaVar2.d(E, B2, true);
                                            jmaVar2.b(true, true);
                                        }
                                    }
                                }
                                gmaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = gmaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                gmaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            dma dmaVar = gmaVar.D1;
                            gma gmaVar2 = dmaVar.L;
                            int i14 = dmaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = dmaVar.d.size();
                                    ArrayList arrayList5 = dmaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((ula) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = dmaVar.e.d;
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
                                    gmaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < gmaVar2.v2.size()) {
                                    TLObject tLObject2 = ((xn3) gmaVar2.v2.get(i16)).a;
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
        glaVar3.setOnScrollListener(new ila(this, b4));
        this.V0.b(glaVar3);
        gla glaVar4 = new gla(this, context, this.H0, b2);
        this.x1 = glaVar4;
        glaVar4.setItemSelectorColorProvider(new xw9(b8));
        glaVar4.setSelectorDrawableColor(0);
        glaVar4.setPadding(0, 0, 0, am.M(48.0f));
        glaVar4.setClipToPadding(false);
        getContext();
        ch4 ch4Var = new ch4(4, 0, glaVar4);
        this.A1 = ch4Var;
        glaVar4.setLayoutManager(ch4Var);
        ch4Var.O = new hla(this, b2);
        glaVar4.setOnItemClickListener(new me9(this) { // from class: cla
            public final /* synthetic */ gma b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // me9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b3;
                TLRPC.Dialog dialog2 = null;
                gma gmaVar = this.b;
                switch (b9) {
                    case 0:
                        zt4 zt4Var2 = gmaVar.p2;
                        HashMap hashMap = gmaVar.M1;
                        vn6 vn6Var = gmaVar.L1;
                        yla ylaVar2 = gmaVar.B1;
                        ema emaVar2 = gmaVar.C1;
                        if (emaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = gmaVar.t2;
                            if (dialog3 != null) {
                                vn6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                gmaVar.R0(2);
                                if (gmaVar.C2 || gmaVar.D2) {
                                    if (((TLRPC.Dialog) ylaVar2.e.f(dialog3.id)) == null) {
                                        ylaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = ylaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    ylaVar2.f();
                                    gmaVar.r2 = false;
                                    zt4Var2.r.setText("");
                                    gmaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < gmaVar.E0().getChildCount(); i11++) {
                                    View childAt = gmaVar.E0().getChildAt(i11);
                                    if (childAt instanceof jma) {
                                        jma jmaVar = (jma) childAt;
                                        if (jmaVar.getCurrentDialog() == gmaVar.t2.id) {
                                            jmaVar.d(null, false, true);
                                            jmaVar.b(true, true);
                                        }
                                    }
                                }
                                gmaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = emaVar2.E(i10);
                            if (E != null && (dialog = gmaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = li7.s1(gmaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = gmaVar.t2;
                                vn6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                gmaVar.R0(2);
                                if (gmaVar.C2 || gmaVar.D2) {
                                    if (((TLRPC.Dialog) ylaVar2.e.f(dialog4.id)) == null) {
                                        ylaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = ylaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    ylaVar2.f();
                                    gmaVar.r2 = false;
                                    zt4Var2.r.setText("");
                                    gmaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < gmaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = gmaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof jma) {
                                        jma jmaVar2 = (jma) childAt2;
                                        if (jmaVar2.getCurrentDialog() == gmaVar.t2.id) {
                                            jmaVar2.d(E, B2, true);
                                            jmaVar2.b(true, true);
                                        }
                                    }
                                }
                                gmaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = gmaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                gmaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            dma dmaVar = gmaVar.D1;
                            gma gmaVar2 = dmaVar.L;
                            int i14 = dmaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = dmaVar.d.size();
                                    ArrayList arrayList5 = dmaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((ula) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = dmaVar.e.d;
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
                                    gmaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < gmaVar2.v2.size()) {
                                    TLObject tLObject2 = ((xn3) gmaVar2.v2.get(i16)).a;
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
        glaVar4.setHasFixedSize(true);
        glaVar4.setItemAnimator(null);
        glaVar4.setHorizontalScrollBarEnabled(false);
        glaVar4.setVerticalScrollBarEnabled(false);
        glaVar4.setOnScrollListener(new ila(this, b2));
        glaVar4.i(new ks1((byte) 14));
        glaVar4.setAdapter(this.D1);
        hxb.l(glaVar4, 21, i9, this.H0);
        this.o2 = new ce9(glaVar4, true);
        ao4 ao4Var = new ao4(context, this.H0);
        ao4Var.setViewType(12);
        gbb gbbVar = new gbb(context, ao4Var, 1, this.H0);
        this.H1 = gbbVar;
        gbbVar.addView(ao4Var, 0);
        gbbVar.setAnimateLayoutChange(true);
        gbbVar.e(false, false);
        boolean z5 = this.Y1;
        xxa xxaVar = gbbVar.d;
        if (z5) {
            hxb.X(xxaVar, jwb.ch, this.H0);
        }
        xxaVar.setText(jh6.M0(2131747829, null));
        glaVar4.setEmptyView(gbbVar);
        glaVar4.setHideIfEmpty(false);
        glaVar4.X1 = true;
        glaVar4.Y1 = false;
        this.b.addView(gbbVar, b1f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(glaVar4, b1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        ly8 ly8Var = new ly8((byte) 6, context, this);
        this.o1 = ly8Var;
        this.b.addView(ly8Var, b1f.e(-1, ru7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, am.h1(), 51);
        layoutParams.topMargin = am.M((!this.Y1 || this.f2[1] == null) ? 58.0f : 111.0f);
        this.J1[0] = new View(context);
        View view = this.J1[0];
        int i10 = jwb.V5;
        hxb.h(i10, this.H0, view);
        this.J1[0].setAlpha(0.0f);
        this.J1[0].setTag(1);
        this.b.addView(this.J1[0], layoutParams);
        this.b.addView(frameLayout, b1f.e(-1, (!this.Y1 || this.f2[1] == null) ? 58 : ru7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, am.h1(), 83);
        layoutParams2.bottomMargin = am.M(48.0f);
        this.J1[1] = new View(context);
        hxb.h(i10, this.H0, this.J1[1]);
        this.J1[1].setLayoutParams(layoutParams2);
        if (!this.e2 && this.f2[0] == null) {
            this.J1[1].setAlpha(0.0f);
            glaVar = glaVar3;
            glaVar2 = glaVar4;
        } else if (this.Y1) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.m1 = frameLayout2;
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.p1 = frameLayout3;
            frameLayout2.addView(frameLayout3, b1f.d(-1, -1.0f, ru7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
            LinearLayout linearLayout2 = new LinearLayout(context);
            linearLayout2.setOrientation(0);
            frameLayout3.addView(linearLayout2, b1f.e(-1, -1, ru7.D1));
            LinearLayout linearLayout3 = new LinearLayout(context);
            linearLayout3.setOrientation(0);
            n7f.b(linearLayout3, 0.015f, 1.2f);
            linearLayout3.setOnClickListener(new zka(this, (byte) 4));
            kua kuaVar = new kua(context);
            this.q1 = kuaVar;
            kuaVar.setTextSize(15);
            hxb.W(kuaVar, jwb.Il, this.H0);
            kuaVar.setEllipsizeByGradient(true);
            Q0();
            linearLayout3.addView(kuaVar, b1f.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
            TextView textView = new TextView(context);
            textView.setTextSize(1, 14.0f);
            hxb.X(textView, jwb.G6, this.H0);
            textView.setText(jh6.M0(2131751726, null).toUpperCase());
            textView.setPadding(am.M(9.0f), 0, am.M(9.0f), 0);
            textView.setTypeface(am.o());
            textView.setGravity(17);
            int i11 = jwb.i6;
            pg0 Y = jwb.Y(jwb.w0(i11, this.H0), 4, 4);
            dxb M3 = hxb.M(i11);
            ewb ewbVar2 = this.H0;
            textView.setBackground(Y);
            glaVar2 = glaVar4;
            hxb.j(textView, Y, null, M3, ewbVar2);
            linearLayout3.addView(textView, b1f.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
            textView.setOnClickListener(new zka(this, (byte) 5));
            n7f.a(textView);
            this.b.addView(frameLayout2, b1f.e(-1, 58, 83));
            ArrayList arrayList2 = this.E1;
            if (arrayList2 != null && arrayList2.size() > 0 && ((ca7) this.E1.get(0)).k != null && ((ca7) this.E1.get(0)).k.forwards > 0) {
                final ca7 ca7Var3 = (ca7) this.E1.get(0);
                if (ve2.N(li7.s1(this.a).M0(Long.valueOf(-ca7.B0(ca7Var3.k)))) && !ca7.m3(ca7Var3.k)) {
                    final byte b9 = 0;
                    linearLayout = gp9.j(context, 0);
                    linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: fla
                        public final /* synthetic */ gma b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b10 = b9;
                            ca7 ca7Var4 = ca7Var3;
                            gma gmaVar = this.b;
                            switch (b10) {
                                case 0:
                                    e eVar = gmaVar.W1;
                                    if (eVar == null) {
                                        eVar = LaunchActivity.S();
                                    }
                                    if (eVar != null) {
                                        gmaVar.dismiss();
                                        eVar.presentFragment(new nc7(ca7Var4));
                                        break;
                                    }
                                    break;
                                default:
                                    e eVar2 = gmaVar.W1;
                                    if (eVar2 == null) {
                                        eVar2 = LaunchActivity.S();
                                    }
                                    if (eVar2 != null) {
                                        gmaVar.dismiss();
                                        eVar2.presentFragment(new nc7(ca7Var4));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    linearLayout.setPadding(am.M(8.0f), am.M(4.0f), am.M(8.0f), am.M(4.0f));
                    pg0 Y2 = jwb.Y(jwb.w0(i11, this.H0), 6, 6);
                    dxb M4 = hxb.M(i11);
                    ewb ewbVar3 = this.H0;
                    linearLayout.setBackground(Y2);
                    hxb.j(linearLayout, Y2, null, M4, ewbVar3);
                    n7f.a(linearLayout);
                    ImageView imageView = new ImageView(context);
                    imageView.setImageResource(R.drawable.mini_stats_shares);
                    imageView.setScaleType(ImageView.ScaleType.CENTER);
                    int i12 = jwb.Kl;
                    hxb.s(imageView, i12, this.H0, PorterDuff.Mode.SRC_IN);
                    glaVar = glaVar3;
                    linearLayout.addView(imageView, b1f.p(-2, -2, 0.0f, 16));
                    TextView textView2 = new TextView(context);
                    hxb.X(textView2, i12, this.H0);
                    textView2.setTextSize(1, 15.0f);
                    textView2.setGravity(17);
                    textView2.setText(jh6.E(ca7Var3.k.forwards, ','));
                    linearLayout.addView(textView2, b1f.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                    i2 = 8;
                    linearLayout2.addView(linearLayout3, b1f.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                    if (linearLayout != null) {
                        linearLayout2.addView(linearLayout, b1f.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                    }
                }
            }
            glaVar = glaVar3;
            i2 = 11;
            linearLayout = null;
            linearLayout2.addView(linearLayout3, b1f.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
            if (linearLayout != null) {
            }
        } else {
            glaVar = glaVar3;
            glaVar2 = glaVar4;
            FrameLayout frameLayout4 = new FrameLayout(context);
            this.m1 = frameLayout4;
            FrameLayout frameLayout5 = new FrameLayout(context);
            this.p1 = frameLayout5;
            frameLayout4.addView(frameLayout5, b1f.d(-1, -1.0f, ru7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
            TextView textView3 = new TextView(context);
            int i13 = jwb.i6;
            pg0 Y3 = jwb.Y(jwb.w0(i13, this.H0), 20, 20);
            dxb M5 = hxb.M(i13);
            ewb ewbVar4 = this.H0;
            textView3.setBackground(Y3);
            hxb.j(textView3, Y3, null, M5, ewbVar4);
            hxb.X(textView3, this.Y1 ? jwb.eh : jwb.n5, this.H0);
            textView3.setTextSize(1, 14.0f);
            textView3.setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
            textView3.setTypeface(am.o());
            textView3.setGravity(17);
            if (!this.Y1 || this.f2[1] == null) {
                textView3.setText(jh6.M0(2131751721, null).toUpperCase());
            } else {
                textView3.setText(jh6.M0(2131742958, null).toUpperCase());
            }
            textView3.setOnClickListener(new zka(this, (byte) 6));
            frameLayout5.addView(textView3, b1f.e(-1, -1, ru7.D1));
            this.b.addView(frameLayout4, b1f.e(-1, 58, 87));
            ArrayList arrayList3 = this.E1;
            if (arrayList3 != null && arrayList3.size() > 0 && ((ca7) this.E1.get(0)).k != null && ((ca7) this.E1.get(0)).k.forwards > 0) {
                final ca7 ca7Var4 = (ca7) this.E1.get(0);
                if (ve2.N(li7.s1(this.a).M0(Long.valueOf(-ca7.B0(ca7Var4.k)))) && !ca7.m3(ca7Var4.k)) {
                    LinearLayout linearLayout4 = new LinearLayout(context);
                    this.t1 = linearLayout4;
                    linearLayout4.setOrientation(0);
                    linearLayout4.setGravity(16);
                    pg0 Y4 = jwb.Y(jwb.w0(this.Y1 ? jwb.Tg : i13, this.H0), 20, 20);
                    dxb M6 = hxb.M(this.Y1 ? jwb.Tg : i13);
                    ewb ewbVar5 = this.H0;
                    linearLayout4.setBackground(Y4);
                    hxb.j(linearLayout4, Y4, null, M6, ewbVar5);
                    frameLayout5.addView(linearLayout4, b1f.e(-2, -1, 21));
                    final byte b10 = 1;
                    linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: fla
                        public final /* synthetic */ gma b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b102 = b10;
                            ca7 ca7Var42 = ca7Var4;
                            gma gmaVar = this.b;
                            switch (b102) {
                                case 0:
                                    e eVar = gmaVar.W1;
                                    if (eVar == null) {
                                        eVar = LaunchActivity.S();
                                    }
                                    if (eVar != null) {
                                        gmaVar.dismiss();
                                        eVar.presentFragment(new nc7(ca7Var42));
                                        break;
                                    }
                                    break;
                                default:
                                    e eVar2 = gmaVar.W1;
                                    if (eVar2 == null) {
                                        eVar2 = LaunchActivity.S();
                                    }
                                    if (eVar2 != null) {
                                        gmaVar.dismiss();
                                        eVar2.presentFragment(new nc7(ca7Var42));
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(R.drawable.share_arrow);
                    hxb.s(imageView2, this.Y1 ? jwb.eh : jwb.n5, this.H0, PorterDuff.Mode.MULTIPLY);
                    linearLayout4.addView(imageView2, b1f.t(-2, -1, 16, 20, 0, 0, 0));
                    TextView textView4 = new TextView(context);
                    textView4.setText(String.format("%d", Integer.valueOf(ca7Var4.k.forwards)));
                    textView4.setTextSize(1, 14.0f);
                    hxb.X(textView4, this.Y1 ? jwb.eh : jwb.n5, this.H0);
                    textView4.setGravity(16);
                    textView4.setTypeface(am.o());
                    linearLayout4.addView(textView4, b1f.t(-2, -1, 16, 8, 0, 20, 0));
                }
            }
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.r1 = frameLayout6;
        this.b.addView(frameLayout6, b1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.p1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.s1 = frameLayout7;
        this.b.addView(frameLayout7, b1f.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        jla jlaVar = new jla(this, context, (byte) 0);
        this.i1 = jlaVar;
        jlaVar.setWillNotDraw(false);
        jlaVar.setAlpha(0.0f);
        jlaVar.setVisibility(4);
        this.b.addView(jlaVar, b1f.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        jlaVar.setOnTouchListener(new y52((byte) 20));
        my0 my0Var = this.c;
        boolean z6 = am.B(jwb.w0(jwb.h5, this.H0)) > 0.721f;
        this.O2 = z6;
        am.m3(my0Var, z6);
        kla klaVar = new kla(this, context, rlaVar, this.H0);
        this.j1 = klaVar;
        klaVar.K = true;
        if (this.Y1) {
            hw3 editText = klaVar.getEditText();
            int i14 = jwb.ch;
            editText.setTextColor(jwb.w0(i14, this.H0));
            klaVar.getEditText().setCursorColor(jwb.w0(i14, this.H0));
        }
        klaVar.setHint(jh6.M0(2131745112, null));
        klaVar.v();
        klaVar.setPadding(0, 0, am.M(84.0f), 0);
        jlaVar.addView(klaVar, b1f.e(-1, -2, 51));
        jlaVar.setClipChildren(false);
        jlaVar.setClipToPadding(false);
        klaVar.setClipChildren(false);
        klaVar.getEditText().addTextChangedListener(new lla(this, (byte) 0));
        jla jlaVar2 = new jla(this, context, (byte) 1);
        this.l1 = jlaVar2;
        jlaVar2.setFocusable(true);
        jlaVar2.setFocusableInTouchMode(true);
        jlaVar2.setVisibility(4);
        jlaVar2.setScaleX(0.2f);
        jlaVar2.setScaleY(0.2f);
        jlaVar2.setAlpha(0.0f);
        this.b.addView(jlaVar2, b1f.e(ru7.u1, 50, 85));
        kk3 kk3Var = new kk3(this, context, this.H0);
        this.k1 = kk3Var;
        int M7 = am.M(52.0f);
        int M8 = am.M(38.0f);
        kk3Var.L = M7;
        kk3Var.M = M8;
        float M9 = am.M(1.0f);
        float M10 = am.M(6.0f);
        kk3Var.P = M9;
        kk3Var.Q = M10;
        kk3Var.t0 = true;
        jlaVar2.addView(kk3Var, b1f.g());
        kk3Var.setOnClickListener(new zka(this, (byte) 0));
        kk3Var.setOnLongClickListener(new xt(this, (byte) 16));
        this.a2.setTextSize(am.M(12.0f));
        this.a2.setTypeface(am.o());
        if (num != null) {
            this.S1 = num.intValue();
            FrameLayout frameLayout8 = new FrameLayout(context);
            this.T1 = frameLayout8;
            LinearLayout linearLayout5 = new LinearLayout(context);
            this.U1 = linearLayout5;
            linearLayout5.setPadding(am.M(12.0f), am.M(4.0f), am.M(12.0f), am.M(4.0f));
            linearLayout5.setClipToPadding(false);
            linearLayout5.setOrientation(0);
            int i15 = jwb.i6;
            pg0 Y5 = jwb.Y(jwb.w0(i15, this.H0), 6, 6);
            dxb M11 = hxb.M(i15);
            ewb ewbVar6 = this.H0;
            linearLayout5.setBackground(Y5);
            hxb.j(linearLayout5, Y5, null, M11, ewbVar6);
            mi2 mi2Var = new mi2(24, this.H0, context);
            this.V1 = mi2Var;
            mi2Var.b(jwb.h7, jwb.j7, jwb.k7);
            mi2Var.setDrawUnchecked(true);
            mi2Var.a(false, false);
            mi2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(mi2Var, b1f.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            hxb.X(textView5, i8, this.H0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(jh6.Z(2131743152, am.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, b1f.t(-2, -2, 16, 9, 0, 0, 0));
            n7f.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new zka(this, (byte) 1));
            frameLayout8.addView(linearLayout5, b1f.e(-2, -2, 17));
            if (this.m1 == null) {
                View view2 = new View(context);
                hxb.h(jwb.d7, this.H0, view2);
                frameLayout8.addView(view2, b1f.a(-1.0f, this.Y1 ? 0.66f : 1.0f / am.p, 55));
            }
            this.b.addView(frameLayout8, b1f.e(-1, 58, 83));
            if (this.m1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        an0 an0Var = new an0(this.J2.b(ly8Var, null));
        this.M2 = an0Var;
        if (uma.f()) {
            ae6.e(262144);
        }
        an0Var.b(am.M(72.0f), true);
        rm0 b11 = this.I2.b(this.u2, o2e.f(this.H0));
        this.L2 = b11;
        b11.V = true;
        b11.t(am.M(29.0f), am.M(29.0f), 0.0f, 0.0f);
        b11.v(am.M(32.0f));
        b11.T.g = 0.4f;
        b11.o();
        rm0 b12 = this.H2.b(jlaVar, o2e.f(this.H0));
        this.N2 = b12;
        b12.s(am.M(22.0f));
        b12.r(am.M(9.0f));
        jlaVar.setPadding(am.M(9.0f), am.M(7.0f), am.M(9.0f), am.M(7.0f));
        FrameLayout frameLayout9 = this.p1;
        if (frameLayout9 != null) {
            rm0 b13 = this.H2.b(frameLayout9, o2e.f(this.H0));
            b13.r(am.M(9.0f));
            b13.s(am.M(22.0f));
            this.p1.setBackground(b13);
            this.p1.setPadding(am.M(9.0f), am.M(9.0f), am.M(9.0f), am.M(9.0f));
        }
        FrameLayout frameLayout10 = this.T1;
        if (frameLayout10 != null) {
            rm0 b14 = this.H2.b(frameLayout10, o2e.f(this.H0));
            b14.r(am.M(9.0f));
            b14.s(am.M(22.0f));
            this.T1.setBackground(b14);
            this.T1.setPadding(am.M(9.0f), am.M(9.0f), am.M(9.0f), am.M(9.0f));
        }
        R0(0);
        am3.y4(k5.a(this.a));
        if (ylaVar.d.isEmpty()) {
            ru7.f(this.a).b(this, ru7.r);
        }
        int i16 = this.a;
        byte b15 = 0;
        zk7.a0(i16).a.b(new zt(i16, (int) b15, (Object) new mla(this), (byte) 6));
        rx6.d0(this.a).P0(true);
        this.V0.i(this.b);
        this.V0.a = new ala(this, b15);
        am.T3(1.0f, glaVar, true, false);
        am.T3(1.0f, glaVar2, false, false);
        my0 my0Var2 = this.c;
        ala alaVar = new ala(this, (byte) 1);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(my0Var2, alaVar);
    }

    public static gma B0(Context context, ca7 ca7Var, String str, boolean z, String str2) {
        return new gma(context, ca7Var != null ? ah4.t(ca7Var) : null, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, ewb ewbVar) {
        int w0 = jwb.w0(i, ewbVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            hxb.R(childAt, jwb.Y(w0, i4, i3), null, hxb.M(i), ewbVar);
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
            vla vlaVar = this.j2;
            if ((vlaVar == null || !vlaVar.C()) && (this.X1 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.X1).H0(new s84((byte) 7, z));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final int C0() {
        gla glaVar = this.w1;
        if (glaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = glaVar.getChildAt(0);
        ie9 ie9Var = (ie9) glaVar.H(childAt);
        if (ie9Var == null) {
            return -1000;
        }
        int paddingTop = glaVar.getPaddingTop();
        if (ie9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String D0() {
        String str;
        String[] strArr = this.f2;
        tla tlaVar = this.N1;
        if (tlaVar != null) {
            str = strArr[tlaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
            String str2 = tL_exportedMessageLink != null ? tL_exportedMessageLink.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        mi2 mi2Var = this.V1;
        if (mi2Var != null && mi2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", am.o0(this.S1)).build().toString();
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    @Override // vy0
    public void E() {
        super.E();
        kla klaVar = this.j1;
        if (klaVar != null) {
            klaVar.q();
        }
    }

    public final ye9 E0() {
        return (this.C2 || this.D2) ? this.x1 : this.w1;
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        ye9 ye9Var = this.v1;
        ye9Var.setPivotX(width);
        ye9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        ye9Var.setScaleX(f3);
        ye9Var.setScaleY(f3);
        ye9Var.setAlpha(f);
        ye9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        zt4 zt4Var = this.p2;
        zt4Var.setPivotX(zt4Var.getWidth() / 2.0f);
        zt4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        zt4Var.setScaleX(f6);
        zt4Var.setScaleY(f6);
        zt4Var.setAlpha(f5);
        a aVar = this.q2;
        aVar.getBackButton().setTranslationX((-am.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(am.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(am.M(16.0f) * f5);
        aVar.setAlpha(f);
        ye9Var.getLocationInWindow(iArr);
        float interpolation = r63.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof jma) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < ye9Var.getChildCount(); i2++) {
            View childAt2 = ye9Var.getChildAt(i2);
            if (childAt2 instanceof pma) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((ye9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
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
        animatorSetArr[0].addListener(new pla(this, z, b));
        animatorSetArr[0].start();
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        cma cmaVar;
        if (dialog instanceof xla) {
            H0(view);
            return;
        }
        if (((view instanceof jma) && ((jma) view).G) || ((view instanceof b39) && ((b39) view).o0)) {
            N0(dialog.id, view);
            return;
        }
        ye9 ye9Var = this.v1;
        if (ye9Var.getVisibility() != 8 || (activity = this.X1) == null) {
            return;
        }
        boolean y = fi3.y(dialog.id);
        byte b = this.G1;
        if (y) {
            TLRPC.Chat M0 = li7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if (ve2.T(M0) && !M0.megagroup) {
                TLRPC.Chat M02 = li7.s1(this.a).M0(Long.valueOf(-dialog.id));
                if ((!ve2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M03 = jh6.M0(2131745246, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.S = M03;
                    if (b == 3) {
                        if (ve2.P(10, M0)) {
                            ceVar.U = jh6.M0(2131751043, null);
                        } else {
                            ceVar.U = jh6.M0(2131751044, null);
                        }
                    } else if (b != 2) {
                        ceVar.U = jh6.M0(2131752408, null);
                    } else if (this.e2) {
                        ceVar.U = jh6.M0(2131746245, null);
                    } else if (ve2.P(10, M0)) {
                        ceVar.U = jh6.M0(2131751051, null);
                    } else {
                        ceVar.U = jh6.M0(2131751052, null);
                    }
                    zr8.y(null, 2131747489, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (fi3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M04 = jh6.M0(2131745246, null);
            ce ceVar2 = alertDialog$Builder2.a;
            ceVar2.S = M04;
            if (b == 3) {
                ceVar2.U = jh6.M0(2131743662, null);
            } else if (b != 0) {
                ceVar2.U = jh6.M0(2131746834, null);
            } else {
                ceVar2.U = jh6.M0(2131748834, null);
            }
            zr8.y(null, 2131747489, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        vn6 vn6Var = this.L1;
        if (vn6Var.h(j) >= 0) {
            vn6Var.l(dialog.id);
            this.M1.remove(dialog);
            if (view instanceof b39) {
                ((b39) view).w(false, true);
            } else if (view instanceof jma) {
                ((jma) view).b(false, true);
            }
            R0(1);
        } else {
            TLRPC.User X1 = li7.s1(this.a).X1(Long.valueOf(dialog.id));
            TLRPC.Chat M05 = li7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if ((rjc.w(X1) && (((l = li7.s1(this.a).j4.l(-X1.id)) != null && !l.isEmpty()) || !li7.s1(this.a).j4.e(-X1.id))) || (fi3.y(dialog.id) && (ve2.c0(M05) || (ve2.p0(M05) && ve2.A(this.a, M05, 24))))) {
                this.t2 = dialog;
                this.z1.g1(0, this.g2 - ye9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                nla nlaVar = new nla(this, dialog, atomicReference, view);
                atomicReference.set(new ex8((Object) this, (Object) atomicReference, (Object) nlaVar, (Object) dialog, (byte) 25));
                ru7 f = ru7.f(this.a);
                int i = ru7.v5;
                f.a(nlaVar, i);
                ArrayList l2 = li7.s1(this.a).j4.l(-dialog.id);
                int i2 = this.a;
                if (l2 != null) {
                    nlaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    li7.s1(i2).j4.o(-dialog.id);
                    am.g3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            vn6Var.k(dialog.id, dialog);
            if (view instanceof b39) {
                ((b39) view).w(true, true);
            } else if (view instanceof jma) {
                ((jma) view).b(true, true);
            }
            R0(2);
            long j2 = djc.h(this.a).n;
            if (this.C2) {
                yla ylaVar = this.B1;
                vn6 vn6Var2 = ylaVar.e;
                ArrayList arrayList = ylaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) vn6Var2.f(dialog.id);
                if (dialog2 == null) {
                    ylaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                ylaVar.f();
                this.r2 = false;
                zt4 zt4Var = this.p2;
                zt4Var.r.setText("");
                y0(false);
                am.w1(zt4Var.r);
            }
        }
        dma dmaVar = this.D1;
        if (dmaVar == null || (cmaVar = dmaVar.I) == null) {
            return;
        }
        cmaVar.m(0, cmaVar.b());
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
            vn6 vn6Var = this.L1;
            int m = vn6Var.m();
            jla jlaVar = this.i1;
            kla klaVar = this.j1;
            if (i3 >= m) {
                Editable text = klaVar.getText();
                pw3 pw3Var = klaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = rx6.d0(this.a).Y(charSequenceArr, true, true);
                mi2 mi2Var = this.V1;
                int i4 = (mi2Var == null || !mi2Var.a.q) ? -1 : this.S1;
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i = 0;
                    while (i2 < vn6Var.m()) {
                        long j = vn6Var.j(i2);
                        long M1 = li7.s1(this.a).M1(j);
                        if (M1 <= 0) {
                            M1 = fi3.j(li7.s1(this.a).P2(j));
                        }
                        if (jlaVar.getTag() != null && pw3Var.length() > 0 && M1 > 0) {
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
                    tla tlaVar = this.N1;
                    ?? r9 = tlaVar != null ? tlaVar.e : 0;
                    if (this.w2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < vn6Var.m()) {
                            long j2 = vn6Var.j(i5);
                            long M12 = li7.s1(this.a).M1(j2);
                            if (M12 <= 0) {
                                M12 = fi3.j(li7.s1(this.a).P2(j2));
                            }
                            int i7 = i2;
                            if (this.w2 != null && jlaVar.getTag() != null && pw3Var.length() > 0 && charSequenceArr[i7] != null && M12 > 0) {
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
                            for (int i9 = 0; i9 < vn6Var.m(); i9++) {
                                long j3 = vn6Var.j(i9);
                                long M13 = li7.s1(this.a).M1(j3);
                                if (M13 <= 0) {
                                    M13 = fi3.j(li7.s1(this.a).P2(j3));
                                }
                                if (jlaVar.getTag() != null && pw3Var.length() > 0 && M13 > 0) {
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
                ck.Z(this.a, arrayList, i, new xkc() { // from class: ela
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [ewb] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // xkc
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        ca7 ca7Var;
                        kla klaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        ca7 ca7Var2;
                        gfa b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        ca7 ca7Var3;
                        ca7 ca7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        gma gmaVar = gma.this;
                        String[] strArr2 = gmaVar.F1;
                        jla jlaVar2 = gmaVar.i1;
                        kla klaVar3 = gmaVar.j1;
                        HashMap hashMap3 = gmaVar.M1;
                        Long l3 = 0L;
                        vn6 vn6Var2 = gmaVar.L1;
                        ArrayList arrayList4 = gmaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= vn6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = vn6Var2.j(i15);
                                boolean B2 = li7.s1(gmaVar.a).B2(j7);
                                jla jlaVar3 = jlaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(vn6Var2.f(j7));
                                if (tL_forumTopic2 == null || !B2) {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = fi3.n(tL_forumTopic2.from_id);
                                }
                                if (tL_forumTopic2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    ca7Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    ca7Var3 = new ca7(gmaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (ca7Var3 != null) {
                                    ca7Var3.p = true;
                                }
                                if (jlaVar3.getTag() == null || klaVar3.a.length() <= 0) {
                                    ca7Var4 = ca7Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    ca7Var4 = ca7Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    gfa b2 = gfa.b(charSequence == null ? null : charSequence.toString(), j7, ca7Var4, ca7Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.Q = l5 == null ? 0L : l5.longValue();
                                    b2.R = j6;
                                    ifa.B(gmaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = ifa.B(gmaVar.a).p0(gmaVar.E1, j7, !gmaVar.z2, false, z10, 0, 0, ca7Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (vn6Var2.m() == 1) {
                                    ck.q0(p0, r11, gmaVar.W1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                jlaVar2 = jlaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) vn6Var2.f(longValue2);
                                vn6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!vn6Var2.i()) {
                                gmaVar.G0(vn6Var2, arrayList2.size(), vn6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(vn6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            tla tlaVar2 = gmaVar.N1;
                            ?? r12 = tlaVar2 != null ? tlaVar2.e : 0;
                            if (gmaVar.w2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < vn6Var2.m()) {
                                    long j8 = vn6Var2.j(i17);
                                    boolean B22 = li7.s1(gmaVar.a).B2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(vn6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !B22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = fi3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || B22) {
                                        i13 = i17;
                                        l = l6;
                                        ca7Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        ca7Var2 = new ca7(gmaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (gmaVar.w2 != null) {
                                        if (jlaVar2.getTag() != null && klaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            ca7 ca7Var5 = ca7Var2;
                                            ca7Var2 = ca7Var5;
                                            ifa.B(gmaVar.a).q0(gfa.b(charSequenceArr3[0].toString(), j8, null, ca7Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = gfa.b(null, j8, ca7Var2, ca7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = gmaVar.w2;
                                    } else if (jlaVar2.getTag() == null || klaVar3.a.length() <= 0) {
                                        b = gfa.b(strArr[r12], j8, ca7Var2, ca7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = gfa.b(charSequence2 == null ? null : charSequence2.toString(), j8, ca7Var2, ca7Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.Q = l == null ? 0L : l.longValue();
                                    b.R = j5;
                                    ifa.B(gmaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < vn6Var2.m()) {
                                    long j9 = vn6Var2.j(i18);
                                    boolean B23 = li7.s1(gmaVar.a).B2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(vn6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !B23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = fi3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || B23) {
                                        z3 = z14;
                                        c = 0;
                                        ca7Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        ca7Var = new ca7(gmaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (jlaVar2.getTag() == null || klaVar3.a.length() <= 0) {
                                        klaVar2 = klaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        gfa b3 = gfa.b(charSequence3 == null ? null : charSequence3.toString(), j9, ca7Var, ca7Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            klaVar2 = klaVar3;
                                            longValue = 0;
                                        } else {
                                            klaVar2 = klaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.Q = longValue;
                                        b3.R = j4;
                                        ifa.B(gmaVar.a).q0(b3);
                                    }
                                    ca7 ca7Var6 = ca7Var;
                                    gfa b4 = gfa.b(strArr2[r12], j9, ca7Var6, ca7Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.Q = l7 == null ? 0L : l7.longValue();
                                    b4.R = j4;
                                    ifa.B(gmaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    klaVar3 = klaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                gmaVar.G0(vn6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(vn6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            gmaVar.G0(vn6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(vn6Var2.n(i11)), !z2);
                        }
                        vla vlaVar = gmaVar.j2;
                        if (vlaVar != null) {
                            vlaVar.y();
                        }
                        gmaVar.dismiss();
                    }
                });
                return;
            }
            if (ck.h(getContext(), this.a, vn6Var.j(i3), jlaVar.getTag() != null && klaVar.a.length() > 0)) {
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
        jla jlaVar = this.i1;
        byte b = 1;
        if (z == (jlaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.u1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        jlaVar.setTag(z ? 1 : null);
        kla klaVar = this.j1;
        if (klaVar.getEditText().isFocused()) {
            am.w1(klaVar.getEditText());
        }
        klaVar.m(true);
        FrameLayout frameLayout = this.T1;
        jla jlaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            jlaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            jlaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = qpc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = qpc.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.u1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(jlaVar, (Property<jla, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(jlaVar2, (Property<jla, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(jlaVar2, (Property<jla, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(jlaVar2, (Property<jla, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            arrayList.add(ObjectAnimator.ofFloat(this.J1[1], (Property<View, Float>) property, z ? 1.0f : 0.0f));
        }
        FrameLayout frameLayout3 = this.p1;
        if (frameLayout3 != null) {
            Property property2 = View.TRANSLATION_Y;
            if (this.Y1 && z) {
                f = am.M(this.U1 != null ? 5.0f : 16.0f);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property2, f));
        }
        this.u1.playTogether(arrayList);
        this.u1.setInterpolator(new DecelerateInterpolator());
        this.u1.setDuration(180L);
        this.u1.addListener(new pla(this, z, b));
        this.u1.start();
    }

    public final void N0(long j, View view) {
        int i = -this.y2;
        this.y2 = i;
        am.D3(i, view, null);
        gy0.E.a();
        String r = j >= 0 ? rjc.r(li7.s1(this.a).X1(Long.valueOf(j))) : "";
        boolean N3 = li7.s1(this.a).N3();
        ewb ewbVar = this.H0;
        byte b = 1;
        FrameLayout frameLayout = this.r1;
        (N3 ? new m41(frameLayout, ewbVar).Q(R.raw.star_premium_2, 36, am.V2(jh6.a0(null, null, 2131743334, r))) : new m41(frameLayout, ewbVar).K(R.raw.star_premium_2, am.V2(jh6.a0(null, null, 2131743334, r)), jh6.M0(2131743333, null), new bla(this, b))).j();
    }

    public final void O0() {
        jb jbVar;
        jla jlaVar = this.i1;
        if (jlaVar == null) {
            return;
        }
        kla klaVar = this.j1;
        if (klaVar == null || !klaVar.o()) {
            rla rlaVar = this.u2;
            if (rlaVar != null && (jbVar = rlaVar.I) != null && !jbVar.f) {
                Typeface typeface = am.a;
            }
        } else {
            klaVar.getEmojiPaddingShown();
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.T1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + am.M(48.0f);
        }
        FrameLayout frameLayout2 = this.m1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        jlaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void P0() {
        if (this.i2) {
            return;
        }
        boolean z = this.C2;
        gla glaVar = this.w1;
        gla glaVar2 = this.x1;
        gla glaVar3 = z ? glaVar2 : glaVar;
        if (glaVar3.getChildCount() > 0) {
            View childAt = glaVar3.getChildAt(0);
            for (int i = 0; i < glaVar3.getChildCount(); i++) {
                if (glaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = glaVar3.getChildAt(i);
                }
            }
            ie9 ie9Var = (ie9) glaVar3.H(childAt);
            int top = childAt.getTop() - am.M(8.0f);
            int i2 = (top <= 0 || ie9Var == null || ie9Var.b() != 0) ? 0 : top;
            if (top < 0 || ie9Var == null || ie9Var.b() != 0) {
                this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                I0(true);
                top = i2;
            } else {
                this.B2 = childAt.getTop();
                I0(false);
            }
            ye9 ye9Var = this.v1;
            if (ye9Var.getVisibility() == 0) {
                if (ye9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = ye9Var.getChildAt(0);
                for (int i3 = 0; i3 < ye9Var.getChildCount(); i3++) {
                    if (ye9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = ye9Var.getChildAt(i3);
                    }
                }
                ie9 ie9Var2 = (ie9) ye9Var.H(childAt2);
                int top2 = childAt2.getTop() - am.M(8.0f);
                int i4 = (top2 <= 0 || ie9Var2 == null || ie9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || ie9Var2 == null || ie9Var2.b() != 0) {
                    this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    I0(true);
                    top2 = i4;
                } else {
                    this.B2 = childAt2.getTop();
                    I0(false);
                }
                top = am.X1(ye9Var.getAlpha(), top, top2);
            }
            int i5 = this.g2;
            if (i5 != top) {
                this.h2 = i5;
                float f = top;
                int i6 = (int) (this.k2 + f);
                this.g2 = i6;
                glaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.k2 + f);
                this.g2 = i7;
                glaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.k2);
                this.g2 = i8;
                ye9Var.setTopGlowOffset(i8);
                this.h1.setTranslationY(this.g2 + this.k2);
                this.H1.setTranslationY(this.g2 + this.k2);
                this.b.invalidate();
            }
        }
    }

    public final void Q0() {
        kua kuaVar = this.q1;
        if (kuaVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            kuaVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        vn6 vn6Var = this.L1;
        if (vn6Var.m() == 0) {
            M0(false);
            return;
        }
        ArrayList arrayList = this.E1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.i1.getTag();
        kla klaVar = this.j1;
        if (tag != null && klaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < vn6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) vn6Var.n(i2)).id;
            long M1 = li7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = fi3.j(li7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, vn6Var.m());
        boolean z = i != 0;
        kk3 kk3Var = this.k1;
        kk3Var.g(max, z);
        kk3Var.i(size, j, i != 0);
        M0(true);
        klaVar.setPadding(0, 0, Math.max(am.M(84.0f), kk3Var.l()), 0);
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ru7.r;
        if (i == i3) {
            yla ylaVar = this.B1;
            if (ylaVar != null) {
                ylaVar.E();
            }
            ru7.f(this.a).n(this, i3);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        kla klaVar = this.j1;
        if (klaVar != null) {
            am.w1(klaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        ru7.f(this.a).n(this, ru7.r);
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            s45 s45Var = this.G2;
            if (s45Var != null) {
                s45Var.a(jwb.w0(jwb.d6, this.H0));
            }
            my0 my0Var = this.c;
            if (my0Var != null) {
                boolean z = am.B(jwb.w0(jwb.h5, this.H0)) > 0.721f;
                if (z != this.O2) {
                    this.O2 = z;
                    am.m3(my0Var, z);
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        if (this.t2 != null) {
            z0();
            return;
        }
        kla klaVar = this.j1;
        if (klaVar == null || !klaVar.e) {
            super.onBackPressed();
        } else {
            klaVar.m(true);
        }
    }

    public final void y0(boolean z) {
        zt4 zt4Var = this.p2;
        n7 n7Var = zt4Var.r;
        n7 n7Var2 = zt4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        gla glaVar = this.w1;
        gla glaVar2 = this.x1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && n7Var2.hasFocus()) || this.D2)) {
            this.r2 = true;
            if (this.t2 == null) {
                am.W3(glaVar, false, 0.98f, true, true);
                am.U3(glaVar2, true);
            }
        } else {
            if (this.t2 == null) {
                am.W3(glaVar, true, 0.98f, true, true);
                am.U3(glaVar2, false);
            }
            z2 = false;
        }
        if (this.C2 != z2 || z) {
            this.C2 = z2;
            dma dmaVar = this.D1;
            dmaVar.f();
            this.B1.f();
            boolean z3 = this.C2;
            int i = this.B2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((pa6) glaVar2.getLayoutManager()).g1(0, -glaVar2.getPaddingTop());
                } else {
                    ((pa6) glaVar2.getLayoutManager()).g1(0, this.B2 - glaVar2.getPaddingTop());
                }
                dmaVar.E(n7Var2.getText().toString());
                return;
            }
            gb5 gb5Var = this.y1;
            if (i == Integer.MAX_VALUE) {
                gb5Var.g1(0, 0);
            } else {
                gb5Var.g1(0, 0);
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
                if ((childAt instanceof jma) && ((jma) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            zxa zxaVar = this.s2;
            if (zxaVar != null) {
                zxaVar.d();
            }
            E0().setVisibility(0);
            zt4 zt4Var = this.p2;
            zt4Var.setVisibility(0);
            n7 n7Var = zt4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                n7Var.requestFocus();
                am.H3(n7Var);
            }
            int[] iArr = new int[2];
            zxa zxaVar2 = new zxa(new eo4(1000.0f));
            aya ayaVar = new aya(0.0f);
            hw1 hw1Var = this.W1;
            ayaVar.b((hw1Var == null || !hw1Var.b) ? 800.0f : 10.0f);
            ayaVar.a(1.0f);
            zxaVar2.m = ayaVar;
            this.s2 = zxaVar2;
            zxaVar2.b(new yka(this, (jma) view, iArr, b));
            this.s2.a(new qx0(this, (byte) 11));
            this.s2.h();
        }
    }

    public void H0(View view) {
    }

    public void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public gma(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public gma(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, ewb ewbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, ewbVar);
    }
}
