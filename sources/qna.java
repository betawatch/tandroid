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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class qna extends vy0 implements kv7 {
    public static final /* synthetic */ int P2 = 0;
    public final ph4 A1;
    public o8 A2;
    public final ina B1;
    public int B2;
    public final ona C1;
    public boolean C2;
    public final nna D1;
    public boolean D2;
    public final ArrayList E1;
    public int E2;
    public final String[] F1;
    public final qt3 F2;
    public final byte G1;
    public final g55 G2;
    public final tcb H1;
    public final tm0 H2;
    public final Drawable I1;
    public final tm0 I2;
    public final View[] J1;
    public final tm0 J2;
    public final AnimatorSet[] K1;
    public final jc0 K2;
    public final ro6 L1;
    public final rm0 L2;
    public final HashMap M1;
    public final an0 M2;
    public final dna N1;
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
    public final tma i1;
    public boolean i2;
    public final uma j1;
    public fna j2;
    public final xk3 k1;
    public float k2;
    public final tma l1;
    public float l2;
    public final FrameLayout m1;
    public float m2;
    public float n1;
    public ValueAnimator n2;
    public final lz8 o1;
    public final ef9 o2;
    public final FrameLayout p1;
    public final mu4 p2;
    public final sva q1;
    public final a q2;
    public final FrameLayout r1;
    public boolean r2;
    public final FrameLayout s1;
    public jza s2;
    public final LinearLayout t1;
    public TLRPC.Dialog t2;
    public AnimatorSet u1;
    public final bna u2;
    public final ag9 v1;
    public ArrayList v2;
    public final qma w1;
    public TL_stories.StoryItem w2;
    public final qma x1;
    public sw5 x2;
    public final yb5 y1;
    public int y2;
    public final yb5 z1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qna(Context context, gw1 gw1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, rxb rxbVar) {
        super(1, rxbVar, context, true);
        byte b;
        int i;
        float f;
        qma qmaVar;
        qma qmaVar2;
        int i2;
        LinearLayout linearLayout;
        final byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.F1 = strArr;
        this.J1 = new View[2];
        this.K1 = new AnimatorSet[2];
        this.L1 = new ro6();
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
        this.x2 = sw5.e;
        this.y2 = 4;
        this.z2 = true;
        this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        bm.T(getWindow());
        g55 d = this.V0.d(new kma(this, b5));
        this.G2 = d;
        if (Build.VERSION.SDK_INT < 31 || !doa.f()) {
            this.F2 = null;
            tm0 tm0Var = new tm0(d, d, d);
            tm0Var.j = this.V0;
            this.I2 = tm0Var;
            this.H2 = tm0Var;
            this.J2 = tm0Var;
        } else {
            qt3 qt3Var = new qt3(false);
            this.F2 = qt3Var;
            this.V0.a(qt3Var);
            k55 k55Var = new k55(d);
            k55Var.f = d;
            k55Var.d = qt3Var;
            k55Var.e = -2;
            k55 k55Var2 = new k55(d);
            k55Var2.f = d;
            k55Var2.d = qt3Var;
            k55Var2.e = -3;
            tm0 tm0Var2 = new tm0(k55Var, k55Var, k55Var);
            this.H2 = tm0Var2;
            tm0Var2.k = true;
            int M = we6.e(262144) ? bm.M(8.0f) : bm.M(48.0f);
            tm0Var2.d = M;
            tm0Var2.e = M;
            tm0Var2.j = this.V0;
            tm0 tm0Var3 = new tm0(k55Var2, k55Var2, k55Var2);
            this.I2 = tm0Var3;
            tm0Var3.k = true;
            int M2 = bm.M(48.0f);
            tm0Var3.d = M2;
            tm0Var3.e = M2;
            j45 j45Var = this.V0;
            tm0Var3.j = j45Var;
            tm0 tm0Var4 = new tm0(d, d, d);
            this.J2 = tm0Var4;
            tm0Var4.j = j45Var;
        }
        this.H0 = rxbVar;
        this.Q1 = z4;
        this.X1 = bm.X(context);
        this.Y1 = z3;
        byte b6 = 3;
        if (z3) {
            this.H0 = new r83(b6);
        }
        d.a(vxb.u0(vxb.X5, this.H0));
        this.W1 = gw1Var;
        Drawable e = o40.e(context, R.drawable.sheet_shadow_round);
        this.I1 = e;
        int i5 = vxb.b5;
        this.a0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(vxb.u0(i5, this.H0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.V = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            xa7 xa7Var = (xa7) arrayList.get(0);
            String q = ri3.q(ij7.s1(this.a).b2(xa7.B0(xa7Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                a37.u(sb, ij7.s1(this.a).P2, "/", q, "/");
                sb.append(xa7Var.f1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && xa7Var.B2()) {
                    strArr2[0] = o40.l(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.E1 = arrayList;
        this.D1 = new nna(this, context);
        this.e2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.F = true;
        this.x0 = new qu(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                xa7 xa7Var2 = (xa7) this.E1.get(i6);
                if (xa7Var2.E4()) {
                    this.G1 = (byte) 3;
                } else if (xa7Var2.U3()) {
                    byte b7 = xa7Var2.a4() ? (byte) 2 : (byte) 1;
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
            tL_channels_exportMessageLink.id = ((xa7) arrayList.get(0)).f1();
            tL_channels_exportMessageLink.channel = ij7.s1(this.a).h1(((xa7) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_exportMessageLink, new zr7(this, context, (byte) 26));
        }
        bna bnaVar = new bna(this, context);
        this.u2 = bnaVar;
        this.b = bnaVar;
        bnaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.s0;
        viewGroup.setPadding(i7, 0, i7, this.x2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.h1 = frameLayout;
        frameLayout.setBackground(new cna(this));
        if (this.Y1 && this.f2[1] != null) {
            dna dnaVar = new dna(this, context);
            this.N1 = dnaVar;
            frameLayout.addView(dnaVar, x2f.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        mu4 mu4Var = new mu4(context, this.H0);
        this.p2 = mu4Var;
        vma vmaVar = new vma(this, b2);
        n7 n7Var = mu4Var.r;
        n7Var.addTextChangedListener(vmaVar);
        n7Var.setHint(fi6.M0(2131745074, null));
        n7Var.setOnEditorActionListener(new t6(this, (byte) 25));
        mu4Var.setCloseButtonOnClickListener(new lma(this, b4));
        frameLayout.addView(mu4Var, x2f.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.q2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = vxb.d5;
        xyb.l(aVar, 5, i8, this.H0);
        xyb.l(aVar, 6, vxb.k5, this.H0);
        xyb.l(aVar, 1, vxb.t6, null);
        xyb.l(aVar, 3, vxb.o8, null);
        aVar.setActionBarMenuOnItemClick(new lw8(this, (byte) 15));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, x2f.e(-1, 58, 83));
        ag9 ag9Var = new ag9(context, this.H0);
        this.v1 = ag9Var;
        yb5 yb5Var = new yb5(4);
        this.z1 = yb5Var;
        ag9Var.setLayoutManager(yb5Var);
        yb5Var.O = new rma(this, b3);
        ag9Var.setOnScrollListener(new sma(this, b3));
        ona onaVar = new ona(this, context);
        this.C1 = onaVar;
        ag9Var.setAdapter(onaVar);
        int i9 = vxb.u5;
        xyb.l(ag9Var, 21, i9, this.H0);
        ag9Var.setVerticalScrollBarEnabled(false);
        ag9Var.setHorizontalScrollBarEnabled(false);
        ag9Var.setOverScrollMode(2);
        ag9Var.setSelectorDrawableColor(0);
        ag9Var.setItemSelectorColorProvider(new gja(b2));
        ag9Var.setPadding(0, 0, 0, bm.M(48.0f));
        ag9Var.setClipToPadding(false);
        ag9Var.i(new js1(b));
        ag9Var.setOnItemClickListener(new of9(this) { // from class: mma
            public final /* synthetic */ qna b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // of9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b8 = b4;
                TLRPC.Dialog dialog2 = null;
                qna qnaVar = this.b;
                switch (b8) {
                    case 0:
                        mu4 mu4Var2 = qnaVar.p2;
                        HashMap hashMap = qnaVar.M1;
                        ro6 ro6Var = qnaVar.L1;
                        ina inaVar = qnaVar.B1;
                        ona onaVar2 = qnaVar.C1;
                        if (onaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = qnaVar.t2;
                            if (dialog3 != null) {
                                ro6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                qnaVar.R0(2);
                                if (qnaVar.C2 || qnaVar.D2) {
                                    if (((TLRPC.Dialog) inaVar.e.f(dialog3.id)) == null) {
                                        inaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = inaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    inaVar.f();
                                    qnaVar.r2 = false;
                                    mu4Var2.r.setText("");
                                    qnaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < qnaVar.E0().getChildCount(); i11++) {
                                    View childAt = qnaVar.E0().getChildAt(i11);
                                    if (childAt instanceof tna) {
                                        tna tnaVar = (tna) childAt;
                                        if (tnaVar.getCurrentDialog() == qnaVar.t2.id) {
                                            tnaVar.d(null, false, true);
                                            tnaVar.b(true, true);
                                        }
                                    }
                                }
                                qnaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = onaVar2.E(i10);
                            if (E != null && (dialog = qnaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = ij7.s1(qnaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = qnaVar.t2;
                                ro6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                qnaVar.R0(2);
                                if (qnaVar.C2 || qnaVar.D2) {
                                    if (((TLRPC.Dialog) inaVar.e.f(dialog4.id)) == null) {
                                        inaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = inaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    inaVar.f();
                                    qnaVar.r2 = false;
                                    mu4Var2.r.setText("");
                                    qnaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < qnaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = qnaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof tna) {
                                        tna tnaVar2 = (tna) childAt2;
                                        if (tnaVar2.getCurrentDialog() == qnaVar.t2.id) {
                                            tnaVar2.d(E, B2, true);
                                            tnaVar2.b(true, true);
                                        }
                                    }
                                }
                                qnaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = qnaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                qnaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            nna nnaVar = qnaVar.D1;
                            qna qnaVar2 = nnaVar.L;
                            int i14 = nnaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = nnaVar.d.size();
                                    ArrayList arrayList5 = nnaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((ena) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = nnaVar.e.d;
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
                                    qnaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < qnaVar2.v2.size()) {
                                    TLObject tLObject2 = ((ko3) qnaVar2.v2.get(i16)).a;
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
        ag9Var.setVisibility(8);
        this.b.addView(ag9Var, x2f.e(-1, -1, 51));
        qma qmaVar3 = new qma(this, context, this.H0, b4);
        this.w1 = qmaVar3;
        qmaVar3.setSelectorDrawableColor(0);
        qmaVar3.setItemSelectorColorProvider(new gja(b2));
        qmaVar3.setPadding(0, 0, 0, bm.M(48.0f));
        qmaVar3.setClipToPadding(false);
        getContext();
        yb5 yb5Var2 = new yb5(4);
        this.y1 = yb5Var2;
        qmaVar3.setLayoutManager(yb5Var2);
        this.K2 = new jc0(this, (byte) 12);
        yb5Var2.O = new rma(this, b4);
        qmaVar3.setHorizontalScrollBarEnabled(false);
        qmaVar3.setVerticalScrollBarEnabled(false);
        qmaVar3.setOverScrollMode(2);
        qmaVar3.i(new js1((byte) 13));
        this.b.addView(qmaVar3, x2f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        ina inaVar = new ina(this, context);
        this.B1 = inaVar;
        qmaVar3.setAdapter(inaVar);
        xyb.l(qmaVar3, 21, i9, this.H0);
        qmaVar3.setOnItemClickListener(new of9(this) { // from class: mma
            public final /* synthetic */ qna b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // of9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b8 = b2;
                TLRPC.Dialog dialog2 = null;
                qna qnaVar = this.b;
                switch (b8) {
                    case 0:
                        mu4 mu4Var2 = qnaVar.p2;
                        HashMap hashMap = qnaVar.M1;
                        ro6 ro6Var = qnaVar.L1;
                        ina inaVar2 = qnaVar.B1;
                        ona onaVar2 = qnaVar.C1;
                        if (onaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = qnaVar.t2;
                            if (dialog3 != null) {
                                ro6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                qnaVar.R0(2);
                                if (qnaVar.C2 || qnaVar.D2) {
                                    if (((TLRPC.Dialog) inaVar2.e.f(dialog3.id)) == null) {
                                        inaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = inaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    inaVar2.f();
                                    qnaVar.r2 = false;
                                    mu4Var2.r.setText("");
                                    qnaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < qnaVar.E0().getChildCount(); i11++) {
                                    View childAt = qnaVar.E0().getChildAt(i11);
                                    if (childAt instanceof tna) {
                                        tna tnaVar = (tna) childAt;
                                        if (tnaVar.getCurrentDialog() == qnaVar.t2.id) {
                                            tnaVar.d(null, false, true);
                                            tnaVar.b(true, true);
                                        }
                                    }
                                }
                                qnaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = onaVar2.E(i10);
                            if (E != null && (dialog = qnaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = ij7.s1(qnaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = qnaVar.t2;
                                ro6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                qnaVar.R0(2);
                                if (qnaVar.C2 || qnaVar.D2) {
                                    if (((TLRPC.Dialog) inaVar2.e.f(dialog4.id)) == null) {
                                        inaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = inaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    inaVar2.f();
                                    qnaVar.r2 = false;
                                    mu4Var2.r.setText("");
                                    qnaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < qnaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = qnaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof tna) {
                                        tna tnaVar2 = (tna) childAt2;
                                        if (tnaVar2.getCurrentDialog() == qnaVar.t2.id) {
                                            tnaVar2.d(E, B2, true);
                                            tnaVar2.b(true, true);
                                        }
                                    }
                                }
                                qnaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = qnaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                qnaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            nna nnaVar = qnaVar.D1;
                            qna qnaVar2 = nnaVar.L;
                            int i14 = nnaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = nnaVar.d.size();
                                    ArrayList arrayList5 = nnaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((ena) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = nnaVar.e.d;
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
                                    qnaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < qnaVar2.v2.size()) {
                                    TLObject tLObject2 = ((ko3) qnaVar2.v2.get(i16)).a;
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
        qmaVar3.setOnScrollListener(new sma(this, b4));
        this.V0.b(qmaVar3);
        qma qmaVar4 = new qma(this, context, this.H0, b2);
        this.x1 = qmaVar4;
        qmaVar4.setItemSelectorColorProvider(new gja(b2));
        qmaVar4.setSelectorDrawableColor(0);
        qmaVar4.setPadding(0, 0, 0, bm.M(48.0f));
        qmaVar4.setClipToPadding(false);
        getContext();
        ph4 ph4Var = new ph4(4, 0, qmaVar4);
        this.A1 = ph4Var;
        qmaVar4.setLayoutManager(ph4Var);
        ph4Var.O = new rma(this, b2);
        qmaVar4.setOnItemClickListener(new of9(this) { // from class: mma
            public final /* synthetic */ qna b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // of9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void c(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b8 = b3;
                TLRPC.Dialog dialog2 = null;
                qna qnaVar = this.b;
                switch (b8) {
                    case 0:
                        mu4 mu4Var2 = qnaVar.p2;
                        HashMap hashMap = qnaVar.M1;
                        ro6 ro6Var = qnaVar.L1;
                        ina inaVar2 = qnaVar.B1;
                        ona onaVar2 = qnaVar.C1;
                        if (onaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = qnaVar.t2;
                            if (dialog3 != null) {
                                ro6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                qnaVar.R0(2);
                                if (qnaVar.C2 || qnaVar.D2) {
                                    if (((TLRPC.Dialog) inaVar2.e.f(dialog3.id)) == null) {
                                        inaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = inaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    inaVar2.f();
                                    qnaVar.r2 = false;
                                    mu4Var2.r.setText("");
                                    qnaVar.y0(false);
                                }
                                for (int i11 = 0; i11 < qnaVar.E0().getChildCount(); i11++) {
                                    View childAt = qnaVar.E0().getChildAt(i11);
                                    if (childAt instanceof tna) {
                                        tna tnaVar = (tna) childAt;
                                        if (tnaVar.getCurrentDialog() == qnaVar.t2.id) {
                                            tnaVar.d(null, false, true);
                                            tnaVar.b(true, true);
                                        }
                                    }
                                }
                                qnaVar.z0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = onaVar2.E(i10);
                            if (E != null && (dialog = qnaVar.t2) != null) {
                                long j = dialog.id;
                                boolean B2 = ij7.s1(qnaVar.a).B2(j);
                                TLRPC.Dialog dialog4 = qnaVar.t2;
                                ro6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                qnaVar.R0(2);
                                if (qnaVar.C2 || qnaVar.D2) {
                                    if (((TLRPC.Dialog) inaVar2.e.f(dialog4.id)) == null) {
                                        inaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = inaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    inaVar2.f();
                                    qnaVar.r2 = false;
                                    mu4Var2.r.setText("");
                                    qnaVar.y0(false);
                                }
                                for (int i12 = 0; i12 < qnaVar.E0().getChildCount(); i12++) {
                                    View childAt2 = qnaVar.E0().getChildAt(i12);
                                    if (childAt2 instanceof tna) {
                                        tna tnaVar2 = (tna) childAt2;
                                        if (tnaVar2.getCurrentDialog() == qnaVar.t2.id) {
                                            tnaVar2.d(E, B2, true);
                                            tnaVar2.b(true, true);
                                        }
                                    }
                                }
                                qnaVar.z0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = qnaVar.B1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                qnaVar.J0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            nna nnaVar = qnaVar.D1;
                            qna qnaVar2 = nnaVar.L;
                            int i14 = nnaVar.F;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = nnaVar.d.size();
                                    ArrayList arrayList5 = nnaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((ena) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = nnaVar.e.d;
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
                                    qnaVar.J0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < qnaVar2.v2.size()) {
                                    TLObject tLObject2 = ((ko3) qnaVar2.v2.get(i16)).a;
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
        qmaVar4.setHasFixedSize(true);
        qmaVar4.setItemAnimator(null);
        qmaVar4.setHorizontalScrollBarEnabled(false);
        qmaVar4.setVerticalScrollBarEnabled(false);
        qmaVar4.setOnScrollListener(new sma(this, b2));
        qmaVar4.i(new js1((byte) 14));
        qmaVar4.setAdapter(this.D1);
        xyb.l(qmaVar4, 21, i9, this.H0);
        this.o2 = new ef9(qmaVar4, true);
        oo4 oo4Var = new oo4(context, this.H0);
        oo4Var.setViewType(12);
        tcb tcbVar = new tcb(context, oo4Var, 1, this.H0);
        this.H1 = tcbVar;
        tcbVar.addView(oo4Var, 0);
        tcbVar.setAnimateLayoutChange(true);
        tcbVar.e(false, false);
        boolean z5 = this.Y1;
        hza hzaVar = tcbVar.d;
        if (z5) {
            xyb.X(hzaVar, vxb.Wg, this.H0);
        }
        hzaVar.setText(fi6.M0(2131747813, null));
        qmaVar4.setEmptyView(tcbVar);
        qmaVar4.setHideIfEmpty(false);
        qmaVar4.X1 = true;
        qmaVar4.Y1 = false;
        this.b.addView(tcbVar, x2f.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(qmaVar4, x2f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        lz8 lz8Var = new lz8((byte) 6, context, this);
        this.o1 = lz8Var;
        this.b.addView(lz8Var, x2f.e(-1, ov7.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, bm.h1(), 51);
        layoutParams.topMargin = bm.M((!this.Y1 || this.f2[1] == null) ? 58.0f : 111.0f);
        this.J1[0] = new View(context);
        View view = this.J1[0];
        int i10 = vxb.P5;
        xyb.h(i10, this.H0, view);
        this.J1[0].setAlpha(0.0f);
        this.J1[0].setTag(1);
        this.b.addView(this.J1[0], layoutParams);
        this.b.addView(frameLayout, x2f.e(-1, (!this.Y1 || this.f2[1] == null) ? 58 : ov7.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, bm.h1(), 83);
        layoutParams2.bottomMargin = bm.M(48.0f);
        this.J1[1] = new View(context);
        xyb.h(i10, this.H0, this.J1[1]);
        this.J1[1].setLayoutParams(layoutParams2);
        if (this.e2 || this.f2[0] != null) {
            f = 4.0f;
            if (this.Y1) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.m1 = frameLayout2;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.p1 = frameLayout3;
                frameLayout2.addView(frameLayout3, x2f.d(-1, -1.0f, ov7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, x2f.e(-1, -1, ov7.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                h9f.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new jma(this, (byte) 4));
                sva svaVar = new sva(context);
                this.q1 = svaVar;
                svaVar.setTextSize(15);
                xyb.W(svaVar, vxb.Cl, this.H0);
                svaVar.setEllipsizeByGradient(true);
                Q0();
                linearLayout3.addView(svaVar, x2f.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                xyb.X(textView, vxb.A6, this.H0);
                textView.setText(fi6.M0(2131751726, null).toUpperCase());
                textView.setPadding(bm.M(9.0f), 0, bm.M(9.0f), 0);
                textView.setTypeface(bm.o());
                textView.setGravity(17);
                int i11 = vxb.c6;
                tv9 V = vxb.V(vxb.u0(i11, this.H0), 4, 4);
                tyb M3 = xyb.M(i11);
                rxb rxbVar2 = this.H0;
                textView.setBackground(V);
                qmaVar2 = qmaVar4;
                xyb.j(textView, V, null, M3, rxbVar2);
                linearLayout3.addView(textView, x2f.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new jma(this, (byte) 5));
                h9f.a(textView);
                this.b.addView(frameLayout2, x2f.e(-1, 58, 83));
                ArrayList arrayList2 = this.E1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((xa7) this.E1.get(0)).k != null && ((xa7) this.E1.get(0)).k.forwards > 0) {
                    final xa7 xa7Var3 = (xa7) this.E1.get(0);
                    if (bf2.N(ij7.s1(this.a).M0(Long.valueOf(-xa7.B0(xa7Var3.k)))) && !xa7.n3(xa7Var3.k)) {
                        final byte b8 = 0;
                        linearLayout = ms9.i(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: pma
                            public final /* synthetic */ qna b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b9 = b8;
                                xa7 xa7Var4 = xa7Var3;
                                qna qnaVar = this.b;
                                switch (b9) {
                                    case 0:
                                        e eVar = qnaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            qnaVar.dismiss();
                                            eVar.presentFragment(new id7(xa7Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = qnaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            qnaVar.dismiss();
                                            eVar2.presentFragment(new id7(xa7Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), bm.M(4.0f));
                        tv9 V2 = vxb.V(vxb.u0(i11, this.H0), 6, 6);
                        tyb M4 = xyb.M(i11);
                        rxb rxbVar3 = this.H0;
                        linearLayout.setBackground(V2);
                        xyb.j(linearLayout, V2, null, M4, rxbVar3);
                        h9f.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = vxb.El;
                        xyb.s(imageView, i12, this.H0, PorterDuff.Mode.SRC_IN);
                        qmaVar = qmaVar3;
                        linearLayout.addView(imageView, x2f.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        xyb.X(textView2, i12, this.H0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(fi6.E(xa7Var3.k.forwards, ','));
                        linearLayout.addView(textView2, x2f.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, x2f.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, x2f.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                qmaVar = qmaVar3;
                i2 = 11;
                linearLayout = null;
                linearLayout2.addView(linearLayout3, x2f.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                qmaVar = qmaVar3;
                qmaVar2 = qmaVar4;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.m1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.p1 = frameLayout5;
                frameLayout4.addView(frameLayout5, x2f.d(-1, -1.0f, ov7.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = vxb.c6;
                tv9 V3 = vxb.V(vxb.u0(i13, this.H0), 20, 20);
                tyb M5 = xyb.M(i13);
                rxb rxbVar4 = this.H0;
                textView3.setBackground(V3);
                xyb.j(textView3, V3, null, M5, rxbVar4);
                xyb.X(textView3, this.Y1 ? vxb.Yg : vxb.h5, this.H0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
                textView3.setTypeface(bm.o());
                textView3.setGravity(17);
                if (!this.Y1 || this.f2[1] == null) {
                    textView3.setText(fi6.M0(2131751721, null).toUpperCase());
                } else {
                    textView3.setText(fi6.M0(2131742941, null).toUpperCase());
                }
                textView3.setOnClickListener(new jma(this, (byte) 6));
                frameLayout5.addView(textView3, x2f.e(-1, -1, ov7.D1));
                this.b.addView(frameLayout4, x2f.e(-1, 58, 87));
                ArrayList arrayList3 = this.E1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((xa7) this.E1.get(0)).k != null && ((xa7) this.E1.get(0)).k.forwards > 0) {
                    final xa7 xa7Var4 = (xa7) this.E1.get(0);
                    if (bf2.N(ij7.s1(this.a).M0(Long.valueOf(-xa7.B0(xa7Var4.k)))) && !xa7.n3(xa7Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.t1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        tv9 V4 = vxb.V(vxb.u0(this.Y1 ? vxb.Ng : i13, this.H0), 20, 20);
                        tyb M6 = xyb.M(this.Y1 ? vxb.Ng : i13);
                        rxb rxbVar5 = this.H0;
                        linearLayout4.setBackground(V4);
                        xyb.j(linearLayout4, V4, null, M6, rxbVar5);
                        frameLayout5.addView(linearLayout4, x2f.e(-2, -1, 21));
                        final byte b9 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: pma
                            public final /* synthetic */ qna b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b92 = b9;
                                xa7 xa7Var42 = xa7Var4;
                                qna qnaVar = this.b;
                                switch (b92) {
                                    case 0:
                                        e eVar = qnaVar.W1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.S();
                                        }
                                        if (eVar != null) {
                                            qnaVar.dismiss();
                                            eVar.presentFragment(new id7(xa7Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = qnaVar.W1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.S();
                                        }
                                        if (eVar2 != null) {
                                            qnaVar.dismiss();
                                            eVar2.presentFragment(new id7(xa7Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        xyb.s(imageView2, this.Y1 ? vxb.Yg : vxb.h5, this.H0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, x2f.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(xa7Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        xyb.X(textView4, this.Y1 ? vxb.Yg : vxb.h5, this.H0);
                        textView4.setGravity(16);
                        textView4.setTypeface(bm.o());
                        linearLayout4.addView(textView4, x2f.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.J1[1].setAlpha(0.0f);
            qmaVar = qmaVar3;
            qmaVar2 = qmaVar4;
            f = 4.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.r1 = frameLayout6;
        this.b.addView(frameLayout6, x2f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.p1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.s1 = frameLayout7;
        this.b.addView(frameLayout7, x2f.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        tma tmaVar = new tma(this, context, (byte) 0);
        this.i1 = tmaVar;
        tmaVar.setWillNotDraw(false);
        tmaVar.setAlpha(0.0f);
        tmaVar.setVisibility(4);
        this.b.addView(tmaVar, x2f.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        tmaVar.setOnTouchListener(new y52((byte) 20));
        my0 my0Var = this.c;
        boolean z6 = bm.B(vxb.u0(vxb.b5, this.H0)) > 0.721f;
        this.O2 = z6;
        bm.m3(my0Var, z6);
        uma umaVar = new uma(this, context, bnaVar, this.H0);
        this.j1 = umaVar;
        umaVar.K = true;
        if (this.Y1) {
            vw3 editText = umaVar.getEditText();
            int i14 = vxb.Wg;
            editText.setTextColor(vxb.u0(i14, this.H0));
            umaVar.getEditText().setCursorColor(vxb.u0(i14, this.H0));
        }
        umaVar.setHint(fi6.M0(2131745096, null));
        umaVar.v();
        umaVar.setPadding(0, 0, bm.M(84.0f), 0);
        tmaVar.addView(umaVar, x2f.e(-1, -2, 51));
        tmaVar.setClipChildren(false);
        tmaVar.setClipToPadding(false);
        umaVar.setClipChildren(false);
        umaVar.getEditText().addTextChangedListener(new vma(this, (byte) 0));
        tma tmaVar2 = new tma(this, context, (byte) 1);
        this.l1 = tmaVar2;
        tmaVar2.setFocusable(true);
        tmaVar2.setFocusableInTouchMode(true);
        tmaVar2.setVisibility(4);
        tmaVar2.setScaleX(0.2f);
        tmaVar2.setScaleY(0.2f);
        tmaVar2.setAlpha(0.0f);
        this.b.addView(tmaVar2, x2f.e(ov7.u1, 50, 85));
        xk3 xk3Var = new xk3(this, context, this.H0);
        this.k1 = xk3Var;
        int M7 = bm.M(52.0f);
        int M8 = bm.M(38.0f);
        xk3Var.L = M7;
        xk3Var.M = M8;
        float M9 = bm.M(1.0f);
        float M10 = bm.M(6.0f);
        xk3Var.P = M9;
        xk3Var.Q = M10;
        xk3Var.t0 = true;
        tmaVar2.addView(xk3Var, x2f.g());
        xk3Var.setOnClickListener(new jma(this, (byte) 0));
        xk3Var.setOnLongClickListener(new yt(this, (byte) 16));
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
            int i15 = vxb.c6;
            tv9 V5 = vxb.V(vxb.u0(i15, this.H0), 6, 6);
            tyb M11 = xyb.M(i15);
            rxb rxbVar6 = this.H0;
            linearLayout5.setBackground(V5);
            xyb.j(linearLayout5, V5, null, M11, rxbVar6);
            yi2 yi2Var = new yi2(24, this.H0, context);
            this.V1 = yi2Var;
            yi2Var.b(vxb.b7, vxb.d7, vxb.e7);
            yi2Var.setDrawUnchecked(true);
            yi2Var.a(false, false);
            yi2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(yi2Var, x2f.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            xyb.X(textView5, i8, this.H0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(fi6.Z(2131743136, bm.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, x2f.t(-2, -2, 16, 9, 0, 0, 0));
            h9f.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new jma(this, (byte) 1));
            frameLayout8.addView(linearLayout5, x2f.e(-2, -2, 17));
            if (this.m1 == null) {
                View view2 = new View(context);
                xyb.h(vxb.X6, this.H0, view2);
                frameLayout8.addView(view2, x2f.a(-1.0f, this.Y1 ? 0.66f : 1.0f / bm.p, 55));
            }
            this.b.addView(frameLayout8, x2f.e(-1, 58, 83));
            if (this.m1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        an0 an0Var = new an0(this.J2.b(lz8Var, null));
        this.M2 = an0Var;
        if (doa.f()) {
            we6.e(262144);
        }
        an0Var.b(bm.M(72.0f), true);
        rm0 b10 = this.I2.b(this.u2, g4e.f(this.H0));
        this.L2 = b10;
        b10.V = true;
        b10.t(bm.M(29.0f), bm.M(29.0f), 0.0f, 0.0f);
        b10.v(bm.M(32.0f));
        b10.T.g = 0.4f;
        b10.o();
        rm0 b11 = this.H2.b(tmaVar, g4e.f(this.H0));
        this.N2 = b11;
        b11.s(bm.M(22.0f));
        b11.r(bm.M(9.0f));
        tmaVar.setPadding(bm.M(9.0f), bm.M(7.0f), bm.M(9.0f), bm.M(7.0f));
        FrameLayout frameLayout9 = this.p1;
        if (frameLayout9 != null) {
            rm0 b12 = this.H2.b(frameLayout9, g4e.f(this.H0));
            b12.r(bm.M(9.0f));
            b12.s(bm.M(22.0f));
            this.p1.setBackground(b12);
            this.p1.setPadding(bm.M(9.0f), bm.M(9.0f), bm.M(9.0f), bm.M(9.0f));
        }
        FrameLayout frameLayout10 = this.T1;
        if (frameLayout10 != null) {
            rm0 b13 = this.H2.b(frameLayout10, g4e.f(this.H0));
            b13.r(bm.M(9.0f));
            b13.s(bm.M(22.0f));
            this.T1.setBackground(b13);
            this.T1.setPadding(bm.M(9.0f), bm.M(9.0f), bm.M(9.0f), bm.M(9.0f));
        }
        R0(0);
        nm3.y4(k5.a(this.a));
        if (inaVar.d.isEmpty()) {
            ov7.f(this.a).b(this, ov7.r);
        }
        int i16 = this.a;
        byte b14 = 0;
        wl7.a0(i16).a.b(new au(i16, (int) b14, (Object) new wma(this), (byte) 6));
        my6.d0(this.a).P0(true);
        this.V0.i(this.b);
        this.V0.a = new kma(this, b14);
        bm.T3(1.0f, qmaVar, true, false);
        bm.T3(1.0f, qmaVar2, false, false);
        my0 my0Var2 = this.c;
        kma kmaVar = new kma(this, (byte) 1);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(my0Var2, kmaVar);
    }

    public static qna B0(Context context, xa7 xa7Var, String str, boolean z, String str2) {
        return new qna(context, xa7Var != null ? go4.t(xa7Var) : null, str, null, z, str2, null, false);
    }

    public static void L0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, rxb rxbVar) {
        int u0 = vxb.u0(i, rxbVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            xyb.R(childAt, vxb.V(u0, i4, i3), null, xyb.M(i), rxbVar);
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
            fna fnaVar = this.j2;
            if ((fnaVar == null || !fnaVar.q0()) && (this.X1 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.b2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.X1).H0(new g94((byte) 7, z));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final int C0() {
        qma qmaVar = this.w1;
        if (qmaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = qmaVar.getChildAt(0);
        kf9 kf9Var = (kf9) qmaVar.I(childAt);
        if (kf9Var == null) {
            return -1000;
        }
        int paddingTop = qmaVar.getPaddingTop();
        if (kf9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String D0() {
        String str;
        String[] strArr = this.f2;
        dna dnaVar = this.N1;
        if (dnaVar != null) {
            str = strArr[dnaVar.e ? 1 : 0];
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
                zf4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    @Override // vy0
    public void E() {
        super.E();
        uma umaVar = this.j1;
        if (umaVar != null) {
            umaVar.q();
        }
    }

    public final ag9 E0() {
        return (this.C2 || this.D2) ? this.x1 : this.w1;
    }

    public final void F0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        ag9 ag9Var = this.v1;
        ag9Var.setPivotX(width);
        ag9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        ag9Var.setScaleX(f3);
        ag9Var.setScaleY(f3);
        ag9Var.setAlpha(f);
        ag9 E0 = E0();
        E0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        E0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        E0.setScaleX(f4);
        E0.setScaleY(f4);
        float f5 = 1.0f - f;
        E0.setAlpha(f5);
        mu4 mu4Var = this.p2;
        mu4Var.setPivotX(mu4Var.getWidth() / 2.0f);
        mu4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        mu4Var.setScaleX(f6);
        mu4Var.setScaleY(f6);
        mu4Var.setAlpha(f5);
        a aVar = this.q2;
        aVar.getBackButton().setTranslationX((-bm.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(bm.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(bm.M(16.0f) * f5);
        aVar.setAlpha(f);
        ag9Var.getLocationInWindow(iArr);
        float interpolation = f73.g.getInterpolation(f);
        for (int i = 0; i < E0.getChildCount(); i++) {
            View childAt = E0.getChildAt(i);
            if (childAt instanceof tna) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < ag9Var.getChildCount(); i2++) {
            View childAt2 = ag9Var.getChildAt(i2);
            if (childAt2 instanceof zna) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((ag9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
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
        animatorSetArr[0].addListener(new zma(this, z, b));
        animatorSetArr[0].start();
    }

    public final void J0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList l;
        mna mnaVar;
        if (dialog instanceof hna) {
            H0(view);
            return;
        }
        if (((view instanceof tna) && ((tna) view).G) || ((view instanceof d49) && ((d49) view).o0)) {
            N0(dialog.id, view);
            return;
        }
        ag9 ag9Var = this.v1;
        if (ag9Var.getVisibility() != 8 || (activity = this.X1) == null) {
            return;
        }
        boolean y = ri3.y(dialog.id);
        byte b = this.G1;
        if (y) {
            TLRPC.Chat M0 = ij7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if (bf2.T(M0) && !M0.megagroup) {
                TLRPC.Chat M02 = ij7.s1(this.a).M0(Long.valueOf(-dialog.id));
                if ((!bf2.n(M02) && !M02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M03 = fi6.M0(2131745230, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M03;
                    if (b == 3) {
                        if (bf2.P(10, M0)) {
                            deVar.U = fi6.M0(2131751043, null);
                        } else {
                            deVar.U = fi6.M0(2131751044, null);
                        }
                    } else if (b != 2) {
                        deVar.U = fi6.M0(2131752408, null);
                    } else if (this.e2) {
                        deVar.U = fi6.M0(2131746229, null);
                    } else if (bf2.P(10, M0)) {
                        deVar.U = fi6.M0(2131751051, null);
                    } else {
                        deVar.U = fi6.M0(2131751052, null);
                    }
                    zs8.z(null, 2131747473, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (ri3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M04 = fi6.M0(2131745230, null);
            de deVar2 = alertDialog$Builder2.a;
            deVar2.S = M04;
            if (b == 3) {
                deVar2.U = fi6.M0(2131743646, null);
            } else if (b != 0) {
                deVar2.U = fi6.M0(2131746818, null);
            } else {
                deVar2.U = fi6.M0(2131748825, null);
            }
            zs8.z(null, 2131747473, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        ro6 ro6Var = this.L1;
        if (ro6Var.h(j) >= 0) {
            ro6Var.l(dialog.id);
            this.M1.remove(dialog);
            if (view instanceof d49) {
                ((d49) view).y(false, true);
            } else if (view instanceof tna) {
                ((tna) view).b(false, true);
            }
            R0(1);
        } else {
            TLRPC.User X1 = ij7.s1(this.a).X1(Long.valueOf(dialog.id));
            TLRPC.Chat M05 = ij7.s1(this.a).M0(Long.valueOf(-dialog.id));
            if ((klc.w(X1) && (((l = ij7.s1(this.a).j4.l(-X1.id)) != null && !l.isEmpty()) || !ij7.s1(this.a).j4.e(-X1.id))) || (ri3.y(dialog.id) && (bf2.c0(M05) || (bf2.p0(M05) && bf2.A(this.a, M05, 24))))) {
                this.t2 = dialog;
                this.z1.g1(0, this.g2 - ag9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                xma xmaVar = new xma(this, dialog, atomicReference, view);
                atomicReference.set(new cy8((Object) this, (Object) atomicReference, (Object) xmaVar, (Object) dialog, (byte) 26));
                ov7 f = ov7.f(this.a);
                int i = ov7.v5;
                f.a(xmaVar, i);
                ArrayList l2 = ij7.s1(this.a).j4.l(-dialog.id);
                int i2 = this.a;
                if (l2 != null) {
                    xmaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    ij7.s1(i2).j4.o(-dialog.id);
                    bm.g3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            ro6Var.k(dialog.id, dialog);
            if (view instanceof d49) {
                ((d49) view).y(true, true);
            } else if (view instanceof tna) {
                ((tna) view).b(true, true);
            }
            R0(2);
            long j2 = wkc.h(this.a).n;
            if (this.C2) {
                ina inaVar = this.B1;
                ro6 ro6Var2 = inaVar.e;
                ArrayList arrayList = inaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) ro6Var2.f(dialog.id);
                if (dialog2 == null) {
                    inaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                inaVar.f();
                this.r2 = false;
                mu4 mu4Var = this.p2;
                mu4Var.r.setText("");
                y0(false);
                bm.w1(mu4Var.r);
            }
        }
        nna nnaVar = this.D1;
        if (nnaVar == null || (mnaVar = nnaVar.I) == null) {
            return;
        }
        mnaVar.m(0, mnaVar.b());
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
            ro6 ro6Var = this.L1;
            int m = ro6Var.m();
            tma tmaVar = this.i1;
            uma umaVar = this.j1;
            if (i3 >= m) {
                Editable text = umaVar.getText();
                cx3 cx3Var = umaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Y = my6.d0(this.a).Y(charSequenceArr, true, true);
                yi2 yi2Var = this.V1;
                int i4 = (yi2Var == null || !yi2Var.a.q) ? -1 : this.S1;
                ArrayList arrayList = new ArrayList();
                if (this.E1 != null) {
                    i = 0;
                    while (i2 < ro6Var.m()) {
                        long j = ro6Var.j(i2);
                        long M1 = ij7.s1(this.a).M1(j);
                        if (M1 <= 0) {
                            M1 = ri3.j(ij7.s1(this.a).P2(j));
                        }
                        if (tmaVar.getTag() != null && cx3Var.length() > 0 && M1 > 0) {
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
                    dna dnaVar = this.N1;
                    ?? r9 = dnaVar != null ? dnaVar.e : 0;
                    if (this.w2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < ro6Var.m()) {
                            long j2 = ro6Var.j(i5);
                            long M12 = ij7.s1(this.a).M1(j2);
                            if (M12 <= 0) {
                                M12 = ri3.j(ij7.s1(this.a).P2(j2));
                            }
                            int i7 = i2;
                            if (this.w2 != null && tmaVar.getTag() != null && cx3Var.length() > 0 && charSequenceArr[i7] != null && M12 > 0) {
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
                            for (int i9 = 0; i9 < ro6Var.m(); i9++) {
                                long j3 = ro6Var.j(i9);
                                long M13 = ij7.s1(this.a).M1(j3);
                                if (M13 <= 0) {
                                    M13 = ri3.j(ij7.s1(this.a).P2(j3));
                                }
                                if (tmaVar.getTag() != null && cx3Var.length() > 0 && M13 > 0) {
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
                dk.Z(this.a, arrayList, i, new qmc() { // from class: oma
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [rxb] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // qmc
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        xa7 xa7Var;
                        uma umaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        xa7 xa7Var2;
                        lga b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        xa7 xa7Var3;
                        xa7 xa7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        qna qnaVar = qna.this;
                        String[] strArr2 = qnaVar.F1;
                        tma tmaVar2 = qnaVar.i1;
                        uma umaVar3 = qnaVar.j1;
                        HashMap hashMap3 = qnaVar.M1;
                        Long l3 = 0L;
                        ro6 ro6Var2 = qnaVar.L1;
                        ArrayList arrayList4 = qnaVar.E1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Y;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= ro6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = ro6Var2.j(i15);
                                boolean B2 = ij7.s1(qnaVar.a).B2(j7);
                                tma tmaVar3 = tmaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(ro6Var2.f(j7));
                                if (tL_forumTopic2 == null || !B2) {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = B2;
                                    j6 = ri3.n(tL_forumTopic2.from_id);
                                }
                                if (tL_forumTopic2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    xa7Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    xa7Var3 = new xa7(qnaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (xa7Var3 != null) {
                                    xa7Var3.p = true;
                                }
                                if (tmaVar3.getTag() == null || umaVar3.a.length() <= 0) {
                                    xa7Var4 = xa7Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    xa7Var4 = xa7Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    lga b2 = lga.b(charSequence == null ? null : charSequence.toString(), j7, xa7Var4, xa7Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.S = l5 == null ? 0L : l5.longValue();
                                    b2.T = j6;
                                    nga.B(qnaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = nga.B(qnaVar.a).p0(qnaVar.E1, j7, !qnaVar.z2, false, z10, 0, 0, xa7Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (ro6Var2.m() == 1) {
                                    dk.q0(p0, r11, qnaVar.W1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                tmaVar2 = tmaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) ro6Var2.f(longValue2);
                                ro6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!ro6Var2.i()) {
                                qnaVar.G0(ro6Var2, arrayList2.size(), ro6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(ro6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            dna dnaVar2 = qnaVar.N1;
                            ?? r12 = dnaVar2 != null ? dnaVar2.e : 0;
                            if (qnaVar.w2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < ro6Var2.m()) {
                                    long j8 = ro6Var2.j(i17);
                                    boolean B22 = ij7.s1(qnaVar.a).B2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(ro6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !B22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = ri3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || B22) {
                                        i13 = i17;
                                        l = l6;
                                        xa7Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        xa7Var2 = new xa7(qnaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (qnaVar.w2 != null) {
                                        if (tmaVar2.getTag() != null && umaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            xa7 xa7Var5 = xa7Var2;
                                            xa7Var2 = xa7Var5;
                                            nga.B(qnaVar.a).q0(lga.b(charSequenceArr3[0].toString(), j8, null, xa7Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = lga.b(null, j8, xa7Var2, xa7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = qnaVar.w2;
                                    } else if (tmaVar2.getTag() == null || umaVar3.a.length() <= 0) {
                                        b = lga.b(strArr[r12], j8, xa7Var2, xa7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = lga.b(charSequence2 == null ? null : charSequence2.toString(), j8, xa7Var2, xa7Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.S = l == null ? 0L : l.longValue();
                                    b.T = j5;
                                    nga.B(qnaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < ro6Var2.m()) {
                                    long j9 = ro6Var2.j(i18);
                                    boolean B23 = ij7.s1(qnaVar.a).B2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(ro6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !B23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = ri3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || B23) {
                                        z3 = z14;
                                        c = 0;
                                        xa7Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        xa7Var = new xa7(qnaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (tmaVar2.getTag() == null || umaVar3.a.length() <= 0) {
                                        umaVar2 = umaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        lga b3 = lga.b(charSequence3 == null ? null : charSequence3.toString(), j9, xa7Var, xa7Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            umaVar2 = umaVar3;
                                            longValue = 0;
                                        } else {
                                            umaVar2 = umaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.S = longValue;
                                        b3.T = j4;
                                        nga.B(qnaVar.a).q0(b3);
                                    }
                                    xa7 xa7Var6 = xa7Var;
                                    lga b4 = lga.b(strArr2[r12], j9, xa7Var6, xa7Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.S = l7 == null ? 0L : l7.longValue();
                                    b4.T = j4;
                                    nga.B(qnaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    umaVar3 = umaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                qnaVar.G0(ro6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(ro6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            qnaVar.G0(ro6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(ro6Var2.n(i11)), !z2);
                        }
                        fna fnaVar = qnaVar.j2;
                        if (fnaVar != null) {
                            fnaVar.S();
                        }
                        qnaVar.dismiss();
                    }
                });
                return;
            }
            if (dk.h(getContext(), this.a, ro6Var.j(i3), tmaVar.getTag() != null && umaVar.a.length() > 0)) {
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
        tma tmaVar = this.i1;
        byte b = 1;
        if (z == (tmaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.u1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        tmaVar.setTag(z ? 1 : null);
        uma umaVar = this.j1;
        if (umaVar.getEditText().isFocused()) {
            bm.w1(umaVar.getEditText());
        }
        umaVar.m(true);
        FrameLayout frameLayout = this.T1;
        tma tmaVar2 = this.l1;
        FrameLayout frameLayout2 = this.m1;
        if (z) {
            tmaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            tmaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = jrc.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.t1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = jrc.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.u1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(tmaVar, (Property<tma, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(tmaVar2, (Property<tma, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(tmaVar2, (Property<tma, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(tmaVar2, (Property<tma, Float>) property, z ? 1.0f : 0.0f));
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
        this.u1.addListener(new zma(this, z, b));
        this.u1.start();
    }

    public final void N0(long j, View view) {
        int i = -this.y2;
        this.y2 = i;
        bm.D3(i, view, null);
        gy0.E.a();
        String r = j >= 0 ? klc.r(ij7.s1(this.a).X1(Long.valueOf(j))) : "";
        boolean N3 = ij7.s1(this.a).N3();
        rxb rxbVar = this.H0;
        byte b = 1;
        FrameLayout frameLayout = this.r1;
        (N3 ? new m41(frameLayout, rxbVar).Q(R.raw.star_premium_2, 36, bm.V2(fi6.a0(null, null, 2131743318, r))) : new m41(frameLayout, rxbVar).K(R.raw.star_premium_2, bm.V2(fi6.a0(null, null, 2131743318, r)), fi6.M0(2131743317, null), new lma(this, b))).j();
    }

    public final void O0() {
        kb kbVar;
        tma tmaVar = this.i1;
        if (tmaVar == null) {
            return;
        }
        uma umaVar = this.j1;
        if (umaVar == null || !umaVar.o()) {
            bna bnaVar = this.u2;
            if (bnaVar != null && (kbVar = bnaVar.I) != null && !kbVar.f) {
                Typeface typeface = bm.a;
            }
        } else {
            umaVar.getEmojiPaddingShown();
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
        tmaVar.setTranslationY(f2);
        this.l1.setTranslationY(f2);
    }

    public final void P0() {
        if (this.i2) {
            return;
        }
        boolean z = this.C2;
        qma qmaVar = this.w1;
        qma qmaVar2 = this.x1;
        qma qmaVar3 = z ? qmaVar2 : qmaVar;
        if (qmaVar3.getChildCount() > 0) {
            View childAt = qmaVar3.getChildAt(0);
            for (int i = 0; i < qmaVar3.getChildCount(); i++) {
                if (qmaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = qmaVar3.getChildAt(i);
                }
            }
            kf9 kf9Var = (kf9) qmaVar3.I(childAt);
            int top = childAt.getTop() - bm.M(8.0f);
            int i2 = (top <= 0 || kf9Var == null || kf9Var.b() != 0) ? 0 : top;
            if (top < 0 || kf9Var == null || kf9Var.b() != 0) {
                this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                I0(true);
                top = i2;
            } else {
                this.B2 = childAt.getTop();
                I0(false);
            }
            ag9 ag9Var = this.v1;
            if (ag9Var.getVisibility() == 0) {
                if (ag9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = ag9Var.getChildAt(0);
                for (int i3 = 0; i3 < ag9Var.getChildCount(); i3++) {
                    if (ag9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = ag9Var.getChildAt(i3);
                    }
                }
                kf9 kf9Var2 = (kf9) ag9Var.I(childAt2);
                int top2 = childAt2.getTop() - bm.M(8.0f);
                int i4 = (top2 <= 0 || kf9Var2 == null || kf9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || kf9Var2 == null || kf9Var2.b() != 0) {
                    this.B2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    I0(true);
                    top2 = i4;
                } else {
                    this.B2 = childAt2.getTop();
                    I0(false);
                }
                top = bm.X1(ag9Var.getAlpha(), top, top2);
            }
            int i5 = this.g2;
            if (i5 != top) {
                this.h2 = i5;
                float f = top;
                int i6 = (int) (this.k2 + f);
                this.g2 = i6;
                qmaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.k2 + f);
                this.g2 = i7;
                qmaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.k2);
                this.g2 = i8;
                ag9Var.setTopGlowOffset(i8);
                this.h1.setTranslationY(this.g2 + this.k2);
                this.H1.setTranslationY(this.g2 + this.k2);
                this.b.invalidate();
            }
        }
    }

    public final void Q0() {
        sva svaVar = this.q1;
        if (svaVar != null) {
            String D0 = D0();
            if (D0.startsWith("https://")) {
                D0 = D0.substring(8);
            } else if (D0.startsWith("http://")) {
                D0 = D0.substring(7);
            }
            svaVar.l(D0, false);
        }
    }

    public final void R0(int i) {
        ro6 ro6Var = this.L1;
        if (ro6Var.m() == 0) {
            M0(false);
            return;
        }
        ArrayList arrayList = this.E1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.i1.getTag();
        uma umaVar = this.j1;
        if (tag != null && umaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < ro6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) ro6Var.n(i2)).id;
            long M1 = ij7.s1(this.a).M1(j2);
            if (M1 <= 0) {
                M1 = ri3.j(ij7.s1(this.a).P2(j2));
            }
            j += M1;
        }
        int max = Math.max(1, ro6Var.m());
        boolean z = i != 0;
        xk3 xk3Var = this.k1;
        xk3Var.g(max, z);
        xk3Var.i(size, j, i != 0);
        M0(true);
        umaVar.setPadding(0, 0, Math.max(bm.M(84.0f), xk3Var.l()), 0);
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ov7.r;
        if (i == i3) {
            ina inaVar = this.B1;
            if (inaVar != null) {
                inaVar.E();
            }
            ov7.f(this.a).n(this, i3);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        uma umaVar = this.j1;
        if (umaVar != null) {
            bm.w1(umaVar.getEditText());
        }
        this.P1 = false;
        super.dismiss();
        ov7.f(this.a).n(this, ov7.r);
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            g55 g55Var = this.G2;
            if (g55Var != null) {
                g55Var.a(vxb.u0(vxb.X5, this.H0));
            }
            my0 my0Var = this.c;
            if (my0Var != null) {
                boolean z = bm.B(vxb.u0(vxb.b5, this.H0)) > 0.721f;
                if (z != this.O2) {
                    this.O2 = z;
                    bm.m3(my0Var, z);
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        if (this.t2 != null) {
            z0();
            return;
        }
        uma umaVar = this.j1;
        if (umaVar == null || !umaVar.e) {
            super.onBackPressed();
        } else {
            umaVar.m(true);
        }
    }

    public final void y0(boolean z) {
        mu4 mu4Var = this.p2;
        n7 n7Var = mu4Var.r;
        n7 n7Var2 = mu4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        qma qmaVar = this.w1;
        qma qmaVar2 = this.x1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && n7Var2.hasFocus()) || this.D2)) {
            this.r2 = true;
            if (this.t2 == null) {
                bm.W3(qmaVar, false, 0.98f, true, true);
                bm.U3(qmaVar2, true);
            }
        } else {
            if (this.t2 == null) {
                bm.W3(qmaVar, true, 0.98f, true, true);
                bm.U3(qmaVar2, false);
            }
            z2 = false;
        }
        if (this.C2 != z2 || z) {
            this.C2 = z2;
            nna nnaVar = this.D1;
            nnaVar.f();
            this.B1.f();
            boolean z3 = this.C2;
            int i = this.B2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((lb6) qmaVar2.getLayoutManager()).g1(0, -qmaVar2.getPaddingTop());
                } else {
                    ((lb6) qmaVar2.getLayoutManager()).g1(0, this.B2 - qmaVar2.getPaddingTop());
                }
                nnaVar.E(n7Var2.getText().toString());
                return;
            }
            yb5 yb5Var = this.y1;
            if (i == Integer.MAX_VALUE) {
                yb5Var.g1(0, 0);
            } else {
                yb5Var.g1(0, 0);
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
                if ((childAt instanceof tna) && ((tna) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            jza jzaVar = this.s2;
            if (jzaVar != null) {
                jzaVar.d();
            }
            E0().setVisibility(0);
            mu4 mu4Var = this.p2;
            mu4Var.setVisibility(0);
            n7 n7Var = mu4Var.r;
            if (this.C2 || this.D2) {
                this.u2.I.v = true;
                n7Var.requestFocus();
                bm.H3(n7Var);
            }
            int[] iArr = new int[2];
            jza jzaVar2 = new jza(new so4(1000.0f));
            kza kzaVar = new kza(0.0f);
            gw1 gw1Var = this.W1;
            kzaVar.b((gw1Var == null || !gw1Var.b) ? 800.0f : 10.0f);
            kzaVar.a(1.0f);
            jzaVar2.m = kzaVar;
            this.s2 = jzaVar2;
            jzaVar2.b(new ima(this, (tna) view, iArr, b));
            this.s2.a(new qx0(this, (byte) 11));
            this.s2.h();
        }
    }

    public void H0(View view) {
    }

    public void G0(ro6 ro6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public qna(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public qna(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, rxb rxbVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, rxbVar);
    }
}
