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
import org.telegram.tlgen.TLMethod_channels_exportMessageLink;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class jwa extends h01 implements r28 {
    public static final /* synthetic */ int S2 = 0;
    public final kva A1;
    public x26 A2;
    public final wh5 B1;
    public int B2;
    public final wh5 C1;
    public boolean C2;
    public final jm4 D1;
    public o8 D2;
    public final cwa E1;
    public int E2;
    public final hwa F1;
    public boolean F2;
    public final gwa G1;
    public boolean G2;
    public final ArrayList H1;
    public int H2;
    public final String[] I1;
    public final ox3 I2;
    public final byte J1;
    public final fb5 J2;
    public final plb K1;
    public final jo0 K2;
    public final Drawable L1;
    public final jo0 L2;
    public final View[] M1;
    public final jo0 M2;
    public final AnimatorSet[] N1;
    public final ud0 N2;
    public final jv6 O1;
    public final ho0 O2;
    public final HashMap P1;
    public final qo0 P2;
    public final xva Q1;
    public final ho0 Q2;
    public int R1;
    public boolean R2;
    public boolean S1;
    public final boolean T1;
    public boolean U1;
    public final int V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final dl2 Y1;
    public final wx1 Z1;
    public final Activity a2;
    public final boolean b2;
    public boolean c2;
    public final TextPaint d2;
    public TLRPC.TL_exportedMessageLink e2;
    public boolean f2;
    public boolean g2;
    public final boolean h2;
    public final String[] i2;
    public int j2;
    public final FrameLayout k1;
    public int k2;
    public final nva l1;
    public boolean l2;
    public final ova m1;
    public zva m2;
    public final oo3 n1;
    public float n2;
    public final nva o1;
    public float o2;
    public final FrameLayout p1;
    public float p2;
    public float q1;
    public ValueAnimator q2;
    public final a79 r1;
    public final zm9 r2;
    public final FrameLayout s1;
    public final mz4 s2;
    public final q4b t1;
    public final a t2;
    public final FrameLayout u1;
    public boolean u2;
    public final FrameLayout v1;
    public h8b v2;
    public final LinearLayout w1;
    public TLRPC.Dialog w2;
    public AnimatorSet x1;
    public final vva x2;
    public final un9 y1;
    public ArrayList y2;
    public final kva z1;
    public TL_stories.StoryItem z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jwa(Context context, wx1 wx1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, z6c z6cVar) {
        super(1, z6cVar, context, true);
        byte b;
        int i;
        float f;
        float f2;
        kva kvaVar;
        LinearLayout linearLayout;
        int i2;
        final byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.I1 = strArr;
        this.M1 = new View[2];
        this.N1 = new AnimatorSet[2];
        this.O1 = new jv6();
        this.P1 = new HashMap();
        this.R1 = -1;
        final byte b4 = 0;
        this.S1 = false;
        new Paint(1);
        this.d2 = new TextPaint(1);
        String[] strArr2 = new String[2];
        this.i2 = strArr2;
        this.y2 = new ArrayList();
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
        this.A2 = x26.e;
        this.B2 = 4;
        this.C2 = true;
        this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        cn.T(getWindow());
        fb5 d = this.Y0.d(new eva(this, b5));
        this.J2 = d;
        if (Build.VERSION.SDK_INT < 31 || !xwa.f()) {
            this.I2 = null;
            jo0 jo0Var = new jo0(d, d, d);
            jo0Var.j = this.Y0;
            this.L2 = jo0Var;
            this.K2 = jo0Var;
            this.M2 = jo0Var;
        } else {
            ox3 ox3Var = new ox3(false);
            this.I2 = ox3Var;
            this.Y0.a(ox3Var);
            jb5 jb5Var = new jb5(d);
            jb5Var.f = d;
            jb5Var.d = ox3Var;
            jb5Var.e = -2;
            jb5 jb5Var2 = new jb5(d);
            jb5Var2.f = d;
            jb5Var2.d = ox3Var;
            jb5Var2.e = -3;
            jo0 jo0Var2 = new jo0(jb5Var, jb5Var, jb5Var);
            this.K2 = jo0Var2;
            jo0Var2.k = true;
            int M = ml6.e(262144) ? cn.M(8.0f) : cn.M(48.0f);
            jo0Var2.d = M;
            jo0Var2.e = M;
            jo0Var2.j = this.Y0;
            jo0 jo0Var3 = new jo0(jb5Var2, jb5Var2, jb5Var2);
            this.L2 = jo0Var3;
            jo0Var3.k = true;
            int M2 = cn.M(48.0f);
            jo0Var3.d = M2;
            jo0Var3.e = M2;
            ia5 ia5Var = this.Y0;
            jo0Var3.j = ia5Var;
            jo0 jo0Var4 = new jo0(d, d, d);
            this.M2 = jo0Var4;
            jo0Var4.j = ia5Var;
        }
        this.K0 = z6cVar;
        this.T1 = z4;
        this.a2 = cn.X(context);
        this.b2 = z3;
        byte b6 = 3;
        if (z3) {
            this.K0 = new za3(b6);
        }
        d.a(d7c.u0(d7c.X5, this.K0));
        this.Z1 = wx1Var;
        Drawable e = y50.e(context, R.drawable.sheet_shadow_round);
        this.L1 = e;
        int i5 = d7c.b5;
        this.d0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(d7c.u0(i5, this.K0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.Y = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            qh7 qh7Var = (qh7) arrayList.get(0);
            String q = im3.q(cq7.w1(this.a).f2(qh7.E0(qh7Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                jz6.w(sb, cq7.w1(this.a).S2, "/", q, "/");
                sb.append(qh7Var.i1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && qh7Var.J2()) {
                    strArr2[0] = y50.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.H1 = arrayList;
        this.G1 = new gwa(this, context);
        this.h2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.I = true;
        this.A0 = new sv(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                qh7 qh7Var2 = (qh7) this.H1.get(i6);
                if (qh7Var2.O4()) {
                    this.J1 = (byte) 3;
                } else if (qh7Var2.e4()) {
                    byte b7 = qh7Var2.k4() ? (byte) 2 : (byte) 1;
                    this.J1 = b7;
                    if (b7 == 2) {
                        break;
                    }
                } else {
                    continue;
                }
            }
        }
        if (z) {
            this.f2 = true;
            TLMethod_channels_exportMessageLink tLMethod_channels_exportMessageLink = new TLMethod_channels_exportMessageLink();
            tLMethod_channels_exportMessageLink.id = ((qh7) arrayList.get(0)).i1();
            tLMethod_channels_exportMessageLink.channel = cq7.w1(this.a).j1(((qh7) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_channels_exportMessageLink, new ao7(this, context, (byte) 28));
        }
        vva vvaVar = new vva(this, context);
        this.x2 = vvaVar;
        this.b = vvaVar;
        vvaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.v0;
        viewGroup.setPadding(i7, 0, i7, this.A2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.k1 = frameLayout;
        frameLayout.setBackground(new wva(this));
        if (this.b2 && this.i2[1] != null) {
            xva xvaVar = new xva(this, context);
            this.Q1 = xvaVar;
            frameLayout.addView(xvaVar, eff.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        mz4 mz4Var = new mz4(context, this.K0);
        this.s2 = mz4Var;
        pva pvaVar = new pva(this, b2);
        n7 n7Var = mz4Var.r;
        n7Var.addTextChangedListener(pvaVar);
        n7Var.setHint(uo6.M0(2131744996, null));
        n7Var.setOnEditorActionListener(new t6(this, (byte) 26));
        mz4Var.setCloseButtonOnClickListener(new fva(this, b4));
        frameLayout.addView(mz4Var, eff.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.t2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = d7c.d5;
        f8c.l(aVar, 5, i8, this.K0);
        byte b8 = 6;
        f8c.l(aVar, 6, d7c.k5, this.K0);
        f8c.l(aVar, 1, d7c.t6, null);
        f8c.l(aVar, 3, d7c.o8, null);
        aVar.setActionBarMenuOnItemClick(new y39(this, (byte) 15));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, eff.e(-1, 58, 83));
        un9 un9Var = new un9(context, this.K0);
        this.y1 = un9Var;
        wh5 wh5Var = new wh5(4);
        this.C1 = wh5Var;
        un9Var.setLayoutManager(wh5Var);
        wh5Var.O = new lva(this, b3);
        un9Var.setOnScrollListener(new mva(this, b3));
        hwa hwaVar = new hwa(this, context);
        this.F1 = hwaVar;
        un9Var.setAdapter(hwaVar);
        int i9 = d7c.u5;
        f8c.l(un9Var, 21, i9, this.K0);
        un9Var.setVerticalScrollBarEnabled(false);
        un9Var.setHorizontalScrollBarEnabled(false);
        un9Var.setOverScrollMode(2);
        un9Var.setSelectorDrawableColor(0);
        un9Var.setItemSelectorColorProvider(new wfa(b8));
        un9Var.setPadding(0, 0, 0, cn.M(48.0f));
        un9Var.setClipToPadding(false);
        un9Var.i(new wm3((byte) 11));
        un9Var.setOnItemClickListener(new in9(this) { // from class: gva
            public final /* synthetic */ jwa b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // in9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b4;
                TLRPC.Dialog dialog2 = null;
                jwa jwaVar = this.b;
                switch (b9) {
                    case 0:
                        mz4 mz4Var2 = jwaVar.s2;
                        HashMap hashMap = jwaVar.P1;
                        jv6 jv6Var = jwaVar.O1;
                        cwa cwaVar = jwaVar.E1;
                        hwa hwaVar2 = jwaVar.F1;
                        if (hwaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = jwaVar.w2;
                            if (dialog3 != null) {
                                jv6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                jwaVar.S0(2);
                                if (jwaVar.F2 || jwaVar.G2) {
                                    if (((TLRPC.Dialog) cwaVar.e.f(dialog3.id)) == null) {
                                        cwaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = cwaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    cwaVar.f();
                                    jwaVar.u2 = false;
                                    mz4Var2.r.setText("");
                                    jwaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < jwaVar.F0().getChildCount(); i11++) {
                                    View childAt = jwaVar.F0().getChildAt(i11);
                                    if (childAt instanceof mwa) {
                                        mwa mwaVar = (mwa) childAt;
                                        if (mwaVar.getCurrentDialog() == jwaVar.w2.id) {
                                            mwaVar.d(null, false, true);
                                            mwaVar.b(true, true);
                                        }
                                    }
                                }
                                jwaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = hwaVar2.E(i10);
                            if (E != null && (dialog = jwaVar.w2) != null) {
                                long j = dialog.id;
                                boolean F2 = cq7.w1(jwaVar.a).F2(j);
                                TLRPC.Dialog dialog4 = jwaVar.w2;
                                jv6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                jwaVar.S0(2);
                                if (jwaVar.F2 || jwaVar.G2) {
                                    if (((TLRPC.Dialog) cwaVar.e.f(dialog4.id)) == null) {
                                        cwaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = cwaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    cwaVar.f();
                                    jwaVar.u2 = false;
                                    mz4Var2.r.setText("");
                                    jwaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < jwaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = jwaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof mwa) {
                                        mwa mwaVar2 = (mwa) childAt2;
                                        if (mwaVar2.getCurrentDialog() == jwaVar.w2.id) {
                                            mwaVar2.d(E, F2, true);
                                            mwaVar2.b(true, true);
                                        }
                                    }
                                }
                                jwaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = jwaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                jwaVar.K0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            gwa gwaVar = jwaVar.G1;
                            jwa jwaVar2 = gwaVar.O;
                            int i14 = gwaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = gwaVar.d.size();
                                    ArrayList arrayList5 = gwaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((yva) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = gwaVar.e.d;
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
                                    jwaVar.K0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < jwaVar2.y2.size()) {
                                    TLObject tLObject2 = ((bs3) jwaVar2.y2.get(i16)).a;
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
        un9Var.setVisibility(8);
        this.b.addView(un9Var, eff.e(-1, -1, 51));
        kva kvaVar2 = new kva(this, context, this.K0, b4);
        this.z1 = kvaVar2;
        kvaVar2.setSelectorDrawableColor(0);
        kvaVar2.setItemSelectorColorProvider(new wfa(b8));
        kvaVar2.setPadding(0, 0, 0, cn.M(48.0f));
        kvaVar2.setClipToPadding(false);
        getContext();
        wh5 wh5Var2 = new wh5(4);
        this.B1 = wh5Var2;
        kvaVar2.setLayoutManager(wh5Var2);
        this.N2 = new ud0(this, b);
        wh5Var2.O = new lva(this, b4);
        kvaVar2.setHorizontalScrollBarEnabled(false);
        kvaVar2.setVerticalScrollBarEnabled(false);
        kvaVar2.setOverScrollMode(2);
        kvaVar2.i(new wm3(b));
        this.b.addView(kvaVar2, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        cwa cwaVar = new cwa(this, context);
        this.E1 = cwaVar;
        kvaVar2.setAdapter(cwaVar);
        f8c.l(kvaVar2, 21, i9, this.K0);
        kvaVar2.setOnItemClickListener(new in9(this) { // from class: gva
            public final /* synthetic */ jwa b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // in9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b2;
                TLRPC.Dialog dialog2 = null;
                jwa jwaVar = this.b;
                switch (b9) {
                    case 0:
                        mz4 mz4Var2 = jwaVar.s2;
                        HashMap hashMap = jwaVar.P1;
                        jv6 jv6Var = jwaVar.O1;
                        cwa cwaVar2 = jwaVar.E1;
                        hwa hwaVar2 = jwaVar.F1;
                        if (hwaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = jwaVar.w2;
                            if (dialog3 != null) {
                                jv6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                jwaVar.S0(2);
                                if (jwaVar.F2 || jwaVar.G2) {
                                    if (((TLRPC.Dialog) cwaVar2.e.f(dialog3.id)) == null) {
                                        cwaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = cwaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    cwaVar2.f();
                                    jwaVar.u2 = false;
                                    mz4Var2.r.setText("");
                                    jwaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < jwaVar.F0().getChildCount(); i11++) {
                                    View childAt = jwaVar.F0().getChildAt(i11);
                                    if (childAt instanceof mwa) {
                                        mwa mwaVar = (mwa) childAt;
                                        if (mwaVar.getCurrentDialog() == jwaVar.w2.id) {
                                            mwaVar.d(null, false, true);
                                            mwaVar.b(true, true);
                                        }
                                    }
                                }
                                jwaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = hwaVar2.E(i10);
                            if (E != null && (dialog = jwaVar.w2) != null) {
                                long j = dialog.id;
                                boolean F2 = cq7.w1(jwaVar.a).F2(j);
                                TLRPC.Dialog dialog4 = jwaVar.w2;
                                jv6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                jwaVar.S0(2);
                                if (jwaVar.F2 || jwaVar.G2) {
                                    if (((TLRPC.Dialog) cwaVar2.e.f(dialog4.id)) == null) {
                                        cwaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = cwaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    cwaVar2.f();
                                    jwaVar.u2 = false;
                                    mz4Var2.r.setText("");
                                    jwaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < jwaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = jwaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof mwa) {
                                        mwa mwaVar2 = (mwa) childAt2;
                                        if (mwaVar2.getCurrentDialog() == jwaVar.w2.id) {
                                            mwaVar2.d(E, F2, true);
                                            mwaVar2.b(true, true);
                                        }
                                    }
                                }
                                jwaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = jwaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                jwaVar.K0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            gwa gwaVar = jwaVar.G1;
                            jwa jwaVar2 = gwaVar.O;
                            int i14 = gwaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = gwaVar.d.size();
                                    ArrayList arrayList5 = gwaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((yva) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = gwaVar.e.d;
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
                                    jwaVar.K0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < jwaVar2.y2.size()) {
                                    TLObject tLObject2 = ((bs3) jwaVar2.y2.get(i16)).a;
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
        kvaVar2.setOnScrollListener(new mva(this, b4));
        this.Y0.b(kvaVar2);
        kva kvaVar3 = new kva(this, context, this.K0, b2);
        this.A1 = kvaVar3;
        kvaVar3.setItemSelectorColorProvider(new wfa(b8));
        kvaVar3.setSelectorDrawableColor(0);
        kvaVar3.setPadding(0, 0, 0, cn.M(48.0f));
        kvaVar3.setClipToPadding(false);
        getContext();
        jm4 jm4Var = new jm4(4, 0, kvaVar3);
        this.D1 = jm4Var;
        kvaVar3.setLayoutManager(jm4Var);
        jm4Var.O = new lva(this, b2);
        kvaVar3.setOnItemClickListener(new in9(this) { // from class: gva
            public final /* synthetic */ jwa b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // in9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b3;
                TLRPC.Dialog dialog2 = null;
                jwa jwaVar = this.b;
                switch (b9) {
                    case 0:
                        mz4 mz4Var2 = jwaVar.s2;
                        HashMap hashMap = jwaVar.P1;
                        jv6 jv6Var = jwaVar.O1;
                        cwa cwaVar2 = jwaVar.E1;
                        hwa hwaVar2 = jwaVar.F1;
                        if (hwaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = jwaVar.w2;
                            if (dialog3 != null) {
                                jv6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                jwaVar.S0(2);
                                if (jwaVar.F2 || jwaVar.G2) {
                                    if (((TLRPC.Dialog) cwaVar2.e.f(dialog3.id)) == null) {
                                        cwaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = cwaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    cwaVar2.f();
                                    jwaVar.u2 = false;
                                    mz4Var2.r.setText("");
                                    jwaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < jwaVar.F0().getChildCount(); i11++) {
                                    View childAt = jwaVar.F0().getChildAt(i11);
                                    if (childAt instanceof mwa) {
                                        mwa mwaVar = (mwa) childAt;
                                        if (mwaVar.getCurrentDialog() == jwaVar.w2.id) {
                                            mwaVar.d(null, false, true);
                                            mwaVar.b(true, true);
                                        }
                                    }
                                }
                                jwaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = hwaVar2.E(i10);
                            if (E != null && (dialog = jwaVar.w2) != null) {
                                long j = dialog.id;
                                boolean F2 = cq7.w1(jwaVar.a).F2(j);
                                TLRPC.Dialog dialog4 = jwaVar.w2;
                                jv6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                jwaVar.S0(2);
                                if (jwaVar.F2 || jwaVar.G2) {
                                    if (((TLRPC.Dialog) cwaVar2.e.f(dialog4.id)) == null) {
                                        cwaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = cwaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    cwaVar2.f();
                                    jwaVar.u2 = false;
                                    mz4Var2.r.setText("");
                                    jwaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < jwaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = jwaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof mwa) {
                                        mwa mwaVar2 = (mwa) childAt2;
                                        if (mwaVar2.getCurrentDialog() == jwaVar.w2.id) {
                                            mwaVar2.d(E, F2, true);
                                            mwaVar2.b(true, true);
                                        }
                                    }
                                }
                                jwaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = jwaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                jwaVar.K0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            gwa gwaVar = jwaVar.G1;
                            jwa jwaVar2 = gwaVar.O;
                            int i14 = gwaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = gwaVar.d.size();
                                    ArrayList arrayList5 = gwaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((yva) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = gwaVar.e.d;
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
                                    jwaVar.K0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < jwaVar2.y2.size()) {
                                    TLObject tLObject2 = ((bs3) jwaVar2.y2.get(i16)).a;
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
        kvaVar3.setHasFixedSize(true);
        kvaVar3.setItemAnimator(null);
        kvaVar3.setHorizontalScrollBarEnabled(false);
        kvaVar3.setVerticalScrollBarEnabled(false);
        kvaVar3.setOnScrollListener(new mva(this, b2));
        kvaVar3.i(new wm3((byte) 13));
        kvaVar3.setAdapter(this.G1);
        f8c.l(kvaVar3, 21, i9, this.K0);
        this.r2 = new zm9(kvaVar3, true);
        nt4 nt4Var = new nt4(context, this.K0);
        nt4Var.setViewType(12);
        plb plbVar = new plb(context, nt4Var, 1, this.K0);
        this.K1 = plbVar;
        plbVar.addView(nt4Var, 0);
        plbVar.setAnimateLayoutChange(true);
        plbVar.e(false, false);
        boolean z5 = this.b2;
        f8b f8bVar = plbVar.d;
        if (z5) {
            f8c.X(f8bVar, d7c.Wg, this.K0);
        }
        f8bVar.setText(uo6.M0(2131747736, null));
        kvaVar3.setEmptyView(plbVar);
        kvaVar3.setHideIfEmpty(false);
        kvaVar3.a2 = true;
        kvaVar3.b2 = false;
        this.b.addView(plbVar, eff.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(kvaVar3, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        a79 a79Var = new a79(b8, context, this);
        this.r1 = a79Var;
        this.b.addView(a79Var, eff.e(-1, v28.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cn.i1(), 51);
        layoutParams.topMargin = cn.M((!this.b2 || this.i2[1] == null) ? 58.0f : 111.0f);
        this.M1[0] = new View(context);
        View view = this.M1[0];
        int i10 = d7c.P5;
        f8c.h(i10, this.K0, view);
        this.M1[0].setAlpha(0.0f);
        this.M1[0].setTag(1);
        this.b.addView(this.M1[0], layoutParams);
        this.b.addView(frameLayout, eff.e(-1, (!this.b2 || this.i2[1] == null) ? 58 : v28.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, cn.i1(), 83);
        layoutParams2.bottomMargin = cn.M(48.0f);
        this.M1[1] = new View(context);
        f8c.h(i10, this.K0, this.M1[1]);
        this.M1[1].setLayoutParams(layoutParams2);
        if (this.h2 || this.i2[0] != null) {
            f = 4.0f;
            f2 = 9.0f;
            if (this.b2) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.p1 = frameLayout2;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.s1 = frameLayout3;
                frameLayout2.addView(frameLayout3, eff.d(-1, -1.0f, v28.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, eff.e(-1, -1, v28.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                slf.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new dva(this, (byte) 4));
                q4b q4bVar = new q4b(context);
                this.t1 = q4bVar;
                q4bVar.setTextSize(15);
                f8c.W(q4bVar, d7c.Cl, this.K0);
                q4bVar.setEllipsizeByGradient(true);
                R0();
                linearLayout3.addView(q4bVar, eff.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                f8c.X(textView, d7c.A6, this.K0);
                textView.setText(uo6.M0(2131751690, null).toUpperCase());
                textView.setPadding(cn.M(9.0f), 0, cn.M(9.0f), 0);
                textView.setTypeface(cn.o());
                textView.setGravity(17);
                int i11 = d7c.c6;
                k3a W = d7c.W(d7c.u0(i11, this.K0), 4, 4);
                b8c M3 = f8c.M(i11);
                z6c z6cVar2 = this.K0;
                textView.setBackground(W);
                kvaVar = kvaVar3;
                f8c.j(textView, W, null, M3, z6cVar2);
                linearLayout3.addView(textView, eff.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new dva(this, (byte) 5));
                slf.a(textView);
                this.b.addView(frameLayout2, eff.e(-1, 58, 83));
                ArrayList arrayList2 = this.H1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((qh7) this.H1.get(0)).k != null && ((qh7) this.H1.get(0)).k.forwards > 0) {
                    final qh7 qh7Var3 = (qh7) this.H1.get(0);
                    if (fh2.N(cq7.w1(this.a).O0(Long.valueOf(-qh7.E0(qh7Var3.k)))) && !qh7.x3(qh7Var3.k)) {
                        final byte b9 = 0;
                        linearLayout = hd9.j(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: jva
                            public final /* synthetic */ jwa b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b10 = b9;
                                qh7 qh7Var4 = qh7Var3;
                                jwa jwaVar = this.b;
                                switch (b10) {
                                    case 0:
                                        e eVar = jwaVar.Z1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.T();
                                        }
                                        if (eVar != null) {
                                            jwaVar.dismiss();
                                            eVar.presentFragment(new bk7(qh7Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = jwaVar.Z1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.T();
                                        }
                                        if (eVar2 != null) {
                                            jwaVar.dismiss();
                                            eVar2.presentFragment(new bk7(qh7Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(cn.M(8.0f), cn.M(4.0f), cn.M(8.0f), cn.M(4.0f));
                        k3a W2 = d7c.W(d7c.u0(i11, this.K0), 6, 6);
                        b8c M4 = f8c.M(i11);
                        z6c z6cVar3 = this.K0;
                        linearLayout.setBackground(W2);
                        f8c.j(linearLayout, W2, null, M4, z6cVar3);
                        slf.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = d7c.El;
                        f8c.s(imageView, i12, this.K0, PorterDuff.Mode.SRC_IN);
                        linearLayout.addView(imageView, eff.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        f8c.X(textView2, i12, this.K0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(uo6.E(qh7Var3.k.forwards, ','));
                        linearLayout.addView(textView2, eff.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, eff.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, eff.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                linearLayout = null;
                i2 = 11;
                linearLayout2.addView(linearLayout3, eff.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                kvaVar = kvaVar3;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.p1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.s1 = frameLayout5;
                frameLayout4.addView(frameLayout5, eff.d(-1, -1.0f, v28.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = d7c.c6;
                k3a W3 = d7c.W(d7c.u0(i13, this.K0), 20, 20);
                b8c M5 = f8c.M(i13);
                z6c z6cVar4 = this.K0;
                textView3.setBackground(W3);
                f8c.j(textView3, W3, null, M5, z6cVar4);
                f8c.X(textView3, this.b2 ? d7c.Yg : d7c.h5, this.K0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
                textView3.setTypeface(cn.o());
                textView3.setGravity(17);
                if (!this.b2 || this.i2[1] == null) {
                    textView3.setText(uo6.M0(2131751685, null).toUpperCase());
                } else {
                    textView3.setText(uo6.M0(2131742832, null).toUpperCase());
                }
                textView3.setOnClickListener(new dva(this, (byte) 6));
                frameLayout5.addView(textView3, eff.e(-1, -1, v28.D1));
                this.b.addView(frameLayout4, eff.e(-1, 58, 87));
                ArrayList arrayList3 = this.H1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((qh7) this.H1.get(0)).k != null && ((qh7) this.H1.get(0)).k.forwards > 0) {
                    final qh7 qh7Var4 = (qh7) this.H1.get(0);
                    if (fh2.N(cq7.w1(this.a).O0(Long.valueOf(-qh7.E0(qh7Var4.k)))) && !qh7.x3(qh7Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.w1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        k3a W4 = d7c.W(d7c.u0(this.b2 ? d7c.Ng : i13, this.K0), 20, 20);
                        b8c M6 = f8c.M(this.b2 ? d7c.Ng : i13);
                        z6c z6cVar5 = this.K0;
                        linearLayout4.setBackground(W4);
                        f8c.j(linearLayout4, W4, null, M6, z6cVar5);
                        frameLayout5.addView(linearLayout4, eff.e(-2, -1, 21));
                        final byte b10 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: jva
                            public final /* synthetic */ jwa b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b102 = b10;
                                qh7 qh7Var42 = qh7Var4;
                                jwa jwaVar = this.b;
                                switch (b102) {
                                    case 0:
                                        e eVar = jwaVar.Z1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.T();
                                        }
                                        if (eVar != null) {
                                            jwaVar.dismiss();
                                            eVar.presentFragment(new bk7(qh7Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = jwaVar.Z1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.T();
                                        }
                                        if (eVar2 != null) {
                                            jwaVar.dismiss();
                                            eVar2.presentFragment(new bk7(qh7Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        f8c.s(imageView2, this.b2 ? d7c.Yg : d7c.h5, this.K0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, eff.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(qh7Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        f8c.X(textView4, this.b2 ? d7c.Yg : d7c.h5, this.K0);
                        textView4.setGravity(16);
                        textView4.setTypeface(cn.o());
                        linearLayout4.addView(textView4, eff.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.M1[1].setAlpha(0.0f);
            kvaVar = kvaVar3;
            f = 4.0f;
            f2 = 9.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.u1 = frameLayout6;
        this.b.addView(frameLayout6, eff.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.s1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.v1 = frameLayout7;
        this.b.addView(frameLayout7, eff.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        nva nvaVar = new nva(this, context, (byte) 0);
        this.l1 = nvaVar;
        nvaVar.setWillNotDraw(false);
        nvaVar.setAlpha(0.0f);
        nvaVar.setVisibility(4);
        this.b.addView(nvaVar, eff.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        nvaVar.setOnTouchListener(new v72((byte) 20));
        yz0 yz0Var = this.c;
        boolean z6 = cn.B(d7c.u0(d7c.b5, this.K0)) > 0.721f;
        this.R2 = z6;
        cn.n3(yz0Var, z6);
        ova ovaVar = new ova(this, context, vvaVar, this.K0);
        this.m1 = ovaVar;
        ovaVar.N = true;
        if (this.b2) {
            r04 editText = ovaVar.getEditText();
            int i14 = d7c.Wg;
            editText.setTextColor(d7c.u0(i14, this.K0));
            ovaVar.getEditText().setCursorColor(d7c.u0(i14, this.K0));
        }
        ovaVar.setHint(uo6.M0(2131745018, null));
        ovaVar.v();
        ovaVar.setPadding(0, 0, cn.M(84.0f), 0);
        nvaVar.addView(ovaVar, eff.e(-1, -2, 51));
        nvaVar.setClipChildren(false);
        nvaVar.setClipToPadding(false);
        ovaVar.setClipChildren(false);
        ovaVar.getEditText().addTextChangedListener(new pva(this, (byte) 0));
        nva nvaVar2 = new nva(this, context, (byte) 1);
        this.o1 = nvaVar2;
        nvaVar2.setFocusable(true);
        nvaVar2.setFocusableInTouchMode(true);
        nvaVar2.setVisibility(4);
        nvaVar2.setScaleX(0.2f);
        nvaVar2.setScaleY(0.2f);
        nvaVar2.setAlpha(0.0f);
        this.b.addView(nvaVar2, eff.e(v28.u1, 50, 85));
        oo3 oo3Var = new oo3(this, context, this.K0);
        this.n1 = oo3Var;
        int M7 = cn.M(52.0f);
        int M8 = cn.M(38.0f);
        oo3Var.O = M7;
        oo3Var.P = M8;
        float M9 = cn.M(1.0f);
        float M10 = cn.M(6.0f);
        oo3Var.S = M9;
        oo3Var.T = M10;
        oo3Var.w0 = true;
        nvaVar2.addView(oo3Var, eff.g());
        oo3Var.setOnClickListener(new dva(this, (byte) 0));
        oo3Var.setOnLongClickListener(new av(this, (byte) 17));
        this.d2.setTextSize(cn.M(12.0f));
        this.d2.setTypeface(cn.o());
        if (num != null) {
            this.V1 = num.intValue();
            FrameLayout frameLayout8 = new FrameLayout(context);
            this.W1 = frameLayout8;
            LinearLayout linearLayout5 = new LinearLayout(context);
            this.X1 = linearLayout5;
            linearLayout5.setPadding(cn.M(12.0f), cn.M(f), cn.M(12.0f), cn.M(f));
            linearLayout5.setClipToPadding(false);
            linearLayout5.setOrientation(0);
            int i15 = d7c.c6;
            k3a W5 = d7c.W(d7c.u0(i15, this.K0), 6, 6);
            b8c M11 = f8c.M(i15);
            z6c z6cVar6 = this.K0;
            linearLayout5.setBackground(W5);
            f8c.j(linearLayout5, W5, null, M11, z6cVar6);
            dl2 dl2Var = new dl2(24, this.K0, context);
            this.Y1 = dl2Var;
            dl2Var.b(d7c.b7, d7c.d7, d7c.e7);
            dl2Var.setDrawUnchecked(true);
            dl2Var.a(false, false);
            dl2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(dl2Var, eff.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            f8c.X(textView5, i8, this.K0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(uo6.Z(2131743027, cn.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, eff.t(-2, -2, 16, 9, 0, 0, 0));
            slf.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new dva(this, (byte) 1));
            frameLayout8.addView(linearLayout5, eff.e(-2, -2, 17));
            if (this.p1 == null) {
                View view2 = new View(context);
                f8c.h(d7c.X6, this.K0, view2);
                frameLayout8.addView(view2, eff.a(-1.0f, this.b2 ? 0.66f : 1.0f / cn.p, 55));
            }
            this.b.addView(frameLayout8, eff.e(-1, 58, 83));
            if (this.p1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        qo0 qo0Var = new qo0(this.M2.b(a79Var, null));
        this.P2 = qo0Var;
        if (xwa.f()) {
            ml6.e(262144);
        }
        qo0Var.b(cn.M(72.0f), true);
        ho0 b11 = this.L2.b(this.x2, che.f(this.K0));
        this.O2 = b11;
        b11.X = true;
        b11.t(cn.M(29.0f), cn.M(29.0f), 0.0f, 0.0f);
        b11.v(cn.M(32.0f));
        b11.V.g = 0.4f;
        b11.o();
        ho0 b12 = this.K2.b(nvaVar, che.f(this.K0));
        this.Q2 = b12;
        b12.s(cn.M(22.0f));
        b12.r(cn.M(f2));
        nvaVar.setPadding(cn.M(f2), cn.M(7.0f), cn.M(f2), cn.M(7.0f));
        FrameLayout frameLayout9 = this.s1;
        if (frameLayout9 != null) {
            ho0 b13 = this.K2.b(frameLayout9, che.f(this.K0));
            b13.r(cn.M(f2));
            b13.s(cn.M(22.0f));
            this.s1.setBackground(b13);
            this.s1.setPadding(cn.M(f2), cn.M(f2), cn.M(f2), cn.M(f2));
        }
        FrameLayout frameLayout10 = this.W1;
        if (frameLayout10 != null) {
            ho0 b14 = this.K2.b(frameLayout10, che.f(this.K0));
            b14.r(cn.M(f2));
            b14.s(cn.M(22.0f));
            this.W1.setBackground(b14);
            this.W1.setPadding(cn.M(f2), cn.M(f2), cn.M(f2), cn.M(f2));
        }
        S0(0);
        eq3.F4(k5.a(this.a));
        if (cwaVar.d.isEmpty()) {
            v28.f(this.a).b(this, v28.r);
        }
        int i16 = this.a;
        byte b15 = 0;
        qs7.a0(i16).a.b(new cv(i16, (int) b15, (Object) new qva(this), (byte) 6));
        i57.e0(this.a).Q0(true);
        this.Y0.i(this.b);
        this.Y0.a = new eva(this, b15);
        cn.U3(1.0f, kvaVar2, true, false);
        cn.U3(1.0f, kvaVar, false, false);
        yz0 yz0Var2 = this.c;
        eva evaVar = new eva(this, (byte) 1);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(yz0Var2, evaVar);
    }

    public static jwa C0(Context context, qh7 qh7Var, String str, boolean z, String str2) {
        return new jwa(context, qh7Var != null ? jz6.s(qh7Var) : null, str, null, z, str2, null, false);
    }

    public static void M0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, z6c z6cVar) {
        int u0 = d7c.u0(i, z6cVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            f8c.R(childAt, d7c.W(u0, i4, i3), null, f8c.M(i), z6cVar);
            i2++;
        }
    }

    @Override // h01
    public final boolean A() {
        return false;
    }

    public final void A0() {
        TLRPC.Dialog dialog = this.w2;
        if (dialog != null) {
            View view = null;
            this.w2 = null;
            byte b = 0;
            for (int i = 0; i < F0().getChildCount(); i++) {
                View childAt = F0().getChildAt(i);
                if ((childAt instanceof mwa) && ((mwa) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            h8b h8bVar = this.v2;
            if (h8bVar != null) {
                h8bVar.d();
            }
            F0().setVisibility(0);
            mz4 mz4Var = this.s2;
            mz4Var.setVisibility(0);
            n7 n7Var = mz4Var.r;
            if (this.F2 || this.G2) {
                this.x2.L.v = true;
                n7Var.requestFocus();
                cn.I3(n7Var);
            }
            int[] iArr = new int[2];
            h8b h8bVar2 = new h8b(new rt4(1000.0f));
            i8b i8bVar = new i8b(0.0f);
            wx1 wx1Var = this.Z1;
            i8bVar.b((wx1Var == null || !wx1Var.b) ? 800.0f : 10.0f);
            i8bVar.a(1.0f);
            h8bVar2.m = i8bVar;
            this.v2 = h8bVar2;
            h8bVar2.b(new cva(this, (mwa) view, iArr, b));
            this.v2.a(new cz0(this, (byte) 11));
            this.v2.h();
        }
    }

    public final void B0() {
        boolean z = false;
        if (this.e2 == null && this.i2[0] == null) {
            return;
        }
        try {
            ((ClipboardManager) org.telegram.messenger.a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", E0()));
            zva zvaVar = this.m2;
            if ((zvaVar == null || !zvaVar.p0()) && (this.a2 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.e2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.a2).I0(new pd4((byte) 7, z));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // h01
    public void D() {
        super.D();
        ova ovaVar = this.m1;
        if (ovaVar != null) {
            ovaVar.q();
        }
    }

    public final int D0() {
        kva kvaVar = this.z1;
        if (kvaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = kvaVar.getChildAt(0);
        en9 en9Var = (en9) kvaVar.J(childAt);
        if (en9Var == null) {
            return -1000;
        }
        int paddingTop = kvaVar.getPaddingTop();
        if (en9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String E0() {
        String str;
        String[] strArr = this.i2;
        xva xvaVar = this.Q1;
        if (xvaVar != null) {
            str = strArr[xvaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.e2;
            String str2 = tL_exportedMessageLink != null ? tL_exportedMessageLink.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        dl2 dl2Var = this.Y1;
        if (dl2Var != null && dl2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", cn.o0(this.V1)).build().toString();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    public final un9 F0() {
        return (this.F2 || this.G2) ? this.A1 : this.z1;
    }

    public final void G0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        un9 un9Var = this.y1;
        un9Var.setPivotX(width);
        un9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        un9Var.setScaleX(f3);
        un9Var.setScaleY(f3);
        un9Var.setAlpha(f);
        un9 F0 = F0();
        F0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        F0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        F0.setScaleX(f4);
        F0.setScaleY(f4);
        float f5 = 1.0f - f;
        F0.setAlpha(f5);
        mz4 mz4Var = this.s2;
        mz4Var.setPivotX(mz4Var.getWidth() / 2.0f);
        mz4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        mz4Var.setScaleX(f6);
        mz4Var.setScaleY(f6);
        mz4Var.setAlpha(f5);
        a aVar = this.t2;
        aVar.getBackButton().setTranslationX((-cn.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(cn.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(cn.M(16.0f) * f5);
        aVar.setAlpha(f);
        un9Var.getLocationInWindow(iArr);
        float interpolation = k93.g.getInterpolation(f);
        for (int i = 0; i < F0.getChildCount(); i++) {
            View childAt = F0.getChildAt(i);
            if (childAt instanceof mwa) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < un9Var.getChildCount(); i2++) {
            View childAt2 = un9Var.getChildAt(i2);
            if (childAt2 instanceof twa) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((un9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
            }
        }
        this.b.requestLayout();
        F0.invalidate();
    }

    public final void J0(boolean z) {
        byte b = 0;
        View[] viewArr = this.M1;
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
        AnimatorSet[] animatorSetArr = this.N1;
        AnimatorSet animatorSet = animatorSetArr[0];
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSetArr[0] = animatorSet2;
        animatorSet2.playTogether(ObjectAnimator.ofFloat(viewArr[0], (Property<View, Float>) View.ALPHA, z ? 1.0f : 0.0f));
        animatorSetArr[0].setDuration(150L);
        animatorSetArr[0].addListener(new tva(this, z, b));
        animatorSetArr[0].start();
    }

    public final void K0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList m;
        fwa fwaVar;
        if (dialog instanceof bwa) {
            I0(view);
            return;
        }
        if (((view instanceof mwa) && ((mwa) view).J) || ((view instanceof ub9) && ((ub9) view).r0)) {
            O0(dialog.id, view);
            return;
        }
        un9 un9Var = this.y1;
        if (un9Var.getVisibility() != 8 || (activity = this.a2) == null) {
            return;
        }
        boolean y = im3.y(dialog.id);
        byte b = this.J1;
        if (y) {
            TLRPC.Chat O0 = cq7.w1(this.a).O0(Long.valueOf(-dialog.id));
            if (fh2.T(O0) && !O0.megagroup) {
                TLRPC.Chat O02 = cq7.w1(this.a).O0(Long.valueOf(-dialog.id));
                if ((!fh2.n(O02) && !O02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = uo6.M0(2131745152, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    if (b == 3) {
                        if (fh2.P(10, O0)) {
                            efVar.X = uo6.M0(2131751007, null);
                        } else {
                            efVar.X = uo6.M0(2131751008, null);
                        }
                    } else if (b != 2) {
                        efVar.X = uo6.M0(2131752376, null);
                    } else if (this.h2) {
                        efVar.X = uo6.M0(2131746151, null);
                    } else if (fh2.P(10, O0)) {
                        efVar.X = uo6.M0(2131751015, null);
                    } else {
                        efVar.X = uo6.M0(2131751016, null);
                    }
                    k09.z(null, 2131747396, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (im3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M02 = uo6.M0(2131745152, null);
            ef efVar2 = alertDialog$Builder2.a;
            efVar2.V = M02;
            if (b == 3) {
                efVar2.X = uo6.M0(2131743537, null);
            } else if (b != 0) {
                efVar2.X = uo6.M0(2131746740, null);
            } else {
                efVar2.X = uo6.M0(2131748746, null);
            }
            k09.z(null, 2131747396, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        jv6 jv6Var = this.O1;
        if (jv6Var.h(j) >= 0) {
            jv6Var.l(dialog.id);
            this.P1.remove(dialog);
            if (view instanceof ub9) {
                ((ub9) view).u(false, true);
            } else if (view instanceof mwa) {
                ((mwa) view).b(false, true);
            }
            S0(1);
        } else {
            TLRPC.User b2 = cq7.w1(this.a).b2(Long.valueOf(dialog.id));
            TLRPC.Chat O03 = cq7.w1(this.a).O0(Long.valueOf(-dialog.id));
            if ((lvc.w(b2) && (((m = cq7.w1(this.a).m4.m(-b2.id)) != null && !m.isEmpty()) || !cq7.w1(this.a).m4.f(-b2.id))) || (im3.y(dialog.id) && (fh2.c0(O03) || (fh2.p0(O03) && fh2.A(this.a, O03, 24))))) {
                this.w2 = dialog;
                this.C1.g1(0, this.j2 - un9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                rva rvaVar = new rva(this, dialog, atomicReference, view);
                atomicReference.set(new r59((Object) this, (Object) atomicReference, (Object) rvaVar, (Object) dialog, (byte) 25));
                v28 f = v28.f(this.a);
                int i = v28.z5;
                f.a(rvaVar, i);
                ArrayList m2 = cq7.w1(this.a).m4.m(-dialog.id);
                int i2 = this.a;
                if (m2 != null) {
                    rvaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    cq7.w1(i2).m4.p(-dialog.id);
                    cn.h3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            jv6Var.k(dialog.id, dialog);
            if (view instanceof ub9) {
                ((ub9) view).u(true, true);
            } else if (view instanceof mwa) {
                ((mwa) view).b(true, true);
            }
            S0(2);
            long j2 = yuc.h(this.a).n;
            if (this.F2) {
                cwa cwaVar = this.E1;
                jv6 jv6Var2 = cwaVar.e;
                ArrayList arrayList = cwaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) jv6Var2.f(dialog.id);
                if (dialog2 == null) {
                    cwaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                cwaVar.f();
                this.u2 = false;
                mz4 mz4Var = this.s2;
                mz4Var.r.setText("");
                z0(false);
                cn.x1(mz4Var.r);
            }
        }
        gwa gwaVar = this.G1;
        if (gwaVar == null || (fwaVar = gwaVar.L) == null) {
            return;
        }
        fwaVar.m(0, fwaVar.b());
    }

    @Override // h01
    public final int L() {
        return this.b.getMeasuredHeight() - this.R1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v32 */
    public final void L0(final boolean z) {
        int i;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            jv6 jv6Var = this.O1;
            int m = jv6Var.m();
            nva nvaVar = this.l1;
            ova ovaVar = this.m1;
            if (i3 >= m) {
                Editable text = ovaVar.getText();
                y04 y04Var = ovaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Z = i57.e0(this.a).Z(charSequenceArr, true, true);
                dl2 dl2Var = this.Y1;
                int i4 = (dl2Var == null || !dl2Var.a.q) ? -1 : this.V1;
                ArrayList arrayList = new ArrayList();
                if (this.H1 != null) {
                    i = 0;
                    while (i2 < jv6Var.m()) {
                        long j = jv6Var.j(i2);
                        long Q1 = cq7.w1(this.a).Q1(j);
                        if (Q1 <= 0) {
                            Q1 = im3.j(cq7.w1(this.a).T2(j));
                        }
                        if (nvaVar.getTag() != null && y04Var.length() > 0 && Q1 > 0) {
                            i++;
                        }
                        if (Q1 > 0) {
                            i++;
                        }
                        if (Q1 > 0 && !arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                        }
                        i2++;
                    }
                } else {
                    xva xvaVar = this.Q1;
                    ?? r9 = xvaVar != null ? xvaVar.e : 0;
                    if (this.z2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < jv6Var.m()) {
                            long j2 = jv6Var.j(i5);
                            long Q12 = cq7.w1(this.a).Q1(j2);
                            if (Q12 <= 0) {
                                Q12 = im3.j(cq7.w1(this.a).T2(j2));
                            }
                            int i7 = i2;
                            if (this.z2 != null && nvaVar.getTag() != null && y04Var.length() > 0 && charSequenceArr[i7] != null && Q12 > 0) {
                                i6++;
                            }
                            if (Q12 > 0) {
                                i6++;
                            }
                            if (Q12 > 0 && !arrayList.contains(Long.valueOf(j2))) {
                                arrayList.add(Long.valueOf(j2));
                            }
                            i5++;
                            i2 = i7;
                        }
                        i = i6;
                    } else {
                        int i8 = 0;
                        if (this.I1[r9] != null) {
                            for (int i9 = 0; i9 < jv6Var.m(); i9++) {
                                long j3 = jv6Var.j(i9);
                                long Q13 = cq7.w1(this.a).Q1(j3);
                                if (Q13 <= 0) {
                                    Q13 = im3.j(cq7.w1(this.a).T2(j3));
                                }
                                if (nvaVar.getTag() != null && y04Var.length() > 0 && Q13 > 0) {
                                    i8++;
                                }
                                if (Q13 > 0) {
                                    i8++;
                                }
                                if (Q13 > 0 && !arrayList.contains(Long.valueOf(j3))) {
                                    arrayList.add(Long.valueOf(j3));
                                }
                            }
                        }
                        i = i8;
                    }
                }
                final int i10 = i4;
                el.Z(this.a, arrayList, i, new cxc() { // from class: iva
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [z6c] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // cxc
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        qh7 qh7Var;
                        ova ovaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        qh7 qh7Var2;
                        cpa b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        qh7 qh7Var3;
                        qh7 qh7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        jwa jwaVar = jwa.this;
                        String[] strArr2 = jwaVar.I1;
                        nva nvaVar2 = jwaVar.l1;
                        ova ovaVar3 = jwaVar.m1;
                        HashMap hashMap3 = jwaVar.P1;
                        Long l3 = 0L;
                        jv6 jv6Var2 = jwaVar.O1;
                        ArrayList arrayList4 = jwaVar.H1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Z;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= jv6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = jv6Var2.j(i15);
                                boolean F2 = cq7.w1(jwaVar.a).F2(j7);
                                nva nvaVar3 = nvaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(jv6Var2.f(j7));
                                if (tL_forumTopic2 == null || !F2) {
                                    i14 = i15;
                                    z5 = F2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = F2;
                                    j6 = im3.n(tL_forumTopic2.from_id);
                                }
                                if (tL_forumTopic2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    qh7Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    qh7Var3 = new qh7(jwaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (qh7Var3 != null) {
                                    qh7Var3.p = true;
                                }
                                if (nvaVar3.getTag() == null || ovaVar3.a.length() <= 0) {
                                    qh7Var4 = qh7Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    qh7Var4 = qh7Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    cpa b2 = cpa.b(charSequence == null ? null : charSequence.toString(), j7, qh7Var4, qh7Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.S = l5 == null ? 0L : l5.longValue();
                                    b2.T = j6;
                                    epa.B(jwaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = epa.B(jwaVar.a).p0(jwaVar.H1, j7, !jwaVar.C2, false, z10, 0, 0, qh7Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (jv6Var2.m() == 1) {
                                    el.q0(p0, r11, jwaVar.Z1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                nvaVar2 = nvaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) jv6Var2.f(longValue2);
                                jv6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!jv6Var2.i()) {
                                jwaVar.H0(jv6Var2, arrayList2.size(), jv6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(jv6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            xva xvaVar2 = jwaVar.Q1;
                            ?? r12 = xvaVar2 != null ? xvaVar2.e : 0;
                            if (jwaVar.z2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < jv6Var2.m()) {
                                    long j8 = jv6Var2.j(i17);
                                    boolean F22 = cq7.w1(jwaVar.a).F2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(jv6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !F22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = im3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || F22) {
                                        i13 = i17;
                                        l = l6;
                                        qh7Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        qh7Var2 = new qh7(jwaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (jwaVar.z2 != null) {
                                        if (nvaVar2.getTag() != null && ovaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            qh7 qh7Var5 = qh7Var2;
                                            qh7Var2 = qh7Var5;
                                            epa.B(jwaVar.a).q0(cpa.b(charSequenceArr3[0].toString(), j8, null, qh7Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = cpa.b(null, j8, qh7Var2, qh7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = jwaVar.z2;
                                    } else if (nvaVar2.getTag() == null || ovaVar3.a.length() <= 0) {
                                        b = cpa.b(strArr[r12], j8, qh7Var2, qh7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = cpa.b(charSequence2 == null ? null : charSequence2.toString(), j8, qh7Var2, qh7Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.S = l == null ? 0L : l.longValue();
                                    b.T = j5;
                                    epa.B(jwaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < jv6Var2.m()) {
                                    long j9 = jv6Var2.j(i18);
                                    boolean F23 = cq7.w1(jwaVar.a).F2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(jv6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !F23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = im3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || F23) {
                                        z3 = z14;
                                        c = 0;
                                        qh7Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        qh7Var = new qh7(jwaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (nvaVar2.getTag() == null || ovaVar3.a.length() <= 0) {
                                        ovaVar2 = ovaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        cpa b3 = cpa.b(charSequence3 == null ? null : charSequence3.toString(), j9, qh7Var, qh7Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            ovaVar2 = ovaVar3;
                                            longValue = 0;
                                        } else {
                                            ovaVar2 = ovaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.S = longValue;
                                        b3.T = j4;
                                        epa.B(jwaVar.a).q0(b3);
                                    }
                                    qh7 qh7Var6 = qh7Var;
                                    cpa b4 = cpa.b(strArr2[r12], j9, qh7Var6, qh7Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.S = l7 == null ? 0L : l7.longValue();
                                    b4.T = j4;
                                    epa.B(jwaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    ovaVar3 = ovaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                jwaVar.H0(jv6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(jv6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            jwaVar.H0(jv6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(jv6Var2.n(i11)), !z2);
                        }
                        zva zvaVar = jwaVar.m2;
                        if (zvaVar != null) {
                            zvaVar.J();
                        }
                        jwaVar.dismiss();
                    }
                });
                return;
            }
            if (el.h(getContext(), this.a, jv6Var.j(i3), nvaVar.getTag() != null && ovaVar.a.length() > 0)) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void N0(boolean z) {
        nva nvaVar = this.l1;
        byte b = 1;
        if (z == (nvaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        nvaVar.setTag(z ? 1 : null);
        ova ovaVar = this.m1;
        if (ovaVar.getEditText().isFocused()) {
            cn.x1(ovaVar.getEditText());
        }
        ovaVar.m(true);
        FrameLayout frameLayout = this.W1;
        nva nvaVar2 = this.o1;
        FrameLayout frameLayout2 = this.p1;
        if (z) {
            nvaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            nvaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = b3d.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.w1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = b3d.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.x1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(nvaVar, (Property<nva, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(nvaVar2, (Property<nva, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(nvaVar2, (Property<nva, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(nvaVar2, (Property<nva, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout2 == null || frameLayout2.getVisibility() != 0) {
            arrayList.add(ObjectAnimator.ofFloat(this.M1[1], (Property<View, Float>) property, z ? 1.0f : 0.0f));
        }
        FrameLayout frameLayout3 = this.s1;
        if (frameLayout3 != null) {
            Property property2 = View.TRANSLATION_Y;
            if (this.b2 && z) {
                f = cn.M(this.X1 != null ? 5.0f : 16.0f);
            }
            arrayList.add(ObjectAnimator.ofFloat(frameLayout3, (Property<FrameLayout, Float>) property2, f));
        }
        this.x1.playTogether(arrayList);
        this.x1.setInterpolator(new DecelerateInterpolator());
        this.x1.setDuration(180L);
        this.x1.addListener(new tva(this, z, b));
        this.x1.start();
    }

    public final void O0(long j, View view) {
        int i = -this.B2;
        this.B2 = i;
        cn.E3(i, view, null);
        sz0.H.a();
        String r = j >= 0 ? lvc.r(cq7.w1(this.a).b2(Long.valueOf(j))) : "";
        boolean S3 = cq7.w1(this.a).S3();
        z6c z6cVar = this.K0;
        byte b = 1;
        FrameLayout frameLayout = this.u1;
        (S3 ? new b61(frameLayout, z6cVar).Q(R.raw.star_premium_2, 36, cn.W2(uo6.a0(null, null, 2131743209, r))) : new b61(frameLayout, z6cVar).K(R.raw.star_premium_2, cn.W2(uo6.a0(null, null, 2131743209, r)), uo6.M0(2131743208, null), new fva(this, b))).j();
    }

    public final void P0() {
        kb kbVar;
        nva nvaVar = this.l1;
        if (nvaVar == null) {
            return;
        }
        ova ovaVar = this.m1;
        if (ovaVar == null || !ovaVar.o()) {
            vva vvaVar = this.x2;
            if (vvaVar != null && (kbVar = vvaVar.L) != null && !kbVar.f) {
                Typeface typeface = cn.a;
            }
        } else {
            ovaVar.getEmojiPaddingShown();
        }
        float f = 0.0f;
        FrameLayout frameLayout = this.W1;
        if (frameLayout != null) {
            frameLayout.setTranslationY(-0.0f);
            f = 0.0f + cn.M(48.0f);
        }
        FrameLayout frameLayout2 = this.p1;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY(-f);
        }
        float f2 = -f;
        nvaVar.setTranslationY(f2);
        this.o1.setTranslationY(f2);
    }

    public final void Q0() {
        if (this.l2) {
            return;
        }
        boolean z = this.F2;
        kva kvaVar = this.z1;
        kva kvaVar2 = this.A1;
        kva kvaVar3 = z ? kvaVar2 : kvaVar;
        if (kvaVar3.getChildCount() > 0) {
            View childAt = kvaVar3.getChildAt(0);
            for (int i = 0; i < kvaVar3.getChildCount(); i++) {
                if (kvaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = kvaVar3.getChildAt(i);
                }
            }
            en9 en9Var = (en9) kvaVar3.J(childAt);
            int top = childAt.getTop() - cn.M(8.0f);
            int i2 = (top <= 0 || en9Var == null || en9Var.b() != 0) ? 0 : top;
            if (top < 0 || en9Var == null || en9Var.b() != 0) {
                this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                J0(true);
                top = i2;
            } else {
                this.E2 = childAt.getTop();
                J0(false);
            }
            un9 un9Var = this.y1;
            if (un9Var.getVisibility() == 0) {
                if (un9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = un9Var.getChildAt(0);
                for (int i3 = 0; i3 < un9Var.getChildCount(); i3++) {
                    if (un9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = un9Var.getChildAt(i3);
                    }
                }
                en9 en9Var2 = (en9) un9Var.J(childAt2);
                int top2 = childAt2.getTop() - cn.M(8.0f);
                int i4 = (top2 <= 0 || en9Var2 == null || en9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || en9Var2 == null || en9Var2.b() != 0) {
                    this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    J0(true);
                    top2 = i4;
                } else {
                    this.E2 = childAt2.getTop();
                    J0(false);
                }
                top = cn.Y1(un9Var.getAlpha(), top, top2);
            }
            int i5 = this.j2;
            if (i5 != top) {
                this.k2 = i5;
                float f = top;
                int i6 = (int) (this.n2 + f);
                this.j2 = i6;
                kvaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.n2 + f);
                this.j2 = i7;
                kvaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.n2);
                this.j2 = i8;
                un9Var.setTopGlowOffset(i8);
                this.k1.setTranslationY(this.j2 + this.n2);
                this.K1.setTranslationY(this.j2 + this.n2);
                this.b.invalidate();
            }
        }
    }

    public final void R0() {
        q4b q4bVar = this.t1;
        if (q4bVar != null) {
            String E0 = E0();
            if (E0.startsWith("https://")) {
                E0 = E0.substring(8);
            } else if (E0.startsWith("http://")) {
                E0 = E0.substring(7);
            }
            q4bVar.l(E0, false);
        }
    }

    public final void S0(int i) {
        jv6 jv6Var = this.O1;
        if (jv6Var.m() == 0) {
            N0(false);
            return;
        }
        ArrayList arrayList = this.H1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.l1.getTag();
        ova ovaVar = this.m1;
        if (tag != null && ovaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < jv6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) jv6Var.n(i2)).id;
            long Q1 = cq7.w1(this.a).Q1(j2);
            if (Q1 <= 0) {
                Q1 = im3.j(cq7.w1(this.a).T2(j2));
            }
            j += Q1;
        }
        int max = Math.max(1, jv6Var.m());
        boolean z = i != 0;
        oo3 oo3Var = this.n1;
        oo3Var.g(max, z);
        oo3Var.i(size, j, i != 0);
        N0(true);
        ovaVar.setPadding(0, 0, Math.max(cn.M(84.0f), oo3Var.l()), 0);
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.r;
        if (i == i3) {
            cwa cwaVar = this.E1;
            if (cwaVar != null) {
                cwaVar.E();
            }
            v28.f(this.a).n(this, i3);
        }
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        ova ovaVar = this.m1;
        if (ovaVar != null) {
            cn.x1(ovaVar.getEditText());
        }
        this.S1 = false;
        super.dismiss();
        v28.f(this.a).n(this, v28.r);
    }

    @Override // h01
    public final void l0() {
        try {
            super.l0();
            fb5 fb5Var = this.J2;
            if (fb5Var != null) {
                fb5Var.a(d7c.u0(d7c.X5, this.K0));
            }
            yz0 yz0Var = this.c;
            if (yz0Var != null) {
                boolean z = cn.B(d7c.u0(d7c.b5, this.K0)) > 0.721f;
                if (z != this.R2) {
                    this.R2 = z;
                    cn.n3(yz0Var, z);
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // h01, android.app.Dialog
    public final void onBackPressed() {
        if (this.w2 != null) {
            A0();
            return;
        }
        ova ovaVar = this.m1;
        if (ovaVar == null || !ovaVar.e) {
            super.onBackPressed();
        } else {
            ovaVar.m(true);
        }
    }

    public final void z0(boolean z) {
        mz4 mz4Var = this.s2;
        n7 n7Var = mz4Var.r;
        n7 n7Var2 = mz4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        kva kvaVar = this.z1;
        kva kvaVar2 = this.A1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && n7Var2.hasFocus()) || this.G2)) {
            this.u2 = true;
            if (this.w2 == null) {
                cn.X3(kvaVar, false, 0.98f, true, true);
                cn.V3(kvaVar2, true);
            }
        } else {
            if (this.w2 == null) {
                cn.X3(kvaVar, true, 0.98f, true, true);
                cn.V3(kvaVar2, false);
            }
            z2 = false;
        }
        if (this.F2 != z2 || z) {
            this.F2 = z2;
            gwa gwaVar = this.G1;
            gwaVar.f();
            this.E1.f();
            boolean z3 = this.F2;
            int i = this.E2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((bi6) kvaVar2.getLayoutManager()).g1(0, -kvaVar2.getPaddingTop());
                } else {
                    ((bi6) kvaVar2.getLayoutManager()).g1(0, this.E2 - kvaVar2.getPaddingTop());
                }
                gwaVar.E(n7Var2.getText().toString());
                return;
            }
            wh5 wh5Var = this.B1;
            if (i == Integer.MAX_VALUE) {
                wh5Var.g1(0, 0);
            } else {
                wh5Var.g1(0, 0);
            }
        }
    }

    public void I0(View view) {
    }

    public void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public jwa(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public jwa(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, z6c z6cVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, z6cVar);
    }
}
