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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class dia extends nx0 implements hq7 {
    public static final /* synthetic */ int T2 = 0;
    public final eha A1;
    public TL_stories.StoryItem A2;
    public final eha B1;
    public os5 B2;
    public final u75 C1;
    public int C2;
    public final u75 D1;
    public boolean D2;
    public final ue4 E1;
    public m8 E2;
    public final wha F1;
    public int F2;
    public final bia G1;
    public boolean G2;
    public final aia H1;
    public boolean H2;
    public final ArrayList I1;
    public int I2;
    public final String[] J1;
    public final gr3 J2;
    public final byte K1;
    public final g15 K2;
    public final u6b L1;
    public final ll0 L2;
    public final Drawable M1;
    public final ll0 M2;
    public final View[] N1;
    public final ll0 N2;
    public final AnimatorSet[] O1;
    public final mr0 O2;
    public final ik6 P1;
    public final jl0 P2;
    public final HashMap Q1;
    public final rl0 Q2;
    public final rha R1;
    public final jl0 R2;
    public int S1;
    public boolean S2;
    public boolean T1;
    public final boolean U1;
    public boolean V1;
    public final int W1;
    public final FrameLayout X1;
    public final LinearLayout Y1;
    public final yg2 Z1;
    public final cv1 a2;
    public final Activity b2;
    public final boolean c2;
    public boolean d2;
    public final TextPaint e2;
    public TLRPC.TL_exportedMessageLink f2;
    public boolean g2;
    public boolean h2;
    public final boolean i2;
    public final String[] j2;
    public int k2;
    public final FrameLayout l1;
    public int l2;
    public final hha m1;
    public boolean m2;
    public final iha n1;
    public tha n2;
    public final pi3 o1;
    public float o2;
    public final hha p1;
    public float p2;
    public final FrameLayout q1;
    public float q2;
    public float r1;
    public ValueAnimator r2;
    public final eu8 s1;
    public final w99 s2;
    public final FrameLayout t1;
    public final tr4 t2;
    public final xpa u1;
    public final a u2;
    public final FrameLayout v1;
    public boolean v2;
    public final FrameLayout w1;
    public pta w2;
    public final LinearLayout x1;
    public TLRPC.Dialog x2;
    public AnimatorSet y1;
    public final pha y2;
    public final ra9 z1;
    public ArrayList z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dia(Context context, cv1 cv1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, trb trbVar) {
        super(1, trbVar, context, true);
        byte b;
        int i;
        float f;
        eha ehaVar;
        eha ehaVar2;
        float f2;
        LinearLayout linearLayout;
        int i2;
        byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.J1 = strArr;
        this.N1 = new View[2];
        this.O1 = new AnimatorSet[2];
        this.P1 = new ik6();
        this.Q1 = new HashMap();
        this.S1 = -1;
        final byte b4 = 0;
        this.T1 = false;
        new Paint(1);
        this.e2 = new TextPaint(1);
        String[] strArr2 = new String[2];
        this.j2 = strArr2;
        this.z2 = new ArrayList();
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
        this.B2 = os5.e;
        this.C2 = 4;
        this.D2 = true;
        this.F2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        hl.T(getWindow());
        g15 d = this.X0.d(new yga(this, b5));
        this.K2 = d;
        if (Build.VERSION.SDK_INT < 31 || !qia.f()) {
            this.J2 = null;
            ll0 ll0Var = new ll0(d, d, d);
            ll0Var.j = this.X0;
            this.M2 = ll0Var;
            this.L2 = ll0Var;
            this.N2 = ll0Var;
        } else {
            gr3 gr3Var = new gr3(false);
            this.J2 = gr3Var;
            this.X0.a(gr3Var);
            j15 j15Var = new j15(d);
            j15Var.f = d;
            j15Var.d = gr3Var;
            j15Var.e = -2;
            j15 j15Var2 = new j15(d);
            j15Var2.f = d;
            j15Var2.d = gr3Var;
            j15Var2.e = -3;
            ll0 ll0Var2 = new ll0(j15Var, j15Var, j15Var);
            this.L2 = ll0Var2;
            ll0Var2.k = true;
            int M = oa6.e(262144) ? hl.M(8.0f) : hl.M(48.0f);
            ll0Var2.d = M;
            ll0Var2.e = M;
            ll0Var2.j = this.X0;
            ll0 ll0Var3 = new ll0(j15Var2, j15Var2, j15Var2);
            this.M2 = ll0Var3;
            ll0Var3.k = true;
            int M2 = hl.M(48.0f);
            ll0Var3.d = M2;
            ll0Var3.e = M2;
            n05 n05Var = this.X0;
            ll0Var3.j = n05Var;
            ll0 ll0Var4 = new ll0(d, d, d);
            this.N2 = ll0Var4;
            ll0Var4.j = n05Var;
        }
        this.J0 = trbVar;
        this.U1 = z4;
        this.b2 = hl.X(context);
        this.c2 = z3;
        byte b6 = 3;
        if (z3) {
            this.J0 = new i63(b6);
        }
        d.a(xrb.v0(xrb.d6, this.J0));
        this.a2 = cv1Var;
        Drawable e = b00.e(context, R.drawable.sheet_shadow_round);
        this.M1 = e;
        int i5 = xrb.h5;
        this.b0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(xrb.v0(i5, this.J0), PorterDuff.Mode.MULTIPLY));
        this.y = true;
        this.W = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            a77 a77Var = (a77) arrayList.get(0);
            String q = ig3.q(ef7.s1(this.a).b2(a77.B0(a77Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                uv6.v(sb, ef7.s1(this.a).N2, "/", q, "/");
                sb.append(a77Var.e1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && a77Var.z2()) {
                    strArr2[0] = b00.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.I1 = arrayList;
        this.H1 = new aia(this, context);
        this.i2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.G = true;
        this.z0 = new tt(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                a77 a77Var2 = (a77) this.I1.get(i6);
                if (a77Var2.C4()) {
                    this.K1 = (byte) 3;
                } else if (a77Var2.S3()) {
                    byte b7 = a77Var2.Y3() ? (byte) 2 : (byte) 1;
                    this.K1 = b7;
                    if (b7 == 2) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        if (z) {
            this.g2 = true;
            TLRPC.TL_channels_exportMessageLink tL_channels_exportMessageLink = new TLRPC.TL_channels_exportMessageLink();
            tL_channels_exportMessageLink.id = ((a77) arrayList.get(0)).e1();
            tL_channels_exportMessageLink.channel = ef7.s1(this.a).h1(((a77) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_exportMessageLink, new bo7(this, context, (byte) 27));
        }
        pha phaVar = new pha(this, context);
        this.y2 = phaVar;
        this.b = phaVar;
        phaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.u0;
        viewGroup.setPadding(i7, 0, i7, this.B2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.l1 = frameLayout;
        frameLayout.setBackground(new qha(this));
        if (this.c2 && this.j2[1] != null) {
            rha rhaVar = new rha(this, context);
            this.R1 = rhaVar;
            frameLayout.addView(rhaVar, rwe.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        tr4 tr4Var = new tr4(context, this.J0);
        this.t2 = tr4Var;
        jha jhaVar = new jha(this, b2);
        l7 l7Var = tr4Var.r;
        l7Var.addTextChangedListener(jhaVar);
        l7Var.setHint(xd6.M0(2131745160, null));
        l7Var.setOnEditorActionListener(new j(this, (byte) 24));
        tr4Var.setCloseButtonOnClickListener(new zga(this, b4));
        frameLayout.addView(tr4Var, rwe.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.u2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = xrb.j5;
        vsb.l(aVar, 5, i8, this.J0);
        vsb.l(aVar, 6, xrb.q5, this.J0);
        vsb.l(aVar, 1, xrb.z6, null);
        vsb.l(aVar, 3, xrb.u8, null);
        aVar.setActionBarMenuOnItemClick(new fr8(this, (byte) 16));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, rwe.e(-1, 58, 83));
        ra9 ra9Var = new ra9(context, this.J0);
        this.z1 = ra9Var;
        u75 u75Var = new u75(4);
        this.D1 = u75Var;
        ra9Var.setLayoutManager(u75Var);
        u75Var.O = new fha(this, b3);
        ra9Var.setOnScrollListener(new gha(this, b3));
        bia biaVar = new bia(this, context);
        this.G1 = biaVar;
        ra9Var.setAdapter(biaVar);
        int i9 = xrb.A5;
        vsb.l(ra9Var, 21, i9, this.J0);
        ra9Var.setVerticalScrollBarEnabled(false);
        ra9Var.setHorizontalScrollBarEnabled(false);
        ra9Var.setOverScrollMode(2);
        ra9Var.setSelectorDrawableColor(0);
        byte b8 = 25;
        ra9Var.setItemSelectorColorProvider(new bv9(b8));
        ra9Var.setPadding(0, 0, 0, hl.M(48.0f));
        ra9Var.setClipToPadding(false);
        byte b9 = 11;
        ra9Var.i(new dr1(b9));
        ra9Var.setOnItemClickListener(new fa9(this) { // from class: aha
            public final /* synthetic */ dia b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // fa9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b10 = b4;
                TLRPC.Dialog dialog2 = null;
                dia diaVar = this.b;
                switch (b10) {
                    case 0:
                        tr4 tr4Var2 = diaVar.t2;
                        HashMap hashMap = diaVar.Q1;
                        ik6 ik6Var = diaVar.P1;
                        wha whaVar = diaVar.F1;
                        bia biaVar2 = diaVar.G1;
                        if (biaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = diaVar.x2;
                            if (dialog3 != null) {
                                ik6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                diaVar.X0(2);
                                if (diaVar.G2 || diaVar.H2) {
                                    if (((TLRPC.Dialog) whaVar.e.f(dialog3.id)) == null) {
                                        whaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = whaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    whaVar.f();
                                    diaVar.v2 = false;
                                    tr4Var2.r.setText("");
                                    diaVar.E0(false);
                                }
                                for (int i11 = 0; i11 < diaVar.K0().getChildCount(); i11++) {
                                    View childAt = diaVar.K0().getChildAt(i11);
                                    if (childAt instanceof gia) {
                                        gia giaVar = (gia) childAt;
                                        if (giaVar.getCurrentDialog() == diaVar.x2.id) {
                                            giaVar.d(null, false, true);
                                            giaVar.b(true, true);
                                        }
                                    }
                                }
                                diaVar.F0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = biaVar2.E(i10);
                            if (E != null && (dialog = diaVar.x2) != null) {
                                long j = dialog.id;
                                boolean B2 = ef7.s1(diaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = diaVar.x2;
                                ik6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                diaVar.X0(2);
                                if (diaVar.G2 || diaVar.H2) {
                                    if (((TLRPC.Dialog) whaVar.e.f(dialog4.id)) == null) {
                                        whaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = whaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    whaVar.f();
                                    diaVar.v2 = false;
                                    tr4Var2.r.setText("");
                                    diaVar.E0(false);
                                }
                                for (int i12 = 0; i12 < diaVar.K0().getChildCount(); i12++) {
                                    View childAt2 = diaVar.K0().getChildAt(i12);
                                    if (childAt2 instanceof gia) {
                                        gia giaVar2 = (gia) childAt2;
                                        if (giaVar2.getCurrentDialog() == diaVar.x2.id) {
                                            giaVar2.d(E, B2, true);
                                            giaVar2.b(true, true);
                                        }
                                    }
                                }
                                diaVar.F0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = diaVar.F1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                diaVar.P0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            aia aiaVar = diaVar.H1;
                            dia diaVar2 = aiaVar.L;
                            int i14 = aiaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = aiaVar.d.size();
                                    ArrayList arrayList5 = aiaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((sha) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = aiaVar.e.d;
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
                                    diaVar.P0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < diaVar2.z2.size()) {
                                    TLObject tLObject2 = ((em3) diaVar2.z2.get(i16)).a;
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
        ra9Var.setVisibility(8);
        this.b.addView(ra9Var, rwe.e(-1, -1, 51));
        eha ehaVar3 = new eha(this, context, this.J0, b4);
        this.A1 = ehaVar3;
        ehaVar3.setSelectorDrawableColor(0);
        ehaVar3.setItemSelectorColorProvider(new bv9(b8));
        ehaVar3.setPadding(0, 0, 0, hl.M(48.0f));
        ehaVar3.setClipToPadding(false);
        getContext();
        u75 u75Var2 = new u75(4);
        this.C1 = u75Var2;
        ehaVar3.setLayoutManager(u75Var2);
        this.O2 = new mr0(this, b9);
        u75Var2.O = new fha(this, b4);
        ehaVar3.setHorizontalScrollBarEnabled(false);
        ehaVar3.setVerticalScrollBarEnabled(false);
        ehaVar3.setOverScrollMode(2);
        ehaVar3.i(new dr1(b));
        this.b.addView(ehaVar3, rwe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        wha whaVar = new wha(this, context);
        this.F1 = whaVar;
        ehaVar3.setAdapter(whaVar);
        vsb.l(ehaVar3, 21, i9, this.J0);
        final byte b10 = 1;
        ehaVar3.setOnItemClickListener(new fa9(this) { // from class: aha
            public final /* synthetic */ dia b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // fa9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b102 = b10;
                TLRPC.Dialog dialog2 = null;
                dia diaVar = this.b;
                switch (b102) {
                    case 0:
                        tr4 tr4Var2 = diaVar.t2;
                        HashMap hashMap = diaVar.Q1;
                        ik6 ik6Var = diaVar.P1;
                        wha whaVar2 = diaVar.F1;
                        bia biaVar2 = diaVar.G1;
                        if (biaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = diaVar.x2;
                            if (dialog3 != null) {
                                ik6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                diaVar.X0(2);
                                if (diaVar.G2 || diaVar.H2) {
                                    if (((TLRPC.Dialog) whaVar2.e.f(dialog3.id)) == null) {
                                        whaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = whaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    whaVar2.f();
                                    diaVar.v2 = false;
                                    tr4Var2.r.setText("");
                                    diaVar.E0(false);
                                }
                                for (int i11 = 0; i11 < diaVar.K0().getChildCount(); i11++) {
                                    View childAt = diaVar.K0().getChildAt(i11);
                                    if (childAt instanceof gia) {
                                        gia giaVar = (gia) childAt;
                                        if (giaVar.getCurrentDialog() == diaVar.x2.id) {
                                            giaVar.d(null, false, true);
                                            giaVar.b(true, true);
                                        }
                                    }
                                }
                                diaVar.F0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = biaVar2.E(i10);
                            if (E != null && (dialog = diaVar.x2) != null) {
                                long j = dialog.id;
                                boolean B2 = ef7.s1(diaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = diaVar.x2;
                                ik6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                diaVar.X0(2);
                                if (diaVar.G2 || diaVar.H2) {
                                    if (((TLRPC.Dialog) whaVar2.e.f(dialog4.id)) == null) {
                                        whaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = whaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    whaVar2.f();
                                    diaVar.v2 = false;
                                    tr4Var2.r.setText("");
                                    diaVar.E0(false);
                                }
                                for (int i12 = 0; i12 < diaVar.K0().getChildCount(); i12++) {
                                    View childAt2 = diaVar.K0().getChildAt(i12);
                                    if (childAt2 instanceof gia) {
                                        gia giaVar2 = (gia) childAt2;
                                        if (giaVar2.getCurrentDialog() == diaVar.x2.id) {
                                            giaVar2.d(E, B2, true);
                                            giaVar2.b(true, true);
                                        }
                                    }
                                }
                                diaVar.F0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = diaVar.F1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                diaVar.P0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            aia aiaVar = diaVar.H1;
                            dia diaVar2 = aiaVar.L;
                            int i14 = aiaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = aiaVar.d.size();
                                    ArrayList arrayList5 = aiaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((sha) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = aiaVar.e.d;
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
                                    diaVar.P0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < diaVar2.z2.size()) {
                                    TLObject tLObject2 = ((em3) diaVar2.z2.get(i16)).a;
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
        ehaVar3.setOnScrollListener(new gha(this, b4));
        this.X0.b(ehaVar3);
        eha ehaVar4 = new eha(this, context, this.J0, b10);
        this.B1 = ehaVar4;
        ehaVar4.setItemSelectorColorProvider(new bv9(b8));
        ehaVar4.setSelectorDrawableColor(0);
        ehaVar4.setPadding(0, 0, 0, hl.M(48.0f));
        ehaVar4.setClipToPadding(false);
        getContext();
        ue4 ue4Var = new ue4(4, 0, ehaVar4);
        this.E1 = ue4Var;
        ehaVar4.setLayoutManager(ue4Var);
        byte b11 = 1;
        ue4Var.O = new fha(this, b11);
        ehaVar4.setOnItemClickListener(new fa9(this) { // from class: aha
            public final /* synthetic */ dia b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // fa9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b102 = b3;
                TLRPC.Dialog dialog2 = null;
                dia diaVar = this.b;
                switch (b102) {
                    case 0:
                        tr4 tr4Var2 = diaVar.t2;
                        HashMap hashMap = diaVar.Q1;
                        ik6 ik6Var = diaVar.P1;
                        wha whaVar2 = diaVar.F1;
                        bia biaVar2 = diaVar.G1;
                        if (biaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = diaVar.x2;
                            if (dialog3 != null) {
                                ik6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                diaVar.X0(2);
                                if (diaVar.G2 || diaVar.H2) {
                                    if (((TLRPC.Dialog) whaVar2.e.f(dialog3.id)) == null) {
                                        whaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = whaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    whaVar2.f();
                                    diaVar.v2 = false;
                                    tr4Var2.r.setText("");
                                    diaVar.E0(false);
                                }
                                for (int i11 = 0; i11 < diaVar.K0().getChildCount(); i11++) {
                                    View childAt = diaVar.K0().getChildAt(i11);
                                    if (childAt instanceof gia) {
                                        gia giaVar = (gia) childAt;
                                        if (giaVar.getCurrentDialog() == diaVar.x2.id) {
                                            giaVar.d(null, false, true);
                                            giaVar.b(true, true);
                                        }
                                    }
                                }
                                diaVar.F0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = biaVar2.E(i10);
                            if (E != null && (dialog = diaVar.x2) != null) {
                                long j = dialog.id;
                                boolean B2 = ef7.s1(diaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = diaVar.x2;
                                ik6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                diaVar.X0(2);
                                if (diaVar.G2 || diaVar.H2) {
                                    if (((TLRPC.Dialog) whaVar2.e.f(dialog4.id)) == null) {
                                        whaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = whaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    whaVar2.f();
                                    diaVar.v2 = false;
                                    tr4Var2.r.setText("");
                                    diaVar.E0(false);
                                }
                                for (int i12 = 0; i12 < diaVar.K0().getChildCount(); i12++) {
                                    View childAt2 = diaVar.K0().getChildAt(i12);
                                    if (childAt2 instanceof gia) {
                                        gia giaVar2 = (gia) childAt2;
                                        if (giaVar2.getCurrentDialog() == diaVar.x2.id) {
                                            giaVar2.d(E, B2, true);
                                            giaVar2.b(true, true);
                                        }
                                    }
                                }
                                diaVar.F0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = diaVar.F1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                diaVar.P0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            aia aiaVar = diaVar.H1;
                            dia diaVar2 = aiaVar.L;
                            int i14 = aiaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = aiaVar.d.size();
                                    ArrayList arrayList5 = aiaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((sha) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = aiaVar.e.d;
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
                                    diaVar.P0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < diaVar2.z2.size()) {
                                    TLObject tLObject2 = ((em3) diaVar2.z2.get(i16)).a;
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
        ehaVar4.setHasFixedSize(true);
        ehaVar4.setItemAnimator(null);
        ehaVar4.setHorizontalScrollBarEnabled(false);
        ehaVar4.setVerticalScrollBarEnabled(false);
        ehaVar4.setOnScrollListener(new gha(this, b11));
        ehaVar4.i(new dr1((byte) 13));
        ehaVar4.setAdapter(this.H1);
        vsb.l(ehaVar4, 21, i9, this.J0);
        this.s2 = new w99(ehaVar4, true);
        ul4 ul4Var = new ul4(context, this.J0);
        ul4Var.setViewType(12);
        u6b u6bVar = new u6b(context, ul4Var, 1, this.J0);
        this.L1 = u6bVar;
        u6bVar.addView(ul4Var, 0);
        u6bVar.setAnimateLayoutChange(true);
        u6bVar.e(false, false);
        boolean z5 = this.c2;
        nta ntaVar = u6bVar.d;
        if (z5) {
            vsb.X(ntaVar, xrb.eh, this.J0);
        }
        ntaVar.setText(xd6.M0(2131747890, null));
        ehaVar4.setEmptyView(u6bVar);
        ehaVar4.setHideIfEmpty(false);
        ehaVar4.X1 = true;
        ehaVar4.Y1 = false;
        this.b.addView(u6bVar, rwe.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(ehaVar4, rwe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        eu8 eu8Var = new eu8((byte) 5, context, this);
        this.s1 = eu8Var;
        this.b.addView(eu8Var, rwe.e(-1, lq7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, hl.f1(), 51);
        layoutParams.topMargin = hl.M((!this.c2 || this.j2[1] == null) ? 58.0f : 111.0f);
        this.N1[0] = new View(context);
        View view = this.N1[0];
        int i10 = xrb.V5;
        vsb.h(i10, this.J0, view);
        this.N1[0].setAlpha(0.0f);
        this.N1[0].setTag(1);
        this.b.addView(this.N1[0], layoutParams);
        this.b.addView(frameLayout, rwe.e(-1, (!this.c2 || this.j2[1] == null) ? 58 : lq7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, hl.f1(), 83);
        layoutParams2.bottomMargin = hl.M(48.0f);
        this.N1[1] = new View(context);
        vsb.h(i10, this.J0, this.N1[1]);
        this.N1[1].setLayoutParams(layoutParams2);
        if (this.i2 || this.j2[0] != null) {
            f = 4.0f;
            if (this.c2) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.q1 = frameLayout2;
                f2 = 9.0f;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.t1 = frameLayout3;
                frameLayout2.addView(frameLayout3, rwe.d(-1, -1.0f, lq7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, rwe.e(-1, -1, lq7.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                c3f.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new xga(this, (byte) 4));
                xpa xpaVar = new xpa(context);
                this.u1 = xpaVar;
                xpaVar.setTextSize(15);
                vsb.W(xpaVar, xrb.Kl, this.J0);
                xpaVar.setEllipsizeByGradient(true);
                W0();
                linearLayout3.addView(xpaVar, rwe.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                vsb.X(textView, xrb.G6, this.J0);
                textView.setText(xd6.M0(2131751724, null).toUpperCase());
                textView.setPadding(hl.M(9.0f), 0, hl.M(9.0f), 0);
                textView.setTypeface(hl.o());
                textView.setGravity(17);
                int i11 = xrb.i6;
                hf0 Y = xrb.Y(xrb.v0(i11, this.J0), 4, 4);
                rsb M3 = vsb.M(i11);
                trb trbVar2 = this.J0;
                textView.setBackground(Y);
                ehaVar2 = ehaVar4;
                vsb.j(textView, Y, null, M3, trbVar2);
                linearLayout3.addView(textView, rwe.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new xga(this, (byte) 5));
                c3f.a(textView);
                this.b.addView(frameLayout2, rwe.e(-1, 58, 83));
                ArrayList arrayList2 = this.I1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((a77) this.I1.get(0)).k != null && ((a77) this.I1.get(0)).k.forwards > 0) {
                    final a77 a77Var3 = (a77) this.I1.get(0);
                    if (gd2.N(ef7.s1(this.a).M0(Long.valueOf(-a77.B0(a77Var3.k)))) && !a77.l3(a77Var3.k)) {
                        final byte b12 = 0;
                        linearLayout = jl9.i(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: dha
                            public final /* synthetic */ dia b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b13 = b12;
                                a77 a77Var4 = a77Var3;
                                dia diaVar = this.b;
                                switch (b13) {
                                    case 0:
                                        e eVar = diaVar.a2;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            diaVar.dismiss();
                                            eVar.presentFragment(new i97(a77Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = diaVar.a2;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            diaVar.dismiss();
                                            eVar2.presentFragment(new i97(a77Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(hl.M(8.0f), hl.M(4.0f), hl.M(8.0f), hl.M(4.0f));
                        hf0 Y2 = xrb.Y(xrb.v0(i11, this.J0), 6, 6);
                        rsb M4 = vsb.M(i11);
                        trb trbVar3 = this.J0;
                        linearLayout.setBackground(Y2);
                        vsb.j(linearLayout, Y2, null, M4, trbVar3);
                        c3f.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = xrb.Ml;
                        vsb.s(imageView, i12, this.J0, PorterDuff.Mode.SRC_IN);
                        ehaVar = ehaVar3;
                        linearLayout.addView(imageView, rwe.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        vsb.X(textView2, i12, this.J0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(xd6.E(a77Var3.k.forwards, ','));
                        linearLayout.addView(textView2, rwe.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, rwe.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, rwe.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                ehaVar = ehaVar3;
                linearLayout = null;
                i2 = 11;
                linearLayout2.addView(linearLayout3, rwe.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                ehaVar = ehaVar3;
                ehaVar2 = ehaVar4;
                f2 = 9.0f;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.q1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.t1 = frameLayout5;
                frameLayout4.addView(frameLayout5, rwe.d(-1, -1.0f, lq7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = xrb.i6;
                hf0 Y3 = xrb.Y(xrb.v0(i13, this.J0), 20, 20);
                rsb M5 = vsb.M(i13);
                trb trbVar4 = this.J0;
                textView3.setBackground(Y3);
                vsb.j(textView3, Y3, null, M5, trbVar4);
                vsb.X(textView3, this.c2 ? xrb.gh : xrb.n5, this.J0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(hl.M(18.0f), 0, hl.M(18.0f), 0);
                textView3.setTypeface(hl.o());
                textView3.setGravity(17);
                if (!this.c2 || this.j2[1] == null) {
                    textView3.setText(xd6.M0(2131751719, null).toUpperCase());
                } else {
                    textView3.setText(xd6.M0(2131743031, null).toUpperCase());
                }
                textView3.setOnClickListener(new xga(this, (byte) 6));
                frameLayout5.addView(textView3, rwe.e(-1, -1, lq7.D1));
                this.b.addView(frameLayout4, rwe.e(-1, 58, 87));
                ArrayList arrayList3 = this.I1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((a77) this.I1.get(0)).k != null && ((a77) this.I1.get(0)).k.forwards > 0) {
                    final a77 a77Var4 = (a77) this.I1.get(0);
                    if (gd2.N(ef7.s1(this.a).M0(Long.valueOf(-a77.B0(a77Var4.k)))) && !a77.l3(a77Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.x1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        hf0 Y4 = xrb.Y(xrb.v0(this.c2 ? xrb.Vg : i13, this.J0), 20, 20);
                        rsb M6 = vsb.M(this.c2 ? xrb.Vg : i13);
                        trb trbVar5 = this.J0;
                        linearLayout4.setBackground(Y4);
                        vsb.j(linearLayout4, Y4, null, M6, trbVar5);
                        frameLayout5.addView(linearLayout4, rwe.e(-2, -1, 21));
                        final byte b13 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: dha
                            public final /* synthetic */ dia b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b132 = b13;
                                a77 a77Var42 = a77Var4;
                                dia diaVar = this.b;
                                switch (b132) {
                                    case 0:
                                        e eVar = diaVar.a2;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            diaVar.dismiss();
                                            eVar.presentFragment(new i97(a77Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = diaVar.a2;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            diaVar.dismiss();
                                            eVar2.presentFragment(new i97(a77Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        vsb.s(imageView2, this.c2 ? xrb.gh : xrb.n5, this.J0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, rwe.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(a77Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        vsb.X(textView4, this.c2 ? xrb.gh : xrb.n5, this.J0);
                        textView4.setGravity(16);
                        textView4.setTypeface(hl.o());
                        linearLayout4.addView(textView4, rwe.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.N1[1].setAlpha(0.0f);
            ehaVar = ehaVar3;
            ehaVar2 = ehaVar4;
            f = 4.0f;
            f2 = 9.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.v1 = frameLayout6;
        this.b.addView(frameLayout6, rwe.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.t1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.w1 = frameLayout7;
        this.b.addView(frameLayout7, rwe.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        hha hhaVar = new hha(this, context, (byte) 0);
        this.m1 = hhaVar;
        hhaVar.setWillNotDraw(false);
        hhaVar.setAlpha(0.0f);
        hhaVar.setVisibility(4);
        this.b.addView(hhaVar, rwe.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        hhaVar.setOnTouchListener(new e02((byte) 24));
        ex0 ex0Var = this.c;
        boolean z6 = hl.B(xrb.v0(xrb.h5, this.J0)) > 0.721f;
        this.S2 = z6;
        hl.k3(ex0Var, z6);
        iha ihaVar = new iha(this, context, phaVar, this.J0);
        this.n1 = ihaVar;
        ihaVar.K = true;
        if (this.c2) {
            lu3 editText = ihaVar.getEditText();
            int i14 = xrb.eh;
            editText.setTextColor(xrb.v0(i14, this.J0));
            ihaVar.getEditText().setCursorColor(xrb.v0(i14, this.J0));
        }
        ihaVar.setHint(xd6.M0(2131745182, null));
        ihaVar.s();
        ihaVar.setPadding(0, 0, hl.M(84.0f), 0);
        hhaVar.addView(ihaVar, rwe.e(-1, -2, 51));
        hhaVar.setClipChildren(false);
        hhaVar.setClipToPadding(false);
        ihaVar.setClipChildren(false);
        ihaVar.getEditText().addTextChangedListener(new jha(this, (byte) 0));
        hha hhaVar2 = new hha(this, context, (byte) 1);
        this.p1 = hhaVar2;
        hhaVar2.setFocusable(true);
        hhaVar2.setFocusableInTouchMode(true);
        hhaVar2.setVisibility(4);
        hhaVar2.setScaleX(0.2f);
        hhaVar2.setScaleY(0.2f);
        hhaVar2.setAlpha(0.0f);
        this.b.addView(hhaVar2, rwe.e(lq7.u1, 50, 85));
        pi3 pi3Var = new pi3(this, context, this.J0);
        this.o1 = pi3Var;
        int M7 = hl.M(52.0f);
        int M8 = hl.M(38.0f);
        pi3Var.L = M7;
        pi3Var.M = M8;
        float M9 = hl.M(1.0f);
        float M10 = hl.M(6.0f);
        pi3Var.P = M9;
        pi3Var.Q = M10;
        pi3Var.t0 = true;
        hhaVar2.addView(pi3Var, rwe.g());
        pi3Var.setOnClickListener(new xga(this, (byte) 0));
        pi3Var.setOnLongClickListener(new ys(this, (byte) 16));
        this.e2.setTextSize(hl.M(12.0f));
        this.e2.setTypeface(hl.o());
        if (num != null) {
            this.W1 = num.intValue();
            FrameLayout frameLayout8 = new FrameLayout(context);
            this.X1 = frameLayout8;
            LinearLayout linearLayout5 = new LinearLayout(context);
            this.Y1 = linearLayout5;
            linearLayout5.setPadding(hl.M(12.0f), hl.M(f), hl.M(12.0f), hl.M(f));
            linearLayout5.setClipToPadding(false);
            linearLayout5.setOrientation(0);
            int i15 = xrb.i6;
            vsb.R(linearLayout5, xrb.Y(T(i15), 6, 6), null, vsb.M(i15), this.J0);
            yg2 yg2Var = new yg2(24, this.J0, context);
            this.Z1 = yg2Var;
            yg2Var.b(xrb.h7, xrb.j7, xrb.k7);
            yg2Var.setDrawUnchecked(true);
            yg2Var.a(false, false);
            yg2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(yg2Var, rwe.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            vsb.X(textView5, i8, this.J0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(xd6.Z(2131743225, hl.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, rwe.t(-2, -2, 16, 9, 0, 0, 0));
            c3f.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new xga(this, (byte) 1));
            frameLayout8.addView(linearLayout5, rwe.e(-2, -2, 17));
            if (this.q1 == null) {
                View view2 = new View(context);
                vsb.h(xrb.d7, this.J0, view2);
                frameLayout8.addView(view2, rwe.a(-1.0f, this.c2 ? 0.66f : 1.0f / hl.p, 55));
            }
            this.b.addView(frameLayout8, rwe.e(-1, 58, 83));
            if (this.q1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        rl0 rl0Var = new rl0(this.N2.b(eu8Var, null));
        this.Q2 = rl0Var;
        if (qia.f()) {
            oa6.e(262144);
        }
        rl0Var.b(hl.M(72.0f), true);
        jl0 b14 = this.M2.b(this.y2, cyd.f(this.J0));
        this.P2 = b14;
        b14.U = true;
        b14.t(hl.M(29.0f), hl.M(29.0f), 0.0f, 0.0f);
        b14.v(hl.M(32.0f));
        b14.S.g = 0.4f;
        b14.o();
        jl0 b15 = this.L2.b(hhaVar, cyd.f(this.J0));
        this.R2 = b15;
        b15.s(hl.M(22.0f));
        b15.r(hl.M(f2));
        hhaVar.setPadding(hl.M(f2), hl.M(7.0f), hl.M(f2), hl.M(7.0f));
        FrameLayout frameLayout9 = this.t1;
        if (frameLayout9 != null) {
            jl0 b16 = this.L2.b(frameLayout9, cyd.f(this.J0));
            b16.r(hl.M(f2));
            b16.s(hl.M(22.0f));
            this.t1.setBackground(b16);
            this.t1.setPadding(hl.M(f2), hl.M(f2), hl.M(f2), hl.M(f2));
        }
        FrameLayout frameLayout10 = this.X1;
        if (frameLayout10 != null) {
            jl0 b17 = this.L2.b(frameLayout10, cyd.f(this.J0));
            b17.r(hl.M(f2));
            b17.s(hl.M(22.0f));
            this.X1.setBackground(b17);
            this.X1.setPadding(hl.M(f2), hl.M(f2), hl.M(f2), hl.M(f2));
        }
        X0(0);
        gk3.w4(k5.a(this.a));
        if (whaVar.d.isEmpty()) {
            lq7.f(this.a).b(this, lq7.r);
        }
        int i16 = this.a;
        byte b18 = 0;
        uh7.a0(i16).a.c(new at(i16, (int) b18, (Object) new kha(this), (byte) 6));
        qu6.d0(this.a).P0(true);
        this.X0.i(this.b);
        n05 n05Var2 = this.X0;
        n05Var2.a = new yga(this, b18);
        n05Var2.d = new y05(hl.M(48.0f));
        hl.R3(1.0f, ehaVar, true, false);
        hl.R3(1.0f, ehaVar2, false, false);
        ex0 ex0Var2 = this.c;
        yga ygaVar = new yga(this, (byte) 1);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(ex0Var2, ygaVar);
    }

    public static dia H0(Context context, a77 a77Var, String str, boolean z, String str2) {
        return new dia(context, a77Var != null ? se4.u(a77Var) : null, str, null, z, str2, null, false);
    }

    public static void R0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, trb trbVar) {
        int v0 = xrb.v0(i, trbVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            vsb.R(childAt, xrb.Y(v0, i4, i3), null, vsb.M(i), trbVar);
            i2++;
        }
    }

    @Override // nx0
    public final boolean D() {
        return false;
    }

    public final void E0(boolean z) {
        tr4 tr4Var = this.t2;
        l7 l7Var = tr4Var.r;
        l7 l7Var2 = tr4Var.r;
        boolean isEmpty = TextUtils.isEmpty(l7Var.getText());
        eha ehaVar = this.A1;
        eha ehaVar2 = this.B1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && l7Var2.hasFocus()) || this.H2)) {
            this.v2 = true;
            if (this.x2 == null) {
                hl.U3(ehaVar, false, 0.98f, true, true);
                hl.S3(ehaVar2, true);
            }
        } else {
            if (this.x2 == null) {
                hl.U3(ehaVar, true, 0.98f, true, true);
                hl.S3(ehaVar2, false);
            }
            z2 = false;
        }
        if (this.G2 != z2 || z) {
            this.G2 = z2;
            aia aiaVar = this.H1;
            aiaVar.f();
            this.F1.f();
            boolean z3 = this.G2;
            int i = this.F2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((e76) ehaVar2.getLayoutManager()).g1(0, -ehaVar2.getPaddingTop());
                } else {
                    ((e76) ehaVar2.getLayoutManager()).g1(0, this.F2 - ehaVar2.getPaddingTop());
                }
                aiaVar.E(l7Var2.getText().toString());
                return;
            }
            u75 u75Var = this.C1;
            if (i == Integer.MAX_VALUE) {
                u75Var.g1(0, 0);
            } else {
                u75Var.g1(0, 0);
            }
        }
    }

    public final void F0() {
        TLRPC.Dialog dialog = this.x2;
        if (dialog != null) {
            View view = null;
            this.x2 = null;
            byte b = 0;
            for (int i = 0; i < K0().getChildCount(); i++) {
                View childAt = K0().getChildAt(i);
                if ((childAt instanceof gia) && ((gia) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            pta ptaVar = this.w2;
            if (ptaVar != null) {
                ptaVar.d();
            }
            K0().setVisibility(0);
            tr4 tr4Var = this.t2;
            tr4Var.setVisibility(0);
            l7 l7Var = tr4Var.r;
            if (this.G2 || this.H2) {
                this.y2.I.v = true;
                l7Var.requestFocus();
                hl.F3(l7Var);
            }
            int[] iArr = new int[2];
            pta ptaVar2 = new pta(new yl4(1000.0f));
            qta qtaVar = new qta(0.0f);
            cv1 cv1Var = this.a2;
            qtaVar.b((cv1Var == null || !cv1Var.b) ? 800.0f : 10.0f);
            qtaVar.a(1.0f);
            ptaVar2.m = qtaVar;
            this.w2 = ptaVar2;
            ptaVar2.b(new wga(this, (gia) view, iArr, b));
            this.w2.a(new iw0(this, (byte) 10));
            this.w2.h();
        }
    }

    public final void G0() {
        boolean z = false;
        if (this.f2 == null && this.j2[0] == null) {
            return;
        }
        try {
            ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", J0()));
            tha thaVar = this.n2;
            if ((thaVar == null || !thaVar.B()) && (this.b2 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.f2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.b2).H0(new v64((byte) 7, z));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // nx0
    public void H() {
        super.H();
        iha ihaVar = this.n1;
        if (ihaVar != null) {
            ihaVar.o();
        }
    }

    public final int I0() {
        eha ehaVar = this.A1;
        if (ehaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = ehaVar.getChildAt(0);
        ba9 ba9Var = (ba9) ehaVar.H(childAt);
        if (ba9Var == null) {
            return -1000;
        }
        int paddingTop = ehaVar.getPaddingTop();
        if (ba9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String J0() {
        String str;
        String[] strArr = this.j2;
        rha rhaVar = this.R1;
        if (rhaVar != null) {
            str = strArr[rhaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.f2;
            String str2 = tL_exportedMessageLink != null ? tL_exportedMessageLink.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        yg2 yg2Var = this.Z1;
        if (yg2Var != null && yg2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", hl.o0(this.W1)).build().toString();
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    public final ra9 K0() {
        return (this.G2 || this.H2) ? this.B1 : this.A1;
    }

    public final void L0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        ra9 ra9Var = this.z1;
        ra9Var.setPivotX(width);
        ra9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        ra9Var.setScaleX(f3);
        ra9Var.setScaleY(f3);
        ra9Var.setAlpha(f);
        ra9 K0 = K0();
        K0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        K0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        K0.setScaleX(f4);
        K0.setScaleY(f4);
        float f5 = 1.0f - f;
        K0.setAlpha(f5);
        tr4 tr4Var = this.t2;
        tr4Var.setPivotX(tr4Var.getWidth() / 2.0f);
        tr4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        tr4Var.setScaleX(f6);
        tr4Var.setScaleY(f6);
        tr4Var.setAlpha(f5);
        a aVar = this.u2;
        aVar.getBackButton().setTranslationX((-hl.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(hl.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(hl.M(16.0f) * f5);
        aVar.setAlpha(f);
        ra9Var.getLocationInWindow(iArr);
        float interpolation = v43.g.getInterpolation(f);
        for (int i = 0; i < K0.getChildCount(); i++) {
            View childAt = K0.getChildAt(i);
            if (childAt instanceof gia) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < ra9Var.getChildCount(); i2++) {
            View childAt2 = ra9Var.getChildAt(i2);
            if (childAt2 instanceof mia) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((ra9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
            }
        }
        this.b.requestLayout();
        K0.invalidate();
    }

    public final void O0(boolean z) {
        byte b = 0;
        View[] viewArr = this.N1;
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
        AnimatorSet[] animatorSetArr = this.O1;
        AnimatorSet animatorSet = animatorSetArr[0];
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSetArr[0] = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(viewArr[0], (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        animatorSetArr[0].setDuration(150L);
        animatorSetArr[0].addListener(new nha(this, z, b));
        animatorSetArr[0].start();
    }

    @Override // nx0
    public final int P() {
        return this.b.getMeasuredHeight() - this.S1;
    }

    public final void P0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        zha zhaVar;
        if (dialog instanceof vha) {
            N0(view);
            return;
        }
        if (((view instanceof gia) && ((gia) view).G) || ((view instanceof qy8) && ((qy8) view).p0)) {
            T0(dialog.id, view);
            return;
        }
        ra9 ra9Var = this.z1;
        if (ra9Var.getVisibility() != 8 || (activity = this.b2) == null) {
            return;
        }
        boolean y = ig3.y(dialog.id);
        byte b = this.K1;
        if (y) {
            TLRPC.Chat M0 = ef7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if (gd2.T(M0) && !M0.megagroup) {
                TLRPC.Chat M02 = ef7.s1(this.a).M0(Long.valueOf(-dialog.id));
                if ((!gd2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M03 = xd6.M0(2131745316, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M03;
                    if (b == 3) {
                        if (gd2.P(10, M0)) {
                            idVar.U = xd6.M0(2131751041, null);
                        } else {
                            idVar.U = xd6.M0(2131751042, null);
                        }
                    } else if (b != 2) {
                        idVar.U = xd6.M0(2131752406, null);
                    } else if (this.i2) {
                        idVar.U = xd6.M0(2131746306, null);
                    } else if (gd2.P(10, M0)) {
                        idVar.U = xd6.M0(2131751049, null);
                    } else {
                        idVar.U = xd6.M0(2131751050, null);
                    }
                    tn8.y(null, 2131747550, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (ig3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M04 = xd6.M0(2131745316, null);
            id idVar2 = alertDialog$Builder2.a;
            idVar2.S = M04;
            if (b == 3) {
                idVar2.U = xd6.M0(2131743735, null);
            } else if (b != 0) {
                idVar2.U = xd6.M0(2131746895, null);
            } else {
                idVar2.U = xd6.M0(2131748850, null);
            }
            tn8.y(null, 2131747550, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        ik6 ik6Var = this.P1;
        if (ik6Var.h(j) >= 0) {
            ik6Var.l(dialog.id);
            this.Q1.remove(dialog);
            if (view instanceof qy8) {
                ((qy8) view).y(false, true);
            } else if (view instanceof gia) {
                ((gia) view).b(false, true);
            }
            X0(1);
        } else {
            TLRPC.User X1 = ef7.s1(this.a).X1(Long.valueOf(dialog.id));
            TLRPC.Chat M05 = ef7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if ((jfc.w(X1) && (((l = ef7.s1(this.a).h4.l(-X1.id)) != null && !l.isEmpty()) || !ef7.s1(this.a).h4.e(-X1.id))) || (ig3.y(dialog.id) && (gd2.c0(M05) || (gd2.p0(M05) && gd2.A(this.a, M05, 24))))) {
                this.x2 = dialog;
                this.D1.g1(0, this.k2 - ra9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                lha lhaVar = new lha(this, dialog, atomicReference, view);
                atomicReference.set(new at8((Object) this, (Object) atomicReference, (Object) lhaVar, (Object) dialog, (byte) 25));
                lq7 f = lq7.f(this.a);
                int i = lq7.t5;
                f.a(lhaVar, i);
                ArrayList l2 = ef7.s1(this.a).h4.l(-dialog.id);
                int i2 = this.a;
                if (l2 != null) {
                    lhaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    ef7.s1(i2).h4.o(-dialog.id);
                    hl.e3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            ik6Var.k(dialog.id, dialog);
            if (view instanceof qy8) {
                ((qy8) view).y(true, true);
            } else if (view instanceof gia) {
                ((gia) view).b(true, true);
            }
            X0(2);
            long j2 = wec.h(this.a).n;
            if (this.G2) {
                wha whaVar = this.F1;
                ik6 ik6Var2 = whaVar.e;
                ArrayList arrayList = whaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) ik6Var2.f(dialog.id);
                if (dialog2 == null) {
                    whaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                whaVar.f();
                this.v2 = false;
                tr4 tr4Var = this.t2;
                tr4Var.r.setText("");
                E0(false);
                hl.u1(tr4Var.r);
            }
        }
        aia aiaVar = this.H1;
        if (aiaVar == null || (zhaVar = aiaVar.I) == null) {
            return;
        }
        zhaVar.l(0, zhaVar.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v32 */
    public final void Q0(final boolean z) {
        int i;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ik6 ik6Var = this.P1;
            int m = ik6Var.m();
            hha hhaVar = this.m1;
            iha ihaVar = this.n1;
            if (i3 >= m) {
                Editable text = ihaVar.getText();
                qu3 qu3Var = ihaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = qu6.d0(this.a).Y(charSequenceArr, true, true);
                yg2 yg2Var = this.Z1;
                int i4 = (yg2Var == null || !yg2Var.a.q) ? -1 : this.W1;
                ArrayList arrayList = new ArrayList();
                if (this.I1 != null) {
                    i = 0;
                    while (i2 < ik6Var.m()) {
                        long j = ik6Var.j(i2);
                        long M1 = ef7.s1(this.a).M1(j);
                        if (M1 <= 0) {
                            M1 = ig3.j(ef7.s1(this.a).P2(j));
                        }
                        if (hhaVar.getTag() != null && qu3Var.length() > 0 && M1 > 0) {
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
                    rha rhaVar = this.R1;
                    ?? r9 = rhaVar != null ? rhaVar.e : 0;
                    if (this.A2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < ik6Var.m()) {
                            long j2 = ik6Var.j(i5);
                            long M12 = ef7.s1(this.a).M1(j2);
                            if (M12 <= 0) {
                                M12 = ig3.j(ef7.s1(this.a).P2(j2));
                            }
                            int i7 = i2;
                            if (this.A2 != null && hhaVar.getTag() != null && qu3Var.length() > 0 && charSequenceArr[i7] != null && M12 > 0) {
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
                        if (this.J1[r9] != null) {
                            for (int i9 = 0; i9 < ik6Var.m(); i9++) {
                                long j3 = ik6Var.j(i9);
                                long M13 = ef7.s1(this.a).M1(j3);
                                if (M13 <= 0) {
                                    M13 = ig3.j(ef7.s1(this.a).P2(j3));
                                }
                                if (hhaVar.getTag() != null && qu3Var.length() > 0 && M13 > 0) {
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
                jj.Z(this.a, arrayList, i, new ngc() { // from class: cha
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [trb] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // ngc
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        a77 a77Var;
                        iha ihaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        a77 a77Var2;
                        iba b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        a77 a77Var3;
                        a77 a77Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        dia diaVar = dia.this;
                        String[] strArr2 = diaVar.J1;
                        hha hhaVar2 = diaVar.m1;
                        iha ihaVar3 = diaVar.n1;
                        HashMap hashMap3 = diaVar.Q1;
                        Long l3 = 0L;
                        ik6 ik6Var2 = diaVar.P1;
                        ArrayList arrayList4 = diaVar.I1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= ik6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = ik6Var2.j(i15);
                                boolean B2 = ef7.s1(diaVar.a).B2(j7);
                                hha hhaVar3 = hhaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(ik6Var2.f(j7));
                                if (tL_forumTopic2 == null || !B2) {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = ig3.n(tL_forumTopic2.from_id);
                                }
                                if (tL_forumTopic2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    a77Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    a77Var3 = new a77(diaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (a77Var3 != null) {
                                    a77Var3.p = true;
                                }
                                if (hhaVar3.getTag() == null || ihaVar3.a.length() <= 0) {
                                    a77Var4 = a77Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    a77Var4 = a77Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    iba b2 = iba.b(charSequence == null ? null : charSequence.toString(), j7, a77Var4, a77Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.Q = l5 == null ? 0L : l5.longValue();
                                    b2.R = j6;
                                    kba.B(diaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = kba.B(diaVar.a).p0(diaVar.I1, j7, !diaVar.D2, false, z10, 0, 0, a77Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (ik6Var2.m() == 1) {
                                    jj.q0(p0, r11, diaVar.a2);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                hhaVar2 = hhaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) ik6Var2.f(longValue2);
                                ik6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!ik6Var2.i()) {
                                diaVar.M0(ik6Var2, arrayList2.size(), ik6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(ik6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            rha rhaVar2 = diaVar.R1;
                            ?? r12 = rhaVar2 != null ? rhaVar2.e : 0;
                            if (diaVar.A2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < ik6Var2.m()) {
                                    long j8 = ik6Var2.j(i17);
                                    boolean B22 = ef7.s1(diaVar.a).B2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(ik6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !B22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = ig3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || B22) {
                                        i13 = i17;
                                        l = l6;
                                        a77Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        a77Var2 = new a77(diaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (diaVar.A2 != null) {
                                        if (hhaVar2.getTag() != null && ihaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            a77 a77Var5 = a77Var2;
                                            a77Var2 = a77Var5;
                                            kba.B(diaVar.a).q0(iba.b(charSequenceArr3[0].toString(), j8, null, a77Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = iba.b(null, j8, a77Var2, a77Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = diaVar.A2;
                                    } else if (hhaVar2.getTag() == null || ihaVar3.a.length() <= 0) {
                                        b = iba.b(strArr[r12], j8, a77Var2, a77Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = iba.b(charSequence2 == null ? null : charSequence2.toString(), j8, a77Var2, a77Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.Q = l == null ? 0L : l.longValue();
                                    b.R = j5;
                                    kba.B(diaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < ik6Var2.m()) {
                                    long j9 = ik6Var2.j(i18);
                                    boolean B23 = ef7.s1(diaVar.a).B2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(ik6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !B23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = ig3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || B23) {
                                        z3 = z14;
                                        c = 0;
                                        a77Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        a77Var = new a77(diaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (hhaVar2.getTag() == null || ihaVar3.a.length() <= 0) {
                                        ihaVar2 = ihaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        iba b3 = iba.b(charSequence3 == null ? null : charSequence3.toString(), j9, a77Var, a77Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            ihaVar2 = ihaVar3;
                                            longValue = 0;
                                        } else {
                                            ihaVar2 = ihaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.Q = longValue;
                                        b3.R = j4;
                                        kba.B(diaVar.a).q0(b3);
                                    }
                                    a77 a77Var6 = a77Var;
                                    iba b4 = iba.b(strArr2[r12], j9, a77Var6, a77Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.Q = l7 == null ? 0L : l7.longValue();
                                    b4.R = j4;
                                    kba.B(diaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    ihaVar3 = ihaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                diaVar.M0(ik6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(ik6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            diaVar.M0(ik6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(ik6Var2.n(i11)), !z2);
                        }
                        tha thaVar = diaVar.n2;
                        if (thaVar != null) {
                            thaVar.u();
                        }
                        diaVar.dismiss();
                    }
                });
                return;
            }
            if (jj.h(getContext(), this.a, ik6Var.j(i3), hhaVar.getTag() != null && ihaVar.a.length() > 0)) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void S0(boolean z) {
        hha hhaVar = this.m1;
        byte b = 1;
        if (z == (hhaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.y1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        hhaVar.setTag(z ? 1 : null);
        iha ihaVar = this.n1;
        if (ihaVar.getEditText().isFocused()) {
            hl.u1(ihaVar.getEditText());
        }
        ihaVar.k(true);
        FrameLayout frameLayout = this.X1;
        hha hhaVar2 = this.p1;
        FrameLayout frameLayout2 = this.q1;
        if (z) {
            hhaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            hhaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = hlc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.x1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = hlc.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.y1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(hhaVar, (Property<hha, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(hhaVar2, (Property<hha, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(hhaVar2, (Property<hha, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(hhaVar2, (Property<hha, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            arrayList.add(ObjectAnimator.ofFloat(this.N1[1], (Property<View, Float>) property, z ? 1.0f : 0.0f));
        }
        FrameLayout frameLayout3 = this.t1;
        if (frameLayout3 != null) {
            Property property2 = View.TRANSLATION_Y;
            if (this.c2 && z) {
                f = hl.M(this.Y1 != null ? 5.0f : 16.0f);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property2, f));
        }
        this.y1.playTogether(arrayList);
        this.y1.setInterpolator(new DecelerateInterpolator());
        this.y1.setDuration(180L);
        this.y1.addListener(new nha(this, z, b));
        this.y1.start();
    }

    public final void T0(long j, View view) {
        int i = -this.C2;
        this.C2 = i;
        hl.B3(i, view, null);
        yw0.E.a();
        String r = j >= 0 ? jfc.r(ef7.s1(this.a).X1(Long.valueOf(j))) : "";
        boolean M3 = ef7.s1(this.a).M3();
        trb trbVar = this.J0;
        byte b = 1;
        FrameLayout frameLayout = this.v1;
        (M3 ? new e31(frameLayout, trbVar).Q(R.raw.star_premium_2, 36, hl.T2(xd6.a0(null, null, 2131743407, r))) : new e31(frameLayout, trbVar).K(R.raw.star_premium_2, hl.T2(xd6.a0(null, null, 2131743407, r)), xd6.M0(2131743406, null), new zga(this, b))).j();
    }

    public final void U0() {
        hb hbVar;
        hha hhaVar = this.m1;
        if (hhaVar == null) {
            return;
        }
        iha ihaVar = this.n1;
        if (ihaVar == null || !ihaVar.m()) {
            pha phaVar = this.y2;
            if (phaVar != null && (hbVar = phaVar.I) != null && !hbVar.f) {
                Typeface typeface = hl.a;
            }
        } else {
            ihaVar.getEmojiPaddingShown();
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.X1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + hl.M(48.0f);
        }
        FrameLayout frameLayout2 = this.q1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        hhaVar.setTranslationY(f2);
        this.p1.setTranslationY(f2);
    }

    public final void V0() {
        if (this.m2) {
            return;
        }
        boolean z = this.G2;
        eha ehaVar = this.A1;
        eha ehaVar2 = this.B1;
        eha ehaVar3 = z ? ehaVar2 : ehaVar;
        if (ehaVar3.getChildCount() > 0) {
            View childAt = ehaVar3.getChildAt(0);
            for (int i = 0; i < ehaVar3.getChildCount(); i++) {
                if (ehaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = ehaVar3.getChildAt(i);
                }
            }
            ba9 ba9Var = (ba9) ehaVar3.H(childAt);
            int top = childAt.getTop() - hl.M(8.0f);
            int i2 = (top <= 0 || ba9Var == null || ba9Var.b() != 0) ? 0 : top;
            if (top < 0 || ba9Var == null || ba9Var.b() != 0) {
                this.F2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                O0(true);
                top = i2;
            } else {
                this.F2 = childAt.getTop();
                O0(false);
            }
            ra9 ra9Var = this.z1;
            if (ra9Var.getVisibility() == 0) {
                if (ra9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = ra9Var.getChildAt(0);
                for (int i3 = 0; i3 < ra9Var.getChildCount(); i3++) {
                    if (ra9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = ra9Var.getChildAt(i3);
                    }
                }
                ba9 ba9Var2 = (ba9) ra9Var.H(childAt2);
                int top2 = childAt2.getTop() - hl.M(8.0f);
                int i4 = (top2 <= 0 || ba9Var2 == null || ba9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || ba9Var2 == null || ba9Var2.b() != 0) {
                    this.F2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    O0(true);
                    top2 = i4;
                } else {
                    this.F2 = childAt2.getTop();
                    O0(false);
                }
                top = hl.V1(ra9Var.getAlpha(), top, top2);
            }
            int i5 = this.k2;
            if (i5 != top) {
                this.l2 = i5;
                float f = top;
                int i6 = (int) (this.o2 + f);
                this.k2 = i6;
                ehaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.o2 + f);
                this.k2 = i7;
                ehaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.o2);
                this.k2 = i8;
                ra9Var.setTopGlowOffset(i8);
                this.l1.setTranslationY(this.k2 + this.o2);
                this.L1.setTranslationY(this.k2 + this.o2);
                this.b.invalidate();
            }
        }
    }

    public final void W0() {
        xpa xpaVar = this.u1;
        if (xpaVar != null) {
            String J0 = J0();
            if (J0.startsWith("https://")) {
                J0 = J0.substring(8);
            } else if (J0.startsWith("http://")) {
                J0 = J0.substring(7);
            }
            xpaVar.l(J0, false);
        }
    }

    public final void X0(int i) {
        ik6 ik6Var = this.P1;
        if (ik6Var.m() == 0) {
            S0(false);
            return;
        }
        ArrayList arrayList = this.I1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.m1.getTag();
        iha ihaVar = this.n1;
        if (tag != null && ihaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < ik6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) ik6Var.n(i2)).id;
            long M1 = ef7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = ig3.j(ef7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, ik6Var.m());
        boolean z = i != 0;
        pi3 pi3Var = this.o1;
        pi3Var.g(max, z);
        pi3Var.i(size, j, i != 0);
        S0(true);
        ihaVar.setPadding(0, 0, Math.max(hl.M(84.0f), pi3Var.l()), 0);
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.r;
        if (i == i3) {
            wha whaVar = this.F1;
            if (whaVar != null) {
                whaVar.E();
            }
            lq7.f(this.a).n(this, i3);
        }
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        iha ihaVar = this.n1;
        if (ihaVar != null) {
            hl.u1(ihaVar.getEditText());
        }
        this.T1 = false;
        super.dismiss();
        lq7.f(this.a).n(this, lq7.r);
    }

    @Override // nx0, android.app.Dialog
    public final void onBackPressed() {
        if (this.x2 != null) {
            F0();
            return;
        }
        iha ihaVar = this.n1;
        if (ihaVar == null || !ihaVar.e) {
            super.onBackPressed();
        } else {
            ihaVar.k(true);
        }
    }

    @Override // nx0
    public final void q0() {
        try {
            super.q0();
            g15 g15Var = this.K2;
            if (g15Var != null) {
                g15Var.a(xrb.v0(xrb.d6, this.J0));
            }
            ex0 ex0Var = this.c;
            if (ex0Var != null) {
                boolean z = hl.B(xrb.v0(xrb.h5, this.J0)) > 0.721f;
                if (z != this.S2) {
                    this.S2 = z;
                    hl.k3(ex0Var, z);
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public void N0(View view) {
    }

    public void M0(ik6 ik6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public dia(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public dia(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, trb trbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, trbVar);
    }
}
