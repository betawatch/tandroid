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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class qla extends qy0 implements ut7 {
    public static final /* synthetic */ int P2 = 0;
    public final zg4 A1;
    public o8 A2;
    public final jla B1;
    public int B2;
    public final ola C1;
    public boolean C2;
    public final nla D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final at3 F2;
    public final byte G1;
    public final n35 G2;
    public final pab H1;
    public final nm0 H2;
    public final Drawable I1;
    public final nm0 I2;
    public final View[] J1;
    public final nm0 J2;
    public final AnimatorSet[] K1;
    public final ps0 K2;
    public final qm6 L1;
    public final lm0 L2;
    public final HashMap M1;
    public final um0 M2;
    public final ela N1;
    public final lm0 N2;
    public int O1;
    public boolean O2;
    public boolean P1;
    public final boolean Q1;
    public boolean R1;
    public final int S1;
    public final FrameLayout T1;
    public final LinearLayout U1;
    public final ii2 V1;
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
    public final uka i1;
    public boolean i2;
    public final vka j1;
    public gla j2;
    public final hk3 k1;
    public float k2;
    public final uka l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final ox8 o1;
    public final gd9 o2;
    public final FrameLayout p1;
    public final wt4 p2;
    public final tta q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public jxa s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final cla u2;
    public final ce9 v1;
    public ArrayList v2;
    public final rka w1;
    public TL_stories.StoryItem w2;
    public final rka x1;
    public uu5 x2;
    public final ba5 y1;
    public int y2;
    public final ba5 z1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qla(Context context, gw1 gw1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, nvb nvbVar) {
        super(1, nvbVar, context, true);
        byte b;
        int i;
        float f;
        rka rkaVar;
        rka rkaVar2;
        LinearLayout linearLayout;
        int i2;
        byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.F1 = strArr;
        this.J1 = new View[2];
        this.K1 = new AnimatorSet[2];
        this.L1 = new qm6();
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
        this.x2 = uu5.e;
        this.y2 = 4;
        this.z2 = true;
        this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        ul.T(getWindow());
        n35 d = this.V0.d(new lka(this, b5));
        this.G2 = d;
        if (Build.VERSION.SDK_INT < 31 || !fma.f()) {
            this.F2 = null;
            nm0 nm0Var = new nm0(d, d, d);
            nm0Var.j = this.V0;
            this.I2 = nm0Var;
            this.H2 = nm0Var;
            this.J2 = nm0Var;
        } else {
            at3 at3Var = new at3(false);
            this.F2 = at3Var;
            this.V0.a(at3Var);
            q35 q35Var = new q35(d);
            q35Var.f = d;
            q35Var.d = at3Var;
            q35Var.e = -2;
            q35 q35Var2 = new q35(d);
            q35Var2.f = d;
            q35Var2.d = at3Var;
            q35Var2.e = -3;
            nm0 nm0Var2 = new nm0(q35Var, q35Var, q35Var);
            this.H2 = nm0Var2;
            nm0Var2.k = true;
            int M = wc6.e(262144) ? ul.M(8.0f) : ul.M(48.0f);
            nm0Var2.d = M;
            nm0Var2.e = M;
            nm0Var2.j = this.V0;
            nm0 nm0Var3 = new nm0(q35Var2, q35Var2, q35Var2);
            this.I2 = nm0Var3;
            nm0Var3.k = true;
            int M2 = ul.M(48.0f);
            nm0Var3.d = M2;
            nm0Var3.e = M2;
            t25 t25Var = this.V0;
            nm0Var3.j = t25Var;
            nm0 nm0Var4 = new nm0(d, d, d);
            this.J2 = nm0Var4;
            nm0Var4.j = t25Var;
        }
        this.H0 = nvbVar;
        this.Q1 = z4;
        this.X1 = ul.X(context);
        this.Y1 = z3;
        byte b6 = 3;
        if (z3) {
            this.H0 = new a83(b6);
        }
        d.a(svb.w0(svb.d6, this.H0));
        this.W1 = gw1Var;
        Drawable e = f10.e(context, R.drawable.sheet_shadow_round);
        this.I1 = e;
        int i5 = svb.h5;
        this.a0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(svb.w0(i5, this.H0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.V = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            k97 k97Var = (k97) arrayList.get(0);
            String q = ai3.q(qh7.s1(this.a).b2(k97.B0(k97Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                ez6.u(sb, qh7.s1(this.a).P2, "/", q, "/");
                sb.append(k97Var.f1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && k97Var.A2()) {
                    strArr2[0] = f10.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.E1 = arrayList;
        this.D1 = new nla(this, context);
        this.e2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.F = true;
        this.x0 = new lu(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                k97 k97Var2 = (k97) this.E1.get(i6);
                if (k97Var2.D4()) {
                    this.G1 = (byte) 3;
                } else if (k97Var2.T3()) {
                    byte b7 = k97Var2.Z3() ? (byte) 2 : (byte) 1;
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
            tL_channels_exportMessageLink.id = ((k97) arrayList.get(0)).f1();
            tL_channels_exportMessageLink.channel = qh7.s1(this.a).h1(((k97) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_exportMessageLink, new iq7(this, context, (byte) 27));
        }
        cla claVar = new cla(this, context);
        this.u2 = claVar;
        this.b = claVar;
        claVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.s0;
        viewGroup.setPadding(i7, 0, i7, this.x2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.h1 = frameLayout;
        frameLayout.setBackground(new dla(this));
        if (this.Y1 && this.f2[1] != null) {
            ela elaVar = new ela(this, context);
            this.N1 = elaVar;
            frameLayout.addView(elaVar, n0f.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        wt4 wt4Var = new wt4(context, this.H0);
        this.p2 = wt4Var;
        wka wkaVar = new wka(this, b2);
        n7 n7Var = wt4Var.r;
        n7Var.addTextChangedListener(wkaVar);
        n7Var.setHint(fg6.M0(2131745113, null));
        n7Var.setOnEditorActionListener(new t6(this, (byte) 23));
        wt4Var.setCloseButtonOnClickListener(new mka(this, b4));
        frameLayout.addView(wt4Var, n0f.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.q2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = svb.j5;
        qwb.l(aVar, 5, i8, this.H0);
        qwb.l(aVar, 6, svb.q5, this.H0);
        qwb.l(aVar, 1, svb.z6, null);
        qwb.l(aVar, 3, svb.u8, null);
        aVar.setActionBarMenuOnItemClick(new qu8(this, (byte) 15));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, n0f.e(-1, 58, 83));
        ce9 ce9Var = new ce9(context, this.H0);
        this.v1 = ce9Var;
        ba5 ba5Var = new ba5(4);
        this.z1 = ba5Var;
        ce9Var.setLayoutManager(ba5Var);
        ba5Var.O = new ska(this, b3);
        ce9Var.setOnScrollListener(new tka(this, b3));
        ola olaVar = new ola(this, context);
        this.C1 = olaVar;
        ce9Var.setAdapter(olaVar);
        int i9 = svb.A5;
        qwb.l(ce9Var, 21, i9, this.H0);
        ce9Var.setVerticalScrollBarEnabled(false);
        ce9Var.setHorizontalScrollBarEnabled(false);
        ce9Var.setOverScrollMode(2);
        ce9Var.setSelectorDrawableColor(0);
        byte b8 = 28;
        ce9Var.setItemSelectorColorProvider(new kw9(b8));
        ce9Var.setPadding(0, 0, 0, ul.M(48.0f));
        ce9Var.setClipToPadding(false);
        byte b9 = 11;
        ce9Var.i(new hs1(b9));
        ce9Var.setOnItemClickListener(new qd9(this) { // from class: nka
            public final /* synthetic */ qla b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // qd9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b10 = b4;
                TLRPC.Dialog dialog2 = null;
                qla qlaVar = this.b;
                switch (b10) {
                    case 0:
                        wt4 wt4Var2 = qlaVar.p2;
                        HashMap hashMap = qlaVar.M1;
                        qm6 qm6Var = qlaVar.L1;
                        jla jlaVar = qlaVar.B1;
                        ola olaVar2 = qlaVar.C1;
                        if (olaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = qlaVar.t2;
                            if (dialog3 != null) {
                                qm6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                qlaVar.R0(2);
                                if (qlaVar.C2 || qlaVar.D2) {
                                    if (((TLRPC.Dialog) jlaVar.e.f(dialog3.id)) == null) {
                                        jlaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = jlaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    jlaVar.f();
                                    qlaVar.r2 = false;
                                    wt4Var2.r.setText("");
                                    qlaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < qlaVar.E0().getChildCount(); i11++) {
                                    View childAt = qlaVar.E0().getChildAt(i11);
                                    if (childAt instanceof tla) {
                                        tla tlaVar = (tla) childAt;
                                        if (tlaVar.getCurrentDialog() == qlaVar.t2.id) {
                                            tlaVar.d(null, false, true);
                                            tlaVar.b(true, true);
                                        }
                                    }
                                }
                                qlaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = olaVar2.E(i10);
                            if (E != null && (dialog = qlaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = qh7.s1(qlaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = qlaVar.t2;
                                qm6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                qlaVar.R0(2);
                                if (qlaVar.C2 || qlaVar.D2) {
                                    if (((TLRPC.Dialog) jlaVar.e.f(dialog4.id)) == null) {
                                        jlaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = jlaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    jlaVar.f();
                                    qlaVar.r2 = false;
                                    wt4Var2.r.setText("");
                                    qlaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < qlaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = qlaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof tla) {
                                        tla tlaVar2 = (tla) childAt2;
                                        if (tlaVar2.getCurrentDialog() == qlaVar.t2.id) {
                                            tlaVar2.d(E, B2, true);
                                            tlaVar2.b(true, true);
                                        }
                                    }
                                }
                                qlaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = qlaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                qlaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            nla nlaVar = qlaVar.D1;
                            qla qlaVar2 = nlaVar.L;
                            int i14 = nlaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = nlaVar.d.size();
                                    ArrayList arrayList5 = nlaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((fla) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = nlaVar.e.d;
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
                                    qlaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < qlaVar2.v2.size()) {
                                    TLObject tLObject2 = ((vn3) qlaVar2.v2.get(i16)).a;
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
        ce9Var.setVisibility(8);
        this.b.addView(ce9Var, n0f.e(-1, -1, 51));
        rka rkaVar3 = new rka(this, context, this.H0, b4);
        this.w1 = rkaVar3;
        rkaVar3.setSelectorDrawableColor(0);
        rkaVar3.setItemSelectorColorProvider(new kw9(b8));
        rkaVar3.setPadding(0, 0, 0, ul.M(48.0f));
        rkaVar3.setClipToPadding(false);
        getContext();
        ba5 ba5Var2 = new ba5(4);
        this.y1 = ba5Var2;
        rkaVar3.setLayoutManager(ba5Var2);
        this.K2 = new ps0(this, b9);
        ba5Var2.O = new ska(this, b4);
        rkaVar3.setHorizontalScrollBarEnabled(false);
        rkaVar3.setVerticalScrollBarEnabled(false);
        rkaVar3.setOverScrollMode(2);
        rkaVar3.i(new hs1(b));
        this.b.addView(rkaVar3, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        jla jlaVar = new jla(this, context);
        this.B1 = jlaVar;
        rkaVar3.setAdapter(jlaVar);
        qwb.l(rkaVar3, 21, i9, this.H0);
        final byte b10 = 1;
        rkaVar3.setOnItemClickListener(new qd9(this) { // from class: nka
            public final /* synthetic */ qla b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // qd9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b102 = b10;
                TLRPC.Dialog dialog2 = null;
                qla qlaVar = this.b;
                switch (b102) {
                    case 0:
                        wt4 wt4Var2 = qlaVar.p2;
                        HashMap hashMap = qlaVar.M1;
                        qm6 qm6Var = qlaVar.L1;
                        jla jlaVar2 = qlaVar.B1;
                        ola olaVar2 = qlaVar.C1;
                        if (olaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = qlaVar.t2;
                            if (dialog3 != null) {
                                qm6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                qlaVar.R0(2);
                                if (qlaVar.C2 || qlaVar.D2) {
                                    if (((TLRPC.Dialog) jlaVar2.e.f(dialog3.id)) == null) {
                                        jlaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = jlaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    jlaVar2.f();
                                    qlaVar.r2 = false;
                                    wt4Var2.r.setText("");
                                    qlaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < qlaVar.E0().getChildCount(); i11++) {
                                    View childAt = qlaVar.E0().getChildAt(i11);
                                    if (childAt instanceof tla) {
                                        tla tlaVar = (tla) childAt;
                                        if (tlaVar.getCurrentDialog() == qlaVar.t2.id) {
                                            tlaVar.d(null, false, true);
                                            tlaVar.b(true, true);
                                        }
                                    }
                                }
                                qlaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = olaVar2.E(i10);
                            if (E != null && (dialog = qlaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = qh7.s1(qlaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = qlaVar.t2;
                                qm6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                qlaVar.R0(2);
                                if (qlaVar.C2 || qlaVar.D2) {
                                    if (((TLRPC.Dialog) jlaVar2.e.f(dialog4.id)) == null) {
                                        jlaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = jlaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    jlaVar2.f();
                                    qlaVar.r2 = false;
                                    wt4Var2.r.setText("");
                                    qlaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < qlaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = qlaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof tla) {
                                        tla tlaVar2 = (tla) childAt2;
                                        if (tlaVar2.getCurrentDialog() == qlaVar.t2.id) {
                                            tlaVar2.d(E, B2, true);
                                            tlaVar2.b(true, true);
                                        }
                                    }
                                }
                                qlaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = qlaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                qlaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            nla nlaVar = qlaVar.D1;
                            qla qlaVar2 = nlaVar.L;
                            int i14 = nlaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = nlaVar.d.size();
                                    ArrayList arrayList5 = nlaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((fla) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = nlaVar.e.d;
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
                                    qlaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < qlaVar2.v2.size()) {
                                    TLObject tLObject2 = ((vn3) qlaVar2.v2.get(i16)).a;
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
        rkaVar3.setOnScrollListener(new tka(this, b4));
        this.V0.b(rkaVar3);
        rka rkaVar4 = new rka(this, context, this.H0, b10);
        this.x1 = rkaVar4;
        rkaVar4.setItemSelectorColorProvider(new kw9(b8));
        rkaVar4.setSelectorDrawableColor(0);
        rkaVar4.setPadding(0, 0, 0, ul.M(48.0f));
        rkaVar4.setClipToPadding(false);
        getContext();
        zg4 zg4Var = new zg4(4, 0, rkaVar4);
        this.A1 = zg4Var;
        rkaVar4.setLayoutManager(zg4Var);
        byte b11 = 1;
        zg4Var.O = new ska(this, b11);
        rkaVar4.setOnItemClickListener(new qd9(this) { // from class: nka
            public final /* synthetic */ qla b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // qd9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b102 = b3;
                TLRPC.Dialog dialog2 = null;
                qla qlaVar = this.b;
                switch (b102) {
                    case 0:
                        wt4 wt4Var2 = qlaVar.p2;
                        HashMap hashMap = qlaVar.M1;
                        qm6 qm6Var = qlaVar.L1;
                        jla jlaVar2 = qlaVar.B1;
                        ola olaVar2 = qlaVar.C1;
                        if (olaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = qlaVar.t2;
                            if (dialog3 != null) {
                                qm6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                qlaVar.R0(2);
                                if (qlaVar.C2 || qlaVar.D2) {
                                    if (((TLRPC.Dialog) jlaVar2.e.f(dialog3.id)) == null) {
                                        jlaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = jlaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    jlaVar2.f();
                                    qlaVar.r2 = false;
                                    wt4Var2.r.setText("");
                                    qlaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < qlaVar.E0().getChildCount(); i11++) {
                                    View childAt = qlaVar.E0().getChildAt(i11);
                                    if (childAt instanceof tla) {
                                        tla tlaVar = (tla) childAt;
                                        if (tlaVar.getCurrentDialog() == qlaVar.t2.id) {
                                            tlaVar.d(null, false, true);
                                            tlaVar.b(true, true);
                                        }
                                    }
                                }
                                qlaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = olaVar2.E(i10);
                            if (E != null && (dialog = qlaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = qh7.s1(qlaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = qlaVar.t2;
                                qm6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                qlaVar.R0(2);
                                if (qlaVar.C2 || qlaVar.D2) {
                                    if (((TLRPC.Dialog) jlaVar2.e.f(dialog4.id)) == null) {
                                        jlaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = jlaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    jlaVar2.f();
                                    qlaVar.r2 = false;
                                    wt4Var2.r.setText("");
                                    qlaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < qlaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = qlaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof tla) {
                                        tla tlaVar2 = (tla) childAt2;
                                        if (tlaVar2.getCurrentDialog() == qlaVar.t2.id) {
                                            tlaVar2.d(E, B2, true);
                                            tlaVar2.b(true, true);
                                        }
                                    }
                                }
                                qlaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = qlaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                qlaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            nla nlaVar = qlaVar.D1;
                            qla qlaVar2 = nlaVar.L;
                            int i14 = nlaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = nlaVar.d.size();
                                    ArrayList arrayList5 = nlaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((fla) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = nlaVar.e.d;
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
                                    qlaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < qlaVar2.v2.size()) {
                                    TLObject tLObject2 = ((vn3) qlaVar2.v2.get(i16)).a;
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
        rkaVar4.setHasFixedSize(true);
        rkaVar4.setItemAnimator(null);
        rkaVar4.setHorizontalScrollBarEnabled(false);
        rkaVar4.setVerticalScrollBarEnabled(false);
        rkaVar4.setOnScrollListener(new tka(this, b11));
        rkaVar4.i(new hs1((byte) 13));
        rkaVar4.setAdapter(this.D1);
        qwb.l(rkaVar4, 21, i9, this.H0);
        this.o2 = new gd9(rkaVar4, true);
        wn4 wn4Var = new wn4(context, this.H0);
        wn4Var.setViewType(12);
        pab pabVar = new pab(context, wn4Var, 1, this.H0);
        this.H1 = pabVar;
        pabVar.addView(wn4Var, 0);
        pabVar.setAnimateLayoutChange(true);
        pabVar.e(false, false);
        boolean z5 = this.Y1;
        hxa hxaVar = pabVar.d;
        if (z5) {
            qwb.X(hxaVar, svb.ch, this.H0);
        }
        hxaVar.setText(fg6.M0(2131747846, null));
        rkaVar4.setEmptyView(pabVar);
        rkaVar4.setHideIfEmpty(false);
        rkaVar4.X1 = true;
        rkaVar4.Y1 = false;
        this.b.addView(pabVar, n0f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(rkaVar4, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        ox8 ox8Var = new ox8((byte) 6, context, this);
        this.o1 = ox8Var;
        this.b.addView(ox8Var, n0f.e(-1, yt7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ul.g1(), 51);
        layoutParams.topMargin = ul.M((!this.Y1 || this.f2[1] == null) ? 58.0f : 111.0f);
        this.J1[0] = new View(context);
        View view = this.J1[0];
        int i10 = svb.V5;
        qwb.h(i10, this.H0, view);
        this.J1[0].setAlpha(0.0f);
        this.J1[0].setTag(1);
        this.b.addView(this.J1[0], layoutParams);
        this.b.addView(frameLayout, n0f.e(-1, (!this.Y1 || this.f2[1] == null) ? 58 : yt7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, ul.g1(), 83);
        layoutParams2.bottomMargin = ul.M(48.0f);
        this.J1[1] = new View(context);
        qwb.h(i10, this.H0, this.J1[1]);
        this.J1[1].setLayoutParams(layoutParams2);
        if (this.e2 || this.f2[0] != null) {
            f = 4.0f;
            if (this.Y1) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.m1 = frameLayout2;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.p1 = frameLayout3;
                frameLayout2.addView(frameLayout3, n0f.d(-1, -1.0f, yt7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, n0f.e(-1, -1, yt7.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                b7f.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new kka(this, (byte) 4));
                tta ttaVar = new tta(context);
                this.q1 = ttaVar;
                ttaVar.setTextSize(15);
                qwb.W(ttaVar, svb.Il, this.H0);
                ttaVar.setEllipsizeByGradient(true);
                Q0();
                linearLayout3.addView(ttaVar, n0f.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                qwb.X(textView, svb.G6, this.H0);
                textView.setText(fg6.M0(2131751725, null).toUpperCase());
                textView.setPadding(ul.M(9.0f), 0, ul.M(9.0f), 0);
                textView.setTypeface(ul.o());
                textView.setGravity(17);
                int i11 = svb.i6;
                kg0 Y = svb.Y(svb.w0(i11, this.H0), 4, 4);
                mwb M3 = qwb.M(i11);
                nvb nvbVar2 = this.H0;
                textView.setBackground(Y);
                rkaVar2 = rkaVar4;
                qwb.j(textView, Y, null, M3, nvbVar2);
                linearLayout3.addView(textView, n0f.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new kka(this, (byte) 5));
                b7f.a(textView);
                this.b.addView(frameLayout2, n0f.e(-1, 58, 83));
                ArrayList arrayList2 = this.E1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((k97) this.E1.get(0)).k != null && ((k97) this.E1.get(0)).k.forwards > 0) {
                    final k97 k97Var3 = (k97) this.E1.get(0);
                    if (se2.N(qh7.s1(this.a).M0(Long.valueOf(-k97.B0(k97Var3.k)))) && !k97.m3(k97Var3.k)) {
                        final byte b12 = 0;
                        linearLayout = to9.j(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: qka
                            public final /* synthetic */ qla b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b13 = b12;
                                k97 k97Var4 = k97Var3;
                                qla qlaVar = this.b;
                                switch (b13) {
                                    case 0:
                                        e eVar = qlaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            qlaVar.dismiss();
                                            eVar.presentFragment(new tb7(k97Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = qlaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            qlaVar.dismiss();
                                            eVar2.presentFragment(new tb7(k97Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(ul.M(8.0f), ul.M(4.0f), ul.M(8.0f), ul.M(4.0f));
                        kg0 Y2 = svb.Y(svb.w0(i11, this.H0), 6, 6);
                        mwb M4 = qwb.M(i11);
                        nvb nvbVar3 = this.H0;
                        linearLayout.setBackground(Y2);
                        qwb.j(linearLayout, Y2, null, M4, nvbVar3);
                        b7f.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = svb.Kl;
                        qwb.s(imageView, i12, this.H0, PorterDuff.Mode.SRC_IN);
                        rkaVar = rkaVar3;
                        linearLayout.addView(imageView, n0f.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        qwb.X(textView2, i12, this.H0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(fg6.E(k97Var3.k.forwards, ','));
                        linearLayout.addView(textView2, n0f.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, n0f.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, n0f.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                rkaVar = rkaVar3;
                linearLayout = null;
                i2 = 11;
                linearLayout2.addView(linearLayout3, n0f.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                rkaVar = rkaVar3;
                rkaVar2 = rkaVar4;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.m1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.p1 = frameLayout5;
                frameLayout4.addView(frameLayout5, n0f.d(-1, -1.0f, yt7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = svb.i6;
                kg0 Y3 = svb.Y(svb.w0(i13, this.H0), 20, 20);
                mwb M5 = qwb.M(i13);
                nvb nvbVar4 = this.H0;
                textView3.setBackground(Y3);
                qwb.j(textView3, Y3, null, M5, nvbVar4);
                qwb.X(textView3, this.Y1 ? svb.eh : svb.n5, this.H0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
                textView3.setTypeface(ul.o());
                textView3.setGravity(17);
                if (!this.Y1 || this.f2[1] == null) {
                    textView3.setText(fg6.M0(2131751720, null).toUpperCase());
                } else {
                    textView3.setText(fg6.M0(2131742981, null).toUpperCase());
                }
                textView3.setOnClickListener(new kka(this, (byte) 6));
                frameLayout5.addView(textView3, n0f.e(-1, -1, yt7.D1));
                this.b.addView(frameLayout4, n0f.e(-1, 58, 87));
                ArrayList arrayList3 = this.E1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((k97) this.E1.get(0)).k != null && ((k97) this.E1.get(0)).k.forwards > 0) {
                    final k97 k97Var4 = (k97) this.E1.get(0);
                    if (se2.N(qh7.s1(this.a).M0(Long.valueOf(-k97.B0(k97Var4.k)))) && !k97.m3(k97Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.t1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        kg0 Y4 = svb.Y(svb.w0(this.Y1 ? svb.Tg : i13, this.H0), 20, 20);
                        mwb M6 = qwb.M(this.Y1 ? svb.Tg : i13);
                        nvb nvbVar5 = this.H0;
                        linearLayout4.setBackground(Y4);
                        qwb.j(linearLayout4, Y4, null, M6, nvbVar5);
                        frameLayout5.addView(linearLayout4, n0f.e(-2, -1, 21));
                        final byte b13 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: qka
                            public final /* synthetic */ qla b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b132 = b13;
                                k97 k97Var42 = k97Var4;
                                qla qlaVar = this.b;
                                switch (b132) {
                                    case 0:
                                        e eVar = qlaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            qlaVar.dismiss();
                                            eVar.presentFragment(new tb7(k97Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = qlaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            qlaVar.dismiss();
                                            eVar2.presentFragment(new tb7(k97Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        qwb.s(imageView2, this.Y1 ? svb.eh : svb.n5, this.H0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, n0f.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(k97Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        qwb.X(textView4, this.Y1 ? svb.eh : svb.n5, this.H0);
                        textView4.setGravity(16);
                        textView4.setTypeface(ul.o());
                        linearLayout4.addView(textView4, n0f.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.J1[1].setAlpha(0.0f);
            rkaVar = rkaVar3;
            rkaVar2 = rkaVar4;
            f = 4.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.r1 = frameLayout6;
        this.b.addView(frameLayout6, n0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.p1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.s1 = frameLayout7;
        this.b.addView(frameLayout7, n0f.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        uka ukaVar = new uka(this, context, (byte) 0);
        this.i1 = ukaVar;
        ukaVar.setWillNotDraw(false);
        ukaVar.setAlpha(0.0f);
        ukaVar.setVisibility(4);
        this.b.addView(ukaVar, n0f.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        ukaVar.setOnTouchListener(new i12((byte) 24));
        hy0 hy0Var = this.c;
        boolean z6 = ul.B(svb.w0(svb.h5, this.H0)) > 0.721f;
        this.O2 = z6;
        ul.l3(hy0Var, z6);
        vka vkaVar = new vka(this, context, claVar, this.H0);
        this.j1 = vkaVar;
        vkaVar.K = true;
        if (this.Y1) {
            fw3 editText = vkaVar.getEditText();
            int i14 = svb.ch;
            editText.setTextColor(svb.w0(i14, this.H0));
            vkaVar.getEditText().setCursorColor(svb.w0(i14, this.H0));
        }
        vkaVar.setHint(fg6.M0(2131745135, null));
        vkaVar.v();
        vkaVar.setPadding(0, 0, ul.M(84.0f), 0);
        ukaVar.addView(vkaVar, n0f.e(-1, -2, 51));
        ukaVar.setClipChildren(false);
        ukaVar.setClipToPadding(false);
        vkaVar.setClipChildren(false);
        vkaVar.getEditText().addTextChangedListener(new wka(this, (byte) 0));
        uka ukaVar2 = new uka(this, context, (byte) 1);
        this.l1 = ukaVar2;
        ukaVar2.setFocusable(true);
        ukaVar2.setFocusableInTouchMode(true);
        ukaVar2.setVisibility(4);
        ukaVar2.setScaleX(0.2f);
        ukaVar2.setScaleY(0.2f);
        ukaVar2.setAlpha(0.0f);
        this.b.addView(ukaVar2, n0f.e(yt7.u1, 50, 85));
        hk3 hk3Var = new hk3(this, context, this.H0);
        this.k1 = hk3Var;
        int M7 = ul.M(52.0f);
        int M8 = ul.M(38.0f);
        hk3Var.L = M7;
        hk3Var.M = M8;
        float M9 = ul.M(1.0f);
        float M10 = ul.M(6.0f);
        hk3Var.P = M9;
        hk3Var.Q = M10;
        hk3Var.t0 = true;
        ukaVar2.addView(hk3Var, n0f.g());
        hk3Var.setOnClickListener(new kka(this, (byte) 0));
        hk3Var.setOnLongClickListener(new rt(this, (byte) 16));
        this.a2.setTextSize(ul.M(12.0f));
        this.a2.setTypeface(ul.o());
        if (num != null) {
            this.S1 = num.intValue();
            FrameLayout frameLayout8 = new FrameLayout(context);
            this.T1 = frameLayout8;
            LinearLayout linearLayout5 = new LinearLayout(context);
            this.U1 = linearLayout5;
            linearLayout5.setPadding(ul.M(12.0f), ul.M(f), ul.M(12.0f), ul.M(f));
            linearLayout5.setClipToPadding(false);
            linearLayout5.setOrientation(0);
            int i15 = svb.i6;
            kg0 Y5 = svb.Y(svb.w0(i15, this.H0), 6, 6);
            mwb M11 = qwb.M(i15);
            nvb nvbVar6 = this.H0;
            linearLayout5.setBackground(Y5);
            qwb.j(linearLayout5, Y5, null, M11, nvbVar6);
            ii2 ii2Var = new ii2(24, this.H0, context);
            this.V1 = ii2Var;
            ii2Var.b(svb.h7, svb.j7, svb.k7);
            ii2Var.setDrawUnchecked(true);
            ii2Var.a(false, false);
            ii2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(ii2Var, n0f.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            qwb.X(textView5, i8, this.H0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(fg6.Z(2131743175, ul.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, n0f.t(-2, -2, 16, 9, 0, 0, 0));
            b7f.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new kka(this, (byte) 1));
            frameLayout8.addView(linearLayout5, n0f.e(-2, -2, 17));
            if (this.m1 == null) {
                View view2 = new View(context);
                qwb.h(svb.d7, this.H0, view2);
                frameLayout8.addView(view2, n0f.a(-1.0f, this.Y1 ? 0.66f : 1.0f / ul.p, 55));
            }
            this.b.addView(frameLayout8, n0f.e(-1, 58, 83));
            if (this.m1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        um0 um0Var = new um0(this.J2.b(ox8Var, null));
        this.M2 = um0Var;
        if (fma.f()) {
            wc6.e(262144);
        }
        um0Var.b(ul.M(72.0f), true);
        lm0 b14 = this.I2.b(this.u2, c2e.f(this.H0));
        this.L2 = b14;
        b14.V = true;
        b14.t(ul.M(29.0f), ul.M(29.0f), 0.0f, 0.0f);
        b14.v(ul.M(32.0f));
        b14.T.g = 0.4f;
        b14.o();
        lm0 b15 = this.H2.b(ukaVar, c2e.f(this.H0));
        this.N2 = b15;
        b15.s(ul.M(22.0f));
        b15.r(ul.M(9.0f));
        ukaVar.setPadding(ul.M(9.0f), ul.M(7.0f), ul.M(9.0f), ul.M(7.0f));
        FrameLayout frameLayout9 = this.p1;
        if (frameLayout9 != null) {
            lm0 b16 = this.H2.b(frameLayout9, c2e.f(this.H0));
            b16.r(ul.M(9.0f));
            b16.s(ul.M(22.0f));
            this.p1.setBackground(b16);
            this.p1.setPadding(ul.M(9.0f), ul.M(9.0f), ul.M(9.0f), ul.M(9.0f));
        }
        FrameLayout frameLayout10 = this.T1;
        if (frameLayout10 != null) {
            lm0 b17 = this.H2.b(frameLayout10, c2e.f(this.H0));
            b17.r(ul.M(9.0f));
            b17.s(ul.M(22.0f));
            this.T1.setBackground(b17);
            this.T1.setPadding(ul.M(9.0f), ul.M(9.0f), ul.M(9.0f), ul.M(9.0f));
        }
        R0(0);
        xl3.x4(k5.a(this.a));
        if (jlaVar.d.isEmpty()) {
            yt7.f(this.a).b(this, yt7.r);
        }
        int i16 = this.a;
        byte b18 = 0;
        gk7.a0(i16).a.b(new tt(i16, (int) b18, (Object) new xka(this), (byte) 6));
        yw6.d0(this.a).P0(true);
        this.V0.i(this.b);
        this.V0.a = new lka(this, b18);
        ul.S3(1.0f, rkaVar, true, false);
        ul.S3(1.0f, rkaVar2, false, false);
        hy0 hy0Var2 = this.c;
        lka lkaVar = new lka(this, (byte) 1);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(hy0Var2, lkaVar);
    }

    public static qla B0(Context context, k97 k97Var, String str, boolean z, String str2) {
        return new qla(context, k97Var != null ? xg4.t(k97Var) : null, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, nvb nvbVar) {
        int w0 = svb.w0(i, nvbVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            qwb.R(childAt, svb.Y(w0, i4, i3), null, qwb.M(i), nvbVar);
            i2++;
        }
    }

    @Override // qy0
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
            gla glaVar = this.j2;
            if ((glaVar == null || !glaVar.A()) && (this.X1 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.X1).H0(new p84((byte) 7, z));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final int C0() {
        rka rkaVar = this.w1;
        if (rkaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = rkaVar.getChildAt(0);
        md9 md9Var = (md9) rkaVar.H(childAt);
        if (md9Var == null) {
            return -1000;
        }
        int paddingTop = rkaVar.getPaddingTop();
        if (md9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String D0() {
        String str;
        String[] strArr = this.f2;
        ela elaVar = this.N1;
        if (elaVar != null) {
            str = strArr[elaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
            String str2 = tL_exportedMessageLink != null ? tL_exportedMessageLink.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        ii2 ii2Var = this.V1;
        if (ii2Var != null && ii2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", ul.o0(this.S1)).build().toString();
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    @Override // qy0
    public void E() {
        super.E();
        vka vkaVar = this.j1;
        if (vkaVar != null) {
            vkaVar.q();
        }
    }

    public final ce9 E0() {
        return (this.C2 || this.D2) ? this.x1 : this.w1;
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        ce9 ce9Var = this.v1;
        ce9Var.setPivotX(width);
        ce9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        ce9Var.setScaleX(f3);
        ce9Var.setScaleY(f3);
        ce9Var.setAlpha(f);
        ce9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        wt4 wt4Var = this.p2;
        wt4Var.setPivotX(wt4Var.getWidth() / 2.0f);
        wt4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        wt4Var.setScaleX(f6);
        wt4Var.setScaleY(f6);
        wt4Var.setAlpha(f5);
        a aVar = this.q2;
        aVar.getBackButton().setTranslationX((-ul.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(ul.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(ul.M(16.0f) * f5);
        aVar.setAlpha(f);
        ce9Var.getLocationInWindow(iArr);
        float interpolation = n63.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof tla) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < ce9Var.getChildCount(); i2++) {
            View childAt2 = ce9Var.getChildAt(i2);
            if (childAt2 instanceof ama) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((ce9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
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
        animatorSetArr[0].addListener(new ala(this, z, b));
        animatorSetArr[0].start();
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        mla mlaVar;
        if (dialog instanceof ila) {
            H0(view);
            return;
        }
        if (((view instanceof tla) && ((tla) view).G) || ((view instanceof c29) && ((c29) view).o0)) {
            N0(dialog.id, view);
            return;
        }
        ce9 ce9Var = this.v1;
        if (ce9Var.getVisibility() != 8 || (activity = this.X1) == null) {
            return;
        }
        boolean y = ai3.y(dialog.id);
        byte b = this.G1;
        if (y) {
            TLRPC.Chat M0 = qh7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if (se2.T(M0) && !M0.megagroup) {
                TLRPC.Chat M02 = qh7.s1(this.a).M0(Long.valueOf(-dialog.id));
                if ((!se2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M03 = fg6.M0(2131745269, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M03;
                    if (b == 3) {
                        if (se2.P(10, M0)) {
                            wdVar.U = fg6.M0(2131751042, null);
                        } else {
                            wdVar.U = fg6.M0(2131751043, null);
                        }
                    } else if (b != 2) {
                        wdVar.U = fg6.M0(2131752407, null);
                    } else if (this.e2) {
                        wdVar.U = fg6.M0(2131746262, null);
                    } else if (se2.P(10, M0)) {
                        wdVar.U = fg6.M0(2131751050, null);
                    } else {
                        wdVar.U = fg6.M0(2131751051, null);
                    }
                    er8.y(null, 2131747506, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (ai3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M04 = fg6.M0(2131745269, null);
            wd wdVar2 = alertDialog$Builder2.a;
            wdVar2.S = M04;
            if (b == 3) {
                wdVar2.U = fg6.M0(2131743685, null);
            } else if (b != 0) {
                wdVar2.U = fg6.M0(2131746851, null);
            } else {
                wdVar2.U = fg6.M0(2131748851, null);
            }
            er8.y(null, 2131747506, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        qm6 qm6Var = this.L1;
        if (qm6Var.h(j) >= 0) {
            qm6Var.l(dialog.id);
            this.M1.remove(dialog);
            if (view instanceof c29) {
                ((c29) view).x(false, true);
            } else if (view instanceof tla) {
                ((tla) view).b(false, true);
            }
            R0(1);
        } else {
            TLRPC.User X1 = qh7.s1(this.a).X1(Long.valueOf(dialog.id));
            TLRPC.Chat M05 = qh7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if ((ijc.w(X1) && (((l = qh7.s1(this.a).j4.l(-X1.id)) != null && !l.isEmpty()) || !qh7.s1(this.a).j4.e(-X1.id))) || (ai3.y(dialog.id) && (se2.c0(M05) || (se2.p0(M05) && se2.A(this.a, M05, 24))))) {
                this.t2 = dialog;
                this.z1.g1(0, this.g2 - ce9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                yka ykaVar = new yka(this, dialog, atomicReference, view);
                atomicReference.set(new iw8((Object) this, (Object) atomicReference, (Object) ykaVar, (Object) dialog, (byte) 25));
                yt7 f = yt7.f(this.a);
                int i = yt7.v5;
                f.a(ykaVar, i);
                ArrayList l2 = qh7.s1(this.a).j4.l(-dialog.id);
                int i2 = this.a;
                if (l2 != null) {
                    ykaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    qh7.s1(i2).j4.o(-dialog.id);
                    ul.f3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            qm6Var.k(dialog.id, dialog);
            if (view instanceof c29) {
                ((c29) view).x(true, true);
            } else if (view instanceof tla) {
                ((tla) view).b(true, true);
            }
            R0(2);
            long j2 = uic.h(this.a).n;
            if (this.C2) {
                jla jlaVar = this.B1;
                qm6 qm6Var2 = jlaVar.e;
                ArrayList arrayList = jlaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) qm6Var2.f(dialog.id);
                if (dialog2 == null) {
                    jlaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                jlaVar.f();
                this.r2 = false;
                wt4 wt4Var = this.p2;
                wt4Var.r.setText("");
                y0(false);
                ul.v1(wt4Var.r);
            }
        }
        nla nlaVar = this.D1;
        if (nlaVar == null || (mlaVar = nlaVar.I) == null) {
            return;
        }
        mlaVar.m(0, mlaVar.b());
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
            qm6 qm6Var = this.L1;
            int m = qm6Var.m();
            uka ukaVar = this.i1;
            vka vkaVar = this.j1;
            if (i3 >= m) {
                Editable text = vkaVar.getText();
                mw3 mw3Var = vkaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = yw6.d0(this.a).Y(charSequenceArr, true, true);
                ii2 ii2Var = this.V1;
                int i4 = (ii2Var == null || !ii2Var.a.q) ? -1 : this.S1;
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i = 0;
                    while (i2 < qm6Var.m()) {
                        long j = qm6Var.j(i2);
                        long M1 = qh7.s1(this.a).M1(j);
                        if (M1 <= 0) {
                            M1 = ai3.j(qh7.s1(this.a).P2(j));
                        }
                        if (ukaVar.getTag() != null && mw3Var.length() > 0 && M1 > 0) {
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
                    ela elaVar = this.N1;
                    ?? r9 = elaVar != null ? elaVar.e : 0;
                    if (this.w2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < qm6Var.m()) {
                            long j2 = qm6Var.j(i5);
                            long M12 = qh7.s1(this.a).M1(j2);
                            if (M12 <= 0) {
                                M12 = ai3.j(qh7.s1(this.a).P2(j2));
                            }
                            int i7 = i2;
                            if (this.w2 != null && ukaVar.getTag() != null && mw3Var.length() > 0 && charSequenceArr[i7] != null && M12 > 0) {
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
                            for (int i9 = 0; i9 < qm6Var.m(); i9++) {
                                long j3 = qm6Var.j(i9);
                                long M13 = qh7.s1(this.a).M1(j3);
                                if (M13 <= 0) {
                                    M13 = ai3.j(qh7.s1(this.a).P2(j3));
                                }
                                if (ukaVar.getTag() != null && mw3Var.length() > 0 && M13 > 0) {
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
                xj.Z(this.a, arrayList, i, new mkc() { // from class: pka
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [nvb] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // mkc
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        k97 k97Var;
                        vka vkaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        k97 k97Var2;
                        tea b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        k97 k97Var3;
                        k97 k97Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        qla qlaVar = qla.this;
                        String[] strArr2 = qlaVar.F1;
                        uka ukaVar2 = qlaVar.i1;
                        vka vkaVar3 = qlaVar.j1;
                        HashMap hashMap3 = qlaVar.M1;
                        Long l3 = 0L;
                        qm6 qm6Var2 = qlaVar.L1;
                        ArrayList arrayList4 = qlaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= qm6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = qm6Var2.j(i15);
                                boolean B2 = qh7.s1(qlaVar.a).B2(j7);
                                uka ukaVar3 = ukaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(qm6Var2.f(j7));
                                if (tL_forumTopic2 == null || !B2) {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = ai3.n(tL_forumTopic2.from_id);
                                }
                                if (tL_forumTopic2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    k97Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    k97Var3 = new k97(qlaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (k97Var3 != null) {
                                    k97Var3.p = true;
                                }
                                if (ukaVar3.getTag() == null || vkaVar3.a.length() <= 0) {
                                    k97Var4 = k97Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    k97Var4 = k97Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    tea b2 = tea.b(charSequence == null ? null : charSequence.toString(), j7, k97Var4, k97Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.Q = l5 == null ? 0L : l5.longValue();
                                    b2.R = j6;
                                    vea.B(qlaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = vea.B(qlaVar.a).p0(qlaVar.E1, j7, !qlaVar.z2, false, z10, 0, 0, k97Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (qm6Var2.m() == 1) {
                                    xj.q0(p0, r11, qlaVar.W1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                ukaVar2 = ukaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) qm6Var2.f(longValue2);
                                qm6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!qm6Var2.i()) {
                                qlaVar.G0(qm6Var2, arrayList2.size(), qm6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(qm6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            ela elaVar2 = qlaVar.N1;
                            ?? r12 = elaVar2 != null ? elaVar2.e : 0;
                            if (qlaVar.w2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < qm6Var2.m()) {
                                    long j8 = qm6Var2.j(i17);
                                    boolean B22 = qh7.s1(qlaVar.a).B2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(qm6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !B22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = ai3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || B22) {
                                        i13 = i17;
                                        l = l6;
                                        k97Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        k97Var2 = new k97(qlaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (qlaVar.w2 != null) {
                                        if (ukaVar2.getTag() != null && vkaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            k97 k97Var5 = k97Var2;
                                            k97Var2 = k97Var5;
                                            vea.B(qlaVar.a).q0(tea.b(charSequenceArr3[0].toString(), j8, null, k97Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = tea.b(null, j8, k97Var2, k97Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = qlaVar.w2;
                                    } else if (ukaVar2.getTag() == null || vkaVar3.a.length() <= 0) {
                                        b = tea.b(strArr[r12], j8, k97Var2, k97Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = tea.b(charSequence2 == null ? null : charSequence2.toString(), j8, k97Var2, k97Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.Q = l == null ? 0L : l.longValue();
                                    b.R = j5;
                                    vea.B(qlaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < qm6Var2.m()) {
                                    long j9 = qm6Var2.j(i18);
                                    boolean B23 = qh7.s1(qlaVar.a).B2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(qm6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !B23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = ai3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || B23) {
                                        z3 = z14;
                                        c = 0;
                                        k97Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        k97Var = new k97(qlaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (ukaVar2.getTag() == null || vkaVar3.a.length() <= 0) {
                                        vkaVar2 = vkaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        tea b3 = tea.b(charSequence3 == null ? null : charSequence3.toString(), j9, k97Var, k97Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            vkaVar2 = vkaVar3;
                                            longValue = 0;
                                        } else {
                                            vkaVar2 = vkaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.Q = longValue;
                                        b3.R = j4;
                                        vea.B(qlaVar.a).q0(b3);
                                    }
                                    k97 k97Var6 = k97Var;
                                    tea b4 = tea.b(strArr2[r12], j9, k97Var6, k97Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.Q = l7 == null ? 0L : l7.longValue();
                                    b4.R = j4;
                                    vea.B(qlaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    vkaVar3 = vkaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                qlaVar.G0(qm6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(qm6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            qlaVar.G0(qm6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(qm6Var2.n(i11)), !z2);
                        }
                        gla glaVar = qlaVar.j2;
                        if (glaVar != null) {
                            glaVar.s();
                        }
                        qlaVar.dismiss();
                    }
                });
                return;
            }
            if (xj.h(getContext(), this.a, qm6Var.j(i3), ukaVar.getTag() != null && vkaVar.a.length() > 0)) {
                return;
            } else {
                i3++;
            }
        }
    }

    @Override // qy0
    public final int L() {
        return this.b.getMeasuredHeight() - this.O1;
    }

    public final void M0(boolean z) {
        uka ukaVar = this.i1;
        byte b = 1;
        if (z == (ukaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.u1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ukaVar.setTag(z ? 1 : null);
        vka vkaVar = this.j1;
        if (vkaVar.getEditText().isFocused()) {
            ul.v1(vkaVar.getEditText());
        }
        vkaVar.m(true);
        FrameLayout frameLayout = this.T1;
        uka ukaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            ukaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            ukaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = gpc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = gpc.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.u1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(ukaVar, (Property<uka, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(ukaVar2, (Property<uka, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(ukaVar2, (Property<uka, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(ukaVar2, (Property<uka, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            arrayList.add(ObjectAnimator.ofFloat(this.J1[1], (Property<View, Float>) property, z ? 1.0f : 0.0f));
        }
        FrameLayout frameLayout3 = this.p1;
        if (frameLayout3 != null) {
            Property property2 = View.TRANSLATION_Y;
            if (this.Y1 && z) {
                f = ul.M(this.U1 != null ? 5.0f : 16.0f);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property2, f));
        }
        this.u1.playTogether(arrayList);
        this.u1.setInterpolator(new DecelerateInterpolator());
        this.u1.setDuration(180L);
        this.u1.addListener(new ala(this, z, b));
        this.u1.start();
    }

    public final void N0(long j, View view) {
        int i = -this.y2;
        this.y2 = i;
        ul.C3(i, view, null);
        by0.E.a();
        String r = j >= 0 ? ijc.r(qh7.s1(this.a).X1(Long.valueOf(j))) : "";
        boolean N3 = qh7.s1(this.a).N3();
        nvb nvbVar = this.H0;
        byte b = 1;
        FrameLayout frameLayout = this.r1;
        (N3 ? new h41(frameLayout, nvbVar).Q(R.raw.star_premium_2, 36, ul.U2(fg6.a0(null, null, 2131743357, r))) : new h41(frameLayout, nvbVar).K(R.raw.star_premium_2, ul.U2(fg6.a0(null, null, 2131743357, r)), fg6.M0(2131743356, null), new mka(this, b))).j();
    }

    public final void O0() {
        jb jbVar;
        uka ukaVar = this.i1;
        if (ukaVar == null) {
            return;
        }
        vka vkaVar = this.j1;
        if (vkaVar == null || !vkaVar.o()) {
            cla claVar = this.u2;
            if (claVar != null && (jbVar = claVar.I) != null && !jbVar.f) {
                Typeface typeface = ul.a;
            }
        } else {
            vkaVar.getEmojiPaddingShown();
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.T1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + ul.M(48.0f);
        }
        FrameLayout frameLayout2 = this.m1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        ukaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void P0() {
        if (this.i2) {
            return;
        }
        boolean z = this.C2;
        rka rkaVar = this.w1;
        rka rkaVar2 = this.x1;
        rka rkaVar3 = z ? rkaVar2 : rkaVar;
        if (rkaVar3.getChildCount() > 0) {
            View childAt = rkaVar3.getChildAt(0);
            for (int i = 0; i < rkaVar3.getChildCount(); i++) {
                if (rkaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = rkaVar3.getChildAt(i);
                }
            }
            md9 md9Var = (md9) rkaVar3.H(childAt);
            int top = childAt.getTop() - ul.M(8.0f);
            int i2 = (top <= 0 || md9Var == null || md9Var.b() != 0) ? 0 : top;
            if (top < 0 || md9Var == null || md9Var.b() != 0) {
                this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                I0(true);
                top = i2;
            } else {
                this.B2 = childAt.getTop();
                I0(false);
            }
            ce9 ce9Var = this.v1;
            if (ce9Var.getVisibility() == 0) {
                if (ce9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = ce9Var.getChildAt(0);
                for (int i3 = 0; i3 < ce9Var.getChildCount(); i3++) {
                    if (ce9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = ce9Var.getChildAt(i3);
                    }
                }
                md9 md9Var2 = (md9) ce9Var.H(childAt2);
                int top2 = childAt2.getTop() - ul.M(8.0f);
                int i4 = (top2 <= 0 || md9Var2 == null || md9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || md9Var2 == null || md9Var2.b() != 0) {
                    this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    I0(true);
                    top2 = i4;
                } else {
                    this.B2 = childAt2.getTop();
                    I0(false);
                }
                top = ul.W1(ce9Var.getAlpha(), top, top2);
            }
            int i5 = this.g2;
            if (i5 != top) {
                this.h2 = i5;
                float f = top;
                int i6 = (int) (this.k2 + f);
                this.g2 = i6;
                rkaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.k2 + f);
                this.g2 = i7;
                rkaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.k2);
                this.g2 = i8;
                ce9Var.setTopGlowOffset(i8);
                this.h1.setTranslationY(this.g2 + this.k2);
                this.H1.setTranslationY(this.g2 + this.k2);
                this.b.invalidate();
            }
        }
    }

    public final void Q0() {
        tta ttaVar = this.q1;
        if (ttaVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            ttaVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        qm6 qm6Var = this.L1;
        if (qm6Var.m() == 0) {
            M0(false);
            return;
        }
        ArrayList arrayList = this.E1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.i1.getTag();
        vka vkaVar = this.j1;
        if (tag != null && vkaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < qm6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) qm6Var.n(i2)).id;
            long M1 = qh7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = ai3.j(qh7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, qm6Var.m());
        boolean z = i != 0;
        hk3 hk3Var = this.k1;
        hk3Var.g(max, z);
        hk3Var.i(size, j, i != 0);
        M0(true);
        vkaVar.setPadding(0, 0, Math.max(ul.M(84.0f), hk3Var.l()), 0);
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.r;
        if (i == i3) {
            jla jlaVar = this.B1;
            if (jlaVar != null) {
                jlaVar.E();
            }
            yt7.f(this.a).n(this, i3);
        }
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        vka vkaVar = this.j1;
        if (vkaVar != null) {
            ul.v1(vkaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        yt7.f(this.a).n(this, yt7.r);
    }

    @Override // qy0
    public final void l0() {
        try {
            super.l0();
            n35 n35Var = this.G2;
            if (n35Var != null) {
                n35Var.a(svb.w0(svb.d6, this.H0));
            }
            hy0 hy0Var = this.c;
            if (hy0Var != null) {
                boolean z = ul.B(svb.w0(svb.h5, this.H0)) > 0.721f;
                if (z != this.O2) {
                    this.O2 = z;
                    ul.l3(hy0Var, z);
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // qy0, android.app.Dialog
    public final void onBackPressed() {
        if (this.t2 != null) {
            z0();
            return;
        }
        vka vkaVar = this.j1;
        if (vkaVar == null || !vkaVar.e) {
            super.onBackPressed();
        } else {
            vkaVar.m(true);
        }
    }

    public final void y0(boolean z) {
        wt4 wt4Var = this.p2;
        n7 n7Var = wt4Var.r;
        n7 n7Var2 = wt4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        rka rkaVar = this.w1;
        rka rkaVar2 = this.x1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && n7Var2.hasFocus()) || this.D2)) {
            this.r2 = true;
            if (this.t2 == null) {
                ul.V3(rkaVar, false, 0.98f, true, true);
                ul.T3(rkaVar2, true);
            }
        } else {
            if (this.t2 == null) {
                ul.V3(rkaVar, true, 0.98f, true, true);
                ul.T3(rkaVar2, false);
            }
            z2 = false;
        }
        if (this.C2 != z2 || z) {
            this.C2 = z2;
            nla nlaVar = this.D1;
            nlaVar.f();
            this.B1.f();
            boolean z3 = this.C2;
            int i = this.B2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((l96) rkaVar2.getLayoutManager()).g1(0, -rkaVar2.getPaddingTop());
                } else {
                    ((l96) rkaVar2.getLayoutManager()).g1(0, this.B2 - rkaVar2.getPaddingTop());
                }
                nlaVar.E(n7Var2.getText().toString());
                return;
            }
            ba5 ba5Var = this.y1;
            if (i == Integer.MAX_VALUE) {
                ba5Var.g1(0, 0);
            } else {
                ba5Var.g1(0, 0);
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
                if ((childAt instanceof tla) && ((tla) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            jxa jxaVar = this.s2;
            if (jxaVar != null) {
                jxaVar.d();
            }
            E0().setVisibility(0);
            wt4 wt4Var = this.p2;
            wt4Var.setVisibility(0);
            n7 n7Var = wt4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                n7Var.requestFocus();
                ul.G3(n7Var);
            }
            int[] iArr = new int[2];
            jxa jxaVar2 = new jxa(new ao4(1000.0f));
            kxa kxaVar = new kxa(0.0f);
            gw1 gw1Var = this.W1;
            kxaVar.b((gw1Var == null || !gw1Var.b) ? 800.0f : 10.0f);
            kxaVar.a(1.0f);
            jxaVar2.m = kxaVar;
            this.s2 = jxaVar2;
            jxaVar2.b(new jka(this, (tla) view, iArr, b));
            this.s2.a(new lx0(this, (byte) 11));
            this.s2.h();
        }
    }

    public void H0(View view) {
    }

    public void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public qla(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public qla(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, nvb nvbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, nvbVar);
    }
}
