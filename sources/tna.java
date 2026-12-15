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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class tna extends vy0 implements nv7 {
    public static final /* synthetic */ int P2 = 0;
    public final rh4 A1;
    public o8 A2;
    public final lna B1;
    public int B2;
    public final rna C1;
    public boolean C2;
    public final qna D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final st3 F2;
    public final byte G1;
    public final i55 G2;
    public final wcb H1;
    public final tm0 H2;
    public final Drawable I1;
    public final tm0 I2;
    public final View[] J1;
    public final tm0 J2;
    public final AnimatorSet[] K1;
    public final jc0 K2;
    public final to6 L1;
    public final rm0 L2;
    public final HashMap M1;
    public final an0 M2;
    public final gna N1;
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
    public final wma i1;
    public boolean i2;
    public final xma j1;
    public ina j2;
    public final yk3 k1;
    public float k2;
    public final wma l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final pz8 o1;
    public final hf9 o2;
    public final FrameLayout p1;
    public final ou4 p2;
    public final vva q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public mza s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final ena u2;
    public final dg9 v1;
    public ArrayList v2;
    public final tma w1;
    public TL_stories.StoryItem w2;
    public final tma x1;
    public uw5 x2;
    public final ac5 y1;
    public int y2;
    public final ac5 z1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tna(Context context, gw1 gw1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, yxb yxbVar) {
        super(1, yxbVar, context, true);
        byte b;
        int i;
        float f;
        tma tmaVar;
        tma tmaVar2;
        int i2;
        LinearLayout linearLayout;
        final byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.F1 = strArr;
        this.J1 = new View[2];
        this.K1 = new AnimatorSet[2];
        this.L1 = new to6();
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
        this.x2 = uw5.e;
        this.y2 = 4;
        this.z2 = true;
        this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        bm.T(getWindow());
        i55 d = this.V0.d(new nma(this, b5));
        this.G2 = d;
        if (Build.VERSION.SDK_INT < 31 || !goa.f()) {
            this.F2 = null;
            tm0 tm0Var = new tm0(d, d, d);
            tm0Var.j = this.V0;
            this.I2 = tm0Var;
            this.H2 = tm0Var;
            this.J2 = tm0Var;
        } else {
            st3 st3Var = new st3(false);
            this.F2 = st3Var;
            this.V0.a(st3Var);
            m55 m55Var = new m55(d);
            m55Var.f = d;
            m55Var.d = st3Var;
            m55Var.e = -2;
            m55 m55Var2 = new m55(d);
            m55Var2.f = d;
            m55Var2.d = st3Var;
            m55Var2.e = -3;
            tm0 tm0Var2 = new tm0(m55Var, m55Var, m55Var);
            this.H2 = tm0Var2;
            tm0Var2.k = true;
            int M = ye6.e(262144) ? bm.M(8.0f) : bm.M(48.0f);
            tm0Var2.d = M;
            tm0Var2.e = M;
            tm0Var2.j = this.V0;
            tm0 tm0Var3 = new tm0(m55Var2, m55Var2, m55Var2);
            this.I2 = tm0Var3;
            tm0Var3.k = true;
            int M2 = bm.M(48.0f);
            tm0Var3.d = M2;
            tm0Var3.e = M2;
            l45 l45Var = this.V0;
            tm0Var3.j = l45Var;
            tm0 tm0Var4 = new tm0(d, d, d);
            this.J2 = tm0Var4;
            tm0Var4.j = l45Var;
        }
        this.H0 = yxbVar;
        this.Q1 = z4;
        this.X1 = bm.X(context);
        this.Y1 = z3;
        byte b6 = 3;
        if (z3) {
            this.H0 = new r83(b6);
        }
        d.a(cyb.u0(cyb.X5, this.H0));
        this.W1 = gw1Var;
        Drawable e = o40.e(context, R.drawable.sheet_shadow_round);
        this.I1 = e;
        int i5 = cyb.b5;
        this.a0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(cyb.u0(i5, this.H0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.V = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            ab7 ab7Var = (ab7) arrayList.get(0);
            String q = si3.q(lj7.s1(this.a).b2(ab7.B0(ab7Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                d37.u(sb, lj7.s1(this.a).P2, "/", q, "/");
                sb.append(ab7Var.f1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && ab7Var.B2()) {
                    strArr2[0] = o40.l(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.E1 = arrayList;
        this.D1 = new qna(this, context);
        this.e2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.F = true;
        this.x0 = new qu(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                ab7 ab7Var2 = (ab7) this.E1.get(i6);
                if (ab7Var2.E4()) {
                    this.G1 = (byte) 3;
                } else if (ab7Var2.U3()) {
                    byte b7 = ab7Var2.a4() ? (byte) 2 : (byte) 1;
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
            tL_channels_exportMessageLink.id = ((ab7) arrayList.get(0)).f1();
            tL_channels_exportMessageLink.channel = lj7.s1(this.a).h1(((ab7) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_exportMessageLink, new cs7(this, context, (byte) 26));
        }
        ena enaVar = new ena(this, context);
        this.u2 = enaVar;
        this.b = enaVar;
        enaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.s0;
        viewGroup.setPadding(i7, 0, i7, this.x2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.h1 = frameLayout;
        frameLayout.setBackground(new fna(this));
        if (this.Y1 && this.f2[1] != null) {
            gna gnaVar = new gna(this, context);
            this.N1 = gnaVar;
            frameLayout.addView(gnaVar, h3f.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        ou4 ou4Var = new ou4(context, this.H0);
        this.p2 = ou4Var;
        yma ymaVar = new yma(this, b2);
        n7 n7Var = ou4Var.r;
        n7Var.addTextChangedListener(ymaVar);
        n7Var.setHint(hi6.M0(2131745074, null));
        n7Var.setOnEditorActionListener(new t6(this, (byte) 25));
        ou4Var.setCloseButtonOnClickListener(new oma(this, b4));
        frameLayout.addView(ou4Var, h3f.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.q2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = cyb.d5;
        ezb.l(aVar, 5, i8, this.H0);
        ezb.l(aVar, 6, cyb.k5, this.H0);
        ezb.l(aVar, 1, cyb.t6, null);
        ezb.l(aVar, 3, cyb.o8, null);
        aVar.setActionBarMenuOnItemClick(new ow8(this, (byte) 15));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, h3f.e(-1, 58, 83));
        dg9 dg9Var = new dg9(context, this.H0);
        this.v1 = dg9Var;
        ac5 ac5Var = new ac5(4);
        this.z1 = ac5Var;
        dg9Var.setLayoutManager(ac5Var);
        ac5Var.O = new uma(this, b3);
        dg9Var.setOnScrollListener(new vma(this, b3));
        rna rnaVar = new rna(this, context);
        this.C1 = rnaVar;
        dg9Var.setAdapter(rnaVar);
        int i9 = cyb.u5;
        ezb.l(dg9Var, 21, i9, this.H0);
        dg9Var.setVerticalScrollBarEnabled(false);
        dg9Var.setHorizontalScrollBarEnabled(false);
        dg9Var.setOverScrollMode(2);
        dg9Var.setSelectorDrawableColor(0);
        dg9Var.setItemSelectorColorProvider(new jja(b2));
        dg9Var.setPadding(0, 0, 0, bm.M(48.0f));
        dg9Var.setClipToPadding(false);
        dg9Var.i(new js1(b));
        dg9Var.setOnItemClickListener(new rf9(this) { // from class: pma
            public final /* synthetic */ tna b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // rf9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b8 = b4;
                TLRPC.Dialog dialog2 = null;
                tna tnaVar = this.b;
                switch (b8) {
                    case 0:
                        ou4 ou4Var2 = tnaVar.p2;
                        HashMap hashMap = tnaVar.M1;
                        to6 to6Var = tnaVar.L1;
                        lna lnaVar = tnaVar.B1;
                        rna rnaVar2 = tnaVar.C1;
                        if (rnaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = tnaVar.t2;
                            if (dialog3 != null) {
                                to6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                tnaVar.R0(2);
                                if (tnaVar.C2 || tnaVar.D2) {
                                    if (((TLRPC.Dialog) lnaVar.e.f(dialog3.id)) == null) {
                                        lnaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = lnaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    lnaVar.f();
                                    tnaVar.r2 = false;
                                    ou4Var2.r.setText("");
                                    tnaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < tnaVar.E0().getChildCount(); i11++) {
                                    View childAt = tnaVar.E0().getChildAt(i11);
                                    if (childAt instanceof wna) {
                                        wna wnaVar = (wna) childAt;
                                        if (wnaVar.getCurrentDialog() == tnaVar.t2.id) {
                                            wnaVar.d(null, false, true);
                                            wnaVar.b(true, true);
                                        }
                                    }
                                }
                                tnaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = rnaVar2.E(i10);
                            if (E != null && (dialog = tnaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = lj7.s1(tnaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = tnaVar.t2;
                                to6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                tnaVar.R0(2);
                                if (tnaVar.C2 || tnaVar.D2) {
                                    if (((TLRPC.Dialog) lnaVar.e.f(dialog4.id)) == null) {
                                        lnaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = lnaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    lnaVar.f();
                                    tnaVar.r2 = false;
                                    ou4Var2.r.setText("");
                                    tnaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < tnaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = tnaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof wna) {
                                        wna wnaVar2 = (wna) childAt2;
                                        if (wnaVar2.getCurrentDialog() == tnaVar.t2.id) {
                                            wnaVar2.d(E, B2, true);
                                            wnaVar2.b(true, true);
                                        }
                                    }
                                }
                                tnaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = tnaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                tnaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            qna qnaVar = tnaVar.D1;
                            tna tnaVar2 = qnaVar.L;
                            int i14 = qnaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = qnaVar.d.size();
                                    ArrayList arrayList5 = qnaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((hna) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = qnaVar.e.d;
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
                                    tnaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < tnaVar2.v2.size()) {
                                    TLObject tLObject2 = ((ko3) tnaVar2.v2.get(i16)).a;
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
        dg9Var.setVisibility(8);
        this.b.addView(dg9Var, h3f.e(-1, -1, 51));
        tma tmaVar3 = new tma(this, context, this.H0, b4);
        this.w1 = tmaVar3;
        tmaVar3.setSelectorDrawableColor(0);
        tmaVar3.setItemSelectorColorProvider(new jja(b2));
        tmaVar3.setPadding(0, 0, 0, bm.M(48.0f));
        tmaVar3.setClipToPadding(false);
        getContext();
        ac5 ac5Var2 = new ac5(4);
        this.y1 = ac5Var2;
        tmaVar3.setLayoutManager(ac5Var2);
        this.K2 = new jc0(this, (byte) 12);
        ac5Var2.O = new uma(this, b4);
        tmaVar3.setHorizontalScrollBarEnabled(false);
        tmaVar3.setVerticalScrollBarEnabled(false);
        tmaVar3.setOverScrollMode(2);
        tmaVar3.i(new js1((byte) 13));
        this.b.addView(tmaVar3, h3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        lna lnaVar = new lna(this, context);
        this.B1 = lnaVar;
        tmaVar3.setAdapter(lnaVar);
        ezb.l(tmaVar3, 21, i9, this.H0);
        tmaVar3.setOnItemClickListener(new rf9(this) { // from class: pma
            public final /* synthetic */ tna b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // rf9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b8 = b2;
                TLRPC.Dialog dialog2 = null;
                tna tnaVar = this.b;
                switch (b8) {
                    case 0:
                        ou4 ou4Var2 = tnaVar.p2;
                        HashMap hashMap = tnaVar.M1;
                        to6 to6Var = tnaVar.L1;
                        lna lnaVar2 = tnaVar.B1;
                        rna rnaVar2 = tnaVar.C1;
                        if (rnaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = tnaVar.t2;
                            if (dialog3 != null) {
                                to6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                tnaVar.R0(2);
                                if (tnaVar.C2 || tnaVar.D2) {
                                    if (((TLRPC.Dialog) lnaVar2.e.f(dialog3.id)) == null) {
                                        lnaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = lnaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    lnaVar2.f();
                                    tnaVar.r2 = false;
                                    ou4Var2.r.setText("");
                                    tnaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < tnaVar.E0().getChildCount(); i11++) {
                                    View childAt = tnaVar.E0().getChildAt(i11);
                                    if (childAt instanceof wna) {
                                        wna wnaVar = (wna) childAt;
                                        if (wnaVar.getCurrentDialog() == tnaVar.t2.id) {
                                            wnaVar.d(null, false, true);
                                            wnaVar.b(true, true);
                                        }
                                    }
                                }
                                tnaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = rnaVar2.E(i10);
                            if (E != null && (dialog = tnaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = lj7.s1(tnaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = tnaVar.t2;
                                to6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                tnaVar.R0(2);
                                if (tnaVar.C2 || tnaVar.D2) {
                                    if (((TLRPC.Dialog) lnaVar2.e.f(dialog4.id)) == null) {
                                        lnaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = lnaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    lnaVar2.f();
                                    tnaVar.r2 = false;
                                    ou4Var2.r.setText("");
                                    tnaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < tnaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = tnaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof wna) {
                                        wna wnaVar2 = (wna) childAt2;
                                        if (wnaVar2.getCurrentDialog() == tnaVar.t2.id) {
                                            wnaVar2.d(E, B2, true);
                                            wnaVar2.b(true, true);
                                        }
                                    }
                                }
                                tnaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = tnaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                tnaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            qna qnaVar = tnaVar.D1;
                            tna tnaVar2 = qnaVar.L;
                            int i14 = qnaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = qnaVar.d.size();
                                    ArrayList arrayList5 = qnaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((hna) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = qnaVar.e.d;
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
                                    tnaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < tnaVar2.v2.size()) {
                                    TLObject tLObject2 = ((ko3) tnaVar2.v2.get(i16)).a;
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
        tmaVar3.setOnScrollListener(new vma(this, b4));
        this.V0.b(tmaVar3);
        tma tmaVar4 = new tma(this, context, this.H0, b2);
        this.x1 = tmaVar4;
        tmaVar4.setItemSelectorColorProvider(new jja(b2));
        tmaVar4.setSelectorDrawableColor(0);
        tmaVar4.setPadding(0, 0, 0, bm.M(48.0f));
        tmaVar4.setClipToPadding(false);
        getContext();
        rh4 rh4Var = new rh4(4, 0, tmaVar4);
        this.A1 = rh4Var;
        tmaVar4.setLayoutManager(rh4Var);
        rh4Var.O = new uma(this, b2);
        tmaVar4.setOnItemClickListener(new rf9(this) { // from class: pma
            public final /* synthetic */ tna b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // rf9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b8 = b3;
                TLRPC.Dialog dialog2 = null;
                tna tnaVar = this.b;
                switch (b8) {
                    case 0:
                        ou4 ou4Var2 = tnaVar.p2;
                        HashMap hashMap = tnaVar.M1;
                        to6 to6Var = tnaVar.L1;
                        lna lnaVar2 = tnaVar.B1;
                        rna rnaVar2 = tnaVar.C1;
                        if (rnaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = tnaVar.t2;
                            if (dialog3 != null) {
                                to6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                tnaVar.R0(2);
                                if (tnaVar.C2 || tnaVar.D2) {
                                    if (((TLRPC.Dialog) lnaVar2.e.f(dialog3.id)) == null) {
                                        lnaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = lnaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    lnaVar2.f();
                                    tnaVar.r2 = false;
                                    ou4Var2.r.setText("");
                                    tnaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < tnaVar.E0().getChildCount(); i11++) {
                                    View childAt = tnaVar.E0().getChildAt(i11);
                                    if (childAt instanceof wna) {
                                        wna wnaVar = (wna) childAt;
                                        if (wnaVar.getCurrentDialog() == tnaVar.t2.id) {
                                            wnaVar.d(null, false, true);
                                            wnaVar.b(true, true);
                                        }
                                    }
                                }
                                tnaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = rnaVar2.E(i10);
                            if (E != null && (dialog = tnaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = lj7.s1(tnaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = tnaVar.t2;
                                to6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                tnaVar.R0(2);
                                if (tnaVar.C2 || tnaVar.D2) {
                                    if (((TLRPC.Dialog) lnaVar2.e.f(dialog4.id)) == null) {
                                        lnaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = lnaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    lnaVar2.f();
                                    tnaVar.r2 = false;
                                    ou4Var2.r.setText("");
                                    tnaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < tnaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = tnaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof wna) {
                                        wna wnaVar2 = (wna) childAt2;
                                        if (wnaVar2.getCurrentDialog() == tnaVar.t2.id) {
                                            wnaVar2.d(E, B2, true);
                                            wnaVar2.b(true, true);
                                        }
                                    }
                                }
                                tnaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = tnaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                tnaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            qna qnaVar = tnaVar.D1;
                            tna tnaVar2 = qnaVar.L;
                            int i14 = qnaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = qnaVar.d.size();
                                    ArrayList arrayList5 = qnaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((hna) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = qnaVar.e.d;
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
                                    tnaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < tnaVar2.v2.size()) {
                                    TLObject tLObject2 = ((ko3) tnaVar2.v2.get(i16)).a;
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
        tmaVar4.setHasFixedSize(true);
        tmaVar4.setItemAnimator(null);
        tmaVar4.setHorizontalScrollBarEnabled(false);
        tmaVar4.setVerticalScrollBarEnabled(false);
        tmaVar4.setOnScrollListener(new vma(this, b2));
        tmaVar4.i(new js1((byte) 14));
        tmaVar4.setAdapter(this.D1);
        ezb.l(tmaVar4, 21, i9, this.H0);
        this.o2 = new hf9(tmaVar4, true);
        qo4 qo4Var = new qo4(context, this.H0);
        qo4Var.setViewType(12);
        wcb wcbVar = new wcb(context, qo4Var, 1, this.H0);
        this.H1 = wcbVar;
        wcbVar.addView(qo4Var, 0);
        wcbVar.setAnimateLayoutChange(true);
        wcbVar.e(false, false);
        boolean z5 = this.Y1;
        kza kzaVar = wcbVar.d;
        if (z5) {
            ezb.X(kzaVar, cyb.Wg, this.H0);
        }
        kzaVar.setText(hi6.M0(2131747813, null));
        tmaVar4.setEmptyView(wcbVar);
        tmaVar4.setHideIfEmpty(false);
        tmaVar4.X1 = true;
        tmaVar4.Y1 = false;
        this.b.addView(wcbVar, h3f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(tmaVar4, h3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        pz8 pz8Var = new pz8((byte) 6, context, this);
        this.o1 = pz8Var;
        this.b.addView(pz8Var, h3f.e(-1, rv7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.h1(), 51);
        layoutParams.topMargin = bm.M((!this.Y1 || this.f2[1] == null) ? 58.0f : 111.0f);
        this.J1[0] = new View(context);
        View view = this.J1[0];
        int i10 = cyb.P5;
        ezb.h(i10, this.H0, view);
        this.J1[0].setAlpha(0.0f);
        this.J1[0].setTag(1);
        this.b.addView(this.J1[0], layoutParams);
        this.b.addView(frameLayout, h3f.e(-1, (!this.Y1 || this.f2[1] == null) ? 58 : rv7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, bm.h1(), 83);
        layoutParams2.bottomMargin = bm.M(48.0f);
        this.J1[1] = new View(context);
        ezb.h(i10, this.H0, this.J1[1]);
        this.J1[1].setLayoutParams(layoutParams2);
        if (this.e2 || this.f2[0] != null) {
            f = 4.0f;
            if (this.Y1) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.m1 = frameLayout2;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.p1 = frameLayout3;
                frameLayout2.addView(frameLayout3, h3f.d(-1, -1.0f, rv7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, h3f.e(-1, -1, rv7.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                r9f.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new mma(this, (byte) 4));
                vva vvaVar = new vva(context);
                this.q1 = vvaVar;
                vvaVar.setTextSize(15);
                ezb.W(vvaVar, cyb.Cl, this.H0);
                vvaVar.setEllipsizeByGradient(true);
                Q0();
                linearLayout3.addView(vvaVar, h3f.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                ezb.X(textView, cyb.A6, this.H0);
                textView.setText(hi6.M0(2131751726, null).toUpperCase());
                textView.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
                textView.setTypeface(bm.o());
                textView.setGravity(17);
                int i11 = cyb.c6;
                wv9 V = cyb.V(cyb.u0(i11, this.H0), 4, 4);
                azb M3 = ezb.M(i11);
                yxb yxbVar2 = this.H0;
                textView.setBackground(V);
                tmaVar2 = tmaVar4;
                ezb.j(textView, V, null, M3, yxbVar2);
                linearLayout3.addView(textView, h3f.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new mma(this, (byte) 5));
                r9f.a(textView);
                this.b.addView(frameLayout2, h3f.e(-1, 58, 83));
                ArrayList arrayList2 = this.E1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((ab7) this.E1.get(0)).k != null && ((ab7) this.E1.get(0)).k.forwards > 0) {
                    final ab7 ab7Var3 = (ab7) this.E1.get(0);
                    if (bf2.N(lj7.s1(this.a).M0(Long.valueOf(-ab7.B0(ab7Var3.k)))) && !ab7.n3(ab7Var3.k)) {
                        final byte b8 = 0;
                        linearLayout = ps9.i(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: sma
                            public final /* synthetic */ tna b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b9 = b8;
                                ab7 ab7Var4 = ab7Var3;
                                tna tnaVar = this.b;
                                switch (b9) {
                                    case 0:
                                        e eVar = tnaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            tnaVar.dismiss();
                                            eVar.presentFragment(new ld7(ab7Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = tnaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            tnaVar.dismiss();
                                            eVar2.presentFragment(new ld7(ab7Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), bm.M(4.0f));
                        wv9 V2 = cyb.V(cyb.u0(i11, this.H0), 6, 6);
                        azb M4 = ezb.M(i11);
                        yxb yxbVar3 = this.H0;
                        linearLayout.setBackground(V2);
                        ezb.j(linearLayout, V2, null, M4, yxbVar3);
                        r9f.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = cyb.El;
                        ezb.s(imageView, i12, this.H0, PorterDuff.Mode.SRC_IN);
                        tmaVar = tmaVar3;
                        linearLayout.addView(imageView, h3f.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        ezb.X(textView2, i12, this.H0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(hi6.E(ab7Var3.k.forwards, ','));
                        linearLayout.addView(textView2, h3f.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, h3f.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, h3f.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                tmaVar = tmaVar3;
                i2 = 11;
                linearLayout = null;
                linearLayout2.addView(linearLayout3, h3f.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                tmaVar = tmaVar3;
                tmaVar2 = tmaVar4;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.m1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.p1 = frameLayout5;
                frameLayout4.addView(frameLayout5, h3f.d(-1, -1.0f, rv7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = cyb.c6;
                wv9 V3 = cyb.V(cyb.u0(i13, this.H0), 20, 20);
                azb M5 = ezb.M(i13);
                yxb yxbVar4 = this.H0;
                textView3.setBackground(V3);
                ezb.j(textView3, V3, null, M5, yxbVar4);
                ezb.X(textView3, this.Y1 ? cyb.Yg : cyb.h5, this.H0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                textView3.setTypeface(bm.o());
                textView3.setGravity(17);
                if (!this.Y1 || this.f2[1] == null) {
                    textView3.setText(hi6.M0(2131751721, null).toUpperCase());
                } else {
                    textView3.setText(hi6.M0(2131742941, null).toUpperCase());
                }
                textView3.setOnClickListener(new mma(this, (byte) 6));
                frameLayout5.addView(textView3, h3f.e(-1, -1, rv7.D1));
                this.b.addView(frameLayout4, h3f.e(-1, 58, 87));
                ArrayList arrayList3 = this.E1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((ab7) this.E1.get(0)).k != null && ((ab7) this.E1.get(0)).k.forwards > 0) {
                    final ab7 ab7Var4 = (ab7) this.E1.get(0);
                    if (bf2.N(lj7.s1(this.a).M0(Long.valueOf(-ab7.B0(ab7Var4.k)))) && !ab7.n3(ab7Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.t1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        wv9 V4 = cyb.V(cyb.u0(this.Y1 ? cyb.Ng : i13, this.H0), 20, 20);
                        azb M6 = ezb.M(this.Y1 ? cyb.Ng : i13);
                        yxb yxbVar5 = this.H0;
                        linearLayout4.setBackground(V4);
                        ezb.j(linearLayout4, V4, null, M6, yxbVar5);
                        frameLayout5.addView(linearLayout4, h3f.e(-2, -1, 21));
                        final byte b9 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: sma
                            public final /* synthetic */ tna b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b92 = b9;
                                ab7 ab7Var42 = ab7Var4;
                                tna tnaVar = this.b;
                                switch (b92) {
                                    case 0:
                                        e eVar = tnaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            tnaVar.dismiss();
                                            eVar.presentFragment(new ld7(ab7Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = tnaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            tnaVar.dismiss();
                                            eVar2.presentFragment(new ld7(ab7Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        ezb.s(imageView2, this.Y1 ? cyb.Yg : cyb.h5, this.H0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, h3f.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(ab7Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        ezb.X(textView4, this.Y1 ? cyb.Yg : cyb.h5, this.H0);
                        textView4.setGravity(16);
                        textView4.setTypeface(bm.o());
                        linearLayout4.addView(textView4, h3f.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.J1[1].setAlpha(0.0f);
            tmaVar = tmaVar3;
            tmaVar2 = tmaVar4;
            f = 4.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.r1 = frameLayout6;
        this.b.addView(frameLayout6, h3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.p1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.s1 = frameLayout7;
        this.b.addView(frameLayout7, h3f.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        wma wmaVar = new wma(this, context, (byte) 0);
        this.i1 = wmaVar;
        wmaVar.setWillNotDraw(false);
        wmaVar.setAlpha(0.0f);
        wmaVar.setVisibility(4);
        this.b.addView(wmaVar, h3f.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        wmaVar.setOnTouchListener(new y52((byte) 20));
        my0 my0Var = this.c;
        boolean z6 = bm.B(cyb.u0(cyb.b5, this.H0)) > 0.721f;
        this.O2 = z6;
        bm.m3(my0Var, z6);
        xma xmaVar = new xma(this, context, enaVar, this.H0);
        this.j1 = xmaVar;
        xmaVar.K = true;
        if (this.Y1) {
            xw3 editText = xmaVar.getEditText();
            int i14 = cyb.Wg;
            editText.setTextColor(cyb.u0(i14, this.H0));
            xmaVar.getEditText().setCursorColor(cyb.u0(i14, this.H0));
        }
        xmaVar.setHint(hi6.M0(2131745096, null));
        xmaVar.v();
        xmaVar.setPadding(0, 0, bm.M(84.0f), 0);
        wmaVar.addView(xmaVar, h3f.e(-1, -2, 51));
        wmaVar.setClipChildren(false);
        wmaVar.setClipToPadding(false);
        xmaVar.setClipChildren(false);
        xmaVar.getEditText().addTextChangedListener(new yma(this, (byte) 0));
        wma wmaVar2 = new wma(this, context, (byte) 1);
        this.l1 = wmaVar2;
        wmaVar2.setFocusable(true);
        wmaVar2.setFocusableInTouchMode(true);
        wmaVar2.setVisibility(4);
        wmaVar2.setScaleX(0.2f);
        wmaVar2.setScaleY(0.2f);
        wmaVar2.setAlpha(0.0f);
        this.b.addView(wmaVar2, h3f.e(rv7.u1, 50, 85));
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
        wmaVar2.addView(yk3Var, h3f.g());
        yk3Var.setOnClickListener(new mma(this, (byte) 0));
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
            int i15 = cyb.c6;
            wv9 V5 = cyb.V(cyb.u0(i15, this.H0), 6, 6);
            azb M11 = ezb.M(i15);
            yxb yxbVar6 = this.H0;
            linearLayout5.setBackground(V5);
            ezb.j(linearLayout5, V5, null, M11, yxbVar6);
            yi2 yi2Var = new yi2(24, this.H0, context);
            this.V1 = yi2Var;
            yi2Var.b(cyb.b7, cyb.d7, cyb.e7);
            yi2Var.setDrawUnchecked(true);
            yi2Var.a(false, false);
            yi2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(yi2Var, h3f.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            ezb.X(textView5, i8, this.H0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(hi6.Z(2131743136, bm.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, h3f.t(-2, -2, 16, 9, 0, 0, 0));
            r9f.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new mma(this, (byte) 1));
            frameLayout8.addView(linearLayout5, h3f.e(-2, -2, 17));
            if (this.m1 == null) {
                View view2 = new View(context);
                ezb.h(cyb.X6, this.H0, view2);
                frameLayout8.addView(view2, h3f.a(-1.0f, this.Y1 ? 0.66f : 1.0f / bm.p, 55));
            }
            this.b.addView(frameLayout8, h3f.e(-1, 58, 83));
            if (this.m1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        an0 an0Var = new an0(this.J2.b(pz8Var, null));
        this.M2 = an0Var;
        if (goa.f()) {
            ye6.e(262144);
        }
        an0Var.b(bm.M(72.0f), true);
        rm0 b10 = this.I2.b(this.u2, q4e.f(this.H0));
        this.L2 = b10;
        b10.V = true;
        b10.t(bm.M(29.0f), bm.M(29.0f), 0.0f, 0.0f);
        b10.v(bm.M(32.0f));
        b10.T.g = 0.4f;
        b10.o();
        rm0 b11 = this.H2.b(wmaVar, q4e.f(this.H0));
        this.N2 = b11;
        b11.s(bm.M(22.0f));
        b11.r(bm.M(9.0f));
        wmaVar.setPadding(bm.M(9.0f), bm.M(7.0f), bm.M(9.0f), bm.M(7.0f));
        FrameLayout frameLayout9 = this.p1;
        if (frameLayout9 != null) {
            rm0 b12 = this.H2.b(frameLayout9, q4e.f(this.H0));
            b12.r(bm.M(9.0f));
            b12.s(bm.M(22.0f));
            this.p1.setBackground(b12);
            this.p1.setPadding(bm.M(9.0f), bm.M(9.0f), bm.M(9.0f), bm.M(9.0f));
        }
        FrameLayout frameLayout10 = this.T1;
        if (frameLayout10 != null) {
            rm0 b13 = this.H2.b(frameLayout10, q4e.f(this.H0));
            b13.r(bm.M(9.0f));
            b13.s(bm.M(22.0f));
            this.T1.setBackground(b13);
            this.T1.setPadding(bm.M(9.0f), bm.M(9.0f), bm.M(9.0f), bm.M(9.0f));
        }
        R0(0);
        om3.y4(k5.a(this.a));
        if (lnaVar.d.isEmpty()) {
            rv7.f(this.a).b(this, rv7.r);
        }
        int i16 = this.a;
        byte b14 = 0;
        zl7.a0(i16).a.b(new au(i16, (int) b14, (Object) new zma(this), (byte) 6));
        py6.d0(this.a).P0(true);
        this.V0.i(this.b);
        this.V0.a = new nma(this, b14);
        bm.T3(1.0f, tmaVar, true, false);
        bm.T3(1.0f, tmaVar2, false, false);
        my0 my0Var2 = this.c;
        nma nmaVar = new nma(this, (byte) 1);
        WeakHashMap weakHashMap = rrc.a;
        jrc.i(my0Var2, nmaVar);
    }

    public static tna B0(Context context, ab7 ab7Var, String str, boolean z, String str2) {
        return new tna(context, ab7Var != null ? io4.t(ab7Var) : null, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, yxb yxbVar) {
        int u0 = cyb.u0(i, yxbVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            ezb.R(childAt, cyb.V(u0, i4, i3), null, ezb.M(i), yxbVar);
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
            ina inaVar = this.j2;
            if ((inaVar == null || !inaVar.q0()) && (this.X1 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.X1).H0(new i94((byte) 7, z));
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final int C0() {
        tma tmaVar = this.w1;
        if (tmaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = tmaVar.getChildAt(0);
        nf9 nf9Var = (nf9) tmaVar.I(childAt);
        if (nf9Var == null) {
            return -1000;
        }
        int paddingTop = tmaVar.getPaddingTop();
        if (nf9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String D0() {
        String str;
        String[] strArr = this.f2;
        gna gnaVar = this.N1;
        if (gnaVar != null) {
            str = strArr[gnaVar.e ? 1 : 0];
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
                bg4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    public final dg9 E0() {
        return (this.C2 || this.D2) ? this.x1 : this.w1;
    }

    @Override // vy0
    public void F() {
        super.F();
        xma xmaVar = this.j1;
        if (xmaVar != null) {
            xmaVar.q();
        }
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        dg9 dg9Var = this.v1;
        dg9Var.setPivotX(width);
        dg9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        dg9Var.setScaleX(f3);
        dg9Var.setScaleY(f3);
        dg9Var.setAlpha(f);
        dg9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        ou4 ou4Var = this.p2;
        ou4Var.setPivotX(ou4Var.getWidth() / 2.0f);
        ou4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        ou4Var.setScaleX(f6);
        ou4Var.setScaleY(f6);
        ou4Var.setAlpha(f5);
        a aVar = this.q2;
        aVar.getBackButton().setTranslationX((-bm.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(bm.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(bm.M(16.0f) * f5);
        aVar.setAlpha(f);
        dg9Var.getLocationInWindow(iArr);
        float interpolation = f73.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof wna) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < dg9Var.getChildCount(); i2++) {
            View childAt2 = dg9Var.getChildAt(i2);
            if (childAt2 instanceof coa) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((dg9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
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
        animatorSetArr[0].addListener(new cna(this, z, b));
        animatorSetArr[0].start();
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        pna pnaVar;
        if (dialog instanceof kna) {
            H0(view);
            return;
        }
        if (((view instanceof wna) && ((wna) view).G) || ((view instanceof g49) && ((g49) view).o0)) {
            N0(dialog.id, view);
            return;
        }
        dg9 dg9Var = this.v1;
        if (dg9Var.getVisibility() != 8 || (activity = this.X1) == null) {
            return;
        }
        boolean y = si3.y(dialog.id);
        byte b = this.G1;
        if (y) {
            TLRPC.Chat M0 = lj7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if (bf2.T(M0) && !M0.megagroup) {
                TLRPC.Chat M02 = lj7.s1(this.a).M0(Long.valueOf(-dialog.id));
                if ((!bf2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M03 = hi6.M0(2131745230, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M03;
                    if (b == 3) {
                        if (bf2.P(10, M0)) {
                            deVar.U = hi6.M0(2131751043, null);
                        } else {
                            deVar.U = hi6.M0(2131751044, null);
                        }
                    } else if (b != 2) {
                        deVar.U = hi6.M0(2131752408, null);
                    } else if (this.e2) {
                        deVar.U = hi6.M0(2131746229, null);
                    } else if (bf2.P(10, M0)) {
                        deVar.U = hi6.M0(2131751051, null);
                    } else {
                        deVar.U = hi6.M0(2131751052, null);
                    }
                    ct8.z(null, 2131747473, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (si3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M04 = hi6.M0(2131745230, null);
            de deVar2 = alertDialog$Builder2.a;
            deVar2.S = M04;
            if (b == 3) {
                deVar2.U = hi6.M0(2131743646, null);
            } else if (b != 0) {
                deVar2.U = hi6.M0(2131746818, null);
            } else {
                deVar2.U = hi6.M0(2131748825, null);
            }
            ct8.z(null, 2131747473, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        to6 to6Var = this.L1;
        if (to6Var.h(j) >= 0) {
            to6Var.l(dialog.id);
            this.M1.remove(dialog);
            if (view instanceof g49) {
                ((g49) view).y(false, true);
            } else if (view instanceof wna) {
                ((wna) view).b(false, true);
            }
            R0(1);
        } else {
            TLRPC.User X1 = lj7.s1(this.a).X1(Long.valueOf(dialog.id));
            TLRPC.Chat M05 = lj7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if ((rlc.w(X1) && (((l = lj7.s1(this.a).j4.l(-X1.id)) != null && !l.isEmpty()) || !lj7.s1(this.a).j4.e(-X1.id))) || (si3.y(dialog.id) && (bf2.c0(M05) || (bf2.p0(M05) && bf2.A(this.a, M05, 24))))) {
                this.t2 = dialog;
                this.z1.g1(0, this.g2 - dg9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                ana anaVar = new ana(this, dialog, atomicReference, view);
                atomicReference.set(new fy8((Object) this, (Object) atomicReference, (Object) anaVar, (Object) dialog, (byte) 26));
                rv7 f = rv7.f(this.a);
                int i = rv7.v5;
                f.a(anaVar, i);
                ArrayList l2 = lj7.s1(this.a).j4.l(-dialog.id);
                int i2 = this.a;
                if (l2 != null) {
                    anaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    lj7.s1(i2).j4.o(-dialog.id);
                    bm.g3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            to6Var.k(dialog.id, dialog);
            if (view instanceof g49) {
                ((g49) view).y(true, true);
            } else if (view instanceof wna) {
                ((wna) view).b(true, true);
            }
            R0(2);
            long j2 = dlc.h(this.a).n;
            if (this.C2) {
                lna lnaVar = this.B1;
                to6 to6Var2 = lnaVar.e;
                ArrayList arrayList = lnaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) to6Var2.f(dialog.id);
                if (dialog2 == null) {
                    lnaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                lnaVar.f();
                this.r2 = false;
                ou4 ou4Var = this.p2;
                ou4Var.r.setText("");
                y0(false);
                bm.w1(ou4Var.r);
            }
        }
        qna qnaVar = this.D1;
        if (qnaVar == null || (pnaVar = qnaVar.I) == null) {
            return;
        }
        pnaVar.m(0, pnaVar.b());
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
            to6 to6Var = this.L1;
            int m = to6Var.m();
            wma wmaVar = this.i1;
            xma xmaVar = this.j1;
            if (i3 >= m) {
                Editable text = xmaVar.getText();
                ex3 ex3Var = xmaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = py6.d0(this.a).Y(charSequenceArr, true, true);
                yi2 yi2Var = this.V1;
                int i4 = (yi2Var == null || !yi2Var.a.q) ? -1 : this.S1;
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i = 0;
                    while (i2 < to6Var.m()) {
                        long j = to6Var.j(i2);
                        long M1 = lj7.s1(this.a).M1(j);
                        if (M1 <= 0) {
                            M1 = si3.j(lj7.s1(this.a).P2(j));
                        }
                        if (wmaVar.getTag() != null && ex3Var.length() > 0 && M1 > 0) {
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
                    gna gnaVar = this.N1;
                    ?? r9 = gnaVar != null ? gnaVar.e : 0;
                    if (this.w2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < to6Var.m()) {
                            long j2 = to6Var.j(i5);
                            long M12 = lj7.s1(this.a).M1(j2);
                            if (M12 <= 0) {
                                M12 = si3.j(lj7.s1(this.a).P2(j2));
                            }
                            int i7 = i2;
                            if (this.w2 != null && wmaVar.getTag() != null && ex3Var.length() > 0 && charSequenceArr[i7] != null && M12 > 0) {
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
                            for (int i9 = 0; i9 < to6Var.m(); i9++) {
                                long j3 = to6Var.j(i9);
                                long M13 = lj7.s1(this.a).M1(j3);
                                if (M13 <= 0) {
                                    M13 = si3.j(lj7.s1(this.a).P2(j3));
                                }
                                if (wmaVar.getTag() != null && ex3Var.length() > 0 && M13 > 0) {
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
                dk.Z(this.a, arrayList, i, new xmc() { // from class: rma
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [yxb] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // xmc
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        ab7 ab7Var;
                        xma xmaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        ab7 ab7Var2;
                        oga b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        ab7 ab7Var3;
                        ab7 ab7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        tna tnaVar = tna.this;
                        String[] strArr2 = tnaVar.F1;
                        wma wmaVar2 = tnaVar.i1;
                        xma xmaVar3 = tnaVar.j1;
                        HashMap hashMap3 = tnaVar.M1;
                        Long l3 = 0L;
                        to6 to6Var2 = tnaVar.L1;
                        ArrayList arrayList4 = tnaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= to6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = to6Var2.j(i15);
                                boolean B2 = lj7.s1(tnaVar.a).B2(j7);
                                wma wmaVar3 = wmaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(to6Var2.f(j7));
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
                                    ab7Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    ab7Var3 = new ab7(tnaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (ab7Var3 != null) {
                                    ab7Var3.p = true;
                                }
                                if (wmaVar3.getTag() == null || xmaVar3.a.length() <= 0) {
                                    ab7Var4 = ab7Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    ab7Var4 = ab7Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    oga b2 = oga.b(charSequence == null ? null : charSequence.toString(), j7, ab7Var4, ab7Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.S = l5 == null ? 0L : l5.longValue();
                                    b2.T = j6;
                                    qga.B(tnaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = qga.B(tnaVar.a).p0(tnaVar.E1, j7, !tnaVar.z2, false, z10, 0, 0, ab7Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (to6Var2.m() == 1) {
                                    dk.q0(p0, r11, tnaVar.W1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                wmaVar2 = wmaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) to6Var2.f(longValue2);
                                to6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!to6Var2.i()) {
                                tnaVar.G0(to6Var2, arrayList2.size(), to6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(to6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            gna gnaVar2 = tnaVar.N1;
                            ?? r12 = gnaVar2 != null ? gnaVar2.e : 0;
                            if (tnaVar.w2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < to6Var2.m()) {
                                    long j8 = to6Var2.j(i17);
                                    boolean B22 = lj7.s1(tnaVar.a).B2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(to6Var2.f(j8));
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
                                        ab7Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        ab7Var2 = new ab7(tnaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (tnaVar.w2 != null) {
                                        if (wmaVar2.getTag() != null && xmaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            ab7 ab7Var5 = ab7Var2;
                                            ab7Var2 = ab7Var5;
                                            qga.B(tnaVar.a).q0(oga.b(charSequenceArr3[0].toString(), j8, null, ab7Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = oga.b(null, j8, ab7Var2, ab7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = tnaVar.w2;
                                    } else if (wmaVar2.getTag() == null || xmaVar3.a.length() <= 0) {
                                        b = oga.b(strArr[r12], j8, ab7Var2, ab7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = oga.b(charSequence2 == null ? null : charSequence2.toString(), j8, ab7Var2, ab7Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.S = l == null ? 0L : l.longValue();
                                    b.T = j5;
                                    qga.B(tnaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < to6Var2.m()) {
                                    long j9 = to6Var2.j(i18);
                                    boolean B23 = lj7.s1(tnaVar.a).B2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(to6Var2.f(j9));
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
                                        ab7Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        ab7Var = new ab7(tnaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (wmaVar2.getTag() == null || xmaVar3.a.length() <= 0) {
                                        xmaVar2 = xmaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        oga b3 = oga.b(charSequence3 == null ? null : charSequence3.toString(), j9, ab7Var, ab7Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            xmaVar2 = xmaVar3;
                                            longValue = 0;
                                        } else {
                                            xmaVar2 = xmaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.S = longValue;
                                        b3.T = j4;
                                        qga.B(tnaVar.a).q0(b3);
                                    }
                                    ab7 ab7Var6 = ab7Var;
                                    oga b4 = oga.b(strArr2[r12], j9, ab7Var6, ab7Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.S = l7 == null ? 0L : l7.longValue();
                                    b4.T = j4;
                                    qga.B(tnaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    xmaVar3 = xmaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                tnaVar.G0(to6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(to6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            tnaVar.G0(to6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(to6Var2.n(i11)), !z2);
                        }
                        ina inaVar = tnaVar.j2;
                        if (inaVar != null) {
                            inaVar.S();
                        }
                        tnaVar.dismiss();
                    }
                });
                return;
            }
            if (dk.h(getContext(), this.a, to6Var.j(i3), wmaVar.getTag() != null && xmaVar.a.length() > 0)) {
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
        wma wmaVar = this.i1;
        byte b = 1;
        if (z == (wmaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.u1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        wmaVar.setTag(z ? 1 : null);
        xma xmaVar = this.j1;
        if (xmaVar.getEditText().isFocused()) {
            bm.w1(xmaVar.getEditText());
        }
        xmaVar.m(true);
        FrameLayout frameLayout = this.T1;
        wma wmaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            wmaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            wmaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = rrc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = rrc.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.u1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(wmaVar, (Property<wma, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(wmaVar2, (Property<wma, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(wmaVar2, (Property<wma, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(wmaVar2, (Property<wma, Float>) property, z ? 1.0f : 0.0f));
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
        this.u1.addListener(new cna(this, z, b));
        this.u1.start();
    }

    public final void N0(long j, View view) {
        int i = -this.y2;
        this.y2 = i;
        bm.D3(i, view, null);
        gy0.E.a();
        String r = j >= 0 ? rlc.r(lj7.s1(this.a).X1(Long.valueOf(j))) : "";
        boolean N3 = lj7.s1(this.a).N3();
        yxb yxbVar = this.H0;
        byte b = 1;
        FrameLayout frameLayout = this.r1;
        (N3 ? new m41(frameLayout, yxbVar).Q(R.raw.star_premium_2, 36, bm.V2(hi6.a0(null, null, 2131743318, r))) : new m41(frameLayout, yxbVar).K(R.raw.star_premium_2, bm.V2(hi6.a0(null, null, 2131743318, r)), hi6.M0(2131743317, null), new oma(this, b))).j();
    }

    public final void O0() {
        kb kbVar;
        wma wmaVar = this.i1;
        if (wmaVar == null) {
            return;
        }
        xma xmaVar = this.j1;
        if (xmaVar == null || !xmaVar.o()) {
            ena enaVar = this.u2;
            if (enaVar != null && (kbVar = enaVar.I) != null && !kbVar.f) {
                Typeface typeface = bm.a;
            }
        } else {
            xmaVar.getEmojiPaddingShown();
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
        wmaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void P0() {
        if (this.i2) {
            return;
        }
        boolean z = this.C2;
        tma tmaVar = this.w1;
        tma tmaVar2 = this.x1;
        tma tmaVar3 = z ? tmaVar2 : tmaVar;
        if (tmaVar3.getChildCount() > 0) {
            View childAt = tmaVar3.getChildAt(0);
            for (int i = 0; i < tmaVar3.getChildCount(); i++) {
                if (tmaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = tmaVar3.getChildAt(i);
                }
            }
            nf9 nf9Var = (nf9) tmaVar3.I(childAt);
            int top = childAt.getTop() - bm.M(8.0f);
            int i2 = (top <= 0 || nf9Var == null || nf9Var.b() != 0) ? 0 : top;
            if (top < 0 || nf9Var == null || nf9Var.b() != 0) {
                this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                I0(true);
                top = i2;
            } else {
                this.B2 = childAt.getTop();
                I0(false);
            }
            dg9 dg9Var = this.v1;
            if (dg9Var.getVisibility() == 0) {
                if (dg9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = dg9Var.getChildAt(0);
                for (int i3 = 0; i3 < dg9Var.getChildCount(); i3++) {
                    if (dg9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = dg9Var.getChildAt(i3);
                    }
                }
                nf9 nf9Var2 = (nf9) dg9Var.I(childAt2);
                int top2 = childAt2.getTop() - bm.M(8.0f);
                int i4 = (top2 <= 0 || nf9Var2 == null || nf9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || nf9Var2 == null || nf9Var2.b() != 0) {
                    this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    I0(true);
                    top2 = i4;
                } else {
                    this.B2 = childAt2.getTop();
                    I0(false);
                }
                top = bm.X1(dg9Var.getAlpha(), top, top2);
            }
            int i5 = this.g2;
            if (i5 != top) {
                this.h2 = i5;
                float f = top;
                int i6 = (int) (this.k2 + f);
                this.g2 = i6;
                tmaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.k2 + f);
                this.g2 = i7;
                tmaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.k2);
                this.g2 = i8;
                dg9Var.setTopGlowOffset(i8);
                this.h1.setTranslationY(this.g2 + this.k2);
                this.H1.setTranslationY(this.g2 + this.k2);
                this.b.invalidate();
            }
        }
    }

    public final void Q0() {
        vva vvaVar = this.q1;
        if (vvaVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            vvaVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        to6 to6Var = this.L1;
        if (to6Var.m() == 0) {
            M0(false);
            return;
        }
        ArrayList arrayList = this.E1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.i1.getTag();
        xma xmaVar = this.j1;
        if (tag != null && xmaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < to6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) to6Var.n(i2)).id;
            long M1 = lj7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = si3.j(lj7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, to6Var.m());
        boolean z = i != 0;
        yk3 yk3Var = this.k1;
        yk3Var.g(max, z);
        yk3Var.i(size, j, i != 0);
        M0(true);
        xmaVar.setPadding(0, 0, Math.max(bm.M(84.0f), yk3Var.l()), 0);
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.r;
        if (i == i3) {
            lna lnaVar = this.B1;
            if (lnaVar != null) {
                lnaVar.E();
            }
            rv7.f(this.a).n(this, i3);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        xma xmaVar = this.j1;
        if (xmaVar != null) {
            bm.w1(xmaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        rv7.f(this.a).n(this, rv7.r);
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            i55 i55Var = this.G2;
            if (i55Var != null) {
                i55Var.a(cyb.u0(cyb.X5, this.H0));
            }
            my0 my0Var = this.c;
            if (my0Var != null) {
                boolean z = bm.B(cyb.u0(cyb.b5, this.H0)) > 0.721f;
                if (z != this.O2) {
                    this.O2 = z;
                    bm.m3(my0Var, z);
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        if (this.t2 != null) {
            z0();
            return;
        }
        xma xmaVar = this.j1;
        if (xmaVar == null || !xmaVar.e) {
            super.onBackPressed();
        } else {
            xmaVar.m(true);
        }
    }

    public final void y0(boolean z) {
        ou4 ou4Var = this.p2;
        n7 n7Var = ou4Var.r;
        n7 n7Var2 = ou4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        tma tmaVar = this.w1;
        tma tmaVar2 = this.x1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && n7Var2.hasFocus()) || this.D2)) {
            this.r2 = true;
            if (this.t2 == null) {
                bm.W3(tmaVar, false, 0.98f, true, true);
                bm.U3(tmaVar2, true);
            }
        } else {
            if (this.t2 == null) {
                bm.W3(tmaVar, true, 0.98f, true, true);
                bm.U3(tmaVar2, false);
            }
            z2 = false;
        }
        if (this.C2 != z2 || z) {
            this.C2 = z2;
            qna qnaVar = this.D1;
            qnaVar.f();
            this.B1.f();
            boolean z3 = this.C2;
            int i = this.B2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((nb6) tmaVar2.getLayoutManager()).g1(0, -tmaVar2.getPaddingTop());
                } else {
                    ((nb6) tmaVar2.getLayoutManager()).g1(0, this.B2 - tmaVar2.getPaddingTop());
                }
                qnaVar.E(n7Var2.getText().toString());
                return;
            }
            ac5 ac5Var = this.y1;
            if (i == Integer.MAX_VALUE) {
                ac5Var.g1(0, 0);
            } else {
                ac5Var.g1(0, 0);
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
                if ((childAt instanceof wna) && ((wna) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            mza mzaVar = this.s2;
            if (mzaVar != null) {
                mzaVar.d();
            }
            E0().setVisibility(0);
            ou4 ou4Var = this.p2;
            ou4Var.setVisibility(0);
            n7 n7Var = ou4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                n7Var.requestFocus();
                bm.H3(n7Var);
            }
            int[] iArr = new int[2];
            mza mzaVar2 = new mza(new uo4(1000.0f));
            nza nzaVar = new nza(0.0f);
            gw1 gw1Var = this.W1;
            nzaVar.b((gw1Var == null || !gw1Var.b) ? 800.0f : 10.0f);
            nzaVar.a(1.0f);
            mzaVar2.m = nzaVar;
            this.s2 = mzaVar2;
            mzaVar2.b(new lma(this, (wna) view, iArr, b));
            this.s2.a(new qx0(this, (byte) 11));
            this.s2.h();
        }
    }

    public void H0(View view) {
    }

    public void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public tna(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public tna(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, yxb yxbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, yxbVar);
    }
}
