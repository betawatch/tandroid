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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class jxa extends i01 implements f38 {
    public static final /* synthetic */ int S2 = 0;
    public final kwa A1;
    public b36 A2;
    public final ai5 B1;
    public int B2;
    public final ai5 C1;
    public boolean C2;
    public final lm4 D1;
    public o8 D2;
    public final cxa E1;
    public int E2;
    public final hxa F1;
    public boolean F2;
    public final gxa G1;
    public boolean G2;
    public final ArrayList H1;
    public int H2;
    public final String[] I1;
    public final qx3 I2;
    public final byte J1;
    public final hb5 J2;
    public final omb K1;
    public final ko0 K2;
    public final Drawable L1;
    public final ko0 L2;
    public final View[] M1;
    public final ko0 M2;
    public final AnimatorSet[] N1;
    public final ud0 N2;
    public final mv6 O1;
    public final io0 O2;
    public final HashMap P1;
    public final ro0 P2;
    public final xwa Q1;
    public final io0 Q2;
    public int R1;
    public boolean R2;
    public boolean S1;
    public final boolean T1;
    public boolean U1;
    public final int V1;
    public final FrameLayout W1;
    public final LinearLayout X1;
    public final fl2 Y1;
    public final yx1 Z1;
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
    public final nwa l1;
    public boolean l2;
    public final owa m1;
    public zwa m2;
    public final qo3 n1;
    public float n2;
    public final nwa o1;
    public float o2;
    public final FrameLayout p1;
    public float p2;
    public float q1;
    public ValueAnimator q2;
    public final x79 r1;
    public final zn9 r2;
    public final FrameLayout s1;
    public final oz4 s2;
    public final p5b t1;
    public final a t2;
    public final FrameLayout u1;
    public boolean u2;
    public final FrameLayout v1;
    public g9b v2;
    public final LinearLayout w1;
    public TLRPC.Dialog w2;
    public AnimatorSet x1;
    public final vwa x2;
    public final uo9 y1;
    public ArrayList y2;
    public final kwa z1;
    public TL_stories.StoryItem z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:134:0x07dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jxa(Context context, yx1 yx1Var, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2, boolean z3, boolean z4, Integer num, h8c h8cVar) {
        super(1, h8cVar, context, true);
        byte b;
        int i;
        float f;
        kwa kwaVar;
        float f2;
        LinearLayout linearLayout;
        int i2;
        final byte b2 = 1;
        final byte b3 = 2;
        String[] strArr = new String[2];
        this.I1 = strArr;
        this.M1 = new View[2];
        this.N1 = new AnimatorSet[2];
        this.O1 = new mv6();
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
        this.A2 = b36.e;
        this.B2 = 4;
        this.C2 = true;
        this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        cn.T(getWindow());
        hb5 d = this.Y0.d(new ewa(this, b5));
        this.J2 = d;
        if (Build.VERSION.SDK_INT < 31 || !yxa.f()) {
            this.I2 = null;
            ko0 ko0Var = new ko0(d, d, d);
            ko0Var.j = this.Y0;
            this.L2 = ko0Var;
            this.K2 = ko0Var;
            this.M2 = ko0Var;
        } else {
            qx3 qx3Var = new qx3(false);
            this.I2 = qx3Var;
            this.Y0.a(qx3Var);
            lb5 lb5Var = new lb5(d);
            lb5Var.f = d;
            lb5Var.d = qx3Var;
            lb5Var.e = -2;
            lb5 lb5Var2 = new lb5(d);
            lb5Var2.f = d;
            lb5Var2.d = qx3Var;
            lb5Var2.e = -3;
            ko0 ko0Var2 = new ko0(lb5Var, lb5Var, lb5Var);
            this.K2 = ko0Var2;
            ko0Var2.k = true;
            int M = ol6.e(262144) ? cn.M(8.0f) : cn.M(48.0f);
            ko0Var2.d = M;
            ko0Var2.e = M;
            ko0Var2.j = this.Y0;
            ko0 ko0Var3 = new ko0(lb5Var2, lb5Var2, lb5Var2);
            this.L2 = ko0Var3;
            ko0Var3.k = true;
            int M2 = cn.M(48.0f);
            ko0Var3.d = M2;
            ko0Var3.e = M2;
            ka5 ka5Var = this.Y0;
            ko0Var3.j = ka5Var;
            ko0 ko0Var4 = new ko0(d, d, d);
            this.M2 = ko0Var4;
            ko0Var4.j = ka5Var;
        }
        this.K0 = h8cVar;
        this.T1 = z4;
        this.a2 = cn.X(context);
        this.b2 = z3;
        byte b6 = 3;
        if (z3) {
            this.K0 = new bb3(b6);
        }
        d.a(l8c.u0(l8c.X5, this.K0));
        this.Z1 = yx1Var;
        Drawable e = y50.e(context, R.drawable.sheet_shadow_round);
        this.L1 = e;
        int i5 = l8c.b5;
        this.d0 = i5;
        e.setColorFilter(new PorterDuffColorFilter(l8c.u0(i5, this.K0), PorterDuff.Mode.MULTIPLY));
        this.x = true;
        this.Y = z2;
        strArr2[0] = str3;
        strArr2[1] = str4;
        if (str3 == null && str4 == null && arrayList != null && arrayList.size() > 0) {
            fi7 fi7Var = (fi7) arrayList.get(0);
            String q = km3.q(pq7.v1(this.a).e2(fi7.E0(fi7Var.k)));
            if (!TextUtils.isEmpty(q)) {
                StringBuilder sb = new StringBuilder("https://");
                yz6.v(sb, pq7.v1(this.a).S2, "/", q, "/");
                sb.append(fi7Var.i1());
                strArr2[0] = sb.toString();
                if (arrayList.size() == 1 && fi7Var.J2()) {
                    strArr2[0] = y50.k(new StringBuilder(), strArr2[0], "?single");
                }
            }
        }
        this.H1 = arrayList;
        this.G1 = new gxa(this, context);
        this.h2 = z;
        strArr[0] = str;
        strArr[1] = str2;
        this.I = true;
        this.A0 = new sv(this, b6);
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                fi7 fi7Var2 = (fi7) this.H1.get(i6);
                if (fi7Var2.O4()) {
                    this.J1 = (byte) 3;
                } else if (fi7Var2.e4()) {
                    byte b7 = fi7Var2.k4() ? (byte) 2 : (byte) 1;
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
            tLMethod_channels_exportMessageLink.id = ((fi7) arrayList.get(0)).i1();
            tLMethod_channels_exportMessageLink.channel = pq7.v1(this.a).i1(((fi7) arrayList.get(0)).k.peer_id.channel_id);
            ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_channels_exportMessageLink, new al7(this, context, (byte) 29));
        }
        vwa vwaVar = new vwa(this, context);
        this.x2 = vwaVar;
        this.b = vwaVar;
        vwaVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.v0;
        viewGroup.setPadding(i7, 0, i7, this.A2.d);
        FrameLayout frameLayout = new FrameLayout(context);
        this.k1 = frameLayout;
        frameLayout.setBackground(new wwa(this));
        if (this.b2 && this.i2[1] != null) {
            xwa xwaVar = new xwa(this, context);
            this.Q1 = xwaVar;
            frameLayout.addView(xwaVar, mgf.d(-1, 36.0f, 51, 0.0f, 11.0f, 0.0f, 0.0f));
        }
        oz4 oz4Var = new oz4(context, this.K0);
        this.s2 = oz4Var;
        pwa pwaVar = new pwa(this, b2);
        n7 n7Var = oz4Var.r;
        n7Var.addTextChangedListener(pwaVar);
        n7Var.setHint(xo6.M0(2131744993, null));
        n7Var.setOnEditorActionListener(new t6(this, (byte) 26));
        oz4Var.setCloseButtonOnClickListener(new fwa(this, b4));
        frameLayout.addView(oz4Var, mgf.d(-1, 40.0f, 83, 11.0f, 7.0f, 11.0f, 11.0f));
        a aVar = new a(context, null);
        this.t2 = aVar;
        aVar.setOccupyStatusBar(false);
        aVar.setBackButtonImage(R.drawable.ic_ab_back);
        int i8 = l8c.d5;
        n9c.l(aVar, 5, i8, this.K0);
        byte b8 = 6;
        n9c.l(aVar, 6, l8c.k5, this.K0);
        n9c.l(aVar, 1, l8c.t6, null);
        n9c.l(aVar, 3, l8c.o8, null);
        aVar.setActionBarMenuOnItemClick(new v49(this, (byte) 16));
        aVar.setVisibility(8);
        frameLayout.addView(aVar, mgf.e(-1, 58, 83));
        uo9 uo9Var = new uo9(context, this.K0);
        this.y1 = uo9Var;
        ai5 ai5Var = new ai5(4);
        this.C1 = ai5Var;
        uo9Var.setLayoutManager(ai5Var);
        ai5Var.O = new lwa(this, b3);
        uo9Var.setOnScrollListener(new mwa(this, b3));
        hxa hxaVar = new hxa(this, context);
        this.F1 = hxaVar;
        uo9Var.setAdapter(hxaVar);
        int i9 = l8c.u5;
        n9c.l(uo9Var, 21, i9, this.K0);
        uo9Var.setVerticalScrollBarEnabled(false);
        uo9Var.setHorizontalScrollBarEnabled(false);
        uo9Var.setOverScrollMode(2);
        uo9Var.setSelectorDrawableColor(0);
        uo9Var.setItemSelectorColorProvider(new vga(b8));
        uo9Var.setPadding(0, 0, 0, cn.M(48.0f));
        uo9Var.setClipToPadding(false);
        uo9Var.i(new ym3((byte) 11));
        uo9Var.setOnItemClickListener(new io9(this) { // from class: gwa
            public final /* synthetic */ jxa b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // io9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b4;
                TLRPC.Dialog dialog2 = null;
                jxa jxaVar = this.b;
                switch (b9) {
                    case 0:
                        oz4 oz4Var2 = jxaVar.s2;
                        HashMap hashMap = jxaVar.P1;
                        mv6 mv6Var = jxaVar.O1;
                        cxa cxaVar = jxaVar.E1;
                        hxa hxaVar2 = jxaVar.F1;
                        if (hxaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = jxaVar.w2;
                            if (dialog3 != null) {
                                mv6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                jxaVar.S0(2);
                                if (jxaVar.F2 || jxaVar.G2) {
                                    if (((TLRPC.Dialog) cxaVar.e.f(dialog3.id)) == null) {
                                        cxaVar.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = cxaVar.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    cxaVar.f();
                                    jxaVar.u2 = false;
                                    oz4Var2.r.setText("");
                                    jxaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < jxaVar.F0().getChildCount(); i11++) {
                                    View childAt = jxaVar.F0().getChildAt(i11);
                                    if (childAt instanceof mxa) {
                                        mxa mxaVar = (mxa) childAt;
                                        if (mxaVar.getCurrentDialog() == jxaVar.w2.id) {
                                            mxaVar.d(null, false, true);
                                            mxaVar.b(true, true);
                                        }
                                    }
                                }
                                jxaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = hxaVar2.E(i10);
                            if (E != null && (dialog = jxaVar.w2) != null) {
                                long j = dialog.id;
                                boolean E2 = pq7.v1(jxaVar.a).E2(j);
                                TLRPC.Dialog dialog4 = jxaVar.w2;
                                mv6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                jxaVar.S0(2);
                                if (jxaVar.F2 || jxaVar.G2) {
                                    if (((TLRPC.Dialog) cxaVar.e.f(dialog4.id)) == null) {
                                        cxaVar.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = cxaVar.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    cxaVar.f();
                                    jxaVar.u2 = false;
                                    oz4Var2.r.setText("");
                                    jxaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < jxaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = jxaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof mxa) {
                                        mxa mxaVar2 = (mxa) childAt2;
                                        if (mxaVar2.getCurrentDialog() == jxaVar.w2.id) {
                                            mxaVar2.d(E, E2, true);
                                            mxaVar2.b(true, true);
                                        }
                                    }
                                }
                                jxaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = jxaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                jxaVar.K0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            gxa gxaVar = jxaVar.G1;
                            jxa jxaVar2 = gxaVar.O;
                            int i14 = gxaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = gxaVar.d.size();
                                    ArrayList arrayList5 = gxaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((ywa) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = gxaVar.e.d;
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
                                    jxaVar.K0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < jxaVar2.y2.size()) {
                                    TLObject tLObject2 = ((ds3) jxaVar2.y2.get(i16)).a;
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
        uo9Var.setVisibility(8);
        this.b.addView(uo9Var, mgf.e(-1, -1, 51));
        kwa kwaVar2 = new kwa(this, context, this.K0, b4);
        this.z1 = kwaVar2;
        kwaVar2.setSelectorDrawableColor(0);
        kwaVar2.setItemSelectorColorProvider(new vga(b8));
        kwaVar2.setPadding(0, 0, 0, cn.M(48.0f));
        kwaVar2.setClipToPadding(false);
        getContext();
        ai5 ai5Var2 = new ai5(4);
        this.B1 = ai5Var2;
        kwaVar2.setLayoutManager(ai5Var2);
        this.N2 = new ud0(this, b);
        ai5Var2.O = new lwa(this, b4);
        kwaVar2.setHorizontalScrollBarEnabled(false);
        kwaVar2.setVerticalScrollBarEnabled(false);
        kwaVar2.setOverScrollMode(2);
        kwaVar2.i(new ym3(b));
        this.b.addView(kwaVar2, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        cxa cxaVar = new cxa(this, context);
        this.E1 = cxaVar;
        kwaVar2.setAdapter(cxaVar);
        n9c.l(kwaVar2, 21, i9, this.K0);
        kwaVar2.setOnItemClickListener(new io9(this) { // from class: gwa
            public final /* synthetic */ jxa b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // io9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b2;
                TLRPC.Dialog dialog2 = null;
                jxa jxaVar = this.b;
                switch (b9) {
                    case 0:
                        oz4 oz4Var2 = jxaVar.s2;
                        HashMap hashMap = jxaVar.P1;
                        mv6 mv6Var = jxaVar.O1;
                        cxa cxaVar2 = jxaVar.E1;
                        hxa hxaVar2 = jxaVar.F1;
                        if (hxaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = jxaVar.w2;
                            if (dialog3 != null) {
                                mv6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                jxaVar.S0(2);
                                if (jxaVar.F2 || jxaVar.G2) {
                                    if (((TLRPC.Dialog) cxaVar2.e.f(dialog3.id)) == null) {
                                        cxaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = cxaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    cxaVar2.f();
                                    jxaVar.u2 = false;
                                    oz4Var2.r.setText("");
                                    jxaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < jxaVar.F0().getChildCount(); i11++) {
                                    View childAt = jxaVar.F0().getChildAt(i11);
                                    if (childAt instanceof mxa) {
                                        mxa mxaVar = (mxa) childAt;
                                        if (mxaVar.getCurrentDialog() == jxaVar.w2.id) {
                                            mxaVar.d(null, false, true);
                                            mxaVar.b(true, true);
                                        }
                                    }
                                }
                                jxaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = hxaVar2.E(i10);
                            if (E != null && (dialog = jxaVar.w2) != null) {
                                long j = dialog.id;
                                boolean E2 = pq7.v1(jxaVar.a).E2(j);
                                TLRPC.Dialog dialog4 = jxaVar.w2;
                                mv6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                jxaVar.S0(2);
                                if (jxaVar.F2 || jxaVar.G2) {
                                    if (((TLRPC.Dialog) cxaVar2.e.f(dialog4.id)) == null) {
                                        cxaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = cxaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    cxaVar2.f();
                                    jxaVar.u2 = false;
                                    oz4Var2.r.setText("");
                                    jxaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < jxaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = jxaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof mxa) {
                                        mxa mxaVar2 = (mxa) childAt2;
                                        if (mxaVar2.getCurrentDialog() == jxaVar.w2.id) {
                                            mxaVar2.d(E, E2, true);
                                            mxaVar2.b(true, true);
                                        }
                                    }
                                }
                                jxaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = jxaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                jxaVar.K0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            gxa gxaVar = jxaVar.G1;
                            jxa jxaVar2 = gxaVar.O;
                            int i14 = gxaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = gxaVar.d.size();
                                    ArrayList arrayList5 = gxaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((ywa) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = gxaVar.e.d;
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
                                    jxaVar.K0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < jxaVar2.y2.size()) {
                                    TLObject tLObject2 = ((ds3) jxaVar2.y2.get(i16)).a;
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
        kwaVar2.setOnScrollListener(new mwa(this, b4));
        this.Y0.b(kwaVar2);
        kwa kwaVar3 = new kwa(this, context, this.K0, b2);
        this.A1 = kwaVar3;
        kwaVar3.setItemSelectorColorProvider(new vga(b8));
        kwaVar3.setSelectorDrawableColor(0);
        kwaVar3.setPadding(0, 0, 0, cn.M(48.0f));
        kwaVar3.setClipToPadding(false);
        getContext();
        lm4 lm4Var = new lm4(4, 0, kwaVar3);
        this.D1 = lm4Var;
        kwaVar3.setLayoutManager(lm4Var);
        lm4Var.O = new lwa(this, b2);
        kwaVar3.setOnItemClickListener(new io9(this) { // from class: gwa
            public final /* synthetic */ jxa b;

            {
                this.b = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0090  */
            @Override // io9
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void d(int i10, View view) {
                TLRPC.Dialog dialog;
                TLRPC.TL_dialog tL_dialog;
                byte b9 = b3;
                TLRPC.Dialog dialog2 = null;
                jxa jxaVar = this.b;
                switch (b9) {
                    case 0:
                        oz4 oz4Var2 = jxaVar.s2;
                        HashMap hashMap = jxaVar.P1;
                        mv6 mv6Var = jxaVar.O1;
                        cxa cxaVar2 = jxaVar.E1;
                        hxa hxaVar2 = jxaVar.F1;
                        if (hxaVar2.d && i10 == 1) {
                            TLRPC.Dialog dialog3 = jxaVar.w2;
                            if (dialog3 != null) {
                                mv6Var.k(dialog3.id, dialog3);
                                hashMap.remove(dialog3);
                                jxaVar.S0(2);
                                if (jxaVar.F2 || jxaVar.G2) {
                                    if (((TLRPC.Dialog) cxaVar2.e.f(dialog3.id)) == null) {
                                        cxaVar2.e.k(dialog3.id, dialog3);
                                        ArrayList arrayList2 = cxaVar2.d;
                                        arrayList2.add(!arrayList2.isEmpty() ? 1 : 0, dialog3);
                                    }
                                    cxaVar2.f();
                                    jxaVar.u2 = false;
                                    oz4Var2.r.setText("");
                                    jxaVar.z0(false);
                                }
                                for (int i11 = 0; i11 < jxaVar.F0().getChildCount(); i11++) {
                                    View childAt = jxaVar.F0().getChildAt(i11);
                                    if (childAt instanceof mxa) {
                                        mxa mxaVar = (mxa) childAt;
                                        if (mxaVar.getCurrentDialog() == jxaVar.w2.id) {
                                            mxaVar.d(null, false, true);
                                            mxaVar.b(true, true);
                                        }
                                    }
                                }
                                jxaVar.A0();
                                break;
                            }
                        } else {
                            TLRPC.TL_forumTopic E = hxaVar2.E(i10);
                            if (E != null && (dialog = jxaVar.w2) != null) {
                                long j = dialog.id;
                                boolean E2 = pq7.v1(jxaVar.a).E2(j);
                                TLRPC.Dialog dialog4 = jxaVar.w2;
                                mv6Var.k(j, dialog4);
                                hashMap.put(dialog4, E);
                                jxaVar.S0(2);
                                if (jxaVar.F2 || jxaVar.G2) {
                                    if (((TLRPC.Dialog) cxaVar2.e.f(dialog4.id)) == null) {
                                        cxaVar2.e.k(dialog4.id, dialog4);
                                        ArrayList arrayList3 = cxaVar2.d;
                                        arrayList3.add(!arrayList3.isEmpty() ? 1 : 0, dialog4);
                                    }
                                    cxaVar2.f();
                                    jxaVar.u2 = false;
                                    oz4Var2.r.setText("");
                                    jxaVar.z0(false);
                                }
                                for (int i12 = 0; i12 < jxaVar.F0().getChildCount(); i12++) {
                                    View childAt2 = jxaVar.F0().getChildAt(i12);
                                    if (childAt2 instanceof mxa) {
                                        mxa mxaVar2 = (mxa) childAt2;
                                        if (mxaVar2.getCurrentDialog() == jxaVar.w2.id) {
                                            mxaVar2.d(E, E2, true);
                                            mxaVar2.b(true, true);
                                        }
                                    }
                                }
                                jxaVar.A0();
                                break;
                            }
                        }
                        break;
                    case 1:
                        if (i10 >= 0) {
                            ArrayList arrayList4 = jxaVar.E1.d;
                            int i13 = i10 - 1;
                            if (i13 >= 0 && i13 < arrayList4.size()) {
                                dialog2 = (TLRPC.Dialog) arrayList4.get(i13);
                            }
                            if (dialog2 != null) {
                                jxaVar.K0(view, dialog2);
                                break;
                            }
                        }
                        break;
                    default:
                        if (i10 >= 0) {
                            gxa gxaVar = jxaVar.G1;
                            jxa jxaVar2 = gxaVar.O;
                            int i14 = gxaVar.I;
                            if (i10 < i14 || i14 < 0) {
                                int i15 = i10 - 1;
                                if (i15 >= 0) {
                                    int size2 = gxaVar.d.size();
                                    ArrayList arrayList5 = gxaVar.d;
                                    if (i15 < size2) {
                                        dialog2 = ((ywa) arrayList5.get(i15)).a;
                                    } else {
                                        int size3 = i15 - arrayList5.size();
                                        ArrayList arrayList6 = gxaVar.e.d;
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
                                    jxaVar.K0(view, dialog2);
                                    break;
                                }
                            } else {
                                int i16 = i10 - i14;
                                if (i16 >= 0 && i16 < jxaVar2.y2.size()) {
                                    TLObject tLObject2 = ((ds3) jxaVar2.y2.get(i16)).a;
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
        kwaVar3.setHasFixedSize(true);
        kwaVar3.setItemAnimator(null);
        kwaVar3.setHorizontalScrollBarEnabled(false);
        kwaVar3.setVerticalScrollBarEnabled(false);
        kwaVar3.setOnScrollListener(new mwa(this, b2));
        kwaVar3.i(new ym3((byte) 13));
        kwaVar3.setAdapter(this.G1);
        n9c.l(kwaVar3, 21, i9, this.K0);
        this.r2 = new zn9(kwaVar3, true);
        pt4 pt4Var = new pt4(context, this.K0);
        pt4Var.setViewType(12);
        omb ombVar = new omb(context, pt4Var, 1, this.K0);
        this.K1 = ombVar;
        ombVar.addView(pt4Var, 0);
        ombVar.setAnimateLayoutChange(true);
        ombVar.e(false, false);
        boolean z5 = this.b2;
        e9b e9bVar = ombVar.d;
        if (z5) {
            n9c.X(e9bVar, l8c.Wg, this.K0);
        }
        e9bVar.setText(xo6.M0(2131747733, null));
        kwaVar3.setEmptyView(ombVar);
        kwaVar3.setHideIfEmpty(false);
        kwaVar3.a2 = true;
        kwaVar3.b2 = false;
        this.b.addView(ombVar, mgf.d(-1, -1.0f, 51, 0.0f, 52.0f, 0.0f, 0.0f));
        this.b.addView(kwaVar3, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        x79 x79Var = new x79(b8, context, this);
        this.r1 = x79Var;
        this.b.addView(x79Var, mgf.e(-1, j38.W4, 80));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, cn.i1(), 51);
        layoutParams.topMargin = cn.M((!this.b2 || this.i2[1] == null) ? 58.0f : 111.0f);
        this.M1[0] = new View(context);
        View view = this.M1[0];
        int i10 = l8c.P5;
        n9c.h(i10, this.K0, view);
        this.M1[0].setAlpha(0.0f);
        this.M1[0].setTag(1);
        this.b.addView(this.M1[0], layoutParams);
        this.b.addView(frameLayout, mgf.e(-1, (!this.b2 || this.i2[1] == null) ? 58 : j38.v1, 51));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, cn.i1(), 83);
        layoutParams2.bottomMargin = cn.M(48.0f);
        this.M1[1] = new View(context);
        n9c.h(i10, this.K0, this.M1[1]);
        this.M1[1].setLayoutParams(layoutParams2);
        if (this.h2 || this.i2[0] != null) {
            f = 4.0f;
            if (this.b2) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.p1 = frameLayout2;
                f2 = 9.0f;
                FrameLayout frameLayout3 = new FrameLayout(context);
                this.s1 = frameLayout3;
                frameLayout2.addView(frameLayout3, mgf.d(-1, -1.0f, j38.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(0);
                frameLayout3.addView(linearLayout2, mgf.e(-1, -1, j38.D1));
                LinearLayout linearLayout3 = new LinearLayout(context);
                linearLayout3.setOrientation(0);
                anf.b(linearLayout3, 0.015f, 1.2f);
                linearLayout3.setOnClickListener(new dwa(this, (byte) 4));
                p5b p5bVar = new p5b(context);
                this.t1 = p5bVar;
                p5bVar.setTextSize(15);
                n9c.W(p5bVar, l8c.Cl, this.K0);
                p5bVar.setEllipsizeByGradient(true);
                R0();
                linearLayout3.addView(p5bVar, mgf.q(-1, 20, 1.0f, 23, 16, 0, 16, 0));
                TextView textView = new TextView(context);
                textView.setTextSize(1, 14.0f);
                n9c.X(textView, l8c.A6, this.K0);
                textView.setText(xo6.M0(2131751690, null).toUpperCase());
                textView.setPadding(cn.M(9.0f), 0, cn.M(9.0f), 0);
                textView.setTypeface(cn.o());
                textView.setGravity(17);
                int i11 = l8c.c6;
                l4a W = l8c.W(l8c.u0(i11, this.K0), 4, 4);
                j9c M3 = n9c.M(i11);
                h8c h8cVar2 = this.K0;
                textView.setBackground(W);
                kwaVar = kwaVar3;
                n9c.j(textView, W, null, M3, h8cVar2);
                linearLayout3.addView(textView, mgf.q(-2, 28, 0.0f, 21, 0, 0, 7, 0));
                textView.setOnClickListener(new dwa(this, (byte) 5));
                anf.a(textView);
                this.b.addView(frameLayout2, mgf.e(-1, 58, 83));
                ArrayList arrayList2 = this.H1;
                if (arrayList2 != null && arrayList2.size() > 0 && ((fi7) this.H1.get(0)).k != null && ((fi7) this.H1.get(0)).k.forwards > 0) {
                    final fi7 fi7Var3 = (fi7) this.H1.get(0);
                    if (hh2.N(pq7.v1(this.a).N0(Long.valueOf(-fi7.E0(fi7Var3.k)))) && !fi7.x3(fi7Var3.k)) {
                        final byte b9 = 0;
                        linearLayout = dg9.j(context, 0);
                        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: jwa
                            public final /* synthetic */ jxa b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b10 = b9;
                                fi7 fi7Var4 = fi7Var3;
                                jxa jxaVar = this.b;
                                switch (b10) {
                                    case 0:
                                        e eVar = jxaVar.Z1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.T();
                                        }
                                        if (eVar != null) {
                                            jxaVar.dismiss();
                                            eVar.presentFragment(new qk7(fi7Var4));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = jxaVar.Z1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.T();
                                        }
                                        if (eVar2 != null) {
                                            jxaVar.dismiss();
                                            eVar2.presentFragment(new qk7(fi7Var4));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        linearLayout.setPadding(cn.M(8.0f), cn.M(4.0f), cn.M(8.0f), cn.M(4.0f));
                        l4a W2 = l8c.W(l8c.u0(i11, this.K0), 6, 6);
                        j9c M4 = n9c.M(i11);
                        h8c h8cVar3 = this.K0;
                        linearLayout.setBackground(W2);
                        n9c.j(linearLayout, W2, null, M4, h8cVar3);
                        anf.a(linearLayout);
                        ImageView imageView = new ImageView(context);
                        imageView.setImageResource(R.drawable.mini_stats_shares);
                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                        int i12 = l8c.El;
                        n9c.s(imageView, i12, this.K0, PorterDuff.Mode.SRC_IN);
                        linearLayout.addView(imageView, mgf.p(-2, -2, 0.0f, 16));
                        TextView textView2 = new TextView(context);
                        n9c.X(textView2, i12, this.K0);
                        textView2.setTextSize(1, 15.0f);
                        textView2.setGravity(17);
                        textView2.setText(xo6.E(fi7Var3.k.forwards, ','));
                        linearLayout.addView(textView2, mgf.q(-2, -2, 0.0f, 16, 4, -1, 0, 0));
                        i2 = 8;
                        linearLayout2.addView(linearLayout3, mgf.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                        if (linearLayout != null) {
                            linearLayout2.addView(linearLayout, mgf.q(-2, -2, 0.0f, 16, 0, 5, 8, 0));
                        }
                    }
                }
                linearLayout = null;
                i2 = 11;
                linearLayout2.addView(linearLayout3, mgf.q(-1, 42, 1.0f, 23, 11, 0, i2, 0));
                if (linearLayout != null) {
                }
            } else {
                kwaVar = kwaVar3;
                f2 = 9.0f;
                FrameLayout frameLayout4 = new FrameLayout(context);
                this.p1 = frameLayout4;
                FrameLayout frameLayout5 = new FrameLayout(context);
                this.s1 = frameLayout5;
                frameLayout4.addView(frameLayout5, mgf.d(-1, -1.0f, j38.D1, -2.0f, 0.0f, -2.0f, 0.0f));
                TextView textView3 = new TextView(context);
                int i13 = l8c.c6;
                l4a W3 = l8c.W(l8c.u0(i13, this.K0), 20, 20);
                j9c M5 = n9c.M(i13);
                h8c h8cVar4 = this.K0;
                textView3.setBackground(W3);
                n9c.j(textView3, W3, null, M5, h8cVar4);
                n9c.X(textView3, this.b2 ? l8c.Yg : l8c.h5, this.K0);
                textView3.setTextSize(1, 14.0f);
                textView3.setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
                textView3.setTypeface(cn.o());
                textView3.setGravity(17);
                if (!this.b2 || this.i2[1] == null) {
                    textView3.setText(xo6.M0(2131751685, null).toUpperCase());
                } else {
                    textView3.setText(xo6.M0(2131742829, null).toUpperCase());
                }
                textView3.setOnClickListener(new dwa(this, (byte) 6));
                frameLayout5.addView(textView3, mgf.e(-1, -1, j38.D1));
                this.b.addView(frameLayout4, mgf.e(-1, 58, 87));
                ArrayList arrayList3 = this.H1;
                if (arrayList3 != null && arrayList3.size() > 0 && ((fi7) this.H1.get(0)).k != null && ((fi7) this.H1.get(0)).k.forwards > 0) {
                    final fi7 fi7Var4 = (fi7) this.H1.get(0);
                    if (hh2.N(pq7.v1(this.a).N0(Long.valueOf(-fi7.E0(fi7Var4.k)))) && !fi7.x3(fi7Var4.k)) {
                        LinearLayout linearLayout4 = new LinearLayout(context);
                        this.w1 = linearLayout4;
                        linearLayout4.setOrientation(0);
                        linearLayout4.setGravity(16);
                        l4a W4 = l8c.W(l8c.u0(this.b2 ? l8c.Ng : i13, this.K0), 20, 20);
                        j9c M6 = n9c.M(this.b2 ? l8c.Ng : i13);
                        h8c h8cVar5 = this.K0;
                        linearLayout4.setBackground(W4);
                        n9c.j(linearLayout4, W4, null, M6, h8cVar5);
                        frameLayout5.addView(linearLayout4, mgf.e(-2, -1, 21));
                        final byte b10 = 1;
                        linearLayout4.setOnClickListener(new View.OnClickListener(this) { // from class: jwa
                            public final /* synthetic */ jxa b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b102 = b10;
                                fi7 fi7Var42 = fi7Var4;
                                jxa jxaVar = this.b;
                                switch (b102) {
                                    case 0:
                                        e eVar = jxaVar.Z1;
                                        if (eVar == null) {
                                            eVar = LaunchActivity.T();
                                        }
                                        if (eVar != null) {
                                            jxaVar.dismiss();
                                            eVar.presentFragment(new qk7(fi7Var42));
                                            break;
                                        }
                                        break;
                                    default:
                                        e eVar2 = jxaVar.Z1;
                                        if (eVar2 == null) {
                                            eVar2 = LaunchActivity.T();
                                        }
                                        if (eVar2 != null) {
                                            jxaVar.dismiss();
                                            eVar2.presentFragment(new qk7(fi7Var42));
                                            break;
                                        }
                                        break;
                                }
                            }
                        });
                        ImageView imageView2 = new ImageView(context);
                        imageView2.setImageResource(R.drawable.share_arrow);
                        n9c.s(imageView2, this.b2 ? l8c.Yg : l8c.h5, this.K0, PorterDuff.Mode.MULTIPLY);
                        linearLayout4.addView(imageView2, mgf.t(-2, -1, 16, 20, 0, 0, 0));
                        TextView textView4 = new TextView(context);
                        textView4.setText(String.format("%d", Integer.valueOf(fi7Var4.k.forwards)));
                        textView4.setTextSize(1, 14.0f);
                        n9c.X(textView4, this.b2 ? l8c.Yg : l8c.h5, this.K0);
                        textView4.setGravity(16);
                        textView4.setTypeface(cn.o());
                        linearLayout4.addView(textView4, mgf.t(-2, -1, 16, 8, 0, 20, 0));
                    }
                }
            }
        } else {
            this.M1[1].setAlpha(0.0f);
            kwaVar = kwaVar3;
            f = 4.0f;
            f2 = 9.0f;
        }
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.u1 = frameLayout6;
        this.b.addView(frameLayout6, mgf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, this.s1 != null ? 48.0f : 0.0f));
        FrameLayout frameLayout7 = new FrameLayout(context);
        this.v1 = frameLayout7;
        this.b.addView(frameLayout7, mgf.d(-1, -2.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
        nwa nwaVar = new nwa(this, context, (byte) 0);
        this.l1 = nwaVar;
        nwaVar.setWillNotDraw(false);
        nwaVar.setAlpha(0.0f);
        nwaVar.setVisibility(4);
        this.b.addView(nwaVar, mgf.d(-1, -2.0f, 83, -2.0f, 0.0f, -2.0f, 0.0f));
        nwaVar.setOnTouchListener(new x72((byte) 20));
        zz0 zz0Var = this.c;
        boolean z6 = cn.B(l8c.u0(l8c.b5, this.K0)) > 0.721f;
        this.R2 = z6;
        cn.n3(zz0Var, z6);
        owa owaVar = new owa(this, context, vwaVar, this.K0);
        this.m1 = owaVar;
        owaVar.N = true;
        if (this.b2) {
            t04 editText = owaVar.getEditText();
            int i14 = l8c.Wg;
            editText.setTextColor(l8c.u0(i14, this.K0));
            owaVar.getEditText().setCursorColor(l8c.u0(i14, this.K0));
        }
        owaVar.setHint(xo6.M0(2131745015, null));
        owaVar.v();
        owaVar.setPadding(0, 0, cn.M(84.0f), 0);
        nwaVar.addView(owaVar, mgf.e(-1, -2, 51));
        nwaVar.setClipChildren(false);
        nwaVar.setClipToPadding(false);
        owaVar.setClipChildren(false);
        owaVar.getEditText().addTextChangedListener(new pwa(this, (byte) 0));
        nwa nwaVar2 = new nwa(this, context, (byte) 1);
        this.o1 = nwaVar2;
        nwaVar2.setFocusable(true);
        nwaVar2.setFocusableInTouchMode(true);
        nwaVar2.setVisibility(4);
        nwaVar2.setScaleX(0.2f);
        nwaVar2.setScaleY(0.2f);
        nwaVar2.setAlpha(0.0f);
        this.b.addView(nwaVar2, mgf.e(j38.u1, 50, 85));
        qo3 qo3Var = new qo3(this, context, this.K0);
        this.n1 = qo3Var;
        int M7 = cn.M(52.0f);
        int M8 = cn.M(38.0f);
        qo3Var.O = M7;
        qo3Var.P = M8;
        float M9 = cn.M(1.0f);
        float M10 = cn.M(6.0f);
        qo3Var.S = M9;
        qo3Var.T = M10;
        qo3Var.w0 = true;
        nwaVar2.addView(qo3Var, mgf.g());
        qo3Var.setOnClickListener(new dwa(this, (byte) 0));
        qo3Var.setOnLongClickListener(new av(this, (byte) 17));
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
            int i15 = l8c.c6;
            l4a W5 = l8c.W(l8c.u0(i15, this.K0), 6, 6);
            j9c M11 = n9c.M(i15);
            h8c h8cVar6 = this.K0;
            linearLayout5.setBackground(W5);
            n9c.j(linearLayout5, W5, null, M11, h8cVar6);
            fl2 fl2Var = new fl2(24, this.K0, context);
            this.Y1 = fl2Var;
            fl2Var.b(l8c.b7, l8c.d7, l8c.e7);
            fl2Var.setDrawUnchecked(true);
            fl2Var.a(false, false);
            fl2Var.setDrawBackgroundAsArc(10);
            linearLayout5.addView(fl2Var, mgf.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView5 = new TextView(context);
            n9c.X(textView5, i8, this.K0);
            textView5.setTextSize(1, 14.0f);
            textView5.setText(xo6.Z(2131743024, cn.h0(num.intValue(), false, false)));
            linearLayout5.addView(textView5, mgf.t(-2, -2, 16, 9, 0, 0, 0));
            anf.b(linearLayout5, 0.025f, 1.5f);
            linearLayout5.setOnClickListener(new dwa(this, (byte) 1));
            frameLayout8.addView(linearLayout5, mgf.e(-2, -2, 17));
            if (this.p1 == null) {
                View view2 = new View(context);
                n9c.h(l8c.X6, this.K0, view2);
                frameLayout8.addView(view2, mgf.a(-1.0f, this.b2 ? 0.66f : 1.0f / cn.p, 55));
            }
            this.b.addView(frameLayout8, mgf.e(-1, 58, 83));
            if (this.p1 == null) {
                frameLayout8.setAlpha(0.0f);
                frameLayout8.setVisibility(4);
            }
        }
        ro0 ro0Var = new ro0(this.M2.b(x79Var, null));
        this.P2 = ro0Var;
        if (yxa.f()) {
            ol6.e(262144);
        }
        ro0Var.b(cn.M(72.0f), true);
        io0 b11 = this.L2.b(this.x2, fie.f(this.K0));
        this.O2 = b11;
        b11.X = true;
        b11.t(cn.M(29.0f), cn.M(29.0f), 0.0f, 0.0f);
        b11.v(cn.M(32.0f));
        b11.V.g = 0.4f;
        b11.o();
        io0 b12 = this.K2.b(nwaVar, fie.f(this.K0));
        this.Q2 = b12;
        b12.s(cn.M(22.0f));
        b12.r(cn.M(f2));
        nwaVar.setPadding(cn.M(f2), cn.M(7.0f), cn.M(f2), cn.M(7.0f));
        FrameLayout frameLayout9 = this.s1;
        if (frameLayout9 != null) {
            io0 b13 = this.K2.b(frameLayout9, fie.f(this.K0));
            b13.r(cn.M(f2));
            b13.s(cn.M(22.0f));
            this.s1.setBackground(b13);
            this.s1.setPadding(cn.M(f2), cn.M(f2), cn.M(f2), cn.M(f2));
        }
        FrameLayout frameLayout10 = this.W1;
        if (frameLayout10 != null) {
            io0 b14 = this.K2.b(frameLayout10, fie.f(this.K0));
            b14.r(cn.M(f2));
            b14.s(cn.M(22.0f));
            this.W1.setBackground(b14);
            this.W1.setPadding(cn.M(f2), cn.M(f2), cn.M(f2), cn.M(f2));
        }
        S0(0);
        gq3.F4(k5.a(this.a));
        if (cxaVar.d.isEmpty()) {
            j38.f(this.a).b(this, j38.r);
        }
        int i16 = this.a;
        byte b15 = 0;
        et7.a0(i16).a.b(new cv(i16, (int) b15, (Object) new qwa(this), (byte) 6));
        x57.e0(this.a).Q0(true);
        this.Y0.i(this.b);
        this.Y0.a = new ewa(this, b15);
        cn.U3(1.0f, kwaVar2, true, false);
        cn.U3(1.0f, kwaVar, false, false);
        zz0 zz0Var2 = this.c;
        ewa ewaVar = new ewa(this, (byte) 1);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(zz0Var2, ewaVar);
    }

    public static jxa C0(Context context, fi7 fi7Var, String str, boolean z, String str2) {
        return new jxa(context, fi7Var != null ? yz6.r(fi7Var) : null, str, null, z, str2, null, false);
    }

    public static void M0(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, int i, h8c h8cVar) {
        int u0 = l8c.u0(i, h8cVar);
        int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
        int i2 = 0;
        while (i2 < itemsCount) {
            View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i2);
            int i3 = 6;
            int i4 = i2 == 0 ? 6 : 0;
            if (i2 != itemsCount - 1) {
                i3 = 0;
            }
            n9c.R(childAt, l8c.W(u0, i4, i3), null, n9c.M(i), h8cVar);
            i2++;
        }
    }

    @Override // i01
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
                if ((childAt instanceof mxa) && ((mxa) childAt).getCurrentDialog() == dialog.id) {
                    view = childAt;
                }
            }
            if (view == null) {
                return;
            }
            g9b g9bVar = this.v2;
            if (g9bVar != null) {
                g9bVar.d();
            }
            F0().setVisibility(0);
            oz4 oz4Var = this.s2;
            oz4Var.setVisibility(0);
            n7 n7Var = oz4Var.r;
            if (this.F2 || this.G2) {
                this.x2.L.v = true;
                n7Var.requestFocus();
                cn.I3(n7Var);
            }
            int[] iArr = new int[2];
            g9b g9bVar2 = new g9b(new tt4(1000.0f));
            h9b h9bVar = new h9b(0.0f);
            yx1 yx1Var = this.Z1;
            h9bVar.b((yx1Var == null || !yx1Var.b) ? 800.0f : 10.0f);
            h9bVar.a(1.0f);
            g9bVar2.m = h9bVar;
            this.v2 = g9bVar2;
            g9bVar2.b(new cwa(this, (mxa) view, iArr, b));
            this.v2.a(new dz0(this, (byte) 11));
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
            zwa zwaVar = this.m2;
            if ((zwaVar == null || !zwaVar.q0()) && (this.a2 instanceof LaunchActivity)) {
                TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.e2;
                if (tL_exportedMessageLink != null && tL_exportedMessageLink.link.contains("/c/")) {
                    z = true;
                }
                ((LaunchActivity) this.a2).I0(new rd4((byte) 7, z));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // i01
    public void D() {
        super.D();
        owa owaVar = this.m1;
        if (owaVar != null) {
            owaVar.q();
        }
    }

    public final int D0() {
        kwa kwaVar = this.z1;
        if (kwaVar.getChildCount() == 0) {
            return -1000;
        }
        int i = 0;
        View childAt = kwaVar.getChildAt(0);
        eo9 eo9Var = (eo9) kwaVar.J(childAt);
        if (eo9Var == null) {
            return -1000;
        }
        int paddingTop = kwaVar.getPaddingTop();
        if (eo9Var.c() == 0 && childAt.getTop() >= 0) {
            i = childAt.getTop();
        }
        return paddingTop - i;
    }

    public final String E0() {
        String str;
        String[] strArr = this.i2;
        xwa xwaVar = this.Q1;
        if (xwaVar != null) {
            str = strArr[xwaVar.e ? 1 : 0];
        } else {
            TLRPC.TL_exportedMessageLink tL_exportedMessageLink = this.e2;
            String str2 = tL_exportedMessageLink != null ? tL_exportedMessageLink.link : null;
            str = str2 == null ? strArr[0] : str2;
        }
        fl2 fl2Var = this.Y1;
        if (fl2Var != null && fl2Var.a.q) {
            try {
                str = Uri.parse(str).buildUpon().appendQueryParameter("t", cn.o0(this.V1)).build().toString();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        return str == null ? "" : str;
    }

    public final uo9 F0() {
        return (this.F2 || this.G2) ? this.A1 : this.z1;
    }

    public final void G0(View view, int[] iArr, float f) {
        float width = (view.getWidth() / 2.0f) + view.getX();
        uo9 uo9Var = this.y1;
        uo9Var.setPivotX(width);
        uo9Var.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f2 = 0.25f * f;
        float f3 = 0.75f + f2;
        uo9Var.setScaleX(f3);
        uo9Var.setScaleY(f3);
        uo9Var.setAlpha(f);
        uo9 F0 = F0();
        F0.setPivotX((view.getWidth() / 2.0f) + view.getX());
        F0.setPivotY((view.getHeight() / 2.0f) + view.getY());
        float f4 = f2 + 1.0f;
        F0.setScaleX(f4);
        F0.setScaleY(f4);
        float f5 = 1.0f - f;
        F0.setAlpha(f5);
        oz4 oz4Var = this.s2;
        oz4Var.setPivotX(oz4Var.getWidth() / 2.0f);
        oz4Var.setPivotY(0.0f);
        float f6 = (0.1f * f5) + 0.9f;
        oz4Var.setScaleX(f6);
        oz4Var.setScaleY(f6);
        oz4Var.setAlpha(f5);
        a aVar = this.t2;
        aVar.getBackButton().setTranslationX((-cn.M(16.0f)) * f5);
        aVar.getTitleTextView().setTranslationY(cn.M(16.0f) * f5);
        aVar.getSubtitleTextView().setTranslationY(cn.M(16.0f) * f5);
        aVar.setAlpha(f);
        uo9Var.getLocationInWindow(iArr);
        float interpolation = m93.g.getInterpolation(f);
        for (int i = 0; i < F0.getChildCount(); i++) {
            View childAt = F0.getChildAt(i);
            if (childAt instanceof mxa) {
                childAt.setTranslationX((childAt.getX() - view.getX()) * 0.5f * interpolation);
                childAt.setTranslationY((childAt.getY() - view.getY()) * 0.5f * interpolation);
                if (childAt != view) {
                    childAt.setAlpha(1.0f - (Math.min(f, 0.5f) / 0.5f));
                } else {
                    childAt.setAlpha(f5);
                }
            }
        }
        for (int i2 = 0; i2 < uo9Var.getChildCount(); i2++) {
            View childAt2 = uo9Var.getChildAt(i2);
            if (childAt2 instanceof uxa) {
                double d = 1.0f - interpolation;
                childAt2.setTranslationX((float) ((-(childAt2.getX() - view.getX())) * Math.pow(d, 2.0d)));
                childAt2.setTranslationY((float) (Math.pow(d, 2.0d) * (-((uo9Var.getTranslationY() + childAt2.getY()) - view.getY()))));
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
        animatorSetArr[0].addListener(new twa(this, z, b));
        animatorSetArr[0].start();
    }

    public final void K0(View view, TLRPC.Dialog dialog) {
        Activity activity;
        ArrayList m;
        fxa fxaVar;
        if (dialog instanceof bxa) {
            I0(view);
            return;
        }
        if (((view instanceof mxa) && ((mxa) view).J) || ((view instanceof tc9) && ((tc9) view).r0)) {
            O0(dialog.id, view);
            return;
        }
        uo9 uo9Var = this.y1;
        if (uo9Var.getVisibility() != 8 || (activity = this.a2) == null) {
            return;
        }
        boolean y = km3.y(dialog.id);
        byte b = this.J1;
        if (y) {
            TLRPC.Chat N0 = pq7.v1(this.a).N0(Long.valueOf(-dialog.id));
            if (hh2.T(N0) && !N0.megagroup) {
                TLRPC.Chat N02 = pq7.v1(this.a).N0(Long.valueOf(-dialog.id));
                if ((!hh2.n(N02) && !N02.megagroup) || b == 2 || b == 3) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
                    String M0 = xo6.M0(2131745149, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    if (b == 3) {
                        if (hh2.P(10, N0)) {
                            efVar.X = xo6.M0(2131751007, null);
                        } else {
                            efVar.X = xo6.M0(2131751008, null);
                        }
                    } else if (b != 2) {
                        efVar.X = xo6.M0(2131752376, null);
                    } else if (this.h2) {
                        efVar.X = xo6.M0(2131746148, null);
                    } else if (hh2.P(10, N0)) {
                        efVar.X = xo6.M0(2131751015, null);
                    } else {
                        efVar.X = xo6.M0(2131751016, null);
                    }
                    j19.z(null, 2131747393, alertDialog$Builder, null);
                    return;
                }
            }
        } else if (km3.B(dialog.id) && b != 0) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(activity);
            String M02 = xo6.M0(2131745149, null);
            ef efVar2 = alertDialog$Builder2.a;
            efVar2.V = M02;
            if (b == 3) {
                efVar2.X = xo6.M0(2131743534, null);
            } else if (b != 0) {
                efVar2.X = xo6.M0(2131746737, null);
            } else {
                efVar2.X = xo6.M0(2131748743, null);
            }
            j19.z(null, 2131747393, alertDialog$Builder2, null);
            return;
        }
        long j = dialog.id;
        mv6 mv6Var = this.O1;
        if (mv6Var.h(j) >= 0) {
            mv6Var.l(dialog.id);
            this.P1.remove(dialog);
            if (view instanceof tc9) {
                ((tc9) view).u(false, true);
            } else if (view instanceof mxa) {
                ((mxa) view).b(false, true);
            }
            S0(1);
        } else {
            TLRPC.User a2 = pq7.v1(this.a).a2(Long.valueOf(dialog.id));
            TLRPC.Chat N03 = pq7.v1(this.a).N0(Long.valueOf(-dialog.id));
            if ((uwc.w(a2) && (((m = pq7.v1(this.a).m4.m(-a2.id)) != null && !m.isEmpty()) || !pq7.v1(this.a).m4.f(-a2.id))) || (km3.y(dialog.id) && (hh2.c0(N03) || (hh2.p0(N03) && hh2.A(this.a, N03, 24))))) {
                this.w2 = dialog;
                this.C1.g1(0, this.j2 - uo9Var.getPaddingTop());
                AtomicReference atomicReference = new AtomicReference();
                rwa rwaVar = new rwa(this, dialog, atomicReference, view);
                atomicReference.set(new q69((Object) this, (Object) atomicReference, (Object) rwaVar, (Object) dialog, (byte) 25));
                j38 f = j38.f(this.a);
                int i = j38.z5;
                f.a(rwaVar, i);
                ArrayList m2 = pq7.v1(this.a).m4.m(-dialog.id);
                int i2 = this.a;
                if (m2 != null) {
                    rwaVar.didReceivedNotification(i, i2, Long.valueOf(-dialog.id));
                    return;
                } else {
                    pq7.v1(i2).m4.p(-dialog.id);
                    cn.h3((Runnable) atomicReference.get(), 300L);
                    return;
                }
            }
            mv6Var.k(dialog.id, dialog);
            if (view instanceof tc9) {
                ((tc9) view).u(true, true);
            } else if (view instanceof mxa) {
                ((mxa) view).b(true, true);
            }
            S0(2);
            long j2 = hwc.h(this.a).n;
            if (this.F2) {
                cxa cxaVar = this.E1;
                mv6 mv6Var2 = cxaVar.e;
                ArrayList arrayList = cxaVar.d;
                TLRPC.Dialog dialog2 = (TLRPC.Dialog) mv6Var2.f(dialog.id);
                if (dialog2 == null) {
                    cxaVar.e.k(dialog.id, dialog);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog);
                } else if (dialog2.id != j2) {
                    arrayList.remove(dialog2);
                    arrayList.add(!arrayList.isEmpty() ? 1 : 0, dialog2);
                }
                cxaVar.f();
                this.u2 = false;
                oz4 oz4Var = this.s2;
                oz4Var.r.setText("");
                z0(false);
                cn.x1(oz4Var.r);
            }
        }
        gxa gxaVar = this.G1;
        if (gxaVar == null || (fxaVar = gxaVar.L) == null) {
            return;
        }
        fxaVar.m(0, fxaVar.b());
    }

    @Override // i01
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
            mv6 mv6Var = this.O1;
            int m = mv6Var.m();
            nwa nwaVar = this.l1;
            owa owaVar = this.m1;
            if (i3 >= m) {
                Editable text = owaVar.getText();
                a14 a14Var = owaVar.a;
                final CharSequence[] charSequenceArr = {text};
                final ArrayList Z = x57.e0(this.a).Z(charSequenceArr, true, true);
                fl2 fl2Var = this.Y1;
                int i4 = (fl2Var == null || !fl2Var.a.q) ? -1 : this.V1;
                ArrayList arrayList = new ArrayList();
                if (this.H1 != null) {
                    i = 0;
                    while (i2 < mv6Var.m()) {
                        long j = mv6Var.j(i2);
                        long P1 = pq7.v1(this.a).P1(j);
                        if (P1 <= 0) {
                            P1 = km3.j(pq7.v1(this.a).S2(j));
                        }
                        if (nwaVar.getTag() != null && a14Var.length() > 0 && P1 > 0) {
                            i++;
                        }
                        if (P1 > 0) {
                            i++;
                        }
                        if (P1 > 0 && !arrayList.contains(Long.valueOf(j))) {
                            arrayList.add(Long.valueOf(j));
                        }
                        i2++;
                    }
                } else {
                    xwa xwaVar = this.Q1;
                    ?? r9 = xwaVar != null ? xwaVar.e : 0;
                    if (this.z2 != null) {
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < mv6Var.m()) {
                            long j2 = mv6Var.j(i5);
                            long P12 = pq7.v1(this.a).P1(j2);
                            if (P12 <= 0) {
                                P12 = km3.j(pq7.v1(this.a).S2(j2));
                            }
                            int i7 = i2;
                            if (this.z2 != null && nwaVar.getTag() != null && a14Var.length() > 0 && charSequenceArr[i7] != null && P12 > 0) {
                                i6++;
                            }
                            if (P12 > 0) {
                                i6++;
                            }
                            if (P12 > 0 && !arrayList.contains(Long.valueOf(j2))) {
                                arrayList.add(Long.valueOf(j2));
                            }
                            i5++;
                            i2 = i7;
                        }
                        i = i6;
                    } else {
                        int i8 = 0;
                        if (this.I1[r9] != null) {
                            for (int i9 = 0; i9 < mv6Var.m(); i9++) {
                                long j3 = mv6Var.j(i9);
                                long P13 = pq7.v1(this.a).P1(j3);
                                if (P13 <= 0) {
                                    P13 = km3.j(pq7.v1(this.a).S2(j3));
                                }
                                if (nwaVar.getTag() != null && a14Var.length() > 0 && P13 > 0) {
                                    i8++;
                                }
                                if (P13 > 0) {
                                    i8++;
                                }
                                if (P13 > 0 && !arrayList.contains(Long.valueOf(j3))) {
                                    arrayList.add(Long.valueOf(j3));
                                }
                            }
                        }
                        i = i8;
                    }
                }
                final int i10 = i4;
                el.Z(this.a, arrayList, i, new kyc() { // from class: iwa
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r11v10, types: [h8c] */
                    /* JADX WARN: Type inference failed for: r11v12 */
                    /* JADX WARN: Type inference failed for: r11v9 */
                    /* JADX WARN: Type inference failed for: r12v1 */
                    /* JADX WARN: Type inference failed for: r12v2 */
                    /* JADX WARN: Type inference failed for: r12v9 */
                    @Override // kyc
                    public final void a(Object obj) {
                        int i11;
                        boolean z2;
                        int i12;
                        HashMap hashMap;
                        long j4;
                        boolean z3;
                        char c;
                        fi7 fi7Var;
                        owa owaVar2;
                        long longValue;
                        String[] strArr;
                        boolean z4;
                        long j5;
                        int i13;
                        Long l;
                        fi7 fi7Var2;
                        cqa b;
                        ArrayList arrayList2;
                        TLRPC.TL_forumTopic tL_forumTopic;
                        int i14;
                        boolean z5;
                        long j6;
                        Long l2;
                        CharSequence[] charSequenceArr2;
                        fi7 fi7Var3;
                        fi7 fi7Var4;
                        ArrayList arrayList3;
                        ?? r11;
                        HashMap hashMap2 = (HashMap) obj;
                        jxa jxaVar = jxa.this;
                        String[] strArr2 = jxaVar.I1;
                        nwa nwaVar2 = jxaVar.l1;
                        owa owaVar3 = jxaVar.m1;
                        HashMap hashMap3 = jxaVar.P1;
                        Long l3 = 0L;
                        mv6 mv6Var2 = jxaVar.O1;
                        ArrayList arrayList4 = jxaVar.H1;
                        CharSequence[] charSequenceArr3 = charSequenceArr;
                        ArrayList arrayList5 = Z;
                        boolean z6 = z;
                        if (arrayList4 != null) {
                            ArrayList arrayList6 = new ArrayList();
                            int i15 = 0;
                            boolean z7 = false;
                            while (true) {
                                if (i15 >= mv6Var2.m()) {
                                    arrayList2 = arrayList4;
                                    tL_forumTopic = null;
                                    break;
                                }
                                boolean z8 = z6;
                                long j7 = mv6Var2.j(i15);
                                boolean E2 = pq7.v1(jxaVar.a).E2(j7);
                                nwa nwaVar3 = nwaVar2;
                                Long l4 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j7));
                                boolean z9 = (l4 == null || l4.longValue() <= 0) ? z7 : true;
                                Long l5 = l4;
                                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) hashMap3.get(mv6Var2.f(j7));
                                if (tL_forumTopic2 == null || !E2) {
                                    i14 = i15;
                                    z5 = E2;
                                    j6 = 0;
                                } else {
                                    i14 = i15;
                                    z5 = E2;
                                    j6 = km3.n(tL_forumTopic2.from_id);
                                }
                                if (tL_forumTopic2 == null || z5) {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    fi7Var3 = null;
                                } else {
                                    l2 = l3;
                                    arrayList2 = arrayList4;
                                    charSequenceArr2 = charSequenceArr3;
                                    fi7Var3 = new fi7(jxaVar.a, tL_forumTopic2.topicStartMessage, false, false);
                                }
                                if (fi7Var3 != null) {
                                    fi7Var3.p = true;
                                }
                                if (nwaVar3.getTag() == null || owaVar3.a.length() <= 0) {
                                    fi7Var4 = fi7Var3;
                                    arrayList3 = arrayList5;
                                    r11 = 0;
                                } else {
                                    CharSequence charSequence = charSequenceArr2[0];
                                    r11 = 0;
                                    fi7Var4 = fi7Var3;
                                    ArrayList arrayList7 = arrayList5;
                                    cqa b2 = cqa.b(charSequence == null ? null : charSequence.toString(), j7, fi7Var4, fi7Var3, null, true, arrayList7, null, null, z8, 0, 0, null, false);
                                    arrayList3 = arrayList7;
                                    z8 = z8;
                                    b2.S = l5 == null ? 0L : l5.longValue();
                                    b2.T = j6;
                                    eqa.B(jxaVar.a).q0(b2);
                                }
                                boolean z10 = z8;
                                int p0 = eqa.B(jxaVar.a).p0(jxaVar.H1, j7, !jxaVar.C2, false, z10, 0, 0, fi7Var4, i10, l5 == null ? 0L : l5.longValue(), j6, null);
                                if (p0 != 0) {
                                    arrayList6.add(Long.valueOf(j7));
                                }
                                if (mv6Var2.m() == 1) {
                                    el.q0(p0, r11, jxaVar.Z1);
                                    if (p0 != 0) {
                                        z7 = z9;
                                        tL_forumTopic = r11;
                                        break;
                                    }
                                }
                                i15 = i14 + 1;
                                arrayList5 = arrayList3;
                                z6 = z10;
                                nwaVar2 = nwaVar3;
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
                                TLRPC.Dialog dialog = (TLRPC.Dialog) mv6Var2.f(longValue2);
                                mv6Var2.l(longValue2);
                                if (dialog != null) {
                                    hashMap3.remove(dialog);
                                }
                            }
                            if (!mv6Var2.i()) {
                                jxaVar.H0(mv6Var2, arrayList2.size(), mv6Var2.m() == 1 ? (TLRPC.TL_forumTopic) hashMap3.get(mv6Var2.n(0)) : tL_forumTopic, !z7);
                            }
                        } else {
                            boolean z11 = z6;
                            xwa xwaVar2 = jxaVar.Q1;
                            ?? r12 = xwaVar2 != null ? xwaVar2.e : 0;
                            if (jxaVar.z2 != null) {
                                int i17 = 0;
                                boolean z12 = false;
                                while (i17 < mv6Var2.m()) {
                                    long j8 = mv6Var2.j(i17);
                                    boolean E22 = pq7.v1(jxaVar.a).E2(j8);
                                    Long l6 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j8));
                                    if (l6 != null && l6.longValue() > 0) {
                                        z12 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) hashMap3.get(mv6Var2.f(j8));
                                    if (tL_forumTopic3 == null || !E22) {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = 0;
                                    } else {
                                        strArr = strArr2;
                                        z4 = z12;
                                        j5 = km3.n(tL_forumTopic3.from_id);
                                    }
                                    if (tL_forumTopic3 == null || E22) {
                                        i13 = i17;
                                        l = l6;
                                        fi7Var2 = null;
                                    } else {
                                        i13 = i17;
                                        l = l6;
                                        fi7Var2 = new fi7(jxaVar.a, tL_forumTopic3.topicStartMessage, false, false);
                                    }
                                    if (jxaVar.z2 != null) {
                                        if (nwaVar2.getTag() != null && owaVar3.a.length() > 0 && charSequenceArr3[0] != null) {
                                            fi7 fi7Var5 = fi7Var2;
                                            fi7Var2 = fi7Var5;
                                            eqa.B(jxaVar.a).q0(cqa.b(charSequenceArr3[0].toString(), j8, null, fi7Var5, null, true, null, null, null, z11, 0, 0, null, false));
                                        }
                                        b = cqa.b(null, j8, fi7Var2, fi7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                        b.I = jxaVar.z2;
                                    } else if (nwaVar2.getTag() == null || owaVar3.a.length() <= 0) {
                                        b = cqa.b(strArr[r12], j8, fi7Var2, fi7Var2, null, true, null, null, null, z11, 0, 0, null, false);
                                    } else {
                                        CharSequence charSequence2 = charSequenceArr3[0];
                                        boolean z13 = z11;
                                        b = cqa.b(charSequence2 == null ? null : charSequence2.toString(), j8, fi7Var2, fi7Var2, null, true, arrayList5, null, null, z13, 0, 0, null, false);
                                        z11 = z13;
                                    }
                                    b.S = l == null ? 0L : l.longValue();
                                    b.T = j5;
                                    eqa.B(jxaVar.a).q0(b);
                                    i17 = i13 + 1;
                                    z12 = z4;
                                    strArr2 = strArr;
                                }
                                z2 = z12;
                            } else if (strArr2[r12] != null) {
                                int i18 = 0;
                                boolean z14 = false;
                                while (i18 < mv6Var2.m()) {
                                    long j9 = mv6Var2.j(i18);
                                    boolean E23 = pq7.v1(jxaVar.a).E2(j9);
                                    Long l7 = hashMap2 == null ? l3 : (Long) hashMap2.get(Long.valueOf(j9));
                                    if (l7 != null && l7.longValue() > 0) {
                                        z14 = true;
                                    }
                                    TLRPC.TL_forumTopic tL_forumTopic4 = (TLRPC.TL_forumTopic) hashMap3.get(mv6Var2.f(j9));
                                    if (tL_forumTopic4 == null || !E23) {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = 0;
                                    } else {
                                        i12 = i18;
                                        hashMap = hashMap2;
                                        j4 = km3.n(tL_forumTopic4.from_id);
                                    }
                                    if (tL_forumTopic4 == null || E23) {
                                        z3 = z14;
                                        c = 0;
                                        fi7Var = null;
                                    } else {
                                        z3 = z14;
                                        c = 0;
                                        fi7Var = new fi7(jxaVar.a, tL_forumTopic4.topicStartMessage, false, false);
                                    }
                                    if (nwaVar2.getTag() == null || owaVar3.a.length() <= 0) {
                                        owaVar2 = owaVar3;
                                    } else {
                                        CharSequence charSequence3 = charSequenceArr3[c];
                                        boolean z15 = z11;
                                        cqa b3 = cqa.b(charSequence3 == null ? null : charSequence3.toString(), j9, fi7Var, fi7Var, null, true, arrayList5, null, null, z15, 0, 0, null, false);
                                        z11 = z15;
                                        if (l7 == null) {
                                            owaVar2 = owaVar3;
                                            longValue = 0;
                                        } else {
                                            owaVar2 = owaVar3;
                                            longValue = l7.longValue();
                                        }
                                        b3.S = longValue;
                                        b3.T = j4;
                                        eqa.B(jxaVar.a).q0(b3);
                                    }
                                    fi7 fi7Var6 = fi7Var;
                                    cqa b4 = cqa.b(strArr2[r12], j9, fi7Var6, fi7Var6, null, true, null, null, null, z11, 0, 0, null, false);
                                    b4.S = l7 == null ? 0L : l7.longValue();
                                    b4.T = j4;
                                    eqa.B(jxaVar.a).q0(b4);
                                    i18 = i12 + 1;
                                    z14 = z3;
                                    owaVar3 = owaVar2;
                                    hashMap2 = hashMap;
                                }
                                z2 = z14;
                            } else {
                                i11 = 0;
                                z2 = false;
                                jxaVar.H0(mv6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(mv6Var2.n(i11)), !z2);
                            }
                            i11 = 0;
                            jxaVar.H0(mv6Var2, 1, (TLRPC.TL_forumTopic) hashMap3.get(mv6Var2.n(i11)), !z2);
                        }
                        zwa zwaVar = jxaVar.m2;
                        if (zwaVar != null) {
                            zwaVar.J();
                        }
                        jxaVar.dismiss();
                    }
                });
                return;
            }
            if (el.h(getContext(), this.a, mv6Var.j(i3), nwaVar.getTag() != null && owaVar.a.length() > 0)) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void N0(boolean z) {
        nwa nwaVar = this.l1;
        byte b = 1;
        if (z == (nwaVar.getTag() != null)) {
            return;
        }
        AnimatorSet animatorSet = this.x1;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        nwaVar.setTag(z ? 1 : null);
        owa owaVar = this.m1;
        if (owaVar.getEditText().isFocused()) {
            cn.x1(owaVar.getEditText());
        }
        owaVar.m(true);
        FrameLayout frameLayout = this.W1;
        nwa nwaVar2 = this.o1;
        FrameLayout frameLayout2 = this.p1;
        if (z) {
            nwaVar.setVisibility(0);
            if (frameLayout != null && frameLayout2 == null) {
                frameLayout.setVisibility(0);
            }
            nwaVar2.setVisibility(0);
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        if (frameLayout2 != null) {
            int i = z ? 4 : 1;
            WeakHashMap weakHashMap = m4d.a;
            frameLayout2.setImportantForAccessibility(i);
        }
        LinearLayout linearLayout = this.w1;
        if (linearLayout != null) {
            int i2 = z ? 4 : 1;
            WeakHashMap weakHashMap2 = m4d.a;
            linearLayout.setImportantForAccessibility(i2);
        }
        this.x1 = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float f = 0.0f;
        arrayList.add(ObjectAnimator.ofFloat(nwaVar, (Property<nwa, Float>) property, z ? 1.0f : 0.0f));
        if (frameLayout != null && frameLayout2 == null) {
            arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property, z ? 1.0f : 0.0f));
        }
        arrayList.add(ObjectAnimator.ofFloat(nwaVar2, (Property<nwa, Float>) View.SCALE_X, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(nwaVar2, (Property<nwa, Float>) View.SCALE_Y, z ? 1.0f : 0.2f));
        arrayList.add(ObjectAnimator.ofFloat(nwaVar2, (Property<nwa, Float>) property, z ? 1.0f : 0.0f));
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
        this.x1.addListener(new twa(this, z, b));
        this.x1.start();
    }

    public final void O0(long j, View view) {
        int i = -this.B2;
        this.B2 = i;
        cn.E3(i, view, null);
        tz0.H.a();
        String r = j >= 0 ? uwc.r(pq7.v1(this.a).a2(Long.valueOf(j))) : "";
        boolean R3 = pq7.v1(this.a).R3();
        h8c h8cVar = this.K0;
        byte b = 1;
        FrameLayout frameLayout = this.u1;
        (R3 ? new d61(frameLayout, h8cVar).Q(R.raw.star_premium_2, 36, cn.W2(xo6.a0(null, null, 2131743206, r))) : new d61(frameLayout, h8cVar).K(R.raw.star_premium_2, cn.W2(xo6.a0(null, null, 2131743206, r)), xo6.M0(2131743205, null), new fwa(this, b))).j();
    }

    public final void P0() {
        kb kbVar;
        nwa nwaVar = this.l1;
        if (nwaVar == null) {
            return;
        }
        owa owaVar = this.m1;
        if (owaVar == null || !owaVar.o()) {
            vwa vwaVar = this.x2;
            if (vwaVar != null && (kbVar = vwaVar.L) != null && !kbVar.f) {
                Typeface typeface = cn.a;
            }
        } else {
            owaVar.getEmojiPaddingShown();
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
        nwaVar.setTranslationY(f2);
        this.o1.setTranslationY(f2);
    }

    public final void Q0() {
        if (this.l2) {
            return;
        }
        boolean z = this.F2;
        kwa kwaVar = this.z1;
        kwa kwaVar2 = this.A1;
        kwa kwaVar3 = z ? kwaVar2 : kwaVar;
        if (kwaVar3.getChildCount() > 0) {
            View childAt = kwaVar3.getChildAt(0);
            for (int i = 0; i < kwaVar3.getChildCount(); i++) {
                if (kwaVar3.getChildAt(i).getTop() < childAt.getTop()) {
                    childAt = kwaVar3.getChildAt(i);
                }
            }
            eo9 eo9Var = (eo9) kwaVar3.J(childAt);
            int top = childAt.getTop() - cn.M(8.0f);
            int i2 = (top <= 0 || eo9Var == null || eo9Var.b() != 0) ? 0 : top;
            if (top < 0 || eo9Var == null || eo9Var.b() != 0) {
                this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                J0(true);
                top = i2;
            } else {
                this.E2 = childAt.getTop();
                J0(false);
            }
            uo9 uo9Var = this.y1;
            if (uo9Var.getVisibility() == 0) {
                if (uo9Var.getChildCount() <= 0) {
                    return;
                }
                View childAt2 = uo9Var.getChildAt(0);
                for (int i3 = 0; i3 < uo9Var.getChildCount(); i3++) {
                    if (uo9Var.getChildAt(i3).getTop() < childAt2.getTop()) {
                        childAt2 = uo9Var.getChildAt(i3);
                    }
                }
                eo9 eo9Var2 = (eo9) uo9Var.J(childAt2);
                int top2 = childAt2.getTop() - cn.M(8.0f);
                int i4 = (top2 <= 0 || eo9Var2 == null || eo9Var2.b() != 0) ? 0 : top2;
                if (top2 < 0 || eo9Var2 == null || eo9Var2.b() != 0) {
                    this.E2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    J0(true);
                    top2 = i4;
                } else {
                    this.E2 = childAt2.getTop();
                    J0(false);
                }
                top = cn.Y1(uo9Var.getAlpha(), top, top2);
            }
            int i5 = this.j2;
            if (i5 != top) {
                this.k2 = i5;
                float f = top;
                int i6 = (int) (this.n2 + f);
                this.j2 = i6;
                kwaVar.setTopGlowOffset(i6);
                int i7 = (int) (this.n2 + f);
                this.j2 = i7;
                kwaVar2.setTopGlowOffset(i7);
                int i8 = (int) (f + this.n2);
                this.j2 = i8;
                uo9Var.setTopGlowOffset(i8);
                this.k1.setTranslationY(this.j2 + this.n2);
                this.K1.setTranslationY(this.j2 + this.n2);
                this.b.invalidate();
            }
        }
    }

    public final void R0() {
        p5b p5bVar = this.t1;
        if (p5bVar != null) {
            String E0 = E0();
            if (E0.startsWith("https://")) {
                E0 = E0.substring(8);
            } else if (E0.startsWith("http://")) {
                E0 = E0.substring(7);
            }
            p5bVar.l(E0, false);
        }
    }

    public final void S0(int i) {
        mv6 mv6Var = this.O1;
        if (mv6Var.m() == 0) {
            N0(false);
            return;
        }
        ArrayList arrayList = this.H1;
        int size = arrayList == null ? 1 : arrayList.size();
        Object tag = this.l1.getTag();
        owa owaVar = this.m1;
        if (tag != null && owaVar.a.length() > 0) {
            size++;
        }
        long j = 0;
        for (int i2 = 0; i2 < mv6Var.m(); i2++) {
            long j2 = ((TLRPC.Dialog) mv6Var.n(i2)).id;
            long P1 = pq7.v1(this.a).P1(j2);
            if (P1 <= 0) {
                P1 = km3.j(pq7.v1(this.a).S2(j2));
            }
            j += P1;
        }
        int max = Math.max(1, mv6Var.m());
        boolean z = i != 0;
        qo3 qo3Var = this.n1;
        qo3Var.g(max, z);
        qo3Var.i(size, j, i != 0);
        N0(true);
        owaVar.setPadding(0, 0, Math.max(cn.M(84.0f), qo3Var.l()), 0);
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.r;
        if (i == i3) {
            cxa cxaVar = this.E1;
            if (cxaVar != null) {
                cxaVar.E();
            }
            j38.f(this.a).n(this, i3);
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        owa owaVar = this.m1;
        if (owaVar != null) {
            cn.x1(owaVar.getEditText());
        }
        this.S1 = false;
        super.dismiss();
        j38.f(this.a).n(this, j38.r);
    }

    @Override // i01
    public final void l0() {
        try {
            super.l0();
            hb5 hb5Var = this.J2;
            if (hb5Var != null) {
                hb5Var.a(l8c.u0(l8c.X5, this.K0));
            }
            zz0 zz0Var = this.c;
            if (zz0Var != null) {
                boolean z = cn.B(l8c.u0(l8c.b5, this.K0)) > 0.721f;
                if (z != this.R2) {
                    this.R2 = z;
                    cn.n3(zz0Var, z);
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // i01, android.app.Dialog
    public final void onBackPressed() {
        if (this.w2 != null) {
            A0();
            return;
        }
        owa owaVar = this.m1;
        if (owaVar == null || !owaVar.e) {
            super.onBackPressed();
        } else {
            owaVar.m(true);
        }
    }

    public final void z0(boolean z) {
        oz4 oz4Var = this.s2;
        n7 n7Var = oz4Var.r;
        n7 n7Var2 = oz4Var.r;
        boolean isEmpty = TextUtils.isEmpty(n7Var.getText());
        kwa kwaVar = this.z1;
        kwa kwaVar2 = this.A1;
        boolean z2 = true;
        if (!isEmpty || ((this.d && n7Var2.hasFocus()) || this.G2)) {
            this.u2 = true;
            if (this.w2 == null) {
                cn.X3(kwaVar, false, 0.98f, true, true);
                cn.V3(kwaVar2, true);
            }
        } else {
            if (this.w2 == null) {
                cn.X3(kwaVar, true, 0.98f, true, true);
                cn.V3(kwaVar2, false);
            }
            z2 = false;
        }
        if (this.F2 != z2 || z) {
            this.F2 = z2;
            gxa gxaVar = this.G1;
            gxaVar.f();
            this.E1.f();
            boolean z3 = this.F2;
            int i = this.E2;
            if (z3) {
                if (i == Integer.MAX_VALUE) {
                    ((di6) kwaVar2.getLayoutManager()).g1(0, -kwaVar2.getPaddingTop());
                } else {
                    ((di6) kwaVar2.getLayoutManager()).g1(0, this.E2 - kwaVar2.getPaddingTop());
                }
                gxaVar.E(n7Var2.getText().toString());
                return;
            }
            ai5 ai5Var = this.B1;
            if (i == Integer.MAX_VALUE) {
                ai5Var.g1(0, 0);
            } else {
                ai5Var.g1(0, 0);
            }
        }
    }

    public void I0(View view) {
    }

    public void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
    }

    public jxa(Context context, ArrayList arrayList, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        this(context, null, arrayList, str, str2, z, str3, str4, false, z2, false, null, null);
    }

    public jxa(Context context, ArrayList arrayList, String str, boolean z, String str2, boolean z2, h8c h8cVar) {
        this(context, null, arrayList, str, null, z, str2, null, z2, false, false, null, h8cVar);
    }
}
